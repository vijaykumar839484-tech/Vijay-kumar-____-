package com.aikeyboard;
import android.inputmethodservice.InputMethodService;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.Button;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

public class KeyboardService extends InputMethodService {
    private View keyboardView;
    private boolean isShift = false;
    private final Map<String, String[]> nextWord = new HashMap<>();

    @Override public View onCreateInputView() {
        keyboardView = LayoutInflater.from(this).inflate(R.layout.keyboard_view, null);
        setupKeys(keyboardView);
        setupSuggestions();
        return keyboardView;
    }

    private void setupSuggestions() {
        // Lightweight local suggestion model (no external calls)
        nextWord.put("how", new String[]{"are","is","to"});
        nextWord.put("thank", new String[]{"you","you!","thanks"});
        updateSuggestions(""); // default suggestions
        TextView s1 = keyboardView.findViewById(R.id.suggestion1);
        TextView s2 = keyboardView.findViewById(R.id.suggestion2);
        TextView s3 = keyboardView.findViewById(R.id.suggestion3);
        View.OnClickListener pick = v -> {
            if (!(v instanceof TextView)) return;
            String t = ((TextView) v).getText().toString();
            commitText(" " + t);
            updateSuggestions(t);
        };
        s1.setOnClickListener(pick); s2.setOnClickListener(pick); s3.setOnClickListener(pick);
    }

    private void updateSuggestions(String last) {
        TextView t1 = keyboardView.findViewById(R.id.suggestion1);
        TextView t2 = keyboardView.findViewById(R.id.suggestion2);
        TextView t3 = keyboardView.findViewById(R.id.suggestion3);
        String key = last.toLowerCase();
        String[] arr = nextWord.getOrDefault(key, new String[]{"the","to","and"});
        t1.setText(arr[0]); t2.setText(arr[1]); t3.setText(arr[2]);
    }

    private void setupKeys(View root) {
        int[] ids = new int[]{ R.id.key_q,R.id.key_w,R.id.key_e,R.id.key_r,R.id.key_t,R.id.key_y,R.id.key_u,R.id.key_i,R.id.key_o,R.id.key_p,
                               R.id.key_a,R.id.key_s,R.id.key_d,R.id.key_f,R.id.key_g,R.id.key_h,R.id.key_j,R.id.key_k,R.id.key_l,
                               R.id.key_z,R.id.key_x,R.id.key_c,R.id.key_v,R.id.key_b,R.id.key_n,R.id.key_m };
        View.OnClickListener type = v -> {
            if (!(v instanceof Button)) return;
            String ch = ((Button)v).getText().toString();
            if (isShift) ch = ch.toUpperCase();
            commitText(ch);
            updateSuggestions(ch);
        };
        for (int id: ids) { Button b = root.findViewById(id); if (b!=null) b.setOnClickListener(type); }
        Button space = root.findViewById(R.id.key_space); space.setOnClickListener(v -> commitText(" "));
        Button enter = root.findViewById(R.id.key_enter); enter.setOnClickListener(v -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic!=null) ic.sendKeyEvent(new android.view.KeyEvent(android.view.KeyEvent.ACTION_DOWN, android.view.KeyEvent.KEYCODE_ENTER));
        });
        Button backspace = root.findViewById(R.id.key_backspace); backspace.setOnClickListener(v -> {
            InputConnection ic = getCurrentInputConnection();
            if (ic!=null) ic.deleteSurroundingText(1,0);
        });
        Button shift = root.findViewById(R.id.key_shift); shift.setOnClickListener(v -> isShift = !isShift);
    }

    private void commitText(String text) {
        InputConnection ic = getCurrentInputConnection();
        if (ic!=null) ic.commitText(text,1);
    }

    @Override public void onStartInput(EditorInfo attribute, boolean restarting) {
        super.onStartInput(attribute, restarting);
        // IMPORTANT: do NOT capture or transmit full user input. This app keeps all typing local and only stores preferences.
    }
}

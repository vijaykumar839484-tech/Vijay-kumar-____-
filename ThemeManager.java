package com.aikeyboard;
import android.content.Context;

// Simple helper to manage theme choices (saved in Room)
public class ThemeManager {
    private final AppDatabase db;
    private final PreferenceDao dao;
    public ThemeManager(Context ctx) {
        db = AppDatabase.getInstance(ctx);
        dao = db.preferenceDao();
    }
    // For demo: cycle through 3 themes using a key "theme_index"
    public void saveThemeIndex(int idx) {
        String existing = dao.getValue("theme_index");
        Preference p = new Preference(0, "theme_index", String.valueOf(idx));
        if (existing == null) dao.insert(p); else { p.id = 1; dao.update(p); }
    }
}

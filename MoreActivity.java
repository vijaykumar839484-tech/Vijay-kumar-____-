package com.aikeyboard;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
public class MoreActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_more);
        // interstitial may be shown before/after content
        AdsManager.showInterstitial(this);
    }
}

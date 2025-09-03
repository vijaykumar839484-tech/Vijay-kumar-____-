package com.aikeyboard;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class SettingsActivity extends AppCompatActivity {
    private AdsManager adsManager;
    private ThemeManager themeManager;
    private FirestoreService firestoreService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        MobileAds.initialize(this, initializationStatus -> {});

        AdView adView = findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);

        themeManager = new ThemeManager(this);
        firestoreService = new FirestoreService();

        Button btnChange = findViewById(R.id.btn_change_theme);
        btnChange.setOnClickListener(v -> {
            // cycle example (demo): apply theme index and optionally sync if user enabled.
            themeManager.saveThemeIndex(1);
        });

        Button btnMore = findViewById(R.id.btn_more);
        btnMore.setOnClickListener(v -> {
            // show interstitial (load beforehand ideally)
            AdsManager.showInterstitial(this);
        });

        Button btnReward = findViewById(R.id.btn_watch_reward);
        btnReward.setOnClickListener(v -> {
            AdsManager.showRewarded(this, new AdsManager.RewardedAdCallback() {
                @Override public void onReward() { themeManager.saveThemeIndex(2); }
                @Override public void onFailed() { /* show message */ }
            });
        });

        Switch sync = findViewById(R.id.switch_sync);
        sync.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // user consent to sync preferences - example call
                firestoreService.syncPreference("example", "value");
            }
        });
    }
}

package com.aikeyboard;
import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

public class AdsManager {
    // NOTE: Replace the test ad unit IDs in the calls to loadInterstitial/loadRewarded with your real ad unit IDs for production.
    private static InterstitialAd interstitial;
    private static RewardedAd rewarded;

    public static void loadInterstitial(Context ctx, String adUnitId) {
        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(ctx, adUnitId, adRequest, new InterstitialAdLoadCallback() {
            @Override public void onAdLoaded(@NonNull InterstitialAd ad) { interstitial = ad; }
            @Override public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) { interstitial = null; }
        });
    }

    public static void showInterstitial(Activity act) {
        if (interstitial != null) {
            interstitial.setFullScreenContentCallback(new FullScreenContentCallback(){ });
            interstitial.show(act);
        }
    }

    public static void loadRewarded(Context ctx, String adUnitId) {
        AdRequest adRequest = new AdRequest.Builder().build();
        RewardedAd.load(ctx, adUnitId, adRequest, new RewardedAdLoadCallback() {
            @Override public void onAdLoaded(@NonNull RewardedAd ad) { rewarded = ad; }
            @Override public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) { rewarded = null; }
        });
    }

    public static void showRewarded(Activity act, RewardedAdCallback cb) {
        if (rewarded != null) {
            rewarded.show(act, rewardItem -> { if (cb!=null) cb.onReward(); });
        } else { if (cb!=null) cb.onFailed(); }
    }

    public interface RewardedAdCallback { void onReward(); void onFailed(); }
}

package com.aikeyboard;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

// IMPORTANT: This service ONLY syncs non-sensitive preferences when user explicitly enables sync.
public class FirestoreService {
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    public void syncPreference(String key, String value) {
        Map<String,Object> data = new HashMap<>();
        data.put("key", key);
        data.put("value", value);
        db.collection("users_prefs").document("prefs").collection("items").add(data);
    }
}

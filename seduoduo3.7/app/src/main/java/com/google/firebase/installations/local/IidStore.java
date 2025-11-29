package com.google.firebase.installations.local;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.FirebaseApp;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class IidStore {

    /* renamed from: a */
    public static final String[] f27569a = {"*", "FCM", "GCM", ""};

    /* renamed from: b */
    public final SharedPreferences f27570b;

    /* renamed from: c */
    public final String f27571c;

    public IidStore(@NonNull FirebaseApp firebaseApp) {
        this.f27570b = firebaseApp.m16685c().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f27571c = m15554a(firebaseApp);
    }

    /* renamed from: a */
    public static String m15554a(FirebaseApp firebaseApp) {
        String c = firebaseApp.m16682f().m16666c();
        if (c != null) {
            return c;
        }
        String b = firebaseApp.m16682f().m16667b();
        if (!b.startsWith("1:") && !b.startsWith("2:")) {
            return b;
        }
        String[] split = b.split(":");
        if (split.length != 4) {
            return null;
        }
        String str = split[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    @Nullable
    /* renamed from: b */
    public final String m15550b() {
        String string;
        synchronized (this.f27570b) {
            string = this.f27570b.getString("|S|id", null);
        }
        return string;
    }

    @Nullable
    /* renamed from: c */
    public final String m15548c() {
        synchronized (this.f27570b) {
            String string = this.f27570b.getString("|S||P|", null);
            if (string == null) {
                return null;
            }
            PublicKey b = m15549b(string);
            if (b == null) {
                return null;
            }
            return m15551a(b);
        }
    }

    @Nullable
    /* renamed from: d */
    public String m15547d() {
        synchronized (this.f27570b) {
            for (String str : f27569a) {
                String string = this.f27570b.getString(m15552a(this.f27571c, str), null);
                if (string != null && !string.isEmpty()) {
                    if (string.startsWith("{")) {
                        string = m15553a(string);
                    }
                    return string;
                }
            }
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    public final PublicKey m15549b(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            Log.w("ContentValues", "Invalid key stored " + e);
            return null;
        }
    }

    /* renamed from: a */
    public final String m15552a(@NonNull String str, @NonNull String str2) {
        return "|T|" + str + "|" + str2;
    }

    /* renamed from: a */
    public final String m15553a(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    public String m15555a() {
        synchronized (this.f27570b) {
            String b = m15550b();
            if (b != null) {
                return b;
            }
            return m15548c();
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m15551a(@NonNull PublicKey publicKey) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            digest[0] = (byte) (((digest[0] & 15) + 112) & 255);
            return Base64.encodeToString(digest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }
}

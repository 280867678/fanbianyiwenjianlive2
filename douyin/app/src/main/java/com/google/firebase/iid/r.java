package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.v;
import com.google.firebase.d;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    private final Context f7135a;
    @GuardedBy("this")

    /* renamed from: b  reason: collision with root package name */
    private String f7136b;
    @GuardedBy("this")

    /* renamed from: c  reason: collision with root package name */
    private String f7137c;
    @GuardedBy("this")

    /* renamed from: d  reason: collision with root package name */
    private int f7138d;
    @GuardedBy("this")
    private int e = 0;

    public r(Context context) {
        this.f7135a = context;
    }

    private final synchronized void e() {
        PackageInfo a2 = a(this.f7135a.getPackageName());
        if (a2 != null) {
            this.f7136b = Integer.toString(a2.versionCode);
            this.f7137c = a2.versionName;
        }
    }

    public final synchronized int a() {
        if (this.e != 0) {
            return this.e;
        }
        PackageManager packageManager = this.f7135a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseInstanceId", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!v.n()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && queryIntentServices.size() > 0) {
                this.e = 1;
                return this.e;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers == null || queryBroadcastReceivers.size() <= 0) {
            Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");
            if (v.n()) {
                this.e = 2;
            } else {
                this.e = 1;
            }
            return this.e;
        }
        this.e = 2;
        return this.e;
    }

    public final synchronized String b() {
        if (this.f7136b == null) {
            e();
        }
        return this.f7136b;
    }

    public final synchronized String c() {
        if (this.f7137c == null) {
            e();
        }
        return this.f7137c;
    }

    public final synchronized int d() {
        PackageInfo a2;
        if (this.f7138d == 0 && (a2 = a("com.google.android.gms")) != null) {
            this.f7138d = a2.versionCode;
        }
        return this.f7138d;
    }

    public static String a(d dVar) {
        String e = dVar.d().e();
        if (e != null) {
            return e;
        }
        String b2 = dVar.d().b();
        if (!b2.startsWith("1:")) {
            return b2;
        }
        String[] split = b2.split(":");
        if (split.length < 2) {
            return null;
        }
        String str = split[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    public static String a(KeyPair keyPair) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(keyPair.getPublic().getEncoded());
            digest[0] = (byte) ((digest[0] & 15) + 112);
            return Base64.encodeToString(digest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("FirebaseInstanceId", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    private final PackageInfo a(String str) {
        try {
            return this.f7135a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            String valueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
            sb.append("Failed to find package ");
            sb.append(valueOf);
            Log.w("FirebaseInstanceId", sb.toString());
            return null;
        }
    }
}

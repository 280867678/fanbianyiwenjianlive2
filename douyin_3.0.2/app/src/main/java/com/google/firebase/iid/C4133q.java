package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.C2972v;
import com.google.firebase.C4034c;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.firebase.iid.q */
/* loaded from: classes.dex */
public final class C4133q {

    /* renamed from: a */
    private final Context f23215a;
    @GuardedBy("this")

    /* renamed from: b */
    private String f23216b;
    @GuardedBy("this")

    /* renamed from: c */
    private String f23217c;
    @GuardedBy("this")

    /* renamed from: d */
    private int f23218d;
    @GuardedBy("this")

    /* renamed from: e */
    private int f23219e = 0;

    public C4133q(Context context) {
        this.f23215a = context;
    }

    /* renamed from: a */
    public final synchronized int m13933a() {
        if (this.f23219e != 0) {
            return this.f23219e;
        }
        PackageManager packageManager = this.f23215a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseInstanceId", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!C2972v.m18396n()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && queryIntentServices.size() > 0) {
                this.f23219e = 1;
                return this.f23219e;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers == null || queryBroadcastReceivers.size() <= 0) {
            Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");
            if (C2972v.m18396n()) {
                this.f23219e = 2;
            } else {
                this.f23219e = 1;
            }
            return this.f23219e;
        }
        this.f23219e = 2;
        return this.f23219e;
    }

    /* renamed from: a */
    public static String m13932a(C4034c cVar) {
        String e = cVar.m14212c().m14083e();
        if (e != null) {
            return e;
        }
        String b = cVar.m14212c().m14089b();
        if (!b.startsWith("1:")) {
            return b;
        }
        String[] split = b.split(":");
        if (split.length < 2) {
            return null;
        }
        String str = split[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* renamed from: a */
    public static String m13930a(KeyPair keyPair) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(keyPair.getPublic().getEncoded());
            digest[0] = (byte) ((digest[0] & 15) + 112);
            return Base64.encodeToString(digest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("FirebaseInstanceId", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    /* renamed from: b */
    public final synchronized String m13929b() {
        if (this.f23216b == null) {
            m13926e();
        }
        return this.f23216b;
    }

    /* renamed from: c */
    public final synchronized String m13928c() {
        if (this.f23217c == null) {
            m13926e();
        }
        return this.f23217c;
    }

    /* renamed from: d */
    public final synchronized int m13927d() {
        PackageInfo a;
        if (this.f23218d == 0 && (a = m13931a("com.google.android.gms")) != null) {
            this.f23218d = a.versionCode;
        }
        return this.f23218d;
    }

    /* renamed from: e */
    private final synchronized void m13926e() {
        PackageInfo a = m13931a(this.f23215a.getPackageName());
        if (a != null) {
            this.f23216b = Integer.toString(a.versionCode);
            this.f23217c = a.versionName;
        }
    }

    /* renamed from: a */
    private final PackageInfo m13931a(String str) {
        try {
            return this.f23215a.getPackageManager().getPackageInfo(str, 0);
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

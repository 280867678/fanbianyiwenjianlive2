package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.util.C3335v;
import com.google.firebase.C4397c;
import java.security.KeyPair;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;

/* renamed from: com.google.firebase.iid.q */
/* loaded from: classes2.dex */
public final class C4496q {

    /* renamed from: a */
    private final Context f25241a;
    @GuardedBy("this")

    /* renamed from: b */
    private String f25242b;
    @GuardedBy("this")

    /* renamed from: c */
    private String f25243c;
    @GuardedBy("this")

    /* renamed from: d */
    private int f25244d;
    @GuardedBy("this")

    /* renamed from: e */
    private int f25245e = 0;

    public C4496q(Context context) {
        this.f25241a = context;
    }

    /* renamed from: a */
    public final synchronized int m16518a() {
        if (this.f25245e != 0) {
            return this.f25245e;
        }
        PackageManager packageManager = this.f25241a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseInstanceId", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!C3335v.m20981n()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (queryIntentServices != null && queryIntentServices.size() > 0) {
                this.f25245e = 1;
                return this.f25245e;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> queryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (queryBroadcastReceivers == null || queryBroadcastReceivers.size() <= 0) {
            Log.w("FirebaseInstanceId", "Failed to resolve IID implementation package, falling back");
            if (C3335v.m20981n()) {
                this.f25245e = 2;
            } else {
                this.f25245e = 1;
            }
            return this.f25245e;
        }
        this.f25245e = 2;
        return this.f25245e;
    }

    /* renamed from: a */
    public static String m16517a(C4397c cVar) {
        String e = cVar.m16797c().m16668e();
        if (e != null) {
            return e;
        }
        String b = cVar.m16797c().m16674b();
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
    public static String m16515a(KeyPair keyPair) {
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
    public final synchronized String m16514b() {
        if (this.f25242b == null) {
            m16511e();
        }
        return this.f25242b;
    }

    /* renamed from: c */
    public final synchronized String m16513c() {
        if (this.f25243c == null) {
            m16511e();
        }
        return this.f25243c;
    }

    /* renamed from: d */
    public final synchronized int m16512d() {
        PackageInfo a;
        if (this.f25244d == 0 && (a = m16516a("com.google.android.gms")) != null) {
            this.f25244d = a.versionCode;
        }
        return this.f25244d;
    }

    /* renamed from: e */
    private final synchronized void m16511e() {
        PackageInfo a = m16516a(this.f25241a.getPackageName());
        if (a != null) {
            this.f25242b = Integer.toString(a.versionCode);
            this.f25243c = a.versionName;
        }
    }

    /* renamed from: a */
    private final PackageInfo m16516a(String str) {
        try {
            return this.f25241a.getPackageManager().getPackageInfo(str, 0);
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

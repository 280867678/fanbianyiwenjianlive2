package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.core.content.c;
import b.b.a;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    private final SharedPreferences f7161a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f7162b;

    /* renamed from: c  reason: collision with root package name */
    private final b1 f7163c;
    @GuardedBy("this")

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, a1> f7164d;

    public z(Context context) {
        this(context, new b1());
    }

    private final synchronized boolean c() {
        return this.f7161a.getAll().isEmpty();
    }

    public final synchronized String a() {
        return this.f7161a.getString("topic_operation_queue", "");
    }

    public final synchronized void b() {
        this.f7164d.clear();
        b1.a(this.f7162b);
        this.f7161a.edit().clear().commit();
    }

    private z(Context context, b1 b1Var) {
        this.f7164d = new a();
        this.f7162b = context;
        this.f7161a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f7163c = b1Var;
        File file = new File(c.f(this.f7162b), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile() && !c()) {
                    Log.i("FirebaseInstanceId", "App restored, clearing state");
                    b();
                    FirebaseInstanceId.n().i();
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.d("FirebaseInstanceId", valueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(valueOf) : new String("Error creating file in no backup dir: "));
                }
            }
        }
    }

    private static String c(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 4 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append("|T|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    public final synchronized void a(String str) {
        this.f7161a.edit().putString("topic_operation_queue", str).apply();
    }

    public final synchronized void c(String str) {
        String concat = String.valueOf(str).concat("|T|");
        SharedPreferences.Editor edit = this.f7161a.edit();
        for (String str2 : this.f7161a.getAll().keySet()) {
            if (str2.startsWith(concat)) {
                edit.remove(str2);
            }
        }
        edit.commit();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("|S|");
        sb.append(str2);
        return sb.toString();
    }

    public final synchronized c0 a(String str, String str2, String str3) {
        return c0.b(this.f7161a.getString(c(str, str2, str3), null));
    }

    public final synchronized void b(String str, String str2, String str3) {
        String c2 = c(str, str2, str3);
        SharedPreferences.Editor edit = this.f7161a.edit();
        edit.remove(c2);
        edit.commit();
    }

    public final synchronized void a(String str, String str2, String str3, String str4, String str5) {
        String a2 = c0.a(str4, str5, System.currentTimeMillis());
        if (a2 != null) {
            SharedPreferences.Editor edit = this.f7161a.edit();
            edit.putString(c(str, str2, str3), a2);
            edit.commit();
        }
    }

    public final synchronized a1 b(String str) {
        a1 a1Var;
        a1 a1Var2 = this.f7164d.get(str);
        if (a1Var2 != null) {
            return a1Var2;
        }
        try {
            a1Var = this.f7163c.a(this.f7162b, str);
        } catch (f unused) {
            Log.w("FirebaseInstanceId", "Stored data is corrupt, generating new identity");
            FirebaseInstanceId.n().i();
            a1Var = this.f7163c.b(this.f7162b, str);
        }
        this.f7164d.put(str, a1Var);
        return a1Var;
    }
}

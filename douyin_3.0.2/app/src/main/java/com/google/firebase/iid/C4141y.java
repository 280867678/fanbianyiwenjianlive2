package com.google.firebase.iid;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.core.content.ContextCompat;
import androidx.p013b.ArrayMap;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.firebase.iid.y */
/* loaded from: classes.dex */
public final class C4141y {

    /* renamed from: a */
    private final SharedPreferences f23235a;

    /* renamed from: b */
    private final Context f23236b;

    /* renamed from: c */
    private final C4118ba f23237c;
    @GuardedBy("this")

    /* renamed from: d */
    private final Map<String, C4116az> f23238d;

    public C4141y(Context context) {
        this(context, new C4118ba());
    }

    private C4141y(Context context, C4118ba baVar) {
        this.f23238d = new ArrayMap();
        this.f23236b = context;
        this.f23235a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f23237c = baVar;
        File file = new File(ContextCompat.m35927d(this.f23236b), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile() && !m13904c()) {
                    Log.i("FirebaseInstanceId", "App restored, clearing state");
                    m13907b();
                    FirebaseInstanceId.m14069a().m14040k();
                }
            } catch (IOException e) {
                if (Log.isLoggable("FirebaseInstanceId", 3)) {
                    String valueOf = String.valueOf(e.getMessage());
                    Log.d("FirebaseInstanceId", valueOf.length() != 0 ? "Error creating file in no backup dir: ".concat(valueOf) : new String("Error creating file in no backup dir: "));
                }
            }
        }
    }

    /* renamed from: a */
    public final synchronized String m13912a() {
        return this.f23235a.getString("topic_operation_queue", "");
    }

    /* renamed from: a */
    public final synchronized void m13911a(String str) {
        this.f23235a.edit().putString("topic_operation_queue", str).apply();
    }

    /* renamed from: c */
    private final synchronized boolean m13904c() {
        return this.f23235a.getAll().isEmpty();
    }

    /* renamed from: c */
    private static String m13902c(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 4 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append(str);
        sb.append("|T|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m13910a(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("|S|");
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: b */
    public final synchronized void m13907b() {
        this.f23238d.clear();
        C4118ba.m13970a(this.f23236b);
        this.f23235a.edit().clear().commit();
    }

    /* renamed from: a */
    public final synchronized C4092ab m13909a(String str, String str2, String str3) {
        return C4092ab.m14018a(this.f23235a.getString(m13902c(str, str2, str3), null));
    }

    /* renamed from: a */
    public final synchronized void m13908a(String str, String str2, String str3, String str4, String str5) {
        String a = C4092ab.m14017a(str4, str5, System.currentTimeMillis());
        if (a != null) {
            SharedPreferences.Editor edit = this.f23235a.edit();
            edit.putString(m13902c(str, str2, str3), a);
            edit.commit();
        }
    }

    /* renamed from: b */
    public final synchronized void m13905b(String str, String str2, String str3) {
        String c = m13902c(str, str2, str3);
        SharedPreferences.Editor edit = this.f23235a.edit();
        edit.remove(c);
        edit.commit();
    }

    /* renamed from: b */
    public final synchronized C4116az m13906b(String str) {
        C4116az azVar;
        C4116az azVar2 = this.f23238d.get(str);
        if (azVar2 != null) {
            return azVar2;
        }
        try {
            azVar = this.f23237c.m13969a(this.f23236b, str);
        } catch (C4121e unused) {
            Log.w("FirebaseInstanceId", "Stored data is corrupt, generating new identity");
            FirebaseInstanceId.m14069a().m14040k();
            azVar = this.f23237c.m13958b(this.f23236b, str);
        }
        this.f23238d.put(str, azVar);
        return azVar;
    }

    /* renamed from: c */
    public final synchronized void m13903c(String str) {
        String concat = String.valueOf(str).concat("|T|");
        SharedPreferences.Editor edit = this.f23235a.edit();
        for (String str2 : this.f23235a.getAll().keySet()) {
            if (str2.startsWith(concat)) {
                edit.remove(str2);
            }
        }
        edit.commit();
    }
}

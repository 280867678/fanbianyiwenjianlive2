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
/* loaded from: classes2.dex */
public final class C4504y {

    /* renamed from: a */
    private final SharedPreferences f25261a;

    /* renamed from: b */
    private final Context f25262b;

    /* renamed from: c */
    private final C4481ba f25263c;
    @GuardedBy("this")

    /* renamed from: d */
    private final Map<String, C4479az> f25264d;

    public C4504y(Context context) {
        this(context, new C4481ba());
    }

    private C4504y(Context context, C4481ba baVar) {
        this.f25264d = new ArrayMap();
        this.f25262b = context;
        this.f25261a = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.f25263c = baVar;
        File file = new File(ContextCompat.m39723d(this.f25262b), "com.google.android.gms.appid-no-backup");
        if (!file.exists()) {
            try {
                if (file.createNewFile() && !m16489c()) {
                    Log.i("FirebaseInstanceId", "App restored, clearing state");
                    m16492b();
                    FirebaseInstanceId.m16654a().m16625k();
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
    public final synchronized String m16497a() {
        return this.f25261a.getString("topic_operation_queue", "");
    }

    /* renamed from: a */
    public final synchronized void m16496a(String str) {
        this.f25261a.edit().putString("topic_operation_queue", str).apply();
    }

    /* renamed from: c */
    private final synchronized boolean m16489c() {
        return this.f25261a.getAll().isEmpty();
    }

    /* renamed from: c */
    private static String m16487c(String str, String str2, String str3) {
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
    public static String m16495a(String str, String str2) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("|S|");
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: b */
    public final synchronized void m16492b() {
        this.f25264d.clear();
        C4481ba.m16555a(this.f25262b);
        this.f25261a.edit().clear().commit();
    }

    /* renamed from: a */
    public final synchronized C4455ab m16494a(String str, String str2, String str3) {
        return C4455ab.m16603a(this.f25261a.getString(m16487c(str, str2, str3), null));
    }

    /* renamed from: a */
    public final synchronized void m16493a(String str, String str2, String str3, String str4, String str5) {
        String a = C4455ab.m16602a(str4, str5, System.currentTimeMillis());
        if (a != null) {
            SharedPreferences.Editor edit = this.f25261a.edit();
            edit.putString(m16487c(str, str2, str3), a);
            edit.commit();
        }
    }

    /* renamed from: b */
    public final synchronized void m16490b(String str, String str2, String str3) {
        String c = m16487c(str, str2, str3);
        SharedPreferences.Editor edit = this.f25261a.edit();
        edit.remove(c);
        edit.commit();
    }

    /* renamed from: b */
    public final synchronized C4479az m16491b(String str) {
        C4479az azVar;
        C4479az azVar2 = this.f25264d.get(str);
        if (azVar2 != null) {
            return azVar2;
        }
        try {
            azVar = this.f25263c.m16554a(this.f25262b, str);
        } catch (C4484e unused) {
            Log.w("FirebaseInstanceId", "Stored data is corrupt, generating new identity");
            FirebaseInstanceId.m16654a().m16625k();
            azVar = this.f25263c.m16543b(this.f25262b, str);
        }
        this.f25264d.put(str, azVar);
        return azVar;
    }

    /* renamed from: c */
    public final synchronized void m16488c(String str) {
        String concat = String.valueOf(str).concat("|T|");
        SharedPreferences.Editor edit = this.f25261a.edit();
        for (String str2 : this.f25261a.getAll().keySet()) {
            if (str2.startsWith(concat)) {
                edit.remove(str2);
            }
        }
        edit.commit();
    }
}

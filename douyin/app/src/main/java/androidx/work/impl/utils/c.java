package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.h;
import androidx.work.impl.n.d;

/* compiled from: IdGenerator.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    public static final int f2356b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final String f2357c = "androidx.work.util.id";

    /* renamed from: d  reason: collision with root package name */
    public static final String f2358d = "next_job_scheduler_id";
    public static final String e = "next_alarm_manager_id";

    /* renamed from: a  reason: collision with root package name */
    private final WorkDatabase f2359a;

    public c(@NonNull WorkDatabase workDatabase) {
        this.f2359a = workDatabase;
    }

    public int a(int i, int i2) {
        synchronized (c.class) {
            int a2 = a(f2358d);
            if (a2 >= i && a2 <= i2) {
                i = a2;
            }
            a(f2358d, i + 1);
        }
        return i;
    }

    public int a() {
        int a2;
        synchronized (c.class) {
            a2 = a(e);
        }
        return a2;
    }

    private int a(String str) {
        this.f2359a.beginTransaction();
        try {
            Long b2 = this.f2359a.b().b(str);
            int i = 0;
            int intValue = b2 != null ? b2.intValue() : 0;
            if (intValue != Integer.MAX_VALUE) {
                i = intValue + 1;
            }
            a(str, i);
            this.f2359a.setTransactionSuccessful();
            return intValue;
        } finally {
            this.f2359a.endTransaction();
        }
    }

    private void a(String str, int i) {
        this.f2359a.b().a(new d(str, i));
    }

    public static void a(@NonNull Context context, @NonNull b.k.a.c cVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f2357c, 0);
        if (sharedPreferences.contains(f2358d) || sharedPreferences.contains(f2358d)) {
            int i = sharedPreferences.getInt(f2358d, 0);
            int i2 = sharedPreferences.getInt(e, 0);
            cVar.C();
            try {
                cVar.b(h.u, new Object[]{f2358d, Integer.valueOf(i)});
                cVar.b(h.u, new Object[]{e, Integer.valueOf(i2)});
                sharedPreferences.edit().clear().apply();
                cVar.I();
            } finally {
                cVar.N();
            }
        }
    }
}

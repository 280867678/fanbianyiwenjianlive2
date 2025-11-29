package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabaseMigrations;
import androidx.work.impl.p066b.Preference;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.c */
/* loaded from: classes.dex */
public class IdGenerator {

    /* renamed from: a */
    public static final int f9963a = 0;

    /* renamed from: b */
    public static final String f9964b = "androidx.work.util.id";

    /* renamed from: c */
    public static final String f9965c = "next_job_scheduler_id";

    /* renamed from: d */
    public static final String f9966d = "next_alarm_manager_id";

    /* renamed from: e */
    private final WorkDatabase f9967e;

    public IdGenerator(@NonNull WorkDatabase workDatabase) {
        this.f9967e = workDatabase;
    }

    /* renamed from: a */
    public int m34476a(int i, int i2) {
        synchronized (IdGenerator.class) {
            int a = m34474a(f9965c);
            if (a >= i && a <= i2) {
                i = a;
            }
            m34473a(f9965c, i + 1);
        }
        return i;
    }

    /* renamed from: a */
    public int m34477a() {
        int a;
        synchronized (IdGenerator.class) {
            a = m34474a(f9966d);
        }
        return a;
    }

    /* renamed from: a */
    private int m34474a(String str) {
        this.f9967e.beginTransaction();
        try {
            Long a = this.f9967e.mo34834j().mo34777a(str);
            int i = 0;
            int intValue = a != null ? a.intValue() : 0;
            if (intValue != Integer.MAX_VALUE) {
                i = intValue + 1;
            }
            m34473a(str, i);
            this.f9967e.setTransactionSuccessful();
            return intValue;
        } finally {
            this.f9967e.endTransaction();
        }
    }

    /* renamed from: a */
    private void m34473a(String str, int i) {
        this.f9967e.mo34834j().mo34779a(new Preference(str, i));
    }

    /* renamed from: a */
    public static void m34475a(@NonNull Context context, @NonNull SupportSQLiteDatabase cVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f9964b, 0);
        if (sharedPreferences.contains(f9965c) || sharedPreferences.contains(f9965c)) {
            int i = sharedPreferences.getInt(f9965c, 0);
            int i2 = sharedPreferences.getInt(f9966d, 0);
            cVar.mo37286a();
            try {
                cVar.mo37268b(WorkDatabaseMigrations.f9838l, new Object[]{f9965c, Integer.valueOf(i)});
                cVar.mo37268b(WorkDatabaseMigrations.f9838l, new Object[]{f9966d, Integer.valueOf(i2)});
                sharedPreferences.edit().clear().apply();
                cVar.mo37263d();
            } finally {
                cVar.mo37267c();
            }
        }
    }
}

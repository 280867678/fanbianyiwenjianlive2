package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.c */
/* loaded from: classes.dex */
public class IdGenerator {

    /* renamed from: a */
    public static final int f8488a = 0;

    /* renamed from: b */
    static final String f8489b = "androidx.work.util.id";

    /* renamed from: c */
    static final String f8490c = "next_job_scheduler_id";

    /* renamed from: d */
    static final String f8491d = "next_alarm_manager_id";

    /* renamed from: e */
    private final Context f8492e;

    /* renamed from: f */
    private SharedPreferences f8493f;

    /* renamed from: g */
    private boolean f8494g;

    public IdGenerator(Context context) {
        this.f8492e = context;
    }

    /* renamed from: a */
    public int m30564a(int i, int i2) {
        synchronized (IdGenerator.class) {
            m30561b();
            int a = m30563a(f8490c);
            if (a >= i && a <= i2) {
                i = a;
            }
            m30562a(f8490c, i + 1);
        }
        return i;
    }

    /* renamed from: a */
    public int m30565a() {
        int a;
        synchronized (IdGenerator.class) {
            m30561b();
            a = m30563a(f8491d);
        }
        return a;
    }

    /* renamed from: a */
    private int m30563a(String str) {
        int i = 0;
        int i2 = this.f8493f.getInt(str, 0);
        if (i2 != Integer.MAX_VALUE) {
            i = i2 + 1;
        }
        m30562a(str, i);
        return i2;
    }

    /* renamed from: a */
    private void m30562a(String str, int i) {
        this.f8493f.edit().putInt(str, i).apply();
    }

    /* renamed from: b */
    private void m30561b() {
        if (!this.f8494g) {
            this.f8493f = this.f8492e.getSharedPreferences(f8489b, 0);
            this.f8494g = true;
        }
    }
}

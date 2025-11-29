package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import androidx.p004a.p005a.p008c.Function;
import androidx.p046h.p047a.SupportSQLiteDatabase;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabaseMigrations;
import androidx.work.impl.p066b.Preference;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.utils.f */
/* loaded from: classes.dex */
public class PreferenceUtils {

    /* renamed from: a */
    public static final String f9976a = "androidx.work.util.preferences";

    /* renamed from: b */
    public static final String f9977b = "last_cancel_all_time_ms";

    /* renamed from: c */
    public static final String f9978c = "reschedule_needed";

    /* renamed from: d */
    private final WorkDatabase f9979d;

    public PreferenceUtils(@NonNull WorkDatabase workDatabase) {
        this.f9979d = workDatabase;
    }

    /* renamed from: a */
    public long m34468a() {
        Long a = this.f9979d.mo34834j().mo34777a(f9977b);
        if (a != null) {
            return a.longValue();
        }
        return 0L;
    }

    @NonNull
    /* renamed from: b */
    public LiveData<Long> m34464b() {
        return Transformations.m37117a(this.f9979d.mo34834j().mo34776b(f9977b), new Function<Long, Long>() { // from class: androidx.work.impl.utils.f.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public Long mo34461a(Long l) {
                return Long.valueOf(l != null ? l.longValue() : 0L);
            }
        });
    }

    /* renamed from: a */
    public void m34467a(long j) {
        this.f9979d.mo34834j().mo34779a(new Preference(f9977b, j));
    }

    /* renamed from: c */
    public boolean m34463c() {
        Long a = this.f9979d.mo34834j().mo34777a(f9978c);
        return a != null && a.longValue() == 1;
    }

    /* renamed from: a */
    public void m34465a(boolean z) {
        this.f9979d.mo34834j().mo34779a(new Preference(f9978c, z));
    }

    /* renamed from: a */
    public static void m34466a(@NonNull Context context, @NonNull SupportSQLiteDatabase cVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f9976a, 0);
        if (sharedPreferences.contains(f9978c) || sharedPreferences.contains(f9977b)) {
            long j = 0;
            long j2 = sharedPreferences.getLong(f9977b, 0L);
            if (sharedPreferences.getBoolean(f9978c, false)) {
                j = 1;
            }
            cVar.mo37286a();
            try {
                cVar.mo37268b(WorkDatabaseMigrations.f9838l, new Object[]{f9977b, Long.valueOf(j2)});
                cVar.mo37268b(WorkDatabaseMigrations.f9838l, new Object[]{f9978c, Long.valueOf(j)});
                sharedPreferences.edit().clear().apply();
                cVar.mo37263d();
            } finally {
                cVar.mo37267c();
            }
        }
    }
}

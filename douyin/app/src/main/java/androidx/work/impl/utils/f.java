package androidx.work.impl.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.r;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.h;
import androidx.work.impl.n.d;
import b.k.a.c;

/* compiled from: PreferenceUtils.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class f {

    /* renamed from: b  reason: collision with root package name */
    public static final String f2365b = "androidx.work.util.preferences";

    /* renamed from: c  reason: collision with root package name */
    public static final String f2366c = "last_cancel_all_time_ms";

    /* renamed from: d  reason: collision with root package name */
    public static final String f2367d = "reschedule_needed";

    /* renamed from: a  reason: collision with root package name */
    private final WorkDatabase f2368a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PreferenceUtils.java */
    /* loaded from: classes.dex */
    public class a implements b.a.a.d.a<Long, Long> {
        a() {
        }

        public Long a(Long l) {
            return Long.valueOf(l != null ? l.longValue() : 0L);
        }
    }

    public f(@NonNull WorkDatabase workDatabase) {
        this.f2368a = workDatabase;
    }

    public long a() {
        Long b2 = this.f2368a.b().b(f2366c);
        if (b2 != null) {
            return b2.longValue();
        }
        return 0L;
    }

    @NonNull
    public LiveData<Long> b() {
        return r.a(this.f2368a.b().a(f2366c), new a());
    }

    public boolean c() {
        Long b2 = this.f2368a.b().b(f2367d);
        return b2 != null && b2.longValue() == 1;
    }

    public void a(long j) {
        this.f2368a.b().a(new d(f2366c, j));
    }

    public void a(boolean z) {
        this.f2368a.b().a(new d(f2367d, z));
    }

    public static void a(@NonNull Context context, @NonNull c cVar) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(f2365b, 0);
        if (sharedPreferences.contains(f2367d) || sharedPreferences.contains(f2366c)) {
            long j = 0;
            long j2 = sharedPreferences.getLong(f2366c, 0L);
            if (sharedPreferences.getBoolean(f2367d, false)) {
                j = 1;
            }
            cVar.C();
            try {
                cVar.b(h.u, new Object[]{f2366c, Long.valueOf(j2)});
                cVar.b(h.u, new Object[]{f2367d, Long.valueOf(j)});
                sharedPreferences.edit().clear().apply();
                cVar.I();
            } finally {
                cVar.N();
            }
        }
    }
}

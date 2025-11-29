package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.e;
import androidx.work.impl.n.r;
import androidx.work.j;

/* compiled from: SystemAlarmScheduler.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class f implements e {
    private static final String p0 = j.a("SystemAlarmScheduler");
    private final Context o0;

    public f(@NonNull Context context) {
        this.o0 = context.getApplicationContext();
    }

    @Override // androidx.work.impl.e
    public void a(@NonNull r... rVarArr) {
        for (r rVar : rVarArr) {
            a(rVar);
        }
    }

    @Override // androidx.work.impl.e
    public boolean a() {
        return true;
    }

    @Override // androidx.work.impl.e
    public void a(@NonNull String str) {
        this.o0.startService(b.c(this.o0, str));
    }

    private void a(@NonNull r rVar) {
        j.a().a(p0, String.format("Scheduling work with workSpecId %s", rVar.f2308a), new Throwable[0]);
        this.o0.startService(b.b(this.o0, rVar.f2308a));
    }
}

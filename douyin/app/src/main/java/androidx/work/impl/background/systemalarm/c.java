package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.impl.background.systemalarm.e;
import androidx.work.impl.m.d;
import androidx.work.impl.n.r;
import androidx.work.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ConstraintsCommandHandler.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class c {
    private static final String e = j.a("ConstraintsCmdHandler");

    /* renamed from: a  reason: collision with root package name */
    private final Context f2208a;

    /* renamed from: b  reason: collision with root package name */
    private final int f2209b;

    /* renamed from: c  reason: collision with root package name */
    private final e f2210c;

    /* renamed from: d  reason: collision with root package name */
    private final d f2211d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(@NonNull Context context, int i, @NonNull e eVar) {
        this.f2208a = context;
        this.f2209b = i;
        this.f2210c = eVar;
        this.f2211d = new d(this.f2208a, this.f2210c.c(), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public void a() {
        List<r> c2 = this.f2210c.d().k().g().c();
        ConstraintProxy.a(this.f2208a, c2);
        this.f2211d.a(c2);
        ArrayList<r> arrayList = new ArrayList(c2.size());
        long currentTimeMillis = System.currentTimeMillis();
        for (r rVar : c2) {
            String str = rVar.f2308a;
            if (currentTimeMillis >= rVar.a() && (!rVar.b() || this.f2211d.a(str))) {
                arrayList.add(rVar);
            }
        }
        for (r rVar2 : arrayList) {
            String str2 = rVar2.f2308a;
            Intent a2 = b.a(this.f2208a, str2);
            j.a().a(e, String.format("Creating a delay_met command for workSpec with id (%s)", str2), new Throwable[0]);
            e eVar = this.f2210c;
            eVar.a(new e.b(eVar, a2, this.f2209b));
        }
        this.f2211d.a();
    }
}

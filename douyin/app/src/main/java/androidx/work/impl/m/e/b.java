package androidx.work.impl.m.e;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.impl.m.g.g;
import androidx.work.impl.n.r;
import androidx.work.impl.utils.t.a;

/* compiled from: BatteryNotLowController.java */
/* loaded from: classes.dex */
public class b extends c<Boolean> {
    public b(Context context, a aVar) {
        super(g.a(context, aVar).b());
    }

    @Override // androidx.work.impl.m.e.c
    boolean a(@NonNull r rVar) {
        return rVar.j.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean b(@NonNull Boolean bool) {
        return !bool.booleanValue();
    }
}

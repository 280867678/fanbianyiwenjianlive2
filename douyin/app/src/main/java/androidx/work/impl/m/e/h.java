package androidx.work.impl.m.e;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.impl.m.g.g;
import androidx.work.impl.n.r;
import androidx.work.impl.utils.t.a;

/* compiled from: StorageNotLowController.java */
/* loaded from: classes.dex */
public class h extends c<Boolean> {
    public h(@NonNull Context context, @NonNull a aVar) {
        super(g.a(context, aVar).d());
    }

    @Override // androidx.work.impl.m.e.c
    boolean a(@NonNull r rVar) {
        return rVar.j.i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean b(@NonNull Boolean bool) {
        return !bool.booleanValue();
    }
}

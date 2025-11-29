package androidx.work.impl.m.e;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.impl.m.b;
import androidx.work.impl.n.r;
import androidx.work.impl.utils.t.a;

/* compiled from: NetworkUnmeteredController.java */
/* loaded from: classes.dex */
public class g extends c<b> {
    public g(@NonNull Context context, @NonNull a aVar) {
        super(androidx.work.impl.m.g.g.a(context, aVar).c());
    }

    @Override // androidx.work.impl.m.e.c
    boolean a(@NonNull r rVar) {
        return rVar.j.b() == NetworkType.UNMETERED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean b(@NonNull b bVar) {
        return !bVar.a() || bVar.b();
    }
}

package androidx.work.impl.m.e;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.impl.m.b;
import androidx.work.impl.m.g.g;
import androidx.work.impl.n.r;
import androidx.work.impl.utils.t.a;

/* compiled from: NetworkConnectedController.java */
/* loaded from: classes.dex */
public class d extends c<b> {
    public d(Context context, a aVar) {
        super(g.a(context, aVar).c());
    }

    @Override // androidx.work.impl.m.e.c
    boolean a(@NonNull r rVar) {
        return rVar.j.b() == NetworkType.CONNECTED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean b(@NonNull b bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            return !bVar.a() || !bVar.d();
        }
        return !bVar.a();
    }
}

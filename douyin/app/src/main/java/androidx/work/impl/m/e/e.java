package androidx.work.impl.m.e;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.impl.m.b;
import androidx.work.impl.m.g.g;
import androidx.work.impl.n.r;
import androidx.work.impl.utils.t.a;
import androidx.work.j;

/* compiled from: NetworkMeteredController.java */
/* loaded from: classes.dex */
public class e extends c<b> {
    private static final String e = j.a("NetworkMeteredCtrlr");

    public e(Context context, a aVar) {
        super(g.a(context, aVar).c());
    }

    @Override // androidx.work.impl.m.e.c
    boolean a(@NonNull r rVar) {
        return rVar.j.b() == NetworkType.METERED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean b(@NonNull b bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            return !bVar.a() || !bVar.b();
        }
        j.a().a(e, "Metered network constraint is not supported before API 26, only checking for connected state.", new Throwable[0]);
        return !bVar.a();
    }
}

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

/* compiled from: NetworkNotRoamingController.java */
/* loaded from: classes.dex */
public class f extends c<b> {
    private static final String e = j.a("NetworkNotRoamingCtrlr");

    public f(Context context, a aVar) {
        super(g.a(context, aVar).c());
    }

    @Override // androidx.work.impl.m.e.c
    boolean a(@NonNull r rVar) {
        return rVar.j.b() == NetworkType.NOT_ROAMING;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean b(@NonNull b bVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            return !bVar.a() || !bVar.c();
        }
        j.a().a(e, "Not-roaming network constraint is not supported before API 24, only checking for connected state.", new Throwable[0]);
        return !bVar.a();
    }
}

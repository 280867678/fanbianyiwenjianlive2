package androidx.work.impl.m.e;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.impl.m.g.g;
import androidx.work.impl.n.r;

/* compiled from: BatteryChargingController.java */
/* loaded from: classes.dex */
public class a extends c<Boolean> {
    public a(Context context, androidx.work.impl.utils.t.a aVar) {
        super(g.a(context, aVar).a());
    }

    @Override // androidx.work.impl.m.e.c
    boolean a(@NonNull r rVar) {
        return rVar.j.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean b(@NonNull Boolean bool) {
        return !bool.booleanValue();
    }
}

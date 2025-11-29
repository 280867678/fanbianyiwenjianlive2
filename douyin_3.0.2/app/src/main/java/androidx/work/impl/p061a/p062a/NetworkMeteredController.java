package androidx.work.impl.p061a.p062a;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.impl.p061a.NetworkState;
import androidx.work.impl.p061a.p063b.Trackers;
import androidx.work.impl.p064b.WorkSpec;

/* renamed from: androidx.work.impl.a.a.e */
/* loaded from: classes.dex */
public class NetworkMeteredController extends ConstraintController<NetworkState> {

    /* renamed from: a */
    private static final String f8116a = Logger.m30898a("NetworkMeteredCtrlr");

    public NetworkMeteredController(Context context) {
        super(Trackers.m30828a(context).m30825c());
    }

    @Override // androidx.work.impl.p061a.p062a.ConstraintController
    /* renamed from: a */
    boolean mo30852a(@NonNull WorkSpec jVar) {
        return jVar.f8181k.m30972a() == NetworkType.METERED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo30850b(@NonNull NetworkState bVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            return !bVar.m30849a() || !bVar.m30847c();
        }
        Logger.m30900a().mo30896b(f8116a, "Metered network constraint is not supported before API 26, only checking for connected state.", new Throwable[0]);
        return !bVar.m30849a();
    }
}

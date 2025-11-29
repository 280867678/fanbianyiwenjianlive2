package androidx.work.impl.p063a.p064a;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.Logger;
import androidx.work.NetworkType;
import androidx.work.impl.p063a.NetworkState;
import androidx.work.impl.p063a.p065b.Trackers;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.p069b.AbstractC1391a;

/* renamed from: androidx.work.impl.a.a.f */
/* loaded from: classes.dex */
public class NetworkNotRoamingController extends ConstraintController<NetworkState> {

    /* renamed from: a */
    private static final String f9513a = Logger.m34417a("NetworkNotRoamingCtrlr");

    public NetworkNotRoamingController(Context context, AbstractC1391a aVar) {
        super(Trackers.m34795a(context, aVar).m34792c());
    }

    @Override // androidx.work.impl.p063a.p064a.ConstraintController
    /* renamed from: a */
    boolean mo34819a(@NonNull WorkSpec rVar) {
        return rVar.f9596k.m34944a() == NetworkType.NOT_ROAMING;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo34817b(@NonNull NetworkState bVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            return !bVar.m34816a() || !bVar.m34813d();
        }
        Logger.m34419a().mo34415b(f9513a, "Not-roaming network constraint is not supported before API 24, only checking for connected state.", new Throwable[0]);
        return !bVar.m34816a();
    }
}

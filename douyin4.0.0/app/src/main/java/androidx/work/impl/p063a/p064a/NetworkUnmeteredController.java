package androidx.work.impl.p063a.p064a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.NetworkType;
import androidx.work.impl.p063a.NetworkState;
import androidx.work.impl.p063a.p065b.Trackers;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.p069b.AbstractC1391a;

/* renamed from: androidx.work.impl.a.a.g */
/* loaded from: classes.dex */
public class NetworkUnmeteredController extends ConstraintController<NetworkState> {
    public NetworkUnmeteredController(@NonNull Context context, @NonNull AbstractC1391a aVar) {
        super(Trackers.m34795a(context, aVar).m34792c());
    }

    @Override // androidx.work.impl.p063a.p064a.ConstraintController
    /* renamed from: a */
    boolean mo34819a(@NonNull WorkSpec rVar) {
        return rVar.f9596k.m34944a() == NetworkType.UNMETERED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo34817b(@NonNull NetworkState bVar) {
        return !bVar.m34816a() || bVar.m34814c();
    }
}

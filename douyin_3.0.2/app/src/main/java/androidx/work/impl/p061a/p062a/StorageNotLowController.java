package androidx.work.impl.p061a.p062a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.impl.p061a.p063b.Trackers;
import androidx.work.impl.p064b.WorkSpec;

/* renamed from: androidx.work.impl.a.a.h */
/* loaded from: classes.dex */
public class StorageNotLowController extends ConstraintController<Boolean> {
    public StorageNotLowController(Context context) {
        super(Trackers.m30828a(context).m30824d());
    }

    @Override // androidx.work.impl.p061a.p062a.ConstraintController
    /* renamed from: a */
    boolean mo30852a(@NonNull WorkSpec jVar) {
        return jVar.f8181k.m30960e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo30850b(@NonNull Boolean bool) {
        return !bool.booleanValue();
    }
}

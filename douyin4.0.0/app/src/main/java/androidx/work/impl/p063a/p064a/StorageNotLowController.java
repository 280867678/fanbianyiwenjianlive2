package androidx.work.impl.p063a.p064a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.impl.p063a.p065b.Trackers;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.p069b.AbstractC1391a;

/* renamed from: androidx.work.impl.a.a.h */
/* loaded from: classes.dex */
public class StorageNotLowController extends ConstraintController<Boolean> {
    public StorageNotLowController(@NonNull Context context, @NonNull AbstractC1391a aVar) {
        super(Trackers.m34795a(context, aVar).m34791d());
    }

    @Override // androidx.work.impl.p063a.p064a.ConstraintController
    /* renamed from: a */
    boolean mo34819a(@NonNull WorkSpec rVar) {
        return rVar.f9596k.m34932e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo34817b(@NonNull Boolean bool) {
        return !bool.booleanValue();
    }
}

package tencent.p186f7;

import android.app.PendingIntent;
import android.os.Bundle;
import tencent.p090c7.C1255b;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.k */
/* loaded from: classes.dex */
public abstract class AbstractC1887k extends AbstractC1896t<Boolean> {

    /* renamed from: d */
    public final int f9016d;

    /* renamed from: e */
    public final Bundle f9017e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC1864b f9018f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1887k(AbstractC1864b bVar, int i, Bundle bundle) {
        super(bVar, Boolean.TRUE);
        this.f9018f = bVar;
        this.f9016d = i;
        this.f9017e = bundle;
    }

    @Override // tencent.p186f7.AbstractC1896t
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo8660a(Boolean bool) {
        PendingIntent pendingIntent = null;
        if (this.f9016d != 0) {
            this.f9018f.m8675i(1, null);
            Bundle bundle = this.f9017e;
            if (bundle != null) {
                pendingIntent = (PendingIntent) bundle.getParcelable("pendingIntent");
            }
            mo8656d(new C1255b(this.f9016d, pendingIntent));
        } else if (!mo8655e()) {
            this.f9018f.m8675i(1, null);
            mo8656d(new C1255b(8, null));
        }
    }

    @Override // tencent.p186f7.AbstractC1896t
    /* renamed from: b */
    public final void mo8659b() {
    }

    /* renamed from: d */
    public abstract void mo8656d(C1255b bVar);

    /* renamed from: e */
    public abstract boolean mo8655e();
}

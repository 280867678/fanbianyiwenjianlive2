package tencent.p186f7;

import java.util.Objects;
import tencent.p090c7.C1255b;
import tencent.p186f7.AbstractC1864b;

/* compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* renamed from: tencent.f7.x */
/* loaded from: classes.dex */
public final class C1900x extends AbstractC1887k {

    /* renamed from: g */
    public final /* synthetic */ AbstractC1864b f9034g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1900x(AbstractC1864b bVar, int i) {
        super(bVar, i, null);
        this.f9034g = bVar;
    }

    @Override // tencent.p186f7.AbstractC1887k
    /* renamed from: d */
    public final void mo8656d(C1255b bVar) {
        Objects.requireNonNull(this.f9034g);
        ((AbstractC1864b.C1868d) this.f9034g.f8953i).m8674a(bVar);
        Objects.requireNonNull(this.f9034g);
        System.currentTimeMillis();
    }

    @Override // tencent.p186f7.AbstractC1887k
    /* renamed from: e */
    public final boolean mo8655e() {
        ((AbstractC1864b.C1868d) this.f9034g.f8953i).m8674a(C1255b.f6594e);
        return true;
    }
}

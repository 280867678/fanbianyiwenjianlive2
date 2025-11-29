package com.asha.vrlib.plugins;

import android.content.Context;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.C3328d;
import com.asha.vrlib.C3388f;
import com.asha.vrlib.C3390h;
import com.asha.vrlib.common.C3323b;
import com.asha.vrlib.p099b.AbstractC3300k;
import com.asha.vrlib.p099b.C3297h;
import com.asha.vrlib.p101c.AbstractC3312a;
import com.asha.vrlib.p102d.p105c.C3366h;
import com.asha.vrlib.p106e.AbstractC3386c;
import java.util.List;

/* renamed from: com.asha.vrlib.plugins.g */
/* loaded from: classes2.dex */
public class C3437g extends AbstractC3430b {

    /* renamed from: a */
    private C3328d f10264a;

    /* renamed from: b */
    private AbstractC3386c f10265b;

    /* renamed from: c */
    private C3366h f10266c;

    /* renamed from: d */
    private C3388f f10267d;

    /* renamed from: e */
    private C3390h f10268e;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: c */
    public boolean mo60440c() {
        return false;
    }

    public C3437g(C3297h hVar) {
        this.f10265b = hVar.m60990a();
        this.f10264a = new C3328d(hVar.m60984b());
        this.f10266c = hVar.m60983c();
        this.f10267d = hVar.m60982d();
        this.f10268e = hVar.m60981e();
    }

    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: b */
    public void mo60431b(Context context) {
        this.f10264a.m60851a(context);
        this.f10265b.mo60726f();
    }

    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: a */
    public void mo60446a(int i, int i2) {
        List<C3285b> f = this.f10266c.m60776f();
        if (f != null) {
            for (C3285b bVar : f) {
                if (this.f10267d.m60699q()) {
                    bVar.m61102a(this.f10267d);
                }
                bVar.m61101a(this.f10268e);
            }
            this.f10267d.m60698r();
        }
    }

    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: a */
    public void mo60433a(int i, int i2, int i3, C3285b bVar) {
        AbstractC3312a b = this.f10266c.mo60770b();
        if (b != null) {
            bVar.m61104a(i2, i3);
            this.f10264a.m60852a();
            C3323b.m60876a("MDPanoramaPlugin mProgram use");
            this.f10265b.mo60732a(this.f10264a);
            b.mo60893a(this.f10264a, i);
            b.mo60899b(this.f10264a, i);
            bVar.m61099c();
            bVar.m61103a(this.f10264a, mo60453b());
            b.m60902c();
        }
    }

    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: a */
    public void mo60447a() {
        this.f10265b = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: b */
    public AbstractC3300k mo60453b() {
        return this.f10266c.mo60767l_();
    }
}

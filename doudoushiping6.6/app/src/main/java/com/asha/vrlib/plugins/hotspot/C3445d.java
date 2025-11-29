package com.asha.vrlib.plugins.hotspot;

import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.C3408l;
import com.asha.vrlib.p099b.C3296g;
import com.asha.vrlib.p106e.AbstractC3386c;
import com.asha.vrlib.p106e.C3377a;

/* renamed from: com.asha.vrlib.plugins.hotspot.d */
/* loaded from: classes2.dex */
public class C3445d extends AbstractC3441b {

    /* renamed from: b */
    private static final String f10289b = "MDSimplePlugin";

    /* renamed from: c */
    private SparseArray<Uri> f10290c;

    /* renamed from: d */
    private int f10291d = 0;

    /* renamed from: e */
    private int f10292e = 0;

    /* renamed from: f */
    private C3408l.AbstractC3423k f10293f;

    /* renamed from: g */
    private AbstractC3386c f10294g;

    public C3445d(C3296g gVar) {
        super(gVar.f9860a);
        this.f10293f = gVar.f9864e;
        this.f10290c = gVar.f9861b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3441b, com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: b */
    public void mo60431b(Context context) {
        super.mo60431b(context);
        this.f10294g = new C3377a(new C3408l.AbstractC3417e() { // from class: com.asha.vrlib.plugins.hotspot.d.1
            @Override // com.asha.vrlib.C3408l.AbstractC3417e
            /* renamed from: a */
            public void mo60428a(C3377a.AbstractC3380b bVar) {
                Uri uri = (Uri) C3445d.this.f10290c.get(C3445d.this.f10292e);
                if (uri != null) {
                    C3445d.this.f10293f.m60477a(uri, bVar);
                }
            }
        });
        this.f10294g.mo60726f();
    }

    @Override // com.asha.vrlib.plugins.hotspot.AbstractC3441b, com.asha.vrlib.plugins.AbstractC3430b
    /* renamed from: a */
    public void mo60433a(int i, int i2, int i3, C3285b bVar) {
        AbstractC3386c cVar = this.f10294g;
        if (cVar != null) {
            int i4 = this.f10291d;
            if (i4 != this.f10292e) {
                this.f10292e = i4;
                cVar.mo60731b();
            }
            this.f10294g.mo60732a(this.f10278a);
            if (this.f10294g.mo60729c()) {
                super.mo60433a(i, i2, i3, bVar);
            }
        }
    }

    /* renamed from: a */
    public void m60434a(int i) {
        this.f10291d = i;
    }
}

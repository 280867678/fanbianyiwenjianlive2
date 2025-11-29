package com.tencent.liteav.p374e;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.liteav.p372c.C12572h;
import com.tencent.liteav.p372c.C12575k;
import com.tencent.liteav.p378i.C12769b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tencent.liteav.e.ag */
/* loaded from: classes5.dex */
public class C12619ag extends AbstractC12628e {

    /* renamed from: n */
    private C12769b.AbstractC12770a f43561n;

    /* renamed from: p */
    private AbstractC12655s f43563p = new AbstractC12655s() { // from class: com.tencent.liteav.e.ag.1
        @Override // com.tencent.liteav.p374e.AbstractC12655s
        /* renamed from: a */
        public void mo29048a(int i, long j, Bitmap bitmap) {
            if (C12619ag.this.f43561n != null) {
                C12619ag.this.f43561n.mo26410a(i, j / 1000, bitmap);
            }
        }
    };

    /* renamed from: o */
    private ArrayList<Long> f43562o = new ArrayList<>();

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    protected int mo28996a(int i, int i2, int i3, long j) {
        return i;
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    protected void mo28995a(long j) {
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: d */
    protected void mo28990d() {
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: e */
    protected void mo28989e() {
    }

    public C12619ag(Context context) {
        super(context);
        this.f43637c = new C12618af();
        this.f43640f.m28804a(this.f43563p);
    }

    /* renamed from: a */
    public void m29200a(C12769b.AbstractC12770a aVar) {
        this.f43561n = aVar;
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: a */
    public void mo28997a() {
        m29126a(C12575k.m29418a().f43382a);
        m29196f();
        super.mo28997a();
    }

    /* renamed from: f */
    protected void m29196f() {
        C12572h.m29476a().m29472a(this.f43562o);
        this.f43637c.m29158a(C12572h.m29476a().m29470b());
    }

    /* renamed from: a */
    public void m29202a(int i) {
        C12572h.m29476a().m29475a(i);
    }

    /* renamed from: b */
    public void m29198b(int i) {
        C12572h.m29476a().m29469b(i);
    }

    /* renamed from: a */
    public void m29199a(List<Long> list) {
        this.f43562o.clear();
        for (int i = 0; i < list.size(); i++) {
            this.f43562o.add(Long.valueOf(list.get(i).longValue() * 1000));
        }
    }

    @Override // com.tencent.liteav.p374e.AbstractC12628e
    /* renamed from: c */
    public void mo29053c() {
        super.mo29053c();
        this.f43562o.clear();
        this.f43563p = null;
    }

    /* renamed from: b */
    public void m29197b(boolean z) {
        if (this.f43637c != null) {
            this.f43637c.mo29047a(z);
        }
    }
}

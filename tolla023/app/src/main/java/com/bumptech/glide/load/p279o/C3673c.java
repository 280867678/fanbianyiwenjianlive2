package com.bumptech.glide.load.p279o;

import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.p279o.AbstractC3686f;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import java.io.File;
import java.util.List;

/* renamed from: com.bumptech.glide.load.o.c */
/* loaded from: classes.dex */
class C3673c implements AbstractC3686f, AbstractC3576d.AbstractC3577a<Object> {

    /* renamed from: a */
    private final List<AbstractC3610g> f14360a;

    /* renamed from: b */
    private final C3688g<?> f14361b;

    /* renamed from: c */
    private final AbstractC3686f.AbstractC3687a f14362c;

    /* renamed from: d */
    private int f14363d;

    /* renamed from: e */
    private AbstractC3610g f14364e;

    /* renamed from: f */
    private List<AbstractC3780n<File, ?>> f14365f;

    /* renamed from: g */
    private int f14366g;

    /* renamed from: h */
    private volatile AbstractC3780n.C3781a<?> f14367h;

    /* renamed from: i */
    private File f14368i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3673c(C3688g<?> c3688g, AbstractC3686f.AbstractC3687a abstractC3687a) {
        this(c3688g.m14700c(), c3688g, abstractC3687a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3673c(List<AbstractC3610g> list, C3688g<?> c3688g, AbstractC3686f.AbstractC3687a abstractC3687a) {
        this.f14363d = -1;
        this.f14360a = list;
        this.f14361b = c3688g;
        this.f14362c = abstractC3687a;
    }

    /* renamed from: a */
    private boolean m14719a() {
        return this.f14366g < this.f14365f.size();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f
    /* renamed from: b */
    public boolean mo14562b() {
        while (true) {
            boolean z = false;
            if (this.f14365f != null && m14719a()) {
                this.f14367h = null;
                while (!z && m14719a()) {
                    List<AbstractC3780n<File, ?>> list = this.f14365f;
                    int i = this.f14366g;
                    this.f14366g = i + 1;
                    this.f14367h = list.get(i).mo8352b(this.f14368i, this.f14361b.m14684s(), this.f14361b.m14697f(), this.f14361b.m14692k());
                    if (this.f14367h != null && this.f14361b.m14683t(this.f14367h.f14634c.mo8356a())) {
                        this.f14367h.f14634c.mo8354e(this.f14361b.m14691l(), this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.f14363d + 1;
            this.f14363d = i2;
            if (i2 >= this.f14360a.size()) {
                return false;
            }
            AbstractC3610g abstractC3610g = this.f14360a.get(this.f14363d);
            File mo14743b = this.f14361b.m14699d().mo14743b(new C3684d(abstractC3610g, this.f14361b.m14688o()));
            this.f14368i = mo14743b;
            if (mo14743b != null) {
                this.f14364e = abstractC3610g;
                this.f14365f = this.f14361b.m14693j(mo14743b);
                this.f14366g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d.AbstractC3577a
    /* renamed from: c */
    public void mo14503c(Exception exc) {
        this.f14362c.mo14563a(this.f14364e, exc, this.f14367h.f14634c, EnumC3568a.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f
    public void cancel() {
        AbstractC3780n.C3781a<?> c3781a = this.f14367h;
        if (c3781a != null) {
            c3781a.f14634c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d.AbstractC3577a
    /* renamed from: d */
    public void mo14502d(Object obj) {
        this.f14362c.mo14560d(this.f14364e, obj, this.f14367h.f14634c, EnumC3568a.DATA_DISK_CACHE, this.f14364e);
    }
}

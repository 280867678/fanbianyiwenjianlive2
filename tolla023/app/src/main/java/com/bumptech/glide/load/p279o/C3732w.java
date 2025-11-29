package com.bumptech.glide.load.p279o;

import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.p279o.AbstractC3686f;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import java.io.File;
import java.util.List;

/* renamed from: com.bumptech.glide.load.o.w */
/* loaded from: classes.dex */
class C3732w implements AbstractC3686f, AbstractC3576d.AbstractC3577a<Object> {

    /* renamed from: a */
    private final AbstractC3686f.AbstractC3687a f14559a;

    /* renamed from: b */
    private final C3688g<?> f14560b;

    /* renamed from: c */
    private int f14561c;

    /* renamed from: d */
    private int f14562d = -1;

    /* renamed from: e */
    private AbstractC3610g f14563e;

    /* renamed from: f */
    private List<AbstractC3780n<File, ?>> f14564f;

    /* renamed from: g */
    private int f14565g;

    /* renamed from: h */
    private volatile AbstractC3780n.C3781a<?> f14566h;

    /* renamed from: i */
    private File f14567i;

    /* renamed from: j */
    private C3733x f14568j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3732w(C3688g<?> c3688g, AbstractC3686f.AbstractC3687a abstractC3687a) {
        this.f14560b = c3688g;
        this.f14559a = abstractC3687a;
    }

    /* renamed from: a */
    private boolean m14566a() {
        return this.f14565g < this.f14564f.size();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f
    /* renamed from: b */
    public boolean mo14562b() {
        List<AbstractC3610g> m14700c = this.f14560b.m14700c();
        boolean z = false;
        if (m14700c.isEmpty()) {
            return false;
        }
        List<Class<?>> m14690m = this.f14560b.m14690m();
        if (m14690m.isEmpty()) {
            if (File.class.equals(this.f14560b.m14686q())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f14560b.m14694i() + " to " + this.f14560b.m14686q());
        }
        while (true) {
            if (this.f14564f != null && m14566a()) {
                this.f14566h = null;
                while (!z && m14566a()) {
                    List<AbstractC3780n<File, ?>> list = this.f14564f;
                    int i = this.f14565g;
                    this.f14565g = i + 1;
                    this.f14566h = list.get(i).mo8352b(this.f14567i, this.f14560b.m14684s(), this.f14560b.m14697f(), this.f14560b.m14692k());
                    if (this.f14566h != null && this.f14560b.m14683t(this.f14566h.f14634c.mo8356a())) {
                        this.f14566h.f14634c.mo8354e(this.f14560b.m14691l(), this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.f14562d + 1;
            this.f14562d = i2;
            if (i2 >= m14690m.size()) {
                int i3 = this.f14561c + 1;
                this.f14561c = i3;
                if (i3 >= m14700c.size()) {
                    return false;
                }
                this.f14562d = 0;
            }
            AbstractC3610g abstractC3610g = m14700c.get(this.f14561c);
            Class<?> cls = m14690m.get(this.f14562d);
            this.f14568j = new C3733x(this.f14560b.m14701b(), abstractC3610g, this.f14560b.m14688o(), this.f14560b.m14684s(), this.f14560b.m14697f(), this.f14560b.m14685r(cls), cls, this.f14560b.m14692k());
            File mo14743b = this.f14560b.m14699d().mo14743b(this.f14568j);
            this.f14567i = mo14743b;
            if (mo14743b != null) {
                this.f14563e = abstractC3610g;
                this.f14564f = this.f14560b.m14693j(mo14743b);
                this.f14565g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d.AbstractC3577a
    /* renamed from: c */
    public void mo14503c(Exception exc) {
        this.f14559a.mo14563a(this.f14568j, exc, this.f14566h.f14634c, EnumC3568a.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3686f
    public void cancel() {
        AbstractC3780n.C3781a<?> c3781a = this.f14566h;
        if (c3781a != null) {
            c3781a.f14634c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3576d.AbstractC3577a
    /* renamed from: d */
    public void mo14502d(Object obj) {
        this.f14559a.mo14560d(this.f14563e, obj, this.f14566h.f14634c, EnumC3568a.RESOURCE_DISK_CACHE, this.f14568j);
    }
}

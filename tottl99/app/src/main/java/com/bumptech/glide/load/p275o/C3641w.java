package com.bumptech.glide.load.p275o;

import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.p275o.AbstractC3595f;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import java.io.File;
import java.util.List;

/* renamed from: com.bumptech.glide.load.o.w */
/* loaded from: classes.dex */
class C3641w implements AbstractC3595f, AbstractC3485d.AbstractC3486a<Object> {

    /* renamed from: a */
    private final AbstractC3595f.AbstractC3596a f14380a;

    /* renamed from: b */
    private final C3597g<?> f14381b;

    /* renamed from: c */
    private int f14382c;

    /* renamed from: d */
    private int f14383d = -1;

    /* renamed from: e */
    private AbstractC3519g f14384e;

    /* renamed from: f */
    private List<AbstractC3689n<File, ?>> f14385f;

    /* renamed from: g */
    private int f14386g;

    /* renamed from: h */
    private volatile AbstractC3689n.C3690a<?> f14387h;

    /* renamed from: i */
    private File f14388i;

    /* renamed from: j */
    private C3642x f14389j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3641w(C3597g<?> c3597g, AbstractC3595f.AbstractC3596a abstractC3596a) {
        this.f14381b = c3597g;
        this.f14380a = abstractC3596a;
    }

    /* renamed from: a */
    private boolean m16410a() {
        return this.f14386g < this.f14385f.size();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f
    /* renamed from: b */
    public boolean mo13106b() {
        List<AbstractC3519g> mo13136c = this.f14381b.mo13136c();
        boolean z = false;
        if (mo13136c.isEmpty()) {
            return false;
        }
        List<Class<?>> mo13146m = this.f14381b.mo13146m();
        if (mo13146m.isEmpty()) {
            if (File.class.equals(this.f14381b.mo13150q())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f14381b.mo13142i() + " to " + this.f14381b.mo13150q());
        }
        while (true) {
            if (this.f14385f != null && m16410a()) {
                this.f14387h = null;
                while (!z && m16410a()) {
                    List<AbstractC3689n<File, ?>> list = this.f14385f;
                    int i = this.f14386g;
                    this.f14386g = i + 1;
                    this.f14387h = list.get(i).mo13256b(this.f14388i, this.f14381b.mo13152s(), this.f14381b.mo13139f(), this.f14381b.mo13144k());
                    if (this.f14387h != null && this.f14381b.mo13153t(this.f14387h.f14455c.mo12949a())) {
                        this.f14387h.f14455c.mo12958e(this.f14381b.mo13145l(), this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.f14383d + 1;
            this.f14383d = i2;
            if (i2 >= mo13146m.size()) {
                int i3 = this.f14382c + 1;
                this.f14382c = i3;
                if (i3 >= mo13136c.size()) {
                    return false;
                }
                this.f14383d = 0;
            }
            AbstractC3519g abstractC3519g = mo13136c.get(this.f14382c);
            Class<?> cls = mo13146m.get(this.f14383d);
            this.f14389j = new C3642x(this.f14381b.mo13135b(), abstractC3519g, this.f14381b.mo13148o(), this.f14381b.mo13152s(), this.f14381b.mo13139f(), this.f14381b.mo13151r(cls), cls, this.f14381b.mo13144k());
            File mo13077b = this.f14381b.mo13137d().mo13077b(this.f14389j);
            this.f14388i = mo13077b;
            if (mo13077b != null) {
                this.f14384e = abstractC3519g;
                this.f14385f = this.f14381b.mo13143j(mo13077b);
                this.f14386g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d.AbstractC3486a
    /* renamed from: c */
    public void mo12965c(Exception exc) {
        this.f14380a.mo13131a(this.f14389j, exc, this.f14387h.f14455c, EnumC3477a.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f
    public void cancel() {
        AbstractC3689n.C3690a<?> c3690a = this.f14387h;
        if (c3690a != null) {
            c3690a.f14455c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d.AbstractC3486a
    /* renamed from: d */
    public void mo12966d(Object obj) {
        this.f14380a.mo13133d(this.f14384e, obj, this.f14387h.f14455c, EnumC3477a.RESOURCE_DISK_CACHE, this.f14389j);
    }
}

package com.bumptech.glide.load.p275o;

import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.p275o.AbstractC3595f;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import java.io.File;
import java.util.List;

/* renamed from: com.bumptech.glide.load.o.c */
/* loaded from: classes.dex */
class C3582c implements AbstractC3595f, AbstractC3485d.AbstractC3486a<Object> {

    /* renamed from: a */
    private final List<AbstractC3519g> f14181a;

    /* renamed from: b */
    private final C3597g<?> f14182b;

    /* renamed from: c */
    private final AbstractC3595f.AbstractC3596a f14183c;

    /* renamed from: d */
    private int f14184d;

    /* renamed from: e */
    private AbstractC3519g f14185e;

    /* renamed from: f */
    private List<AbstractC3689n<File, ?>> f14186f;

    /* renamed from: g */
    private int f14187g;

    /* renamed from: h */
    private volatile AbstractC3689n.C3690a<?> f14188h;

    /* renamed from: i */
    private File f14189i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3582c(C3597g<?> c3597g, AbstractC3595f.AbstractC3596a abstractC3596a) {
        this(c3597g.mo13136c(), c3597g, abstractC3596a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3582c(List<AbstractC3519g> list, C3597g<?> c3597g, AbstractC3595f.AbstractC3596a abstractC3596a) {
        this.f14184d = -1;
        this.f14181a = list;
        this.f14182b = c3597g;
        this.f14183c = abstractC3596a;
    }

    /* renamed from: a */
    private boolean m16209a() {
        return this.f14187g < this.f14186f.size();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f
    /* renamed from: b */
    public boolean mo13106b() {
        while (true) {
            boolean z = false;
            if (this.f14186f != null && m16209a()) {
                this.f14188h = null;
                while (!z && m16209a()) {
                    List<AbstractC3689n<File, ?>> list = this.f14186f;
                    int i = this.f14187g;
                    this.f14187g = i + 1;
                    this.f14188h = list.get(i).mo13256b(this.f14189i, this.f14182b.mo13152s(), this.f14182b.mo13139f(), this.f14182b.mo13144k());
                    if (this.f14188h != null && this.f14182b.mo13153t(this.f14188h.f14455c.mo12949a())) {
                        this.f14188h.f14455c.mo12958e(this.f14182b.mo13145l(), this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.f14184d + 1;
            this.f14184d = i2;
            if (i2 >= this.f14181a.size()) {
                return false;
            }
            AbstractC3519g abstractC3519g = this.f14181a.get(this.f14184d);
            File mo13077b = this.f14182b.mo13137d().mo13077b(new C3593d(abstractC3519g, this.f14182b.mo13148o()));
            this.f14189i = mo13077b;
            if (mo13077b != null) {
                this.f14185e = abstractC3519g;
                this.f14186f = this.f14182b.mo13143j(mo13077b);
                this.f14187g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d.AbstractC3486a
    /* renamed from: c */
    public void mo12965c(Exception exc) {
        this.f14183c.mo13131a(this.f14185e, exc, this.f14188h.f14455c, EnumC3477a.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3595f
    public void cancel() {
        AbstractC3689n.C3690a<?> c3690a = this.f14188h;
        if (c3690a != null) {
            c3690a.f14455c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3485d.AbstractC3486a
    /* renamed from: d */
    public void mo12966d(Object obj) {
        this.f14183c.mo13133d(this.f14185e, obj, this.f14188h.f14455c, EnumC3477a.DATA_DISK_CACHE, this.f14185e);
    }
}

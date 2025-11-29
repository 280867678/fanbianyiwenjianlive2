package com.bumptech.glide.load.p274o;

import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.p274o.AbstractC3613f;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import java.io.File;
import java.util.List;

/* renamed from: com.bumptech.glide.load.o.c */
/* loaded from: classes.dex */
class C3600c implements AbstractC3613f, AbstractC3503d.AbstractC3504a<Object> {

    /* renamed from: a */
    private final List<AbstractC3537g> f14187a;

    /* renamed from: b */
    private final C3615g<?> f14188b;

    /* renamed from: c */
    private final AbstractC3613f.AbstractC3614a f14189c;

    /* renamed from: d */
    private int f14190d;

    /* renamed from: e */
    private AbstractC3537g f14191e;

    /* renamed from: f */
    private List<AbstractC3707n<File, ?>> f14192f;

    /* renamed from: g */
    private int f14193g;

    /* renamed from: h */
    private volatile AbstractC3707n.C3708a<?> f14194h;

    /* renamed from: i */
    private File f14195i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3600c(C3615g<?> c3615g, AbstractC3613f.AbstractC3614a abstractC3614a) {
        this(c3615g.m13789c(), c3615g, abstractC3614a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3600c(List<AbstractC3537g> list, C3615g<?> c3615g, AbstractC3613f.AbstractC3614a abstractC3614a) {
        this.f14190d = -1;
        this.f14187a = list;
        this.f14188b = c3615g;
        this.f14189c = abstractC3614a;
    }

    /* renamed from: a */
    private boolean m13808a() {
        return this.f14193g < this.f14192f.size();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f
    /* renamed from: b */
    public boolean mo13651b() {
        while (true) {
            boolean z = false;
            if (this.f14192f != null && m13808a()) {
                this.f14194h = null;
                while (!z && m13808a()) {
                    List<AbstractC3707n<File, ?>> list = this.f14192f;
                    int i = this.f14193g;
                    this.f14193g = i + 1;
                    this.f14194h = list.get(i).mo7543b(this.f14195i, this.f14188b.m13773s(), this.f14188b.m13786f(), this.f14188b.m13781k());
                    if (this.f14194h != null && this.f14188b.m13772t(this.f14194h.f14461c.mo7547a())) {
                        this.f14194h.f14461c.mo7545e(this.f14188b.m13780l(), this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.f14190d + 1;
            this.f14190d = i2;
            if (i2 >= this.f14187a.size()) {
                return false;
            }
            AbstractC3537g abstractC3537g = this.f14187a.get(this.f14190d);
            File mo13832b = this.f14188b.m13788d().mo13832b(new C3611d(abstractC3537g, this.f14188b.m13777o()));
            this.f14195i = mo13832b;
            if (mo13832b != null) {
                this.f14191e = abstractC3537g;
                this.f14192f = this.f14188b.m13782j(mo13832b);
                this.f14193g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d.AbstractC3504a
    /* renamed from: c */
    public void mo13592c(Exception exc) {
        this.f14189c.mo13652a(this.f14191e, exc, this.f14194h.f14461c, EnumC3495a.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f
    public void cancel() {
        AbstractC3707n.C3708a<?> c3708a = this.f14194h;
        if (c3708a != null) {
            c3708a.f14461c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d.AbstractC3504a
    /* renamed from: d */
    public void mo13591d(Object obj) {
        this.f14189c.mo13649d(this.f14191e, obj, this.f14194h.f14461c, EnumC3495a.DATA_DISK_CACHE, this.f14191e);
    }
}

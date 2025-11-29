package com.bumptech.glide.load.p274o;

import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.p274o.AbstractC3613f;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.o.w */
/* loaded from: classes.dex */
public class C3659w implements AbstractC3613f, AbstractC3503d.AbstractC3504a<Object> {

    /* renamed from: a */
    private final AbstractC3613f.AbstractC3614a f14386a;

    /* renamed from: b */
    private final C3615g<?> f14387b;

    /* renamed from: c */
    private int f14388c;

    /* renamed from: d */
    private int f14389d = -1;

    /* renamed from: e */
    private AbstractC3537g f14390e;

    /* renamed from: f */
    private List<AbstractC3707n<File, ?>> f14391f;

    /* renamed from: g */
    private int f14392g;

    /* renamed from: h */
    private volatile AbstractC3707n.C3708a<?> f14393h;

    /* renamed from: i */
    private File f14394i;

    /* renamed from: j */
    private C3660x f14395j;

    public C3659w(C3615g<?> c3615g, AbstractC3613f.AbstractC3614a abstractC3614a) {
        this.f14387b = c3615g;
        this.f14386a = abstractC3614a;
    }

    /* renamed from: a */
    private boolean m13655a() {
        return this.f14392g < this.f14391f.size();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f
    /* renamed from: b */
    public boolean mo13651b() {
        List<AbstractC3537g> m13789c = this.f14387b.m13789c();
        boolean z = false;
        if (m13789c.isEmpty()) {
            return false;
        }
        List<Class<?>> m13779m = this.f14387b.m13779m();
        if (m13779m.isEmpty()) {
            if (File.class.equals(this.f14387b.m13775q())) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f14387b.m13783i() + " to " + this.f14387b.m13775q());
        }
        while (true) {
            if (this.f14391f != null && m13655a()) {
                this.f14393h = null;
                while (!z && m13655a()) {
                    List<AbstractC3707n<File, ?>> list = this.f14391f;
                    int i = this.f14392g;
                    this.f14392g = i + 1;
                    this.f14393h = list.get(i).mo7543b(this.f14394i, this.f14387b.m13773s(), this.f14387b.m13786f(), this.f14387b.m13781k());
                    if (this.f14393h != null && this.f14387b.m13772t(this.f14393h.f14461c.mo7547a())) {
                        this.f14393h.f14461c.mo7545e(this.f14387b.m13780l(), this);
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.f14389d + 1;
            this.f14389d = i2;
            if (i2 >= m13779m.size()) {
                int i3 = this.f14388c + 1;
                this.f14388c = i3;
                if (i3 >= m13789c.size()) {
                    return false;
                }
                this.f14389d = 0;
            }
            AbstractC3537g abstractC3537g = m13789c.get(this.f14388c);
            Class<?> cls = m13779m.get(this.f14389d);
            this.f14395j = new C3660x(this.f14387b.m13790b(), abstractC3537g, this.f14387b.m13777o(), this.f14387b.m13773s(), this.f14387b.m13786f(), this.f14387b.m13774r(cls), cls, this.f14387b.m13781k());
            File mo13832b = this.f14387b.m13788d().mo13832b(this.f14395j);
            this.f14394i = mo13832b;
            if (mo13832b != null) {
                this.f14390e = abstractC3537g;
                this.f14391f = this.f14387b.m13782j(mo13832b);
                this.f14392g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d.AbstractC3504a
    /* renamed from: c */
    public void mo13592c(Exception exc) {
        this.f14386a.mo13652a(this.f14395j, exc, this.f14393h.f14461c, EnumC3495a.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3613f
    public void cancel() {
        AbstractC3707n.C3708a<?> c3708a = this.f14393h;
        if (c3708a != null) {
            c3708a.f14461c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.AbstractC3503d.AbstractC3504a
    /* renamed from: d */
    public void mo13591d(Object obj) {
        this.f14386a.mo13649d(this.f14390e, obj, this.f14393h.f14461c, EnumC3495a.RESOURCE_DISK_CACHE, this.f14395j);
    }
}

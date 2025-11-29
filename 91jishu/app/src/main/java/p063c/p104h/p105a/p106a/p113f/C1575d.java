package p063c.p104h.p105a.p106a.p113f;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p280q.p283f.AbstractC3820b;
import com.bumptech.glide.load.p280q.p286i.AbstractC3848e;
import com.github.penfeizhou.animation.gif.decode.C4240g;
import p063c.p104h.p105a.p106a.p107b.C1537a;
import p063c.p104h.p105a.p106a.p107b.p108b.C1539b;
import p063c.p104h.p105a.p106a.p110c.AbstractC1555b;
import p063c.p104h.p105a.p106a.p112e.C1569a;
import p063c.p104h.p105a.p106a.p115h.C1583a;
import p063c.p104h.p105a.p106a.p115h.p116b.C1595l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.h.a.a.f.d */
/* loaded from: classes.dex */
public class C1575d implements AbstractC3848e<AbstractC1555b, Drawable> {

    /* renamed from: c.h.a.a.f.d$a */
    /* loaded from: classes.dex */
    class C1576a extends AbstractC3820b<Drawable> {
        C1576a(Drawable drawable) {
            super(drawable);
        }

        @Override // com.bumptech.glide.load.p280q.p283f.AbstractC3820b, com.bumptech.glide.load.p274o.AbstractC3653r
        /* renamed from: a */
        public void mo13370a() {
            super.mo13370a();
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        /* renamed from: c */
        public Class<Drawable> mo13369c() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        public int getSize() {
            return 0;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        public void recycle() {
        }
    }

    /* renamed from: c.h.a.a.f.d$b */
    /* loaded from: classes.dex */
    class C1577b extends AbstractC3820b<Drawable> {
        C1577b(Drawable drawable) {
            super(drawable);
        }

        @Override // com.bumptech.glide.load.p280q.p283f.AbstractC3820b, com.bumptech.glide.load.p274o.AbstractC3653r
        /* renamed from: a */
        public void mo13370a() {
            super.mo13370a();
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        /* renamed from: c */
        public Class<Drawable> mo13369c() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        public int getSize() {
            return 0;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        public void recycle() {
        }
    }

    /* renamed from: c.h.a.a.f.d$c */
    /* loaded from: classes.dex */
    class C1578c extends AbstractC3820b<Drawable> {
        C1578c(Drawable drawable) {
            super(drawable);
        }

        @Override // com.bumptech.glide.load.p280q.p283f.AbstractC3820b, com.bumptech.glide.load.p274o.AbstractC3653r
        /* renamed from: a */
        public void mo13370a() {
            super.mo13370a();
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        /* renamed from: c */
        public Class<Drawable> mo13369c() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        public int getSize() {
            return 0;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        public void recycle() {
        }
    }

    @Override // com.bumptech.glide.load.p280q.p286i.AbstractC3848e
    /* renamed from: a */
    public AbstractC3658v<Drawable> mo13333a(AbstractC3658v<AbstractC1555b> abstractC3658v, C3542j c3542j) {
        AbstractC1555b abstractC1555b = abstractC3658v.get();
        if (abstractC1555b instanceof C1539b) {
            C1537a c1537a = new C1537a((C1539b) abstractC1555b);
            c1537a.m20445e(false);
            return new C1576a(c1537a);
        } else if (abstractC1555b instanceof C1595l) {
            C1583a c1583a = new C1583a((C1595l) abstractC1555b);
            c1583a.m20445e(false);
            return new C1577b(c1583a);
        } else if (!(abstractC1555b instanceof C4240g)) {
            return null;
        } else {
            C1569a c1569a = new C1569a((C4240g) abstractC1555b);
            c1569a.m20445e(false);
            return new C1578c(c1569a);
        }
    }
}

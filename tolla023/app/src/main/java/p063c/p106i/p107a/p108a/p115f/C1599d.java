package p063c.p106i.p107a.p108a.p115f;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p285q.p288f.AbstractC3893b;
import com.bumptech.glide.load.p285q.p291i.AbstractC3921e;
import com.github.penfeizhou.animation.gif.decode.C4313g;
import p063c.p106i.p107a.p108a.p109b.C1561a;
import p063c.p106i.p107a.p108a.p109b.p110b.C1563b;
import p063c.p106i.p107a.p108a.p112c.AbstractC1579b;
import p063c.p106i.p107a.p108a.p114e.C1593a;
import p063c.p106i.p107a.p108a.p117h.C1607a;
import p063c.p106i.p107a.p108a.p117h.p118b.C1619l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.i.a.a.f.d */
/* loaded from: classes.dex */
public class C1599d implements AbstractC3921e<AbstractC1579b, Drawable> {

    /* renamed from: c.i.a.a.f.d$a */
    /* loaded from: classes.dex */
    class C1600a extends AbstractC3893b<Drawable> {
        C1600a(Drawable drawable) {
            super(drawable);
        }

        @Override // com.bumptech.glide.load.p285q.p288f.AbstractC3893b, com.bumptech.glide.load.p279o.AbstractC3726r
        /* renamed from: a */
        public void mo14281a() {
            super.mo14281a();
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        /* renamed from: c */
        public Class<Drawable> mo14280c() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        public int getSize() {
            return 0;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        public void recycle() {
        }
    }

    /* renamed from: c.i.a.a.f.d$b */
    /* loaded from: classes.dex */
    class C1601b extends AbstractC3893b<Drawable> {
        C1601b(Drawable drawable) {
            super(drawable);
        }

        @Override // com.bumptech.glide.load.p285q.p288f.AbstractC3893b, com.bumptech.glide.load.p279o.AbstractC3726r
        /* renamed from: a */
        public void mo14281a() {
            super.mo14281a();
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        /* renamed from: c */
        public Class<Drawable> mo14280c() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        public int getSize() {
            return 0;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        public void recycle() {
        }
    }

    /* renamed from: c.i.a.a.f.d$c */
    /* loaded from: classes.dex */
    class C1602c extends AbstractC3893b<Drawable> {
        C1602c(Drawable drawable) {
            super(drawable);
        }

        @Override // com.bumptech.glide.load.p285q.p288f.AbstractC3893b, com.bumptech.glide.load.p279o.AbstractC3726r
        /* renamed from: a */
        public void mo14281a() {
            super.mo14281a();
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        /* renamed from: c */
        public Class<Drawable> mo14280c() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        public int getSize() {
            return 0;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        public void recycle() {
        }
    }

    @Override // com.bumptech.glide.load.p285q.p291i.AbstractC3921e
    /* renamed from: a */
    public AbstractC3731v<Drawable> mo14244a(AbstractC3731v<AbstractC1579b> abstractC3731v, C3615j c3615j) {
        AbstractC1579b abstractC1579b = abstractC3731v.get();
        if (abstractC1579b instanceof C1563b) {
            C1561a c1561a = new C1561a((C1563b) abstractC1579b);
            c1561a.m21452e(false);
            return new C1600a(c1561a);
        } else if (abstractC1579b instanceof C1619l) {
            C1607a c1607a = new C1607a((C1619l) abstractC1579b);
            c1607a.m21452e(false);
            return new C1601b(c1607a);
        } else if (!(abstractC1579b instanceof C4313g)) {
            return null;
        } else {
            C1593a c1593a = new C1593a((C4313g) abstractC1579b);
            c1593a.m21452e(false);
            return new C1602c(c1593a);
        }
    }
}

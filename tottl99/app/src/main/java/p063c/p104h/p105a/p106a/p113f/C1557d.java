package p063c.p104h.p105a.p106a.p113f;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p281q.p284f.AbstractC3802b;
import com.bumptech.glide.load.p281q.p287i.AbstractC3830e;
import com.github.penfeizhou.animation.gif.decode.C4218g;
import p063c.p104h.p105a.p106a.p107b.C1519a;
import p063c.p104h.p105a.p106a.p107b.p108b.C1521b;
import p063c.p104h.p105a.p106a.p110c.AbstractC1537b;
import p063c.p104h.p105a.p106a.p112e.C1551a;
import p063c.p104h.p105a.p106a.p115h.C1565a;
import p063c.p104h.p105a.p106a.p115h.p116b.C1577l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.h.a.a.f.d */
/* loaded from: classes.dex */
public class C1557d implements AbstractC3830e<AbstractC1537b, Drawable> {

    /* renamed from: c.h.a.a.f.d$a */
    /* loaded from: classes.dex */
    class C1558a extends AbstractC3802b<Drawable> {
        C1558a(Drawable drawable) {
            super(drawable);
        }

        @Override // com.bumptech.glide.load.p281q.p284f.AbstractC3802b, com.bumptech.glide.load.p275o.AbstractC3635r
        /* renamed from: a */
        public void mo6935a() {
            super.mo6935a();
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        /* renamed from: c */
        public Class<Drawable> mo6930c() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        public int getSize() {
            return 0;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        public void recycle() {
        }
    }

    /* renamed from: c.h.a.a.f.d$b */
    /* loaded from: classes.dex */
    class C1559b extends AbstractC3802b<Drawable> {
        C1559b(Drawable drawable) {
            super(drawable);
        }

        @Override // com.bumptech.glide.load.p281q.p284f.AbstractC3802b, com.bumptech.glide.load.p275o.AbstractC3635r
        /* renamed from: a */
        public void mo6935a() {
            super.mo6935a();
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        /* renamed from: c */
        public Class<Drawable> mo6930c() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        public int getSize() {
            return 0;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        public void recycle() {
        }
    }

    /* renamed from: c.h.a.a.f.d$c */
    /* loaded from: classes.dex */
    class C1560c extends AbstractC3802b<Drawable> {
        C1560c(Drawable drawable) {
            super(drawable);
        }

        @Override // com.bumptech.glide.load.p281q.p284f.AbstractC3802b, com.bumptech.glide.load.p275o.AbstractC3635r
        /* renamed from: a */
        public void mo6935a() {
            super.mo6935a();
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        /* renamed from: c */
        public Class<Drawable> mo6930c() {
            return Drawable.class;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        public int getSize() {
            return 0;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        public void recycle() {
        }
    }

    @Override // com.bumptech.glide.load.p281q.p287i.AbstractC3830e
    /* renamed from: a */
    public AbstractC3640v<Drawable> mo6934a(AbstractC3640v<AbstractC1537b> abstractC3640v, C3524j c3524j) {
        AbstractC1537b abstractC1537b = abstractC3640v.get();
        if (abstractC1537b instanceof C1521b) {
            C1519a c1519a = new C1519a((C1521b) abstractC1537b);
            c1519a.mo6867e(false);
            return new C1558a(c1519a);
        } else if (abstractC1537b instanceof C1577l) {
            C1565a c1565a = new C1565a((C1577l) abstractC1537b);
            c1565a.mo6867e(false);
            return new C1559b(c1565a);
        } else if (!(abstractC1537b instanceof C4218g)) {
            return null;
        } else {
            C1551a c1551a = new C1551a((C4218g) abstractC1537b);
            c1551a.mo6867e(false);
            return new C1560c(c1551a);
        }
    }
}

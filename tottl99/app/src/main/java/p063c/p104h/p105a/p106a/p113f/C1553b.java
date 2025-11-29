package p063c.p104h.p105a.p106a.p113f;

import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.github.penfeizhou.animation.gif.decode.C4218g;
import com.github.penfeizhou.animation.gif.decode.C4221h;
import com.github.penfeizhou.animation.p319io.C4228a;
import java.nio.ByteBuffer;
import p063c.p104h.p105a.p106a.p107b.p108b.C1521b;
import p063c.p104h.p105a.p106a.p107b.p108b.C1525d;
import p063c.p104h.p105a.p106a.p110c.AbstractC1537b;
import p063c.p104h.p105a.p106a.p114g.AbstractC1563a;
import p063c.p104h.p105a.p106a.p115h.p116b.C1577l;
import p063c.p104h.p105a.p106a.p115h.p116b.C1578m;

/* renamed from: c.h.a.a.f.b */
/* loaded from: classes.dex */
public class C1553b implements AbstractC3526l<ByteBuffer, AbstractC1537b> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.h.a.a.f.b$a */
    /* loaded from: classes.dex */
    public class C1554a extends AbstractC1563a {

        /* renamed from: a */
        final /* synthetic */ ByteBuffer f7079a;

        C1554a(ByteBuffer byteBuffer) {
            this.f7079a = byteBuffer;
        }

        @Override // p063c.p104h.p105a.p106a.p114g.AbstractC1563a
        /* renamed from: b */
        public ByteBuffer mo6928b() {
            this.f7079a.position(0);
            return this.f7079a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.h.a.a.f.b$b */
    /* loaded from: classes.dex */
    public static class C1555b implements AbstractC3640v<AbstractC1537b> {

        /* renamed from: a */
        private final AbstractC1537b f7081a;

        /* renamed from: b */
        private final int f7082b;

        C1555b(AbstractC1537b abstractC1537b, int i) {
            this.f7081a = abstractC1537b;
            this.f7082b = i;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        /* renamed from: a */
        public AbstractC1537b get() {
            return this.f7081a;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        /* renamed from: c */
        public Class<AbstractC1537b> mo6930c() {
            return AbstractC1537b.class;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        public int getSize() {
            return this.f7082b;
        }

        @Override // com.bumptech.glide.load.p275o.AbstractC3640v
        public void recycle() {
            this.f7081a.mo6907M();
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<AbstractC1537b> mo6925b(ByteBuffer byteBuffer, int i, int i2, C3524j c3524j) {
        AbstractC1537b c4218g;
        C1554a c1554a = new C1554a(byteBuffer);
        if (C1578m.m7750a(new C4228a(byteBuffer))) {
            c4218g = new C1577l(c1554a, null);
        } else if (C1525d.m7637a(new C4228a(byteBuffer))) {
            c4218g = new C1521b(c1554a, null);
        } else if (!C4221h.m18178b(new C4228a(byteBuffer))) {
            return null;
        } else {
            c4218g = new C4218g(c1554a, null);
        }
        return new C1555b(c4218g, byteBuffer.limit());
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(ByteBuffer byteBuffer, C3524j c3524j) {
        return (!((Boolean) c3524j.mo13002b(C1552a.f7077b)).booleanValue() && C1578m.m7750a(new C4228a(byteBuffer))) || (!((Boolean) c3524j.mo13002b(C1552a.f7078c)).booleanValue() && C1525d.m7637a(new C4228a(byteBuffer))) || (!((Boolean) c3524j.mo13002b(C1552a.f7076a)).booleanValue() && C4221h.m18178b(new C4228a(byteBuffer)));
    }
}

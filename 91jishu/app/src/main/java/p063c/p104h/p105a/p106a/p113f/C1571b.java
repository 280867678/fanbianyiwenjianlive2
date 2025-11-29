package p063c.p104h.p105a.p106a.p113f;

import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.github.penfeizhou.animation.gif.decode.C4240g;
import com.github.penfeizhou.animation.gif.decode.C4243h;
import com.github.penfeizhou.animation.p318io.C4250a;
import java.nio.ByteBuffer;
import p063c.p104h.p105a.p106a.p107b.p108b.C1539b;
import p063c.p104h.p105a.p106a.p107b.p108b.C1543d;
import p063c.p104h.p105a.p106a.p110c.AbstractC1555b;
import p063c.p104h.p105a.p106a.p114g.AbstractC1581a;
import p063c.p104h.p105a.p106a.p115h.p116b.C1595l;
import p063c.p104h.p105a.p106a.p115h.p116b.C1596m;

/* renamed from: c.h.a.a.f.b */
/* loaded from: classes.dex */
public class C1571b implements AbstractC3544l<ByteBuffer, AbstractC1555b> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.h.a.a.f.b$a */
    /* loaded from: classes.dex */
    public class C1572a extends AbstractC1581a {

        /* renamed from: a */
        final /* synthetic */ ByteBuffer f7085a;

        C1572a(ByteBuffer byteBuffer) {
            this.f7085a = byteBuffer;
        }

        @Override // p063c.p104h.p105a.p106a.p114g.AbstractC1581a
        /* renamed from: b */
        public ByteBuffer mo20379b() {
            this.f7085a.position(0);
            return this.f7085a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.h.a.a.f.b$b */
    /* loaded from: classes.dex */
    public static class C1573b implements AbstractC3658v<AbstractC1555b> {

        /* renamed from: a */
        private final AbstractC1555b f7087a;

        /* renamed from: b */
        private final int f7088b;

        C1573b(AbstractC1555b abstractC1555b, int i) {
            this.f7087a = abstractC1555b;
            this.f7088b = i;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        /* renamed from: a */
        public AbstractC1555b get() {
            return this.f7087a;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        /* renamed from: c */
        public Class<AbstractC1555b> mo13369c() {
            return AbstractC1555b.class;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        public int getSize() {
            return this.f7088b;
        }

        @Override // com.bumptech.glide.load.p274o.AbstractC3658v
        public void recycle() {
            this.f7087a.m20415M();
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<AbstractC1555b> mo13342b(ByteBuffer byteBuffer, int i, int i2, C3542j c3542j) {
        AbstractC1555b c4240g;
        C1572a c1572a = new C1572a(byteBuffer);
        if (C1596m.m20365a(new C4250a(byteBuffer))) {
            c4240g = new C1595l(c1572a, null);
        } else if (C1543d.m20438a(new C4250a(byteBuffer))) {
            c4240g = new C1539b(c1572a, null);
        } else if (!C4243h.m12281b(new C4250a(byteBuffer))) {
            return null;
        } else {
            c4240g = new C4240g(c1572a, null);
        }
        return new C1573b(c4240g, byteBuffer.limit());
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(ByteBuffer byteBuffer, C3542j c3542j) {
        return (!((Boolean) c3542j.m13926b(C1570a.f7083b)).booleanValue() && C1596m.m20365a(new C4250a(byteBuffer))) || (!((Boolean) c3542j.m13926b(C1570a.f7084c)).booleanValue() && C1543d.m20438a(new C4250a(byteBuffer))) || (!((Boolean) c3542j.m13926b(C1570a.f7082a)).booleanValue() && C4243h.m12281b(new C4250a(byteBuffer)));
    }
}

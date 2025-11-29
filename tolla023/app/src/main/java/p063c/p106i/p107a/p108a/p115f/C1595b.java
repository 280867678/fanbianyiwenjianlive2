package p063c.p106i.p107a.p108a.p115f;

import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.github.penfeizhou.animation.gif.decode.C4313g;
import com.github.penfeizhou.animation.gif.decode.C4316h;
import com.github.penfeizhou.animation.p323io.C4323a;
import java.nio.ByteBuffer;
import p063c.p106i.p107a.p108a.p109b.p110b.C1563b;
import p063c.p106i.p107a.p108a.p109b.p110b.C1567d;
import p063c.p106i.p107a.p108a.p112c.AbstractC1579b;
import p063c.p106i.p107a.p108a.p116g.AbstractC1605a;
import p063c.p106i.p107a.p108a.p117h.p118b.C1619l;
import p063c.p106i.p107a.p108a.p117h.p118b.C1620m;

/* renamed from: c.i.a.a.f.b */
/* loaded from: classes.dex */
public class C1595b implements AbstractC3617l<ByteBuffer, AbstractC1579b> {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.i.a.a.f.b$a */
    /* loaded from: classes.dex */
    public class C1596a extends AbstractC1605a {

        /* renamed from: a */
        final /* synthetic */ ByteBuffer f7113a;

        C1596a(ByteBuffer byteBuffer) {
            this.f7113a = byteBuffer;
        }

        @Override // p063c.p106i.p107a.p108a.p116g.AbstractC1605a
        /* renamed from: b */
        public ByteBuffer mo21386b() {
            this.f7113a.position(0);
            return this.f7113a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.f.b$b */
    /* loaded from: classes.dex */
    public static class C1597b implements AbstractC3731v<AbstractC1579b> {

        /* renamed from: a */
        private final AbstractC1579b f7115a;

        /* renamed from: b */
        private final int f7116b;

        C1597b(AbstractC1579b abstractC1579b, int i) {
            this.f7115a = abstractC1579b;
            this.f7116b = i;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        /* renamed from: a */
        public AbstractC1579b get() {
            return this.f7115a;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        /* renamed from: c */
        public Class<AbstractC1579b> mo14280c() {
            return AbstractC1579b.class;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        public int getSize() {
            return this.f7116b;
        }

        @Override // com.bumptech.glide.load.p279o.AbstractC3731v
        public void recycle() {
            this.f7115a.m21422M();
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<AbstractC1579b> mo14253b(ByteBuffer byteBuffer, int i, int i2, C3615j c3615j) {
        AbstractC1579b c4313g;
        C1596a c1596a = new C1596a(byteBuffer);
        if (C1620m.m21372a(new C4323a(byteBuffer))) {
            c4313g = new C1619l(c1596a, null);
        } else if (C1567d.m21445a(new C4323a(byteBuffer))) {
            c4313g = new C1563b(c1596a, null);
        } else if (!C4316h.m13191b(new C4323a(byteBuffer))) {
            return null;
        } else {
            c4313g = new C4313g(c1596a, null);
        }
        return new C1597b(c4313g, byteBuffer.limit());
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(ByteBuffer byteBuffer, C3615j c3615j) {
        return (!((Boolean) c3615j.m14837b(C1594a.f7111b)).booleanValue() && C1620m.m21372a(new C4323a(byteBuffer))) || (!((Boolean) c3615j.m14837b(C1594a.f7112c)).booleanValue() && C1567d.m21445a(new C4323a(byteBuffer))) || (!((Boolean) c3615j.m14837b(C1594a.f7110a)).booleanValue() && C4316h.m13191b(new C4323a(byteBuffer)));
    }
}

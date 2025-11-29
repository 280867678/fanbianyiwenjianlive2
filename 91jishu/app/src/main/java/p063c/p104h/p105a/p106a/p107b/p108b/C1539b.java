package p063c.p104h.p105a.p106a.p107b.p108b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import com.github.penfeizhou.animation.p318io.Reader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p063c.p104h.p105a.p106a.p107b.p109c.C1552a;
import p063c.p104h.p105a.p106a.p107b.p109c.C1553b;
import p063c.p104h.p105a.p106a.p110c.AbstractC1554a;
import p063c.p104h.p105a.p106a.p110c.AbstractC1555b;
import p063c.p104h.p105a.p106a.p114g.AbstractC1582b;

/* renamed from: c.h.a.a.b.b.b */
/* loaded from: classes.dex */
public class C1539b extends AbstractC1555b<C1552a, C1553b> {

    /* renamed from: v */
    private C1553b f7000v;

    /* renamed from: w */
    private int f7001w;

    /* renamed from: x */
    private final Paint f7002x;

    /* renamed from: y */
    private C1541b f7003y = new C1541b();

    /* renamed from: c.h.a.a.b.b.b$b */
    /* loaded from: classes.dex */
    public class C1541b {

        /* renamed from: a */
        byte f7004a;

        /* renamed from: b */
        Rect f7005b;

        /* renamed from: c */
        ByteBuffer f7006c;

        private C1541b() {
            C1539b.this = r1;
            this.f7005b = new Rect();
        }
    }

    public C1539b(AbstractC1582b abstractC1582b, AbstractC1555b.AbstractC1564i abstractC1564i) {
        super(abstractC1582b, abstractC1564i);
        Paint paint = new Paint();
        this.f7002x = paint;
        paint.setAntiAlias(true);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: G */
    protected void mo12291G() {
        this.f7003y.f7006c = null;
        this.f7000v = null;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: I */
    protected void mo12290I(AbstractC1554a abstractC1554a) {
        if (abstractC1554a != null && this.f7061q != null) {
            try {
                Bitmap m20421D = m20421D(this.f7061q.width() / this.f7057m, this.f7061q.height() / this.f7057m);
                Canvas canvas = this.f7059o.get(m20421D);
                if (canvas == null) {
                    canvas = new Canvas(m20421D);
                    this.f7059o.put(m20421D, canvas);
                }
                Canvas canvas2 = canvas;
                if (abstractC1554a instanceof C1542c) {
                    this.f7060p.rewind();
                    m20421D.copyPixelsFromBuffer(this.f7060p);
                    if (this.f7051g == 0) {
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else {
                        canvas2.save();
                        canvas2.clipRect(this.f7003y.f7005b);
                        C1541b c1541b = this.f7003y;
                        byte b = c1541b.f7004a;
                        if (b == 1) {
                            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                        } else if (b == 2) {
                            c1541b.f7006c.rewind();
                            m20421D.copyPixelsFromBuffer(this.f7003y.f7006c);
                        }
                        canvas2.restore();
                    }
                    if (((C1542c) abstractC1554a).f7012k == 2) {
                        C1541b c1541b2 = this.f7003y;
                        if (c1541b2.f7004a != 2) {
                            c1541b2.f7006c.rewind();
                            m20421D.copyPixelsToBuffer(this.f7003y.f7006c);
                        }
                    }
                    this.f7003y.f7004a = ((C1542c) abstractC1554a).f7012k;
                    canvas2.save();
                    if (((C1542c) abstractC1554a).f7011j == 0) {
                        int i = abstractC1554a.f7042d;
                        int i2 = this.f7057m;
                        int i3 = abstractC1554a.f7043e;
                        canvas2.clipRect(i / i2, i3 / i2, (i + abstractC1554a.f7040b) / i2, (i3 + abstractC1554a.f7041c) / i2);
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    }
                    Rect rect = this.f7003y.f7005b;
                    int i4 = abstractC1554a.f7042d;
                    int i5 = this.f7057m;
                    int i6 = abstractC1554a.f7043e;
                    rect.set(i4 / i5, i6 / i5, (i4 + abstractC1554a.f7040b) / i5, (i6 + abstractC1554a.f7041c) / i5);
                    canvas2.restore();
                }
                Bitmap m20421D2 = m20421D(abstractC1554a.f7040b, abstractC1554a.f7041c);
                m20420F(abstractC1554a.mo12300a(canvas2, this.f7002x, this.f7057m, m20421D2, mo12283y()));
                m20420F(m20421D2);
                this.f7060p.rewind();
                m20421D.copyPixelsToBuffer(this.f7060p);
                m20420F(m20421D);
            } catch (Error | Exception unused) {
            }
        }
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: O */
    public C1552a mo12284w(Reader reader) {
        return new C1552a(reader);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: P */
    public C1553b mo12283y() {
        if (this.f7000v == null) {
            this.f7000v = new C1553b();
        }
        return this.f7000v;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: Q */
    public Rect mo12292E(C1552a c1552a) {
        List<C1545e> m20437b = C1543d.m20437b(c1552a);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[0];
        Iterator<C1545e> it = m20437b.iterator();
        C1542c c1542c = null;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C1545e next = it.next();
            if (next instanceof C1538a) {
                this.f7001w = ((C1538a) next).f6999g;
                z = true;
            } else if (next instanceof C1546f) {
                c1542c = new C1542c(c1552a, (C1546f) next);
                c1542c.f7015n = arrayList;
                c1542c.f7013l = bArr;
                this.f7050f.add(c1542c);
            } else if (next instanceof C1547g) {
                if (c1542c != null) {
                    c1542c.f7014m.add(next);
                }
            } else if (next instanceof C1548h) {
                if (!z) {
                    C1551k c1551k = new C1551k(c1552a);
                    c1551k.f7040b = i;
                    c1551k.f7041c = i2;
                    this.f7050f.add(c1551k);
                    this.f7001w = 1;
                    break;
                } else if (c1542c != null) {
                    c1542c.f7014m.add(next);
                }
            } else if (next instanceof C1550j) {
                C1550j c1550j = (C1550j) next;
                i = c1550j.f7035f;
                i2 = c1550j.f7036g;
                bArr = c1550j.f7037h;
            } else if (!(next instanceof C1549i)) {
                arrayList.add(next);
            }
        }
        int i3 = i * i2;
        int i4 = this.f7057m;
        this.f7060p = ByteBuffer.allocate(((i3 / (i4 * i4)) + 1) * 4);
        C1541b c1541b = this.f7003y;
        int i5 = this.f7057m;
        c1541b.f7006c = ByteBuffer.allocate(((i3 / (i5 * i5)) + 1) * 4);
        return new Rect(0, 0, i, i2);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b
    /* renamed from: u */
    protected int mo12285u() {
        return this.f7001w;
    }
}

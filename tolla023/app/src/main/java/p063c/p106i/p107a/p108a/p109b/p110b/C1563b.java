package p063c.p106i.p107a.p108a.p109b.p110b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import com.github.penfeizhou.animation.p323io.Reader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p063c.p106i.p107a.p108a.p109b.p111c.C1576a;
import p063c.p106i.p107a.p108a.p109b.p111c.C1577b;
import p063c.p106i.p107a.p108a.p112c.AbstractC1578a;
import p063c.p106i.p107a.p108a.p112c.AbstractC1579b;
import p063c.p106i.p107a.p108a.p116g.AbstractC1606b;

/* renamed from: c.i.a.a.b.b.b */
/* loaded from: classes.dex */
public class C1563b extends AbstractC1579b<C1576a, C1577b> {

    /* renamed from: v */
    private C1577b f7028v;

    /* renamed from: w */
    private int f7029w;

    /* renamed from: x */
    private final Paint f7030x;

    /* renamed from: y */
    private C1565b f7031y = new C1565b();

    /* renamed from: c.i.a.a.b.b.b$b */
    /* loaded from: classes.dex */
    public class C1565b {

        /* renamed from: a */
        byte f7032a;

        /* renamed from: b */
        Rect f7033b;

        /* renamed from: c */
        ByteBuffer f7034c;

        private C1565b() {
            C1563b.this = r1;
            this.f7033b = new Rect();
        }
    }

    public C1563b(AbstractC1606b abstractC1606b, AbstractC1579b.AbstractC1588i abstractC1588i) {
        super(abstractC1606b, abstractC1588i);
        Paint paint = new Paint();
        this.f7030x = paint;
        paint.setAntiAlias(true);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: G */
    protected void mo13201G() {
        this.f7031y.f7034c = null;
        this.f7028v = null;
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: I */
    protected void mo13200I(AbstractC1578a abstractC1578a) {
        if (abstractC1578a != null && this.f7089q != null) {
            try {
                Bitmap m21428D = m21428D(this.f7089q.width() / this.f7085m, this.f7089q.height() / this.f7085m);
                Canvas canvas = this.f7087o.get(m21428D);
                if (canvas == null) {
                    canvas = new Canvas(m21428D);
                    this.f7087o.put(m21428D, canvas);
                }
                Canvas canvas2 = canvas;
                if (abstractC1578a instanceof C1566c) {
                    this.f7088p.rewind();
                    m21428D.copyPixelsFromBuffer(this.f7088p);
                    if (this.f7079g == 0) {
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else {
                        canvas2.save();
                        canvas2.clipRect(this.f7031y.f7033b);
                        C1565b c1565b = this.f7031y;
                        byte b = c1565b.f7032a;
                        if (b == 1) {
                            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                        } else if (b == 2) {
                            c1565b.f7034c.rewind();
                            m21428D.copyPixelsFromBuffer(this.f7031y.f7034c);
                        }
                        canvas2.restore();
                    }
                    if (((C1566c) abstractC1578a).f7040k == 2) {
                        C1565b c1565b2 = this.f7031y;
                        if (c1565b2.f7032a != 2) {
                            c1565b2.f7034c.rewind();
                            m21428D.copyPixelsToBuffer(this.f7031y.f7034c);
                        }
                    }
                    this.f7031y.f7032a = ((C1566c) abstractC1578a).f7040k;
                    canvas2.save();
                    if (((C1566c) abstractC1578a).f7039j == 0) {
                        int i = abstractC1578a.f7070d;
                        int i2 = this.f7085m;
                        int i3 = abstractC1578a.f7071e;
                        canvas2.clipRect(i / i2, i3 / i2, (i + abstractC1578a.f7068b) / i2, (i3 + abstractC1578a.f7069c) / i2);
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    }
                    Rect rect = this.f7031y.f7033b;
                    int i4 = abstractC1578a.f7070d;
                    int i5 = this.f7085m;
                    int i6 = abstractC1578a.f7071e;
                    rect.set(i4 / i5, i6 / i5, (i4 + abstractC1578a.f7068b) / i5, (i6 + abstractC1578a.f7069c) / i5);
                    canvas2.restore();
                }
                Bitmap m21428D2 = m21428D(abstractC1578a.f7068b, abstractC1578a.f7069c);
                m21427F(abstractC1578a.mo13210a(canvas2, this.f7030x, this.f7085m, m21428D2, mo13193y()));
                m21427F(m21428D2);
                this.f7088p.rewind();
                m21428D.copyPixelsToBuffer(this.f7088p);
                m21427F(m21428D);
            } catch (Error | Exception unused) {
            }
        }
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: O */
    public C1576a mo13194w(Reader reader) {
        return new C1576a(reader);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: P */
    public C1577b mo13193y() {
        if (this.f7028v == null) {
            this.f7028v = new C1577b();
        }
        return this.f7028v;
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: Q */
    public Rect mo13202E(C1576a c1576a) {
        List<C1569e> m21444b = C1567d.m21444b(c1576a);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[0];
        Iterator<C1569e> it = m21444b.iterator();
        C1566c c1566c = null;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C1569e next = it.next();
            if (next instanceof C1562a) {
                this.f7029w = ((C1562a) next).f7027g;
                z = true;
            } else if (next instanceof C1570f) {
                c1566c = new C1566c(c1576a, (C1570f) next);
                c1566c.f7043n = arrayList;
                c1566c.f7041l = bArr;
                this.f7078f.add(c1566c);
            } else if (next instanceof C1571g) {
                if (c1566c != null) {
                    c1566c.f7042m.add(next);
                }
            } else if (next instanceof C1572h) {
                if (!z) {
                    C1575k c1575k = new C1575k(c1576a);
                    c1575k.f7068b = i;
                    c1575k.f7069c = i2;
                    this.f7078f.add(c1575k);
                    this.f7029w = 1;
                    break;
                } else if (c1566c != null) {
                    c1566c.f7042m.add(next);
                }
            } else if (next instanceof C1574j) {
                C1574j c1574j = (C1574j) next;
                i = c1574j.f7063f;
                i2 = c1574j.f7064g;
                bArr = c1574j.f7065h;
            } else if (!(next instanceof C1573i)) {
                arrayList.add(next);
            }
        }
        int i3 = i * i2;
        int i4 = this.f7085m;
        this.f7088p = ByteBuffer.allocate(((i3 / (i4 * i4)) + 1) * 4);
        C1565b c1565b = this.f7031y;
        int i5 = this.f7085m;
        c1565b.f7034c = ByteBuffer.allocate(((i3 / (i5 * i5)) + 1) * 4);
        return new Rect(0, 0, i, i2);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b
    /* renamed from: u */
    protected int mo13195u() {
        return this.f7029w;
    }
}

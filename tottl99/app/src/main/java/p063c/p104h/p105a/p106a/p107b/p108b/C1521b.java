package p063c.p104h.p105a.p106a.p107b.p108b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import com.github.penfeizhou.animation.p319io.Reader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p063c.p104h.p105a.p106a.p107b.p109c.C1534a;
import p063c.p104h.p105a.p106a.p107b.p109c.C1535b;
import p063c.p104h.p105a.p106a.p110c.AbstractC1536a;
import p063c.p104h.p105a.p106a.p110c.AbstractC1537b;
import p063c.p104h.p105a.p106a.p114g.AbstractC1564b;

/* renamed from: c.h.a.a.b.b.b */
/* loaded from: classes.dex */
public class C1521b extends AbstractC1537b<C1534a, C1535b> {

    /* renamed from: v */
    private C1535b f6994v;

    /* renamed from: w */
    private int f6995w;

    /* renamed from: x */
    private final Paint f6996x;

    /* renamed from: y */
    private C1523b f6997y = new C1523b();

    /* renamed from: c.h.a.a.b.b.b$b */
    /* loaded from: classes.dex */
    public class C1523b {

        /* renamed from: a */
        byte f6998a;

        /* renamed from: b */
        Rect f6999b;

        /* renamed from: c */
        ByteBuffer f7000c;

        private C1523b() {
            C1521b.this = r1;
            this.f6999b = new Rect();
        }
    }

    public C1521b(AbstractC1564b abstractC1564b, AbstractC1537b.AbstractC1546i abstractC1546i) {
        super(abstractC1564b, abstractC1546i);
        Paint paint = new Paint();
        this.f6996x = paint;
        paint.setAntiAlias(true);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: G */
    protected void mo6882G() {
        this.f6997y.f7000c = null;
        this.f6994v = null;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: I */
    protected void mo6883I(AbstractC1536a abstractC1536a) {
        if (abstractC1536a != null && this.f7055q != null) {
            try {
                Bitmap mo6902D = mo6902D(this.f7055q.width() / this.f7051m, this.f7055q.height() / this.f7051m);
                Canvas canvas = this.f7053o.get(mo6902D);
                if (canvas == null) {
                    canvas = new Canvas(mo6902D);
                    this.f7053o.put(mo6902D, canvas);
                }
                Canvas canvas2 = canvas;
                if (abstractC1536a instanceof C1524c) {
                    this.f7054p.rewind();
                    mo6902D.copyPixelsFromBuffer(this.f7054p);
                    if (this.f7045g == 0) {
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else {
                        canvas2.save();
                        canvas2.clipRect(this.f6997y.f6999b);
                        C1523b c1523b = this.f6997y;
                        byte b = c1523b.f6998a;
                        if (b == 1) {
                            canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                        } else if (b == 2) {
                            c1523b.f7000c.rewind();
                            mo6902D.copyPixelsFromBuffer(this.f6997y.f7000c);
                        }
                        canvas2.restore();
                    }
                    if (((C1524c) abstractC1536a).f7006k == 2) {
                        C1523b c1523b2 = this.f6997y;
                        if (c1523b2.f6998a != 2) {
                            c1523b2.f7000c.rewind();
                            mo6902D.copyPixelsToBuffer(this.f6997y.f7000c);
                        }
                    }
                    this.f6997y.f6998a = ((C1524c) abstractC1536a).f7006k;
                    canvas2.save();
                    if (((C1524c) abstractC1536a).f7005j == 0) {
                        int i = abstractC1536a.f7036d;
                        int i2 = this.f7051m;
                        int i3 = abstractC1536a.f7037e;
                        canvas2.clipRect(i / i2, i3 / i2, (i + abstractC1536a.f7034b) / i2, (i3 + abstractC1536a.f7035c) / i2);
                        canvas2.drawColor(0, PorterDuff.Mode.CLEAR);
                    }
                    Rect rect = this.f6997y.f6999b;
                    int i4 = abstractC1536a.f7036d;
                    int i5 = this.f7051m;
                    int i6 = abstractC1536a.f7037e;
                    rect.set(i4 / i5, i6 / i5, (i4 + abstractC1536a.f7034b) / i5, (i6 + abstractC1536a.f7035c) / i5);
                    canvas2.restore();
                }
                Bitmap mo6902D2 = mo6902D(abstractC1536a.f7034b, abstractC1536a.f7035c);
                mo6903F(abstractC1536a.mo6890a(canvas2, this.f6996x, this.f7051m, mo6902D2, mo6889y()));
                mo6903F(mo6902D2);
                this.f7054p.rewind();
                mo6902D.copyPixelsToBuffer(this.f7054p);
                mo6903F(mo6902D);
            } catch (Error | Exception unused) {
            }
        }
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: O */
    public C1534a mo6888w(Reader reader) {
        return new C1534a(reader);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: P */
    public C1535b mo6889y() {
        if (this.f6994v == null) {
            this.f6994v = new C1535b();
        }
        return this.f6994v;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: Q */
    public Rect mo6881E(C1534a c1534a) {
        List<C1527e> m7638b = C1525d.m7638b(c1534a);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[0];
        Iterator<C1527e> it = m7638b.iterator();
        C1524c c1524c = null;
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C1527e next = it.next();
            if (next instanceof C1520a) {
                this.f6995w = ((C1520a) next).f6993g;
                z = true;
            } else if (next instanceof C1528f) {
                c1524c = new C1524c(c1534a, (C1528f) next);
                c1524c.f7009n = arrayList;
                c1524c.f7007l = bArr;
                this.f7044f.add(c1524c);
            } else if (next instanceof C1529g) {
                if (c1524c != null) {
                    c1524c.f7008m.add(next);
                }
            } else if (next instanceof C1530h) {
                if (!z) {
                    C1533k c1533k = new C1533k(c1534a);
                    c1533k.f7034b = i;
                    c1533k.f7035c = i2;
                    this.f7044f.add(c1533k);
                    this.f6995w = 1;
                    break;
                } else if (c1524c != null) {
                    c1524c.f7008m.add(next);
                }
            } else if (next instanceof C1532j) {
                C1532j c1532j = (C1532j) next;
                i = c1532j.f7029f;
                i2 = c1532j.f7030g;
                bArr = c1532j.f7031h;
            } else if (!(next instanceof C1531i)) {
                arrayList.add(next);
            }
        }
        int i3 = i * i2;
        int i4 = this.f7051m;
        this.f7054p = ByteBuffer.allocate(((i3 / (i4 * i4)) + 1) * 4);
        C1523b c1523b = this.f6997y;
        int i5 = this.f7051m;
        c1523b.f7000c = ByteBuffer.allocate(((i3 / (i5 * i5)) + 1) * 4);
        return new Rect(0, 0, i, i2);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b
    /* renamed from: u */
    protected int mo6887u() {
        return this.f6995w;
    }
}

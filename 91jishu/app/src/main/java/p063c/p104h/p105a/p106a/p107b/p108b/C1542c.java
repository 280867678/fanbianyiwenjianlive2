package p063c.p104h.p105a.p106a.p107b.p108b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.umeng.analytics.pro.C6537cb;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.CRC32;
import p063c.p104h.p105a.p106a.p107b.p109c.C1552a;
import p063c.p104h.p105a.p106a.p107b.p109c.C1553b;
import p063c.p104h.p105a.p106a.p110c.AbstractC1554a;

/* renamed from: c.h.a.a.b.b.c */
/* loaded from: classes.dex */
public class C1542c extends AbstractC1554a<C1552a, C1553b> {

    /* renamed from: g */
    private static final byte[] f7008g = {-119, 80, 78, 71, C6537cb.f26428k, 10, 26, 10};

    /* renamed from: h */
    private static final byte[] f7009h = {0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};

    /* renamed from: i */
    private static ThreadLocal<CRC32> f7010i = new ThreadLocal<>();

    /* renamed from: j */
    public final byte f7011j;

    /* renamed from: k */
    public final byte f7012k;

    /* renamed from: l */
    byte[] f7013l;

    /* renamed from: m */
    List<C1545e> f7014m = new ArrayList();

    /* renamed from: n */
    List<C1545e> f7015n = new ArrayList();

    public C1542c(C1552a c1552a, C1546f c1546f) {
        super(c1552a);
        this.f7011j = c1546f.f7029n;
        this.f7012k = c1546f.f7028m;
        int i = c1546f.f7026k * 1000;
        short s = c1546f.f7027l;
        this.f7044f = i / (s == 0 ? (short) 100 : s);
        this.f7040b = c1546f.f7022g;
        this.f7041c = c1546f.f7023h;
        this.f7042d = c1546f.f7024i;
        this.f7043e = c1546f.f7025j;
    }

    /* renamed from: c */
    private int m20440c(C1553b c1553b) {
        int i;
        int i2 = 33;
        for (C1545e c1545e : this.f7015n) {
            i2 += c1545e.f7016a + 12;
        }
        for (C1545e c1545e2 : this.f7014m) {
            if (c1545e2 instanceof C1548h) {
                i = c1545e2.f7016a + 12;
            } else if (c1545e2 instanceof C1547g) {
                i = c1545e2.f7016a + 8;
            }
            i2 += i;
        }
        int length = i2 + f7009h.length;
        c1553b.mo12263d(length);
        c1553b.m12264c(f7008g);
        c1553b.m20425h(13);
        int m12266a = c1553b.m12266a();
        c1553b.m20426g(C1550j.f7034e);
        c1553b.m20425h(this.f7040b);
        c1553b.m20425h(this.f7041c);
        c1553b.m12264c(this.f7013l);
        CRC32 m20439d = m20439d();
        m20439d.reset();
        m20439d.update(c1553b.m12261f(), m12266a, 17);
        c1553b.m20425h((int) m20439d.getValue());
        for (C1545e c1545e3 : this.f7015n) {
            if (!(c1545e3 instanceof C1549i)) {
                ((C1552a) this.f7039a).reset();
                ((C1552a) this.f7039a).skip(c1545e3.f7019d);
                ((C1552a) this.f7039a).read(c1553b.m12261f(), c1553b.m12266a(), c1545e3.f7016a + 12);
                c1553b.m12262e(c1545e3.f7016a + 12);
            }
        }
        for (C1545e c1545e4 : this.f7014m) {
            if (c1545e4 instanceof C1548h) {
                ((C1552a) this.f7039a).reset();
                ((C1552a) this.f7039a).skip(c1545e4.f7019d);
                ((C1552a) this.f7039a).read(c1553b.m12261f(), c1553b.m12266a(), c1545e4.f7016a + 12);
                c1553b.m12262e(c1545e4.f7016a + 12);
            } else if (c1545e4 instanceof C1547g) {
                c1553b.m20425h(c1545e4.f7016a - 4);
                int m12266a2 = c1553b.m12266a();
                c1553b.m20426g(C1548h.f7032e);
                ((C1552a) this.f7039a).reset();
                ((C1552a) this.f7039a).skip(c1545e4.f7019d + 4 + 4 + 4);
                ((C1552a) this.f7039a).read(c1553b.m12261f(), c1553b.m12266a(), c1545e4.f7016a - 4);
                c1553b.m12262e(c1545e4.f7016a - 4);
                m20439d.reset();
                m20439d.update(c1553b.m12261f(), m12266a2, c1545e4.f7016a);
                c1553b.m20425h((int) m20439d.getValue());
            }
        }
        c1553b.m12264c(f7009h);
        return length;
    }

    /* renamed from: d */
    private CRC32 m20439d() {
        CRC32 crc32 = f7010i.get();
        if (crc32 == null) {
            CRC32 crc322 = new CRC32();
            f7010i.set(crc322);
            return crc322;
        }
        return crc32;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1554a
    /* renamed from: b */
    public Bitmap mo12300a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C1553b c1553b) {
        try {
            int m20440c = m20440c(c1553b);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inSampleSize = i;
            options.inMutable = true;
            options.inBitmap = bitmap;
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(c1553b.m12261f(), 0, m20440c, options);
            float f = i;
            canvas.drawBitmap(decodeByteArray, this.f7042d / f, this.f7043e / f, paint);
            return decodeByteArray;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}

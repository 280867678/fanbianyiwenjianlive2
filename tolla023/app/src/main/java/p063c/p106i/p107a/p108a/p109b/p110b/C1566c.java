package p063c.p106i.p107a.p108a.p109b.p110b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.umeng.analytics.pro.C6879cb;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.CRC32;
import p063c.p106i.p107a.p108a.p109b.p111c.C1576a;
import p063c.p106i.p107a.p108a.p109b.p111c.C1577b;
import p063c.p106i.p107a.p108a.p112c.AbstractC1578a;

/* renamed from: c.i.a.a.b.b.c */
/* loaded from: classes.dex */
public class C1566c extends AbstractC1578a<C1576a, C1577b> {

    /* renamed from: g */
    private static final byte[] f7036g = {-119, 80, 78, 71, C6879cb.f27186k, 10, 26, 10};

    /* renamed from: h */
    private static final byte[] f7037h = {0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};

    /* renamed from: i */
    private static ThreadLocal<CRC32> f7038i = new ThreadLocal<>();

    /* renamed from: j */
    public final byte f7039j;

    /* renamed from: k */
    public final byte f7040k;

    /* renamed from: l */
    byte[] f7041l;

    /* renamed from: m */
    List<C1569e> f7042m = new ArrayList();

    /* renamed from: n */
    List<C1569e> f7043n = new ArrayList();

    public C1566c(C1576a c1576a, C1570f c1570f) {
        super(c1576a);
        this.f7039j = c1570f.f7057n;
        this.f7040k = c1570f.f7056m;
        int i = c1570f.f7054k * 1000;
        short s = c1570f.f7055l;
        this.f7072f = i / (s == 0 ? (short) 100 : s);
        this.f7068b = c1570f.f7050g;
        this.f7069c = c1570f.f7051h;
        this.f7070d = c1570f.f7052i;
        this.f7071e = c1570f.f7053j;
    }

    /* renamed from: c */
    private int m21447c(C1577b c1577b) {
        int i;
        int i2 = 33;
        for (C1569e c1569e : this.f7043n) {
            i2 += c1569e.f7044a + 12;
        }
        for (C1569e c1569e2 : this.f7042m) {
            if (c1569e2 instanceof C1572h) {
                i = c1569e2.f7044a + 12;
            } else if (c1569e2 instanceof C1571g) {
                i = c1569e2.f7044a + 8;
            }
            i2 += i;
        }
        int length = i2 + f7037h.length;
        c1577b.mo13173d(length);
        c1577b.m13174c(f7036g);
        c1577b.m21432h(13);
        int m13176a = c1577b.m13176a();
        c1577b.m21433g(C1574j.f7062e);
        c1577b.m21432h(this.f7068b);
        c1577b.m21432h(this.f7069c);
        c1577b.m13174c(this.f7041l);
        CRC32 m21446d = m21446d();
        m21446d.reset();
        m21446d.update(c1577b.m13171f(), m13176a, 17);
        c1577b.m21432h((int) m21446d.getValue());
        for (C1569e c1569e3 : this.f7043n) {
            if (!(c1569e3 instanceof C1573i)) {
                ((C1576a) this.f7067a).reset();
                ((C1576a) this.f7067a).skip(c1569e3.f7047d);
                ((C1576a) this.f7067a).read(c1577b.m13171f(), c1577b.m13176a(), c1569e3.f7044a + 12);
                c1577b.m13172e(c1569e3.f7044a + 12);
            }
        }
        for (C1569e c1569e4 : this.f7042m) {
            if (c1569e4 instanceof C1572h) {
                ((C1576a) this.f7067a).reset();
                ((C1576a) this.f7067a).skip(c1569e4.f7047d);
                ((C1576a) this.f7067a).read(c1577b.m13171f(), c1577b.m13176a(), c1569e4.f7044a + 12);
                c1577b.m13172e(c1569e4.f7044a + 12);
            } else if (c1569e4 instanceof C1571g) {
                c1577b.m21432h(c1569e4.f7044a - 4);
                int m13176a2 = c1577b.m13176a();
                c1577b.m21433g(C1572h.f7060e);
                ((C1576a) this.f7067a).reset();
                ((C1576a) this.f7067a).skip(c1569e4.f7047d + 4 + 4 + 4);
                ((C1576a) this.f7067a).read(c1577b.m13171f(), c1577b.m13176a(), c1569e4.f7044a - 4);
                c1577b.m13172e(c1569e4.f7044a - 4);
                m21446d.reset();
                m21446d.update(c1577b.m13171f(), m13176a2, c1569e4.f7044a);
                c1577b.m21432h((int) m21446d.getValue());
            }
        }
        c1577b.m13174c(f7037h);
        return length;
    }

    /* renamed from: d */
    private CRC32 m21446d() {
        CRC32 crc32 = f7038i.get();
        if (crc32 == null) {
            CRC32 crc322 = new CRC32();
            f7038i.set(crc322);
            return crc322;
        }
        return crc32;
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1578a
    /* renamed from: b */
    public Bitmap mo13210a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C1577b c1577b) {
        try {
            int m21447c = m21447c(c1577b);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inSampleSize = i;
            options.inMutable = true;
            options.inBitmap = bitmap;
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(c1577b.m13171f(), 0, m21447c, options);
            float f = i;
            canvas.drawBitmap(decodeByteArray, this.f7070d / f, this.f7071e / f, paint);
            return decodeByteArray;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}

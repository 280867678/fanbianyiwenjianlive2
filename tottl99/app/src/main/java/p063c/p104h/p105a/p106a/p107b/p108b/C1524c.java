package p063c.p104h.p105a.p106a.p107b.p108b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.umeng.analytics.pro.C6510cb;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.CRC32;
import p063c.p104h.p105a.p106a.p107b.p109c.C1534a;
import p063c.p104h.p105a.p106a.p107b.p109c.C1535b;
import p063c.p104h.p105a.p106a.p110c.AbstractC1536a;

/* renamed from: c.h.a.a.b.b.c */
/* loaded from: classes.dex */
public class C1524c extends AbstractC1536a<C1534a, C1535b> {

    /* renamed from: g */
    private static final byte[] f7002g = {-119, 80, 78, 71, C6510cb.f24267k, 10, 26, 10};

    /* renamed from: h */
    private static final byte[] f7003h = {0, 0, 0, 0, 73, 69, 78, 68, -82, 66, 96, -126};

    /* renamed from: i */
    private static ThreadLocal<CRC32> f7004i = new ThreadLocal<>();

    /* renamed from: j */
    public final byte f7005j;

    /* renamed from: k */
    public final byte f7006k;

    /* renamed from: l */
    byte[] f7007l;

    /* renamed from: m */
    List<C1527e> f7008m = new ArrayList();

    /* renamed from: n */
    List<C1527e> f7009n = new ArrayList();

    public C1524c(C1534a c1534a, C1528f c1528f) {
        super(c1534a);
        this.f7005j = c1528f.f7023n;
        this.f7006k = c1528f.f7022m;
        int i = c1528f.f7020k * 1000;
        short s = c1528f.f7021l;
        this.f7038f = i / (s == 0 ? (short) 100 : s);
        this.f7034b = c1528f.f7016g;
        this.f7035c = c1528f.f7017h;
        this.f7036d = c1528f.f7018i;
        this.f7037e = c1528f.f7019j;
    }

    /* renamed from: c */
    private int m7633c(C1535b c1535b) {
        int i;
        int i2 = 33;
        for (C1527e c1527e : this.f7009n) {
            i2 += c1527e.f7010a + 12;
        }
        for (C1527e c1527e2 : this.f7008m) {
            if (c1527e2 instanceof C1530h) {
                i = c1527e2.f7010a + 12;
            } else if (c1527e2 instanceof C1529g) {
                i = c1527e2.f7010a + 8;
            }
            i2 += i;
        }
        int length = i2 + f7003h.length;
        c1535b.mo6898d(length);
        c1535b.mo15024c(f7002g);
        c1535b.mo6900h(13);
        int mo15022a = c1535b.mo15022a();
        c1535b.mo6899g(C1532j.f7028e);
        c1535b.mo6900h(this.f7034b);
        c1535b.mo6900h(this.f7035c);
        c1535b.mo15024c(this.f7007l);
        CRC32 m7634d = m7634d();
        m7634d.reset();
        m7634d.update(c1535b.mo15026f(), mo15022a, 17);
        c1535b.mo6900h((int) m7634d.getValue());
        for (C1527e c1527e3 : this.f7009n) {
            if (!(c1527e3 instanceof C1531i)) {
                ((C1534a) this.f7033a).reset();
                ((C1534a) this.f7033a).skip(c1527e3.f7013d);
                ((C1534a) this.f7033a).read(c1535b.mo15026f(), c1535b.mo15022a(), c1527e3.f7010a + 12);
                c1535b.mo15025e(c1527e3.f7010a + 12);
            }
        }
        for (C1527e c1527e4 : this.f7008m) {
            if (c1527e4 instanceof C1530h) {
                ((C1534a) this.f7033a).reset();
                ((C1534a) this.f7033a).skip(c1527e4.f7013d);
                ((C1534a) this.f7033a).read(c1535b.mo15026f(), c1535b.mo15022a(), c1527e4.f7010a + 12);
                c1535b.mo15025e(c1527e4.f7010a + 12);
            } else if (c1527e4 instanceof C1529g) {
                c1535b.mo6900h(c1527e4.f7010a - 4);
                int mo15022a2 = c1535b.mo15022a();
                c1535b.mo6899g(C1530h.f7026e);
                ((C1534a) this.f7033a).reset();
                ((C1534a) this.f7033a).skip(c1527e4.f7013d + 4 + 4 + 4);
                ((C1534a) this.f7033a).read(c1535b.mo15026f(), c1535b.mo15022a(), c1527e4.f7010a - 4);
                c1535b.mo15025e(c1527e4.f7010a - 4);
                m7634d.reset();
                m7634d.update(c1535b.mo15026f(), mo15022a2, c1527e4.f7010a);
                c1535b.mo6900h((int) m7634d.getValue());
            }
        }
        c1535b.mo15024c(f7003h);
        return length;
    }

    /* renamed from: d */
    private CRC32 m7634d() {
        CRC32 crc32 = f7004i.get();
        if (crc32 == null) {
            CRC32 crc322 = new CRC32();
            f7004i.set(crc322);
            return crc322;
        }
        return crc32;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1536a
    /* renamed from: b */
    public Bitmap mo6890a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C1535b c1535b) {
        try {
            int m7633c = m7633c(c1535b);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inSampleSize = i;
            options.inMutable = true;
            options.inBitmap = bitmap;
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(c1535b.mo15026f(), 0, m7633c, options);
            float f = i;
            canvas.drawBitmap(decodeByteArray, this.f7036d / f, this.f7037e / f, paint);
            return decodeByteArray;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}

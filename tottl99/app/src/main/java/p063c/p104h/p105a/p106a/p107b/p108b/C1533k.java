package p063c.p104h.p105a.p106a.p107b.p108b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.io.IOException;
import p063c.p104h.p105a.p106a.p107b.p109c.C1534a;
import p063c.p104h.p105a.p106a.p107b.p109c.C1535b;
import p063c.p104h.p105a.p106a.p110c.AbstractC1536a;

/* renamed from: c.h.a.a.b.b.k */
/* loaded from: classes.dex */
public class C1533k extends AbstractC1536a<C1534a, C1535b> {
    public C1533k(C1534a c1534a) {
        super(c1534a);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1536a
    /* renamed from: b */
    public Bitmap mo6890a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C1535b c1535b) {
        Bitmap decodeStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        Bitmap bitmap2 = null;
        try {
            ((C1534a) this.f7033a).reset();
            decodeStream = BitmapFactory.decodeStream(((C1534a) this.f7033a).toInputStream(), null, options);
        } catch (IOException e) {
            e = e;
        }
        try {
            paint.setXfermode(null);
            canvas.drawBitmap(decodeStream, 0.0f, 0.0f, paint);
            return decodeStream;
        } catch (IOException e2) {
            e = e2;
            bitmap2 = decodeStream;
            e.printStackTrace();
            return bitmap2;
        }
    }
}

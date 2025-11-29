package p063c.p106i.p107a.p108a.p109b.p110b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.io.IOException;
import p063c.p106i.p107a.p108a.p109b.p111c.C1576a;
import p063c.p106i.p107a.p108a.p109b.p111c.C1577b;
import p063c.p106i.p107a.p108a.p112c.AbstractC1578a;

/* renamed from: c.i.a.a.b.b.k */
/* loaded from: classes.dex */
public class C1575k extends AbstractC1578a<C1576a, C1577b> {
    public C1575k(C1576a c1576a) {
        super(c1576a);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1578a
    /* renamed from: b */
    public Bitmap mo13210a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C1577b c1577b) {
        Bitmap decodeStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        Bitmap bitmap2 = null;
        try {
            ((C1576a) this.f7067a).reset();
            decodeStream = BitmapFactory.decodeStream(((C1576a) this.f7067a).toInputStream(), null, options);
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

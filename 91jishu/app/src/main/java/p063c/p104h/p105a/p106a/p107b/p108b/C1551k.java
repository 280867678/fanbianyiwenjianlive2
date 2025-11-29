package p063c.p104h.p105a.p106a.p107b.p108b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.io.IOException;
import p063c.p104h.p105a.p106a.p107b.p109c.C1552a;
import p063c.p104h.p105a.p106a.p107b.p109c.C1553b;
import p063c.p104h.p105a.p106a.p110c.AbstractC1554a;

/* renamed from: c.h.a.a.b.b.k */
/* loaded from: classes.dex */
public class C1551k extends AbstractC1554a<C1552a, C1553b> {
    public C1551k(C1552a c1552a) {
        super(c1552a);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1554a
    /* renamed from: b */
    public Bitmap mo12300a(Canvas canvas, Paint paint, int i, Bitmap bitmap, C1553b c1553b) {
        Bitmap decodeStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        Bitmap bitmap2 = null;
        try {
            ((C1552a) this.f7039a).reset();
            decodeStream = BitmapFactory.decodeStream(((C1552a) this.f7039a).toInputStream(), null, options);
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

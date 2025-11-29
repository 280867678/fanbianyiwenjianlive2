package p063c.p106i.p107a.p108a.p117h.p118b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.penfeizhou.animation.p323io.AbstractC4327e;
import com.github.penfeizhou.animation.p323io.Reader;
import java.io.IOException;
import p063c.p106i.p107a.p108a.p112c.AbstractC1578a;

/* renamed from: c.i.a.a.h.b.h */
/* loaded from: classes.dex */
public class C1615h extends AbstractC1578a {
    public C1615h(Reader reader, int i, int i2) {
        super(reader);
        this.f7068b = i;
        this.f7069c = i2;
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1578a
    /* renamed from: a */
    public Bitmap mo13210a(Canvas canvas, Paint paint, int i, Bitmap bitmap, AbstractC4327e abstractC4327e) {
        Bitmap decodeStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        Bitmap bitmap2 = null;
        try {
            decodeStream = BitmapFactory.decodeStream(this.f7067a.toInputStream(), null, options);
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

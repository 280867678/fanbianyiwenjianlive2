package p063c.p104h.p105a.p106a.p115h.p116b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.github.penfeizhou.animation.p319io.AbstractC4232e;
import com.github.penfeizhou.animation.p319io.Reader;
import java.io.IOException;
import p063c.p104h.p105a.p106a.p110c.AbstractC1536a;

/* renamed from: c.h.a.a.h.b.h */
/* loaded from: classes.dex */
public class C1573h extends AbstractC1536a {
    public C1573h(Reader reader, int i, int i2) {
        super(reader);
        this.f7034b = i;
        this.f7035c = i2;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1536a
    /* renamed from: a */
    public Bitmap mo6890a(Canvas canvas, Paint paint, int i, Bitmap bitmap, AbstractC4232e abstractC4232e) {
        Bitmap decodeStream;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inSampleSize = i;
        options.inMutable = true;
        options.inBitmap = bitmap;
        Bitmap bitmap2 = null;
        try {
            decodeStream = BitmapFactory.decodeStream(this.f7033a.toInputStream(), null, options);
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

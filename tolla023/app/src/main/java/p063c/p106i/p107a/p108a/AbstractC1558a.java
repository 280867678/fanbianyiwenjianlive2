package p063c.p106i.p107a.p108a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Set;
import p006b.p059r.p060a.p061a.AbstractC1351b;
import p063c.p106i.p107a.p108a.p112c.AbstractC1579b;

/* renamed from: c.i.a.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC1558a<Decoder extends AbstractC1579b> extends Drawable implements AbstractC1579b.AbstractC1588i, AbstractC1579b.AbstractC1588i {

    /* renamed from: a */
    private static final String f7013a = AbstractC1558a.class.getSimpleName();

    /* renamed from: b */
    private final Paint f7014b;

    /* renamed from: c */
    private final Decoder f7015c;

    /* renamed from: g */
    private Bitmap f7019g;

    /* renamed from: d */
    private DrawFilter f7016d = new PaintFlagsDrawFilter(0, 3);

    /* renamed from: e */
    private Matrix f7017e = new Matrix();

    /* renamed from: f */
    private Set<AbstractC1351b> f7018f = new HashSet();

    /* renamed from: h */
    private Handler f7020h = new HandlerC1559a(Looper.getMainLooper());

    /* renamed from: i */
    private Runnable f7021i = new RunnableC1560b();

    /* renamed from: j */
    private boolean f7022j = true;

    /* renamed from: c.i.a.a.a$a */
    /* loaded from: classes.dex */
    class HandlerC1559a extends Handler {
        HandlerC1559a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                for (AbstractC1351b abstractC1351b : AbstractC1558a.this.f7018f) {
                    abstractC1351b.m21983b(AbstractC1558a.this);
                }
            } else if (i == 2) {
                for (AbstractC1351b abstractC1351b2 : AbstractC1558a.this.f7018f) {
                    abstractC1351b2.mo10159a(AbstractC1558a.this);
                }
            }
        }
    }

    /* renamed from: c.i.a.a.a$b */
    /* loaded from: classes.dex */
    class RunnableC1560b implements Runnable {
        RunnableC1560b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1558a.this.invalidateSelf();
        }
    }

    public AbstractC1558a(Decoder decoder) {
        Paint paint = new Paint();
        this.f7014b = paint;
        paint.setAntiAlias(true);
        this.f7015c = decoder;
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b.AbstractC1588i
    /* renamed from: a */
    public void mo21398a(ByteBuffer byteBuffer) {
        if (!isRunning()) {
            return;
        }
        Bitmap bitmap = this.f7019g;
        if (bitmap == null || bitmap.isRecycled()) {
            this.f7019g = Bitmap.createBitmap(this.f7015c.m21405p().width() / this.f7015c.m21400x(), this.f7015c.m21405p().height() / this.f7015c.m21400x(), Bitmap.Config.ARGB_8888);
        }
        byteBuffer.rewind();
        if (byteBuffer.remaining() < this.f7019g.getByteCount()) {
            Log.e(f7013a, "onRender:Buffer not large enough for pixels");
            return;
        }
        this.f7019g.copyPixelsFromBuffer(byteBuffer);
        this.f7020h.post(this.f7021i);
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b.AbstractC1588i
    /* renamed from: b */
    public void mo21397b() {
        Message.obtain(this.f7020h, 1).sendToTarget();
    }

    @Override // p063c.p106i.p107a.p108a.p112c.AbstractC1579b.AbstractC1588i
    /* renamed from: c */
    public void mo21396c() {
        Message.obtain(this.f7020h, 2).sendToTarget();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f7019g;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.setDrawFilter(this.f7016d);
        canvas.drawBitmap(this.f7019g, this.f7017e, this.f7014b);
    }

    /* renamed from: e */
    public void m21452e(boolean z) {
        this.f7022j = z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        try {
            return this.f7015c.m21405p().height();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        try {
            return this.f7015c.m21405p().width();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean isRunning() {
        return this.f7015c.m21429C();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f7014b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        boolean m21425J = this.f7015c.m21425J(getBounds().width(), getBounds().height());
        this.f7017e.setScale(((getBounds().width() * 1.0f) * this.f7015c.m21400x()) / this.f7015c.m21405p().width(), ((getBounds().height() * 1.0f) * this.f7015c.m21400x()) / this.f7015c.m21405p().height());
        if (m21425J) {
            this.f7019g = Bitmap.createBitmap(this.f7015c.m21405p().width() / this.f7015c.m21400x(), this.f7015c.m21405p().height() / this.f7015c.m21400x(), Bitmap.Config.ARGB_8888);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f7014b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f7022j) {
            boolean isRunning = isRunning();
            if (z) {
                if (!isRunning) {
                    start();
                }
            } else if (isRunning) {
                stop();
            }
        }
        return super.setVisible(z, z2);
    }

    public void start() {
        this.f7015c.m21408m(this);
        if (!this.f7022j && this.f7015c.m21429C()) {
            return;
        }
        this.f7015c.m21424K();
    }

    public void stop() {
        this.f7015c.m21426H(this);
        if (this.f7022j) {
            this.f7015c.m21422M();
        } else {
            this.f7015c.m21421N();
        }
    }
}

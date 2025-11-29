package p063c.p104h.p105a.p106a;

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
import p006b.p059r.p060a.p061a.AbstractC1325b;
import p063c.p104h.p105a.p106a.p110c.AbstractC1537b;

/* renamed from: c.h.a.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC1516a<Decoder extends AbstractC1537b> extends Drawable implements AbstractC1537b.AbstractC1546i, AbstractC1537b.AbstractC1546i {

    /* renamed from: a */
    private static final String f6979a = AbstractC1516a.class.getSimpleName();

    /* renamed from: b */
    private final Paint f6980b;

    /* renamed from: c */
    private final Decoder f6981c;

    /* renamed from: g */
    private Bitmap f6985g;

    /* renamed from: d */
    private DrawFilter f6982d = new PaintFlagsDrawFilter(0, 3);

    /* renamed from: e */
    private Matrix f6983e = new Matrix();

    /* renamed from: f */
    private Set<AbstractC1325b> f6984f = new HashSet();

    /* renamed from: h */
    private Handler f6986h = new HandlerC1517a(Looper.getMainLooper());

    /* renamed from: i */
    private Runnable f6987i = new RunnableC1518b();

    /* renamed from: j */
    private boolean f6988j = true;

    /* renamed from: c.h.a.a.a$a */
    /* loaded from: classes.dex */
    class HandlerC1517a extends Handler {
        HandlerC1517a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                for (AbstractC1325b abstractC1325b : AbstractC1516a.this.f6984f) {
                    abstractC1325b.mo6522b(AbstractC1516a.this);
                }
            } else if (i == 2) {
                for (AbstractC1325b abstractC1325b2 : AbstractC1516a.this.f6984f) {
                    abstractC1325b2.mo6521a(AbstractC1516a.this);
                }
            }
        }
    }

    /* renamed from: c.h.a.a.a$b */
    /* loaded from: classes.dex */
    class RunnableC1518b implements Runnable {
        RunnableC1518b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1516a.this.invalidateSelf();
        }
    }

    public AbstractC1516a(Decoder decoder) {
        Paint paint = new Paint();
        this.f6980b = paint;
        paint.setAntiAlias(true);
        this.f6981c = decoder;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b.AbstractC1546i
    /* renamed from: a */
    public void mo6863a() {
        Message.obtain(this.f6986h, 1).sendToTarget();
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b.AbstractC1546i
    /* renamed from: b */
    public void mo6864b(ByteBuffer byteBuffer) {
        if (!isRunning()) {
            return;
        }
        Bitmap bitmap = this.f6985g;
        if (bitmap == null || bitmap.isRecycled()) {
            this.f6985g = Bitmap.createBitmap(this.f6981c.mo6910p().width() / this.f6981c.mo6913x(), this.f6981c.mo6910p().height() / this.f6981c.mo6913x(), Bitmap.Config.ARGB_8888);
        }
        byteBuffer.rewind();
        if (byteBuffer.remaining() < this.f6985g.getByteCount()) {
            Log.e(f6979a, "onRender:Buffer not large enough for pixels");
            return;
        }
        this.f6985g.copyPixelsFromBuffer(byteBuffer);
        this.f6986h.post(this.f6987i);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1537b.AbstractC1546i
    /* renamed from: c */
    public void mo6865c() {
        Message.obtain(this.f6986h, 2).sendToTarget();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f6985g;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.setDrawFilter(this.f6982d);
        canvas.drawBitmap(this.f6985g, this.f6983e, this.f6980b);
    }

    /* renamed from: e */
    public void mo6867e(boolean z) {
        this.f6988j = z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        try {
            return this.f6981c.mo6910p().height();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        try {
            return this.f6981c.mo6910p().width();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean isRunning() {
        return this.f6981c.mo6901C();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f6980b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        boolean mo6905J = this.f6981c.mo6905J(getBounds().width(), getBounds().height());
        this.f6983e.setScale(((getBounds().width() * 1.0f) * this.f6981c.mo6913x()) / this.f6981c.mo6910p().width(), ((getBounds().height() * 1.0f) * this.f6981c.mo6913x()) / this.f6981c.mo6910p().height());
        if (mo6905J) {
            this.f6985g = Bitmap.createBitmap(this.f6981c.mo6910p().width() / this.f6981c.mo6913x(), this.f6981c.mo6910p().height() / this.f6981c.mo6913x(), Bitmap.Config.ARGB_8888);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f6980b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f6988j) {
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
        this.f6981c.mo6909m(this);
        if (!this.f6988j && this.f6981c.mo6901C()) {
            return;
        }
        this.f6981c.mo6906K();
    }

    public void stop() {
        this.f6981c.mo6904H(this);
        if (this.f6988j) {
            this.f6981c.mo6907M();
        } else {
            this.f6981c.mo6908N();
        }
    }
}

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
import p006b.p059r.p060a.p061a.AbstractC1343b;
import p063c.p104h.p105a.p106a.p110c.AbstractC1555b;

/* renamed from: c.h.a.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC1534a<Decoder extends AbstractC1555b> extends Drawable implements AbstractC1555b.AbstractC1564i, AbstractC1555b.AbstractC1564i {

    /* renamed from: a */
    private static final String f6985a = AbstractC1534a.class.getSimpleName();

    /* renamed from: b */
    private final Paint f6986b;

    /* renamed from: c */
    private final Decoder f6987c;

    /* renamed from: g */
    private Bitmap f6991g;

    /* renamed from: d */
    private DrawFilter f6988d = new PaintFlagsDrawFilter(0, 3);

    /* renamed from: e */
    private Matrix f6989e = new Matrix();

    /* renamed from: f */
    private Set<AbstractC1343b> f6990f = new HashSet();

    /* renamed from: h */
    private Handler f6992h = new HandlerC1535a(Looper.getMainLooper());

    /* renamed from: i */
    private Runnable f6993i = new RunnableC1536b();

    /* renamed from: j */
    private boolean f6994j = true;

    /* renamed from: c.h.a.a.a$a */
    /* loaded from: classes.dex */
    class HandlerC1535a extends Handler {
        HandlerC1535a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                for (AbstractC1343b abstractC1343b : AbstractC1534a.this.f6990f) {
                    abstractC1343b.m20938b(AbstractC1534a.this);
                }
            } else if (i == 2) {
                for (AbstractC1343b abstractC1343b2 : AbstractC1534a.this.f6990f) {
                    abstractC1343b2.mo9249a(AbstractC1534a.this);
                }
            }
        }
    }

    /* renamed from: c.h.a.a.a$b */
    /* loaded from: classes.dex */
    class RunnableC1536b implements Runnable {
        RunnableC1536b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1534a.this.invalidateSelf();
        }
    }

    public AbstractC1534a(Decoder decoder) {
        Paint paint = new Paint();
        this.f6986b = paint;
        paint.setAntiAlias(true);
        this.f6987c = decoder;
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b.AbstractC1564i
    /* renamed from: a */
    public void mo20391a() {
        Message.obtain(this.f6992h, 1).sendToTarget();
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b.AbstractC1564i
    /* renamed from: b */
    public void mo20390b(ByteBuffer byteBuffer) {
        if (!isRunning()) {
            return;
        }
        Bitmap bitmap = this.f6991g;
        if (bitmap == null || bitmap.isRecycled()) {
            this.f6991g = Bitmap.createBitmap(this.f6987c.m20398p().width() / this.f6987c.m20393x(), this.f6987c.m20398p().height() / this.f6987c.m20393x(), Bitmap.Config.ARGB_8888);
        }
        byteBuffer.rewind();
        if (byteBuffer.remaining() < this.f6991g.getByteCount()) {
            Log.e(f6985a, "onRender:Buffer not large enough for pixels");
            return;
        }
        this.f6991g.copyPixelsFromBuffer(byteBuffer);
        this.f6992h.post(this.f6993i);
    }

    @Override // p063c.p104h.p105a.p106a.p110c.AbstractC1555b.AbstractC1564i
    /* renamed from: c */
    public void mo20389c() {
        Message.obtain(this.f6992h, 2).sendToTarget();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f6991g;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.setDrawFilter(this.f6988d);
        canvas.drawBitmap(this.f6991g, this.f6989e, this.f6986b);
    }

    /* renamed from: e */
    public void m20445e(boolean z) {
        this.f6994j = z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        try {
            return this.f6987c.m20398p().height();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        try {
            return this.f6987c.m20398p().width();
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean isRunning() {
        return this.f6987c.m20422C();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f6986b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        boolean m20418J = this.f6987c.m20418J(getBounds().width(), getBounds().height());
        this.f6989e.setScale(((getBounds().width() * 1.0f) * this.f6987c.m20393x()) / this.f6987c.m20398p().width(), ((getBounds().height() * 1.0f) * this.f6987c.m20393x()) / this.f6987c.m20398p().height());
        if (m20418J) {
            this.f6991g = Bitmap.createBitmap(this.f6987c.m20398p().width() / this.f6987c.m20393x(), this.f6987c.m20398p().height() / this.f6987c.m20393x(), Bitmap.Config.ARGB_8888);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f6986b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        if (this.f6994j) {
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
        this.f6987c.m20401m(this);
        if (!this.f6994j && this.f6987c.m20422C()) {
            return;
        }
        this.f6987c.m20417K();
    }

    public void stop() {
        this.f6987c.m20419H(this);
        if (this.f6994j) {
            this.f6987c.m20415M();
        } else {
            this.f6987c.m20414N();
        }
    }
}

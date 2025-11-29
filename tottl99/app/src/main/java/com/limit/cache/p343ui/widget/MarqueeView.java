package com.limit.cache.p343ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.WindowManager;
import com.blankj.utilcode.util.C3404u;
import com.limit.cache.R$styleable;

/* renamed from: com.limit.cache.ui.widget.MarqueeView */
/* loaded from: classes.dex */
public class MarqueeView extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    public Context f22389a;

    /* renamed from: b */
    private float f22390b;

    /* renamed from: c */
    private int f22391c;

    /* renamed from: d */
    private int f22392d;

    /* renamed from: e */
    private boolean f22393e;

    /* renamed from: f */
    private int f22394f;

    /* renamed from: g */
    private int f22395g;

    /* renamed from: h */
    private int f22396h;

    /* renamed from: i */
    private SurfaceHolder f22397i;

    /* renamed from: j */
    private TextPaint f22398j;

    /* renamed from: k */
    private C6101b f22399k;

    /* renamed from: l */
    private String f22400l;

    /* renamed from: m */
    private int f22401m;

    /* renamed from: n */
    private int f22402n;

    /* renamed from: o */
    private int f22403o;

    /* renamed from: p */
    public int f22404p;

    /* renamed from: q */
    public int f22405q;

    /* renamed from: r */
    public boolean f22406r;

    /* renamed from: s */
    Handler f22407s;

    /* renamed from: t */
    AbstractC6102c f22408t;

    /* renamed from: com.limit.cache.ui.widget.MarqueeView$a */
    /* loaded from: classes.dex */
    class HandlerC6100a extends Handler {
        HandlerC6100a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 100) {
                return;
            }
            MarqueeView.this.mo21891q();
            AbstractC6102c abstractC6102c = MarqueeView.this.f22408t;
            if (abstractC6102c == null) {
                return;
            }
            abstractC6102c.mo21901a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.widget.MarqueeView$b */
    /* loaded from: classes.dex */
    public class C6101b extends Thread {

        /* renamed from: a */
        private final SurfaceHolder f22410a;

        /* renamed from: b */
        public boolean f22411b = true;

        public C6101b(SurfaceHolder surfaceHolder) {
            this.f22410a = surfaceHolder;
        }

        /* renamed from: a */
        public void mo21899a() {
            int i;
            try {
                synchronized (this.f22410a) {
                    if (TextUtils.isEmpty(MarqueeView.this.f22400l)) {
                        Thread.sleep(200L);
                        return;
                    }
                    Canvas lockCanvas = this.f22410a.lockCanvas();
                    if (lockCanvas == null) {
                        MarqueeView.this.f22399k.interrupt();
                        return;
                    }
                    int paddingLeft = MarqueeView.this.getPaddingLeft();
                    int paddingTop = MarqueeView.this.getPaddingTop();
                    int paddingRight = MarqueeView.this.getPaddingRight();
                    int paddingBottom = MarqueeView.this.getPaddingBottom();
                    int width = (MarqueeView.this.getWidth() - paddingLeft) - paddingRight;
                    int height = paddingTop + (((MarqueeView.this.getHeight() - paddingTop) - paddingBottom) / 2);
                    if (MarqueeView.this.f22395g == 0) {
                        MarqueeView marqueeView = MarqueeView.this;
                        if (marqueeView.f22404p <= (-marqueeView.f22401m)) {
                            if (!MarqueeView.this.f22393e) {
                                MarqueeView.this.f22407s.sendEmptyMessage(100);
                            }
                            MarqueeView.this.f22404p = width;
                        } else {
                            MarqueeView marqueeView2 = MarqueeView.this;
                            marqueeView2.f22404p -= marqueeView2.f22405q;
                        }
                    } else {
                        MarqueeView marqueeView3 = MarqueeView.this;
                        int i2 = marqueeView3.f22404p;
                        if (i2 >= width) {
                            if (!marqueeView3.f22393e) {
                                MarqueeView.this.f22407s.sendEmptyMessage(100);
                            }
                            MarqueeView marqueeView4 = MarqueeView.this;
                            marqueeView4.f22404p = -marqueeView4.f22401m;
                        } else {
                            marqueeView3.f22404p = i2 + marqueeView3.f22405q;
                        }
                    }
                    MarqueeView marqueeView5 = MarqueeView.this;
                    if (marqueeView5.f22406r) {
                        lockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else {
                        lockCanvas.drawColor(marqueeView5.f22392d);
                    }
                    String str = MarqueeView.this.f22400l;
                    MarqueeView marqueeView6 = MarqueeView.this;
                    lockCanvas.drawText(str, marqueeView6.f22404p, height + (MarqueeView.m26685k(marqueeView6.getContext(), MarqueeView.this.f22402n) / 2), MarqueeView.this.f22398j);
                    this.f22410a.unlockCanvasAndPost(lockCanvas);
                    int length = MarqueeView.this.f22401m / MarqueeView.this.f22400l.trim().length();
                    MarqueeView marqueeView7 = MarqueeView.this;
                    Thread.sleep(marqueeView7.f22396h / (length / marqueeView7.f22405q) == 0 ? 1 : MarqueeView.this.f22396h / i);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f22411b) {
                mo21899a();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.widget.MarqueeView$c */
    /* loaded from: classes.dex */
    public interface AbstractC6102c {
        /* renamed from: a */
        void mo21901a();
    }

    public MarqueeView(Context context) {
        this(context, null);
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f22390b = 100.0f;
        this.f22391c = -65536;
        this.f22392d = -1;
        this.f22401m = 0;
        this.f22402n = 0;
        this.f22403o = -16777216;
        this.f22404p = 0;
        this.f22405q = 1;
        this.f22407s = new HandlerC6100a(Looper.getMainLooper());
        this.f22389a = context;
        m26686l(attributeSet, i);
    }

    /* renamed from: k */
    public static int m26685k(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: l */
    private void m26686l(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.f20385H0, i, 0);
        this.f22391c = obtainStyledAttributes.getColor(6, -65536);
        this.f22390b = obtainStyledAttributes.getDimension(7, 48.0f);
        this.f22392d = obtainStyledAttributes.getColor(3, -16777216);
        this.f22393e = obtainStyledAttributes.getBoolean(1, false);
        this.f22394f = obtainStyledAttributes.getInt(5, 0);
        this.f22395g = obtainStyledAttributes.getInt(0, 0);
        this.f22396h = obtainStyledAttributes.getInt(4, 20);
        this.f22406r = obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.recycle();
        SurfaceHolder holder = getHolder();
        this.f22397i = holder;
        holder.addCallback(this);
        TextPaint textPaint = new TextPaint();
        this.f22398j = textPaint;
        textPaint.setFlags(1);
        this.f22398j.setTextAlign(Paint.Align.LEFT);
        if (this.f22406r) {
            setZOrderOnTop(true);
            this.f22397i.setFormat(-3);
        }
    }

    /* renamed from: n */
    private int m26687n(int i) {
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            Paint.FontMetrics fontMetrics = this.f22398j.getFontMetrics();
            return m26685k(getContext(), fontMetrics.descent - fontMetrics.ascent);
        }
        return i;
    }

    public float getTextSize() {
        return this.f22398j.getTextSize();
    }

    /* renamed from: j */
    public void mo21885j() {
        C6101b c6101b = this.f22399k;
        if (c6101b != null) {
            c6101b.f22411b = false;
            c6101b.interrupt();
        }
        this.f22399k = null;
    }

    /* renamed from: m */
    public boolean mo21886m() {
        C6101b c6101b = this.f22399k;
        if (c6101b == null) {
            return false;
        }
        return c6101b.f22411b;
    }

    /* renamed from: o */
    protected void mo21887o(String str) {
        this.f22400l = str;
        this.f22398j.setTextSize(this.f22390b);
        this.f22398j.setColor(this.f22391c);
        this.f22398j.setStrokeWidth(0.5f);
        this.f22401m = (int) this.f22398j.measureText(this.f22400l);
        this.f22402n = (int) this.f22398j.getFontMetrics().bottom;
        this.f22404p = this.f22394f == 0 ? 0 : (((WindowManager) this.f22389a.getSystemService("window")).getDefaultDisplay().getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(i, m26687n(i2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0 || action == 2) {
            float x = motionEvent.getX();
            motionEvent.getY();
            if (x > this.f22404p + this.f22401m && x < C3404u.m15607b() - this.f22404p) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: p */
    public void mo21890p() {
        C6101b c6101b = this.f22399k;
        if (c6101b == null || !c6101b.f22411b) {
            C6101b c6101b2 = new C6101b(this.f22397i);
            this.f22399k = c6101b2;
            c6101b2.start();
        }
    }

    /* renamed from: q */
    public void mo21891q() {
        C6101b c6101b = this.f22399k;
        if (c6101b != null) {
            c6101b.f22411b = false;
            c6101b.interrupt();
        }
    }

    public void setOnMargueeListener(AbstractC6102c abstractC6102c) {
        this.f22408t = abstractC6102c;
    }

    public void setText(String str) {
        if (!TextUtils.isEmpty(str)) {
            mo21887o(str);
        }
    }

    public void setTextSize(float f) {
        float f2 = f * 2.0f;
        this.f22390b = f2;
        this.f22398j.setTextSize(f2);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        C6101b c6101b = this.f22399k;
        if (c6101b != null) {
            c6101b.f22411b = true;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f22397i = surfaceHolder;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }
}

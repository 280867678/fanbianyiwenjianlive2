package com.limit.cache.p348ui.widget;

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
import com.blankj.utilcode.util.C3495u;
import com.limit.cache.R$styleable;

/* renamed from: com.limit.cache.ui.widget.MarqueeView */
/* loaded from: classes.dex */
public class MarqueeView extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    public Context f25287a;

    /* renamed from: b */
    private float f25288b;

    /* renamed from: c */
    private int f25289c;

    /* renamed from: d */
    private int f25290d;

    /* renamed from: e */
    private boolean f25291e;

    /* renamed from: f */
    private int f25292f;

    /* renamed from: g */
    private int f25293g;

    /* renamed from: h */
    private int f25294h;

    /* renamed from: i */
    private SurfaceHolder f25295i;

    /* renamed from: j */
    private TextPaint f25296j;

    /* renamed from: k */
    private C6469b f25297k;

    /* renamed from: l */
    private String f25298l;

    /* renamed from: m */
    private int f25299m;

    /* renamed from: n */
    private int f25300n;

    /* renamed from: o */
    private int f25301o;

    /* renamed from: p */
    public int f25302p;

    /* renamed from: q */
    public int f25303q;

    /* renamed from: r */
    public boolean f25304r;

    /* renamed from: s */
    Handler f25305s;

    /* renamed from: t */
    AbstractC6470c f25306t;

    /* renamed from: com.limit.cache.ui.widget.MarqueeView$a */
    /* loaded from: classes.dex */
    class HandlerC6468a extends Handler {
        HandlerC6468a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 100) {
                return;
            }
            MarqueeView.this.m5383q();
            AbstractC6470c abstractC6470c = MarqueeView.this.f25306t;
            if (abstractC6470c == null) {
                return;
            }
            abstractC6470c.m5381a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.widget.MarqueeView$b */
    /* loaded from: classes.dex */
    public class C6469b extends Thread {

        /* renamed from: a */
        private final SurfaceHolder f25308a;

        /* renamed from: b */
        public boolean f25309b = true;

        public C6469b(SurfaceHolder surfaceHolder) {
            this.f25308a = surfaceHolder;
        }

        /* renamed from: a */
        public void m5382a() {
            int i;
            try {
                synchronized (this.f25308a) {
                    if (TextUtils.isEmpty(MarqueeView.this.f25298l)) {
                        Thread.sleep(200L);
                        return;
                    }
                    Canvas lockCanvas = this.f25308a.lockCanvas();
                    if (lockCanvas == null) {
                        MarqueeView.this.f25297k.interrupt();
                        return;
                    }
                    int paddingLeft = MarqueeView.this.getPaddingLeft();
                    int paddingTop = MarqueeView.this.getPaddingTop();
                    int paddingRight = MarqueeView.this.getPaddingRight();
                    int paddingBottom = MarqueeView.this.getPaddingBottom();
                    int width = (MarqueeView.this.getWidth() - paddingLeft) - paddingRight;
                    int height = paddingTop + (((MarqueeView.this.getHeight() - paddingTop) - paddingBottom) / 2);
                    if (MarqueeView.this.f25293g == 0) {
                        MarqueeView marqueeView = MarqueeView.this;
                        if (marqueeView.f25302p <= (-marqueeView.f25299m)) {
                            if (!MarqueeView.this.f25291e) {
                                MarqueeView.this.f25305s.sendEmptyMessage(100);
                            }
                            MarqueeView.this.f25302p = width;
                        } else {
                            MarqueeView marqueeView2 = MarqueeView.this;
                            marqueeView2.f25302p -= marqueeView2.f25303q;
                        }
                    } else {
                        MarqueeView marqueeView3 = MarqueeView.this;
                        int i2 = marqueeView3.f25302p;
                        if (i2 >= width) {
                            if (!marqueeView3.f25291e) {
                                MarqueeView.this.f25305s.sendEmptyMessage(100);
                            }
                            MarqueeView marqueeView4 = MarqueeView.this;
                            marqueeView4.f25302p = -marqueeView4.f25299m;
                        } else {
                            marqueeView3.f25302p = i2 + marqueeView3.f25303q;
                        }
                    }
                    MarqueeView marqueeView5 = MarqueeView.this;
                    if (marqueeView5.f25304r) {
                        lockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else {
                        lockCanvas.drawColor(marqueeView5.f25290d);
                    }
                    String str = MarqueeView.this.f25298l;
                    MarqueeView marqueeView6 = MarqueeView.this;
                    lockCanvas.drawText(str, marqueeView6.f25302p, height + (MarqueeView.m5389k(marqueeView6.getContext(), MarqueeView.this.f25300n) / 2), MarqueeView.this.f25296j);
                    this.f25308a.unlockCanvasAndPost(lockCanvas);
                    int length = MarqueeView.this.f25299m / MarqueeView.this.f25298l.trim().length();
                    MarqueeView marqueeView7 = MarqueeView.this;
                    Thread.sleep(marqueeView7.f25294h / (length / marqueeView7.f25303q) == 0 ? 1 : MarqueeView.this.f25294h / i);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f25309b) {
                m5382a();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.widget.MarqueeView$c */
    /* loaded from: classes.dex */
    public interface AbstractC6470c {
        /* renamed from: a */
        void m5381a();
    }

    public MarqueeView(Context context) {
        this(context, null);
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25288b = 100.0f;
        this.f25289c = -65536;
        this.f25290d = -1;
        this.f25299m = 0;
        this.f25300n = 0;
        this.f25301o = -16777216;
        this.f25302p = 0;
        this.f25303q = 1;
        this.f25305s = new HandlerC6468a(Looper.getMainLooper());
        this.f25287a = context;
        m5388l(attributeSet, i);
    }

    /* renamed from: k */
    public static int m5389k(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: l */
    private void m5388l(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.f22204I0, i, 0);
        this.f25289c = obtainStyledAttributes.getColor(6, -65536);
        this.f25288b = obtainStyledAttributes.getDimension(7, 48.0f);
        this.f25290d = obtainStyledAttributes.getColor(3, -16777216);
        this.f25291e = obtainStyledAttributes.getBoolean(1, false);
        this.f25292f = obtainStyledAttributes.getInt(5, 0);
        this.f25293g = obtainStyledAttributes.getInt(0, 0);
        this.f25294h = obtainStyledAttributes.getInt(4, 20);
        this.f25304r = obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.recycle();
        SurfaceHolder holder = getHolder();
        this.f25295i = holder;
        holder.addCallback(this);
        TextPaint textPaint = new TextPaint();
        this.f25296j = textPaint;
        textPaint.setFlags(1);
        this.f25296j.setTextAlign(Paint.Align.LEFT);
        if (this.f25304r) {
            setZOrderOnTop(true);
            this.f25295i.setFormat(-3);
        }
    }

    /* renamed from: n */
    private int m5386n(int i) {
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            Paint.FontMetrics fontMetrics = this.f25296j.getFontMetrics();
            return m5389k(getContext(), fontMetrics.descent - fontMetrics.ascent);
        }
        return i;
    }

    public float getTextSize() {
        return this.f25296j.getTextSize();
    }

    /* renamed from: j */
    public void m5390j() {
        C6469b c6469b = this.f25297k;
        if (c6469b != null) {
            c6469b.f25309b = false;
            c6469b.interrupt();
        }
        this.f25297k = null;
    }

    /* renamed from: m */
    public boolean m5387m() {
        C6469b c6469b = this.f25297k;
        if (c6469b == null) {
            return false;
        }
        return c6469b.f25309b;
    }

    /* renamed from: o */
    protected void m5385o(String str) {
        this.f25298l = str;
        this.f25296j.setTextSize(this.f25288b);
        this.f25296j.setColor(this.f25289c);
        this.f25296j.setStrokeWidth(0.5f);
        this.f25299m = (int) this.f25296j.measureText(this.f25298l);
        this.f25300n = (int) this.f25296j.getFontMetrics().bottom;
        this.f25302p = this.f25292f == 0 ? 0 : (((WindowManager) this.f25287a.getSystemService("window")).getDefaultDisplay().getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(i, m5386n(i2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0 || action == 2) {
            float x = motionEvent.getX();
            motionEvent.getY();
            if (x > this.f25302p + this.f25299m && x < C3495u.m15130b() - this.f25302p) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: p */
    public void m5384p() {
        C6469b c6469b = this.f25297k;
        if (c6469b == null || !c6469b.f25309b) {
            C6469b c6469b2 = new C6469b(this.f25295i);
            this.f25297k = c6469b2;
            c6469b2.start();
        }
    }

    /* renamed from: q */
    public void m5383q() {
        C6469b c6469b = this.f25297k;
        if (c6469b != null) {
            c6469b.f25309b = false;
            c6469b.interrupt();
        }
    }

    public void setOnMargueeListener(AbstractC6470c abstractC6470c) {
        this.f25306t = abstractC6470c;
    }

    public void setText(String str) {
        if (!TextUtils.isEmpty(str)) {
            m5385o(str);
        }
    }

    public void setTextSize(float f) {
        float f2 = f * 2.0f;
        this.f25288b = f2;
        this.f25296j.setTextSize(f2);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        C6469b c6469b = this.f25297k;
        if (c6469b != null) {
            c6469b.f25309b = true;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f25295i = surfaceHolder;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }
}

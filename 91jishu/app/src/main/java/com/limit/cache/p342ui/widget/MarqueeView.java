package com.limit.cache.p342ui.widget;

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
import com.blankj.utilcode.util.C3422u;
import com.limit.cache.R$styleable;

/* renamed from: com.limit.cache.ui.widget.MarqueeView */
/* loaded from: classes.dex */
public class MarqueeView extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    public Context f24541a;

    /* renamed from: b */
    private float f24542b;

    /* renamed from: c */
    private int f24543c;

    /* renamed from: d */
    private int f24544d;

    /* renamed from: e */
    private boolean f24545e;

    /* renamed from: f */
    private int f24546f;

    /* renamed from: g */
    private int f24547g;

    /* renamed from: h */
    private int f24548h;

    /* renamed from: i */
    private SurfaceHolder f24549i;

    /* renamed from: j */
    private TextPaint f24550j;

    /* renamed from: k */
    private C6128b f24551k;

    /* renamed from: l */
    private String f24552l;

    /* renamed from: m */
    private int f24553m;

    /* renamed from: n */
    private int f24554n;

    /* renamed from: o */
    private int f24555o;

    /* renamed from: p */
    public int f24556p;

    /* renamed from: q */
    public int f24557q;

    /* renamed from: r */
    public boolean f24558r;

    /* renamed from: s */
    Handler f24559s;

    /* renamed from: t */
    AbstractC6129c f24560t;

    /* renamed from: com.limit.cache.ui.widget.MarqueeView$a */
    /* loaded from: classes.dex */
    class HandlerC6127a extends Handler {
        HandlerC6127a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 100) {
                return;
            }
            MarqueeView.this.m5253q();
            AbstractC6129c abstractC6129c = MarqueeView.this.f24560t;
            if (abstractC6129c == null) {
                return;
            }
            abstractC6129c.m5251a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.widget.MarqueeView$b */
    /* loaded from: classes.dex */
    public class C6128b extends Thread {

        /* renamed from: a */
        private final SurfaceHolder f24562a;

        /* renamed from: b */
        public boolean f24563b = true;

        public C6128b(SurfaceHolder surfaceHolder) {
            this.f24562a = surfaceHolder;
        }

        /* renamed from: a */
        public void m5252a() {
            int i;
            try {
                synchronized (this.f24562a) {
                    if (TextUtils.isEmpty(MarqueeView.this.f24552l)) {
                        Thread.sleep(200L);
                        return;
                    }
                    Canvas lockCanvas = this.f24562a.lockCanvas();
                    if (lockCanvas == null) {
                        MarqueeView.this.f24551k.interrupt();
                        return;
                    }
                    int paddingLeft = MarqueeView.this.getPaddingLeft();
                    int paddingTop = MarqueeView.this.getPaddingTop();
                    int paddingRight = MarqueeView.this.getPaddingRight();
                    int paddingBottom = MarqueeView.this.getPaddingBottom();
                    int width = (MarqueeView.this.getWidth() - paddingLeft) - paddingRight;
                    int height = paddingTop + (((MarqueeView.this.getHeight() - paddingTop) - paddingBottom) / 2);
                    if (MarqueeView.this.f24547g == 0) {
                        MarqueeView marqueeView = MarqueeView.this;
                        if (marqueeView.f24556p <= (-marqueeView.f24553m)) {
                            if (!MarqueeView.this.f24545e) {
                                MarqueeView.this.f24559s.sendEmptyMessage(100);
                            }
                            MarqueeView.this.f24556p = width;
                        } else {
                            MarqueeView marqueeView2 = MarqueeView.this;
                            marqueeView2.f24556p -= marqueeView2.f24557q;
                        }
                    } else {
                        MarqueeView marqueeView3 = MarqueeView.this;
                        int i2 = marqueeView3.f24556p;
                        if (i2 >= width) {
                            if (!marqueeView3.f24545e) {
                                MarqueeView.this.f24559s.sendEmptyMessage(100);
                            }
                            MarqueeView marqueeView4 = MarqueeView.this;
                            marqueeView4.f24556p = -marqueeView4.f24553m;
                        } else {
                            marqueeView3.f24556p = i2 + marqueeView3.f24557q;
                        }
                    }
                    MarqueeView marqueeView5 = MarqueeView.this;
                    if (marqueeView5.f24558r) {
                        lockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    } else {
                        lockCanvas.drawColor(marqueeView5.f24544d);
                    }
                    String str = MarqueeView.this.f24552l;
                    MarqueeView marqueeView6 = MarqueeView.this;
                    lockCanvas.drawText(str, marqueeView6.f24556p, height + (MarqueeView.m5259k(marqueeView6.getContext(), MarqueeView.this.f24554n) / 2), MarqueeView.this.f24550j);
                    this.f24562a.unlockCanvasAndPost(lockCanvas);
                    int length = MarqueeView.this.f24553m / MarqueeView.this.f24552l.trim().length();
                    MarqueeView marqueeView7 = MarqueeView.this;
                    Thread.sleep(marqueeView7.f24548h / (length / marqueeView7.f24557q) == 0 ? 1 : MarqueeView.this.f24548h / i);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f24563b) {
                m5252a();
            }
        }
    }

    /* renamed from: com.limit.cache.ui.widget.MarqueeView$c */
    /* loaded from: classes.dex */
    public interface AbstractC6129c {
        /* renamed from: a */
        void m5251a();
    }

    public MarqueeView(Context context) {
        this(context, null);
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24542b = 100.0f;
        this.f24543c = -65536;
        this.f24544d = -1;
        this.f24553m = 0;
        this.f24554n = 0;
        this.f24555o = -16777216;
        this.f24556p = 0;
        this.f24557q = 1;
        this.f24559s = new HandlerC6127a(Looper.getMainLooper());
        this.f24541a = context;
        m5258l(attributeSet, i);
    }

    /* renamed from: k */
    public static int m5259k(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: l */
    private void m5258l(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.f22011H0, i, 0);
        this.f24543c = obtainStyledAttributes.getColor(6, -65536);
        this.f24542b = obtainStyledAttributes.getDimension(7, 48.0f);
        this.f24544d = obtainStyledAttributes.getColor(3, -16777216);
        this.f24545e = obtainStyledAttributes.getBoolean(1, false);
        this.f24546f = obtainStyledAttributes.getInt(5, 0);
        this.f24547g = obtainStyledAttributes.getInt(0, 0);
        this.f24548h = obtainStyledAttributes.getInt(4, 20);
        this.f24558r = obtainStyledAttributes.getBoolean(2, true);
        obtainStyledAttributes.recycle();
        SurfaceHolder holder = getHolder();
        this.f24549i = holder;
        holder.addCallback(this);
        TextPaint textPaint = new TextPaint();
        this.f24550j = textPaint;
        textPaint.setFlags(1);
        this.f24550j.setTextAlign(Paint.Align.LEFT);
        if (this.f24558r) {
            setZOrderOnTop(true);
            this.f24549i.setFormat(-3);
        }
    }

    /* renamed from: n */
    private int m5256n(int i) {
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            Paint.FontMetrics fontMetrics = this.f24550j.getFontMetrics();
            return m5259k(getContext(), fontMetrics.descent - fontMetrics.ascent);
        }
        return i;
    }

    public float getTextSize() {
        return this.f24550j.getTextSize();
    }

    /* renamed from: j */
    public void m5260j() {
        C6128b c6128b = this.f24551k;
        if (c6128b != null) {
            c6128b.f24563b = false;
            c6128b.interrupt();
        }
        this.f24551k = null;
    }

    /* renamed from: m */
    public boolean m5257m() {
        C6128b c6128b = this.f24551k;
        if (c6128b == null) {
            return false;
        }
        return c6128b.f24563b;
    }

    /* renamed from: o */
    protected void m5255o(String str) {
        this.f24552l = str;
        this.f24550j.setTextSize(this.f24542b);
        this.f24550j.setColor(this.f24543c);
        this.f24550j.setStrokeWidth(0.5f);
        this.f24553m = (int) this.f24550j.measureText(this.f24552l);
        this.f24554n = (int) this.f24550j.getFontMetrics().bottom;
        this.f24556p = this.f24546f == 0 ? 0 : (((WindowManager) this.f24541a.getSystemService("window")).getDefaultDisplay().getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(i, m5256n(i2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0 || action == 2) {
            float x = motionEvent.getX();
            motionEvent.getY();
            if (x > this.f24556p + this.f24553m && x < C3422u.m14219b() - this.f24556p) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: p */
    public void m5254p() {
        C6128b c6128b = this.f24551k;
        if (c6128b == null || !c6128b.f24563b) {
            C6128b c6128b2 = new C6128b(this.f24549i);
            this.f24551k = c6128b2;
            c6128b2.start();
        }
    }

    /* renamed from: q */
    public void m5253q() {
        C6128b c6128b = this.f24551k;
        if (c6128b != null) {
            c6128b.f24563b = false;
            c6128b.interrupt();
        }
    }

    public void setOnMargueeListener(AbstractC6129c abstractC6129c) {
        this.f24560t = abstractC6129c;
    }

    public void setText(String str) {
        if (!TextUtils.isEmpty(str)) {
            m5255o(str);
        }
    }

    public void setTextSize(float f) {
        float f2 = f * 2.0f;
        this.f24542b = f2;
        this.f24550j.setTextSize(f2);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        C6128b c6128b = this.f24551k;
        if (c6128b != null) {
            c6128b.f24563b = true;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f24549i = surfaceHolder;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }
}

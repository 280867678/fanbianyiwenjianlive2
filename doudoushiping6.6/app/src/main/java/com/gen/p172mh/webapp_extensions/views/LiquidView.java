package com.gen.p172mh.webapp_extensions.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.app.NotificationCompat;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Utils;
import com.gen.p172mh.webapps.utils.interpolator.EaseInBackInterpolator;
import com.gen.p172mh.webapps.utils.interpolator.EaseOutBackInterpolator;
import com.gen.p172mh.webapps.utils.interpolator.EaseOutBounceInterpolator;
import com.gen.p172mh.webapps.utils.interpolator.EaseOutCubicInterpolator;
import io.fabric.sdk.android.services.settings.C17720u;
import java.util.ArrayList;
import java.util.Iterator;

@AbstractC0213ak(m72228b = 11)
/* renamed from: com.gen.mh.webapp_extensions.views.LiquidView */
/* loaded from: classes4.dex */
public class LiquidView extends RelativeLayout {

    /* renamed from: B */
    private int f16015B;

    /* renamed from: a */
    LiquidButton f16016a;

    /* renamed from: f */
    int f16021f;

    /* renamed from: g */
    float f16022g;

    /* renamed from: h */
    float f16023h;

    /* renamed from: j */
    IconButton[] f16025j;

    /* renamed from: l */
    int f16027l;

    /* renamed from: m */
    int f16028m;

    /* renamed from: n */
    Paint f16029n;

    /* renamed from: o */
    OnButtonClicked f16030o;

    /* renamed from: p */
    OnButtonClicked f16031p;

    /* renamed from: q */
    float f16032q;

    /* renamed from: r */
    float f16033r;

    /* renamed from: t */
    float f16035t;

    /* renamed from: u */
    float f16036u;

    /* renamed from: v */
    float f16037v;

    /* renamed from: w */
    float f16038w;

    /* renamed from: b */
    final int f16017b = 0;

    /* renamed from: c */
    final int f16018c = 1;

    /* renamed from: d */
    final int f16019d = 2;

    /* renamed from: e */
    final int f16020e = 3;

    /* renamed from: i */
    ArrayList<IconButton> f16024i = new ArrayList<>();

    /* renamed from: k */
    boolean f16026k = true;

    /* renamed from: s */
    Runnable f16034s = new Runnable() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.5
        @Override // java.lang.Runnable
        public void run() {
            LiquidView.this.m52018f();
        }
    };

    /* renamed from: x */
    final int f16039x = 1;

    /* renamed from: y */
    final int f16040y = 2;

    /* renamed from: z */
    final int f16041z = 3;

    /* renamed from: A */
    boolean f16014A = true;

    /* renamed from: com.gen.mh.webapp_extensions.views.LiquidView$OnButtonClicked */
    /* loaded from: classes4.dex */
    public interface OnButtonClicked {
        void onClick(View view, int i);
    }

    /* renamed from: a */
    float m52028a(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    public void setOnButtonClicked(OnButtonClicked onButtonClicked) {
        this.f16030o = onButtonClicked;
    }

    public void setOnScriptButtonClicked(OnButtonClicked onButtonClicked) {
        this.f16031p = onButtonClicked;
    }

    public LiquidView(Context context) {
        super(context);
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
        this.f16027l = windowManager.getDefaultDisplay().getWidth();
        this.f16028m = windowManager.getDefaultDisplay().getHeight();
        this.f16016a = new LiquidButton(context);
        int d2p = (int) Utils.d2p(getContext(), 40);
        this.f16016a.setLayoutParams(new RelativeLayout.LayoutParams(d2p, d2p));
        addView(this.f16016a);
        final float d2p2 = Utils.d2p(getContext(), 1);
        this.f16016a.setOnTouchListener(new View.OnTouchListener() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    LiquidView liquidView = LiquidView.this;
                    liquidView.f16021f = 1;
                    liquidView.f16022g = motionEvent.getRawX();
                    LiquidView.this.f16023h = motionEvent.getRawY();
                } else if (action == 1) {
                    if ((LiquidView.this.f16021f == 3 || LiquidView.this.f16021f == 1) && LiquidView.this.f16026k) {
                        LiquidView.this.m52020d();
                    }
                    LiquidView liquidView2 = LiquidView.this;
                    liquidView2.f16021f = 0;
                    liquidView2.m52025a(true);
                } else if (action != 2) {
                    if (action == 3) {
                        LiquidView liquidView3 = LiquidView.this;
                        liquidView3.f16021f = 0;
                        liquidView3.m52025a(true);
                    }
                } else if (LiquidView.this.f16021f == 1) {
                    LiquidView liquidView4 = LiquidView.this;
                    if (liquidView4.m52028a(liquidView4.f16022g, LiquidView.this.f16023h, motionEvent.getRawX(), motionEvent.getRawY()) > d2p2 * 2.0f) {
                        if (LiquidView.this.m52023b()) {
                            LiquidView liquidView5 = LiquidView.this;
                            liquidView5.f16021f = 2;
                            liquidView5.m52029a(motionEvent.getRawX(), motionEvent.getRawY());
                            LiquidView.this.m52021c();
                        } else {
                            LiquidView.this.f16021f = 3;
                        }
                    }
                } else if (LiquidView.this.f16021f == 2) {
                    LiquidView.this.m52029a(motionEvent.getRawX(), motionEvent.getRawY());
                }
                return true;
            }
        });
    }

    public void setIcons(IconButton[] iconButtonArr) {
        Iterator<IconButton> it2 = this.f16024i.iterator();
        while (it2.hasNext()) {
            IconButton next = it2.next();
            next.setOnClickListener(null);
            ViewGroup viewGroup = (ViewGroup) next.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(next);
            }
        }
        this.f16024i.clear();
        int d2p = (int) Utils.d2p(getContext(), 40);
        int length = iconButtonArr.length;
        for (final int i = 0; i < length; i++) {
            IconButton iconButton = iconButtonArr[i];
            iconButton.setLayoutParams(new RelativeLayout.LayoutParams(d2p, d2p));
            this.f16024i.add(iconButton);
            iconButton.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (LiquidView.this.f16030o != null) {
                        LiquidView.this.f16030o.onClick(view, i);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m52024a(IconButton[] iconButtonArr) {
        IconButton[] iconButtonArr2 = this.f16025j;
        if (iconButtonArr2 != null) {
            for (IconButton iconButton : iconButtonArr2) {
                iconButton.setOnClickListener(null);
                ViewGroup viewGroup = (ViewGroup) iconButton.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(iconButton);
                }
            }
            m52030a();
        }
        this.f16025j = iconButtonArr;
        int d2p = (int) Utils.d2p(getContext(), 40);
        int length = iconButtonArr.length;
        for (final int i = 0; i < length; i++) {
            IconButton iconButton2 = iconButtonArr[i];
            iconButton2.setLayoutParams(new RelativeLayout.LayoutParams(d2p, d2p));
            this.f16024i.add(iconButton2);
            iconButton2.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (LiquidView.this.f16031p != null) {
                        LiquidView.this.f16031p.onClick(view, i);
                    }
                }
            });
        }
        Logger.m51440i(C17720u.f56303aa, "icons = " + this.f16024i.size());
    }

    /* renamed from: a */
    public void m52030a() {
        IconButton[] iconButtonArr = this.f16025j;
        if (iconButtonArr != null) {
            for (IconButton iconButton : iconButtonArr) {
                this.f16024i.remove(iconButton);
            }
        }
    }

    /* renamed from: b */
    boolean m52023b() {
        return this.f16016a.getProgress() <= 0.0f;
    }

    /* renamed from: c */
    void m52021c() {
        if (this.f16021f == 2) {
            if (Math.abs(this.f16032q - this.f16035t) > 0.1d || Math.abs(this.f16033r - this.f16036u) > 0.1d) {
                float f = this.f16035t;
                float f2 = f + ((this.f16032q - f) * 0.15f);
                float f3 = this.f16036u;
                setPosition(f2, f3 + ((this.f16033r - f3) * 0.15f));
            }
            getHandler().postDelayed(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.4
                @Override // java.lang.Runnable
                public void run() {
                    LiquidView.this.m52021c();
                }
            }, 20L);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    /* renamed from: a */
    void m52029a(float f, float f2) {
        ViewGroup viewGroup;
        if (f2 > this.f16016a.getWidth() * 2 && f2 < this.f16028m - (this.f16016a.getWidth() * 2) && (viewGroup = (ViewGroup) getParent()) != null) {
            Rect rect = new Rect();
            viewGroup.getDrawingRect(rect);
            this.f16032q = f - rect.left;
            this.f16033r = f2 - rect.top;
        }
    }

    /* renamed from: d */
    void m52020d() {
        if (this.f16016a.getProgress() == 0.0f) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f16016a, NotificationCompat.CATEGORY_PROGRESS, 0.0f, 1.0f);
            ofFloat.setInterpolator(new EaseOutCubicInterpolator());
            ofFloat.setDuration(600L);
            if (Build.VERSION.SDK_INT >= 18) {
                ofFloat.setAutoCancel(true);
            }
            ofFloat.start();
            double d = 0.0d;
            double d2 = 0.9424778335276408d;
            double size = this.f16024i.size();
            Double.isNaN(size);
            if (size * 0.9424778335276408d > 3.141592653589793d) {
                double size2 = this.f16024i.size();
                Double.isNaN(size2);
                d2 = 3.141592653589793d / size2;
            }
            int i = this.f16015B;
            if (i == 1) {
                double size3 = this.f16024i.size() - 1;
                Double.isNaN(size3);
                d = 1.5707963267948966d - ((size3 * d2) / 2.0d);
            } else if (i == 2) {
                d2 = -d2;
                double size4 = this.f16024i.size() - 1;
                Double.isNaN(size4);
                d = 4.71238898038469d - ((size4 * d2) / 2.0d);
            } else if (i == 3) {
                double size5 = this.f16024i.size() - 1;
                Double.isNaN(size5);
                d = 3.141592653589793d - ((size5 * d2) / 2.0d);
            }
            float d2p = Utils.d2p(getContext(), 58);
            int i2 = 0;
            int size6 = this.f16024i.size();
            while (i2 < size6) {
                IconButton iconButton = this.f16024i.get(i2);
                iconButton.setPosition(this.f16035t, this.f16036u);
                float f = this.f16035t;
                float f2 = this.f16036u;
                double d3 = i2;
                Double.isNaN(d3);
                double d4 = (d3 * d2) + d;
                int i3 = i2;
                iconButton.setTarget(f, f2, (((float) Math.sin(d4)) * d2p) + f, this.f16036u + (((float) Math.cos(d4)) * d2p));
                iconButton.setAlpha(0.0f);
                if (iconButton.getParent() != null) {
                    ((ViewGroup) iconButton.getParent()).removeView(iconButton);
                }
                ViewGroup viewGroup = (ViewGroup) getParent();
                viewGroup.addView(iconButton, viewGroup.indexOfChild(this));
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(iconButton, NotificationCompat.CATEGORY_PROGRESS, 0.0f, 1.0f);
                ofFloat2.setInterpolator(new EaseOutBackInterpolator());
                ofFloat2.setDuration(600L);
                ofFloat2.setStartDelay(i3 * 200);
                if (Build.VERSION.SDK_INT >= 18) {
                    ofFloat2.setAutoCancel(true);
                }
                ofFloat2.start();
                i2 = i3 + 1;
            }
            getHandler().postDelayed(this.f16034s, 3000L);
        } else if (this.f16016a.getProgress() == 1.0f) {
            m52018f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m52018f() {
        if (getHandler() != null) {
            this.f16026k = false;
            getHandler().removeCallbacks(this.f16034s);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f16016a, NotificationCompat.CATEGORY_PROGRESS, 1.0f, 0.0f);
            ofFloat.setInterpolator(new EaseOutCubicInterpolator());
            ofFloat.setDuration(600L);
            if (Build.VERSION.SDK_INT >= 18) {
                ofFloat.setAutoCancel(true);
            }
            ofFloat.start();
            final int size = this.f16024i.size();
            for (final int i = 0; i < size; i++) {
                final IconButton iconButton = this.f16024i.get(i);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(iconButton, NotificationCompat.CATEGORY_PROGRESS, 1.0f, 0.0f);
                ofFloat2.setInterpolator(new EaseInBackInterpolator());
                ofFloat2.setDuration(600L);
                ofFloat2.setStartDelay(i * 200);
                if (Build.VERSION.SDK_INT >= 18) {
                    ofFloat2.setAutoCancel(true);
                }
                ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.6
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ViewGroup viewGroup = (ViewGroup) iconButton.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(iconButton);
                        }
                        if (i == size - 1) {
                            LiquidView.this.f16026k = true;
                        }
                    }
                });
                ofFloat2.start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.views.LiquidView$CircleView */
    /* loaded from: classes4.dex */
    public static class CircleView extends RelativeLayout {
        public Paint paint;

        public CircleView(Context context) {
            super(context);
            setBackgroundColor(0);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            int width = getWidth();
            Paint paint = this.paint;
            if (paint != null) {
                float f = width / 2;
                canvas.drawCircle(f, f, f, paint);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.views.LiquidView$DotView */
    /* loaded from: classes4.dex */
    public class DotView extends View {
        private Paint clearPaint = new Paint();
        public Paint paint;
        private float progress;

        public DotView(Context context) {
            super(context);
            setLayerType(1, null);
            this.clearPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            this.clearPaint.setAntiAlias(true);
            this.clearPaint.setColor(0);
            this.clearPaint.setDither(true);
        }

        public void setProgress(float f) {
            if (this.progress != f) {
                this.progress = f;
                invalidate();
            }
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            int width = getWidth();
            if (this.paint != null) {
                float d2p = Utils.d2p(getContext(), 1);
                float f = width / 2;
                canvas.drawCircle(f, f, ((this.progress * 4.0f) + 4.0f) * d2p, this.paint);
                float f2 = this.progress;
                if (f2 > 0.1d) {
                    canvas.drawCircle(f, f, f2 * 6.0f * d2p, this.clearPaint);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.views.LiquidView$LiquidButton */
    /* loaded from: classes4.dex */
    public class LiquidButton extends CircleView {
        CircleView dot1;
        DotView dot2;
        CircleView dot3;
        private float progress = 0.0f;
        int strokeWidth = (int) Utils.d2p(getContext(), 1);

        public LiquidButton(Context context) {
            super(context);
            this.paint = new Paint();
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(1275068416);
            this.paint.setAntiAlias(true);
            this.paint.setDither(true);
            LiquidView.this.f16029n = new Paint();
            LiquidView.this.f16029n.setColor(-1);
            LiquidView.this.f16029n.setStyle(Paint.Style.STROKE);
            LiquidView.this.f16029n.setStrokeWidth(this.strokeWidth);
            LiquidView.this.f16029n.setAntiAlias(true);
            LiquidView.this.f16029n.setDither(true);
            this.dot1 = new CircleView(context);
            this.dot2 = new DotView(context);
            this.dot3 = new CircleView(context);
            Paint paint = new Paint();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(-1);
            paint.setAntiAlias(true);
            paint.setDither(true);
            CircleView circleView = this.dot1;
            DotView dotView = this.dot2;
            this.dot3.paint = paint;
            dotView.paint = paint;
            circleView.paint = paint;
            float d2p = Utils.d2p(getContext(), 1);
            int i = (int) (4.0f * d2p);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
            layoutParams.addRule(13, -1);
            this.dot1.setLayoutParams(layoutParams);
            addView(this.dot1);
            int i2 = (int) (d2p * 16.0f);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i2, i2);
            layoutParams2.addRule(13, -1);
            this.dot2.setLayoutParams(layoutParams2);
            addView(this.dot2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i, i);
            layoutParams3.addRule(13, -1);
            this.dot3.setLayoutParams(layoutParams3);
            addView(this.dot3);
            update();
        }

        public float getProgress() {
            return this.progress;
        }

        public void setProgress(float f) {
            if (this.progress != f) {
                this.progress = f;
                update();
            }
        }

        private void update() {
            float d2p = Utils.d2p(getContext(), 1);
            this.dot1.setTranslationX(((this.progress * 10.0f) - 10.0f) * d2p);
            this.dot2.setTranslationX(0.0f);
            this.dot3.setTranslationX((10.0f - (this.progress * 10.0f)) * d2p);
            this.paint.setColor(-1291845632);
            invalidate();
            float f = this.progress;
            if (f < 0.2d) {
                this.dot2.setProgress(0.0f);
            } else {
                this.dot2.setProgress((f - 0.2f) / 0.8f);
            }
        }

        @Override // com.gen.p172mh.webapp_extensions.views.LiquidView.CircleView, android.view.View
        protected void onDraw(Canvas canvas) {
            int width;
            super.onDraw(canvas);
            float width2 = getWidth() / 2;
            canvas.drawCircle(width2, width2, width - (this.strokeWidth / 2), LiquidView.this.f16029n);
        }
    }

    public void setPosition(float f, float f2) {
        this.f16035t = f;
        this.f16036u = f2;
        m52019e();
    }

    /* renamed from: e */
    void m52019e() {
        ViewGroup viewGroup;
        int i;
        int i2;
        float f = this.f16035t;
        float f2 = this.f16036u;
        if (((ViewGroup) getParent()) != null) {
            int width = getWidth();
            int height = getHeight();
            float f3 = width / 2;
            float min = Math.min(viewGroup.getWidth() - i, Math.max(f3, f));
            float f4 = height / 2;
            float min2 = Math.min(viewGroup.getHeight() - i2, Math.max(f4, f2));
            setTranslationX(min - f3);
            setTranslationY(min2 - f4);
        }
    }

    public void setFirstPosition(float f, float f2) {
        this.f16037v = f;
        this.f16038w = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.gen.mh.webapp_extensions.views.LiquidView$PositionAnimator */
    /* loaded from: classes4.dex */
    public class PositionAnimator extends ValueAnimator {
        public PositionAnimator(final float f, final float f2, final float f3, final float f4) {
            setFloatValues(0.0f, 1.0f);
            addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.PositionAnimator.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float f5 = 1.0f - floatValue;
                    LiquidView.this.setPosition((f * f5) + (f3 * floatValue), (f2 * f5) + (f4 * floatValue));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m52025a(boolean z) {
        float f;
        float f2;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            float d2p = Utils.d2p(getContext(), 20);
            float width = viewGroup.getWidth();
            float height = viewGroup.getHeight();
            double d = this.f16032q / width;
            Double.isNaN(d);
            double abs = Math.abs(d - 0.5d);
            double d2 = this.f16033r / height;
            Double.isNaN(d2);
            if (abs <= Math.abs(d2 - 0.5d) && d2 >= 0.5d) {
                f = Math.min(width - d2p, Math.max(d2p, this.f16032q));
                f2 = height - d2p;
                this.f16015B = 3;
            } else if (d < 0.5d) {
                f2 = Math.min(height - d2p, Math.max(d2p, this.f16033r));
                this.f16015B = 1;
                f = d2p;
            } else {
                f = width - d2p;
                f2 = Math.min(height - d2p, Math.max(d2p, this.f16033r));
                this.f16015B = 2;
            }
            if (z) {
                PositionAnimator positionAnimator = new PositionAnimator(this.f16035t, this.f16036u, f, f2);
                positionAnimator.setDuration(500L);
                positionAnimator.setInterpolator(new EaseOutBounceInterpolator());
                m52022b(f, f2);
                positionAnimator.start();
                return;
            }
            setPosition(f, f2);
        }
    }

    /* renamed from: b */
    public void m52022b(float f, float f2) {
        SharedPreferences.Editor edit = getContext().getSharedPreferences("SP_WEB_APP", 0).edit();
        edit.putFloat("L_TARGET_X", f);
        edit.putFloat("L_TARGET_Y", f2);
        edit.commit();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f16014A) {
            this.f16014A = false;
            ViewGroup viewGroup = (ViewGroup) getParent();
            Utils.d2p(getContext(), 1);
            this.f16035t = this.f16037v;
            this.f16036u = this.f16038w;
        }
        m52019e();
        this.f16032q = this.f16035t;
        this.f16033r = this.f16036u;
        m52025a(false);
    }

    /* renamed from: com.gen.mh.webapp_extensions.views.LiquidView$IconButton */
    /* loaded from: classes4.dex */
    public static class IconButton extends CircleView {
        private float fromX;
        private float fromY;
        ImageView imageView;
        private float positionX;
        private float positionY;
        private float toX;
        private float toY;

        public IconButton(Context context) {
            super(context);
            this.paint = new Paint();
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(1275068416);
            this.paint.setAntiAlias(true);
            this.paint.setDither(true);
            this.imageView = new ImageView(context);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            this.imageView.setLayoutParams(layoutParams);
            addView(this.imageView);
            this.imageView.f16005b.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }

        public ImageView getImageView() {
            return this.imageView;
        }

        public void setPosition(float f, float f2) {
            this.positionX = f;
            this.positionY = f2;
            float d2p = (int) Utils.d2p(getContext(), 20);
            setTranslationX(f - d2p);
            setTranslationY(f2 - d2p);
        }

        public void setTarget(float f, float f2, float f3, float f4) {
            this.fromX = f;
            this.fromY = f2;
            this.toX = f3;
            this.toY = f4;
        }

        public void setProgress(float f) {
            setAlpha(f);
            float f2 = 1.0f - f;
            setPosition((this.fromX * f2) + (this.toX * f), (this.fromY * f2) + (this.toY * f));
            setRotation(f2 * 180.0f * 8.0f);
            Paint paint = this.paint;
            double d = f;
            Double.isNaN(d);
            paint.setColor((((int) (((d * 0.3d) + 0.3d) * 255.0d)) << 24) | 0);
            invalidate();
        }
    }
}

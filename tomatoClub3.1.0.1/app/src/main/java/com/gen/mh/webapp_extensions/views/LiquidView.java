package com.gen.mh.webapp_extensions.views;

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
import android.support.annotation.RequiresApi;
import android.support.v4.app.NotificationCompat;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.utils.interpolator.EaseInBackInterpolator;
import com.gen.mh.webapps.utils.interpolator.EaseOutBackInterpolator;
import com.gen.mh.webapps.utils.interpolator.EaseOutBounceInterpolator;
import com.gen.mh.webapps.utils.interpolator.EaseOutCubicInterpolator;
import java.util.ArrayList;
import java.util.Iterator;

@RequiresApi(api = 11)
/* loaded from: classes.dex */
public class LiquidView extends RelativeLayout {
    LiquidButton a;
    int b;
    float c;
    float d;
    OnButtonClicked f;
    float g;
    float h;
    float j;
    float k;
    float l;
    float m;
    private int n;
    ArrayList<IconButton> e = new ArrayList<>();
    Runnable i = new Runnable() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.4
        @Override // java.lang.Runnable
        public void run() {
            LiquidView.this.e();
        }
    };
    boolean o = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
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
    /* loaded from: classes.dex */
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

        public void setProgress(float f) {
            if (this.progress != f) {
                this.progress = f;
                invalidate();
            }
        }
    }

    /* loaded from: classes.dex */
    public static class IconButton extends CircleView {
        private float fromX;
        private float fromY;
        a imageView;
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
            this.imageView = new a(context);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            this.imageView.setLayoutParams(layoutParams);
            addView(this.imageView);
            this.imageView.b.setScaleType(ImageView.ScaleType.CENTER);
        }

        public a getImageView() {
            return this.imageView;
        }

        public void setPosition(float f, float f2) {
            this.positionX = f;
            this.positionY = f2;
            float d2p = (int) Utils.d2p(getContext(), 20);
            setTranslationX(f - d2p);
            setTranslationY(f2 - d2p);
        }

        public void setProgress(float f) {
            setAlpha(f);
            float f2 = 1.0f - f;
            setPosition((this.fromX * f2) + (this.toX * f), (this.fromY * f2) + (this.toY * f));
            setRotation(f2 * 180.0f * 8.0f);
            this.paint.setColor((((int) (((f * 0.3d) + 0.3d) * 255.0d)) << 24) | 0);
            invalidate();
        }

        public void setTarget(float f, float f2, float f3, float f4) {
            this.fromX = f;
            this.fromY = f2;
            this.toX = f3;
            this.toY = f4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class LiquidButton extends CircleView {
        CircleView dot1;
        DotView dot2;
        CircleView dot3;
        private float progress = 0.0f;

        public LiquidButton(Context context) {
            super(context);
            this.paint = new Paint();
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(1275068416);
            this.paint.setAntiAlias(true);
            this.paint.setDither(true);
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

        private void update() {
            float d2p = Utils.d2p(getContext(), 1);
            this.dot1.setTranslationX(((this.progress * 10.0f) - 10.0f) * d2p);
            this.dot2.setTranslationX(0.0f);
            this.dot3.setTranslationX((10.0f - (this.progress * 10.0f)) * d2p);
            this.paint.setColor((((int) (((this.progress * 0.3d) + 0.3d) * 255.0d)) << 24) | 0);
            invalidate();
            float f = this.progress;
            if (f < 0.2d) {
                this.dot2.setProgress(0.0f);
            } else {
                this.dot2.setProgress((f - 0.2f) / 0.8f);
            }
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
    }

    /* loaded from: classes.dex */
    public interface OnButtonClicked {
        void onClick(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class PositionAnimator extends ValueAnimator {
        public PositionAnimator(final float f, final float f2, final float f3, final float f4) {
            setFloatValues(0.0f, 1.0f);
            addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.PositionAnimator.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    float f5 = 1.0f - floatValue;
                    LiquidView.this.b((f * f5) + (f3 * floatValue), (f2 * f5) + (f4 * floatValue));
                }
            });
        }
    }

    public LiquidView(Context context) {
        super(context);
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.a = new LiquidButton(context);
        int d2p = (int) Utils.d2p(getContext(), 40);
        this.a.setLayoutParams(new RelativeLayout.LayoutParams(d2p, d2p));
        addView(this.a);
        final float d2p2 = Utils.d2p(getContext(), 1);
        this.a.setOnTouchListener(new View.OnTouchListener() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.1
            /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
                if (r8 != 3) goto L25;
             */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1) {
                        int i = LiquidView.this.b;
                        if (i == 3 || i == 1) {
                            LiquidView.this.c();
                        }
                    } else if (action == 2) {
                        LiquidView liquidView = LiquidView.this;
                        int i2 = liquidView.b;
                        if (i2 == 1) {
                            if (liquidView.a(liquidView.c, liquidView.d, motionEvent.getRawX(), motionEvent.getRawY()) > d2p2 * 2.0f) {
                                if (LiquidView.this.a()) {
                                    LiquidView liquidView2 = LiquidView.this;
                                    liquidView2.b = 2;
                                    liquidView2.a(motionEvent.getRawX(), motionEvent.getRawY());
                                    LiquidView.this.b();
                                } else {
                                    LiquidView.this.b = 3;
                                }
                            }
                        } else if (i2 == 2) {
                            liquidView.a(motionEvent.getRawX(), motionEvent.getRawY());
                        }
                    }
                    LiquidView liquidView3 = LiquidView.this;
                    liquidView3.b = 0;
                    liquidView3.a(true);
                } else {
                    LiquidView liquidView4 = LiquidView.this;
                    liquidView4.b = 1;
                    liquidView4.c = motionEvent.getRawX();
                    LiquidView.this.d = motionEvent.getRawY();
                }
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(boolean z) {
        float f;
        float f2;
        int i;
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            float d2p = Utils.d2p(getContext(), 20);
            float width = viewGroup.getWidth();
            float height = viewGroup.getHeight();
            double d = this.g / width;
            double d2 = this.h / height;
            if (Math.abs(d - 0.5d) <= Math.abs(d2 - 0.5d) && d2 >= 0.5d) {
                f = Math.min(width - d2p, Math.max(d2p, this.g));
                f2 = height - d2p;
                i = 3;
            } else if (d < 0.5d) {
                f2 = Math.min(height - d2p, Math.max(d2p, this.h));
                this.n = 1;
                f = d2p;
                if (!z) {
                    PositionAnimator positionAnimator = new PositionAnimator(this.j, this.k, f, f2);
                    positionAnimator.setDuration(500L);
                    positionAnimator.setInterpolator(new EaseOutBounceInterpolator());
                    d(f, f2);
                    positionAnimator.start();
                    return;
                }
                b(f, f2);
                return;
            } else {
                f = width - d2p;
                f2 = Math.min(height - d2p, Math.max(d2p, this.h));
                i = 2;
            }
            this.n = i;
            if (!z) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (getHandler() != null) {
            getHandler().removeCallbacks(this.i);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.a, NotificationCompat.CATEGORY_PROGRESS, 1.0f, 0.0f);
            ofFloat.setInterpolator(new EaseOutCubicInterpolator());
            ofFloat.setDuration(600L);
            if (Build.VERSION.SDK_INT >= 18) {
                ofFloat.setAutoCancel(true);
            }
            ofFloat.start();
            int size = this.e.size();
            for (int i = 0; i < size; i++) {
                final IconButton iconButton = this.e.get(i);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(iconButton, NotificationCompat.CATEGORY_PROGRESS, 1.0f, 0.0f);
                ofFloat2.setInterpolator(new EaseInBackInterpolator());
                ofFloat2.setDuration(600L);
                ofFloat2.setStartDelay(i * 200);
                if (Build.VERSION.SDK_INT >= 18) {
                    ofFloat2.setAutoCancel(true);
                }
                ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.5
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ViewGroup viewGroup = (ViewGroup) iconButton.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(iconButton);
                        }
                    }
                });
                ofFloat2.start();
            }
        }
    }

    float a(float f, float f2, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        return (float) Math.sqrt((f5 * f5) + (f6 * f6));
    }

    void a(float f, float f2) {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            Rect rect = new Rect();
            viewGroup.getDrawingRect(rect);
            this.g = f - rect.left;
            this.h = f2 - rect.top;
        }
    }

    boolean a() {
        return this.a.getProgress() <= 0.0f;
    }

    void b() {
        if (this.b == 2) {
            if (Math.abs(this.g - this.j) > 0.1d || Math.abs(this.h - this.k) > 0.1d) {
                float f = this.j;
                float f2 = f + ((this.g - f) * 0.15f);
                float f3 = this.k;
                b(f2, f3 + ((this.h - f3) * 0.15f));
            }
            getHandler().postDelayed(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.3
                @Override // java.lang.Runnable
                public void run() {
                    LiquidView.this.b();
                }
            }, 20L);
        }
    }

    public void b(float f, float f2) {
        this.j = f;
        this.k = f2;
        d();
    }

    void c() {
        if (this.a.getProgress() == 0.0f) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.a, NotificationCompat.CATEGORY_PROGRESS, 0.0f, 1.0f);
            ofFloat.setInterpolator(new EaseOutCubicInterpolator());
            ofFloat.setDuration(600L);
            if (Build.VERSION.SDK_INT >= 18) {
                ofFloat.setAutoCancel(true);
            }
            ofFloat.start();
            double d = 0.0d;
            double d2 = 0.9424778335276408d;
            if (this.e.size() * 0.9424778335276408d > 3.141592653589793d) {
                d2 = 3.141592653589793d / this.e.size();
            }
            int i = this.n;
            if (i == 1) {
                d = 1.5707963267948966d - (((this.e.size() - 1) * d2) / 2.0d);
            } else if (i == 2) {
                d2 = -d2;
                d = 4.71238898038469d - (((this.e.size() - 1) * d2) / 2.0d);
            } else if (i == 3) {
                d = 3.141592653589793d - (((this.e.size() - 1) * d2) / 2.0d);
            }
            float d2p = Utils.d2p(getContext(), 58);
            int i2 = 0;
            int size = this.e.size();
            while (i2 < size) {
                IconButton iconButton = this.e.get(i2);
                iconButton.setPosition(this.j, this.k);
                float f = this.j;
                double d3 = (i2 * d2) + d;
                int i3 = i2;
                iconButton.setTarget(f, this.k, (((float) Math.sin(d3)) * d2p) + f, this.k + (((float) Math.cos(d3)) * d2p));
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
            getHandler().postDelayed(this.i, 3000L);
        } else if (this.a.getProgress() == 1.0f) {
            e();
        }
    }

    public void c(float f, float f2) {
        this.l = f;
        this.m = f2;
    }

    void d() {
        ViewGroup viewGroup;
        int i;
        int i2;
        float f = this.j;
        float f2 = this.k;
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

    public void d(float f, float f2) {
        SharedPreferences.Editor edit = getContext().getSharedPreferences("SP_WEB_APP", 0).edit();
        edit.putFloat("L_TARGET_X", f);
        edit.putFloat("L_TARGET_Y", f2);
        edit.commit();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.o) {
            this.o = false;
            ViewGroup viewGroup = (ViewGroup) getParent();
            Utils.d2p(getContext(), 1);
            this.j = this.l;
            this.k = this.m;
        }
        d();
        this.g = this.j;
        this.h = this.k;
        a(false);
    }

    public void setIcons(IconButton[] iconButtonArr) {
        Iterator<IconButton> it2 = this.e.iterator();
        while (it2.hasNext()) {
            IconButton next = it2.next();
            next.setOnClickListener(null);
            ViewGroup viewGroup = (ViewGroup) next.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(next);
            }
        }
        this.e.clear();
        int d2p = (int) Utils.d2p(getContext(), 40);
        int length = iconButtonArr.length;
        for (final int i = 0; i < length; i++) {
            IconButton iconButton = iconButtonArr[i];
            iconButton.setLayoutParams(new RelativeLayout.LayoutParams(d2p, d2p));
            this.e.add(iconButton);
            iconButton.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.LiquidView.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    OnButtonClicked onButtonClicked = LiquidView.this.f;
                    if (onButtonClicked != null) {
                        onButtonClicked.onClick(i);
                    }
                }
            });
        }
    }

    public void setOnButtonClicked(OnButtonClicked onButtonClicked) {
        this.f = onButtonClicked;
    }
}

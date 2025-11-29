package com.app.hubert.guide.core;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.app.hubert.guide.C3200a;
import com.app.hubert.guide.model.C3223a;
import com.app.hubert.guide.model.C3224b;
import com.app.hubert.guide.model.C3228e;
import com.app.hubert.guide.model.HighLight;
import com.app.hubert.guide.p093a.AbstractC3204d;
import com.app.hubert.guide.p093a.AbstractanimationAnimation$AnimationListenerC3201a;
import java.util.List;

/* loaded from: classes2.dex */
public class GuideLayout extends FrameLayout {

    /* renamed from: a */
    public static final int f9599a = -1308622848;

    /* renamed from: b */
    public C3223a f9600b;

    /* renamed from: c */
    private C3215b f9601c;

    /* renamed from: d */
    private Paint f9602d;

    /* renamed from: e */
    private AbstractC3213a f9603e;

    /* renamed from: f */
    private float f9604f;

    /* renamed from: g */
    private float f9605g;

    /* renamed from: h */
    private int f9606h;

    /* renamed from: i */
    private boolean f9607i;

    /* renamed from: com.app.hubert.guide.core.GuideLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3213a {
        /* renamed from: a */
        void mo61355a(GuideLayout guideLayout);
    }

    public GuideLayout(Context context, C3223a aVar, C3215b bVar, boolean z) {
        super(context);
        this.f9607i = z;
        m61388b();
        setGuidePage(aVar);
        this.f9601c = bVar;
    }

    private GuideLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private GuideLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    /* renamed from: b */
    private void m61388b() {
        this.f9602d = new Paint();
        this.f9602d.setAntiAlias(true);
        this.f9602d.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        if (this.f9607i) {
            this.f9602d.setMaskFilter(new BlurMaskFilter(10.0f, BlurMaskFilter.Blur.INNER));
        }
        setLayerType(1, null);
        setWillNotDraw(false);
        this.f9606h = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private void setGuidePage(C3223a aVar) {
        this.f9600b = aVar;
        setOnClickListener(new View.OnClickListener() { // from class: com.app.hubert.guide.core.GuideLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (GuideLayout.this.f9600b.m61323b()) {
                    GuideLayout.this.m61394a();
                }
            }
        });
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f9604f = motionEvent.getX();
            this.f9605g = motionEvent.getY();
        } else if (action == 1 || (action != 2 && action == 3)) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (Math.abs(x - this.f9604f) < this.f9606h && Math.abs(y - this.f9605g) < this.f9606h) {
                for (HighLight highLight : this.f9600b.m61320d()) {
                    if (highLight.mo61305a((ViewGroup) getParent()).contains(x, y)) {
                        m61390a(highLight);
                        return true;
                    }
                }
                performClick();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: a */
    private void m61390a(HighLight highLight) {
        C3224b d = highLight.mo61300d();
        if (d != null && d.f9658a != null) {
            d.f9658a.onClick(this);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int e = this.f9600b.m61319e();
        if (e == 0) {
            e = f9599a;
        }
        canvas.drawColor(e);
        m61393a(canvas);
    }

    /* renamed from: a */
    private void m61393a(Canvas canvas) {
        List<HighLight> d = this.f9600b.m61320d();
        if (d != null) {
            for (HighLight highLight : d) {
                RectF a = highLight.mo61305a((ViewGroup) getParent());
                int i = C32124.f9611a[highLight.mo61306a().ordinal()];
                if (i == 1) {
                    canvas.drawCircle(a.centerX(), a.centerY(), highLight.mo61303b(), this.f9602d);
                } else if (i == 2) {
                    canvas.drawOval(a, this.f9602d);
                } else if (i != 3) {
                    canvas.drawRect(a, this.f9602d);
                } else {
                    canvas.drawRoundRect(a, highLight.mo61301c(), highLight.mo61301c(), this.f9602d);
                }
                m61392a(canvas, highLight, a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.app.hubert.guide.core.GuideLayout$4 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C32124 {

        /* renamed from: a */
        static final /* synthetic */ int[] f9611a = new int[HighLight.Shape.values().length];

        static {
            try {
                f9611a[HighLight.Shape.CIRCLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9611a[HighLight.Shape.OVAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9611a[HighLight.Shape.ROUND_RECTANGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9611a[HighLight.Shape.RECTANGLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    private void m61392a(Canvas canvas, HighLight highLight, RectF rectF) {
        C3224b d = highLight.mo61300d();
        if (d != null && d.f9660c != null) {
            d.f9660c.m61414a(canvas, rectF);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m61389a(this.f9600b);
        Animation i = this.f9600b.m61315i();
        if (i != null) {
            startAnimation(i);
        }
    }

    /* renamed from: a */
    private void m61389a(C3223a aVar) {
        removeAllViews();
        int f = aVar.m61318f();
        if (f != 0) {
            View inflate = LayoutInflater.from(getContext()).inflate(f, (ViewGroup) this, false);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            int[] g = aVar.m61317g();
            if (g != null && g.length > 0) {
                for (int i : g) {
                    View findViewById = inflate.findViewById(i);
                    if (findViewById != null) {
                        findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.app.hubert.guide.core.GuideLayout.2
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                GuideLayout.this.m61394a();
                            }
                        });
                    } else {
                        Log.w(C3200a.f9592a, "can't find the view by id : " + i + " which used to remove guide page");
                    }
                }
            }
            AbstractC3204d h = aVar.m61316h();
            if (h != null) {
                h.onLayoutInflated(inflate, this.f9601c);
            }
            addView(inflate, layoutParams);
        }
        List<C3228e> k = aVar.m61313k();
        if (k.size() > 0) {
            for (C3228e eVar : k) {
                addView(eVar.m61297a((ViewGroup) getParent(), this.f9601c));
            }
        }
    }

    public void setOnGuideLayoutDismissListener(AbstractC3213a aVar) {
        this.f9603e = aVar;
    }

    /* renamed from: a */
    public void m61394a() {
        Animation j = this.f9600b.m61314j();
        if (j != null) {
            j.setAnimationListener(new AbstractanimationAnimation$AnimationListenerC3201a() { // from class: com.app.hubert.guide.core.GuideLayout.3
                @Override // com.app.hubert.guide.p093a.AbstractanimationAnimation$AnimationListenerC3201a, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    GuideLayout.this.m61387c();
                }
            });
            startAnimation(j);
            return;
        }
        m61387c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m61387c() {
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
            AbstractC3213a aVar = this.f9603e;
            if (aVar != null) {
                aVar.mo61355a(this);
            }
        }
    }
}

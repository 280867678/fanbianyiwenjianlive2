package com.p391yw.game.floatmenu;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.yw.game.floatmenu.FloatMenuView */
/* loaded from: classes2.dex */
public class FloatMenuView extends View {

    /* renamed from: a */
    private int f28670a;

    /* renamed from: b */
    private Paint f28671b;

    /* renamed from: c */
    private int f28672c;

    /* renamed from: d */
    private int f28673d;

    /* renamed from: e */
    private RectF f28674e;

    /* renamed from: f */
    private int f28675f;

    /* renamed from: g */
    private int f28676g;

    /* renamed from: h */
    private int f28677h;

    /* renamed from: i */
    private int f28678i;

    /* renamed from: j */
    private int f28679j;

    /* renamed from: k */
    private final int f28680k;

    /* renamed from: l */
    private int f28681l;

    /* renamed from: m */
    private int f28682m;

    /* renamed from: n */
    private float f28683n;

    /* renamed from: o */
    private boolean f28684o;

    /* renamed from: p */
    private boolean f28685p;

    /* renamed from: q */
    private List<C6891a> f28686q;

    /* renamed from: r */
    private List<RectF> f28687r;

    /* renamed from: s */
    private AbstractC6890d f28688s;

    /* renamed from: t */
    private ObjectAnimator f28689t;

    /* renamed from: com.yw.game.floatmenu.FloatMenuView$a */
    /* loaded from: classes2.dex */
    public class C6887a extends AbstractC6889c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6887a() {
            super(r2, null);
            FloatMenuView.this = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (FloatMenuView.this.f28688s != null) {
                FloatMenuView.this.m2546m();
                FloatMenuView.this.f28688s.dismiss();
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.FloatMenuView$b */
    /* loaded from: classes2.dex */
    public static class C6888b {

        /* renamed from: a */
        private Context f28691a;

        /* renamed from: b */
        private List<C6891a> f28692b = new ArrayList();

        /* renamed from: c */
        private int f28693c = 0;

        /* renamed from: d */
        private int f28694d = 3;

        /* renamed from: e */
        private boolean f28695e = false;

        /* renamed from: f */
        private int f28696f = -1;

        /* renamed from: g */
        private boolean f28697g = false;

        public C6888b(Context context) {
            this.f28691a = context;
        }

        /* renamed from: a */
        public FloatMenuView m2543a() {
            FloatMenuView floatMenuView = new FloatMenuView(this.f28691a, this.f28694d);
            floatMenuView.setItemList(this.f28692b);
            floatMenuView.setBackgroundColor(this.f28693c);
            floatMenuView.setCicleBg(this.f28695e);
            floatMenuView.m2544o();
            floatMenuView.m2551h(this.f28697g);
            floatMenuView.setMenuBackgroundColor(this.f28696f);
            return floatMenuView;
        }

        /* renamed from: b */
        public C6888b m2542b(boolean z) {
            this.f28697g = z;
            return this;
        }

        /* renamed from: c */
        public C6888b m2541c(int i) {
            this.f28693c = i;
            return this;
        }

        /* renamed from: d */
        public C6888b m2540d(boolean z) {
            this.f28695e = z;
            return this;
        }

        /* renamed from: e */
        public C6888b m2539e(List<C6891a> list) {
            this.f28692b = list;
            return this;
        }

        /* renamed from: f */
        public C6888b m2538f(int i) {
            this.f28696f = i;
            return this;
        }

        /* renamed from: g */
        public C6888b m2537g(int i) {
            this.f28694d = i;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yw.game.floatmenu.FloatMenuView$c */
    /* loaded from: classes2.dex */
    public abstract class AbstractC6889c implements Animator.AnimatorListener {
        private AbstractC6889c() {
            FloatMenuView.this = r1;
        }

        /* synthetic */ AbstractC6889c(FloatMenuView floatMenuView, C6887a c6887a) {
            this();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    /* renamed from: com.yw.game.floatmenu.FloatMenuView$d */
    /* loaded from: classes2.dex */
    public interface AbstractC6890d {
        /* renamed from: a */
        void mo2492a(int i, String str);

        void dismiss();
    }

    public FloatMenuView(Context context) {
        super(context);
        this.f28670a = 4;
        this.f28672c = 16777215;
        this.f28673d = -1;
        this.f28675f = m2556c(50.0f);
        this.f28676g = m2556c(50.0f);
        this.f28677h = 0;
        this.f28678i = m2556c(2.0f);
        this.f28679j = m2556c(4.0f);
        this.f28680k = m2556c(3.0f);
        this.f28681l = m2545n(10.0f);
        this.f28682m = m2545n(12.0f);
        this.f28684o = false;
        this.f28685p = false;
        this.f28686q = new ArrayList();
        this.f28687r = new ArrayList();
    }

    public FloatMenuView(Context context, int i) {
        super(context);
        this.f28670a = 4;
        this.f28672c = 16777215;
        this.f28673d = -1;
        this.f28675f = m2556c(50.0f);
        this.f28676g = m2556c(50.0f);
        this.f28677h = 0;
        this.f28678i = m2556c(2.0f);
        this.f28679j = m2556c(4.0f);
        this.f28680k = m2556c(3.0f);
        this.f28681l = m2545n(10.0f);
        this.f28682m = m2545n(12.0f);
        this.f28684o = false;
        this.f28685p = false;
        this.f28686q = new ArrayList();
        this.f28687r = new ArrayList();
        this.f28670a = i;
        this.f28674e = new RectF(0.0f, 0.0f, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels);
        m2548k();
    }

    public FloatMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28670a = 4;
        this.f28672c = 16777215;
        this.f28673d = -1;
        this.f28675f = m2556c(50.0f);
        this.f28676g = m2556c(50.0f);
        this.f28677h = 0;
        this.f28678i = m2556c(2.0f);
        this.f28679j = m2556c(4.0f);
        this.f28680k = m2556c(3.0f);
        this.f28681l = m2545n(10.0f);
        this.f28682m = m2545n(12.0f);
        this.f28684o = false;
        this.f28685p = false;
        this.f28686q = new ArrayList();
        this.f28687r = new ArrayList();
    }

    public FloatMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28670a = 4;
        this.f28672c = 16777215;
        this.f28673d = -1;
        this.f28675f = m2556c(50.0f);
        this.f28676g = m2556c(50.0f);
        this.f28677h = 0;
        this.f28678i = m2556c(2.0f);
        this.f28679j = m2556c(4.0f);
        this.f28680k = m2556c(3.0f);
        this.f28681l = m2545n(10.0f);
        this.f28682m = m2545n(12.0f);
        this.f28684o = false;
        this.f28685p = false;
        this.f28686q = new ArrayList();
        this.f28687r = new ArrayList();
    }

    /* renamed from: c */
    private int m2556c(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: e */
    private void m2554e(Canvas canvas) {
        this.f28671b.setColor(this.f28672c);
        canvas.drawRect(this.f28674e, this.f28671b);
    }

    /* renamed from: f */
    private void m2553f(Canvas canvas) {
        this.f28687r.clear();
        for (int i = 0; i < this.f28686q.size(); i++) {
            canvas.save();
            this.f28671b.setColor(this.f28673d);
            if (this.f28685p) {
                int i2 = this.f28677h;
                int i3 = this.f28675f;
                canvas.drawCircle(i2 + (i * i3) + (i3 / 2), this.f28683n + (this.f28676g / 2), i3 / 2, this.f28671b);
            } else {
                this.f28671b.setColor(this.f28686q.get(i).f28701c);
                int i4 = this.f28677h;
                int i5 = this.f28675f;
                float f = this.f28683n;
                canvas.drawRect((i * i5) + i4, f, i4 + i5 + (i5 * i), f + this.f28676g, this.f28671b);
            }
            List<RectF> list = this.f28687r;
            int i6 = this.f28677h;
            int i7 = this.f28675f;
            float f2 = this.f28683n;
            list.add(new RectF((i * i7) + i6, f2, i6 + i7 + (i7 * i), this.f28676g + f2));
            this.f28671b.setColor(this.f28686q.get(i).f28701c);
            m2552g(canvas, i);
        }
        canvas.restore();
    }

    /* renamed from: g */
    private void m2552g(Canvas canvas, int i) {
        int i2;
        int i3;
        C6891a c6891a = this.f28686q.get(i);
        if (c6891a.f28702d != null) {
            int i4 = this.f28677h;
            int i5 = this.f28675f;
            float f = i4 + (i5 / 2) + (i * i5);
            float f2 = this.f28683n;
            float f3 = f2 + (i2 / 2);
            float f4 = this.f28676g * 0.5f;
            float m2550i = (f3 - (i3 / 2)) + ((((this.f28676g - f4) - m2550i(c6891a.m2535b(), this.f28671b)) - this.f28679j) / 2.0f);
            this.f28671b.setColor(c6891a.f28700b);
            canvas.drawBitmap(c6891a.f28702d, (Rect) null, new RectF(f - (i5 / 4), m2550i, (i5 / 4) + f, m2550i + f4), this.f28671b);
            if (!TextUtils.isEmpty(c6891a.f28703e) && !c6891a.f28703e.equals("0")) {
                int i6 = this.f28678i;
                float f5 = (this.f28675f / 5) + f + i6;
                float f6 = m2550i + i6;
                int i7 = this.f28684o ? this.f28679j : this.f28680k;
                this.f28671b.setColor(-65536);
                canvas.drawCircle(f5, f6, i7, this.f28671b);
                if (this.f28684o) {
                    this.f28671b.setColor(-1);
                    this.f28671b.setTextSize(this.f28681l);
                    canvas.drawText(c6891a.f28703e, f5 - (m2549j(c6891a.m2536a(), this.f28671b) / 2.0f), f6 + (m2550i(c6891a.m2536a(), this.f28671b) / 2.0f), this.f28671b);
                }
            }
            this.f28671b.setColor(c6891a.f28700b);
            this.f28671b.setTextSize(this.f28682m);
            canvas.drawText(c6891a.f28699a, f - (m2549j(c6891a.m2535b(), this.f28671b) / 2.0f), f3 + (f4 / 2.0f) + (m2550i(c6891a.m2535b(), this.f28671b) / 2.0f), this.f28671b);
        }
    }

    /* renamed from: i */
    private float m2550i(String str, Paint paint) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height() / 1.1f;
    }

    /* renamed from: j */
    private float m2549j(String str, Paint paint) {
        return paint.measureText(str);
    }

    /* renamed from: k */
    private void m2548k() {
        Paint paint = new Paint();
        this.f28671b = paint;
        paint.setAntiAlias(true);
        this.f28671b.setStyle(Paint.Style.FILL);
        this.f28671b.setTextSize(m2545n(12.0f));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.f28689t = ofFloat;
        ofFloat.setDuration(50L);
        this.f28689t.addListener(new C6887a());
        this.f28683n = 0.0f;
        int i = this.f28670a;
        this.f28677h = 0;
    }

    /* renamed from: l */
    private boolean m2547l(PointF pointF, RectF rectF) {
        float f = pointF.x;
        if (f >= rectF.left && f <= rectF.right) {
            float f2 = pointF.y;
            if (f2 >= rectF.top && f2 <= rectF.bottom) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public void m2546m() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    /* renamed from: n */
    private int m2545n(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: d */
    public void m2555d() {
        if (!this.f28689t.isRunning()) {
            this.f28689t.start();
        }
    }

    /* renamed from: h */
    public void m2551h(boolean z) {
        this.f28684o = z;
    }

    /* renamed from: o */
    public void m2544o() {
        if (this.f28686q.size() == 0) {
            return;
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f28670a;
        if (i == 3 || i == 4) {
            m2554e(canvas);
            m2553f(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.f28675f * this.f28686q.size(), this.f28676g);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            for (int i = 0; i < this.f28687r.size(); i++) {
                if (this.f28688s != null && m2547l(new PointF(motionEvent.getX(), motionEvent.getY()), this.f28687r.get(i))) {
                    this.f28688s.mo2492a(i, this.f28686q.get(i).f28699a);
                    return true;
                }
            }
            m2555d();
        }
        return false;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        AbstractC6890d abstractC6890d;
        if (i == 8 && (abstractC6890d = this.f28688s) != null) {
            abstractC6890d.dismiss();
        }
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f28672c = i;
    }

    public void setCicleBg(boolean z) {
        this.f28685p = z;
    }

    public void setItemList(List<C6891a> list) {
        this.f28686q = list;
    }

    public void setMenuBackgroundColor(int i) {
        this.f28673d = i;
    }

    public void setOnMenuClickListener(AbstractC6890d abstractC6890d) {
        this.f28688s = abstractC6890d;
    }
}

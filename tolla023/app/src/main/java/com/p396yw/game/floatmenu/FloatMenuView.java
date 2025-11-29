package com.p396yw.game.floatmenu;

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
    private int f29428a;

    /* renamed from: b */
    private Paint f29429b;

    /* renamed from: c */
    private int f29430c;

    /* renamed from: d */
    private int f29431d;

    /* renamed from: e */
    private RectF f29432e;

    /* renamed from: f */
    private int f29433f;

    /* renamed from: g */
    private int f29434g;

    /* renamed from: h */
    private int f29435h;

    /* renamed from: i */
    private int f29436i;

    /* renamed from: j */
    private int f29437j;

    /* renamed from: k */
    private final int f29438k;

    /* renamed from: l */
    private int f29439l;

    /* renamed from: m */
    private int f29440m;

    /* renamed from: n */
    private float f29441n;

    /* renamed from: o */
    private boolean f29442o;

    /* renamed from: p */
    private boolean f29443p;

    /* renamed from: q */
    private List<C7233a> f29444q;

    /* renamed from: r */
    private List<RectF> f29445r;

    /* renamed from: s */
    private AbstractC7232d f29446s;

    /* renamed from: t */
    private ObjectAnimator f29447t;

    /* renamed from: com.yw.game.floatmenu.FloatMenuView$a */
    /* loaded from: classes2.dex */
    public class C7229a extends AbstractC7231c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7229a() {
            super(r2, null);
            FloatMenuView.this = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (FloatMenuView.this.f29446s != null) {
                FloatMenuView.this.m2675m();
                FloatMenuView.this.f29446s.dismiss();
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.FloatMenuView$b */
    /* loaded from: classes2.dex */
    public static class C7230b {

        /* renamed from: a */
        private Context f29449a;

        /* renamed from: b */
        private List<C7233a> f29450b = new ArrayList();

        /* renamed from: c */
        private int f29451c = 0;

        /* renamed from: d */
        private int f29452d = 3;

        /* renamed from: e */
        private boolean f29453e = false;

        /* renamed from: f */
        private int f29454f = -1;

        /* renamed from: g */
        private boolean f29455g = false;

        public C7230b(Context context) {
            this.f29449a = context;
        }

        /* renamed from: a */
        public FloatMenuView m2672a() {
            FloatMenuView floatMenuView = new FloatMenuView(this.f29449a, this.f29452d);
            floatMenuView.setItemList(this.f29450b);
            floatMenuView.setBackgroundColor(this.f29451c);
            floatMenuView.setCicleBg(this.f29453e);
            floatMenuView.m2673o();
            floatMenuView.m2680h(this.f29455g);
            floatMenuView.setMenuBackgroundColor(this.f29454f);
            return floatMenuView;
        }

        /* renamed from: b */
        public C7230b m2671b(boolean z) {
            this.f29455g = z;
            return this;
        }

        /* renamed from: c */
        public C7230b m2670c(int i) {
            this.f29451c = i;
            return this;
        }

        /* renamed from: d */
        public C7230b m2669d(boolean z) {
            this.f29453e = z;
            return this;
        }

        /* renamed from: e */
        public C7230b m2668e(List<C7233a> list) {
            this.f29450b = list;
            return this;
        }

        /* renamed from: f */
        public C7230b m2667f(int i) {
            this.f29454f = i;
            return this;
        }

        /* renamed from: g */
        public C7230b m2666g(int i) {
            this.f29452d = i;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yw.game.floatmenu.FloatMenuView$c */
    /* loaded from: classes2.dex */
    public abstract class AbstractC7231c implements Animator.AnimatorListener {
        private AbstractC7231c() {
            FloatMenuView.this = r1;
        }

        /* synthetic */ AbstractC7231c(FloatMenuView floatMenuView, C7229a c7229a) {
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
    public interface AbstractC7232d {
        /* renamed from: a */
        void mo2621a(int i, String str);

        void dismiss();
    }

    public FloatMenuView(Context context) {
        super(context);
        this.f29428a = 4;
        this.f29430c = 16777215;
        this.f29431d = -1;
        this.f29433f = m2685c(50.0f);
        this.f29434g = m2685c(50.0f);
        this.f29435h = 0;
        this.f29436i = m2685c(2.0f);
        this.f29437j = m2685c(4.0f);
        this.f29438k = m2685c(3.0f);
        this.f29439l = m2674n(10.0f);
        this.f29440m = m2674n(12.0f);
        this.f29442o = false;
        this.f29443p = false;
        this.f29444q = new ArrayList();
        this.f29445r = new ArrayList();
    }

    public FloatMenuView(Context context, int i) {
        super(context);
        this.f29428a = 4;
        this.f29430c = 16777215;
        this.f29431d = -1;
        this.f29433f = m2685c(50.0f);
        this.f29434g = m2685c(50.0f);
        this.f29435h = 0;
        this.f29436i = m2685c(2.0f);
        this.f29437j = m2685c(4.0f);
        this.f29438k = m2685c(3.0f);
        this.f29439l = m2674n(10.0f);
        this.f29440m = m2674n(12.0f);
        this.f29442o = false;
        this.f29443p = false;
        this.f29444q = new ArrayList();
        this.f29445r = new ArrayList();
        this.f29428a = i;
        this.f29432e = new RectF(0.0f, 0.0f, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels);
        m2677k();
    }

    public FloatMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f29428a = 4;
        this.f29430c = 16777215;
        this.f29431d = -1;
        this.f29433f = m2685c(50.0f);
        this.f29434g = m2685c(50.0f);
        this.f29435h = 0;
        this.f29436i = m2685c(2.0f);
        this.f29437j = m2685c(4.0f);
        this.f29438k = m2685c(3.0f);
        this.f29439l = m2674n(10.0f);
        this.f29440m = m2674n(12.0f);
        this.f29442o = false;
        this.f29443p = false;
        this.f29444q = new ArrayList();
        this.f29445r = new ArrayList();
    }

    public FloatMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29428a = 4;
        this.f29430c = 16777215;
        this.f29431d = -1;
        this.f29433f = m2685c(50.0f);
        this.f29434g = m2685c(50.0f);
        this.f29435h = 0;
        this.f29436i = m2685c(2.0f);
        this.f29437j = m2685c(4.0f);
        this.f29438k = m2685c(3.0f);
        this.f29439l = m2674n(10.0f);
        this.f29440m = m2674n(12.0f);
        this.f29442o = false;
        this.f29443p = false;
        this.f29444q = new ArrayList();
        this.f29445r = new ArrayList();
    }

    /* renamed from: c */
    private int m2685c(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: e */
    private void m2683e(Canvas canvas) {
        this.f29429b.setColor(this.f29430c);
        canvas.drawRect(this.f29432e, this.f29429b);
    }

    /* renamed from: f */
    private void m2682f(Canvas canvas) {
        this.f29445r.clear();
        for (int i = 0; i < this.f29444q.size(); i++) {
            canvas.save();
            this.f29429b.setColor(this.f29431d);
            if (this.f29443p) {
                int i2 = this.f29435h;
                int i3 = this.f29433f;
                canvas.drawCircle(i2 + (i * i3) + (i3 / 2), this.f29441n + (this.f29434g / 2), i3 / 2, this.f29429b);
            } else {
                this.f29429b.setColor(this.f29444q.get(i).f29459c);
                int i4 = this.f29435h;
                int i5 = this.f29433f;
                float f = this.f29441n;
                canvas.drawRect((i * i5) + i4, f, i4 + i5 + (i5 * i), f + this.f29434g, this.f29429b);
            }
            List<RectF> list = this.f29445r;
            int i6 = this.f29435h;
            int i7 = this.f29433f;
            float f2 = this.f29441n;
            list.add(new RectF((i * i7) + i6, f2, i6 + i7 + (i7 * i), this.f29434g + f2));
            this.f29429b.setColor(this.f29444q.get(i).f29459c);
            m2681g(canvas, i);
        }
        canvas.restore();
    }

    /* renamed from: g */
    private void m2681g(Canvas canvas, int i) {
        int i2;
        int i3;
        C7233a c7233a = this.f29444q.get(i);
        if (c7233a.f29460d != null) {
            int i4 = this.f29435h;
            int i5 = this.f29433f;
            float f = i4 + (i5 / 2) + (i * i5);
            float f2 = this.f29441n;
            float f3 = f2 + (i2 / 2);
            float f4 = this.f29434g * 0.5f;
            float m2679i = (f3 - (i3 / 2)) + ((((this.f29434g - f4) - m2679i(c7233a.m2664b(), this.f29429b)) - this.f29437j) / 2.0f);
            this.f29429b.setColor(c7233a.f29458b);
            canvas.drawBitmap(c7233a.f29460d, (Rect) null, new RectF(f - (i5 / 4), m2679i, (i5 / 4) + f, m2679i + f4), this.f29429b);
            if (!TextUtils.isEmpty(c7233a.f29461e) && !c7233a.f29461e.equals("0")) {
                int i6 = this.f29436i;
                float f5 = (this.f29433f / 5) + f + i6;
                float f6 = m2679i + i6;
                int i7 = this.f29442o ? this.f29437j : this.f29438k;
                this.f29429b.setColor(-65536);
                canvas.drawCircle(f5, f6, i7, this.f29429b);
                if (this.f29442o) {
                    this.f29429b.setColor(-1);
                    this.f29429b.setTextSize(this.f29439l);
                    canvas.drawText(c7233a.f29461e, f5 - (m2678j(c7233a.m2665a(), this.f29429b) / 2.0f), f6 + (m2679i(c7233a.m2665a(), this.f29429b) / 2.0f), this.f29429b);
                }
            }
            this.f29429b.setColor(c7233a.f29458b);
            this.f29429b.setTextSize(this.f29440m);
            canvas.drawText(c7233a.f29457a, f - (m2678j(c7233a.m2664b(), this.f29429b) / 2.0f), f3 + (f4 / 2.0f) + (m2679i(c7233a.m2664b(), this.f29429b) / 2.0f), this.f29429b);
        }
    }

    /* renamed from: i */
    private float m2679i(String str, Paint paint) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height() / 1.1f;
    }

    /* renamed from: j */
    private float m2678j(String str, Paint paint) {
        return paint.measureText(str);
    }

    /* renamed from: k */
    private void m2677k() {
        Paint paint = new Paint();
        this.f29429b = paint;
        paint.setAntiAlias(true);
        this.f29429b.setStyle(Paint.Style.FILL);
        this.f29429b.setTextSize(m2674n(12.0f));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.f29447t = ofFloat;
        ofFloat.setDuration(50L);
        this.f29447t.addListener(new C7229a());
        this.f29441n = 0.0f;
        int i = this.f29428a;
        this.f29435h = 0;
    }

    /* renamed from: l */
    private boolean m2676l(PointF pointF, RectF rectF) {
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
    public void m2675m() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    /* renamed from: n */
    private int m2674n(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: d */
    public void m2684d() {
        if (!this.f29447t.isRunning()) {
            this.f29447t.start();
        }
    }

    /* renamed from: h */
    public void m2680h(boolean z) {
        this.f29442o = z;
    }

    /* renamed from: o */
    public void m2673o() {
        if (this.f29444q.size() == 0) {
            return;
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f29428a;
        if (i == 3 || i == 4) {
            m2683e(canvas);
            m2682f(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.f29433f * this.f29444q.size(), this.f29434g);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            for (int i = 0; i < this.f29445r.size(); i++) {
                if (this.f29446s != null && m2676l(new PointF(motionEvent.getX(), motionEvent.getY()), this.f29445r.get(i))) {
                    this.f29446s.mo2621a(i, this.f29444q.get(i).f29457a);
                    return true;
                }
            }
            m2684d();
        }
        return false;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        AbstractC7232d abstractC7232d;
        if (i == 8 && (abstractC7232d = this.f29446s) != null) {
            abstractC7232d.dismiss();
        }
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f29430c = i;
    }

    public void setCicleBg(boolean z) {
        this.f29443p = z;
    }

    public void setItemList(List<C7233a> list) {
        this.f29444q = list;
    }

    public void setMenuBackgroundColor(int i) {
        this.f29431d = i;
    }

    public void setOnMenuClickListener(AbstractC7232d abstractC7232d) {
        this.f29446s = abstractC7232d;
    }
}

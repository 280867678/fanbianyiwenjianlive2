package com.p392yw.game.floatmenu;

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
    private int f25821a;

    /* renamed from: b */
    private Paint f25822b;

    /* renamed from: c */
    private int f25823c;

    /* renamed from: d */
    private int f25824d;

    /* renamed from: e */
    private RectF f25825e;

    /* renamed from: f */
    private int f25826f;

    /* renamed from: g */
    private int f25827g;

    /* renamed from: h */
    private int f25828h;

    /* renamed from: i */
    private int f25829i;

    /* renamed from: j */
    private int f25830j;

    /* renamed from: k */
    private final int f25831k;

    /* renamed from: l */
    private int f25832l;

    /* renamed from: m */
    private int f25833m;

    /* renamed from: n */
    private float f25834n;

    /* renamed from: o */
    private boolean f25835o;

    /* renamed from: p */
    private boolean f25836p;

    /* renamed from: q */
    private List<C6864a> f25837q;

    /* renamed from: r */
    private List<RectF> f25838r;

    /* renamed from: s */
    private AbstractC6863d f25839s;

    /* renamed from: t */
    private ObjectAnimator f25840t;

    /* renamed from: com.yw.game.floatmenu.FloatMenuView$a */
    /* loaded from: classes2.dex */
    public class C6860a extends AbstractC6862c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6860a() {
            super(r2, null);
            FloatMenuView.this = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (FloatMenuView.this.f25839s != null) {
                FloatMenuView.this.m29800m();
                FloatMenuView.this.f25839s.dismiss();
            }
        }
    }

    /* renamed from: com.yw.game.floatmenu.FloatMenuView$b */
    /* loaded from: classes2.dex */
    public static class C6861b {

        /* renamed from: a */
        private Context f25842a;

        /* renamed from: b */
        private List<C6864a> f25843b = new ArrayList();

        /* renamed from: c */
        private int f25844c = 0;

        /* renamed from: d */
        private int f25845d = 3;

        /* renamed from: e */
        private boolean f25846e = false;

        /* renamed from: f */
        private int f25847f = -1;

        /* renamed from: g */
        private boolean f25848g = false;

        public C6861b(Context context) {
            this.f25842a = context;
        }

        /* renamed from: a */
        public FloatMenuView mo24540a() {
            FloatMenuView floatMenuView = new FloatMenuView(this.f25842a, this.f25845d);
            floatMenuView.setItemList(this.f25843b);
            floatMenuView.setBackgroundColor(this.f25844c);
            floatMenuView.setCicleBg(this.f25846e);
            floatMenuView.mo24529o();
            floatMenuView.mo24528h(this.f25848g);
            floatMenuView.setMenuBackgroundColor(this.f25847f);
            return floatMenuView;
        }

        /* renamed from: b */
        public C6861b mo24541b(boolean z) {
            this.f25848g = z;
            return this;
        }

        /* renamed from: c */
        public C6861b mo24542c(int i) {
            this.f25844c = i;
            return this;
        }

        /* renamed from: d */
        public C6861b mo24543d(boolean z) {
            this.f25846e = z;
            return this;
        }

        /* renamed from: e */
        public C6861b mo24544e(List<C6864a> list) {
            this.f25843b = list;
            return this;
        }

        /* renamed from: f */
        public C6861b mo24545f(int i) {
            this.f25847f = i;
            return this;
        }

        /* renamed from: g */
        public C6861b mo24546g(int i) {
            this.f25845d = i;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.yw.game.floatmenu.FloatMenuView$c */
    /* loaded from: classes2.dex */
    public abstract class AbstractC6862c implements Animator.AnimatorListener {
        private AbstractC6862c() {
            FloatMenuView.this = r1;
        }

        /* synthetic */ AbstractC6862c(FloatMenuView floatMenuView, C6860a c6860a) {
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
    public interface AbstractC6863d {
        /* renamed from: a */
        void mo21394a(int i, String str);

        void dismiss();
    }

    public FloatMenuView(Context context) {
        super(context);
        this.f25821a = 4;
        this.f25823c = 16777215;
        this.f25824d = -1;
        this.f25826f = m29792c(50.0f);
        this.f25827g = m29792c(50.0f);
        this.f25828h = 0;
        this.f25829i = m29792c(2.0f);
        this.f25830j = m29792c(4.0f);
        this.f25831k = m29792c(3.0f);
        this.f25832l = m29801n(10.0f);
        this.f25833m = m29801n(12.0f);
        this.f25835o = false;
        this.f25836p = false;
        this.f25837q = new ArrayList();
        this.f25838r = new ArrayList();
    }

    public FloatMenuView(Context context, int i) {
        super(context);
        this.f25821a = 4;
        this.f25823c = 16777215;
        this.f25824d = -1;
        this.f25826f = m29792c(50.0f);
        this.f25827g = m29792c(50.0f);
        this.f25828h = 0;
        this.f25829i = m29792c(2.0f);
        this.f25830j = m29792c(4.0f);
        this.f25831k = m29792c(3.0f);
        this.f25832l = m29801n(10.0f);
        this.f25833m = m29801n(12.0f);
        this.f25835o = false;
        this.f25836p = false;
        this.f25837q = new ArrayList();
        this.f25838r = new ArrayList();
        this.f25821a = i;
        this.f25825e = new RectF(0.0f, 0.0f, getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels);
        m29798k();
    }

    public FloatMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f25821a = 4;
        this.f25823c = 16777215;
        this.f25824d = -1;
        this.f25826f = m29792c(50.0f);
        this.f25827g = m29792c(50.0f);
        this.f25828h = 0;
        this.f25829i = m29792c(2.0f);
        this.f25830j = m29792c(4.0f);
        this.f25831k = m29792c(3.0f);
        this.f25832l = m29801n(10.0f);
        this.f25833m = m29801n(12.0f);
        this.f25835o = false;
        this.f25836p = false;
        this.f25837q = new ArrayList();
        this.f25838r = new ArrayList();
    }

    public FloatMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f25821a = 4;
        this.f25823c = 16777215;
        this.f25824d = -1;
        this.f25826f = m29792c(50.0f);
        this.f25827g = m29792c(50.0f);
        this.f25828h = 0;
        this.f25829i = m29792c(2.0f);
        this.f25830j = m29792c(4.0f);
        this.f25831k = m29792c(3.0f);
        this.f25832l = m29801n(10.0f);
        this.f25833m = m29801n(12.0f);
        this.f25835o = false;
        this.f25836p = false;
        this.f25837q = new ArrayList();
        this.f25838r = new ArrayList();
    }

    /* renamed from: c */
    private int m29792c(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: e */
    private void m29793e(Canvas canvas) {
        this.f25822b.setColor(this.f25823c);
        canvas.drawRect(this.f25825e, this.f25822b);
    }

    /* renamed from: f */
    private void m29794f(Canvas canvas) {
        this.f25838r.clear();
        for (int i = 0; i < this.f25837q.size(); i++) {
            canvas.save();
            this.f25822b.setColor(this.f25824d);
            if (this.f25836p) {
                int i2 = this.f25828h;
                int i3 = this.f25826f;
                canvas.drawCircle(i2 + (i * i3) + (i3 / 2), this.f25834n + (this.f25827g / 2), i3 / 2, this.f25822b);
            } else {
                this.f25822b.setColor(this.f25837q.get(i).f25852c);
                int i4 = this.f25828h;
                int i5 = this.f25826f;
                float f = this.f25834n;
                canvas.drawRect((i * i5) + i4, f, i4 + i5 + (i5 * i), f + this.f25827g, this.f25822b);
            }
            List<RectF> list = this.f25838r;
            int i6 = this.f25828h;
            int i7 = this.f25826f;
            float f2 = this.f25834n;
            list.add(new RectF((i * i7) + i6, f2, i6 + i7 + (i7 * i), this.f25827g + f2));
            this.f25822b.setColor(this.f25837q.get(i).f25852c);
            m29795g(canvas, i);
        }
        canvas.restore();
    }

    /* renamed from: g */
    private void m29795g(Canvas canvas, int i) {
        int i2;
        int i3;
        C6864a c6864a = this.f25837q.get(i);
        if (c6864a.f25853d != null) {
            int i4 = this.f25828h;
            int i5 = this.f25826f;
            float f = i4 + (i5 / 2) + (i * i5);
            float f2 = this.f25834n;
            float f3 = f2 + (i2 / 2);
            float f4 = this.f25827g * 0.5f;
            float m29796i = (f3 - (i3 / 2)) + ((((this.f25827g - f4) - m29796i(c6864a.mo24551b(), this.f25822b)) - this.f25830j) / 2.0f);
            this.f25822b.setColor(c6864a.f25851b);
            canvas.drawBitmap(c6864a.f25853d, (Rect) null, new RectF(f - (i5 / 4), m29796i, (i5 / 4) + f, m29796i + f4), this.f25822b);
            if (!TextUtils.isEmpty(c6864a.f25854e) && !c6864a.f25854e.equals("0")) {
                int i6 = this.f25829i;
                float f5 = (this.f25826f / 5) + f + i6;
                float f6 = m29796i + i6;
                int i7 = this.f25835o ? this.f25830j : this.f25831k;
                this.f25822b.setColor(-65536);
                canvas.drawCircle(f5, f6, i7, this.f25822b);
                if (this.f25835o) {
                    this.f25822b.setColor(-1);
                    this.f25822b.setTextSize(this.f25832l);
                    canvas.drawText(c6864a.f25854e, f5 - (m29797j(c6864a.mo24550a(), this.f25822b) / 2.0f), f6 + (m29796i(c6864a.mo24550a(), this.f25822b) / 2.0f), this.f25822b);
                }
            }
            this.f25822b.setColor(c6864a.f25851b);
            this.f25822b.setTextSize(this.f25833m);
            canvas.drawText(c6864a.f25850a, f - (m29797j(c6864a.mo24551b(), this.f25822b) / 2.0f), f3 + (f4 / 2.0f) + (m29796i(c6864a.mo24551b(), this.f25822b) / 2.0f), this.f25822b);
        }
    }

    /* renamed from: i */
    private float m29796i(String str, Paint paint) {
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height() / 1.1f;
    }

    /* renamed from: j */
    private float m29797j(String str, Paint paint) {
        return paint.measureText(str);
    }

    /* renamed from: k */
    private void m29798k() {
        Paint paint = new Paint();
        this.f25822b = paint;
        paint.setAntiAlias(true);
        this.f25822b.setStyle(Paint.Style.FILL);
        this.f25822b.setTextSize(m29801n(12.0f));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        this.f25840t = ofFloat;
        ofFloat.setDuration(50L);
        this.f25840t.addListener(new C6860a());
        this.f25834n = 0.0f;
        int i = this.f25821a;
        this.f25828h = 0;
    }

    /* renamed from: l */
    private boolean m29799l(PointF pointF, RectF rectF) {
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
    public void m29800m() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    /* renamed from: n */
    private int m29801n(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: d */
    public void mo24527d() {
        if (!this.f25840t.isRunning()) {
            this.f25840t.start();
        }
    }

    /* renamed from: h */
    public void mo24528h(boolean z) {
        this.f25835o = z;
    }

    /* renamed from: o */
    public void mo24529o() {
        if (this.f25837q.size() == 0) {
            return;
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = this.f25821a;
        if (i == 3 || i == 4) {
            m29793e(canvas);
            m29794f(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(this.f25826f * this.f25837q.size(), this.f25827g);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            for (int i = 0; i < this.f25838r.size(); i++) {
                if (this.f25839s != null && m29799l(new PointF(motionEvent.getX(), motionEvent.getY()), this.f25838r.get(i))) {
                    this.f25839s.mo21394a(i, this.f25837q.get(i).f25850a);
                    return true;
                }
            }
            mo24527d();
        }
        return false;
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        AbstractC6863d abstractC6863d;
        if (i == 8 && (abstractC6863d = this.f25839s) != null) {
            abstractC6863d.dismiss();
        }
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f25823c = i;
    }

    public void setCicleBg(boolean z) {
        this.f25836p = z;
    }

    public void setItemList(List<C6864a> list) {
        this.f25837q = list;
    }

    public void setMenuBackgroundColor(int i) {
        this.f25824d = i;
    }

    public void setOnMenuClickListener(AbstractC6863d abstractC6863d) {
        this.f25839s = abstractC6863d;
    }
}

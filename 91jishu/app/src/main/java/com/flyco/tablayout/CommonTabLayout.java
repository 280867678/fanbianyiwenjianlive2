package com.flyco.tablayout;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.tablayout.p315d.AbstractC4211a;
import com.flyco.tablayout.p315d.AbstractC4212b;
import com.flyco.tablayout.p316e.C4213a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class CommonTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: A */
    private boolean f15534A;

    /* renamed from: B */
    private int f15535B;

    /* renamed from: C */
    private int f15536C;

    /* renamed from: D */
    private float f15537D;

    /* renamed from: G */
    private int f15538G;

    /* renamed from: H */
    private int f15539H;

    /* renamed from: I */
    private float f15540I;

    /* renamed from: J */
    private float f15541J;

    /* renamed from: K */
    private float f15542K;

    /* renamed from: L */
    private int f15543L;

    /* renamed from: M */
    private int f15544M;

    /* renamed from: N */
    private int f15545N;

    /* renamed from: O */
    private boolean f15546O;

    /* renamed from: P */
    private boolean f15547P;

    /* renamed from: Q */
    private int f15548Q;

    /* renamed from: R */
    private float f15549R;

    /* renamed from: S */
    private float f15550S;

    /* renamed from: T */
    private float f15551T;

    /* renamed from: U */
    private int f15552U;

    /* renamed from: V */
    private ValueAnimator f15553V;

    /* renamed from: W */
    private OvershootInterpolator f15554W;

    /* renamed from: a */
    private Context f15555a;

    /* renamed from: a0 */
    private C4213a f15556a0;

    /* renamed from: b */
    private ArrayList<AbstractC4211a> f15557b;

    /* renamed from: b0 */
    private boolean f15558b0;

    /* renamed from: c */
    private LinearLayout f15559c;

    /* renamed from: c0 */
    private Paint f15560c0;

    /* renamed from: d */
    private int f15561d;

    /* renamed from: d0 */
    private SparseArray<Boolean> f15562d0;

    /* renamed from: e */
    private int f15563e;

    /* renamed from: e0 */
    private AbstractC4212b f15564e0;

    /* renamed from: f */
    private int f15565f;

    /* renamed from: f0 */
    private C4202b f15566f0;

    /* renamed from: g */
    private Rect f15567g;

    /* renamed from: g0 */
    private C4202b f15568g0;

    /* renamed from: h */
    private GradientDrawable f15569h;

    /* renamed from: i */
    private Paint f15570i;

    /* renamed from: j */
    private Paint f15571j;

    /* renamed from: k */
    private Paint f15572k;

    /* renamed from: l */
    private Path f15573l;

    /* renamed from: m */
    private int f15574m;

    /* renamed from: n */
    private float f15575n;

    /* renamed from: o */
    private boolean f15576o;

    /* renamed from: p */
    private float f15577p;

    /* renamed from: q */
    private int f15578q;

    /* renamed from: r */
    private float f15579r;

    /* renamed from: s */
    private float f15580s;

    /* renamed from: t */
    private float f15581t;

    /* renamed from: u */
    private float f15582u;

    /* renamed from: v */
    private float f15583v;

    /* renamed from: w */
    private float f15584w;

    /* renamed from: x */
    private float f15585x;

    /* renamed from: y */
    private long f15586y;

    /* renamed from: z */
    private boolean f15587z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.CommonTabLayout$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4201a implements View.OnClickListener {
        View$OnClickListenerC4201a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (CommonTabLayout.this.f15561d == intValue) {
                if (CommonTabLayout.this.f15564e0 == null) {
                    return;
                }
                CommonTabLayout.this.f15564e0.m12400a(intValue);
                return;
            }
            CommonTabLayout.this.setCurrentTab(intValue);
            if (CommonTabLayout.this.f15564e0 == null) {
                return;
            }
            CommonTabLayout.this.f15564e0.m12399b(intValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.CommonTabLayout$b */
    /* loaded from: classes.dex */
    public class C4202b {

        /* renamed from: a */
        public float f15589a;

        /* renamed from: b */
        public float f15590b;

        C4202b() {
        }
    }

    /* renamed from: com.flyco.tablayout.CommonTabLayout$c */
    /* loaded from: classes.dex */
    class C4203c implements TypeEvaluator<C4202b> {
        C4203c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public C4202b evaluate(float f, C4202b c4202b, C4202b c4202b2) {
            float f2 = c4202b.f15589a;
            float f3 = c4202b.f15590b;
            float f4 = f3 + (f * (c4202b2.f15590b - f3));
            C4202b c4202b3 = new C4202b();
            c4202b3.f15589a = f2 + ((c4202b2.f15589a - f2) * f);
            c4202b3.f15590b = f4;
            return c4202b3;
        }
    }

    public CommonTabLayout(Context context) {
        this(context, null, 0);
    }

    public CommonTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CommonTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f15557b = new ArrayList<>();
        this.f15567g = new Rect();
        this.f15569h = new GradientDrawable();
        this.f15570i = new Paint(1);
        this.f15571j = new Paint(1);
        this.f15572k = new Paint(1);
        this.f15573l = new Path();
        this.f15574m = 0;
        this.f15554W = new OvershootInterpolator(1.5f);
        this.f15558b0 = true;
        this.f15560c0 = new Paint(1);
        this.f15562d0 = new SparseArray<>();
        this.f15566f0 = new C4202b();
        this.f15568g0 = new C4202b();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f15555a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15559c = linearLayout;
        addView(linearLayout);
        m12435h(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f15552U = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(new C4203c(), this.f15568g0, this.f15566f0);
        this.f15553V = ofObject;
        ofObject.addUpdateListener(this);
    }

    /* renamed from: c */
    private void m12440c(int i, View view) {
        ((TextView) view.findViewById(C4208a.f15691b)).setText(this.f15557b.get(i).m12402b());
        ((ImageView) view.findViewById(C4208a.f15690a)).setImageResource(this.f15557b.get(i).m12401c());
        view.setOnClickListener(new View$OnClickListenerC4201a());
        LinearLayout.LayoutParams layoutParams = this.f15576o ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        if (this.f15577p > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) this.f15577p, -1);
        }
        this.f15559c.addView(view, i, layoutParams);
    }

    /* renamed from: d */
    private void m12439d() {
        View childAt = this.f15559c.getChildAt(this.f15561d);
        Rect rect = this.f15567g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (this.f15580s < 0.0f) {
            return;
        }
        float f = this.f15580s;
        float left = childAt.getLeft() + ((childAt.getWidth() - f) / 2.0f);
        Rect rect2 = this.f15567g;
        int i = (int) left;
        rect2.left = i;
        rect2.right = (int) (i + f);
    }

    /* renamed from: e */
    private void m12438e() {
        View childAt = this.f15559c.getChildAt(this.f15561d);
        this.f15566f0.f15589a = childAt.getLeft();
        this.f15566f0.f15590b = childAt.getRight();
        View childAt2 = this.f15559c.getChildAt(this.f15563e);
        this.f15568g0.f15589a = childAt2.getLeft();
        this.f15568g0.f15590b = childAt2.getRight();
        C4202b c4202b = this.f15568g0;
        float f = c4202b.f15589a;
        C4202b c4202b2 = this.f15566f0;
        if (f == c4202b2.f15589a && c4202b.f15590b == c4202b2.f15590b) {
            invalidate();
            return;
        }
        this.f15553V.setObjectValues(c4202b, c4202b2);
        if (this.f15534A) {
            this.f15553V.setInterpolator(this.f15554W);
        }
        if (this.f15586y < 0) {
            this.f15586y = this.f15534A ? 500L : 250L;
        }
        this.f15553V.setDuration(this.f15586y);
        this.f15553V.start();
    }

    /* renamed from: h */
    private void m12435h(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4210c.f15737a);
        int i = obtainStyledAttributes.getInt(C4210c.f15777u, 0);
        this.f15574m = i;
        this.f15578q = obtainStyledAttributes.getColor(C4210c.f15761m, Color.parseColor(i == 2 ? "#4B6A87" : "#ffffff"));
        int i2 = C4210c.f15767p;
        int i3 = this.f15574m;
        if (i3 == 1) {
            f = 4.0f;
        } else {
            f = i3 == 2 ? -1 : 2;
        }
        this.f15579r = obtainStyledAttributes.getDimension(i2, m12437f(f));
        this.f15580s = obtainStyledAttributes.getDimension(C4210c.f15779v, m12437f(this.f15574m == 1 ? 10.0f : -1.0f));
        this.f15581t = obtainStyledAttributes.getDimension(C4210c.f15763n, m12437f(this.f15574m == 2 ? -1.0f : 0.0f));
        this.f15582u = obtainStyledAttributes.getDimension(C4210c.f15771r, m12437f(0.0f));
        float f2 = 7.0f;
        this.f15583v = obtainStyledAttributes.getDimension(C4210c.f15775t, m12437f(this.f15574m == 2 ? 7.0f : 0.0f));
        this.f15584w = obtainStyledAttributes.getDimension(C4210c.f15773s, m12437f(0.0f));
        int i4 = C4210c.f15769q;
        if (this.f15574m != 2) {
            f2 = 0.0f;
        }
        this.f15585x = obtainStyledAttributes.getDimension(i4, m12437f(f2));
        this.f15587z = obtainStyledAttributes.getBoolean(C4210c.f15757k, true);
        this.f15534A = obtainStyledAttributes.getBoolean(C4210c.f15759l, true);
        this.f15586y = obtainStyledAttributes.getInt(C4210c.f15755j, -1);
        this.f15535B = obtainStyledAttributes.getInt(C4210c.f15765o, 80);
        this.f15536C = obtainStyledAttributes.getColor(C4210c.f15706E, Color.parseColor("#ffffff"));
        this.f15537D = obtainStyledAttributes.getDimension(C4210c.f15710G, m12437f(0.0f));
        this.f15538G = obtainStyledAttributes.getInt(C4210c.f15708F, 80);
        this.f15539H = obtainStyledAttributes.getColor(C4210c.f15739b, Color.parseColor("#ffffff"));
        this.f15540I = obtainStyledAttributes.getDimension(C4210c.f15743d, m12437f(0.0f));
        this.f15541J = obtainStyledAttributes.getDimension(C4210c.f15741c, m12437f(12.0f));
        this.f15542K = obtainStyledAttributes.getDimension(C4210c.f15704D, m12434i(13.0f));
        this.f15543L = obtainStyledAttributes.getColor(C4210c.f15700B, Color.parseColor("#ffffff"));
        this.f15544M = obtainStyledAttributes.getColor(C4210c.f15702C, Color.parseColor("#AAffffff"));
        this.f15545N = obtainStyledAttributes.getInt(C4210c.f15698A, 0);
        this.f15546O = obtainStyledAttributes.getBoolean(C4210c.f15787z, false);
        this.f15547P = obtainStyledAttributes.getBoolean(C4210c.f15751h, true);
        this.f15548Q = obtainStyledAttributes.getInt(C4210c.f15745e, 48);
        this.f15549R = obtainStyledAttributes.getDimension(C4210c.f15753i, m12437f(0.0f));
        this.f15550S = obtainStyledAttributes.getDimension(C4210c.f15747f, m12437f(0.0f));
        this.f15551T = obtainStyledAttributes.getDimension(C4210c.f15749g, m12437f(2.5f));
        this.f15576o = obtainStyledAttributes.getBoolean(C4210c.f15783x, true);
        float dimension = obtainStyledAttributes.getDimension(C4210c.f15785y, m12437f(-1.0f));
        this.f15577p = dimension;
        this.f15575n = obtainStyledAttributes.getDimension(C4210c.f15781w, (this.f15576o || dimension > 0.0f) ? m12437f(0.0f) : m12437f(10.0f));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: j */
    private void m12433j(int i) {
        int i2 = 0;
        while (i2 < this.f15565f) {
            View childAt = this.f15559c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C4208a.f15691b);
            textView.setTextColor(z ? this.f15543L : this.f15544M);
            ImageView imageView = (ImageView) childAt.findViewById(C4208a.f15690a);
            AbstractC4211a abstractC4211a = this.f15557b.get(i2);
            imageView.setImageResource(z ? abstractC4211a.m12403a() : abstractC4211a.m12401c());
            if (this.f15545N == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: k */
    private void m12432k() {
        int i = 0;
        while (i < this.f15565f) {
            View childAt = this.f15559c.getChildAt(i);
            float f = this.f15575n;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C4208a.f15691b);
            textView.setTextColor(i == this.f15561d ? this.f15543L : this.f15544M);
            textView.setTextSize(0, this.f15542K);
            if (this.f15546O) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f15545N;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            ImageView imageView = (ImageView) childAt.findViewById(C4208a.f15690a);
            if (this.f15547P) {
                imageView.setVisibility(0);
                AbstractC4211a abstractC4211a = this.f15557b.get(i);
                imageView.setImageResource(i == this.f15561d ? abstractC4211a.m12403a() : abstractC4211a.m12401c());
                float f2 = this.f15549R;
                int i3 = -2;
                int i4 = f2 <= 0.0f ? -2 : (int) f2;
                float f3 = this.f15550S;
                if (f3 > 0.0f) {
                    i3 = (int) f3;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i3);
                int i5 = this.f15548Q;
                if (i5 == 3) {
                    layoutParams.rightMargin = (int) this.f15551T;
                } else if (i5 == 5) {
                    layoutParams.leftMargin = (int) this.f15551T;
                } else if (i5 == 80) {
                    layoutParams.topMargin = (int) this.f15551T;
                } else {
                    layoutParams.bottomMargin = (int) this.f15551T;
                }
                imageView.setLayoutParams(layoutParams);
            } else {
                imageView.setVisibility(8);
            }
            i++;
        }
    }

    /* renamed from: f */
    protected int m12437f(float f) {
        return (int) ((f * this.f15555a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: g */
    public void m12436g() {
        Context context;
        int i;
        this.f15559c.removeAllViews();
        this.f15565f = this.f15557b.size();
        for (int i2 = 0; i2 < this.f15565f; i2++) {
            int i3 = this.f15548Q;
            if (i3 == 3) {
                context = this.f15555a;
                i = C4209b.f15694c;
            } else if (i3 == 5) {
                context = this.f15555a;
                i = C4209b.f15695d;
            } else if (i3 == 80) {
                context = this.f15555a;
                i = C4209b.f15693b;
            } else {
                context = this.f15555a;
                i = C4209b.f15697f;
            }
            View inflate = View.inflate(context, i, null);
            inflate.setTag(Integer.valueOf(i2));
            m12440c(i2, inflate);
        }
        m12432k();
    }

    public int getCurrentTab() {
        return this.f15561d;
    }

    public int getDividerColor() {
        return this.f15539H;
    }

    public float getDividerPadding() {
        return this.f15541J;
    }

    public float getDividerWidth() {
        return this.f15540I;
    }

    public int getIconGravity() {
        return this.f15548Q;
    }

    public float getIconHeight() {
        return this.f15550S;
    }

    public float getIconMargin() {
        return this.f15551T;
    }

    public float getIconWidth() {
        return this.f15549R;
    }

    public long getIndicatorAnimDuration() {
        return this.f15586y;
    }

    public int getIndicatorColor() {
        return this.f15578q;
    }

    public float getIndicatorCornerRadius() {
        return this.f15581t;
    }

    public float getIndicatorHeight() {
        return this.f15579r;
    }

    public float getIndicatorMarginBottom() {
        return this.f15585x;
    }

    public float getIndicatorMarginLeft() {
        return this.f15582u;
    }

    public float getIndicatorMarginRight() {
        return this.f15584w;
    }

    public float getIndicatorMarginTop() {
        return this.f15583v;
    }

    public int getIndicatorStyle() {
        return this.f15574m;
    }

    public float getIndicatorWidth() {
        return this.f15580s;
    }

    public int getTabCount() {
        return this.f15565f;
    }

    public float getTabPadding() {
        return this.f15575n;
    }

    public float getTabWidth() {
        return this.f15577p;
    }

    public int getTextBold() {
        return this.f15545N;
    }

    public int getTextSelectColor() {
        return this.f15543L;
    }

    public int getTextUnselectColor() {
        return this.f15544M;
    }

    public float getTextsize() {
        return this.f15542K;
    }

    public int getUnderlineColor() {
        return this.f15536C;
    }

    public float getUnderlineHeight() {
        return this.f15537D;
    }

    /* renamed from: i */
    protected int m12434i(float f) {
        return (int) ((f * this.f15555a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        View childAt = this.f15559c.getChildAt(this.f15561d);
        C4202b c4202b = (C4202b) valueAnimator.getAnimatedValue();
        Rect rect = this.f15567g;
        float f = c4202b.f15589a;
        rect.left = (int) f;
        rect.right = (int) c4202b.f15590b;
        if (this.f15580s >= 0.0f) {
            float f2 = this.f15580s;
            float width = f + ((childAt.getWidth() - f2) / 2.0f);
            Rect rect2 = this.f15567g;
            int i = (int) width;
            rect2.left = i;
            rect2.right = (int) (i + f2);
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onDraw(Canvas canvas) {
        int i;
        Rect rect;
        float f;
        float width;
        float f2;
        super.onDraw(canvas);
        if (isInEditMode() || this.f15565f <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        float f3 = this.f15540I;
        if (f3 > 0.0f) {
            this.f15571j.setStrokeWidth(f3);
            this.f15571j.setColor(this.f15539H);
            for (int i2 = 0; i2 < this.f15565f - 1; i2++) {
                View childAt = this.f15559c.getChildAt(i2);
                canvas.drawLine(childAt.getRight() + paddingLeft, this.f15541J, childAt.getRight() + paddingLeft, height - this.f15541J, this.f15571j);
            }
        }
        if (this.f15537D > 0.0f) {
            this.f15570i.setColor(this.f15536C);
            float f4 = paddingLeft;
            if (this.f15538G == 80) {
                f2 = height;
                f = f2 - this.f15537D;
                width = this.f15559c.getWidth() + paddingLeft;
            } else {
                f = 0.0f;
                width = this.f15559c.getWidth() + paddingLeft;
                f2 = this.f15537D;
            }
            canvas.drawRect(f4, f, width, f2, this.f15570i);
        }
        if (this.f15587z) {
            if (this.f15558b0) {
                this.f15558b0 = false;
            }
            i = this.f15574m;
            if (i != 1) {
                if (this.f15579r <= 0.0f) {
                    return;
                }
                this.f15572k.setColor(this.f15578q);
                this.f15573l.reset();
                float f5 = height;
                this.f15573l.moveTo(this.f15567g.left + paddingLeft, f5);
                Path path = this.f15573l;
                Rect rect2 = this.f15567g;
                path.lineTo((rect2.left / 2) + paddingLeft + (rect2.right / 2), f5 - this.f15579r);
                this.f15573l.lineTo(paddingLeft + this.f15567g.right, f5);
                this.f15573l.close();
                canvas.drawPath(this.f15573l, this.f15572k);
                return;
            }
            if (i == 2) {
                if (this.f15579r < 0.0f) {
                    this.f15579r = (height - this.f15583v) - this.f15585x;
                }
                float f6 = this.f15579r;
                if (f6 <= 0.0f) {
                    return;
                }
                float f7 = this.f15581t;
                if (f7 < 0.0f || f7 > f6 / 2.0f) {
                    this.f15581t = f6 / 2.0f;
                }
                this.f15569h.setColor(this.f15578q);
                GradientDrawable gradientDrawable = this.f15569h;
                int i3 = ((int) this.f15582u) + paddingLeft + this.f15567g.left;
                float f8 = this.f15583v;
                gradientDrawable.setBounds(i3, (int) f8, (int) ((paddingLeft + rect.right) - this.f15584w), (int) (f8 + this.f15579r));
            } else if (this.f15579r <= 0.0f) {
                return;
            } else {
                this.f15569h.setColor(this.f15578q);
                if (this.f15535B == 80) {
                    GradientDrawable gradientDrawable2 = this.f15569h;
                    Rect rect3 = this.f15567g;
                    float f9 = this.f15585x;
                    gradientDrawable2.setBounds(((int) this.f15582u) + paddingLeft + rect3.left, (height - ((int) this.f15579r)) - ((int) f9), (paddingLeft + rect3.right) - ((int) this.f15584w), height - ((int) f9));
                } else {
                    GradientDrawable gradientDrawable3 = this.f15569h;
                    Rect rect4 = this.f15567g;
                    int i4 = ((int) this.f15582u) + paddingLeft + rect4.left;
                    float f10 = this.f15583v;
                    gradientDrawable3.setBounds(i4, (int) f10, (paddingLeft + rect4.right) - ((int) this.f15584w), ((int) this.f15579r) + ((int) f10));
                }
            }
            this.f15569h.setCornerRadius(this.f15581t);
            this.f15569h.draw(canvas);
            return;
        }
        m12439d();
        i = this.f15574m;
        if (i != 1) {
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f15561d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f15561d != 0 && this.f15559c.getChildCount() > 0) {
                m12433j(this.f15561d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f15561d);
        return bundle;
    }

    public void setCurrentTab(int i) {
        this.f15563e = this.f15561d;
        this.f15561d = i;
        m12433j(i);
        if (this.f15556a0 == null) {
            if (this.f15587z) {
                m12438e();
                return;
            } else {
                invalidate();
                return;
            }
        }
        throw null;
    }

    public void setDividerColor(int i) {
        this.f15539H = i;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f15541J = m12437f(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f15540I = m12437f(f);
        invalidate();
    }

    public void setIconGravity(int i) {
        this.f15548Q = i;
        m12436g();
    }

    public void setIconHeight(float f) {
        this.f15550S = m12437f(f);
        m12432k();
    }

    public void setIconMargin(float f) {
        this.f15551T = m12437f(f);
        m12432k();
    }

    public void setIconVisible(boolean z) {
        this.f15547P = z;
        m12432k();
    }

    public void setIconWidth(float f) {
        this.f15549R = m12437f(f);
        m12432k();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f15586y = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f15587z = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f15534A = z;
    }

    public void setIndicatorColor(int i) {
        this.f15578q = i;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f15581t = m12437f(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f15535B = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f15579r = m12437f(f);
        invalidate();
    }

    public void setIndicatorStyle(int i) {
        this.f15574m = i;
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f15580s = m12437f(f);
        invalidate();
    }

    public void setOnTabSelectListener(AbstractC4212b abstractC4212b) {
        this.f15564e0 = abstractC4212b;
    }

    public void setTabData(ArrayList<AbstractC4211a> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            throw new IllegalStateException("TabEntitys can not be NULL or EMPTY !");
        }
        this.f15557b.clear();
        this.f15557b.addAll(arrayList);
        m12436g();
    }

    public void setTabPadding(float f) {
        this.f15575n = m12437f(f);
        m12432k();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f15576o = z;
        m12432k();
    }

    public void setTabWidth(float f) {
        this.f15577p = m12437f(f);
        m12432k();
    }

    public void setTextAllCaps(boolean z) {
        this.f15546O = z;
        m12432k();
    }

    public void setTextBold(int i) {
        this.f15545N = i;
        m12432k();
    }

    public void setTextSelectColor(int i) {
        this.f15543L = i;
        m12432k();
    }

    public void setTextUnselectColor(int i) {
        this.f15544M = i;
        m12432k();
    }

    public void setTextsize(float f) {
        this.f15542K = m12434i(f);
        m12432k();
    }

    public void setUnderlineColor(int i) {
        this.f15536C = i;
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f15538G = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f15537D = m12437f(f);
        invalidate();
    }
}

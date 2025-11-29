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
import com.flyco.tablayout.p320d.AbstractC4284a;
import com.flyco.tablayout.p320d.AbstractC4285b;
import com.flyco.tablayout.p321e.C4286a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class CommonTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: A */
    private boolean f15707A;

    /* renamed from: B */
    private int f15708B;

    /* renamed from: C */
    private int f15709C;

    /* renamed from: D */
    private float f15710D;

    /* renamed from: G */
    private int f15711G;

    /* renamed from: H */
    private int f15712H;

    /* renamed from: I */
    private float f15713I;

    /* renamed from: J */
    private float f15714J;

    /* renamed from: K */
    private float f15715K;

    /* renamed from: L */
    private int f15716L;

    /* renamed from: M */
    private int f15717M;

    /* renamed from: N */
    private int f15718N;

    /* renamed from: O */
    private boolean f15719O;

    /* renamed from: P */
    private boolean f15720P;

    /* renamed from: Q */
    private int f15721Q;

    /* renamed from: R */
    private float f15722R;

    /* renamed from: S */
    private float f15723S;

    /* renamed from: T */
    private float f15724T;

    /* renamed from: U */
    private int f15725U;

    /* renamed from: V */
    private ValueAnimator f15726V;

    /* renamed from: W */
    private OvershootInterpolator f15727W;

    /* renamed from: a */
    private Context f15728a;

    /* renamed from: a0 */
    private C4286a f15729a0;

    /* renamed from: b */
    private ArrayList<AbstractC4284a> f15730b;

    /* renamed from: b0 */
    private boolean f15731b0;

    /* renamed from: c */
    private LinearLayout f15732c;

    /* renamed from: c0 */
    private Paint f15733c0;

    /* renamed from: d */
    private int f15734d;

    /* renamed from: d0 */
    private SparseArray<Boolean> f15735d0;

    /* renamed from: e */
    private int f15736e;

    /* renamed from: e0 */
    private AbstractC4285b f15737e0;

    /* renamed from: f */
    private int f15738f;

    /* renamed from: f0 */
    private C4275b f15739f0;

    /* renamed from: g */
    private Rect f15740g;

    /* renamed from: g0 */
    private C4275b f15741g0;

    /* renamed from: h */
    private GradientDrawable f15742h;

    /* renamed from: i */
    private Paint f15743i;

    /* renamed from: j */
    private Paint f15744j;

    /* renamed from: k */
    private Paint f15745k;

    /* renamed from: l */
    private Path f15746l;

    /* renamed from: m */
    private int f15747m;

    /* renamed from: n */
    private float f15748n;

    /* renamed from: o */
    private boolean f15749o;

    /* renamed from: p */
    private float f15750p;

    /* renamed from: q */
    private int f15751q;

    /* renamed from: r */
    private float f15752r;

    /* renamed from: s */
    private float f15753s;

    /* renamed from: t */
    private float f15754t;

    /* renamed from: u */
    private float f15755u;

    /* renamed from: v */
    private float f15756v;

    /* renamed from: w */
    private float f15757w;

    /* renamed from: x */
    private float f15758x;

    /* renamed from: y */
    private long f15759y;

    /* renamed from: z */
    private boolean f15760z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.CommonTabLayout$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4274a implements View.OnClickListener {
        View$OnClickListenerC4274a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (CommonTabLayout.this.f15734d == intValue) {
                if (CommonTabLayout.this.f15737e0 == null) {
                    return;
                }
                CommonTabLayout.this.f15737e0.m13310a(intValue);
                return;
            }
            CommonTabLayout.this.setCurrentTab(intValue);
            if (CommonTabLayout.this.f15737e0 == null) {
                return;
            }
            CommonTabLayout.this.f15737e0.m13309b(intValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.CommonTabLayout$b */
    /* loaded from: classes.dex */
    public class C4275b {

        /* renamed from: a */
        public float f15762a;

        /* renamed from: b */
        public float f15763b;

        C4275b() {
        }
    }

    /* renamed from: com.flyco.tablayout.CommonTabLayout$c */
    /* loaded from: classes.dex */
    class C4276c implements TypeEvaluator<C4275b> {
        C4276c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public C4275b evaluate(float f, C4275b c4275b, C4275b c4275b2) {
            float f2 = c4275b.f15762a;
            float f3 = c4275b.f15763b;
            float f4 = f3 + (f * (c4275b2.f15763b - f3));
            C4275b c4275b3 = new C4275b();
            c4275b3.f15762a = f2 + ((c4275b2.f15762a - f2) * f);
            c4275b3.f15763b = f4;
            return c4275b3;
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
        this.f15730b = new ArrayList<>();
        this.f15740g = new Rect();
        this.f15742h = new GradientDrawable();
        this.f15743i = new Paint(1);
        this.f15744j = new Paint(1);
        this.f15745k = new Paint(1);
        this.f15746l = new Path();
        this.f15747m = 0;
        this.f15727W = new OvershootInterpolator(1.5f);
        this.f15731b0 = true;
        this.f15733c0 = new Paint(1);
        this.f15735d0 = new SparseArray<>();
        this.f15739f0 = new C4275b();
        this.f15741g0 = new C4275b();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f15728a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15732c = linearLayout;
        addView(linearLayout);
        m13346h(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f15725U = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(new C4276c(), this.f15741g0, this.f15739f0);
        this.f15726V = ofObject;
        ofObject.addUpdateListener(this);
    }

    /* renamed from: c */
    private void m13351c(int i, View view) {
        ((TextView) view.findViewById(C4281a.f15864b)).setText(this.f15730b.get(i).m13312b());
        ((ImageView) view.findViewById(C4281a.f15863a)).setImageResource(this.f15730b.get(i).m13311c());
        view.setOnClickListener(new View$OnClickListenerC4274a());
        LinearLayout.LayoutParams layoutParams = this.f15749o ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        if (this.f15750p > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) this.f15750p, -1);
        }
        this.f15732c.addView(view, i, layoutParams);
    }

    /* renamed from: d */
    private void m13350d() {
        View childAt = this.f15732c.getChildAt(this.f15734d);
        Rect rect = this.f15740g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (this.f15753s < 0.0f) {
            return;
        }
        float f = this.f15753s;
        float left = childAt.getLeft() + ((childAt.getWidth() - f) / 2.0f);
        Rect rect2 = this.f15740g;
        int i = (int) left;
        rect2.left = i;
        rect2.right = (int) (i + f);
    }

    /* renamed from: e */
    private void m13349e() {
        View childAt = this.f15732c.getChildAt(this.f15734d);
        this.f15739f0.f15762a = childAt.getLeft();
        this.f15739f0.f15763b = childAt.getRight();
        View childAt2 = this.f15732c.getChildAt(this.f15736e);
        this.f15741g0.f15762a = childAt2.getLeft();
        this.f15741g0.f15763b = childAt2.getRight();
        C4275b c4275b = this.f15741g0;
        float f = c4275b.f15762a;
        C4275b c4275b2 = this.f15739f0;
        if (f == c4275b2.f15762a && c4275b.f15763b == c4275b2.f15763b) {
            invalidate();
            return;
        }
        this.f15726V.setObjectValues(c4275b, c4275b2);
        if (this.f15707A) {
            this.f15726V.setInterpolator(this.f15727W);
        }
        if (this.f15759y < 0) {
            this.f15759y = this.f15707A ? 500L : 250L;
        }
        this.f15726V.setDuration(this.f15759y);
        this.f15726V.start();
    }

    /* renamed from: h */
    private void m13346h(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4283c.f15910a);
        int i = obtainStyledAttributes.getInt(C4283c.f15950u, 0);
        this.f15747m = i;
        this.f15751q = obtainStyledAttributes.getColor(C4283c.f15934m, Color.parseColor(i == 2 ? "#4B6A87" : "#ffffff"));
        int i2 = C4283c.f15940p;
        int i3 = this.f15747m;
        if (i3 == 1) {
            f = 4.0f;
        } else {
            f = i3 == 2 ? -1 : 2;
        }
        this.f15752r = obtainStyledAttributes.getDimension(i2, m13348f(f));
        this.f15753s = obtainStyledAttributes.getDimension(C4283c.f15952v, m13348f(this.f15747m == 1 ? 10.0f : -1.0f));
        this.f15754t = obtainStyledAttributes.getDimension(C4283c.f15936n, m13348f(this.f15747m == 2 ? -1.0f : 0.0f));
        this.f15755u = obtainStyledAttributes.getDimension(C4283c.f15944r, m13348f(0.0f));
        float f2 = 7.0f;
        this.f15756v = obtainStyledAttributes.getDimension(C4283c.f15948t, m13348f(this.f15747m == 2 ? 7.0f : 0.0f));
        this.f15757w = obtainStyledAttributes.getDimension(C4283c.f15946s, m13348f(0.0f));
        int i4 = C4283c.f15942q;
        if (this.f15747m != 2) {
            f2 = 0.0f;
        }
        this.f15758x = obtainStyledAttributes.getDimension(i4, m13348f(f2));
        this.f15760z = obtainStyledAttributes.getBoolean(C4283c.f15930k, true);
        this.f15707A = obtainStyledAttributes.getBoolean(C4283c.f15932l, true);
        this.f15759y = obtainStyledAttributes.getInt(C4283c.f15928j, -1);
        this.f15708B = obtainStyledAttributes.getInt(C4283c.f15938o, 80);
        this.f15709C = obtainStyledAttributes.getColor(C4283c.f15879E, Color.parseColor("#ffffff"));
        this.f15710D = obtainStyledAttributes.getDimension(C4283c.f15883G, m13348f(0.0f));
        this.f15711G = obtainStyledAttributes.getInt(C4283c.f15881F, 80);
        this.f15712H = obtainStyledAttributes.getColor(C4283c.f15912b, Color.parseColor("#ffffff"));
        this.f15713I = obtainStyledAttributes.getDimension(C4283c.f15916d, m13348f(0.0f));
        this.f15714J = obtainStyledAttributes.getDimension(C4283c.f15914c, m13348f(12.0f));
        this.f15715K = obtainStyledAttributes.getDimension(C4283c.f15877D, m13345i(13.0f));
        this.f15716L = obtainStyledAttributes.getColor(C4283c.f15873B, Color.parseColor("#ffffff"));
        this.f15717M = obtainStyledAttributes.getColor(C4283c.f15875C, Color.parseColor("#AAffffff"));
        this.f15718N = obtainStyledAttributes.getInt(C4283c.f15871A, 0);
        this.f15719O = obtainStyledAttributes.getBoolean(C4283c.f15960z, false);
        this.f15720P = obtainStyledAttributes.getBoolean(C4283c.f15924h, true);
        this.f15721Q = obtainStyledAttributes.getInt(C4283c.f15918e, 48);
        this.f15722R = obtainStyledAttributes.getDimension(C4283c.f15926i, m13348f(0.0f));
        this.f15723S = obtainStyledAttributes.getDimension(C4283c.f15920f, m13348f(0.0f));
        this.f15724T = obtainStyledAttributes.getDimension(C4283c.f15922g, m13348f(2.5f));
        this.f15749o = obtainStyledAttributes.getBoolean(C4283c.f15956x, true);
        float dimension = obtainStyledAttributes.getDimension(C4283c.f15958y, m13348f(-1.0f));
        this.f15750p = dimension;
        this.f15748n = obtainStyledAttributes.getDimension(C4283c.f15954w, (this.f15749o || dimension > 0.0f) ? m13348f(0.0f) : m13348f(10.0f));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: j */
    private void m13344j(int i) {
        int i2 = 0;
        while (i2 < this.f15738f) {
            View childAt = this.f15732c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C4281a.f15864b);
            textView.setTextColor(z ? this.f15716L : this.f15717M);
            ImageView imageView = (ImageView) childAt.findViewById(C4281a.f15863a);
            AbstractC4284a abstractC4284a = this.f15730b.get(i2);
            imageView.setImageResource(z ? abstractC4284a.m13313a() : abstractC4284a.m13311c());
            if (this.f15718N == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: k */
    private void m13343k() {
        int i = 0;
        while (i < this.f15738f) {
            View childAt = this.f15732c.getChildAt(i);
            float f = this.f15748n;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C4281a.f15864b);
            textView.setTextColor(i == this.f15734d ? this.f15716L : this.f15717M);
            textView.setTextSize(0, this.f15715K);
            if (this.f15719O) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f15718N;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            ImageView imageView = (ImageView) childAt.findViewById(C4281a.f15863a);
            if (this.f15720P) {
                imageView.setVisibility(0);
                AbstractC4284a abstractC4284a = this.f15730b.get(i);
                imageView.setImageResource(i == this.f15734d ? abstractC4284a.m13313a() : abstractC4284a.m13311c());
                float f2 = this.f15722R;
                int i3 = -2;
                int i4 = f2 <= 0.0f ? -2 : (int) f2;
                float f3 = this.f15723S;
                if (f3 > 0.0f) {
                    i3 = (int) f3;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i3);
                int i5 = this.f15721Q;
                if (i5 == 3) {
                    layoutParams.rightMargin = (int) this.f15724T;
                } else if (i5 == 5) {
                    layoutParams.leftMargin = (int) this.f15724T;
                } else if (i5 == 80) {
                    layoutParams.topMargin = (int) this.f15724T;
                } else {
                    layoutParams.bottomMargin = (int) this.f15724T;
                }
                imageView.setLayoutParams(layoutParams);
            } else {
                imageView.setVisibility(8);
            }
            i++;
        }
    }

    /* renamed from: f */
    protected int m13348f(float f) {
        return (int) ((f * this.f15728a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: g */
    public void m13347g() {
        Context context;
        int i;
        this.f15732c.removeAllViews();
        this.f15738f = this.f15730b.size();
        for (int i2 = 0; i2 < this.f15738f; i2++) {
            int i3 = this.f15721Q;
            if (i3 == 3) {
                context = this.f15728a;
                i = C4282b.f15867c;
            } else if (i3 == 5) {
                context = this.f15728a;
                i = C4282b.f15868d;
            } else if (i3 == 80) {
                context = this.f15728a;
                i = C4282b.f15866b;
            } else {
                context = this.f15728a;
                i = C4282b.f15870f;
            }
            View inflate = View.inflate(context, i, null);
            inflate.setTag(Integer.valueOf(i2));
            m13351c(i2, inflate);
        }
        m13343k();
    }

    public int getCurrentTab() {
        return this.f15734d;
    }

    public int getDividerColor() {
        return this.f15712H;
    }

    public float getDividerPadding() {
        return this.f15714J;
    }

    public float getDividerWidth() {
        return this.f15713I;
    }

    public int getIconGravity() {
        return this.f15721Q;
    }

    public float getIconHeight() {
        return this.f15723S;
    }

    public float getIconMargin() {
        return this.f15724T;
    }

    public float getIconWidth() {
        return this.f15722R;
    }

    public long getIndicatorAnimDuration() {
        return this.f15759y;
    }

    public int getIndicatorColor() {
        return this.f15751q;
    }

    public float getIndicatorCornerRadius() {
        return this.f15754t;
    }

    public float getIndicatorHeight() {
        return this.f15752r;
    }

    public float getIndicatorMarginBottom() {
        return this.f15758x;
    }

    public float getIndicatorMarginLeft() {
        return this.f15755u;
    }

    public float getIndicatorMarginRight() {
        return this.f15757w;
    }

    public float getIndicatorMarginTop() {
        return this.f15756v;
    }

    public int getIndicatorStyle() {
        return this.f15747m;
    }

    public float getIndicatorWidth() {
        return this.f15753s;
    }

    public int getTabCount() {
        return this.f15738f;
    }

    public float getTabPadding() {
        return this.f15748n;
    }

    public float getTabWidth() {
        return this.f15750p;
    }

    public int getTextBold() {
        return this.f15718N;
    }

    public int getTextSelectColor() {
        return this.f15716L;
    }

    public int getTextUnselectColor() {
        return this.f15717M;
    }

    public float getTextsize() {
        return this.f15715K;
    }

    public int getUnderlineColor() {
        return this.f15709C;
    }

    public float getUnderlineHeight() {
        return this.f15710D;
    }

    /* renamed from: i */
    protected int m13345i(float f) {
        return (int) ((f * this.f15728a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        View childAt = this.f15732c.getChildAt(this.f15734d);
        C4275b c4275b = (C4275b) valueAnimator.getAnimatedValue();
        Rect rect = this.f15740g;
        float f = c4275b.f15762a;
        rect.left = (int) f;
        rect.right = (int) c4275b.f15763b;
        if (this.f15753s >= 0.0f) {
            float f2 = this.f15753s;
            float width = f + ((childAt.getWidth() - f2) / 2.0f);
            Rect rect2 = this.f15740g;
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
        if (isInEditMode() || this.f15738f <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        float f3 = this.f15713I;
        if (f3 > 0.0f) {
            this.f15744j.setStrokeWidth(f3);
            this.f15744j.setColor(this.f15712H);
            for (int i2 = 0; i2 < this.f15738f - 1; i2++) {
                View childAt = this.f15732c.getChildAt(i2);
                canvas.drawLine(childAt.getRight() + paddingLeft, this.f15714J, childAt.getRight() + paddingLeft, height - this.f15714J, this.f15744j);
            }
        }
        if (this.f15710D > 0.0f) {
            this.f15743i.setColor(this.f15709C);
            float f4 = paddingLeft;
            if (this.f15711G == 80) {
                f2 = height;
                f = f2 - this.f15710D;
                width = this.f15732c.getWidth() + paddingLeft;
            } else {
                f = 0.0f;
                width = this.f15732c.getWidth() + paddingLeft;
                f2 = this.f15710D;
            }
            canvas.drawRect(f4, f, width, f2, this.f15743i);
        }
        if (this.f15760z) {
            if (this.f15731b0) {
                this.f15731b0 = false;
            }
            i = this.f15747m;
            if (i != 1) {
                if (this.f15752r <= 0.0f) {
                    return;
                }
                this.f15745k.setColor(this.f15751q);
                this.f15746l.reset();
                float f5 = height;
                this.f15746l.moveTo(this.f15740g.left + paddingLeft, f5);
                Path path = this.f15746l;
                Rect rect2 = this.f15740g;
                path.lineTo((rect2.left / 2) + paddingLeft + (rect2.right / 2), f5 - this.f15752r);
                this.f15746l.lineTo(paddingLeft + this.f15740g.right, f5);
                this.f15746l.close();
                canvas.drawPath(this.f15746l, this.f15745k);
                return;
            }
            if (i == 2) {
                if (this.f15752r < 0.0f) {
                    this.f15752r = (height - this.f15756v) - this.f15758x;
                }
                float f6 = this.f15752r;
                if (f6 <= 0.0f) {
                    return;
                }
                float f7 = this.f15754t;
                if (f7 < 0.0f || f7 > f6 / 2.0f) {
                    this.f15754t = f6 / 2.0f;
                }
                this.f15742h.setColor(this.f15751q);
                GradientDrawable gradientDrawable = this.f15742h;
                int i3 = ((int) this.f15755u) + paddingLeft + this.f15740g.left;
                float f8 = this.f15756v;
                gradientDrawable.setBounds(i3, (int) f8, (int) ((paddingLeft + rect.right) - this.f15757w), (int) (f8 + this.f15752r));
            } else if (this.f15752r <= 0.0f) {
                return;
            } else {
                this.f15742h.setColor(this.f15751q);
                if (this.f15708B == 80) {
                    GradientDrawable gradientDrawable2 = this.f15742h;
                    Rect rect3 = this.f15740g;
                    float f9 = this.f15758x;
                    gradientDrawable2.setBounds(((int) this.f15755u) + paddingLeft + rect3.left, (height - ((int) this.f15752r)) - ((int) f9), (paddingLeft + rect3.right) - ((int) this.f15757w), height - ((int) f9));
                } else {
                    GradientDrawable gradientDrawable3 = this.f15742h;
                    Rect rect4 = this.f15740g;
                    int i4 = ((int) this.f15755u) + paddingLeft + rect4.left;
                    float f10 = this.f15756v;
                    gradientDrawable3.setBounds(i4, (int) f10, (paddingLeft + rect4.right) - ((int) this.f15757w), ((int) this.f15752r) + ((int) f10));
                }
            }
            this.f15742h.setCornerRadius(this.f15754t);
            this.f15742h.draw(canvas);
            return;
        }
        m13350d();
        i = this.f15747m;
        if (i != 1) {
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f15734d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f15734d != 0 && this.f15732c.getChildCount() > 0) {
                m13344j(this.f15734d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f15734d);
        return bundle;
    }

    public void setCurrentTab(int i) {
        this.f15736e = this.f15734d;
        this.f15734d = i;
        m13344j(i);
        if (this.f15729a0 == null) {
            if (this.f15760z) {
                m13349e();
                return;
            } else {
                invalidate();
                return;
            }
        }
        throw null;
    }

    public void setDividerColor(int i) {
        this.f15712H = i;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f15714J = m13348f(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f15713I = m13348f(f);
        invalidate();
    }

    public void setIconGravity(int i) {
        this.f15721Q = i;
        m13347g();
    }

    public void setIconHeight(float f) {
        this.f15723S = m13348f(f);
        m13343k();
    }

    public void setIconMargin(float f) {
        this.f15724T = m13348f(f);
        m13343k();
    }

    public void setIconVisible(boolean z) {
        this.f15720P = z;
        m13343k();
    }

    public void setIconWidth(float f) {
        this.f15722R = m13348f(f);
        m13343k();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f15759y = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f15760z = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f15707A = z;
    }

    public void setIndicatorColor(int i) {
        this.f15751q = i;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f15754t = m13348f(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f15708B = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f15752r = m13348f(f);
        invalidate();
    }

    public void setIndicatorStyle(int i) {
        this.f15747m = i;
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f15753s = m13348f(f);
        invalidate();
    }

    public void setOnTabSelectListener(AbstractC4285b abstractC4285b) {
        this.f15737e0 = abstractC4285b;
    }

    public void setTabData(ArrayList<AbstractC4284a> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            throw new IllegalStateException("TabEntitys can not be NULL or EMPTY !");
        }
        this.f15730b.clear();
        this.f15730b.addAll(arrayList);
        m13347g();
    }

    public void setTabPadding(float f) {
        this.f15748n = m13348f(f);
        m13343k();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f15749o = z;
        m13343k();
    }

    public void setTabWidth(float f) {
        this.f15750p = m13348f(f);
        m13343k();
    }

    public void setTextAllCaps(boolean z) {
        this.f15719O = z;
        m13343k();
    }

    public void setTextBold(int i) {
        this.f15718N = i;
        m13343k();
    }

    public void setTextSelectColor(int i) {
        this.f15716L = i;
        m13343k();
    }

    public void setTextUnselectColor(int i) {
        this.f15717M = i;
        m13343k();
    }

    public void setTextsize(float f) {
        this.f15715K = m13345i(f);
        m13343k();
    }

    public void setUnderlineColor(int i) {
        this.f15709C = i;
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f15711G = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f15710D = m13348f(f);
        invalidate();
    }
}

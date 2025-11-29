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
import com.flyco.tablayout.p316d.AbstractC4189a;
import com.flyco.tablayout.p316d.AbstractC4190b;
import com.flyco.tablayout.p317e.C4191a;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class CommonTabLayout extends FrameLayout implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: A */
    private boolean f15521A;

    /* renamed from: B */
    private int f15522B;

    /* renamed from: C */
    private int f15523C;

    /* renamed from: D */
    private float f15524D;

    /* renamed from: G */
    private int f15525G;

    /* renamed from: H */
    private int f15526H;

    /* renamed from: I */
    private float f15527I;

    /* renamed from: J */
    private float f15528J;

    /* renamed from: K */
    private float f15529K;

    /* renamed from: L */
    private int f15530L;

    /* renamed from: M */
    private int f15531M;

    /* renamed from: N */
    private int f15532N;

    /* renamed from: O */
    private boolean f15533O;

    /* renamed from: P */
    private boolean f15534P;

    /* renamed from: Q */
    private int f15535Q;

    /* renamed from: R */
    private float f15536R;

    /* renamed from: S */
    private float f15537S;

    /* renamed from: T */
    private float f15538T;

    /* renamed from: U */
    private int f15539U;

    /* renamed from: V */
    private ValueAnimator f15540V;

    /* renamed from: W */
    private OvershootInterpolator f15541W;

    /* renamed from: a */
    private Context f15542a;

    /* renamed from: a0 */
    private C4191a f15543a0;

    /* renamed from: b */
    private ArrayList<AbstractC4189a> f15544b;

    /* renamed from: b0 */
    private boolean f15545b0;

    /* renamed from: c */
    private LinearLayout f15546c;

    /* renamed from: c0 */
    private Paint f15547c0;

    /* renamed from: d */
    private int f15548d;

    /* renamed from: d0 */
    private SparseArray<Boolean> f15549d0;

    /* renamed from: e */
    private int f15550e;

    /* renamed from: e0 */
    private AbstractC4190b f15551e0;

    /* renamed from: f */
    private int f15552f;

    /* renamed from: f0 */
    private C4180b f15553f0;

    /* renamed from: g */
    private Rect f15554g;

    /* renamed from: g0 */
    private C4180b f15555g0;

    /* renamed from: h */
    private GradientDrawable f15556h;

    /* renamed from: i */
    private Paint f15557i;

    /* renamed from: j */
    private Paint f15558j;

    /* renamed from: k */
    private Paint f15559k;

    /* renamed from: l */
    private Path f15560l;

    /* renamed from: m */
    private int f15561m;

    /* renamed from: n */
    private float f15562n;

    /* renamed from: o */
    private boolean f15563o;

    /* renamed from: p */
    private float f15564p;

    /* renamed from: q */
    private int f15565q;

    /* renamed from: r */
    private float f15566r;

    /* renamed from: s */
    private float f15567s;

    /* renamed from: t */
    private float f15568t;

    /* renamed from: u */
    private float f15569u;

    /* renamed from: v */
    private float f15570v;

    /* renamed from: w */
    private float f15571w;

    /* renamed from: x */
    private float f15572x;

    /* renamed from: y */
    private long f15573y;

    /* renamed from: z */
    private boolean f15574z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.CommonTabLayout$a */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC4179a implements View.OnClickListener {
        View$OnClickListenerC4179a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int intValue = ((Integer) view.getTag()).intValue();
            if (CommonTabLayout.this.f15548d == intValue) {
                if (CommonTabLayout.this.f15551e0 == null) {
                    return;
                }
                CommonTabLayout.this.f15551e0.mo14889a(intValue);
                return;
            }
            CommonTabLayout.this.setCurrentTab(intValue);
            if (CommonTabLayout.this.f15551e0 == null) {
                return;
            }
            CommonTabLayout.this.f15551e0.mo14890b(intValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.flyco.tablayout.CommonTabLayout$b */
    /* loaded from: classes.dex */
    public class C4180b {

        /* renamed from: a */
        public float f15576a;

        /* renamed from: b */
        public float f15577b;

        C4180b() {
        }
    }

    /* renamed from: com.flyco.tablayout.CommonTabLayout$c */
    /* loaded from: classes.dex */
    class C4181c implements TypeEvaluator<C4180b> {
        C4181c() {
        }

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public C4180b evaluate(float f, C4180b c4180b, C4180b c4180b2) {
            float f2 = c4180b.f15576a;
            float f3 = c4180b.f15577b;
            float f4 = f3 + (f * (c4180b2.f15577b - f3));
            C4180b c4180b3 = new C4180b();
            c4180b3.f15576a = f2 + ((c4180b2.f15576a - f2) * f);
            c4180b3.f15577b = f4;
            return c4180b3;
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
        this.f15544b = new ArrayList<>();
        this.f15554g = new Rect();
        this.f15556h = new GradientDrawable();
        this.f15557i = new Paint(1);
        this.f15558j = new Paint(1);
        this.f15559k = new Paint(1);
        this.f15560l = new Path();
        this.f15561m = 0;
        this.f15541W = new OvershootInterpolator(1.5f);
        this.f15545b0 = true;
        this.f15547c0 = new Paint(1);
        this.f15549d0 = new SparseArray<>();
        this.f15553f0 = new C4180b();
        this.f15555g0 = new C4180b();
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f15542a = context;
        LinearLayout linearLayout = new LinearLayout(context);
        this.f15546c = linearLayout;
        addView(linearLayout);
        m18010h(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals("-2")) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f15539U = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
        ValueAnimator ofObject = ValueAnimator.ofObject(new C4181c(), this.f15555g0, this.f15553f0);
        this.f15540V = ofObject;
        ofObject.addUpdateListener(this);
    }

    /* renamed from: c */
    private void m18007c(int i, View view) {
        ((TextView) view.findViewById(C4186a.f15678b)).setText(this.f15544b.get(i).mo14887b());
        ((ImageView) view.findViewById(C4186a.f15677a)).setImageResource(this.f15544b.get(i).mo14888c());
        view.setOnClickListener(new View$OnClickListenerC4179a());
        LinearLayout.LayoutParams layoutParams = this.f15563o ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        if (this.f15564p > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) this.f15564p, -1);
        }
        this.f15546c.addView(view, i, layoutParams);
    }

    /* renamed from: d */
    private void m18008d() {
        View childAt = this.f15546c.getChildAt(this.f15548d);
        Rect rect = this.f15554g;
        rect.left = childAt.getLeft();
        rect.right = childAt.getRight();
        if (this.f15567s < 0.0f) {
            return;
        }
        float f = this.f15567s;
        float left = childAt.getLeft() + ((childAt.getWidth() - f) / 2.0f);
        Rect rect2 = this.f15554g;
        int i = (int) left;
        rect2.left = i;
        rect2.right = (int) (i + f);
    }

    /* renamed from: e */
    private void m18009e() {
        View childAt = this.f15546c.getChildAt(this.f15548d);
        this.f15553f0.f15576a = childAt.getLeft();
        this.f15553f0.f15577b = childAt.getRight();
        View childAt2 = this.f15546c.getChildAt(this.f15550e);
        this.f15555g0.f15576a = childAt2.getLeft();
        this.f15555g0.f15577b = childAt2.getRight();
        C4180b c4180b = this.f15555g0;
        float f = c4180b.f15576a;
        C4180b c4180b2 = this.f15553f0;
        if (f == c4180b2.f15576a && c4180b.f15577b == c4180b2.f15577b) {
            invalidate();
            return;
        }
        this.f15540V.setObjectValues(c4180b, c4180b2);
        if (this.f15521A) {
            this.f15540V.setInterpolator(this.f15541W);
        }
        if (this.f15573y < 0) {
            this.f15573y = this.f15521A ? 500L : 250L;
        }
        this.f15540V.setDuration(this.f15573y);
        this.f15540V.start();
    }

    /* renamed from: h */
    private void m18010h(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4188c.f15724a);
        int i = obtainStyledAttributes.getInt(C4188c.f15764u, 0);
        this.f15561m = i;
        this.f15565q = obtainStyledAttributes.getColor(C4188c.f15748m, Color.parseColor(i == 2 ? "#4B6A87" : "#ffffff"));
        int i2 = C4188c.f15754p;
        int i3 = this.f15561m;
        if (i3 == 1) {
            f = 4.0f;
        } else {
            f = i3 == 2 ? -1 : 2;
        }
        this.f15566r = obtainStyledAttributes.getDimension(i2, mo14713f(f));
        this.f15567s = obtainStyledAttributes.getDimension(C4188c.f15766v, mo14713f(this.f15561m == 1 ? 10.0f : -1.0f));
        this.f15568t = obtainStyledAttributes.getDimension(C4188c.f15750n, mo14713f(this.f15561m == 2 ? -1.0f : 0.0f));
        this.f15569u = obtainStyledAttributes.getDimension(C4188c.f15758r, mo14713f(0.0f));
        float f2 = 7.0f;
        this.f15570v = obtainStyledAttributes.getDimension(C4188c.f15762t, mo14713f(this.f15561m == 2 ? 7.0f : 0.0f));
        this.f15571w = obtainStyledAttributes.getDimension(C4188c.f15760s, mo14713f(0.0f));
        int i4 = C4188c.f15756q;
        if (this.f15561m != 2) {
            f2 = 0.0f;
        }
        this.f15572x = obtainStyledAttributes.getDimension(i4, mo14713f(f2));
        this.f15574z = obtainStyledAttributes.getBoolean(C4188c.f15744k, true);
        this.f15521A = obtainStyledAttributes.getBoolean(C4188c.f15746l, true);
        this.f15573y = obtainStyledAttributes.getInt(C4188c.f15742j, -1);
        this.f15522B = obtainStyledAttributes.getInt(C4188c.f15752o, 80);
        this.f15523C = obtainStyledAttributes.getColor(C4188c.f15693E, Color.parseColor("#ffffff"));
        this.f15524D = obtainStyledAttributes.getDimension(C4188c.f15697G, mo14713f(0.0f));
        this.f15525G = obtainStyledAttributes.getInt(C4188c.f15695F, 80);
        this.f15526H = obtainStyledAttributes.getColor(C4188c.f15726b, Color.parseColor("#ffffff"));
        this.f15527I = obtainStyledAttributes.getDimension(C4188c.f15730d, mo14713f(0.0f));
        this.f15528J = obtainStyledAttributes.getDimension(C4188c.f15728c, mo14713f(12.0f));
        this.f15529K = obtainStyledAttributes.getDimension(C4188c.f15691D, mo14742i(13.0f));
        this.f15530L = obtainStyledAttributes.getColor(C4188c.f15687B, Color.parseColor("#ffffff"));
        this.f15531M = obtainStyledAttributes.getColor(C4188c.f15689C, Color.parseColor("#AAffffff"));
        this.f15532N = obtainStyledAttributes.getInt(C4188c.f15685A, 0);
        this.f15533O = obtainStyledAttributes.getBoolean(C4188c.f15774z, false);
        this.f15534P = obtainStyledAttributes.getBoolean(C4188c.f15738h, true);
        this.f15535Q = obtainStyledAttributes.getInt(C4188c.f15732e, 48);
        this.f15536R = obtainStyledAttributes.getDimension(C4188c.f15740i, mo14713f(0.0f));
        this.f15537S = obtainStyledAttributes.getDimension(C4188c.f15734f, mo14713f(0.0f));
        this.f15538T = obtainStyledAttributes.getDimension(C4188c.f15736g, mo14713f(2.5f));
        this.f15563o = obtainStyledAttributes.getBoolean(C4188c.f15770x, true);
        float dimension = obtainStyledAttributes.getDimension(C4188c.f15772y, mo14713f(-1.0f));
        this.f15564p = dimension;
        this.f15562n = obtainStyledAttributes.getDimension(C4188c.f15768w, (this.f15563o || dimension > 0.0f) ? mo14713f(0.0f) : mo14713f(10.0f));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: j */
    private void m18011j(int i) {
        int i2 = 0;
        while (i2 < this.f15552f) {
            View childAt = this.f15546c.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C4186a.f15678b);
            textView.setTextColor(z ? this.f15530L : this.f15531M);
            ImageView imageView = (ImageView) childAt.findViewById(C4186a.f15677a);
            AbstractC4189a abstractC4189a = this.f15544b.get(i2);
            imageView.setImageResource(z ? abstractC4189a.mo14886a() : abstractC4189a.mo14888c());
            if (this.f15532N == 1) {
                textView.getPaint().setFakeBoldText(z);
            }
            i2++;
        }
    }

    /* renamed from: k */
    private void m18012k() {
        int i = 0;
        while (i < this.f15552f) {
            View childAt = this.f15546c.getChildAt(i);
            float f = this.f15562n;
            childAt.setPadding((int) f, 0, (int) f, 0);
            TextView textView = (TextView) childAt.findViewById(C4186a.f15678b);
            textView.setTextColor(i == this.f15548d ? this.f15530L : this.f15531M);
            textView.setTextSize(0, this.f15529K);
            if (this.f15533O) {
                textView.setText(textView.getText().toString().toUpperCase());
            }
            int i2 = this.f15532N;
            if (i2 == 2) {
                textView.getPaint().setFakeBoldText(true);
            } else if (i2 == 0) {
                textView.getPaint().setFakeBoldText(false);
            }
            ImageView imageView = (ImageView) childAt.findViewById(C4186a.f15677a);
            if (this.f15534P) {
                imageView.setVisibility(0);
                AbstractC4189a abstractC4189a = this.f15544b.get(i);
                imageView.setImageResource(i == this.f15548d ? abstractC4189a.mo14886a() : abstractC4189a.mo14888c());
                float f2 = this.f15536R;
                int i3 = -2;
                int i4 = f2 <= 0.0f ? -2 : (int) f2;
                float f3 = this.f15537S;
                if (f3 > 0.0f) {
                    i3 = (int) f3;
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i4, i3);
                int i5 = this.f15535Q;
                if (i5 == 3) {
                    layoutParams.rightMargin = (int) this.f15538T;
                } else if (i5 == 5) {
                    layoutParams.leftMargin = (int) this.f15538T;
                } else if (i5 == 80) {
                    layoutParams.topMargin = (int) this.f15538T;
                } else {
                    layoutParams.bottomMargin = (int) this.f15538T;
                }
                imageView.setLayoutParams(layoutParams);
            } else {
                imageView.setVisibility(8);
            }
            i++;
        }
    }

    /* renamed from: f */
    protected int mo14713f(float f) {
        return (int) ((f * this.f15542a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: g */
    public void mo14714g() {
        Context context;
        int i;
        this.f15546c.removeAllViews();
        this.f15552f = this.f15544b.size();
        for (int i2 = 0; i2 < this.f15552f; i2++) {
            int i3 = this.f15535Q;
            if (i3 == 3) {
                context = this.f15542a;
                i = C4187b.f15681c;
            } else if (i3 == 5) {
                context = this.f15542a;
                i = C4187b.f15682d;
            } else if (i3 == 80) {
                context = this.f15542a;
                i = C4187b.f15680b;
            } else {
                context = this.f15542a;
                i = C4187b.f15684f;
            }
            View inflate = View.inflate(context, i, null);
            inflate.setTag(Integer.valueOf(i2));
            m18007c(i2, inflate);
        }
        m18012k();
    }

    public int getCurrentTab() {
        return this.f15548d;
    }

    public int getDividerColor() {
        return this.f15526H;
    }

    public float getDividerPadding() {
        return this.f15528J;
    }

    public float getDividerWidth() {
        return this.f15527I;
    }

    public int getIconGravity() {
        return this.f15535Q;
    }

    public float getIconHeight() {
        return this.f15537S;
    }

    public float getIconMargin() {
        return this.f15538T;
    }

    public float getIconWidth() {
        return this.f15536R;
    }

    public long getIndicatorAnimDuration() {
        return this.f15573y;
    }

    public int getIndicatorColor() {
        return this.f15565q;
    }

    public float getIndicatorCornerRadius() {
        return this.f15568t;
    }

    public float getIndicatorHeight() {
        return this.f15566r;
    }

    public float getIndicatorMarginBottom() {
        return this.f15572x;
    }

    public float getIndicatorMarginLeft() {
        return this.f15569u;
    }

    public float getIndicatorMarginRight() {
        return this.f15571w;
    }

    public float getIndicatorMarginTop() {
        return this.f15570v;
    }

    public int getIndicatorStyle() {
        return this.f15561m;
    }

    public float getIndicatorWidth() {
        return this.f15567s;
    }

    public int getTabCount() {
        return this.f15552f;
    }

    public float getTabPadding() {
        return this.f15562n;
    }

    public float getTabWidth() {
        return this.f15564p;
    }

    public int getTextBold() {
        return this.f15532N;
    }

    public int getTextSelectColor() {
        return this.f15530L;
    }

    public int getTextUnselectColor() {
        return this.f15531M;
    }

    public float getTextsize() {
        return this.f15529K;
    }

    public int getUnderlineColor() {
        return this.f15523C;
    }

    public float getUnderlineHeight() {
        return this.f15524D;
    }

    /* renamed from: i */
    protected int mo14742i(float f) {
        return (int) ((f * this.f15542a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        View childAt = this.f15546c.getChildAt(this.f15548d);
        C4180b c4180b = (C4180b) valueAnimator.getAnimatedValue();
        Rect rect = this.f15554g;
        float f = c4180b.f15576a;
        rect.left = (int) f;
        rect.right = (int) c4180b.f15577b;
        if (this.f15567s >= 0.0f) {
            float f2 = this.f15567s;
            float width = f + ((childAt.getWidth() - f2) / 2.0f);
            Rect rect2 = this.f15554g;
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
        if (isInEditMode() || this.f15552f <= 0) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        float f3 = this.f15527I;
        if (f3 > 0.0f) {
            this.f15558j.setStrokeWidth(f3);
            this.f15558j.setColor(this.f15526H);
            for (int i2 = 0; i2 < this.f15552f - 1; i2++) {
                View childAt = this.f15546c.getChildAt(i2);
                canvas.drawLine(childAt.getRight() + paddingLeft, this.f15528J, childAt.getRight() + paddingLeft, height - this.f15528J, this.f15558j);
            }
        }
        if (this.f15524D > 0.0f) {
            this.f15557i.setColor(this.f15523C);
            float f4 = paddingLeft;
            if (this.f15525G == 80) {
                f2 = height;
                f = f2 - this.f15524D;
                width = this.f15546c.getWidth() + paddingLeft;
            } else {
                f = 0.0f;
                width = this.f15546c.getWidth() + paddingLeft;
                f2 = this.f15524D;
            }
            canvas.drawRect(f4, f, width, f2, this.f15557i);
        }
        if (this.f15574z) {
            if (this.f15545b0) {
                this.f15545b0 = false;
            }
            i = this.f15561m;
            if (i != 1) {
                if (this.f15566r <= 0.0f) {
                    return;
                }
                this.f15559k.setColor(this.f15565q);
                this.f15560l.reset();
                float f5 = height;
                this.f15560l.moveTo(this.f15554g.left + paddingLeft, f5);
                Path path = this.f15560l;
                Rect rect2 = this.f15554g;
                path.lineTo((rect2.left / 2) + paddingLeft + (rect2.right / 2), f5 - this.f15566r);
                this.f15560l.lineTo(paddingLeft + this.f15554g.right, f5);
                this.f15560l.close();
                canvas.drawPath(this.f15560l, this.f15559k);
                return;
            }
            if (i == 2) {
                if (this.f15566r < 0.0f) {
                    this.f15566r = (height - this.f15570v) - this.f15572x;
                }
                float f6 = this.f15566r;
                if (f6 <= 0.0f) {
                    return;
                }
                float f7 = this.f15568t;
                if (f7 < 0.0f || f7 > f6 / 2.0f) {
                    this.f15568t = f6 / 2.0f;
                }
                this.f15556h.setColor(this.f15565q);
                GradientDrawable gradientDrawable = this.f15556h;
                int i3 = ((int) this.f15569u) + paddingLeft + this.f15554g.left;
                float f8 = this.f15570v;
                gradientDrawable.setBounds(i3, (int) f8, (int) ((paddingLeft + rect.right) - this.f15571w), (int) (f8 + this.f15566r));
            } else if (this.f15566r <= 0.0f) {
                return;
            } else {
                this.f15556h.setColor(this.f15565q);
                if (this.f15522B == 80) {
                    GradientDrawable gradientDrawable2 = this.f15556h;
                    Rect rect3 = this.f15554g;
                    float f9 = this.f15572x;
                    gradientDrawable2.setBounds(((int) this.f15569u) + paddingLeft + rect3.left, (height - ((int) this.f15566r)) - ((int) f9), (paddingLeft + rect3.right) - ((int) this.f15571w), height - ((int) f9));
                } else {
                    GradientDrawable gradientDrawable3 = this.f15556h;
                    Rect rect4 = this.f15554g;
                    int i4 = ((int) this.f15569u) + paddingLeft + rect4.left;
                    float f10 = this.f15570v;
                    gradientDrawable3.setBounds(i4, (int) f10, (paddingLeft + rect4.right) - ((int) this.f15571w), ((int) this.f15566r) + ((int) f10));
                }
            }
            this.f15556h.setCornerRadius(this.f15568t);
            this.f15556h.draw(canvas);
            return;
        }
        m18008d();
        i = this.f15561m;
        if (i != 1) {
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f15548d = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f15548d != 0 && this.f15546c.getChildCount() > 0) {
                m18011j(this.f15548d);
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f15548d);
        return bundle;
    }

    public void setCurrentTab(int i) {
        this.f15550e = this.f15548d;
        this.f15548d = i;
        m18011j(i);
        if (this.f15543a0 == null) {
            if (this.f15574z) {
                m18009e();
                return;
            } else {
                invalidate();
                return;
            }
        }
        throw null;
    }

    public void setDividerColor(int i) {
        this.f15526H = i;
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f15528J = mo14713f(f);
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f15527I = mo14713f(f);
        invalidate();
    }

    public void setIconGravity(int i) {
        this.f15535Q = i;
        mo14714g();
    }

    public void setIconHeight(float f) {
        this.f15537S = mo14713f(f);
        m18012k();
    }

    public void setIconMargin(float f) {
        this.f15538T = mo14713f(f);
        m18012k();
    }

    public void setIconVisible(boolean z) {
        this.f15534P = z;
        m18012k();
    }

    public void setIconWidth(float f) {
        this.f15536R = mo14713f(f);
        m18012k();
    }

    public void setIndicatorAnimDuration(long j) {
        this.f15573y = j;
    }

    public void setIndicatorAnimEnable(boolean z) {
        this.f15574z = z;
    }

    public void setIndicatorBounceEnable(boolean z) {
        this.f15521A = z;
    }

    public void setIndicatorColor(int i) {
        this.f15565q = i;
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f15568t = mo14713f(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f15522B = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f15566r = mo14713f(f);
        invalidate();
    }

    public void setIndicatorStyle(int i) {
        this.f15561m = i;
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f15567s = mo14713f(f);
        invalidate();
    }

    public void setOnTabSelectListener(AbstractC4190b abstractC4190b) {
        this.f15551e0 = abstractC4190b;
    }

    public void setTabData(ArrayList<AbstractC4189a> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            throw new IllegalStateException("TabEntitys can not be NULL or EMPTY !");
        }
        this.f15544b.clear();
        this.f15544b.addAll(arrayList);
        mo14714g();
    }

    public void setTabPadding(float f) {
        this.f15562n = mo14713f(f);
        m18012k();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f15563o = z;
        m18012k();
    }

    public void setTabWidth(float f) {
        this.f15564p = mo14713f(f);
        m18012k();
    }

    public void setTextAllCaps(boolean z) {
        this.f15533O = z;
        m18012k();
    }

    public void setTextBold(int i) {
        this.f15532N = i;
        m18012k();
    }

    public void setTextSelectColor(int i) {
        this.f15530L = i;
        m18012k();
    }

    public void setTextUnselectColor(int i) {
        this.f15531M = i;
        m18012k();
    }

    public void setTextsize(float f) {
        this.f15529K = mo14742i(f);
        m18012k();
    }

    public void setUnderlineColor(int i) {
        this.f15523C = i;
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f15525G = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f15524D = mo14713f(f);
        invalidate();
    }
}

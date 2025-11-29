package com.one.cucumber.main;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentPagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.tablayout.p170a.AbstractC5152b;
import com.flyco.tablayout.widget.MsgView;
import com.one.cucumber.C8607R;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class SlidingTabLayout extends HorizontalScrollView implements ViewPager.OnPageChangeListener {

    /* renamed from: O */
    private static final int f30456O = 0;

    /* renamed from: P */
    private static final int f30457P = 1;

    /* renamed from: Q */
    private static final int f30458Q = 2;

    /* renamed from: q */
    private static final int f30459q = 0;

    /* renamed from: r */
    private static final int f30460r = 1;

    /* renamed from: s */
    private static final int f30461s = 2;

    /* renamed from: t */
    private static final int f30462t = 3;

    /* renamed from: A */
    private float f30463A;

    /* renamed from: B */
    private float f30464B;

    /* renamed from: C */
    private float f30465C;

    /* renamed from: D */
    private float f30466D;

    /* renamed from: E */
    private float f30467E;

    /* renamed from: F */
    private float f30468F;

    /* renamed from: G */
    private int f30469G;

    /* renamed from: H */
    private boolean f30470H;

    /* renamed from: I */
    private int f30471I;

    /* renamed from: J */
    private float f30472J;

    /* renamed from: K */
    private int f30473K;

    /* renamed from: L */
    private int f30474L;

    /* renamed from: M */
    private float f30475M;

    /* renamed from: N */
    private float f30476N;

    /* renamed from: R */
    private float f30477R;

    /* renamed from: S */
    private int f30478S;

    /* renamed from: T */
    private int f30479T;

    /* renamed from: U */
    private int f30480U;

    /* renamed from: V */
    private boolean f30481V;

    /* renamed from: W */
    private int f30482W;

    /* renamed from: a */
    private Context f30483a;

    /* renamed from: aa */
    private int f30484aa;

    /* renamed from: ab */
    private boolean f30485ab;

    /* renamed from: ac */
    private float f30486ac;

    /* renamed from: ad */
    private Paint f30487ad;

    /* renamed from: ae */
    private SparseArray<Boolean> f30488ae;

    /* renamed from: af */
    private int f30489af;

    /* renamed from: ag */
    private AbstractC5152b f30490ag;

    /* renamed from: b */
    private ViewPager f30491b;

    /* renamed from: c */
    private ArrayList<String> f30492c;

    /* renamed from: d */
    private LinearLayout f30493d;

    /* renamed from: e */
    private int f30494e;

    /* renamed from: f */
    private float f30495f;

    /* renamed from: g */
    private int f30496g;

    /* renamed from: h */
    private Rect f30497h;

    /* renamed from: i */
    private RectF f30498i;

    /* renamed from: j */
    private Rect f30499j;

    /* renamed from: k */
    private GradientDrawable f30500k;

    /* renamed from: l */
    private Paint f30501l;

    /* renamed from: m */
    private Paint f30502m;

    /* renamed from: n */
    private Paint f30503n;

    /* renamed from: o */
    private Paint f30504o;

    /* renamed from: p */
    private Path f30505p;

    /* renamed from: u */
    private int f30506u;

    /* renamed from: v */
    private float f30507v;

    /* renamed from: w */
    private boolean f30508w;

    /* renamed from: x */
    private float f30509x;

    /* renamed from: y */
    private int f30510y;

    /* renamed from: z */
    private float f30511z;

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    public SlidingTabLayout(Context context) {
        this(context, null, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f30497h = new Rect();
        this.f30498i = new RectF();
        this.f30499j = new Rect();
        this.f30500k = new GradientDrawable();
        this.f30501l = new Paint(1);
        this.f30502m = new Paint(1);
        this.f30503n = new Paint(1);
        this.f30504o = new Paint(1);
        this.f30505p = new Path();
        this.f30506u = 0;
        this.f30487ad = new Paint(1);
        this.f30488ae = new SparseArray<>();
        this.f30489af = -1;
        setFillViewport(true);
        setWillNotDraw(false);
        setClipChildren(false);
        setClipToPadding(false);
        this.f30483a = context;
        this.f30493d = new LinearLayout(context);
        addView(this.f30493d);
        m40898a(context, attributeSet);
        String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
        if (!attributeValue.equals("-1") && !attributeValue.equals(ConstantUtils.BAN_MSG)) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16842997});
            this.f30484aa = obtainStyledAttributes.getDimensionPixelSize(0, -2);
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: a */
    private void m40898a(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C8607R.styleable.SlidingTabLayout);
        this.f30506u = obtainStyledAttributes.getInt(C8607R.styleable.SlidingTabLayout_tl_indicator_style, 0);
        this.f30510y = obtainStyledAttributes.getColor(C8607R.styleable.SlidingTabLayout_tl_indicator_color, Color.parseColor(this.f30506u == 2 ? "#4B6A87" : "#ffffff"));
        int i = C8607R.styleable.SlidingTabLayout_tl_indicator_height;
        int i2 = this.f30506u;
        if (i2 == 1) {
            f = 4.0f;
        } else {
            f = i2 == 2 ? -1 : 2;
        }
        this.f30511z = obtainStyledAttributes.getDimension(i, m40902a(f));
        this.f30463A = obtainStyledAttributes.getDimension(C8607R.styleable.SlidingTabLayout_tl_indicator_width, m40902a(this.f30506u == 1 ? 10.0f : -1.0f));
        this.f30464B = obtainStyledAttributes.getDimension(C8607R.styleable.SlidingTabLayout_tl_indicator_corner_radius, m40902a(this.f30506u == 2 ? -1.0f : 0.0f));
        this.f30465C = obtainStyledAttributes.getDimension(C8607R.styleable.SlidingTabLayout_tl_indicator_margin_left, m40902a(0.0f));
        float f2 = 7.0f;
        this.f30466D = obtainStyledAttributes.getDimension(C8607R.styleable.SlidingTabLayout_tl_indicator_margin_top, m40902a(this.f30506u == 2 ? 7.0f : 0.0f));
        this.f30467E = obtainStyledAttributes.getDimension(C8607R.styleable.SlidingTabLayout_tl_indicator_margin_right, m40902a(0.0f));
        int i3 = C8607R.styleable.SlidingTabLayout_tl_indicator_margin_bottom;
        if (this.f30506u != 2) {
            f2 = 0.0f;
        }
        this.f30468F = obtainStyledAttributes.getDimension(i3, m40902a(f2));
        this.f30469G = obtainStyledAttributes.getInt(C8607R.styleable.SlidingTabLayout_tl_indicator_gravity, 80);
        this.f30470H = obtainStyledAttributes.getBoolean(C8607R.styleable.SlidingTabLayout_tl_indicator_width_equal_title, false);
        this.f30471I = obtainStyledAttributes.getColor(C8607R.styleable.SlidingTabLayout_tl_underline_color, Color.parseColor("#ffffff"));
        this.f30472J = obtainStyledAttributes.getDimension(C8607R.styleable.SlidingTabLayout_tl_underline_height, m40902a(0.0f));
        this.f30473K = obtainStyledAttributes.getInt(C8607R.styleable.SlidingTabLayout_tl_underline_gravity, 80);
        this.f30474L = obtainStyledAttributes.getColor(C8607R.styleable.SlidingTabLayout_tl_divider_color, Color.parseColor("#ffffff"));
        this.f30475M = obtainStyledAttributes.getDimension(C8607R.styleable.SlidingTabLayout_tl_divider_width, m40902a(0.0f));
        this.f30476N = obtainStyledAttributes.getDimension(C8607R.styleable.SlidingTabLayout_tl_divider_padding, m40902a(12.0f));
        this.f30477R = obtainStyledAttributes.getDimension(C8607R.styleable.SlidingTabLayout_tl_textsize, m40894b(14.0f));
        this.f30478S = obtainStyledAttributes.getColor(C8607R.styleable.SlidingTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
        this.f30479T = obtainStyledAttributes.getColor(C8607R.styleable.SlidingTabLayout_tl_textUnselectColor, Color.parseColor("#AAffffff"));
        this.f30480U = obtainStyledAttributes.getInt(C8607R.styleable.SlidingTabLayout_tl_textBold, 0);
        this.f30481V = obtainStyledAttributes.getBoolean(C8607R.styleable.SlidingTabLayout_tl_textAllCaps, false);
        this.f30508w = obtainStyledAttributes.getBoolean(C8607R.styleable.SlidingTabLayout_tl_tab_space_equal, false);
        this.f30509x = obtainStyledAttributes.getDimension(C8607R.styleable.SlidingTabLayout_tl_tab_width, m40902a(-1.0f));
        this.f30507v = obtainStyledAttributes.getDimension(C8607R.styleable.SlidingTabLayout_tl_tab_padding, (this.f30508w || this.f30509x > 0.0f) ? m40902a(0.0f) : m40902a(20.0f));
        obtainStyledAttributes.recycle();
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        }
        this.f30491b = viewPager;
        this.f30491b.removeOnPageChangeListener(this);
        this.f30491b.addOnPageChangeListener(this);
        m40903a();
    }

    public void setViewPager(ViewPager viewPager, String[] strArr) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
        } else if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        } else if (strArr.length == viewPager.getAdapter().getCount()) {
            this.f30491b = viewPager;
            this.f30492c = new ArrayList<>();
            Collections.addAll(this.f30492c, strArr);
            this.f30491b.removeOnPageChangeListener(this);
            this.f30491b.addOnPageChangeListener(this);
            m40903a();
        } else {
            throw new IllegalStateException("Titles length must be the same as the page count !");
        }
    }

    public void setViewPager(ViewPager viewPager, String[] strArr, FragmentActivity fragmentActivity, ArrayList<Fragment> arrayList) {
        if (viewPager == null) {
            throw new IllegalStateException("ViewPager can not be NULL !");
        } else if (strArr == null || strArr.length == 0) {
            throw new IllegalStateException("Titles can not be EMPTY !");
        } else {
            this.f30491b = viewPager;
            this.f30491b.setAdapter(new C9193a(fragmentActivity.getSupportFragmentManager(), arrayList, strArr));
            this.f30491b.removeOnPageChangeListener(this);
            this.f30491b.addOnPageChangeListener(this);
            m40903a();
        }
    }

    /* renamed from: a */
    public void m40903a() {
        this.f30493d.removeAllViews();
        ArrayList<String> arrayList = this.f30492c;
        this.f30496g = arrayList == null ? this.f30491b.getAdapter().getCount() : arrayList.size();
        for (int i = 0; i < this.f30496g; i++) {
            View inflate = View.inflate(this.f30483a, C8607R.C8611layout.layout_sliding_tab, null);
            ArrayList<String> arrayList2 = this.f30492c;
            m40899a(i, (arrayList2 == null ? this.f30491b.getAdapter().getPageTitle(i) : arrayList2.get(i)).toString(), inflate);
        }
        m40888d();
    }

    /* renamed from: a */
    public void m40896a(String str) {
        View inflate = View.inflate(this.f30483a, C8607R.C8611layout.layout_sliding_tab, null);
        ArrayList<String> arrayList = this.f30492c;
        if (arrayList != null) {
            arrayList.add(str);
        }
        ArrayList<String> arrayList2 = this.f30492c;
        m40899a(this.f30496g, (arrayList2 == null ? this.f30491b.getAdapter().getPageTitle(this.f30496g) : arrayList2.get(this.f30496g)).toString(), inflate);
        ArrayList<String> arrayList3 = this.f30492c;
        this.f30496g = arrayList3 == null ? this.f30491b.getAdapter().getCount() : arrayList3.size();
        m40888d();
    }

    /* renamed from: a */
    private void m40899a(int i, String str, View view) {
        TextView textView = (TextView) view.findViewById(C8607R.C8610id.tv_tab_title);
        if (!(textView == null || str == null)) {
            textView.setText(str);
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.main.SlidingTabLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int indexOfChild = SlidingTabLayout.this.f30493d.indexOfChild(view2);
                if (indexOfChild != -1) {
                    if (SlidingTabLayout.this.f30491b.getCurrentItem() != indexOfChild) {
                        if (SlidingTabLayout.this.f30485ab) {
                            SlidingTabLayout.this.f30491b.setCurrentItem(indexOfChild, false);
                        } else {
                            SlidingTabLayout.this.f30491b.setCurrentItem(indexOfChild);
                        }
                        if (SlidingTabLayout.this.f30490ag != null) {
                            SlidingTabLayout.this.f30490ag.mo35517a(indexOfChild);
                        }
                    } else if (SlidingTabLayout.this.f30490ag != null) {
                        SlidingTabLayout.this.f30490ag.mo35516b(indexOfChild);
                    }
                }
                if (SlidingTabLayout.this.f30489af >= 0 && SlidingTabLayout.this.f30489af == indexOfChild) {
                    if (SlidingTabLayout.this.f30489af == indexOfChild) {
                        SlidingTabLayout.this.m40893b(indexOfChild);
                        return;
                    }
                    SlidingTabLayout slidingTabLayout = SlidingTabLayout.this;
                    slidingTabLayout.m40893b(slidingTabLayout.f30489af);
                }
            }
        });
        LinearLayout.LayoutParams layoutParams = this.f30508w ? new LinearLayout.LayoutParams(0, -1, 1.0f) : new LinearLayout.LayoutParams(-2, -1);
        float f = this.f30509x;
        if (f > 0.0f) {
            layoutParams = new LinearLayout.LayoutParams((int) f, -1);
        }
        this.f30493d.addView(view, i, layoutParams);
    }

    /* renamed from: d */
    private void m40888d() {
        int i = 0;
        while (i < this.f30496g) {
            View childAt = this.f30493d.getChildAt(i);
            ViewGroup viewGroup = (ViewGroup) childAt.findViewById(C8607R.C8610id.ll_tab_item);
            if (viewGroup != null) {
                float f = this.f30507v;
                viewGroup.setPadding((int) f, 0, (int) f, 0);
            }
            TextView textView = (TextView) childAt.findViewById(C8607R.C8610id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(i == this.f30494e ? this.f30478S : this.f30479T);
                textView.setTextSize(0, this.f30477R);
                if (this.f30481V) {
                    textView.setText(textView.getText().toString().toUpperCase());
                }
                int i2 = this.f30480U;
                if (i2 == 2) {
                    textView.getPaint().setFakeBoldText(true);
                } else if (i2 == 0) {
                    textView.getPaint().setFakeBoldText(false);
                }
            }
            i++;
        }
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        this.f30494e = i;
        this.f30495f = f;
        m40885e();
        invalidate();
    }

    @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        m40884e(i);
    }

    /* renamed from: e */
    private void m40885e() {
        if (this.f30496g > 0) {
            int width = (int) (this.f30495f * this.f30493d.getChildAt(this.f30494e).getWidth());
            int left = this.f30493d.getChildAt(this.f30494e).getLeft() + width;
            if (this.f30494e > 0 || width > 0) {
                m40882f();
                left = (left - ((getWidth() / 2) - getPaddingLeft())) + ((this.f30499j.right - this.f30499j.left) / 2);
            }
            if (left != this.f30482W) {
                this.f30482W = left;
                scrollTo(left, 0);
            }
        }
    }

    /* renamed from: e */
    private void m40884e(int i) {
        int i2 = 0;
        while (i2 < this.f30496g) {
            View childAt = this.f30493d.getChildAt(i2);
            boolean z = i2 == i;
            TextView textView = (TextView) childAt.findViewById(C8607R.C8610id.tv_tab_title);
            if (textView != null) {
                textView.setTextColor(z ? this.f30478S : this.f30479T);
                if (this.f30480U == 1) {
                    textView.getPaint().setFakeBoldText(z);
                }
            }
            i2++;
        }
    }

    /* renamed from: f */
    private void m40882f() {
        int i;
        View childAt = this.f30493d.getChildAt(this.f30494e);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.f30506u == 0 && this.f30470H) {
            this.f30487ad.setTextSize(this.f30477R);
            this.f30486ac = ((right - left) - this.f30487ad.measureText(((TextView) childAt.findViewById(C8607R.C8610id.tv_tab_title)).getText().toString())) / 2.0f;
        }
        int i2 = this.f30494e;
        if (i2 < this.f30496g - 1) {
            View childAt2 = this.f30493d.getChildAt(i2 + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.f30495f;
            left += (left2 - left) * f;
            right += f * (right2 - right);
            if (this.f30506u == 0 && this.f30470H) {
                this.f30487ad.setTextSize(this.f30477R);
                float f2 = this.f30486ac;
                this.f30486ac = f2 + (this.f30495f * ((((right2 - left2) - this.f30487ad.measureText(((TextView) childAt2.findViewById(C8607R.C8610id.tv_tab_title)).getText().toString())) / 2.0f) - f2));
            }
        }
        Rect rect = this.f30497h;
        int i3 = (int) left;
        rect.left = i3;
        int i4 = (int) right;
        rect.right = i4;
        if (this.f30506u == 0 && this.f30470H) {
            float f3 = this.f30486ac;
            rect.left = (int) ((left + f3) - 1.0f);
            rect.right = (int) ((right - f3) - 1.0f);
        }
        Rect rect2 = this.f30499j;
        rect2.left = i3;
        rect2.right = i4;
        if (this.f30463A >= 0.0f) {
            float left3 = childAt.getLeft() + ((childAt.getWidth() - this.f30463A) / 2.0f);
            if (this.f30494e < this.f30496g - 1) {
                left3 += this.f30495f * ((childAt.getWidth() / 2) + (this.f30493d.getChildAt(i + 1).getWidth() / 2));
            }
            Rect rect3 = this.f30497h;
            rect3.left = (int) left3;
            rect3.right = (int) (rect3.left + this.f30463A);
        }
        this.f30498i.left = this.f30497h.left;
        this.f30498i.right = this.f30497h.right;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!isInEditMode() && this.f30496g > 0) {
            int height = getHeight();
            int paddingLeft = getPaddingLeft();
            float f = this.f30475M;
            if (f > 0.0f) {
                this.f30502m.setStrokeWidth(f);
                this.f30502m.setColor(this.f30474L);
                for (int i = 0; i < this.f30496g - 1; i++) {
                    View childAt = this.f30493d.getChildAt(i);
                    canvas.drawLine(childAt.getRight() + paddingLeft, this.f30476N, childAt.getRight() + paddingLeft, height - this.f30476N, this.f30502m);
                }
            }
            if (this.f30472J > 0.0f) {
                this.f30501l.setColor(this.f30471I);
                if (this.f30473K == 80) {
                    float f2 = height;
                    canvas.drawRect(paddingLeft, f2 - this.f30472J, this.f30493d.getWidth() + paddingLeft, f2, this.f30501l);
                } else {
                    canvas.drawRect(paddingLeft, 0.0f, this.f30493d.getWidth() + paddingLeft, this.f30472J, this.f30501l);
                }
            }
            m40882f();
            int i2 = this.f30506u;
            if (i2 == 1) {
                if (this.f30511z > 0.0f) {
                    this.f30503n.setColor(this.f30510y);
                    this.f30505p.reset();
                    float f3 = height;
                    this.f30505p.moveTo(this.f30497h.left + paddingLeft, f3);
                    this.f30505p.lineTo((this.f30497h.left / 2) + paddingLeft + (this.f30497h.right / 2), f3 - this.f30511z);
                    this.f30505p.lineTo(paddingLeft + this.f30497h.right, f3);
                    this.f30505p.close();
                    canvas.drawPath(this.f30505p, this.f30503n);
                }
            } else if (i2 == 2) {
                if (this.f30511z < 0.0f) {
                    this.f30511z = (height - this.f30466D) - this.f30468F;
                }
                float f4 = this.f30511z;
                if (f4 > 0.0f) {
                    float f5 = this.f30464B;
                    if (f5 < 0.0f || f5 > f4 / 2.0f) {
                        this.f30464B = this.f30511z / 2.0f;
                    }
                    this.f30500k.setColor(this.f30510y);
                    this.f30500k.setBounds(((int) this.f30465C) + paddingLeft + this.f30497h.left, (int) this.f30466D, (int) ((paddingLeft + this.f30497h.right) - this.f30467E), (int) (this.f30466D + this.f30511z));
                    this.f30500k.setCornerRadius(this.f30464B);
                    this.f30500k.draw(canvas);
                }
            } else if (i2 == 3) {
                this.f30504o.setColor(this.f30510y);
                this.f30504o.setStyle(Paint.Style.STROKE);
                this.f30504o.setStrokeWidth(6.0f);
                this.f30498i.left = this.f30497h.left + paddingLeft;
                RectF rectF = this.f30498i;
                rectF.top = height - this.f30511z;
                rectF.right = paddingLeft + rectF.left + this.f30463A;
                RectF rectF2 = this.f30498i;
                rectF2.bottom = height - 6;
                canvas.drawArc(rectF2, 0.0f, 180.0f, false, this.f30504o);
            } else if (this.f30511z > 0.0f) {
                this.f30500k.setColor(this.f30510y);
                if (this.f30469G == 80) {
                    this.f30500k.setBounds(((int) this.f30465C) + paddingLeft + this.f30497h.left, (height - ((int) this.f30511z)) - ((int) this.f30468F), (paddingLeft + this.f30497h.right) - ((int) this.f30467E), height - ((int) this.f30468F));
                } else {
                    this.f30500k.setBounds(((int) this.f30465C) + paddingLeft + this.f30497h.left, (int) this.f30466D, (paddingLeft + this.f30497h.right) - ((int) this.f30467E), ((int) this.f30511z) + ((int) this.f30466D));
                }
                this.f30500k.setCornerRadius(this.f30464B);
                this.f30500k.draw(canvas);
            }
        }
    }

    public void setCurrentTab(int i) {
        this.f30494e = i;
        this.f30491b.setCurrentItem(i);
    }

    public void setCurrentTab(int i, boolean z) {
        this.f30494e = i;
        this.f30491b.setCurrentItem(i, z);
    }

    public void setIndicatorStyle(int i) {
        this.f30506u = i;
        invalidate();
    }

    public void setTabPadding(float f) {
        this.f30507v = m40902a(f);
        m40888d();
    }

    public void setTabSpaceEqual(boolean z) {
        this.f30508w = z;
        m40888d();
    }

    public void setTabWidth(float f) {
        this.f30509x = m40902a(f);
        m40888d();
    }

    public void setIndicatorColor(int i) {
        this.f30510y = i;
        invalidate();
    }

    public void setIndicatorHeight(float f) {
        this.f30511z = m40902a(f);
        invalidate();
    }

    public void setIndicatorWidth(float f) {
        this.f30463A = m40902a(f);
        invalidate();
    }

    public void setIndicatorCornerRadius(float f) {
        this.f30464B = m40902a(f);
        invalidate();
    }

    public void setIndicatorGravity(int i) {
        this.f30469G = i;
        invalidate();
    }

    public void setIndicatorMargin(float f, float f2, float f3, float f4) {
        this.f30465C = m40902a(f);
        this.f30466D = m40902a(f2);
        this.f30467E = m40902a(f3);
        this.f30468F = m40902a(f4);
        invalidate();
    }

    public void setIndicatorWidthEqualTitle(boolean z) {
        this.f30470H = z;
        invalidate();
    }

    public void setUnderlineColor(int i) {
        this.f30471I = i;
        invalidate();
    }

    public void setUnderlineHeight(float f) {
        this.f30472J = m40902a(f);
        invalidate();
    }

    public void setUnderlineGravity(int i) {
        this.f30473K = i;
        invalidate();
    }

    public void setDividerColor(int i) {
        this.f30474L = i;
        invalidate();
    }

    public void setDividerWidth(float f) {
        this.f30475M = m40902a(f);
        invalidate();
    }

    public void setDividerPadding(float f) {
        this.f30476N = m40902a(f);
        invalidate();
    }

    public void setTextsize(float f) {
        this.f30477R = m40894b(f);
        m40888d();
    }

    public void setTextSelectColor(int i) {
        this.f30478S = i;
        m40888d();
    }

    public void setTextUnselectColor(int i) {
        this.f30479T = i;
        m40888d();
    }

    public void setTextBold(int i) {
        this.f30480U = i;
        m40888d();
    }

    public void setTextAllCaps(boolean z) {
        this.f30481V = z;
        m40888d();
    }

    public void setSnapOnTabClick(boolean z) {
        this.f30485ab = z;
    }

    public int getTabCount() {
        return this.f30496g;
    }

    public int getCurrentTab() {
        return this.f30494e;
    }

    public int getIndicatorStyle() {
        return this.f30506u;
    }

    public float getTabPadding() {
        return this.f30507v;
    }

    /* renamed from: b */
    public boolean m40895b() {
        return this.f30508w;
    }

    public float getTabWidth() {
        return this.f30509x;
    }

    public int getIndicatorColor() {
        return this.f30510y;
    }

    public float getIndicatorHeight() {
        return this.f30511z;
    }

    public float getIndicatorWidth() {
        return this.f30463A;
    }

    public float getIndicatorCornerRadius() {
        return this.f30464B;
    }

    public float getIndicatorMarginLeft() {
        return this.f30465C;
    }

    public float getIndicatorMarginTop() {
        return this.f30466D;
    }

    public float getIndicatorMarginRight() {
        return this.f30467E;
    }

    public float getIndicatorMarginBottom() {
        return this.f30468F;
    }

    public int getUnderlineColor() {
        return this.f30471I;
    }

    public float getUnderlineHeight() {
        return this.f30472J;
    }

    public int getDividerColor() {
        return this.f30474L;
    }

    public float getDividerWidth() {
        return this.f30475M;
    }

    public float getDividerPadding() {
        return this.f30476N;
    }

    public float getTextsize() {
        return this.f30477R;
    }

    public int getTextSelectColor() {
        return this.f30478S;
    }

    public int getTextUnselectColor() {
        return this.f30479T;
    }

    public int getTextBold() {
        return this.f30480U;
    }

    /* renamed from: c */
    public boolean m40891c() {
        return this.f30481V;
    }

    /* renamed from: a */
    public TextView m40901a(int i) {
        return (TextView) this.f30493d.getChildAt(i).findViewById(C8607R.C8610id.tv_tab_title);
    }

    /* renamed from: a */
    public void m40900a(int i, int i2) {
        int i3 = this.f30496g;
        if (i >= i3) {
            i = i3 - 1;
        }
        MsgView msgView = (MsgView) this.f30493d.getChildAt(i).findViewById(C8607R.C8610id.rtv_msg_tip);
        if (msgView != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) msgView.getLayoutParams();
            DisplayMetrics displayMetrics = msgView.getResources().getDisplayMetrics();
            msgView.setVisibility(0);
            msgView.setStrokeWidth(0);
            msgView.setText("");
            layoutParams.width = (int) (displayMetrics.density * 5.0f);
            layoutParams.height = (int) (displayMetrics.density * 5.0f);
            msgView.setLayoutParams(layoutParams);
            if (this.f30488ae.get(i) == null || !this.f30488ae.get(i).booleanValue()) {
                this.f30488ae.put(i, true);
            }
        }
    }

    /* renamed from: b */
    public void m40893b(int i) {
        this.f30489af = i;
        int i2 = this.f30496g;
        if (i >= i2) {
            i = i2 - 1;
        }
        ImageView imageView = (ImageView) this.f30493d.getChildAt(i).findViewById(C8607R.C8610id.iv_tab_hot);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    /* renamed from: c */
    public void m40890c(int i) {
        int i2 = this.f30496g;
        if (i >= i2) {
            i = i2 - 1;
        }
        m40900a(i, 0);
    }

    /* renamed from: d */
    public void m40887d(int i) {
        int i2 = this.f30496g;
        if (i >= i2) {
            i = i2 - 1;
        }
        MsgView msgView = (MsgView) this.f30493d.getChildAt(i).findViewById(C8607R.C8610id.rtv_msg_tip);
        if (msgView != null) {
            msgView.setVisibility(8);
        }
    }

    public void setOnTabSelectListener(AbstractC5152b bVar) {
        this.f30490ag = bVar;
    }

    /* renamed from: com.one.cucumber.main.SlidingTabLayout$a */
    /* loaded from: classes4.dex */
    class C9193a extends FragmentPagerAdapter {

        /* renamed from: b */
        private ArrayList<Fragment> f30514b;

        /* renamed from: c */
        private String[] f30515c;

        @Override // android.support.p019v4.app.FragmentPagerAdapter, android.support.p019v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getItemPosition(Object obj) {
            return -2;
        }

        public C9193a(FragmentManager fragmentManager, ArrayList<Fragment> arrayList, String[] strArr) {
            super(fragmentManager);
            this.f30514b = new ArrayList<>();
            this.f30514b = arrayList;
            this.f30515c = strArr;
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            return this.f30514b.size();
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public CharSequence getPageTitle(int i) {
            return this.f30515c[i];
        }

        @Override // android.support.p019v4.app.FragmentPagerAdapter
        public Fragment getItem(int i) {
            return this.f30514b.get(i);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putInt("mCurrentTab", this.f30494e);
        return bundle;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            this.f30494e = bundle.getInt("mCurrentTab");
            parcelable = bundle.getParcelable("instanceState");
            if (this.f30494e != 0 && this.f30493d.getChildCount() > 0) {
                m40884e(this.f30494e);
                m40885e();
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* renamed from: a */
    protected int m40902a(float f) {
        return (int) ((f * this.f30483a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    protected int m40894b(float f) {
        return (int) ((f * this.f30483a.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }
}

package com.toad.jcchat.widgets.androidtagview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.widget.ViewDragHelper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.one.cucumber.constants.C8890b;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.widgets.androidtagview.ColorFactory;
import com.toad.jcchat.widgets.androidtagview.TagView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public class TagContainerLayout extends ViewGroup {

    /* renamed from: c */
    private static final float f48375c = 5.0f;

    /* renamed from: d */
    private static final int f48376d = 3;

    /* renamed from: A */
    private Typeface f48377A;

    /* renamed from: B */
    private boolean f48378B;

    /* renamed from: C */
    private boolean f48379C;

    /* renamed from: D */
    private List<String> f48380D;

    /* renamed from: E */
    private int f48381E;

    /* renamed from: F */
    private boolean f48382F;

    /* renamed from: G */
    private int f48383G;

    /* renamed from: H */
    private float f48384H;

    /* renamed from: I */
    private TagView.AbstractC13983a f48385I;

    /* renamed from: J */
    private boolean f48386J;

    /* renamed from: K */
    private Paint f48387K;

    /* renamed from: L */
    private RectF f48388L;

    /* renamed from: M */
    private ViewDragHelper f48389M;

    /* renamed from: N */
    private List<View> f48390N;

    /* renamed from: O */
    private int[] f48391O;

    /* renamed from: P */
    private int f48392P;

    /* renamed from: Q */
    private int f48393Q;

    /* renamed from: R */
    private int f48394R;

    /* renamed from: S */
    private int f48395S;

    /* renamed from: T */
    private boolean f48396T;

    /* renamed from: U */
    private float f48397U;

    /* renamed from: V */
    private float f48398V;

    /* renamed from: W */
    private int f48399W;

    /* renamed from: a */
    int[] f48400a;

    /* renamed from: aa */
    private float f48401aa;

    /* renamed from: ab */
    private int f48402ab;

    /* renamed from: b */
    int f48403b;

    /* renamed from: e */
    private int f48404e;

    /* renamed from: f */
    private List<int[]> f48405f;

    /* renamed from: g */
    private int f48406g;

    /* renamed from: h */
    private float f48407h;

    /* renamed from: i */
    private float f48408i;

    /* renamed from: j */
    private float f48409j;

    /* renamed from: k */
    private int f48410k;

    /* renamed from: l */
    private int f48411l;

    /* renamed from: m */
    private int f48412m;

    /* renamed from: n */
    private int f48413n;

    /* renamed from: o */
    private int f48414o;

    /* renamed from: p */
    private int f48415p;

    /* renamed from: q */
    private float f48416q;

    /* renamed from: r */
    private float f48417r;

    /* renamed from: s */
    private float f48418s;

    /* renamed from: t */
    private int f48419t;

    /* renamed from: u */
    private int f48420u;

    /* renamed from: v */
    private int f48421v;

    /* renamed from: w */
    private int f48422w;

    /* renamed from: x */
    private int f48423x;

    /* renamed from: y */
    private int f48424y;

    /* renamed from: z */
    private int f48425z;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.toad.jcchat.widgets.androidtagview.TagContainerLayout$a */
    /* loaded from: classes5.dex */
    public class C13980a extends ViewDragHelper.Callback {
        private C13980a() {
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            int paddingLeft = TagContainerLayout.this.getPaddingLeft();
            return Math.min(Math.max(i, paddingLeft), (TagContainerLayout.this.getWidth() - view.getWidth()) - TagContainerLayout.this.getPaddingRight());
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int clampViewPositionVertical(View view, int i, int i2) {
            int paddingTop = TagContainerLayout.this.getPaddingTop();
            return Math.min(Math.max(i, paddingTop), (TagContainerLayout.this.getHeight() - view.getHeight()) - TagContainerLayout.this.getPaddingBottom());
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int getViewHorizontalDragRange(View view) {
            return TagContainerLayout.this.getMeasuredWidth() - view.getMeasuredWidth();
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public int getViewVerticalDragRange(View view) {
            return TagContainerLayout.this.getMeasuredHeight() - view.getMeasuredHeight();
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public void onViewDragStateChanged(int i) {
            super.onViewDragStateChanged(i);
            TagContainerLayout.this.f48383G = i;
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public void onViewReleased(View view, float f, float f2) {
            super.onViewReleased(view, f, f2);
            TagContainerLayout.this.requestDisallowInterceptTouchEvent(false);
            int[] a = TagContainerLayout.this.m25521a(view);
            TagContainerLayout.this.m25520a(view, TagContainerLayout.this.m25523a(a[0], a[1]), ((Integer) view.getTag()).intValue());
            TagContainerLayout.this.f48389M.settleCapturedViewAt(a[0], a[1]);
            TagContainerLayout.this.invalidate();
        }

        @Override // android.support.p019v4.widget.ViewDragHelper.Callback
        public boolean tryCaptureView(View view, int i) {
            TagContainerLayout.this.requestDisallowInterceptTouchEvent(true);
            return TagContainerLayout.this.f48382F;
        }
    }

    public TagContainerLayout(Context context) {
        this(context, null);
    }

    public TagContainerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TagContainerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f48400a = new int[]{Color.parseColor("#ffffff"), Color.parseColor("#ffffff"), Color.parseColor("#999999"), Color.parseColor("#FFAC48"), Color.parseColor("#FFAC48"), Color.parseColor(C8890b.f28920r)};
        this.f48403b = 0;
        this.f48407h = 0.5f;
        this.f48408i = 10.0f;
        this.f48409j = 1.0f;
        this.f48411l = Color.parseColor("#22FF0000");
        this.f48412m = Color.parseColor("#11FF0000");
        this.f48413n = 3;
        this.f48414o = 0;
        this.f48415p = 23;
        this.f48416q = 0.5f;
        this.f48417r = 15.0f;
        this.f48418s = 14.0f;
        this.f48419t = 3;
        this.f48420u = 10;
        this.f48421v = 8;
        this.f48422w = Color.parseColor("#88F44336");
        this.f48423x = Color.parseColor("#33F44336");
        this.f48424y = Color.parseColor("#33FF7669");
        this.f48425z = Color.parseColor("#FF666666");
        this.f48377A = Typeface.DEFAULT;
        this.f48381E = -1;
        this.f48383G = 0;
        this.f48384H = 2.75f;
        this.f48386J = false;
        this.f48392P = 1;
        this.f48393Q = 1000;
        this.f48395S = 128;
        this.f48396T = false;
        this.f48397U = 0.0f;
        this.f48398V = 10.0f;
        this.f48399W = -16777216;
        this.f48401aa = 1.0f;
        m25522a(context, attributeSet, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m25523a(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f48391O;
            if (i3 >= iArr.length / 2) {
                return i4;
            }
            int i5 = i3 * 2;
            if (i == iArr[i5] && i2 == iArr[i5 + 1]) {
                i4 = i3;
            }
            i3++;
        }
    }

    /* renamed from: a */
    private void m25522a(Context context, AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C13465R.styleable.jcchat_AndroidTagView, i, 0);
        this.f48404e = (int) obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_vertical_interval, C13984a.m25471a(context, 5.0f));
        this.f48406g = (int) obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_horizontal_interval, C13984a.m25471a(context, 5.0f));
        this.f48407h = obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_container_border_width, C13984a.m25471a(context, this.f48407h));
        this.f48408i = obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_container_border_radius, C13984a.m25471a(context, this.f48408i));
        this.f48384H = obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_tag_bd_distance, C13984a.m25471a(context, this.f48384H));
        this.f48411l = obtainStyledAttributes.getColor(C13465R.styleable.jcchat_AndroidTagView_container_border_color, this.f48411l);
        this.f48412m = obtainStyledAttributes.getColor(C13465R.styleable.jcchat_AndroidTagView_container_background_color, this.f48412m);
        this.f48382F = obtainStyledAttributes.getBoolean(C13465R.styleable.jcchat_AndroidTagView_container_enable_drag, false);
        this.f48409j = obtainStyledAttributes.getFloat(C13465R.styleable.jcchat_AndroidTagView_container_drag_sensitivity, this.f48409j);
        this.f48413n = obtainStyledAttributes.getInt(C13465R.styleable.jcchat_AndroidTagView_jcchat_container_gravity, this.f48413n);
        this.f48414o = obtainStyledAttributes.getInt(C13465R.styleable.jcchat_AndroidTagView_container_max_lines, this.f48414o);
        this.f48415p = obtainStyledAttributes.getInt(C13465R.styleable.jcchat_AndroidTagView_tag_max_length, this.f48415p);
        this.f48392P = obtainStyledAttributes.getInt(C13465R.styleable.jcchat_AndroidTagView_jcchat_tag_theme, this.f48392P);
        this.f48416q = obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_tag_border_width, C13984a.m25471a(context, this.f48416q));
        this.f48417r = obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_tag_corner_radius, C13984a.m25471a(context, this.f48417r));
        this.f48420u = (int) obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_tag_horizontal_padding, C13984a.m25471a(context, this.f48420u));
        this.f48421v = (int) obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_tag_vertical_padding, C13984a.m25471a(context, this.f48421v));
        this.f48418s = obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_tag_text_size, C13984a.m25470b(context, this.f48418s));
        this.f48422w = obtainStyledAttributes.getColor(C13465R.styleable.jcchat_AndroidTagView_tag_border_color, this.f48422w);
        this.f48423x = obtainStyledAttributes.getColor(C13465R.styleable.jcchat_AndroidTagView_tag_background_color, this.f48423x);
        this.f48425z = obtainStyledAttributes.getColor(C13465R.styleable.jcchat_AndroidTagView_tag_text_color, this.f48425z);
        this.f48419t = obtainStyledAttributes.getInt(C13465R.styleable.jcchat_AndroidTagView_jcchat_tag_text_direction, this.f48419t);
        this.f48378B = obtainStyledAttributes.getBoolean(C13465R.styleable.jcchat_AndroidTagView_tag_clickable, false);
        this.f48379C = obtainStyledAttributes.getBoolean(C13465R.styleable.jcchat_AndroidTagView_tag_selectable, false);
        this.f48394R = obtainStyledAttributes.getColor(C13465R.styleable.jcchat_AndroidTagView_tag_ripple_color, Color.parseColor("#EEEEEE"));
        this.f48395S = obtainStyledAttributes.getInteger(C13465R.styleable.jcchat_AndroidTagView_tag_ripple_alpha, this.f48395S);
        this.f48393Q = obtainStyledAttributes.getInteger(C13465R.styleable.jcchat_AndroidTagView_tag_ripple_duration, this.f48393Q);
        this.f48396T = obtainStyledAttributes.getBoolean(C13465R.styleable.jcchat_AndroidTagView_tag_enable_cross, this.f48396T);
        this.f48397U = obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_tag_cross_width, C13984a.m25471a(context, this.f48397U));
        this.f48398V = obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_tag_cross_area_padding, C13984a.m25471a(context, this.f48398V));
        this.f48399W = obtainStyledAttributes.getColor(C13465R.styleable.jcchat_AndroidTagView_tag_cross_color, this.f48399W);
        this.f48401aa = obtainStyledAttributes.getDimension(C13465R.styleable.jcchat_AndroidTagView_tag_cross_line_width, C13984a.m25471a(context, this.f48401aa));
        this.f48386J = obtainStyledAttributes.getBoolean(C13465R.styleable.jcchat_AndroidTagView_tag_support_letters_rlt, this.f48386J);
        this.f48402ab = obtainStyledAttributes.getResourceId(C13465R.styleable.jcchat_AndroidTagView_tag_background, this.f48402ab);
        obtainStyledAttributes.recycle();
        this.f48387K = new Paint(1);
        this.f48388L = new RectF();
        this.f48390N = new ArrayList();
        this.f48389M = ViewDragHelper.create(this, this.f48409j, new C13980a());
        setWillNotDraw(false);
        setTagMaxLength(this.f48415p);
        setTagHorizontalPadding(this.f48420u);
        setTagVerticalPadding(this.f48421v);
        if (isInEditMode()) {
            m25513a("sample tag");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m25520a(View view, int i, int i2) {
        this.f48390N.remove(i2);
        this.f48390N.add(i, view);
        for (View view2 : this.f48390N) {
            view2.setTag(Integer.valueOf(this.f48390N.indexOf(view2)));
        }
        removeViewAt(i2);
        addView(view, i);
    }

    /* renamed from: a */
    private void m25514a(TagView tagView, int i) {
        int[] iArr;
        List<int[]> list = this.f48405f;
        if (list == null || list.size() <= 0) {
            iArr = m25501e();
        } else if (this.f48405f.size() != this.f48380D.size() || this.f48405f.get(i).length < 6) {
            throw new RuntimeException("Illegal color list!");
        } else {
            iArr = this.f48405f.get(i);
        }
        tagView.setTagBackgroundColor(iArr[0]);
        tagView.setTagBorderColor(iArr[1]);
        tagView.setTagTextColor(iArr[2]);
        tagView.setTagSelectedBackgroundColor(iArr[3]);
        if (iArr.length >= 6) {
            tagView.setmSelectedBorderColor(iArr[4]);
            tagView.setmSelectedTextColor(iArr[5]);
        }
        tagView.setTagMaxLength(this.f48415p);
        tagView.setTextDirection(this.f48419t);
        tagView.setTypeface(this.f48377A);
        tagView.setBorderWidth(this.f48416q);
        tagView.setBorderRadius(this.f48417r);
        tagView.setTextSize(this.f48418s);
        tagView.setHorizontalPadding(this.f48420u);
        tagView.setVerticalPadding(this.f48421v);
        tagView.setIsViewClickable(this.f48378B);
        tagView.setIsViewSelectable(this.f48379C);
        tagView.setBdDistance(this.f48384H);
        tagView.setOnTagClickListener(this.f48385I);
        tagView.setRippleAlpha(this.f48395S);
        tagView.setRippleColor(this.f48394R);
        tagView.setRippleDuration(this.f48393Q);
        tagView.setEnableCross(this.f48396T);
        tagView.setCrossAreaWidth(this.f48397U);
        tagView.setCrossAreaPadding(this.f48398V);
        tagView.setCrossColor(this.f48399W);
        tagView.setCrossLineWidth(this.f48401aa);
        tagView.setTagSupportLettersRTL(this.f48386J);
        tagView.setBackgroundResource(this.f48402ab);
        int i2 = this.f48403b;
        if (i2 > 0) {
            tagView.setWidth3(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int[] m25521a(View view) {
        int left = view.getLeft();
        int top2 = view.getTop();
        int i = this.f48391O[((Integer) view.getTag()).intValue() * 2];
        int i2 = this.f48391O[(((Integer) view.getTag()).intValue() * 2) + 1];
        int abs = Math.abs(top2 - i2);
        int i3 = i2;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f48391O;
            if (i4 >= iArr.length / 2) {
                break;
            }
            int i5 = (i4 * 2) + 1;
            if (Math.abs(top2 - iArr[i5]) < abs) {
                int[] iArr2 = this.f48391O;
                i3 = iArr2[i5];
                abs = Math.abs(top2 - iArr2[i5]);
            }
            i4++;
        }
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (true) {
            int[] iArr3 = this.f48391O;
            if (i6 >= iArr3.length / 2) {
                return new int[]{i, i3};
            }
            int i9 = i6 * 2;
            if (iArr3[i9 + 1] == i3) {
                if (i7 == 0) {
                    i = iArr3[i9];
                } else {
                    if (Math.abs(left - iArr3[i9]) < i8) {
                        i = this.f48391O[i9];
                    }
                    i7++;
                }
                i8 = Math.abs(left - i);
                i7++;
            }
            i6++;
        }
    }

    /* renamed from: b */
    private void m25507b(String str, int i) {
        if (i < 0 || i > this.f48390N.size()) {
            throw new RuntimeException("Illegal position!");
        }
        TagView tagView = this.f48381E != -1 ? new TagView(getContext(), str, this.f48381E) : new TagView(getContext(), str);
        m25514a(tagView, i);
        this.f48390N.add(i, tagView);
        if (i < this.f48390N.size()) {
            for (int i2 = i; i2 < this.f48390N.size(); i2++) {
                this.f48390N.get(i2).setTag(Integer.valueOf(i2));
            }
        } else {
            tagView.setTag(Integer.valueOf(i));
        }
        addView(tagView, i);
    }

    /* renamed from: b */
    private void m25506b(List<Integer> list) {
        int intValue = ((Integer) Collections.min(list)).intValue();
        for (Integer num : list) {
            int intValue2 = num.intValue();
            if (intValue2 < 0 || intValue2 >= this.f48390N.size()) {
                throw new RuntimeException("Illegal position!");
            }
            this.f48390N.remove(intValue);
            removeViewAt(intValue);
        }
        while (intValue < this.f48390N.size()) {
            this.f48390N.get(intValue).setTag(Integer.valueOf(intValue));
            intValue++;
        }
    }

    /* renamed from: e */
    private int[] m25501e() {
        ColorFactory.PURE_COLOR pure_color;
        int i = this.f48392P;
        if (i == 0) {
            return ColorFactory.m25527a();
        }
        if (i == 2) {
            pure_color = ColorFactory.PURE_COLOR.TEAL;
        } else if (i != 1) {
            return new int[]{this.f48423x, this.f48422w, this.f48425z, this.f48424y};
        } else {
            pure_color = ColorFactory.PURE_COLOR.CYAN;
        }
        return ColorFactory.m25526a(pure_color);
    }

    /* renamed from: f */
    private void m25499f() {
        if (this.f48380D != null) {
            m25525a();
            if (this.f48380D.size() != 0) {
                for (int i = 0; i < this.f48380D.size(); i++) {
                    m25507b(this.f48380D.get(i), this.f48390N.size());
                }
                postInvalidate();
                return;
            }
            return;
        }
        throw new RuntimeException("NullPointer exception!");
    }

    /* renamed from: g */
    private int m25496g(int i) {
        int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
        int i2 = 1;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            View childAt = getChildAt(i4);
            int measuredWidth2 = childAt.getMeasuredWidth() + this.f48406g;
            int measuredHeight = childAt.getMeasuredHeight();
            if (i4 != 0) {
                measuredHeight = Math.min(this.f48410k, measuredHeight);
            }
            this.f48410k = measuredHeight;
            i3 += measuredWidth2;
            if (i3 - this.f48406g > measuredWidth) {
                i2++;
                i3 = measuredWidth2;
            }
        }
        int i5 = this.f48414o;
        return i5 <= 0 ? i2 : i5;
    }

    /* renamed from: g */
    private void m25497g() {
        Iterator<View> it2 = this.f48390N.iterator();
        while (it2.hasNext()) {
            ((TagView) it2.next()).setOnTagClickListener(this.f48385I);
        }
    }

    /* renamed from: h */
    private int m25495h() {
        return (int) Math.ceil(this.f48416q);
    }

    /* renamed from: h */
    private void m25494h(int i) {
        if (i < 0 || i >= this.f48390N.size()) {
            throw new RuntimeException("Illegal position!");
        }
        this.f48390N.remove(i);
        removeViewAt(i);
        while (i < this.f48390N.size()) {
            this.f48390N.get(i).setTag(Integer.valueOf(i));
            i++;
        }
    }

    /* renamed from: a */
    public void m25525a() {
        this.f48390N.clear();
        removeAllViews();
        postInvalidate();
    }

    /* renamed from: a */
    public void m25524a(int i) {
        m25494h(i);
        postInvalidate();
    }

    /* renamed from: a */
    public void m25513a(String str) {
        m25512a(str, this.f48390N.size());
    }

    /* renamed from: a */
    public void m25512a(String str, int i) {
        m25507b(str, i);
        postInvalidate();
    }

    /* renamed from: a */
    public void m25511a(List<Integer> list) {
        m25506b(list);
        postInvalidate();
    }

    /* renamed from: b */
    public int m25510b() {
        return this.f48390N.size();
    }

    /* renamed from: b */
    public void m25509b(int i) {
        if (this.f48379C) {
            TagView tagView = (TagView) this.f48390N.get(i);
            if (tagView.getIsViewSelected()) {
                tagView.m25486b();
            } else {
                tagView.m25493a();
            }
        }
    }

    /* renamed from: c */
    public void m25504c(int i) {
        if (this.f48379C) {
            ((TagView) this.f48390N.get(i)).m25493a();
        }
    }

    /* renamed from: c */
    public boolean m25505c() {
        return this.f48396T;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.f48389M.continueSettling(true)) {
            requestLayout();
        }
    }

    /* renamed from: d */
    public void m25502d(int i) {
        if (this.f48379C) {
            ((TagView) this.f48390N.get(i)).m25486b();
        }
    }

    /* renamed from: d */
    public boolean m25503d() {
        return this.f48386J;
    }

    /* renamed from: e */
    public String m25500e(int i) {
        return ((TagView) this.f48390N.get(i)).getText();
    }

    /* renamed from: f */
    public TagView m25498f(int i) {
        if (i >= 0 && i < this.f48390N.size()) {
            return (TagView) this.f48390N.get(i);
        }
        throw new RuntimeException("Illegal position!");
    }

    public int getBackgroundColor() {
        return this.f48412m;
    }

    public int getBorderColor() {
        return this.f48411l;
    }

    public float getBorderRadius() {
        return this.f48408i;
    }

    public float getBorderWidth() {
        return this.f48407h;
    }

    public float getCrossAreaPadding() {
        return this.f48398V;
    }

    public float getCrossAreaWidth() {
        return this.f48397U;
    }

    public int getCrossColor() {
        return this.f48399W;
    }

    public float getCrossLineWidth() {
        return this.f48401aa;
    }

    public int getDefaultImageDrawableID() {
        return this.f48381E;
    }

    public boolean getDragEnable() {
        return this.f48382F;
    }

    public int getGravity() {
        return this.f48413n;
    }

    public int getHorizontalInterval() {
        return this.f48406g;
    }

    public boolean getIsTagViewClickable() {
        return this.f48378B;
    }

    public boolean getIsTagViewSelectable() {
        return this.f48379C;
    }

    public int getMaxLines() {
        return this.f48414o;
    }

    public int getRippleAlpha() {
        return this.f48395S;
    }

    public int getRippleColor() {
        return this.f48394R;
    }

    public int getRippleDuration() {
        return this.f48393Q;
    }

    public List<Integer> getSelectedTagViewPositions() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f48390N.size(); i++) {
            if (((TagView) this.f48390N.get(i)).getIsViewSelected()) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        return arrayList;
    }

    public List<String> getSelectedTagViewText() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f48390N.size(); i++) {
            TagView tagView = (TagView) this.f48390N.get(i);
            if (tagView.getIsViewSelected()) {
                arrayList.add(tagView.getText());
            }
        }
        return arrayList;
    }

    public float getSensitivity() {
        return this.f48409j;
    }

    public int getTagBackgroundColor() {
        return this.f48423x;
    }

    public int getTagBackgroundResource() {
        return this.f48402ab;
    }

    public float getTagBdDistance() {
        return this.f48384H;
    }

    public int getTagBorderColor() {
        return this.f48422w;
    }

    public float getTagBorderRadius() {
        return this.f48417r;
    }

    public float getTagBorderWidth() {
        return this.f48416q;
    }

    public int getTagHorizontalPadding() {
        return this.f48420u;
    }

    public int getTagMaxLength() {
        return this.f48415p;
    }

    public int getTagTextColor() {
        return this.f48425z;
    }

    public int getTagTextDirection() {
        return this.f48419t;
    }

    public float getTagTextSize() {
        return this.f48418s;
    }

    public Typeface getTagTypeface() {
        return this.f48377A;
    }

    public int getTagVerticalPadding() {
        return this.f48421v;
    }

    public int getTagViewState() {
        return this.f48383G;
    }

    public int getTagViewWidth() {
        return this.f48403b;
    }

    public List<String> getTags() {
        ArrayList arrayList = new ArrayList();
        for (View view : this.f48390N) {
            if (view instanceof TagView) {
                arrayList.add(((TagView) view).getText());
            }
        }
        return arrayList;
    }

    public int getTheme() {
        return this.f48392P;
    }

    public int getVerticalInterval() {
        return this.f48404e;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f48387K.setStyle(Paint.Style.FILL);
        this.f48387K.setColor(this.f48412m);
        RectF rectF = this.f48388L;
        float f = this.f48408i;
        canvas.drawRoundRect(rectF, f, f, this.f48387K);
        this.f48387K.setStyle(Paint.Style.STROKE);
        this.f48387K.setStrokeWidth(this.f48407h);
        this.f48387K.setColor(this.f48411l);
        RectF rectF2 = this.f48388L;
        float f2 = this.f48408i;
        canvas.drawRoundRect(rectF2, f2, f2, this.f48387K);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f48389M.shouldInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        if (childCount > 0) {
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            int measuredWidth2 = getMeasuredWidth() - getPaddingRight();
            int paddingTop = getPaddingTop();
            int paddingLeft = getPaddingLeft();
            this.f48391O = new int[childCount * 2];
            int i5 = 0;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (childAt.getVisibility() != 8) {
                    int measuredWidth3 = childAt.getMeasuredWidth();
                    int i7 = this.f48413n;
                    if (i7 == 5) {
                        if (measuredWidth2 - measuredWidth3 < getPaddingLeft()) {
                            measuredWidth2 = getMeasuredWidth() - getPaddingRight();
                            paddingTop += this.f48410k + this.f48404e;
                        }
                        int[] iArr = this.f48391O;
                        int i8 = i6 * 2;
                        iArr[i8] = measuredWidth2 - measuredWidth3;
                        iArr[i8 + 1] = paddingTop;
                        measuredWidth2 -= measuredWidth3 + this.f48406g;
                    } else if (i7 == 17) {
                        if ((paddingLeft + measuredWidth3) - getPaddingLeft() > measuredWidth) {
                            int i9 = i6 - 1;
                            int measuredWidth4 = ((getMeasuredWidth() - this.f48391O[i9 * 2]) - getChildAt(i9).getMeasuredWidth()) - getPaddingRight();
                            while (i5 < i6) {
                                int[] iArr2 = this.f48391O;
                                int i10 = i5 * 2;
                                iArr2[i10] = iArr2[i10] + (measuredWidth4 / 2);
                                i5++;
                            }
                            paddingLeft = getPaddingLeft();
                            paddingTop += this.f48410k + this.f48404e;
                            i5 = i6;
                        }
                        int[] iArr3 = this.f48391O;
                        int i11 = i6 * 2;
                        iArr3[i11] = paddingLeft;
                        iArr3[i11 + 1] = paddingTop;
                        paddingLeft += measuredWidth3 + this.f48406g;
                        if (i6 == childCount - 1) {
                            int measuredWidth5 = ((getMeasuredWidth() - this.f48391O[i11]) - childAt.getMeasuredWidth()) - getPaddingRight();
                            for (int i12 = i5; i12 < childCount; i12++) {
                                int[] iArr4 = this.f48391O;
                                int i13 = i12 * 2;
                                iArr4[i13] = iArr4[i13] + (measuredWidth5 / 2);
                            }
                        }
                    } else {
                        if ((paddingLeft + measuredWidth3) - getPaddingLeft() > measuredWidth) {
                            paddingLeft = getPaddingLeft();
                            paddingTop += this.f48410k + this.f48404e;
                        }
                        int[] iArr5 = this.f48391O;
                        int i14 = i6 * 2;
                        iArr5[i14] = paddingLeft;
                        iArr5[i14 + 1] = paddingTop;
                        paddingLeft += measuredWidth3 + this.f48406g;
                    }
                }
            }
            for (int i15 = 0; i15 < this.f48391O.length / 2; i15++) {
                View childAt2 = getChildAt(i15);
                int[] iArr6 = this.f48391O;
                int i16 = i15 * 2;
                int i17 = i16 + 1;
                childAt2.layout(iArr6[i16], iArr6[i17], iArr6[i16] + childAt2.getMeasuredWidth(), this.f48391O[i17] + this.f48410k);
            }
            if (this.f48390N != null && getTagViewWidth() <= 0) {
                setTagViewWidth((getWidth() / 3) - getHorizontalInterval());
                Iterator<View> it2 = this.f48390N.iterator();
                while (it2.hasNext()) {
                    TagView tagView = (TagView) it2.next();
                    tagView.setWidth3(getTagViewWidth());
                    tagView.requestLayout();
                }
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        measureChildren(i, i2);
        int childCount = getChildCount();
        int g = childCount == 0 ? 0 : m25496g(childCount);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (childCount == 0) {
            setMeasuredDimension(0, 0);
        } else if (mode == Integer.MIN_VALUE || mode == 0) {
            int i3 = this.f48404e;
            setMeasuredDimension(size, (((this.f48410k + i3) * g) - i3) + getPaddingTop() + getPaddingBottom());
        } else {
            setMeasuredDimension(size, size2);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f48388L.set(0.0f, 0.0f, i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f48389M.processTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.f48412m = i;
    }

    public void setBorderColor(int i) {
        this.f48411l = i;
    }

    public void setBorderRadius(float f) {
        this.f48408i = f;
    }

    public void setBorderWidth(float f) {
        this.f48407h = f;
    }

    public void setCrossAreaPadding(float f) {
        this.f48398V = f;
    }

    public void setCrossAreaWidth(float f) {
        this.f48397U = f;
    }

    public void setCrossColor(int i) {
        this.f48399W = i;
    }

    public void setCrossLineWidth(float f) {
        this.f48401aa = f;
    }

    public void setDefaultImageDrawableID(int i) {
        this.f48381E = i;
    }

    public void setDragEnable(boolean z) {
        this.f48382F = z;
    }

    public void setEnableCross(boolean z) {
        this.f48396T = z;
    }

    public void setGravity(int i) {
        this.f48413n = i;
    }

    public void setHorizontalInterval(float f) {
        this.f48406g = (int) C13984a.m25471a(getContext(), f);
        postInvalidate();
    }

    public void setIsTagViewClickable(boolean z) {
        this.f48378B = z;
    }

    public void setIsTagViewSelectable(boolean z) {
        this.f48379C = z;
    }

    public void setMaxLines(int i) {
        this.f48414o = i;
        postInvalidate();
    }

    public void setOnTagClickListener(TagView.AbstractC13983a aVar) {
        this.f48385I = aVar;
        m25497g();
    }

    public void setRippleAlpha(int i) {
        this.f48395S = i;
    }

    public void setRippleColor(int i) {
        this.f48394R = i;
    }

    public void setRippleDuration(int i) {
        this.f48393Q = i;
    }

    public void setSensitivity(float f) {
        this.f48409j = f;
    }

    public void setTagBackgroundColor(int i) {
        this.f48423x = i;
    }

    public void setTagBackgroundResource(@AbstractC0242p int i) {
        this.f48402ab = i;
    }

    public void setTagBdDistance(float f) {
        this.f48384H = C13984a.m25471a(getContext(), f);
    }

    public void setTagBorderColor(int i) {
        this.f48422w = i;
    }

    public void setTagBorderRadius(float f) {
        this.f48417r = f;
    }

    public void setTagBorderWidth(float f) {
        this.f48416q = f;
    }

    public void setTagHorizontalPadding(int i) {
        int h = m25495h();
        if (i < h) {
            i = h;
        }
        this.f48420u = i;
    }

    public void setTagMaxLength(int i) {
        if (i < 3) {
            i = 3;
        }
        this.f48415p = i;
    }

    public void setTagSupportLettersRTL(boolean z) {
        this.f48386J = z;
    }

    public void setTagTextColor(int i) {
        this.f48425z = i;
    }

    public void setTagTextDirection(int i) {
        this.f48419t = i;
    }

    public void setTagTextSize(float f) {
        this.f48418s = f;
    }

    public void setTagTypeface(Typeface typeface) {
        this.f48377A = typeface;
    }

    public void setTagVerticalPadding(int i) {
        int h = m25495h();
        if (i < h) {
            i = h;
        }
        this.f48421v = i;
    }

    public void setTagViewWidth(int i) {
        this.f48403b = i;
    }

    public void setTags(List<String> list) {
        this.f48380D = list;
        m25499f();
    }

    public void setTags(List<String> list, List<int[]> list2) {
        this.f48380D = list;
        this.f48405f = list2;
        m25499f();
    }

    public void setTags(String... strArr) {
        this.f48380D = Arrays.asList(strArr);
        m25499f();
    }

    public void setTagsEvaluation(List<String> list) {
        this.f48380D = list;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.f48400a);
        }
        this.f48405f = arrayList;
        m25499f();
    }

    public void setTheme(int i) {
        this.f48392P = i;
    }

    public void setVerticalInterval(float f) {
        this.f48404e = (int) C13984a.m25471a(getContext(), f);
        postInvalidate();
    }
}

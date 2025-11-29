package cn.bingoogolapple.bgabanner;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.AbstractC0842a;
import androidx.viewpager.widget.ViewPager;
import cn.bingoogolapple.bgabanner.BGAViewPager;
import cn.bingoogolapple.bgabanner.p276h.AbstractC3290c;
import cn.bingoogolapple.bgabanner.p276h.EnumC3299k;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.p385uc.crashsdk.export.LogType;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p006b.p028g.p038l.C1158w;

/* loaded from: classes.dex */
public class BGABanner extends RelativeLayout implements BGAViewPager.AbstractC3279a, ViewPager.AbstractC0835j {

    /* renamed from: a */
    private static final ImageView.ScaleType[] f13348a = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: A */
    private AbstractC3275d f13349A;

    /* renamed from: B */
    private AbstractC3273b f13350B;

    /* renamed from: C */
    private int f13351C;

    /* renamed from: D */
    private ViewPager.AbstractC0835j f13352D;

    /* renamed from: G */
    private RelativeLayout f13353G;

    /* renamed from: H */
    private boolean f13354H;

    /* renamed from: I */
    private TextView f13355I;

    /* renamed from: J */
    private int f13356J;

    /* renamed from: K */
    private int f13357K;

    /* renamed from: L */
    private Drawable f13358L;

    /* renamed from: M */
    private boolean f13359M;

    /* renamed from: N */
    private int f13360N;

    /* renamed from: O */
    private float f13361O;

    /* renamed from: P */
    private boolean f13362P;

    /* renamed from: Q */
    private View f13363Q;

    /* renamed from: R */
    private View f13364R;

    /* renamed from: S */
    private AbstractC3276e f13365S;

    /* renamed from: T */
    private boolean f13366T;

    /* renamed from: U */
    private AbstractView$OnClickListenerC3284d f13367U;

    /* renamed from: b */
    private BGAViewPager f13368b;

    /* renamed from: c */
    private List<View> f13369c;

    /* renamed from: d */
    private List<View> f13370d;

    /* renamed from: e */
    private List<String> f13371e;

    /* renamed from: f */
    private LinearLayout f13372f;

    /* renamed from: g */
    private TextView f13373g;

    /* renamed from: h */
    private boolean f13374h;

    /* renamed from: i */
    private int f13375i;

    /* renamed from: j */
    private int f13376j;

    /* renamed from: k */
    private int f13377k;

    /* renamed from: l */
    private int f13378l;

    /* renamed from: m */
    private int f13379m;

    /* renamed from: n */
    private int f13380n;

    /* renamed from: o */
    private int f13381o;

    /* renamed from: p */
    private int f13382p;

    /* renamed from: q */
    private int f13383q;

    /* renamed from: r */
    private Drawable f13384r;

    /* renamed from: s */
    private RunnableC3274c f13385s;

    /* renamed from: t */
    private int f13386t;

    /* renamed from: u */
    private float f13387u;

    /* renamed from: v */
    private EnumC3299k f13388v;

    /* renamed from: w */
    private ImageView f13389w;

    /* renamed from: x */
    private ImageView.ScaleType f13390x;

    /* renamed from: y */
    private int f13391y;

    /* renamed from: z */
    private List<? extends Object> f13392z;

    /* renamed from: cn.bingoogolapple.bgabanner.BGABanner$a */
    /* loaded from: classes.dex */
    public class C3272a extends AbstractView$OnClickListenerC3284d {
        C3272a() {
            BGABanner.this = r1;
        }

        @Override // cn.bingoogolapple.bgabanner.AbstractView$OnClickListenerC3284d
        /* renamed from: a */
        public void mo15668a(View view) {
            if (BGABanner.this.f13365S != null) {
                BGABanner.this.f13365S.mo6167a();
            }
        }
    }

    /* renamed from: cn.bingoogolapple.bgabanner.BGABanner$b */
    /* loaded from: classes.dex */
    public interface AbstractC3273b<V extends View, M> {
        /* renamed from: a */
        void m15686a(BGABanner bGABanner, V v, M m, int i);
    }

    /* renamed from: cn.bingoogolapple.bgabanner.BGABanner$c */
    /* loaded from: classes.dex */
    public static class RunnableC3274c implements Runnable {

        /* renamed from: a */
        private final WeakReference<BGABanner> f13394a;

        private RunnableC3274c(BGABanner bGABanner) {
            this.f13394a = new WeakReference<>(bGABanner);
        }

        /* synthetic */ RunnableC3274c(BGABanner bGABanner, C3272a c3272a) {
            this(bGABanner);
        }

        @Override // java.lang.Runnable
        public void run() {
            BGABanner bGABanner = this.f13394a.get();
            if (bGABanner != null) {
                bGABanner.m15713A();
                bGABanner.m15711C();
            }
        }
    }

    /* renamed from: cn.bingoogolapple.bgabanner.BGABanner$d */
    /* loaded from: classes.dex */
    public interface AbstractC3275d<V extends View, M> {
        /* renamed from: a */
        void m15685a(BGABanner bGABanner, V v, M m, int i);
    }

    /* renamed from: cn.bingoogolapple.bgabanner.BGABanner$e */
    /* loaded from: classes.dex */
    public interface AbstractC3276e {
        /* renamed from: a */
        void mo6167a();
    }

    /* renamed from: cn.bingoogolapple.bgabanner.BGABanner$f */
    /* loaded from: classes.dex */
    public class C3277f extends AbstractC0842a {

        /* renamed from: cn.bingoogolapple.bgabanner.BGABanner$f$a */
        /* loaded from: classes.dex */
        class C3278a extends AbstractView$OnClickListenerC3284d {
            C3278a() {
                C3277f.this = r1;
            }

            @Override // cn.bingoogolapple.bgabanner.AbstractView$OnClickListenerC3284d
            /* renamed from: a */
            public void mo15668a(View view) {
                AbstractC3275d abstractC3275d;
                BGABanner bGABanner;
                Object obj;
                int currentItem = BGABanner.this.f13368b.getCurrentItem() % BGABanner.this.f13370d.size();
                if (C3281b.m15675i(currentItem, BGABanner.this.f13392z)) {
                    abstractC3275d = BGABanner.this.f13349A;
                    bGABanner = BGABanner.this;
                    obj = bGABanner.f13392z.get(currentItem);
                } else if (!C3281b.m15677g(BGABanner.this.f13392z, new Collection[0])) {
                    return;
                } else {
                    abstractC3275d = BGABanner.this.f13349A;
                    bGABanner = BGABanner.this;
                    obj = null;
                }
                abstractC3275d.m15685a(bGABanner, view, obj, currentItem);
            }
        }

        private C3277f() {
            BGABanner.this = r1;
        }

        /* synthetic */ C3277f(BGABanner bGABanner, C3272a c3272a) {
            this();
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: b */
        public void mo4975b(ViewGroup viewGroup, int i, Object obj) {
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: e */
        public int mo4974e() {
            if (BGABanner.this.f13370d == null) {
                return 0;
            }
            return BGABanner.this.f13374h ? SubsamplingScaleImageView.TILE_SIZE_AUTO : BGABanner.this.f13370d.size();
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: f */
        public int mo4973f(Object obj) {
            return -2;
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: j */
        public Object mo4972j(ViewGroup viewGroup, int i) {
            if (C3281b.m15677g(BGABanner.this.f13370d, new Collection[0])) {
                return null;
            }
            int size = i % BGABanner.this.f13370d.size();
            View view = (View) (BGABanner.this.f13369c == null ? BGABanner.this.f13370d.get(size) : BGABanner.this.f13369c.get(i % BGABanner.this.f13369c.size()));
            if (BGABanner.this.f13349A != null) {
                view.setOnClickListener(new C3278a());
            }
            if (BGABanner.this.f13350B != null) {
                if (C3281b.m15675i(size, BGABanner.this.f13392z)) {
                    AbstractC3273b abstractC3273b = BGABanner.this.f13350B;
                    BGABanner bGABanner = BGABanner.this;
                    abstractC3273b.m15686a(bGABanner, view, bGABanner.f13392z.get(size), size);
                } else if (C3281b.m15677g(BGABanner.this.f13392z, new Collection[0])) {
                    BGABanner.this.f13350B.m15686a(BGABanner.this, view, null, size);
                }
            }
            ViewParent parent = view.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(view);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.AbstractC0842a
        /* renamed from: k */
        public boolean mo4971k(View view, Object obj) {
            return view == obj;
        }
    }

    public BGABanner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BGABanner(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13374h = true;
        this.f13375i = 3000;
        this.f13376j = 800;
        this.f13377k = 81;
        this.f13382p = -1;
        this.f13383q = C3285e.f13404a;
        this.f13390x = ImageView.ScaleType.CENTER_CROP;
        this.f13391y = -1;
        this.f13351C = 2;
        this.f13354H = false;
        this.f13356J = -1;
        this.f13362P = true;
        this.f13366T = true;
        this.f13367U = new C3272a();
        m15697q(context);
        m15698p(context, attributeSet);
        m15695s(context);
    }

    /* renamed from: C */
    public void m15711C() {
        BGAViewPager bGAViewPager = this.f13368b;
        if (bGAViewPager != null) {
            bGAViewPager.setCurrentItem(bGAViewPager.getCurrentItem() + 1);
        }
    }

    /* renamed from: D */
    private void m15710D(int i) {
        boolean z;
        boolean z2;
        if (this.f13373g != null) {
            List<String> list = this.f13371e;
            if (list == null || list.size() < 1 || i >= this.f13371e.size()) {
                this.f13373g.setVisibility(8);
            } else {
                this.f13373g.setVisibility(0);
                this.f13373g.setText(this.f13371e.get(i));
            }
        }
        if (this.f13372f != null) {
            List<View> list2 = this.f13370d;
            if (list2 == null || list2.size() <= 0 || i >= this.f13370d.size() || (!(z2 = this.f13359M) && (z2 || this.f13370d.size() <= 1))) {
                this.f13372f.setVisibility(8);
            } else {
                this.f13372f.setVisibility(0);
                int i2 = 0;
                while (i2 < this.f13372f.getChildCount()) {
                    this.f13372f.getChildAt(i2).setSelected(i2 == i);
                    this.f13372f.getChildAt(i2).requestLayout();
                    i2++;
                }
            }
        }
        if (this.f13355I != null) {
            List<View> list3 = this.f13370d;
            if (list3 == null || list3.size() <= 0 || i >= this.f13370d.size() || (!(z = this.f13359M) && (z || this.f13370d.size() <= 1))) {
                this.f13355I.setVisibility(8);
                return;
            }
            this.f13355I.setVisibility(0);
            TextView textView = this.f13355I;
            textView.setText((i + 1) + "/" + this.f13370d.size());
        }
    }

    /* renamed from: n */
    private void m15700n(int i, float f) {
        View view;
        View view2;
        if (this.f13364R == null && this.f13363Q == null) {
            return;
        }
        if (getItemCount() < 2) {
            View view3 = this.f13364R;
            if (view3 != null) {
                view3.setVisibility(0);
                View view4 = this.f13363Q;
                if (view4 == null) {
                    return;
                }
                view4.setVisibility(8);
                return;
            }
            View view5 = this.f13363Q;
            if (view5 != null) {
                view5.setVisibility(0);
                return;
            }
        }
        if (i == getItemCount() - 2) {
            View view6 = this.f13364R;
            if (view6 != null) {
                C1158w.m22568q0(view6, f);
            }
            View view7 = this.f13363Q;
            if (view7 != null) {
                C1158w.m22568q0(view7, 1.0f - f);
            }
            if (f > 0.5f) {
                View view8 = this.f13364R;
                if (view8 != null) {
                    view8.setVisibility(0);
                }
                view = this.f13363Q;
                if (view == null) {
                    return;
                }
                view.setVisibility(8);
            }
            View view9 = this.f13364R;
            if (view9 != null) {
                view9.setVisibility(8);
            }
            view2 = this.f13363Q;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(0);
            return;
        }
        if (i == getItemCount() - 1) {
            View view10 = this.f13364R;
            if (view10 != null) {
                C1158w.m22568q0(view10, 1.0f - f);
            }
            View view11 = this.f13363Q;
            if (view11 != null) {
                C1158w.m22568q0(view11, f);
            }
            if (f >= 0.5f) {
                View view12 = this.f13364R;
                if (view12 != null) {
                    view12.setVisibility(8);
                }
                view2 = this.f13363Q;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(0);
                return;
            }
            View view13 = this.f13364R;
            if (view13 != null) {
                view13.setVisibility(0);
            }
            view = this.f13363Q;
            if (view == null) {
                return;
            }
        } else {
            View view14 = this.f13363Q;
            if (view14 != null) {
                view14.setVisibility(0);
                C1158w.m22568q0(this.f13363Q, 1.0f);
            }
            view = this.f13364R;
            if (view == null) {
                return;
            }
        }
        view.setVisibility(8);
    }

    /* renamed from: o */
    private void m15699o(int i, TypedArray typedArray) {
        int i2;
        if (i == C3287g.f13422q) {
            this.f13383q = typedArray.getResourceId(i, C3285e.f13404a);
        } else if (i == C3287g.f13420o) {
            this.f13384r = typedArray.getDrawable(i);
        } else if (i == C3287g.f13423r) {
            this.f13378l = typedArray.getDimensionPixelSize(i, this.f13378l);
        } else if (i == C3287g.f13421p) {
            this.f13380n = typedArray.getDimensionPixelSize(i, this.f13380n);
        } else if (i == C3287g.f13424s) {
            this.f13379m = typedArray.getDimensionPixelSize(i, this.f13379m);
        } else if (i == C3287g.f13410e) {
            this.f13377k = typedArray.getInt(i, this.f13377k);
        } else if (i == C3287g.f13418m) {
            this.f13374h = typedArray.getBoolean(i, this.f13374h);
        } else if (i == C3287g.f13419n) {
            this.f13375i = typedArray.getInteger(i, this.f13375i);
        } else if (i == C3287g.f13416k) {
            this.f13376j = typedArray.getInteger(i, this.f13376j);
        } else if (i == C3287g.f13427v) {
            this.f13388v = EnumC3299k.values()[typedArray.getInt(i, EnumC3299k.Accordion.ordinal())];
        } else if (i == C3287g.f13425t) {
            this.f13382p = typedArray.getColor(i, this.f13382p);
        } else if (i == C3287g.f13426u) {
            this.f13381o = typedArray.getDimensionPixelSize(i, this.f13381o);
        } else if (i == C3287g.f13417l) {
            this.f13391y = typedArray.getResourceId(i, this.f13391y);
        } else if (i == C3287g.f13412g) {
            this.f13354H = typedArray.getBoolean(i, this.f13354H);
        } else if (i == C3287g.f13414i) {
            this.f13356J = typedArray.getColor(i, this.f13356J);
        } else if (i == C3287g.f13415j) {
            this.f13357K = typedArray.getDimensionPixelSize(i, this.f13357K);
        } else if (i == C3287g.f13413h) {
            this.f13358L = typedArray.getDrawable(i);
        } else if (i == C3287g.f13411f) {
            this.f13359M = typedArray.getBoolean(i, this.f13359M);
        } else if (i == C3287g.f13409d) {
            this.f13360N = typedArray.getDimensionPixelSize(i, this.f13360N);
        } else if (i == C3287g.f13408c) {
            this.f13361O = typedArray.getFloat(i, this.f13361O);
        } else if (i != C3287g.f13407b || (i2 = typedArray.getInt(i, -1)) < 0) {
        } else {
            ImageView.ScaleType[] scaleTypeArr = f13348a;
            if (i2 >= scaleTypeArr.length) {
                return;
            }
            this.f13390x = scaleTypeArr[i2];
        }
    }

    /* renamed from: p */
    private void m15698p(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3287g.f13406a);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            m15699o(obtainStyledAttributes.getIndex(i), obtainStyledAttributes);
        }
        obtainStyledAttributes.recycle();
    }

    /* renamed from: q */
    private void m15697q(Context context) {
        this.f13385s = new RunnableC3274c(this, null);
        this.f13378l = C3281b.m15682b(context, 3.0f);
        this.f13379m = C3281b.m15682b(context, 6.0f);
        this.f13380n = C3281b.m15682b(context, 10.0f);
        this.f13381o = C3281b.m15673k(context, 10.0f);
        this.f13384r = new ColorDrawable(Color.parseColor("#44aaaaaa"));
        this.f13388v = EnumC3299k.Default;
        this.f13357K = C3281b.m15673k(context, 10.0f);
        this.f13360N = 0;
        this.f13361O = 0.0f;
    }

    /* renamed from: r */
    private void m15696r() {
        LinearLayout linearLayout = this.f13372f;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            boolean z = this.f13359M;
            if (z || (!z && this.f13370d.size() > 1)) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int i = this.f13378l;
                layoutParams.setMargins(i, 0, i, 0);
                for (int i2 = 0; i2 < this.f13370d.size(); i2++) {
                    ImageView imageView = new ImageView(getContext());
                    imageView.setLayoutParams(layoutParams);
                    imageView.setImageResource(this.f13383q);
                    this.f13372f.addView(imageView);
                }
            }
        }
        if (this.f13355I != null) {
            boolean z2 = this.f13359M;
            if (z2 || (!z2 && this.f13370d.size() > 1)) {
                this.f13355I.setVisibility(0);
            } else {
                this.f13355I.setVisibility(4);
            }
        }
    }

    /* renamed from: s */
    private void m15695s(Context context) {
        RelativeLayout relativeLayout;
        View view;
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        this.f13353G = relativeLayout2;
        int i = Build.VERSION.SDK_INT;
        Drawable drawable = this.f13384r;
        if (i >= 16) {
            relativeLayout2.setBackground(drawable);
        } else {
            relativeLayout2.setBackgroundDrawable(drawable);
        }
        RelativeLayout relativeLayout3 = this.f13353G;
        int i2 = this.f13380n;
        int i3 = this.f13379m;
        relativeLayout3.setPadding(i2, i3, i2, i3);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule((this.f13377k & 112) == 48 ? 10 : 12);
        addView(this.f13353G, layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(15);
        if (this.f13354H) {
            TextView textView = new TextView(context);
            this.f13355I = textView;
            textView.setId(C3286f.f13405a);
            this.f13355I.setGravity(16);
            this.f13355I.setSingleLine(true);
            this.f13355I.setEllipsize(TextUtils.TruncateAt.END);
            this.f13355I.setTextColor(this.f13356J);
            this.f13355I.setTextSize(0, this.f13357K);
            this.f13355I.setVisibility(4);
            Drawable drawable2 = this.f13358L;
            if (drawable2 != null) {
                if (i >= 16) {
                    this.f13355I.setBackground(drawable2);
                } else {
                    this.f13355I.setBackgroundDrawable(drawable2);
                }
            }
            relativeLayout = this.f13353G;
            view = this.f13355I;
        } else {
            LinearLayout linearLayout = new LinearLayout(context);
            this.f13372f = linearLayout;
            linearLayout.setId(C3286f.f13405a);
            this.f13372f.setOrientation(0);
            this.f13372f.setGravity(16);
            relativeLayout = this.f13353G;
            view = this.f13372f;
        }
        relativeLayout.addView(view, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(15);
        TextView textView2 = new TextView(context);
        this.f13373g = textView2;
        textView2.setGravity(16);
        this.f13373g.setSingleLine(true);
        this.f13373g.setEllipsize(TextUtils.TruncateAt.END);
        this.f13373g.setTextColor(this.f13382p);
        this.f13373g.setTextSize(0, this.f13381o);
        this.f13353G.addView(this.f13373g, layoutParams3);
        int i4 = this.f13377k & 7;
        if (i4 == 3) {
            layoutParams2.addRule(9);
            layoutParams3.addRule(1, C3286f.f13405a);
            this.f13373g.setGravity(21);
        } else {
            layoutParams2.addRule(i4 == 5 ? 11 : 14);
            layoutParams3.addRule(0, C3286f.f13405a);
        }
        m15687z();
    }

    /* renamed from: t */
    private void m15693t() {
        BGAViewPager bGAViewPager = this.f13368b;
        if (bGAViewPager != null && equals(bGAViewPager.getParent())) {
            removeView(this.f13368b);
            this.f13368b = null;
        }
        BGAViewPager bGAViewPager2 = new BGAViewPager(getContext());
        this.f13368b = bGAViewPager2;
        bGAViewPager2.setOffscreenPageLimit(1);
        this.f13368b.setAdapter(new C3277f(this, null));
        this.f13368b.addOnPageChangeListener(this);
        this.f13368b.setOverScrollMode(this.f13351C);
        this.f13368b.setAllowUserScrollable(this.f13362P);
        this.f13368b.setPageTransformer(true, AbstractC3290c.m15667b(this.f13388v));
        setPageChangeDuration(this.f13376j);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, this.f13360N);
        addView(this.f13368b, 0, layoutParams);
        if (!this.f13374h || C3281b.m15677g(this.f13370d, new Collection[0])) {
            m15710D(0);
            return;
        }
        this.f13368b.setAutoPlayDelegate(this);
        this.f13368b.setCurrentItem(1073741823 - (1073741823 % this.f13370d.size()));
        m15713A();
    }

    /* renamed from: u */
    private void m15692u() {
        m15712B();
        if (!this.f13366T && this.f13374h && this.f13368b != null && getItemCount() > 0 && this.f13387u != 0.0f) {
            BGAViewPager bGAViewPager = this.f13368b;
            bGAViewPager.setCurrentItem(bGAViewPager.getCurrentItem() - 1);
            BGAViewPager bGAViewPager2 = this.f13368b;
            bGAViewPager2.setCurrentItem(bGAViewPager2.getCurrentItem() + 1);
        }
        this.f13366T = false;
    }

    /* renamed from: A */
    public void m15713A() {
        m15712B();
        if (this.f13374h) {
            postDelayed(this.f13385s, this.f13375i);
        }
    }

    /* renamed from: B */
    public void m15712B() {
        RunnableC3274c runnableC3274c = this.f13385s;
        if (runnableC3274c != null) {
            removeCallbacks(runnableC3274c);
        }
    }

    @Override // cn.bingoogolapple.bgabanner.BGAViewPager.AbstractC3279a
    /* renamed from: a */
    public void mo15684a(float f) {
        BGAViewPager bGAViewPager;
        int i;
        BGAViewPager bGAViewPager2 = this.f13368b;
        if (bGAViewPager2 != null) {
            if (this.f13386t >= bGAViewPager2.getCurrentItem() ? this.f13386t != this.f13368b.getCurrentItem() || (f >= -400.0f && (this.f13387u <= 0.3f || f >= 400.0f)) : f > 400.0f || (this.f13387u < 0.7f && f > -400.0f)) {
                bGAViewPager = this.f13368b;
                i = this.f13386t;
            } else {
                bGAViewPager = this.f13368b;
                i = this.f13386t + 1;
            }
            bGAViewPager.setBannerCurrentItemInternal(i, true);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: b */
    public void mo5002b(int i, float f, int i2) {
        if (C3281b.m15677g(this.f13370d, new Collection[0])) {
            return;
        }
        m15700n(i % this.f13370d.size(), f);
        this.f13386t = i;
        this.f13387u = f;
        if (this.f13373g != null) {
            if (C3281b.m15676h(this.f13371e, new Collection[0])) {
                this.f13373g.setVisibility(0);
                int size = i % this.f13371e.size();
                int size2 = (i + 1) % this.f13371e.size();
                if (size2 < this.f13371e.size() && size < this.f13371e.size()) {
                    if (f > 0.5d) {
                        this.f13373g.setText(this.f13371e.get(size2));
                        C1158w.m22568q0(this.f13373g, f);
                    } else {
                        C1158w.m22568q0(this.f13373g, 1.0f - f);
                        this.f13373g.setText(this.f13371e.get(size));
                    }
                }
            } else {
                this.f13373g.setVisibility(8);
            }
        }
        ViewPager.AbstractC0835j abstractC0835j = this.f13352D;
        if (abstractC0835j == null) {
            return;
        }
        abstractC0835j.mo5002b(i % this.f13370d.size(), f, i2);
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: c */
    public void mo5001c(int i) {
        ViewPager.AbstractC0835j abstractC0835j = this.f13352D;
        if (abstractC0835j != null) {
            abstractC0835j.mo5001c(i);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.AbstractC0835j
    /* renamed from: d */
    public void mo5000d(int i) {
        if (C3281b.m15677g(this.f13370d, new Collection[0])) {
            return;
        }
        int size = i % this.f13370d.size();
        m15710D(size);
        ViewPager.AbstractC0835j abstractC0835j = this.f13352D;
        if (abstractC0835j == null) {
            return;
        }
        abstractC0835j.mo5000d(size);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f13374h) {
            int action = motionEvent.getAction();
            if (action == 0) {
                m15712B();
            } else if (action == 1 || action == 3) {
                m15713A();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getCurrentItem() {
        if (this.f13368b == null || C3281b.m15677g(this.f13370d, new Collection[0])) {
            return -1;
        }
        return this.f13368b.getCurrentItem() % this.f13370d.size();
    }

    public int getItemCount() {
        List<View> list = this.f13370d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<String> getTips() {
        return this.f13371e;
    }

    public BGAViewPager getViewPager() {
        return this.f13368b;
    }

    public List<? extends View> getViews() {
        return this.f13370d;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        m15713A();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m15692u();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.f13361O > 0.0f) {
            i2 = View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) / this.f13361O), 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            m15713A();
        } else if (i != 4 && i != 8) {
        } else {
            m15692u();
        }
    }

    public void setAdapter(AbstractC3273b abstractC3273b) {
        this.f13350B = abstractC3273b;
    }

    public void setAllowUserScrollable(boolean z) {
        this.f13362P = z;
        BGAViewPager bGAViewPager = this.f13368b;
        if (bGAViewPager != null) {
            bGAViewPager.setAllowUserScrollable(z);
        }
    }

    public void setAspectRatio(float f) {
        this.f13361O = f;
        requestLayout();
    }

    public void setAutoPlayAble(boolean z) {
        this.f13374h = z;
        m15712B();
        BGAViewPager bGAViewPager = this.f13368b;
        if (bGAViewPager == null || bGAViewPager.getAdapter() == null) {
            return;
        }
        this.f13368b.getAdapter().m23881l();
    }

    public void setAutoPlayInterval(int i) {
        this.f13375i = i;
    }

    public void setCurrentItem(int i) {
        if (this.f13368b == null || this.f13370d == null) {
            return;
        }
        if (i > getItemCount() - 1) {
            return;
        }
        if (!this.f13374h) {
            this.f13368b.setCurrentItem(i, false);
            return;
        }
        int currentItem = this.f13368b.getCurrentItem();
        int size = i - (currentItem % this.f13370d.size());
        if (size < 0) {
            for (int i2 = -1; i2 >= size; i2--) {
                this.f13368b.setCurrentItem(currentItem + i2, false);
            }
        } else if (size > 0) {
            for (int i3 = 1; i3 <= size; i3++) {
                this.f13368b.setCurrentItem(currentItem + i3, false);
            }
        }
        m15713A();
    }

    public void setData(List<View> list) {
        m15689x(list, null, null);
    }

    public void setDelegate(AbstractC3275d abstractC3275d) {
        this.f13349A = abstractC3275d;
    }

    public void setIndicatorTopBottomMarginDp(int i) {
        setIndicatorTopBottomMarginPx(C3281b.m15682b(getContext(), i));
    }

    public void setIndicatorTopBottomMarginPx(int i) {
        this.f13379m = i;
        RelativeLayout relativeLayout = this.f13353G;
        int i2 = this.f13380n;
        relativeLayout.setPadding(i2, i, i2, i);
    }

    public void setIndicatorTopBottomMarginRes(int i) {
        setIndicatorTopBottomMarginPx(getResources().getDimensionPixelOffset(i));
    }

    public void setIndicatorVisibility(boolean z) {
        this.f13353G.setVisibility(z ? 0 : 8);
    }

    /* renamed from: setIsNeedShowIndicatorOnOnlyOnePage */
    public void m15694x676087a(boolean z) {
        this.f13359M = z;
    }

    public void setOnPageChangeListener(ViewPager.AbstractC0835j abstractC0835j) {
        this.f13352D = abstractC0835j;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        this.f13351C = i;
        BGAViewPager bGAViewPager = this.f13368b;
        if (bGAViewPager != null) {
            bGAViewPager.setOverScrollMode(i);
        }
    }

    public void setPageChangeDuration(int i) {
        if (i < 0 || i > 2000) {
            return;
        }
        this.f13376j = i;
        BGAViewPager bGAViewPager = this.f13368b;
        if (bGAViewPager == null) {
            return;
        }
        bGAViewPager.setPageChangeDuration(i);
    }

    public void setPageTransformer(ViewPager.AbstractC0836k abstractC0836k) {
        BGAViewPager bGAViewPager;
        if (abstractC0836k == null || (bGAViewPager = this.f13368b) == null) {
            return;
        }
        bGAViewPager.setPageTransformer(true, abstractC0836k);
    }

    public void setTransitionEffect(EnumC3299k enumC3299k) {
        this.f13388v = enumC3299k;
        if (this.f13368b != null) {
            m15693t();
            List<View> list = this.f13369c;
            if (list == null) {
                list = this.f13370d;
            }
            C3281b.m15674j(list);
        }
    }

    /* renamed from: v */
    public void m15691v() {
        ImageView imageView = this.f13389w;
        if (imageView == null || !equals(imageView.getParent())) {
            return;
        }
        removeView(this.f13389w);
        this.f13389w = null;
    }

    /* renamed from: w */
    public void m15690w(C3283c c3283c, ImageView.ScaleType scaleType, int... iArr) {
        if (c3283c == null) {
            c3283c = new C3283c(720, LogType.UNEXP_ANR, 320.0f, 640.0f);
        }
        if (scaleType != null) {
            this.f13390x = scaleType;
        }
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            arrayList.add(C3281b.m15680d(getContext(), i, c3283c, this.f13390x));
        }
        setData(arrayList);
    }

    /* renamed from: x */
    public void m15689x(List<View> list, List<? extends Object> list2, List<String> list3) {
        if (C3281b.m15677g(list, new Collection[0])) {
            this.f13374h = false;
            list = new ArrayList<>();
            list2 = new ArrayList<>();
            list3 = new ArrayList<>();
        }
        if (this.f13374h && list.size() < 3 && this.f13369c == null) {
            this.f13374h = false;
        }
        this.f13392z = list2;
        this.f13370d = list;
        this.f13371e = list3;
        m15696r();
        m15693t();
        m15691v();
        m15700n(0, 0.0f);
    }

    /* renamed from: y */
    public void m15688y(int i, int i2, AbstractC3276e abstractC3276e) {
        if (abstractC3276e != null) {
            this.f13365S = abstractC3276e;
            if (i != 0) {
                View findViewById = ((Activity) getContext()).findViewById(i);
                this.f13364R = findViewById;
                findViewById.setOnClickListener(this.f13367U);
            }
            if (i2 != 0) {
                View findViewById2 = ((Activity) getContext()).findViewById(i2);
                this.f13363Q = findViewById2;
                findViewById2.setOnClickListener(this.f13367U);
            }
        }
        m15700n(0, 0.0f);
    }

    /* renamed from: z */
    public void m15687z() {
        if (this.f13389w != null || this.f13391y == -1) {
            return;
        }
        this.f13389w = C3281b.m15680d(getContext(), this.f13391y, new C3283c(720, 360, 640.0f, 320.0f), this.f13390x);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, this.f13360N);
        addView(this.f13389w, layoutParams);
    }
}

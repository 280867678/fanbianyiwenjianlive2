package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.z0;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.List;

/* loaded from: classes2.dex */
public class CustomTabLayout extends FrameLayout {
    private int A0;
    private int B0;
    private f C0;
    private LinearLayout o0;
    private FrameLayout p0;
    private ImageView q0;
    private ViewPager r0;
    private List<g> s0;
    private Context t0;
    private int u0;
    private int v0;
    private int w0;
    private int x0;
    private int y0;
    private int z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            CustomTabLayout.this.o0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        final /* synthetic */ int o0;
        final /* synthetic */ TextView p0;

        b(int i, TextView textView) {
            this.o0 = i;
            this.p0 = textView;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.o0 == 0) {
                int left = this.p0.getLeft() + (CustomTabLayout.this.w0 / 2);
                int bottom = this.p0.getBottom();
                int width = this.p0.getWidth() - CustomTabLayout.this.w0;
                if (CustomTabLayout.this.y0 == 0) {
                    CustomTabLayout.this.a(bottom, left, width);
                    return;
                }
                CustomTabLayout customTabLayout = CustomTabLayout.this;
                customTabLayout.a(bottom, left, customTabLayout.y0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c implements View.OnClickListener {
        final /* synthetic */ int o0;

        c(int i) {
            this.o0 = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CustomTabLayout.this.C0 != null) {
                CustomTabLayout.this.C0.a(this.o0);
            }
        }
    }

    /* loaded from: classes2.dex */
    class d implements ViewPager.h {
        d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageScrolled(int i, float f, int i2) {
            CustomTabLayout.this.a(i, f);
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void onPageSelected(int i) {
            CustomTabLayout.this.c(i);
        }
    }

    /* loaded from: classes2.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private ViewPager f9018a;

        /* renamed from: b  reason: collision with root package name */
        private List<g> f9019b;

        /* renamed from: c  reason: collision with root package name */
        private f f9020c;

        public e(ViewPager viewPager, List<g> list, f fVar) {
            this.f9018a = viewPager;
            this.f9019b = list;
            this.f9020c = fVar;
        }

        public f a() {
            return this.f9020c;
        }

        public List<g> b() {
            return this.f9019b;
        }

        public ViewPager c() {
            return this.f9018a;
        }

        public e a(f fVar) {
            this.f9020c = fVar;
            return this;
        }

        public e a(ViewPager viewPager) {
            this.f9018a = viewPager;
            return this;
        }

        public e a(List<g> list) {
            this.f9019b = list;
            return this;
        }

        public e() {
        }
    }

    /* loaded from: classes2.dex */
    public interface f {
        void a(int i);
    }

    /* loaded from: classes2.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        private String f9021a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f9022b;

        public g(String str, boolean z) {
            this.f9021a = str;
            this.f9022b = z;
        }

        public boolean b() {
            return this.f9022b;
        }

        public String a() {
            return this.f9021a;
        }

        public void a(String str) {
            this.f9021a = str;
        }

        public g(String str) {
            this.f9021a = str;
        }

        public void a(boolean z) {
            this.f9022b = z;
        }
    }

    public CustomTabLayout(Context context) {
        this(context, null);
    }

    public CustomTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void b(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.p0.getLayoutParams();
        layoutParams.bottomMargin = i;
        this.p0.setLayoutParams(layoutParams);
    }

    public void c(int i) {
        for (int i2 = 0; i2 < this.o0.getChildCount(); i2++) {
            TextView textView = (TextView) ((FrameLayout) this.o0.getChildAt(i2)).getChildAt(1);
            if (i2 == i) {
                textView.setTextSize(0, this.v0);
                textView.setTextColor(this.A0);
                textView.getPaint().setFakeBoldText(true);
            } else {
                textView.setTextSize(0, this.u0);
                textView.setTextColor(this.z0);
                textView.getPaint().setFakeBoldText(false);
            }
        }
    }

    public CustomTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.u0 = z0.d(16.0f);
        this.v0 = z0.d(20.0f);
        this.w0 = 0;
        this.x0 = R.drawable.shape_tab_blue_red_r4;
        this.y0 = 0;
        this.z0 = getResources().getColor(R.color.color_text_warm_grey);
        this.A0 = getResources().getColor(R.color.white);
        this.B0 = 30;
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        this.t0 = context;
        a(attributeSet);
        a(context);
    }

    private void a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = this.t0.obtainStyledAttributes(attributeSet, com.niming.weipa.R.styleable.CustomTabLayout);
        this.u0 = obtainStyledAttributes.getDimensionPixelSize(0, this.u0);
        this.v0 = obtainStyledAttributes.getDimensionPixelSize(2, this.u0);
        this.w0 = obtainStyledAttributes.getDimensionPixelSize(1, this.w0);
        this.x0 = obtainStyledAttributes.getResourceId(3, this.x0);
        this.y0 = obtainStyledAttributes.getDimensionPixelSize(6, this.y0);
        this.z0 = obtainStyledAttributes.getColor(5, getResources().getColor(R.color.color_text_warm_grey));
        this.A0 = obtainStyledAttributes.getColor(4, getResources().getColor(R.color.color_text_warm_grey));
        obtainStyledAttributes.recycle();
    }

    private void a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.view_custom_tab_layout, this);
        this.p0 = (FrameLayout) inflate.findViewById(R.id.flSlidingContainer);
        this.o0 = (LinearLayout) inflate.findViewById(R.id.rgContainer);
        this.q0 = (ImageView) inflate.findViewById(R.id.ivSlidingItem);
        this.q0.setImageResource(this.x0);
        this.o0.getViewTreeObserver().addOnGlobalLayoutListener(new a());
    }

    private void a() {
        this.o0.removeAllViews();
        for (int i = 0; i < this.s0.size(); i++) {
            this.o0.addView(a(this.s0.get(i), i));
        }
    }

    private View a(g gVar, int i) {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.t0).inflate(R.layout.view_custom_tab_item, (ViewGroup) null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.weight = 1.0f;
        layoutParams.width = 0;
        Log.d("CustomTabLayout", "rgContainer.getWidth() = " + this.o0.getWidth());
        layoutParams.gravity = 17;
        frameLayout.setLayoutParams(layoutParams);
        TextView textView = (TextView) frameLayout.getChildAt(1);
        textView.setText(gVar.a());
        textView.setTextColor(gVar.f9022b ? this.A0 : this.z0);
        textView.setWidth(a(textView.getPaint(), Math.max(this.v0, this.u0), gVar.a()));
        textView.setTextSize(0, gVar.f9022b ? this.v0 : this.u0);
        textView.post(new b(i, textView));
        frameLayout.setOnClickListener(new c(i));
        return frameLayout;
    }

    private int a(Paint paint, int i, String str) {
        paint.setTextSize(i);
        return ((int) (paint.measureText(str) + 0.5f)) + this.w0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, int i3) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.p0.getLayoutParams();
        layoutParams.leftMargin = i2;
        layoutParams.bottomMargin = (this.o0.getHeight() - i) - z0.a(2.0f);
        this.p0.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.q0.getLayoutParams();
        layoutParams2.width = i3;
        this.q0.setLayoutParams(layoutParams2);
        Log.d("CustomTabLayout", "ivSlidingItem width = " + i3);
    }

    public TextView a(int i) {
        FrameLayout frameLayout = (FrameLayout) this.o0.getChildAt(i);
        if (frameLayout == null) {
            return null;
        }
        return (TextView) frameLayout.getChildAt(1);
    }

    public void a(String str, int i) {
        for (g gVar : this.s0) {
            gVar.a(false);
        }
        g gVar2 = this.s0.get(i);
        gVar2.a(str);
        gVar2.a(true);
        a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, float f2) {
        int width = getWidth() / this.s0.size();
        this.p0.scrollTo(-((i * width) + ((int) (width * f2))), 0);
    }

    public void a(g gVar) {
        for (int i = 0; i < this.s0.size(); i++) {
            g gVar2 = this.s0.get(i);
            if (gVar == gVar2) {
                gVar2.a(true);
                ((FrameLayout) this.o0.getChildAt(i)).getChildAt(0).setVisibility(0);
            } else {
                gVar2.a(false);
                ((FrameLayout) this.o0.getChildAt(i)).getChildAt(0).setVisibility(4);
            }
        }
    }

    public void a(e eVar) {
        this.s0 = eVar.b();
        this.r0 = eVar.c();
        this.C0 = eVar.a();
        a();
        ViewPager viewPager = this.r0;
        if (viewPager != null) {
            viewPager.a(new d());
        }
    }
}

package com.niming.weipa.p274ui.profile.widget;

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
import com.blankj.utilcode.util.SizeUtils;
import com.lili.dwalulu.R;
import com.niming.weipa.C4800R;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.widget.CustomTabLayout */
/* loaded from: classes2.dex */
public class CustomTabLayout extends FrameLayout {

    /* renamed from: a */
    private LinearLayout f28390a;

    /* renamed from: b */
    private FrameLayout f28391b;

    /* renamed from: c */
    private ImageView f28392c;

    /* renamed from: d */
    private ViewPager f28393d;

    /* renamed from: e */
    private List<C5277c> f28394e;

    /* renamed from: f */
    private Context f28395f;

    /* renamed from: g */
    private int f28396g;

    /* renamed from: h */
    private int f28397h;

    /* renamed from: i */
    private int f28398i;

    /* renamed from: j */
    private int f28399j;

    /* renamed from: k */
    private int f28400k;

    /* renamed from: l */
    private int f28401l;

    /* renamed from: m */
    private int f28402m;

    /* renamed from: n */
    private int f28403n;

    /* renamed from: o */
    private AbstractC5276b f28404o;

    /* renamed from: com.niming.weipa.ui.profile.widget.CustomTabLayout$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5276b {
        /* renamed from: a */
        void m7176a(int i);
    }

    public CustomTabLayout(Context context) {
        this(context, null);
    }

    public CustomTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28396g = SizeUtils.m26791c(16.0f);
        this.f28397h = SizeUtils.m26791c(20.0f);
        this.f28398i = 0;
        this.f28399j = R.drawable.shape_tab_blue_red_r4;
        this.f28400k = 0;
        this.f28401l = getResources().getColor(R.color.color_text_warm_grey);
        this.f28402m = getResources().getColor(R.color.white);
        this.f28403n = 30;
        m7197a(context, attributeSet);
    }

    /* renamed from: a */
    private void m7197a(Context context, AttributeSet attributeSet) {
        this.f28395f = context;
        m7195a(attributeSet);
        m7198a(context);
    }

    /* renamed from: a */
    private void m7195a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = this.f28395f.obtainStyledAttributes(attributeSet, C4800R.styleable.CustomTabLayout);
        this.f28396g = obtainStyledAttributes.getDimensionPixelSize(0, this.f28396g);
        this.f28397h = obtainStyledAttributes.getDimensionPixelSize(2, this.f28396g);
        this.f28398i = obtainStyledAttributes.getDimensionPixelSize(1, this.f28398i);
        this.f28399j = obtainStyledAttributes.getResourceId(3, this.f28399j);
        this.f28400k = obtainStyledAttributes.getDimensionPixelSize(6, this.f28400k);
        this.f28401l = obtainStyledAttributes.getColor(5, getResources().getColor(R.color.color_text_warm_grey));
        this.f28402m = obtainStyledAttributes.getColor(4, getResources().getColor(R.color.color_text_warm_grey));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m7198a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.view_custom_tab_layout, this);
        this.f28391b = (FrameLayout) inflate.findViewById(R.id.flSlidingContainer);
        this.f28390a = (LinearLayout) inflate.findViewById(R.id.rgContainer);
        this.f28392c = (ImageView) inflate.findViewById(R.id.ivSlidingItem);
        this.f28392c.setImageResource(this.f28399j);
        this.f28390a.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.niming.weipa.ui.profile.widget.CustomTabLayout.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                CustomTabLayout.this.f28390a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    /* renamed from: a */
    private void m7202a() {
        this.f28390a.removeAllViews();
        for (int i = 0; i < this.f28394e.size(); i++) {
            this.f28390a.addView(m7192a(this.f28394e.get(i), i));
        }
    }

    /* renamed from: a */
    private View m7192a(C5277c cVar, final int i) {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f28395f).inflate(R.layout.view_custom_tab_item, (ViewGroup) null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.weight = 1.0f;
        layoutParams.width = 0;
        Log.d("CustomTabLayout", "rgContainer.getWidth() = " + this.f28390a.getWidth());
        layoutParams.gravity = 17;
        frameLayout.setLayoutParams(layoutParams);
        final TextView textView = (TextView) frameLayout.getChildAt(1);
        textView.setText(cVar.m7175a());
        textView.setTextColor(cVar.f28416b ? this.f28402m : this.f28401l);
        textView.setWidth(m7196a(textView.getPaint(), Math.max(this.f28397h, this.f28396g), cVar.m7175a()));
        textView.setTextSize(0, cVar.f28416b ? this.f28397h : this.f28396g);
        textView.post(new Runnable() { // from class: com.niming.weipa.ui.profile.widget.CustomTabLayout.2
            @Override // java.lang.Runnable
            public void run() {
                if (i == 0) {
                    int left = textView.getLeft() + (CustomTabLayout.this.f28398i / 2);
                    int bottom = textView.getBottom();
                    int width = textView.getWidth() - CustomTabLayout.this.f28398i;
                    if (CustomTabLayout.this.f28400k == 0) {
                        CustomTabLayout.this.m7199a(bottom, left, width);
                        return;
                    }
                    CustomTabLayout customTabLayout = CustomTabLayout.this;
                    customTabLayout.m7199a(bottom, left, customTabLayout.f28400k);
                }
            }
        });
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.profile.widget.CustomTabLayout.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CustomTabLayout.this.f28404o != null) {
                    CustomTabLayout.this.f28404o.m7176a(i);
                }
            }
        });
        return frameLayout;
    }

    /* renamed from: a */
    private int m7196a(Paint paint, int i, String str) {
        paint.setTextSize(i);
        return ((int) (paint.measureText(str) + 0.5f)) + this.f28398i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7199a(int i, int i2, int i3) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f28391b.getLayoutParams();
        layoutParams.leftMargin = i2;
        layoutParams.bottomMargin = (this.f28390a.getHeight() - i) - SizeUtils.m26797a(2.0f);
        this.f28391b.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f28392c.getLayoutParams();
        layoutParams2.width = i3;
        this.f28392c.setLayoutParams(layoutParams2);
        Log.d("CustomTabLayout", "ivSlidingItem width = " + i3);
    }

    /* renamed from: a */
    public TextView m7201a(int i) {
        FrameLayout frameLayout = (FrameLayout) this.f28390a.getChildAt(i);
        if (frameLayout == null) {
            return null;
        }
        return (TextView) frameLayout.getChildAt(1);
    }

    /* renamed from: a */
    public void m7188a(String str, int i) {
        for (C5277c cVar : this.f28394e) {
            cVar.m7172a(false);
        }
        C5277c cVar2 = this.f28394e.get(i);
        cVar2.m7173a(str);
        cVar2.m7172a(true);
        m7202a();
    }

    /* renamed from: b */
    public void m7187b(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f28391b.getLayoutParams();
        layoutParams.bottomMargin = i;
        this.f28391b.setLayoutParams(layoutParams);
    }

    /* renamed from: c */
    public void m7185c(int i) {
        for (int i2 = 0; i2 < this.f28390a.getChildCount(); i2++) {
            TextView textView = (TextView) ((FrameLayout) this.f28390a.getChildAt(i2)).getChildAt(1);
            if (i2 == i) {
                textView.setTextSize(0, this.f28397h);
                textView.setTextColor(this.f28402m);
                textView.getPaint().setFakeBoldText(true);
            } else {
                textView.setTextSize(0, this.f28396g);
                textView.setTextColor(this.f28401l);
                textView.getPaint().setFakeBoldText(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7200a(int i, float f) {
        int width = getWidth() / this.f28394e.size();
        this.f28391b.scrollTo(-((i * width) + ((int) (width * f))), 0);
    }

    /* renamed from: a */
    public void m7193a(C5277c cVar) {
        for (int i = 0; i < this.f28394e.size(); i++) {
            C5277c cVar2 = this.f28394e.get(i);
            if (cVar == cVar2) {
                cVar2.m7172a(true);
                ((FrameLayout) this.f28390a.getChildAt(i)).getChildAt(0).setVisibility(0);
            } else {
                cVar2.m7172a(false);
                ((FrameLayout) this.f28390a.getChildAt(i)).getChildAt(0).setVisibility(4);
            }
        }
    }

    /* renamed from: a */
    public void m7194a(C5275a aVar) {
        this.f28394e = aVar.m7177c();
        this.f28393d = aVar.m7178b();
        this.f28404o = aVar.m7182a();
        m7202a();
        ViewPager viewPager = this.f28393d;
        if (viewPager != null) {
            viewPager.m31144a(new ViewPager.AbstractC1085d() { // from class: com.niming.weipa.ui.profile.widget.CustomTabLayout.4
                @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
                /* renamed from: b */
                public void mo4082b(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
                /* renamed from: a */
                public void mo4095a(int i, float f, int i2) {
                    CustomTabLayout.this.m7200a(i, f);
                }

                @Override // androidx.viewpager.widget.ViewPager.AbstractC1085d
                /* renamed from: a */
                public void mo4096a(int i) {
                    CustomTabLayout.this.m7185c(i);
                }
            });
        }
    }

    /* renamed from: com.niming.weipa.ui.profile.widget.CustomTabLayout$a */
    /* loaded from: classes2.dex */
    public static class C5275a {

        /* renamed from: a */
        private ViewPager f28412a;

        /* renamed from: b */
        private List<C5277c> f28413b;

        /* renamed from: c */
        private AbstractC5276b f28414c;

        public C5275a(ViewPager viewPager, List<C5277c> list, AbstractC5276b bVar) {
            this.f28412a = viewPager;
            this.f28413b = list;
            this.f28414c = bVar;
        }

        public C5275a() {
        }

        /* renamed from: a */
        public AbstractC5276b m7182a() {
            return this.f28414c;
        }

        /* renamed from: a */
        public C5275a m7180a(AbstractC5276b bVar) {
            this.f28414c = bVar;
            return this;
        }

        /* renamed from: b */
        public ViewPager m7178b() {
            return this.f28412a;
        }

        /* renamed from: a */
        public C5275a m7181a(ViewPager viewPager) {
            this.f28412a = viewPager;
            return this;
        }

        /* renamed from: c */
        public List<C5277c> m7177c() {
            return this.f28413b;
        }

        /* renamed from: a */
        public C5275a m7179a(List<C5277c> list) {
            this.f28413b = list;
            return this;
        }
    }

    /* renamed from: com.niming.weipa.ui.profile.widget.CustomTabLayout$c */
    /* loaded from: classes2.dex */
    public static class C5277c {

        /* renamed from: a */
        private String f28415a;

        /* renamed from: b */
        private boolean f28416b;

        public C5277c(String str, boolean z) {
            this.f28415a = str;
            this.f28416b = z;
        }

        public C5277c(String str) {
            this.f28415a = str;
        }

        /* renamed from: a */
        public String m7175a() {
            return this.f28415a;
        }

        /* renamed from: a */
        public void m7173a(String str) {
            this.f28415a = str;
        }

        /* renamed from: b */
        public boolean m7171b() {
            return this.f28416b;
        }

        /* renamed from: a */
        public void m7172a(boolean z) {
            this.f28416b = z;
        }
    }
}

package com.niming.weipa.p298ui.profile.widget;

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
import com.niming.weipa.C5205R;
import com.wechat.gogogo_0423.R;
import java.util.List;

/* renamed from: com.niming.weipa.ui.profile.widget.CustomTabLayout */
/* loaded from: classes2.dex */
public class CustomTabLayout extends FrameLayout {

    /* renamed from: a */
    private LinearLayout f31515a;

    /* renamed from: b */
    private FrameLayout f31516b;

    /* renamed from: c */
    private ImageView f31517c;

    /* renamed from: d */
    private ViewPager f31518d;

    /* renamed from: e */
    private List<C6140c> f31519e;

    /* renamed from: f */
    private Context f31520f;

    /* renamed from: g */
    private int f31521g;

    /* renamed from: h */
    private int f31522h;

    /* renamed from: i */
    private int f31523i;

    /* renamed from: j */
    private int f31524j;

    /* renamed from: k */
    private int f31525k;

    /* renamed from: l */
    private int f31526l;

    /* renamed from: m */
    private int f31527m;

    /* renamed from: n */
    private int f31528n;

    /* renamed from: o */
    private AbstractC6139b f31529o;

    /* renamed from: com.niming.weipa.ui.profile.widget.CustomTabLayout$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6139b {
        /* renamed from: a */
        void m7980a(int i);
    }

    public CustomTabLayout(Context context) {
        this(context, null);
    }

    public CustomTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CustomTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f31521g = SizeUtils.m30303c(16.0f);
        this.f31522h = SizeUtils.m30303c(20.0f);
        this.f31523i = 0;
        this.f31524j = R.drawable.shape_tab_blue_red_r4;
        this.f31525k = 0;
        this.f31526l = getResources().getColor(R.color.color_text_warm_grey);
        this.f31527m = getResources().getColor(R.color.white);
        this.f31528n = 30;
        m8001a(context, attributeSet);
    }

    /* renamed from: a */
    private void m8001a(Context context, AttributeSet attributeSet) {
        this.f31520f = context;
        m7999a(attributeSet);
        m8002a(context);
    }

    /* renamed from: a */
    private void m7999a(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = this.f31520f.obtainStyledAttributes(attributeSet, C5205R.styleable.CustomTabLayout);
        this.f31521g = obtainStyledAttributes.getDimensionPixelSize(0, this.f31521g);
        this.f31522h = obtainStyledAttributes.getDimensionPixelSize(2, this.f31521g);
        this.f31523i = obtainStyledAttributes.getDimensionPixelSize(1, this.f31523i);
        this.f31524j = obtainStyledAttributes.getResourceId(3, this.f31524j);
        this.f31525k = obtainStyledAttributes.getDimensionPixelSize(6, this.f31525k);
        this.f31526l = obtainStyledAttributes.getColor(5, getResources().getColor(R.color.color_text_warm_grey));
        this.f31527m = obtainStyledAttributes.getColor(4, getResources().getColor(R.color.color_text_warm_grey));
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m8002a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.view_custom_tab_layout, this);
        this.f31516b = (FrameLayout) inflate.findViewById(R.id.flSlidingContainer);
        this.f31515a = (LinearLayout) inflate.findViewById(R.id.rgContainer);
        this.f31517c = (ImageView) inflate.findViewById(R.id.ivSlidingItem);
        this.f31517c.setImageResource(this.f31524j);
        this.f31515a.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.niming.weipa.ui.profile.widget.CustomTabLayout.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                CustomTabLayout.this.f31515a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    /* renamed from: a */
    private void m8006a() {
        this.f31515a.removeAllViews();
        for (int i = 0; i < this.f31519e.size(); i++) {
            this.f31515a.addView(m7996a(this.f31519e.get(i), i));
        }
    }

    /* renamed from: a */
    private View m7996a(C6140c cVar, final int i) {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f31520f).inflate(R.layout.view_custom_tab_item, (ViewGroup) null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.weight = 1.0f;
        layoutParams.width = 0;
        Log.d("CustomTabLayout", "rgContainer.getWidth() = " + this.f31515a.getWidth());
        layoutParams.gravity = 17;
        frameLayout.setLayoutParams(layoutParams);
        final TextView textView = (TextView) frameLayout.getChildAt(1);
        textView.setText(cVar.m7979a());
        textView.setTextColor(cVar.f31541b ? this.f31527m : this.f31526l);
        textView.setWidth(m8000a(textView.getPaint(), Math.max(this.f31522h, this.f31521g), cVar.m7979a()));
        textView.setTextSize(0, cVar.f31541b ? this.f31522h : this.f31521g);
        textView.post(new Runnable() { // from class: com.niming.weipa.ui.profile.widget.CustomTabLayout.2
            @Override // java.lang.Runnable
            public void run() {
                if (i == 0) {
                    int left = textView.getLeft() + (CustomTabLayout.this.f31523i / 2);
                    int bottom = textView.getBottom();
                    int width = textView.getWidth() - CustomTabLayout.this.f31523i;
                    if (CustomTabLayout.this.f31525k == 0) {
                        CustomTabLayout.this.m8003a(bottom, left, width);
                        return;
                    }
                    CustomTabLayout customTabLayout = CustomTabLayout.this;
                    customTabLayout.m8003a(bottom, left, customTabLayout.f31525k);
                }
            }
        });
        frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.profile.widget.CustomTabLayout.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CustomTabLayout.this.f31529o != null) {
                    CustomTabLayout.this.f31529o.m7980a(i);
                }
            }
        });
        return frameLayout;
    }

    /* renamed from: a */
    private int m8000a(Paint paint, int i, String str) {
        paint.setTextSize(i);
        return ((int) (paint.measureText(str) + 0.5f)) + this.f31523i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8003a(int i, int i2, int i3) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f31516b.getLayoutParams();
        layoutParams.leftMargin = i2;
        layoutParams.bottomMargin = (this.f31515a.getHeight() - i) - SizeUtils.m30309a(2.0f);
        this.f31516b.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f31517c.getLayoutParams();
        layoutParams2.width = i3;
        this.f31517c.setLayoutParams(layoutParams2);
        Log.d("CustomTabLayout", "ivSlidingItem width = " + i3);
    }

    /* renamed from: a */
    public TextView m8005a(int i) {
        FrameLayout frameLayout = (FrameLayout) this.f31515a.getChildAt(i);
        if (frameLayout == null) {
            return null;
        }
        return (TextView) frameLayout.getChildAt(1);
    }

    /* renamed from: a */
    public void m7992a(String str, int i) {
        for (C6140c cVar : this.f31519e) {
            cVar.m7976a(false);
        }
        C6140c cVar2 = this.f31519e.get(i);
        cVar2.m7977a(str);
        cVar2.m7976a(true);
        m8006a();
    }

    /* renamed from: b */
    public void m7991b(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f31516b.getLayoutParams();
        layoutParams.bottomMargin = i;
        this.f31516b.setLayoutParams(layoutParams);
    }

    /* renamed from: c */
    public void m7989c(int i) {
        for (int i2 = 0; i2 < this.f31515a.getChildCount(); i2++) {
            TextView textView = (TextView) ((FrameLayout) this.f31515a.getChildAt(i2)).getChildAt(1);
            if (i2 == i) {
                textView.setTextSize(0, this.f31522h);
                textView.setTextColor(this.f31527m);
                textView.getPaint().setFakeBoldText(true);
            } else {
                textView.setTextSize(0, this.f31521g);
                textView.setTextColor(this.f31526l);
                textView.getPaint().setFakeBoldText(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8004a(int i, float f) {
        int width = getWidth() / this.f31519e.size();
        this.f31516b.scrollTo(-((i * width) + ((int) (width * f))), 0);
    }

    /* renamed from: a */
    public void m7997a(C6140c cVar) {
        for (int i = 0; i < this.f31519e.size(); i++) {
            C6140c cVar2 = this.f31519e.get(i);
            if (cVar == cVar2) {
                cVar2.m7976a(true);
                ((FrameLayout) this.f31515a.getChildAt(i)).getChildAt(0).setVisibility(0);
            } else {
                cVar2.m7976a(false);
                ((FrameLayout) this.f31515a.getChildAt(i)).getChildAt(0).setVisibility(4);
            }
        }
    }

    /* renamed from: a */
    public void m7998a(C6138a aVar) {
        this.f31519e = aVar.m7981c();
        this.f31518d = aVar.m7982b();
        this.f31529o = aVar.m7986a();
        m8006a();
        ViewPager viewPager = this.f31518d;
        if (viewPager != null) {
            viewPager.m35130a(new ViewPager.AbstractC1246d() { // from class: com.niming.weipa.ui.profile.widget.CustomTabLayout.4
                @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
                /* renamed from: b */
                public void mo6017b(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
                /* renamed from: a */
                public void mo6018a(int i, float f, int i2) {
                    CustomTabLayout.this.m8004a(i, f);
                }

                @Override // androidx.viewpager.widget.ViewPager.AbstractC1246d
                /* renamed from: a */
                public void mo6019a(int i) {
                    CustomTabLayout.this.m7989c(i);
                }
            });
        }
    }

    /* renamed from: com.niming.weipa.ui.profile.widget.CustomTabLayout$a */
    /* loaded from: classes2.dex */
    public static class C6138a {

        /* renamed from: a */
        private ViewPager f31537a;

        /* renamed from: b */
        private List<C6140c> f31538b;

        /* renamed from: c */
        private AbstractC6139b f31539c;

        public C6138a(ViewPager viewPager, List<C6140c> list, AbstractC6139b bVar) {
            this.f31537a = viewPager;
            this.f31538b = list;
            this.f31539c = bVar;
        }

        public C6138a() {
        }

        /* renamed from: a */
        public AbstractC6139b m7986a() {
            return this.f31539c;
        }

        /* renamed from: a */
        public C6138a m7984a(AbstractC6139b bVar) {
            this.f31539c = bVar;
            return this;
        }

        /* renamed from: b */
        public ViewPager m7982b() {
            return this.f31537a;
        }

        /* renamed from: a */
        public C6138a m7985a(ViewPager viewPager) {
            this.f31537a = viewPager;
            return this;
        }

        /* renamed from: c */
        public List<C6140c> m7981c() {
            return this.f31538b;
        }

        /* renamed from: a */
        public C6138a m7983a(List<C6140c> list) {
            this.f31538b = list;
            return this;
        }
    }

    /* renamed from: com.niming.weipa.ui.profile.widget.CustomTabLayout$c */
    /* loaded from: classes2.dex */
    public static class C6140c {

        /* renamed from: a */
        private String f31540a;

        /* renamed from: b */
        private boolean f31541b;

        public C6140c(String str, boolean z) {
            this.f31540a = str;
            this.f31541b = z;
        }

        public C6140c(String str) {
            this.f31540a = str;
        }

        /* renamed from: a */
        public String m7979a() {
            return this.f31540a;
        }

        /* renamed from: a */
        public void m7977a(String str) {
            this.f31540a = str;
        }

        /* renamed from: b */
        public boolean m7975b() {
            return this.f31541b;
        }

        /* renamed from: a */
        public void m7976a(boolean z) {
            this.f31541b = z;
        }
    }
}

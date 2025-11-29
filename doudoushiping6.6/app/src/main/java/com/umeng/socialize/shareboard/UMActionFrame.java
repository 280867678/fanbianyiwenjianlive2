package com.umeng.socialize.shareboard;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.support.p019v4.view.ViewPager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.umeng.socialize.shareboard.widgets.SocializeViewPager;
import com.umeng.socialize.utils.C16504c;
import java.util.List;

/* loaded from: classes5.dex */
class UMActionFrame extends LinearLayout {

    /* renamed from: a */
    private C16455b f51539a;

    /* renamed from: b */
    private PopupWindow.OnDismissListener f51540b;

    public UMActionFrame(Context context) {
        super(context);
    }

    public UMActionFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @TargetApi(11)
    public UMActionFrame(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @TargetApi(21)
    public UMActionFrame(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    /* renamed from: a */
    public void m22778a(List<C16458d> list) {
        m22777a(list, new C16455b());
    }

    /* renamed from: a */
    public void m22777a(List<C16458d> list, C16455b bVar) {
        if (bVar == null) {
            this.f51539a = new C16455b();
        } else {
            this.f51539a = bVar;
        }
        m22775b(list);
    }

    /* renamed from: b */
    private void m22775b(List<C16458d> list) {
        setBackgroundColor(Color.argb(50, 0, 0, 0));
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(100L);
        setAnimation(alphaAnimation);
        setOrientation(1);
        if (this.f51539a.f51588o == C16455b.f51567c) {
            setGravity(80);
        } else if (this.f51539a.f51588o == C16455b.f51566b) {
            setGravity(17);
            int a = m22781a(36.0f);
            setPadding(a, 0, a, 0);
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.umeng.socialize.shareboard.UMActionFrame.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (UMActionFrame.this.f51540b != null) {
                    UMActionFrame.this.f51540b.onDismiss();
                }
            }
        });
        View c = m22773c(list);
        if (c != null) {
            c.setClickable(true);
            addView(c);
        }
    }

    /* renamed from: c */
    private View m22773c(List<C16458d> list) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setBackgroundColor(this.f51539a.f51589p);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (this.f51539a.f51588o == C16455b.f51566b && this.f51539a.f51596w != 0) {
            layoutParams.topMargin = this.f51539a.f51596w;
        }
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        if (this.f51539a.f51580g) {
            linearLayout.addView(m22774c());
        }
        int l = this.f51539a.m22739l(list.size());
        ViewPager e = m22771e();
        final IndicatorView indicatorView = null;
        if (e != null) {
            C16460f fVar = new C16460f(getContext(), this.f51539a);
            fVar.m22731a(list);
            m22780a(e, l);
            linearLayout.addView(e);
            e.setAdapter(fVar);
            if (this.f51539a.f51575I) {
                indicatorView = m22782a();
            }
            if (indicatorView != null) {
                indicatorView.m22790b(fVar.getCount());
                linearLayout.addView(indicatorView);
            }
            ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: com.umeng.socialize.shareboard.UMActionFrame.2
                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i) {
                }

                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i, float f, int i2) {
                }

                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageSelected(int i) {
                    IndicatorView indicatorView2 = indicatorView;
                    if (indicatorView2 != null) {
                        indicatorView2.m22792a(i);
                    }
                }
            };
            if (m22770f()) {
                e.addOnPageChangeListener(onPageChangeListener);
            } else {
                e.setOnPageChangeListener(onPageChangeListener);
            }
        } else {
            SocializeViewPager g = m22769g();
            if (g == null) {
                return null;
            }
            C16459e eVar = new C16459e(getContext(), this.f51539a);
            eVar.m22732a(list);
            m22780a(g, l);
            linearLayout.addView(g);
            g.setAdapter(eVar);
            if (this.f51539a.f51575I) {
                indicatorView = m22782a();
            }
            if (indicatorView != null) {
                indicatorView.m22790b(eVar.mo22677a());
                linearLayout.addView(indicatorView);
            }
            g.addOnPageChangeListener(new SocializeViewPager.OnPageChangeListener() { // from class: com.umeng.socialize.shareboard.UMActionFrame.3
                @Override // com.umeng.socialize.shareboard.widgets.SocializeViewPager.OnPageChangeListener
                /* renamed from: a */
                public void mo22686a(int i, float f, int i2) {
                }

                @Override // com.umeng.socialize.shareboard.widgets.SocializeViewPager.OnPageChangeListener
                /* renamed from: b */
                public void mo22685b(int i) {
                }

                @Override // com.umeng.socialize.shareboard.widgets.SocializeViewPager.OnPageChangeListener
                /* renamed from: a */
                public void mo22687a(int i) {
                    IndicatorView indicatorView2 = indicatorView;
                    if (indicatorView2 != null) {
                        indicatorView2.m22792a(i);
                    }
                }
            });
        }
        if (this.f51539a.f51583j) {
            linearLayout.addView(m22776b());
        }
        return linearLayout;
    }

    /* renamed from: c */
    private View m22774c() {
        TextView textView = new TextView(getContext());
        textView.setText(this.f51539a.f51581h);
        textView.setTextColor(this.f51539a.f51582i);
        textView.setTextSize(16.0f);
        textView.setGravity(17);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = m22781a(20.0f);
        textView.setLayoutParams(layoutParams);
        return textView;
    }

    /* renamed from: a */
    private void m22780a(View view, int i) {
        int a = m22781a(20.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, m22781a(i));
        layoutParams.topMargin = a;
        int a2 = m22781a(10.0f);
        layoutParams.rightMargin = a2;
        layoutParams.leftMargin = a2;
        view.setLayoutParams(layoutParams);
        view.setPadding(0, 0, 0, a);
    }

    /* renamed from: a */
    public IndicatorView m22782a() {
        int a = m22781a(20.0f);
        IndicatorView indicatorView = new IndicatorView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = a;
        indicatorView.setLayoutParams(layoutParams);
        indicatorView.m22789b(this.f51539a.f51576J, this.f51539a.f51577K);
        indicatorView.m22791a(3, 5);
        return indicatorView;
    }

    /* renamed from: b */
    public View m22776b() {
        TextView textView = new TextView(getContext());
        textView.setText(this.f51539a.f51584k);
        textView.setTextColor(this.f51539a.f51585l);
        textView.setClickable(true);
        textView.setTextSize(15.0f);
        textView.setGravity(17);
        if (this.f51539a.f51587n == 0) {
            textView.setBackgroundColor(this.f51539a.f51586m);
        } else if (Build.VERSION.SDK_INT >= 16) {
            textView.setBackground(m22772d());
        } else {
            textView.setBackgroundDrawable(m22772d());
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.umeng.socialize.shareboard.UMActionFrame.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (UMActionFrame.this.f51540b != null) {
                    UMActionFrame.this.f51540b.onDismiss();
                }
            }
        });
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, m22781a(50.0f)));
        return textView;
    }

    /* renamed from: d */
    private StateListDrawable m22772d() {
        ColorDrawable colorDrawable = new ColorDrawable(this.f51539a.f51586m);
        ColorDrawable colorDrawable2 = new ColorDrawable(this.f51539a.f51587n);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, colorDrawable2);
        stateListDrawable.addState(new int[0], colorDrawable);
        return stateListDrawable;
    }

    /* renamed from: a */
    private int m22781a(float f) {
        return (int) ((f * getContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f51540b = onDismissListener;
    }

    /* renamed from: e */
    private ViewPager m22771e() {
        try {
            return (ViewPager) Class.forName("android.support.v4.view.ViewPager").getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e) {
            C16504c.m22578b("UMActionFrame create ViewPager Instance error:" + e);
            return null;
        }
    }

    /* renamed from: f */
    private boolean m22770f() {
        try {
        } catch (Exception e) {
            C16504c.m22578b("UMActionFrame verifyMethodExists addOnPageChangeListener error:" + e);
        }
        return Class.forName("android.support.v4.view.ViewPager").getMethod("addOnPageChangeListener", ViewPager.OnPageChangeListener.class) != null;
    }

    /* renamed from: g */
    private SocializeViewPager m22769g() {
        try {
            return (SocializeViewPager) Class.forName("com.umeng.socialize.shareboard.widgets.SocializeViewPager").getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e) {
            C16504c.m22578b("UMActionFrame create SocializeViewPager Instance error:" + e);
            C16504c.m22575c("您的工程需要依赖v4或我们提供umeng_shareboard_widget包，请参考线上文档");
            return null;
        }
    }
}

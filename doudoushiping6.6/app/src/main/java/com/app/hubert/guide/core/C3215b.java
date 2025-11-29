package com.app.hubert.guide.core;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.SharedPreferences;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.app.hubert.guide.C3200a;
import com.app.hubert.guide.core.GuideLayout;
import com.app.hubert.guide.lifecycle.AbstractC3222b;
import com.app.hubert.guide.lifecycle.ListenerFragment;
import com.app.hubert.guide.lifecycle.V4ListenerFragment;
import com.app.hubert.guide.model.C3223a;
import com.app.hubert.guide.p093a.AbstractC3202b;
import com.app.hubert.guide.p093a.AbstractC3205e;
import com.app.hubert.guide.p094b.C3206a;
import java.lang.reflect.Field;
import java.security.InvalidParameterException;
import java.util.List;

/* renamed from: com.app.hubert.guide.core.b */
/* loaded from: classes2.dex */
public class C3215b {

    /* renamed from: a */
    private static final String f9623a = "listener_fragment";

    /* renamed from: b */
    private Activity f9624b;

    /* renamed from: c */
    private Fragment f9625c;

    /* renamed from: d */
    private android.support.p019v4.app.Fragment f9626d;

    /* renamed from: e */
    private AbstractC3202b f9627e;

    /* renamed from: f */
    private AbstractC3205e f9628f;

    /* renamed from: g */
    private String f9629g;

    /* renamed from: h */
    private boolean f9630h;

    /* renamed from: i */
    private int f9631i;

    /* renamed from: j */
    private List<C3223a> f9632j;

    /* renamed from: k */
    private int f9633k;

    /* renamed from: l */
    private GuideLayout f9634l;

    /* renamed from: m */
    private FrameLayout f9635m;

    /* renamed from: n */
    private SharedPreferences f9636n;

    /* renamed from: o */
    private int f9637o;

    /* renamed from: p */
    private boolean f9638p;

    /* renamed from: q */
    private boolean f9639q;

    public C3215b(C3214a aVar) {
        this.f9637o = -1;
        this.f9624b = aVar.f9612a;
        this.f9625c = aVar.f9613b;
        this.f9626d = aVar.f9614c;
        this.f9627e = aVar.f9619h;
        this.f9628f = aVar.f9620i;
        this.f9629g = aVar.f9615d;
        this.f9630h = aVar.f9616e;
        this.f9632j = aVar.f9621j;
        this.f9639q = aVar.f9622k;
        this.f9631i = aVar.f9618g;
        View view = aVar.f9617f;
        view = view == null ? this.f9624b.findViewById(16908290) : view;
        if (view instanceof FrameLayout) {
            this.f9635m = (FrameLayout) view;
        } else {
            FrameLayout frameLayout = new FrameLayout(this.f9624b);
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            this.f9637o = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            int i = this.f9637o;
            if (i >= 0) {
                viewGroup.addView(frameLayout, i, view.getLayoutParams());
            } else {
                viewGroup.addView(frameLayout, view.getLayoutParams());
            }
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            this.f9635m = frameLayout;
        }
        this.f9636n = this.f9624b.getSharedPreferences(C3200a.f9592a, 0);
    }

    /* renamed from: a */
    public void m61375a() {
        final int i = this.f9636n.getInt(this.f9629g, 0);
        if ((this.f9630h || i < this.f9631i) && !this.f9638p) {
            this.f9638p = true;
            this.f9635m.post(new Runnable() { // from class: com.app.hubert.guide.core.b.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C3215b.this.f9632j == null || C3215b.this.f9632j.size() == 0) {
                        throw new IllegalStateException("there is no guide to show!! Please add at least one Page.");
                    }
                    C3215b.this.f9633k = 0;
                    C3215b.this.m61361f();
                    if (C3215b.this.f9627e != null) {
                        C3215b.this.f9627e.m61416a(C3215b.this);
                    }
                    C3215b.this.m61357h();
                    C3215b.this.f9636n.edit().putInt(C3215b.this.f9629g, i + 1).apply();
                }
            });
        }
    }

    /* renamed from: a */
    public void m61374a(int i) {
        if (i < 0 || i > this.f9632j.size() - 1) {
            throw new InvalidParameterException("The Guide page position is out of range. current:" + i + ", range: [ 0, " + this.f9632j.size() + " )");
        } else if (this.f9633k != i) {
            this.f9633k = i;
            GuideLayout guideLayout = this.f9634l;
            if (guideLayout != null) {
                guideLayout.setOnGuideLayoutDismissListener(new GuideLayout.AbstractC3213a() { // from class: com.app.hubert.guide.core.b.2
                    @Override // com.app.hubert.guide.core.GuideLayout.AbstractC3213a
                    /* renamed from: a */
                    public void mo61355a(GuideLayout guideLayout2) {
                        C3215b.this.m61361f();
                    }
                });
                this.f9634l.m61394a();
                return;
            }
            m61361f();
        }
    }

    /* renamed from: b */
    public void m61369b() {
        int i = this.f9633k - 1;
        this.f9633k = i;
        m61374a(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m61361f() {
        GuideLayout guideLayout = new GuideLayout(this.f9624b, this.f9632j.get(this.f9633k), this, this.f9639q);
        guideLayout.setOnGuideLayoutDismissListener(new GuideLayout.AbstractC3213a() { // from class: com.app.hubert.guide.core.b.3
            @Override // com.app.hubert.guide.core.GuideLayout.AbstractC3213a
            /* renamed from: a */
            public void mo61355a(GuideLayout guideLayout2) {
                C3215b.this.m61359g();
            }
        });
        this.f9635m.addView(guideLayout, new FrameLayout.LayoutParams(-1, -1));
        this.f9634l = guideLayout;
        AbstractC3205e eVar = this.f9628f;
        if (eVar != null) {
            eVar.m61413a(this.f9633k);
        }
        this.f9638p = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m61359g() {
        if (this.f9633k < this.f9632j.size() - 1) {
            this.f9633k++;
            m61361f();
            return;
        }
        AbstractC3202b bVar = this.f9627e;
        if (bVar != null) {
            bVar.m61415b(this);
        }
        m61356i();
        this.f9638p = false;
    }

    /* renamed from: c */
    public void m61367c() {
        m61370a(this.f9629g);
    }

    /* renamed from: a */
    public void m61370a(String str) {
        this.f9636n.edit().putInt(str, 0).apply();
    }

    /* renamed from: d */
    public void m61365d() {
        GuideLayout guideLayout = this.f9634l;
        if (!(guideLayout == null || guideLayout.getParent() == null)) {
            ViewGroup viewGroup = (ViewGroup) this.f9634l.getParent();
            viewGroup.removeView(this.f9634l);
            if (!(viewGroup instanceof FrameLayout)) {
                ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
                View childAt = viewGroup.getChildAt(0);
                viewGroup.removeAllViews();
                if (childAt != null) {
                    int i = this.f9637o;
                    if (i > 0) {
                        viewGroup2.addView(childAt, i, viewGroup.getLayoutParams());
                    } else {
                        viewGroup2.addView(childAt, viewGroup.getLayoutParams());
                    }
                }
            }
            AbstractC3202b bVar = this.f9627e;
            if (bVar != null) {
                bVar.m61415b(this);
            }
            this.f9634l = null;
        }
        this.f9638p = false;
    }

    /* renamed from: e */
    public boolean m61363e() {
        return this.f9638p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m61357h() {
        if (this.f9625c != null && Build.VERSION.SDK_INT > 16) {
            m61373a(this.f9625c);
            FragmentManager childFragmentManager = this.f9625c.getChildFragmentManager();
            ListenerFragment listenerFragment = (ListenerFragment) childFragmentManager.findFragmentByTag(f9623a);
            if (listenerFragment == null) {
                listenerFragment = new ListenerFragment();
                childFragmentManager.beginTransaction().add(listenerFragment, f9623a).commitAllowingStateLoss();
            }
            listenerFragment.m61354a(new AbstractC3222b() { // from class: com.app.hubert.guide.core.b.4
                @Override // com.app.hubert.guide.lifecycle.AbstractC3222b, com.app.hubert.guide.lifecycle.AbstractC3221a
                /* renamed from: a */
                public void mo61352a() {
                    C3206a.m61407c("ListenerFragment.onDestroyView");
                    C3215b.this.m61365d();
                }
            });
        }
        android.support.p019v4.app.Fragment fragment = this.f9626d;
        if (fragment != null && fragment.isAdded()) {
            android.support.p019v4.app.FragmentManager childFragmentManager2 = this.f9626d.getChildFragmentManager();
            V4ListenerFragment v4ListenerFragment = (V4ListenerFragment) childFragmentManager2.findFragmentByTag(f9623a);
            if (v4ListenerFragment == null) {
                v4ListenerFragment = new V4ListenerFragment();
                childFragmentManager2.beginTransaction().add(v4ListenerFragment, f9623a).commitAllowingStateLoss();
            }
            v4ListenerFragment.m61353a(new AbstractC3222b() { // from class: com.app.hubert.guide.core.b.5
                @Override // com.app.hubert.guide.lifecycle.AbstractC3222b, com.app.hubert.guide.lifecycle.AbstractC3221a
                /* renamed from: a */
                public void mo61352a() {
                    C3206a.m61407c("v4ListenerFragment.onDestroyView");
                    C3215b.this.m61365d();
                }
            });
        }
    }

    /* renamed from: i */
    private void m61356i() {
        if (this.f9625c != null && Build.VERSION.SDK_INT > 16) {
            FragmentManager childFragmentManager = this.f9625c.getChildFragmentManager();
            ListenerFragment listenerFragment = (ListenerFragment) childFragmentManager.findFragmentByTag(f9623a);
            if (listenerFragment != null) {
                childFragmentManager.beginTransaction().remove(listenerFragment).commitAllowingStateLoss();
            }
        }
        android.support.p019v4.app.Fragment fragment = this.f9626d;
        if (fragment != null) {
            android.support.p019v4.app.FragmentManager childFragmentManager2 = fragment.getChildFragmentManager();
            V4ListenerFragment v4ListenerFragment = (V4ListenerFragment) childFragmentManager2.findFragmentByTag(f9623a);
            if (v4ListenerFragment != null) {
                childFragmentManager2.beginTransaction().remove(v4ListenerFragment).commitAllowingStateLoss();
            }
        }
    }

    /* renamed from: a */
    private void m61373a(Fragment fragment) {
        try {
            Field declaredField = Fragment.class.getDeclaredField("mChildFragmentManager");
            declaredField.setAccessible(true);
            declaredField.set(fragment, null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException(e2);
        }
    }
}

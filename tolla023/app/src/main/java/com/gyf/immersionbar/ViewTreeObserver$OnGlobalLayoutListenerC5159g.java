package com.gyf.immersionbar;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.immersionbar.g */
/* loaded from: classes.dex */
public class ViewTreeObserver$OnGlobalLayoutListenerC5159g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a */
    private C5160h f19894a;

    /* renamed from: b */
    private Window f19895b;

    /* renamed from: c */
    private View f19896c;

    /* renamed from: d */
    private View f19897d;

    /* renamed from: e */
    private View f19898e;

    /* renamed from: f */
    private int f19899f;

    /* renamed from: g */
    private int f19900g;

    /* renamed from: h */
    private int f19901h;

    /* renamed from: i */
    private int f19902i;

    /* renamed from: j */
    private int f19903j;

    /* renamed from: k */
    private boolean f19904k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View] */
    public ViewTreeObserver$OnGlobalLayoutListenerC5159g(C5160h c5160h) {
        View childAt;
        this.f19899f = 0;
        this.f19900g = 0;
        this.f19901h = 0;
        this.f19902i = 0;
        this.f19894a = c5160h;
        Window m9358B = c5160h.m9358B();
        this.f19895b = m9358B;
        View decorView = m9358B.getDecorView();
        this.f19896c = decorView;
        FrameLayout frameLayout = (FrameLayout) decorView.findViewById(16908290);
        if (c5160h.m9350J()) {
            Fragment m9359A = c5160h.m9359A();
            if (m9359A != null) {
                childAt = m9359A.getView();
            } else {
                android.app.Fragment m9298s = c5160h.m9298s();
                if (m9298s != null) {
                    childAt = m9298s.getView();
                }
            }
            this.f19898e = childAt;
        } else {
            View childAt2 = frameLayout.getChildAt(0);
            this.f19898e = childAt2;
            if (childAt2 != null && (childAt2 instanceof DrawerLayout)) {
                childAt = ((DrawerLayout) childAt2).getChildAt(0);
                this.f19898e = childAt;
            }
        }
        View view = this.f19898e;
        if (view != null) {
            this.f19899f = view.getPaddingLeft();
            this.f19900g = this.f19898e.getPaddingTop();
            this.f19901h = this.f19898e.getPaddingRight();
            this.f19902i = this.f19898e.getPaddingBottom();
        }
        ?? r4 = this.f19898e;
        this.f19897d = r4 != 0 ? r4 : frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m9362a() {
        if (Build.VERSION.SDK_INT < 19 || !this.f19904k) {
            return;
        }
        this.f19896c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f19904k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m9361b() {
        View view;
        int m9295u;
        int m9293w;
        int m9294v;
        int m9296t;
        if (Build.VERSION.SDK_INT < 19 || !this.f19904k) {
            return;
        }
        if (this.f19898e != null) {
            view = this.f19897d;
            m9295u = this.f19899f;
            m9293w = this.f19900g;
            m9294v = this.f19901h;
            m9296t = this.f19902i;
        } else {
            view = this.f19897d;
            m9295u = this.f19894a.m9295u();
            m9293w = this.f19894a.m9293w();
            m9294v = this.f19894a.m9294v();
            m9296t = this.f19894a.m9296t();
        }
        view.setPadding(m9295u, m9293w, m9294v, m9296t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m9360c(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f19895b.setSoftInputMode(i);
            if (this.f19904k) {
                return;
            }
            this.f19896c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f19904k = true;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int m9296t;
        View view;
        int m9295u;
        int m9293w;
        int m9294v;
        C5160h c5160h = this.f19894a;
        if (c5160h == null || c5160h.m9300r() == null || !this.f19894a.m9300r().f19843H) {
            return;
        }
        C5151a m9302q = this.f19894a.m9302q();
        int m9389d = m9302q.m9381l() ? m9302q.m9389d() : m9302q.m9387f();
        Rect rect = new Rect();
        this.f19896c.getWindowVisibleDisplayFrame(rect);
        int height = this.f19897d.getHeight() - rect.bottom;
        if (height == this.f19903j) {
            return;
        }
        this.f19903j = height;
        boolean z = true;
        int i = 0;
        if (!C5160h.m9328d(this.f19895b.getDecorView().findViewById(16908290))) {
            if (this.f19898e != null) {
                if (this.f19894a.m9300r().f19842G) {
                    height += this.f19894a.m9306o() + m9302q.m9384i();
                }
                if (this.f19894a.m9300r().f19876y) {
                    height += m9302q.m9384i();
                }
                if (height > m9389d) {
                    m9296t = this.f19902i + height;
                } else {
                    m9296t = 0;
                    z = false;
                }
                view = this.f19897d;
                m9295u = this.f19899f;
                m9293w = this.f19900g;
                m9294v = this.f19901h;
            } else {
                m9296t = this.f19894a.m9296t();
                height -= m9389d;
                if (height > m9389d) {
                    m9296t = height + m9389d;
                } else {
                    z = false;
                }
                view = this.f19897d;
                m9295u = this.f19894a.m9295u();
                m9293w = this.f19894a.m9293w();
                m9294v = this.f19894a.m9294v();
            }
            view.setPadding(m9295u, m9293w, m9294v, m9296t);
        } else {
            height -= m9389d;
            if (height <= m9389d) {
                z = false;
            }
        }
        if (height >= 0) {
            i = height;
        }
        if (this.f19894a.m9300r().f19849N != null) {
            this.f19894a.m9300r().f19849N.m9255a(z, i);
        }
        if (z || this.f19894a.m9300r().f19861j == EnumC5152b.FLAG_SHOW_BAR) {
            return;
        }
        this.f19894a.m9337W();
    }
}

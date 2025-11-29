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
public class ViewTreeObserver$OnGlobalLayoutListenerC5086g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a */
    private C5087h f19721a;

    /* renamed from: b */
    private Window f19722b;

    /* renamed from: c */
    private View f19723c;

    /* renamed from: d */
    private View f19724d;

    /* renamed from: e */
    private View f19725e;

    /* renamed from: f */
    private int f19726f;

    /* renamed from: g */
    private int f19727g;

    /* renamed from: h */
    private int f19728h;

    /* renamed from: i */
    private int f19729i;

    /* renamed from: j */
    private int f19730j;

    /* renamed from: k */
    private boolean f19731k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.View] */
    public ViewTreeObserver$OnGlobalLayoutListenerC5086g(C5087h c5087h) {
        View childAt;
        this.f19726f = 0;
        this.f19727g = 0;
        this.f19728h = 0;
        this.f19729i = 0;
        this.f19721a = c5087h;
        Window m8448B = c5087h.m8448B();
        this.f19722b = m8448B;
        View decorView = m8448B.getDecorView();
        this.f19723c = decorView;
        FrameLayout frameLayout = (FrameLayout) decorView.findViewById(16908290);
        if (c5087h.m8440J()) {
            Fragment m8449A = c5087h.m8449A();
            if (m8449A != null) {
                childAt = m8449A.getView();
            } else {
                android.app.Fragment m8388s = c5087h.m8388s();
                if (m8388s != null) {
                    childAt = m8388s.getView();
                }
            }
            this.f19725e = childAt;
        } else {
            View childAt2 = frameLayout.getChildAt(0);
            this.f19725e = childAt2;
            if (childAt2 != null && (childAt2 instanceof DrawerLayout)) {
                childAt = ((DrawerLayout) childAt2).getChildAt(0);
                this.f19725e = childAt;
            }
        }
        View view = this.f19725e;
        if (view != null) {
            this.f19726f = view.getPaddingLeft();
            this.f19727g = this.f19725e.getPaddingTop();
            this.f19728h = this.f19725e.getPaddingRight();
            this.f19729i = this.f19725e.getPaddingBottom();
        }
        ?? r4 = this.f19725e;
        this.f19724d = r4 != 0 ? r4 : frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m8452a() {
        if (Build.VERSION.SDK_INT < 19 || !this.f19731k) {
            return;
        }
        this.f19723c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.f19731k = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m8451b() {
        View view;
        int m8385u;
        int m8383w;
        int m8384v;
        int m8386t;
        if (Build.VERSION.SDK_INT < 19 || !this.f19731k) {
            return;
        }
        if (this.f19725e != null) {
            view = this.f19724d;
            m8385u = this.f19726f;
            m8383w = this.f19727g;
            m8384v = this.f19728h;
            m8386t = this.f19729i;
        } else {
            view = this.f19724d;
            m8385u = this.f19721a.m8385u();
            m8383w = this.f19721a.m8383w();
            m8384v = this.f19721a.m8384v();
            m8386t = this.f19721a.m8386t();
        }
        view.setPadding(m8385u, m8383w, m8384v, m8386t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m8450c(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f19722b.setSoftInputMode(i);
            if (this.f19731k) {
                return;
            }
            this.f19723c.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.f19731k = true;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int m8386t;
        View view;
        int m8385u;
        int m8383w;
        int m8384v;
        C5087h c5087h = this.f19721a;
        if (c5087h == null || c5087h.m8390r() == null || !this.f19721a.m8390r().f19670H) {
            return;
        }
        C5078a m8392q = this.f19721a.m8392q();
        int m8479d = m8392q.m8471l() ? m8392q.m8479d() : m8392q.m8477f();
        Rect rect = new Rect();
        this.f19723c.getWindowVisibleDisplayFrame(rect);
        int height = this.f19724d.getHeight() - rect.bottom;
        if (height == this.f19730j) {
            return;
        }
        this.f19730j = height;
        boolean z = true;
        int i = 0;
        if (!C5087h.m8418d(this.f19722b.getDecorView().findViewById(16908290))) {
            if (this.f19725e != null) {
                if (this.f19721a.m8390r().f19669G) {
                    height += this.f19721a.m8396o() + m8392q.m8474i();
                }
                if (this.f19721a.m8390r().f19703y) {
                    height += m8392q.m8474i();
                }
                if (height > m8479d) {
                    m8386t = this.f19729i + height;
                } else {
                    m8386t = 0;
                    z = false;
                }
                view = this.f19724d;
                m8385u = this.f19726f;
                m8383w = this.f19727g;
                m8384v = this.f19728h;
            } else {
                m8386t = this.f19721a.m8386t();
                height -= m8479d;
                if (height > m8479d) {
                    m8386t = height + m8479d;
                } else {
                    z = false;
                }
                view = this.f19724d;
                m8385u = this.f19721a.m8385u();
                m8383w = this.f19721a.m8383w();
                m8384v = this.f19721a.m8384v();
            }
            view.setPadding(m8385u, m8383w, m8384v, m8386t);
        } else {
            height -= m8479d;
            if (height <= m8479d) {
                z = false;
            }
        }
        if (height >= 0) {
            i = height;
        }
        if (this.f19721a.m8390r().f19676N != null) {
            this.f19721a.m8390r().f19676N.m8345a(z, i);
        }
        if (z || this.f19721a.m8390r().f19688j == EnumC5079b.FLAG_SHOW_BAR) {
            return;
        }
        this.f19721a.m8427W();
    }
}

package com.gyf.immersionbar;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.support.p019v4.widget.DrawerLayout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.immersionbar.f */
/* loaded from: classes4.dex */
public class ViewTreeObserver$OnGlobalLayoutListenerC7530f implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a */
    private final int f25186a;

    /* renamed from: b */
    private final int f25187b;

    /* renamed from: c */
    private C7532h f25188c;

    /* renamed from: d */
    private Activity f25189d;

    /* renamed from: e */
    private Window f25190e;

    /* renamed from: f */
    private View f25191f;

    /* renamed from: g */
    private View f25192g;

    /* renamed from: h */
    private View f25193h;

    /* renamed from: i */
    private int f25194i;

    /* renamed from: j */
    private int f25195j;

    /* renamed from: k */
    private int f25196k;

    /* renamed from: l */
    private int f25197l;

    /* renamed from: m */
    private int f25198m;

    /* renamed from: n */
    private boolean f25199n;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.View] */
    public ViewTreeObserver$OnGlobalLayoutListenerC7530f(C7532h hVar, Activity activity, Window window) {
        this.f25194i = 0;
        this.f25195j = 0;
        this.f25196k = 0;
        this.f25197l = 0;
        this.f25188c = hVar;
        this.f25189d = activity;
        this.f25190e = window;
        this.f25191f = this.f25190e.getDecorView();
        FrameLayout frameLayout = (FrameLayout) this.f25191f.findViewById(16908290);
        this.f25193h = frameLayout.getChildAt(0);
        View view = this.f25193h;
        if (view != null) {
            if (view instanceof DrawerLayout) {
                this.f25193h = ((DrawerLayout) view).getChildAt(0);
            }
            View view2 = this.f25193h;
            if (view2 != null) {
                this.f25194i = view2.getPaddingLeft();
                this.f25195j = this.f25193h.getPaddingTop();
                this.f25196k = this.f25193h.getPaddingRight();
                this.f25197l = this.f25193h.getPaddingBottom();
            }
        }
        ?? r3 = this.f25193h;
        this.f25192g = r3 != 0 ? r3 : frameLayout;
        C7517a aVar = new C7517a(this.f25189d);
        this.f25186a = aVar.m44861b();
        this.f25187b = aVar.m44858c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m44821a(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f25190e.setSoftInputMode(i);
            if (!this.f25199n) {
                this.f25191f.getViewTreeObserver().addOnGlobalLayoutListener(this);
                this.f25199n = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m44822a() {
        if (Build.VERSION.SDK_INT >= 19 && this.f25199n) {
            if (this.f25193h != null) {
                this.f25192g.setPadding(this.f25194i, this.f25195j, this.f25196k, this.f25197l);
            } else {
                this.f25192g.setPadding(this.f25188c.m44681k(), this.f25188c.m44678l(), this.f25188c.m44675m(), this.f25188c.m44672n());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m44820b() {
        if (Build.VERSION.SDK_INT >= 19 && this.f25199n) {
            this.f25191f.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.f25199n = false;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i;
        C7532h hVar = this.f25188c;
        if (hVar != null && hVar.m44685j() != null && this.f25188c.m44685j().f25111B) {
            int d = C7532h.m44723d(this.f25189d);
            Rect rect = new Rect();
            this.f25191f.getWindowVisibleDisplayFrame(rect);
            int height = this.f25192g.getHeight() - rect.bottom;
            if (height != this.f25198m) {
                this.f25198m = height;
                boolean z = true;
                if (C7532h.m44704f(this.f25190e.getDecorView().findViewById(16908290))) {
                    height -= d;
                    if (height <= d) {
                        z = false;
                    }
                } else if (this.f25193h != null) {
                    if (this.f25188c.m44685j().f25110A) {
                        height += this.f25187b + this.f25186a;
                    }
                    if (this.f25188c.m44685j().f25140w) {
                        height += this.f25186a;
                    }
                    if (height > d) {
                        i = this.f25197l + height;
                    } else {
                        i = 0;
                        z = false;
                    }
                    this.f25192g.setPadding(this.f25194i, this.f25195j, this.f25196k, i);
                } else {
                    int n = this.f25188c.m44672n();
                    height -= d;
                    if (height > d) {
                        n = height + d;
                    } else {
                        z = false;
                    }
                    this.f25192g.setPadding(this.f25188c.m44681k(), this.f25188c.m44678l(), this.f25188c.m44675m(), n);
                }
                if (height < 0) {
                    height = 0;
                }
                if (this.f25188c.m44685j().f25116G != null) {
                    this.f25188c.m44685j().f25116G.m44619a(z, height);
                }
            }
        }
    }
}

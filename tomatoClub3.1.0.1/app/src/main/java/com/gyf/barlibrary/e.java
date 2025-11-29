package com.gyf.barlibrary;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;

/* compiled from: KeyboardPatch.java */
/* loaded from: classes.dex */
public class e {
    private Activity a;
    private Window b;
    private View c;
    private View d;
    private View e;
    private b f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private boolean o;
    private ViewTreeObserver.OnGlobalLayoutListener p = new a();

    /* compiled from: KeyboardPatch.java */
    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int i;
            int i2;
            int height;
            int i3;
            if (e.this.o) {
                Rect rect = new Rect();
                e.this.c.getWindowVisibleDisplayFrame(rect);
                boolean z = true;
                if (e.this.f.x) {
                    int height2 = (e.this.d.getHeight() - rect.bottom) - e.this.n;
                    if (e.this.f.z != null) {
                        if (height2 <= e.this.n) {
                            z = false;
                        }
                        e.this.f.z.a(z, height2);
                    }
                } else if (e.this.e != null) {
                    if (e.this.f.s) {
                        height = e.this.d.getHeight() + e.this.l + e.this.m;
                        i3 = rect.bottom;
                    } else if (e.this.f.n) {
                        height = e.this.d.getHeight() + e.this.l;
                        i3 = rect.bottom;
                    } else {
                        height = e.this.d.getHeight();
                        i3 = rect.bottom;
                    }
                    int i4 = height - i3;
                    int i5 = e.this.f.e ? i4 - e.this.n : i4;
                    if (e.this.f.e && i4 == e.this.n) {
                        i4 -= e.this.n;
                    }
                    if (i5 != e.this.k) {
                        e.this.d.setPadding(e.this.g, e.this.h, e.this.i, i4 + e.this.j);
                        e.this.k = i5;
                        if (e.this.f.z != null) {
                            if (i5 <= e.this.n) {
                                z = false;
                            }
                            e.this.f.z.a(z, i5);
                        }
                    }
                } else {
                    int height3 = e.this.d.getHeight() - rect.bottom;
                    if (!e.this.f.v || !e.this.f.w) {
                        i = height3;
                    } else {
                        if (Build.VERSION.SDK_INT == 19 || f.g()) {
                            i2 = e.this.n;
                        } else if (!e.this.f.e) {
                            i = height3;
                            if (e.this.f.e && height3 == e.this.n) {
                                height3 -= e.this.n;
                            }
                        } else {
                            i2 = e.this.n;
                        }
                        i = height3 - i2;
                        if (e.this.f.e) {
                            height3 -= e.this.n;
                        }
                    }
                    if (i != e.this.k) {
                        if (e.this.f.s) {
                            e.this.d.setPadding(0, e.this.l + e.this.m, 0, height3);
                        } else if (e.this.f.n) {
                            e.this.d.setPadding(0, e.this.l, 0, height3);
                        } else {
                            e.this.d.setPadding(0, 0, 0, height3);
                        }
                        e.this.k = i;
                        if (e.this.f.z != null) {
                            if (i <= e.this.n) {
                                z = false;
                            }
                            e.this.f.z.a(z, i);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.View] */
    private e(Activity activity, Window window) {
        this.a = activity;
        this.b = window;
        this.c = this.b.getDecorView();
        FrameLayout frameLayout = (FrameLayout) this.c.findViewById(16908290);
        this.e = frameLayout.getChildAt(0);
        ?? r3 = this.e;
        this.d = r3 != 0 ? r3 : frameLayout;
        this.g = this.d.getPaddingLeft();
        this.h = this.d.getPaddingTop();
        this.i = this.d.getPaddingRight();
        this.j = this.d.getPaddingBottom();
        com.gyf.barlibrary.a aVar = new com.gyf.barlibrary.a(this.a);
        this.l = aVar.d();
        this.n = aVar.b();
        this.m = aVar.a();
        this.o = aVar.f();
    }

    public void b(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.b.setSoftInputMode(i);
            this.c.getViewTreeObserver().addOnGlobalLayoutListener(this.p);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static e a(Activity activity, Window window) {
        return new e(activity, window);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(b bVar) {
        this.f = bVar;
    }

    public void a(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.b.setSoftInputMode(i);
            this.c.getViewTreeObserver().removeOnGlobalLayoutListener(this.p);
        }
    }
}

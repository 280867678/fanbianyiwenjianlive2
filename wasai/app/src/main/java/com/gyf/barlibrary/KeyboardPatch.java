package com.gyf.barlibrary;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;

/* renamed from: com.gyf.barlibrary.f */
/* loaded from: classes.dex */
public class KeyboardPatch {

    /* renamed from: a */
    private Activity f15135a;

    /* renamed from: b */
    private Window f15136b;

    /* renamed from: c */
    private View f15137c;

    /* renamed from: d */
    private View f15138d;

    /* renamed from: e */
    private View f15139e;

    /* renamed from: f */
    private BarParams f15140f;

    /* renamed from: g */
    private int f15141g;

    /* renamed from: h */
    private int f15142h;

    /* renamed from: i */
    private int f15143i;

    /* renamed from: j */
    private int f15144j;

    /* renamed from: k */
    private int f15145k;

    /* renamed from: l */
    private int f15146l;

    /* renamed from: m */
    private int f15147m;

    /* renamed from: n */
    private int f15148n;

    /* renamed from: o */
    private boolean f15149o;

    /* renamed from: p */
    private ViewTreeObserver.OnGlobalLayoutListener f15150p = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.gyf.barlibrary.f.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int i;
            if (KeyboardPatch.this.f15149o) {
                Rect rect = new Rect();
                KeyboardPatch.this.f15137c.getWindowVisibleDisplayFrame(rect);
                boolean z = true;
                if (KeyboardPatch.this.f15140f.f15086D) {
                    int height = (KeyboardPatch.this.f15138d.getHeight() - rect.bottom) - KeyboardPatch.this.f15148n;
                    if (KeyboardPatch.this.f15140f.f15088F != null) {
                        if (height <= KeyboardPatch.this.f15148n) {
                            z = false;
                        }
                        KeyboardPatch.this.f15140f.f15088F.m9628a(z, height);
                    }
                } else if (KeyboardPatch.this.f15139e != null) {
                    int height2 = KeyboardPatch.this.f15140f.f15112w ? ((KeyboardPatch.this.f15138d.getHeight() + KeyboardPatch.this.f15146l) + KeyboardPatch.this.f15147m) - rect.bottom : KeyboardPatch.this.f15140f.f15103n ? (KeyboardPatch.this.f15138d.getHeight() + KeyboardPatch.this.f15146l) - rect.bottom : KeyboardPatch.this.f15138d.getHeight() - rect.bottom;
                    int i2 = KeyboardPatch.this.f15140f.f15094e ? height2 - KeyboardPatch.this.f15148n : height2;
                    if (KeyboardPatch.this.f15140f.f15094e && height2 == KeyboardPatch.this.f15148n) {
                        height2 -= KeyboardPatch.this.f15148n;
                    }
                    if (i2 != KeyboardPatch.this.f15145k) {
                        KeyboardPatch.this.f15138d.setPadding(KeyboardPatch.this.f15141g, KeyboardPatch.this.f15142h, KeyboardPatch.this.f15143i, height2 + KeyboardPatch.this.f15144j);
                        KeyboardPatch.this.f15145k = i2;
                        if (KeyboardPatch.this.f15140f.f15088F != null) {
                            if (i2 <= KeyboardPatch.this.f15148n) {
                                z = false;
                            }
                            KeyboardPatch.this.f15140f.f15088F.m9628a(z, i2);
                        }
                    }
                } else {
                    int height3 = KeyboardPatch.this.f15138d.getHeight() - rect.bottom;
                    if (!KeyboardPatch.this.f15140f.f15083A || !KeyboardPatch.this.f15140f.f15084B) {
                        i = height3;
                    } else {
                        i = (Build.VERSION.SDK_INT == 19 || OSUtils.m9634f()) ? height3 - KeyboardPatch.this.f15148n : !KeyboardPatch.this.f15140f.f15094e ? height3 : height3 - KeyboardPatch.this.f15148n;
                        if (KeyboardPatch.this.f15140f.f15094e && height3 == KeyboardPatch.this.f15148n) {
                            height3 -= KeyboardPatch.this.f15148n;
                        }
                    }
                    if (i != KeyboardPatch.this.f15145k) {
                        if (KeyboardPatch.this.f15140f.f15112w) {
                            KeyboardPatch.this.f15138d.setPadding(0, KeyboardPatch.this.f15146l + KeyboardPatch.this.f15147m, 0, height3);
                        } else if (KeyboardPatch.this.f15140f.f15103n) {
                            KeyboardPatch.this.f15138d.setPadding(0, KeyboardPatch.this.f15146l, 0, height3);
                        } else {
                            KeyboardPatch.this.f15138d.setPadding(0, 0, 0, height3);
                        }
                        KeyboardPatch.this.f15145k = i;
                        if (KeyboardPatch.this.f15140f.f15088F != null) {
                            if (i <= KeyboardPatch.this.f15148n) {
                                z = false;
                            }
                            KeyboardPatch.this.f15140f.f15088F.m9628a(z, i);
                        }
                    }
                }
            }
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.View] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private KeyboardPatch(android.app.Activity r2, android.view.Window r3) {
        /*
            r1 = this;
            r1.<init>()
            com.gyf.barlibrary.f$1 r0 = new com.gyf.barlibrary.f$1
            r0.<init>()
            r1.f15150p = r0
            r1.f15135a = r2
            r1.f15136b = r3
            android.view.Window r2 = r1.f15136b
            android.view.View r2 = r2.getDecorView()
            r1.f15137c = r2
            android.view.View r2 = r1.f15137c
            r3 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r2 = r2.findViewById(r3)
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            r3 = 0
            android.view.View r3 = r2.getChildAt(r3)
            r1.f15139e = r3
            android.view.View r3 = r1.f15139e
            if (r3 == 0) goto L_0x002d
            r2 = r3
        L_0x002d:
            r1.f15138d = r2
            android.view.View r2 = r1.f15138d
            int r2 = r2.getPaddingLeft()
            r1.f15141g = r2
            android.view.View r2 = r1.f15138d
            int r2 = r2.getPaddingTop()
            r1.f15142h = r2
            android.view.View r2 = r1.f15138d
            int r2 = r2.getPaddingRight()
            r1.f15143i = r2
            android.view.View r2 = r1.f15138d
            int r2 = r2.getPaddingBottom()
            r1.f15144j = r2
            com.gyf.barlibrary.a r2 = new com.gyf.barlibrary.a
            android.app.Activity r3 = r1.f15135a
            r2.<init>(r3)
            int r3 = r2.m9706b()
            r1.f15146l = r3
            int r3 = r2.m9700e()
            r1.f15148n = r3
            int r3 = r2.m9703c()
            r1.f15147m = r3
            boolean r2 = r2.m9710a()
            r1.f15149o = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gyf.barlibrary.KeyboardPatch.<init>(android.app.Activity, android.view.Window):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static KeyboardPatch m9657a(Activity activity, Window window) {
        return new KeyboardPatch(activity, window);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m9656a(BarParams cVar) {
        this.f15140f = cVar;
    }

    /* renamed from: a */
    public void m9658a(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f15136b.setSoftInputMode(i);
            this.f15137c.getViewTreeObserver().addOnGlobalLayoutListener(this.f15150p);
        }
    }

    /* renamed from: b */
    public void m9653b(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.f15136b.setSoftInputMode(i);
            this.f15137c.getViewTreeObserver().removeOnGlobalLayoutListener(this.f15150p);
        }
    }
}

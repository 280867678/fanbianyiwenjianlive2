package com.google.android.exoplayer2.util;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

/* renamed from: com.google.android.exoplayer2.util.sn */
/* loaded from: classes6.dex */
public class ViewTreeObserver$OnGlobalLayoutListenerC1863sn implements ViewTreeObserver.OnGlobalLayoutListener {
    public int OooO;
    public C1934un OooO0Oo;
    public View OooO0o;
    public Window OooO0o0;
    public View OooO0oO;
    public View OooO0oo;
    public int OooOO0;
    public int OooOO0O;
    public int OooOO0o;
    public boolean OooOOO;
    public int OooOOO0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.view.View] */
    public ViewTreeObserver$OnGlobalLayoutListenerC1863sn(C1934un unVar) {
        this.OooO = 0;
        this.OooOO0 = 0;
        this.OooOO0O = 0;
        this.OooOO0o = 0;
        this.OooO0Oo = unVar;
        Window OooOooO = unVar.OooOooO();
        this.OooO0o0 = OooOooO;
        View decorView = OooOooO.getDecorView();
        this.OooO0o = decorView;
        FrameLayout frameLayout = (FrameLayout) decorView.findViewById(16908290);
        if (unVar.Oooo0o()) {
            Fragment OooOoo = unVar.OooOoo();
            if (OooOoo != null) {
                this.OooO0oo = OooOoo.getView();
            } else {
                android.app.Fragment OooOo0O = unVar.OooOo0O();
                if (OooOo0O != null) {
                    this.OooO0oo = OooOo0O.getView();
                }
            }
        } else {
            View childAt = frameLayout.getChildAt(0);
            this.OooO0oo = childAt;
            if (childAt != null && (childAt instanceof DrawerLayout)) {
                this.OooO0oo = ((DrawerLayout) childAt).getChildAt(0);
            }
        }
        View view = this.OooO0oo;
        if (view != null) {
            this.OooO = view.getPaddingLeft();
            this.OooOO0 = this.OooO0oo.getPaddingTop();
            this.OooOO0O = this.OooO0oo.getPaddingRight();
            this.OooOO0o = this.OooO0oo.getPaddingBottom();
        }
        ?? r4 = this.OooO0oo;
        this.OooO0oO = r4 != 0 ? r4 : frameLayout;
    }

    public void OooO00o() {
        if (Build.VERSION.SDK_INT >= 19 && this.OooOOO) {
            this.OooO0o.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            this.OooOOO = false;
        }
    }

    public void OooO0O0() {
        if (Build.VERSION.SDK_INT >= 19 && this.OooOOO) {
            if (this.OooO0oo != null) {
                this.OooO0oO.setPadding(this.OooO, this.OooOO0, this.OooOO0O, this.OooOO0o);
            } else {
                this.OooO0oO.setPadding(this.OooO0Oo.OooOo(), this.OooO0Oo.OooOoO(), this.OooO0Oo.OooOoO0(), this.OooO0Oo.OooOo0o());
            }
        }
    }

    public void OooO0OO(int i) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.OooO0o0.setSoftInputMode(i);
            if (!this.OooOOO) {
                this.OooO0o.getViewTreeObserver().addOnGlobalLayoutListener(this);
                this.OooOOO = true;
            }
        }
    }

    public void OooO0Oo() {
        this.OooOOO0 = 0;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i;
        C1934un unVar = this.OooO0Oo;
        if (unVar != null && unVar.OooOo0() != null && this.OooO0Oo.OooOo0().Oooo000) {
            C1646mn OooOo00 = this.OooO0Oo.OooOo00();
            int OooO0Oo = OooOo00.OooOOO0() ? OooOo00.OooO0Oo() : OooOo00.OooO0oO();
            Rect rect = new Rect();
            this.OooO0o.getWindowVisibleDisplayFrame(rect);
            int height = this.OooO0oO.getHeight() - rect.bottom;
            if (height != this.OooOOO0) {
                this.OooOOO0 = height;
                boolean z = true;
                int i2 = 0;
                if (C1934un.OooO0o0(this.OooO0o0.getDecorView().findViewById(16908290))) {
                    height -= OooO0Oo;
                    if (height <= OooO0Oo) {
                        z = false;
                    }
                } else if (this.OooO0oo != null) {
                    if (this.OooO0Oo.OooOo0().OooOooo) {
                        height += this.OooO0Oo.OooOOo() + OooOo00.OooOO0();
                    }
                    if (this.OooO0Oo.OooOo0().OooOoO0) {
                        height += OooOo00.OooOO0();
                    }
                    if (height > OooO0Oo) {
                        i = this.OooOO0o + height;
                    } else {
                        i = 0;
                        z = false;
                    }
                    this.OooO0oO.setPadding(this.OooO, this.OooOO0, this.OooOO0O, i);
                } else {
                    int OooOo0o = this.OooO0Oo.OooOo0o();
                    height -= OooO0Oo;
                    if (height > OooO0Oo) {
                        OooOo0o = height + OooO0Oo;
                    } else {
                        z = false;
                    }
                    this.OooO0oO.setPadding(this.OooO0Oo.OooOo(), this.OooO0Oo.OooOoO(), this.OooO0Oo.OooOoO0(), OooOo0o);
                }
                if (height >= 0) {
                    i2 = height;
                }
                if (this.OooO0Oo.OooOo0().Oooo0o0 != null) {
                    this.OooO0Oo.OooOo0().Oooo0o0.OooO00o(z, i2);
                }
                if (!z && this.OooO0Oo.OooOo0().OooOOO0 != EnumC1682nn.FLAG_SHOW_BAR) {
                    this.OooO0Oo.OoooOO0();
                }
                if (!z) {
                    this.OooO0Oo.OooOO0();
                }
            }
        }
    }
}

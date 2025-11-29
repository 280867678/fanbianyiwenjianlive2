package com.google.android.exoplayer2.util;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Build;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.gyf.immersionbar.NotchUtils;

/* renamed from: com.google.android.exoplayer2.util.wn */
/* loaded from: classes6.dex */
public class RunnableC2007wn implements Runnable {
    public C1934un OooO0Oo;
    public AbstractC1219ao OooO0o;
    public C1755pn OooO0o0;
    public int OooO0oO;

    public RunnableC2007wn(Object obj) {
        if (obj instanceof Activity) {
            if (this.OooO0Oo == null) {
                this.OooO0Oo = new C1934un((Activity) obj);
            }
        } else if (obj instanceof Fragment) {
            if (this.OooO0Oo != null) {
                return;
            }
            if (obj instanceof DialogFragment) {
                this.OooO0Oo = new C1934un((DialogFragment) obj);
            } else {
                this.OooO0Oo = new C1934un((Fragment) obj);
            }
        } else if ((obj instanceof android.app.Fragment) && this.OooO0Oo == null) {
            if (obj instanceof android.app.DialogFragment) {
                this.OooO0Oo = new C1934un((android.app.DialogFragment) obj);
            } else {
                this.OooO0Oo = new C1934un((android.app.Fragment) obj);
            }
        }
    }

    public final void OooO00o(Configuration configuration) {
        C1934un unVar = this.OooO0Oo;
        if (unVar != null && unVar.Oooo0o0() && Build.VERSION.SDK_INT >= 19) {
            AbstractC1219ao aoVar = this.OooO0Oo.OooOo0().Oooo0oO;
            this.OooO0o = aoVar;
            if (aoVar != null) {
                Activity OooOOoo = this.OooO0Oo.OooOOoo();
                if (this.OooO0o0 == null) {
                    this.OooO0o0 = new C1755pn();
                }
                this.OooO0o0.OooO(configuration.orientation == 1);
                int rotation = OooOOoo.getWindowManager().getDefaultDisplay().getRotation();
                if (rotation == 1) {
                    this.OooO0o0.OooO0O0(true);
                    this.OooO0o0.OooO0OO(false);
                } else if (rotation == 3) {
                    this.OooO0o0.OooO0O0(false);
                    this.OooO0o0.OooO0OO(true);
                } else {
                    this.OooO0o0.OooO0O0(false);
                    this.OooO0o0.OooO0OO(false);
                }
                OooOOoo.getWindow().getDecorView().post(this);
            }
        }
    }

    public C1934un OooO0O0() {
        return this.OooO0Oo;
    }

    public void OooO0OO(Configuration configuration) {
        OooO00o(configuration);
    }

    public void OooO0Oo(Configuration configuration) {
        C1934un unVar = this.OooO0Oo;
        if (unVar != null) {
            unVar.OoooO00(configuration);
            OooO00o(configuration);
        }
    }

    public void OooO0o() {
        C1934un unVar = this.OooO0Oo;
        if (unVar != null) {
            unVar.OoooO0O();
        }
    }

    public void OooO0o0() {
        this.OooO0o0 = null;
        C1934un unVar = this.OooO0Oo;
        if (unVar != null) {
            unVar.OoooO0();
            this.OooO0Oo = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C1934un unVar = this.OooO0Oo;
        if (unVar != null && unVar.OooOOoo() != null) {
            Activity OooOOoo = this.OooO0Oo.OooOOoo();
            C1646mn mnVar = new C1646mn(OooOOoo);
            this.OooO0o0.OooOO0(mnVar.OooOO0());
            this.OooO0o0.OooO0Oo(mnVar.OooOO0o());
            this.OooO0o0.OooO0o0(mnVar.OooO0Oo());
            this.OooO0o0.OooO0o(mnVar.OooO0oO());
            this.OooO0o0.OooO00o(mnVar.OooO00o());
            boolean hasNotchScreen = NotchUtils.hasNotchScreen(OooOOoo);
            this.OooO0o0.OooO0oo(hasNotchScreen);
            if (hasNotchScreen && this.OooO0oO == 0) {
                int notchHeight = NotchUtils.getNotchHeight(OooOOoo);
                this.OooO0oO = notchHeight;
                this.OooO0o0.OooO0oO(notchHeight);
            }
            this.OooO0o.OooO00o(this.OooO0o0);
        }
    }
}

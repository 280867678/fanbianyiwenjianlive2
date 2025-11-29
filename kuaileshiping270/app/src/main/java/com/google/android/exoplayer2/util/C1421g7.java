package com.google.android.exoplayer2.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.didi.drouter.router.ActivityCompat2;
import com.didi.drouter.router.ResultAgent;
import com.google.android.exoplayer2.util.AbstractC1386f7;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.google.android.exoplayer2.util.g7 */
/* loaded from: classes6.dex */
public class C1421g7 {

    /* renamed from: com.google.android.exoplayer2.util.g7$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o implements Runnable {
        public final /* synthetic */ C2065y7 OooO0Oo;
        public final /* synthetic */ AbstractC2064y6 OooO0o;
        public final /* synthetic */ C1313d7 OooO0o0;
        public final /* synthetic */ C1349e7 OooO0oO;
        public final /* synthetic */ AbstractC1386f7 OooO0oo;

        public OooO00o(C2065y7 y7Var, C1313d7 d7Var, AbstractC2064y6 y6Var, C1349e7 e7Var, AbstractC1386f7 f7Var) {
            this.OooO0Oo = y7Var;
            this.OooO0o0 = d7Var;
            this.OooO0o = y6Var;
            this.OooO0oO = e7Var;
            this.OooO0oo = f7Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.OooO0Oo.OooOoO()) {
                C1387f8.OooO0o0().OooO0oO("request \"%s\" will hold", this.OooO0o0.OooOO0());
            }
            this.OooO0o.OooO00o(this.OooO0o0, this.OooO0oO);
            if (!this.OooO0Oo.OooOoO() || this.OooO0oo == null) {
                ResultAgent.OooO0oO(this.OooO0o0, "complete");
            } else {
                C1276c7.OooO0O0(this.OooO0o0, this.OooO0oO);
            }
        }
    }

    public static void OooO00o(C1313d7 d7Var, C2065y7 y7Var, C1349e7 e7Var, AbstractC1386f7 f7Var) {
        C1387f8 OooO0o0 = C1387f8.OooO0o0();
        Object[] objArr = new Object[2];
        objArr[0] = d7Var.OooOO0();
        objArr[1] = y7Var.OooOOO() != null ? y7Var.OooOOO().getSimpleName() : y7Var.OooO();
        OooO0o0.OooO0O0("request \"%s\", class \"%s\" start execute", objArr);
        int OooOOOo = y7Var.OooOOOo();
        if (OooOOOo == 1) {
            OooO0O0(d7Var, y7Var, e7Var, f7Var);
        } else if (OooOOOo == 2) {
            OooO0OO(d7Var, y7Var, e7Var);
        } else if (OooOOOo == 3) {
            OooO0o0(d7Var, y7Var, e7Var);
        } else if (OooOOOo == 4) {
            OooO0Oo(d7Var, y7Var, e7Var, f7Var);
        }
    }

    public static void OooO0O0(C1313d7 d7Var, C2065y7 y7Var, C1349e7 e7Var, AbstractC1386f7 f7Var) {
        Context OooO = d7Var.OooO();
        Intent OooOO0 = y7Var.OooOO0();
        if (OooOO0 == null) {
            OooOO0 = new Intent();
            OooOO0.setClassName(OooO, y7Var.OooO0o());
        }
        if (d7Var.OooO0O0().containsKey("DRouter_start_activity_flags")) {
            OooOO0.setFlags(d7Var.OooO0OO("DRouter_start_activity_flags"));
        }
        boolean z = OooO instanceof Activity;
        if (!z) {
            OooOO0.addFlags(268435456);
        }
        OooOO0.putExtra("DRouter_start_activity_request_number", d7Var.OooOO0());
        OooOO0.putExtras(d7Var.OooO0O0());
        boolean containsKey = d7Var.OooO0O0().containsKey("DRouter_start_activity_request_code");
        int OooO0OO = containsKey ? d7Var.OooO0OO("DRouter_start_activity_request_code") : 1024;
        if (z && (f7Var instanceof AbstractC1386f7.OooO00o)) {
            ActivityCompat2.OooO0oo((Activity) OooO, OooOO0, OooO0OO, (AbstractC1386f7.OooO00o) f7Var);
        } else if (!z || !containsKey) {
            ContextCompat.startActivity(OooO, OooOO0, OooOO0.getBundleExtra("DRouter_start_activity_options"));
        } else {
            ActivityCompat.startActivityForResult((Activity) OooO, OooOO0, OooO0OO, OooOO0.getBundleExtra("DRouter_start_activity_options"));
        }
        int[] OooO0Oo = d7Var.OooO0Oo("DRouter_start_activity_animation");
        if (z && OooO0Oo != null && OooO0Oo.length == 2) {
            ((Activity) OooO).overridePendingTransition(OooO0Oo[0], OooO0Oo[1]);
        }
        e7Var.OooO0o = true;
        if (!y7Var.OooOoO() || f7Var == null) {
            ResultAgent.OooO0oO(d7Var, "complete");
            return;
        }
        C1387f8.OooO0o0().OooO0oO("request \"%s\" will be hold", d7Var.OooOO0());
        C1276c7.OooO0O0(d7Var, e7Var);
    }

    public static void OooO0OO(C1313d7 d7Var, C2065y7 y7Var, C1349e7 e7Var) {
        e7Var.OooO0o0 = y7Var.OooOOO();
        if (d7Var.OooO0O0().getBoolean("DRouter_start_fragment_new_instance", true)) {
            Object obj = null;
            if (y7Var.OooOOOO() != null) {
                obj = y7Var.OooOOOO().OooO00o(null);
            }
            if (obj instanceof Fragment) {
                Fragment fragment = (Fragment) obj;
                e7Var.OooO0oO = fragment;
                fragment.setArguments(d7Var.OooO0O0());
            }
        }
        ResultAgent.OooO0oO(d7Var, "complete");
    }

    public static void OooO0Oo(C1313d7 d7Var, C2065y7 y7Var, C1349e7 e7Var, AbstractC1386f7 f7Var) {
        AbstractC2064y6 OooO = y7Var.OooO();
        if (OooO == null) {
            OooO = y7Var.OooOOOO() != null ? (AbstractC2064y6) y7Var.OooOOOO().OooO00o(null) : null;
        }
        AbstractC2064y6 y6Var = OooO;
        if (y6Var != null) {
            C1350e8.OooO00o(y7Var.OooOo00(), new OooO00o(y7Var, d7Var, y6Var, e7Var, f7Var));
        } else {
            ResultAgent.OooO0oO(d7Var, IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
        }
    }

    public static void OooO0o0(C1313d7 d7Var, C2065y7 y7Var, C1349e7 e7Var) {
        e7Var.OooO0o0 = y7Var.OooOOO();
        if (d7Var.OooO0O0().getBoolean("DRouter_start_view_new_instance", true)) {
            Object OooO00o2 = y7Var.OooOOOO() != null ? y7Var.OooOOOO().OooO00o(d7Var.OooO()) : null;
            if (OooO00o2 instanceof View) {
                View view = (View) OooO00o2;
                e7Var.OooO0oo = view;
                view.setTag(d7Var.OooO0O0());
            }
        }
        ResultAgent.OooO0oO(d7Var, "complete");
    }
}

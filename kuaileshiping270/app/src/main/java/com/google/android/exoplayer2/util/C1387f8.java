package com.google.android.exoplayer2.util;

import android.util.Log;
import android.widget.Toast;

/* renamed from: com.google.android.exoplayer2.util.f8 */
/* loaded from: classes6.dex */
public class C1387f8 {
    public static AbstractC1240b8 OooO0O0 = new OooO0O0(null);
    public static final C1387f8 OooO0OO = new C1387f8("DRouterCore");
    public final String OooO00o;

    /* renamed from: com.google.android.exoplayer2.util.f8$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o implements Runnable {
        public final /* synthetic */ String OooO0Oo;
        public final /* synthetic */ Object[] OooO0o0;

        public OooO00o(String str, Object[] objArr) {
            this.OooO0Oo = str;
            this.OooO0o0 = objArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            Toast.makeText(C1810r6.OooO0OO(), C1387f8.OooO0Oo(this.OooO0Oo, this.OooO0o0), 0).show();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.f8$OooO0O0 */
    /* loaded from: classes6.dex */
    public static class OooO0O0 implements AbstractC1240b8 {
        public OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1240b8
        public void OooO00o(String str, String str2) {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1240b8
        public void OooO0O0(String str, String str2) {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1240b8
        public void OooO0OO(String str, String str2) {
        }

        public /* synthetic */ OooO0O0(OooO00o oooO00o) {
            this();
        }
    }

    public C1387f8(String str) {
        this.OooO00o = str;
    }

    public static String OooO0Oo(String str, Object... objArr) {
        if (objArr == null) {
            return str;
        }
        for (int i = 0; i < objArr.length; i++) {
            if (objArr[i] instanceof Throwable) {
                objArr[i] = Log.getStackTraceString((Throwable) objArr[i]);
            }
        }
        return String.format(str, objArr);
    }

    public static void OooO0o(String str, Object... objArr) {
        C1350e8.OooO0O0(new OooO00o(str, objArr));
    }

    public static C1387f8 OooO0o0() {
        return OooO0OO;
    }

    public void OooO0O0(String str, Object... objArr) {
        AbstractC1240b8 b8Var;
        if (str != null && (b8Var = OooO0O0) != null) {
            b8Var.OooO0OO(this.OooO00o, OooO0Oo(str, objArr));
        }
    }

    public void OooO0OO(String str, Object... objArr) {
        AbstractC1240b8 b8Var;
        if (str != null && (b8Var = OooO0O0) != null) {
            b8Var.OooO0O0(this.OooO00o, OooO0Oo(str, objArr));
        }
    }

    public void OooO0oO(String str, Object... objArr) {
        AbstractC1240b8 b8Var;
        if (str != null && (b8Var = OooO0O0) != null) {
            b8Var.OooO00o(this.OooO00o, OooO0Oo(str, objArr));
        }
    }
}

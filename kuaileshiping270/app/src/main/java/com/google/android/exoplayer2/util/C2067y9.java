package com.google.android.exoplayer2.util;

import android.text.TextUtils;

/* renamed from: com.google.android.exoplayer2.util.y9 */
/* loaded from: classes6.dex */
public final class C2067y9 {
    public static C2067y9 OooO0OO;
    public String OooO00o;
    public String OooO0O0;

    public static C2067y9 OooO00o() {
        if (OooO0OO == null) {
            OooO0OO = new C2067y9();
        }
        return OooO0OO;
    }

    public static boolean OooO0Oo() {
        return C1887ta.OooO00o() == 0;
    }

    public final String OooO0O0() {
        if (TextUtils.isEmpty(this.OooO00o)) {
            OooO0OO();
        }
        C1779qa.OooO0OO(3, "APIKeyProvider", "Getting streaming apikey: " + this.OooO00o);
        return this.OooO00o;
    }

    public final void OooO0OO() {
        if (TextUtils.isEmpty(this.OooO00o)) {
            this.OooO00o = this.OooO0O0;
            if (!OooO0Oo()) {
                this.OooO00o += "0";
            }
            C1779qa.OooO0OO(3, "APIKeyProvider", "Generating a streaming apikey: " + this.OooO00o);
        }
    }
}

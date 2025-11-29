package com.google.android.exoplayer2.util;

import android.content.Context;
import java.io.File;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.ia */
/* loaded from: classes6.dex */
public final class C1493ia {
    public final File OooO00o;
    public boolean OooO0O0;
    public String OooO0OO;

    public C1493ia() {
        this(C1742p9.OooO00o());
    }

    public final synchronized Map<String, List<String>> OooO00o() {
        if (!this.OooO0O0) {
            this.OooO0O0 = true;
            C1779qa.OooO0OO(4, "InstallLogger", "Loading referrer info from file: " + this.OooO00o.getAbsolutePath());
            String OooO0o = C1744pb.OooO0o(this.OooO00o);
            C1779qa.OooO0o0("InstallLogger", "Referrer file contents: ".concat(String.valueOf(OooO0o)));
            OooO0O0(OooO0o);
        }
        return C1528ja.OooO00o(this.OooO0OO);
    }

    public final void OooO0O0(String str) {
        if (str != null) {
            this.OooO0OO = str;
        }
    }

    public C1493ia(Context context) {
        this.OooO00o = context.getFileStreamPath(".flurryinstallreceiver.");
        C1779qa.OooO0OO(3, "InstallLogger", "Referrer file name if it exists:  " + this.OooO00o);
    }
}

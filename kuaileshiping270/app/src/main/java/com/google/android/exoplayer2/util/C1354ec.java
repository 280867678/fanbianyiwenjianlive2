package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* renamed from: com.google.android.exoplayer2.util.ec */
/* loaded from: classes6.dex */
public final class C1354ec {

    /* renamed from: com.google.android.exoplayer2.util.ec$OooO00o */
    /* loaded from: classes6.dex */
    public static class OooO00o implements FilenameFilter {
        public final /* synthetic */ Pattern OooO00o;

        public OooO00o(Pattern pattern) {
            this.OooO00o = pattern;
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return this.OooO00o.matcher(str).matches();
        }
    }

    public static boolean OooO00o() {
        File file = new File(OooO0o());
        if (!file.exists()) {
            return file.mkdirs();
        }
        return true;
    }

    public static boolean OooO0O0(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.delete();
        }
        return true;
    }

    public static String OooO0OO() {
        return OooO0o() + File.separator + "fCompleted";
    }

    public static boolean OooO0Oo(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    public static String OooO0o() {
        return C1744pb.OooO00o().toString() + File.separator + ".fstreaming";
    }

    public static String OooO0o0() {
        return OooO0o() + File.separator + "fInProgress";
    }
}

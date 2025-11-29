package com.google.android.exoplayer2.util;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;

/* renamed from: com.google.android.exoplayer2.util.hv */
/* loaded from: classes5.dex */
public class C1477hv extends C1443gv {
    public static final void OooO00o(File file, byte[] bArr) {
        FileOutputStream fileOutputStream;
        C1907tw.OooO0o0(file, "$this$writeBytes");
        C1907tw.OooO0o0(bArr, "array");
        try {
            new FileOutputStream(file).write(bArr);
            C2122zs zsVar = C2122zs.OooO00o;
            th = null;
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public static final void OooO0O0(File file, String str, Charset charset) {
        C1907tw.OooO0o0(file, "$this$writeText");
        C1907tw.OooO0o0(str, "text");
        C1907tw.OooO0o0(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C1907tw.OooO0Oo(bytes, "(this as java.lang.String).getBytes(charset)");
        OooO00o(file, bytes);
    }

    public static /* synthetic */ void OooO0OO(File file, String str, Charset charset, int i, Object obj) {
        if ((i & 2) != 0) {
            charset = C1411fy.OooO00o;
        }
        OooO0O0(file, str, charset);
    }
}

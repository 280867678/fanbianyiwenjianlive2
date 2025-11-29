package androidx.core.util;

import android.util.AtomicFile;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1411fy;
import com.google.android.exoplayer2.util.C1872sw;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import java.io.FileOutputStream;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public final class AtomicFileKt {
    @RequiresApi(17)
    public static final byte[] readBytes(AtomicFile atomicFile) {
        C1907tw.OooO0o0(atomicFile, "<this>");
        byte[] readFully = atomicFile.readFully();
        C1907tw.OooO0Oo(readFully, "readFully()");
        return readFully;
    }

    @RequiresApi(17)
    public static final String readText(AtomicFile atomicFile, Charset charset) {
        C1907tw.OooO0o0(atomicFile, "<this>");
        C1907tw.OooO0o0(charset, "charset");
        byte[] readFully = atomicFile.readFully();
        C1907tw.OooO0Oo(readFully, "readFully()");
        return new String(readFully, charset);
    }

    public static /* synthetic */ String readText$default(AtomicFile atomicFile, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C1411fy.OooO00o;
        }
        return readText(atomicFile, charset);
    }

    @RequiresApi(17)
    public static final void tryWrite(AtomicFile atomicFile, AbstractC2015wv<? super FileOutputStream, C2122zs> wvVar) {
        C1907tw.OooO0o0(atomicFile, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        FileOutputStream startWrite = atomicFile.startWrite();
        try {
            C1907tw.OooO0Oo(startWrite, "stream");
            wvVar.invoke(startWrite);
            C1872sw.OooO0O0(1);
            atomicFile.finishWrite(startWrite);
            C1872sw.OooO00o(1);
        } catch (Throwable th) {
            C1872sw.OooO0O0(1);
            atomicFile.failWrite(startWrite);
            C1872sw.OooO00o(1);
            throw th;
        }
    }

    @RequiresApi(17)
    public static final void writeBytes(AtomicFile atomicFile, byte[] bArr) {
        C1907tw.OooO0o0(atomicFile, "<this>");
        C1907tw.OooO0o0(bArr, "array");
        FileOutputStream startWrite = atomicFile.startWrite();
        try {
            C1907tw.OooO0Oo(startWrite, "stream");
            startWrite.write(bArr);
            atomicFile.finishWrite(startWrite);
        } catch (Throwable th) {
            atomicFile.failWrite(startWrite);
            throw th;
        }
    }

    @RequiresApi(17)
    public static final void writeText(AtomicFile atomicFile, String str, Charset charset) {
        C1907tw.OooO0o0(atomicFile, "<this>");
        C1907tw.OooO0o0(str, "text");
        C1907tw.OooO0o0(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C1907tw.OooO0Oo(bytes, "(this as java.lang.String).getBytes(charset)");
        writeBytes(atomicFile, bytes);
    }

    public static /* synthetic */ void writeText$default(AtomicFile atomicFile, String str, Charset charset, int i, Object obj) {
        if ((i & 2) != 0) {
            charset = C1411fy.OooO00o;
        }
        writeText(atomicFile, str, charset);
    }
}

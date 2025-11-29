package com.google.android.exoplayer2.util;

import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;

/* renamed from: com.google.android.exoplayer2.util.iv */
/* loaded from: classes5.dex */
public final class C1512iv {
    public static final long OooO00o(Reader reader, Writer writer, int i) {
        C1907tw.OooO0o0(reader, "$this$copyTo");
        C1907tw.OooO0o0(writer, "out");
        char[] cArr = new char[i];
        int read = reader.read(cArr);
        long j = 0;
        while (read >= 0) {
            writer.write(cArr, 0, read);
            j += read;
            read = reader.read(cArr);
        }
        return j;
    }

    public static /* synthetic */ long OooO0O0(Reader reader, Writer writer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return OooO00o(reader, writer, i);
    }

    public static final String OooO0OO(Reader reader) {
        C1907tw.OooO0o0(reader, "$this$readText");
        StringWriter stringWriter = new StringWriter();
        OooO0O0(reader, stringWriter, 0, 2, null);
        String stringWriter2 = stringWriter.toString();
        C1907tw.OooO0Oo(stringWriter2, "buffer.toString()");
        return stringWriter2;
    }
}

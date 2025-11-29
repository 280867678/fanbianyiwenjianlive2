package com.huawei.agconnect.p300a.p301a;

import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;

/* renamed from: com.huawei.agconnect.a.a.h */
/* loaded from: classes.dex */
public final class C3186h {
    /* renamed from: a */
    public static String m9461a(InputStream inputStream, String str) throws UnsupportedEncodingException, IOException {
        StringWriter stringWriter = new StringWriter();
        m9460a(new InputStreamReader(inputStream, str), stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    public static void m9462a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                Log.e("Utils", "Exception when closing the 'Closeable'.");
            }
        }
    }

    /* renamed from: a */
    public static void m9460a(Reader reader, Writer writer) throws IOException {
        m9459a(reader, writer, new char[4096]);
    }

    /* renamed from: a */
    public static void m9459a(Reader reader, Writer writer, char[] cArr) throws IOException {
        while (true) {
            int read = reader.read(cArr);
            if (-1 != read) {
                writer.write(cArr, 0, read);
            } else {
                return;
            }
        }
    }
}

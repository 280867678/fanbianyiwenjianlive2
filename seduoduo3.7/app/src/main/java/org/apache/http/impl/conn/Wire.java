package org.apache.http.impl.conn;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.logging.Log;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class Wire {

    /* renamed from: a */
    public final Log f43771a;

    /* renamed from: b */
    public final String f43772b;

    public Wire(Log log, String str) {
        this.f43771a = log;
        this.f43772b = str;
    }

    /* renamed from: a */
    public final void m962a(String str, InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        while (true) {
            int read = inputStream.read();
            if (read == -1) {
                break;
            } else if (read == 13) {
                sb.append("[\\r]");
            } else if (read == 10) {
                sb.append("[\\n]\"");
                sb.insert(0, "\"");
                sb.insert(0, str);
                Log log = this.f43771a;
                log.mo2143a(this.f43772b + " " + sb.toString());
                sb.setLength(0);
            } else if (read < 32 || read > 127) {
                sb.append("[0x");
                sb.append(Integer.toHexString(read));
                sb.append("]");
            } else {
                sb.append((char) read);
            }
        }
        if (sb.length() > 0) {
            sb.append('\"');
            sb.insert(0, '\"');
            sb.insert(0, str);
            Log log2 = this.f43771a;
            log2.mo2143a(this.f43772b + " " + sb.toString());
        }
    }

    /* renamed from: b */
    public void m956b(byte[] bArr, int i, int i2) throws IOException {
        Args.m475a(bArr, "Output");
        m962a(">> ", new ByteArrayInputStream(bArr, i, i2));
    }

    /* renamed from: b */
    public void m957b(byte[] bArr) throws IOException {
        Args.m475a(bArr, "Output");
        m962a(">> ", new ByteArrayInputStream(bArr));
    }

    public Wire(Log log) {
        this(log, "");
    }

    /* renamed from: b */
    public void m959b(int i) throws IOException {
        m957b(new byte[]{(byte) i});
    }

    /* renamed from: b */
    public void m958b(String str) throws IOException {
        Args.m475a(str, "Output");
        m957b(str.getBytes());
    }

    /* renamed from: a */
    public boolean m965a() {
        return this.f43771a.mo2133c();
    }

    /* renamed from: a */
    public void m960a(byte[] bArr, int i, int i2) throws IOException {
        Args.m475a(bArr, "Input");
        m962a("<< ", new ByteArrayInputStream(bArr, i, i2));
    }

    /* renamed from: a */
    public void m961a(byte[] bArr) throws IOException {
        Args.m475a(bArr, "Input");
        m962a("<< ", new ByteArrayInputStream(bArr));
    }

    /* renamed from: a */
    public void m964a(int i) throws IOException {
        m961a(new byte[]{(byte) i});
    }

    /* renamed from: a */
    public void m963a(String str) throws IOException {
        Args.m475a(str, "Input");
        m961a(str.getBytes());
    }
}

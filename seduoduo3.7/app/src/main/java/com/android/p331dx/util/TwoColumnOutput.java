package com.android.p331dx.util;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;

/* renamed from: com.android.dx.util.TwoColumnOutput */
/* loaded from: classes.dex */
public final class TwoColumnOutput {

    /* renamed from: a */
    public final Writer f11144a;

    /* renamed from: b */
    public final int f11145b;

    /* renamed from: c */
    public final StringBuffer f11146c;

    /* renamed from: d */
    public final StringBuffer f11147d;

    /* renamed from: e */
    public final IndentingWriter f11148e;

    /* renamed from: f */
    public final IndentingWriter f11149f;

    public TwoColumnOutput(Writer writer, int i, int i2, String str) {
        if (writer == null) {
            throw new NullPointerException("out == null");
        } else if (i < 1) {
            throw new IllegalArgumentException("leftWidth < 1");
        } else if (i2 < 1) {
            throw new IllegalArgumentException("rightWidth < 1");
        } else if (str != null) {
            StringWriter stringWriter = new StringWriter(1000);
            StringWriter stringWriter2 = new StringWriter(1000);
            this.f11144a = writer;
            this.f11145b = i;
            this.f11146c = stringWriter.getBuffer();
            this.f11147d = stringWriter2.getBuffer();
            this.f11148e = new IndentingWriter(stringWriter, i);
            this.f11149f = new IndentingWriter(stringWriter2, i2, str);
        } else {
            throw new NullPointerException("spacer == null");
        }
    }

    /* renamed from: a */
    public static String m33261a(String str, int i, String str2, String str3, int i2) {
        StringWriter stringWriter = new StringWriter((str.length() + str3.length()) * 3);
        TwoColumnOutput twoColumnOutput = new TwoColumnOutput(stringWriter, i, i2, str2);
        try {
            twoColumnOutput.m33257d().write(str);
            twoColumnOutput.m33256e().write(str3);
            twoColumnOutput.m33263a();
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException("shouldn't happen", e);
        }
    }

    /* renamed from: b */
    public final void m33259b() throws IOException {
        m33260a(this.f11146c, this.f11148e);
        while (this.f11146c.length() != 0) {
            this.f11149f.write(10);
            m33255f();
        }
    }

    /* renamed from: c */
    public final void m33258c() throws IOException {
        m33260a(this.f11147d, this.f11149f);
        while (this.f11147d.length() != 0) {
            this.f11148e.write(10);
            m33255f();
        }
    }

    /* renamed from: d */
    public Writer m33257d() {
        return this.f11148e;
    }

    /* renamed from: e */
    public Writer m33256e() {
        return this.f11149f;
    }

    /* renamed from: f */
    public final void m33255f() throws IOException {
        int indexOf;
        while (true) {
            int indexOf2 = this.f11146c.indexOf("\n");
            if (indexOf2 >= 0 && (indexOf = this.f11147d.indexOf("\n")) >= 0) {
                if (indexOf2 != 0) {
                    this.f11144a.write(this.f11146c.substring(0, indexOf2));
                }
                if (indexOf != 0) {
                    m33262a(this.f11144a, this.f11145b - indexOf2);
                    this.f11144a.write(this.f11147d.substring(0, indexOf));
                }
                this.f11144a.write(10);
                this.f11146c.delete(0, indexOf2 + 1);
                this.f11147d.delete(0, indexOf + 1);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public void m33263a() {
        try {
            m33260a(this.f11146c, this.f11148e);
            m33260a(this.f11147d, this.f11149f);
            m33255f();
            m33259b();
            m33258c();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static void m33260a(StringBuffer stringBuffer, Writer writer) throws IOException {
        int length = stringBuffer.length();
        if (length != 0 && stringBuffer.charAt(length - 1) != '\n') {
            writer.write(10);
        }
    }

    /* renamed from: a */
    public static void m33262a(Writer writer, int i) throws IOException {
        while (i > 0) {
            writer.write(32);
            i--;
        }
    }
}

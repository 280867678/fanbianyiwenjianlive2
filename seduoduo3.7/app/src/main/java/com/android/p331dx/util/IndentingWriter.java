package com.android.p331dx.util;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

/* renamed from: com.android.dx.util.IndentingWriter */
/* loaded from: classes.dex */
public final class IndentingWriter extends FilterWriter {

    /* renamed from: a */
    public final String f11130a;

    /* renamed from: b */
    public final int f11131b;

    /* renamed from: c */
    public final int f11132c;

    /* renamed from: d */
    public int f11133d;

    /* renamed from: e */
    public boolean f11134e;

    /* renamed from: f */
    public int f11135f;

    public IndentingWriter(Writer writer, int i, String str) {
        super(writer);
        if (writer == null) {
            throw new NullPointerException("out == null");
        } else if (i < 0) {
            throw new IllegalArgumentException("width < 0");
        } else if (str != null) {
            this.f11131b = i != 0 ? i : Integer.MAX_VALUE;
            this.f11132c = i >> 1;
            this.f11130a = str.length() == 0 ? null : str;
            m33303a();
        } else {
            throw new NullPointerException("prefix == null");
        }
    }

    /* renamed from: a */
    public final void m33303a() {
        this.f11133d = 0;
        this.f11134e = this.f11132c != 0;
        this.f11135f = 0;
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(int i) throws IOException {
        synchronized (((FilterWriter) this).lock) {
            if (this.f11134e) {
                if (i == 32) {
                    this.f11135f++;
                    if (this.f11135f >= this.f11132c) {
                        this.f11135f = this.f11132c;
                        this.f11134e = false;
                    }
                } else {
                    this.f11134e = false;
                }
            }
            if (this.f11133d == this.f11131b && i != 10) {
                ((FilterWriter) this).out.write(10);
                this.f11133d = 0;
            }
            if (this.f11133d == 0) {
                if (this.f11130a != null) {
                    ((FilterWriter) this).out.write(this.f11130a);
                }
                if (!this.f11134e) {
                    for (int i2 = 0; i2 < this.f11135f; i2++) {
                        ((FilterWriter) this).out.write(32);
                    }
                    this.f11133d = this.f11135f;
                }
            }
            ((FilterWriter) this).out.write(i);
            if (i == 10) {
                m33303a();
            } else {
                this.f11133d++;
            }
        }
    }

    public IndentingWriter(Writer writer, int i) {
        this(writer, i, "");
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        synchronized (((FilterWriter) this).lock) {
            while (i2 > 0) {
                write(cArr[i]);
                i++;
                i2--;
            }
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        synchronized (((FilterWriter) this).lock) {
            while (i2 > 0) {
                write(str.charAt(i));
                i++;
                i2--;
            }
        }
    }
}

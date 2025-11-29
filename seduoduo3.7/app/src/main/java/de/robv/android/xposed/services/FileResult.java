package de.robv.android.xposed.services;

import java.io.InputStream;

/* loaded from: classes2.dex */
public final class FileResult {

    /* renamed from: a */
    public final byte[] f35163a;

    /* renamed from: b */
    public final InputStream f35164b;

    /* renamed from: c */
    public final long f35165c;

    /* renamed from: d */
    public final long f35166d;

    public FileResult(long j, long j2) {
        this.f35163a = null;
        this.f35164b = null;
        this.f35165c = j;
        this.f35166d = j2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        if (this.f35163a != null) {
            sb.append("content.length: ");
            sb.append(this.f35163a.length);
            sb.append(", ");
        }
        if (this.f35164b != null) {
            sb.append("stream: ");
            sb.append(this.f35164b.toString());
            sb.append(", ");
        }
        sb.append("size: ");
        sb.append(this.f35165c);
        sb.append(", mtime: ");
        sb.append(this.f35166d);
        sb.append("}");
        return sb.toString();
    }

    public FileResult(byte[] bArr, long j, long j2) {
        this.f35163a = bArr;
        this.f35164b = null;
        this.f35165c = j;
        this.f35166d = j2;
    }

    public FileResult(InputStream inputStream, long j, long j2) {
        this.f35163a = null;
        this.f35164b = inputStream;
        this.f35165c = j;
        this.f35166d = j2;
    }
}

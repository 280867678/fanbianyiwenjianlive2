package com.google.zxing.qrcode.p263b;

import com.google.zxing.qrcode.decoder.C4675h;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;

/* renamed from: com.google.zxing.qrcode.b.f */
/* loaded from: classes2.dex */
public final class QRCode {

    /* renamed from: a */
    public static final int f26491a = 8;

    /* renamed from: b */
    private Mode f26492b;

    /* renamed from: c */
    private ErrorCorrectionLevel f26493c;

    /* renamed from: d */
    private C4675h f26494d;

    /* renamed from: e */
    private int f26495e = -1;

    /* renamed from: f */
    private ByteMatrix f26496f;

    /* renamed from: b */
    public static boolean m14920b(int i) {
        return i >= 0 && i < 8;
    }

    /* renamed from: a */
    public Mode m14927a() {
        return this.f26492b;
    }

    /* renamed from: b */
    public ErrorCorrectionLevel m14921b() {
        return this.f26493c;
    }

    /* renamed from: c */
    public C4675h m14919c() {
        return this.f26494d;
    }

    /* renamed from: d */
    public int m14918d() {
        return this.f26495e;
    }

    /* renamed from: e */
    public ByteMatrix m14917e() {
        return this.f26496f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f26492b);
        sb.append("\n ecLevel: ");
        sb.append(this.f26493c);
        sb.append("\n version: ");
        sb.append(this.f26494d);
        sb.append("\n maskPattern: ");
        sb.append(this.f26495e);
        if (this.f26496f == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f26496f);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    /* renamed from: a */
    public void m14923a(Mode mode) {
        this.f26492b = mode;
    }

    /* renamed from: a */
    public void m14924a(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f26493c = errorCorrectionLevel;
    }

    /* renamed from: a */
    public void m14922a(C4675h hVar) {
        this.f26494d = hVar;
    }

    /* renamed from: a */
    public void m14926a(int i) {
        this.f26495e = i;
    }

    /* renamed from: a */
    public void m14925a(ByteMatrix bVar) {
        this.f26496f = bVar;
    }
}

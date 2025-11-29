package com.google.zxing.qrcode.p243b;

import com.google.zxing.qrcode.decoder.C4312h;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;

/* renamed from: com.google.zxing.qrcode.b.f */
/* loaded from: classes.dex */
public final class QRCode {

    /* renamed from: a */
    public static final int f24465a = 8;

    /* renamed from: b */
    private Mode f24466b;

    /* renamed from: c */
    private ErrorCorrectionLevel f24467c;

    /* renamed from: d */
    private C4312h f24468d;

    /* renamed from: e */
    private int f24469e = -1;

    /* renamed from: f */
    private ByteMatrix f24470f;

    /* renamed from: b */
    public static boolean m12335b(int i) {
        return i >= 0 && i < 8;
    }

    /* renamed from: a */
    public Mode m12342a() {
        return this.f24466b;
    }

    /* renamed from: b */
    public ErrorCorrectionLevel m12336b() {
        return this.f24467c;
    }

    /* renamed from: c */
    public C4312h m12334c() {
        return this.f24468d;
    }

    /* renamed from: d */
    public int m12333d() {
        return this.f24469e;
    }

    /* renamed from: e */
    public ByteMatrix m12332e() {
        return this.f24470f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f24466b);
        sb.append("\n ecLevel: ");
        sb.append(this.f24467c);
        sb.append("\n version: ");
        sb.append(this.f24468d);
        sb.append("\n maskPattern: ");
        sb.append(this.f24469e);
        if (this.f24470f == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f24470f);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    /* renamed from: a */
    public void m12338a(Mode mode) {
        this.f24466b = mode;
    }

    /* renamed from: a */
    public void m12339a(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f24467c = errorCorrectionLevel;
    }

    /* renamed from: a */
    public void m12337a(C4312h hVar) {
        this.f24468d = hVar;
    }

    /* renamed from: a */
    public void m12341a(int i) {
        this.f24469e = i;
    }

    /* renamed from: a */
    public void m12340a(ByteMatrix bVar) {
        this.f24470f = bVar;
    }
}

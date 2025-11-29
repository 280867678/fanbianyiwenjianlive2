package com.google.zxing.qrcode.encoder;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.Version;

/* loaded from: classes2.dex */
public final class QRCode {

    /* renamed from: a */
    public Mode f28503a;

    /* renamed from: b */
    public ErrorCorrectionLevel f28504b;

    /* renamed from: c */
    public Version f28505c;

    /* renamed from: d */
    public int f28506d = -1;

    /* renamed from: e */
    public ByteMatrix f28507e;

    /* renamed from: a */
    public static boolean m14995a(int i) {
        return i >= 0 && i < 8;
    }

    /* renamed from: a */
    public ByteMatrix m14996a() {
        return this.f28507e;
    }

    /* renamed from: b */
    public Version m14990b() {
        return this.f28505c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f28503a);
        sb.append("\n ecLevel: ");
        sb.append(this.f28504b);
        sb.append("\n version: ");
        sb.append(this.f28505c);
        sb.append("\n maskPattern: ");
        sb.append(this.f28506d);
        if (this.f28507e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f28507e);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    /* renamed from: a */
    public void m14993a(Mode mode) {
        this.f28503a = mode;
    }

    /* renamed from: b */
    public void m14989b(int i) {
        this.f28506d = i;
    }

    /* renamed from: a */
    public void m14994a(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f28504b = errorCorrectionLevel;
    }

    /* renamed from: a */
    public void m14992a(Version version) {
        this.f28505c = version;
    }

    /* renamed from: a */
    public void m14991a(ByteMatrix byteMatrix) {
        this.f28507e = byteMatrix;
    }
}

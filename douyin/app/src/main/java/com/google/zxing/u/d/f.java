package com.google.zxing.u.d;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.google.zxing.qrcode.decoder.h;

/* compiled from: QRCode.java */
/* loaded from: classes2.dex */
public final class f {
    public static final int f = 8;

    /* renamed from: a  reason: collision with root package name */
    private Mode f7735a;

    /* renamed from: b  reason: collision with root package name */
    private ErrorCorrectionLevel f7736b;

    /* renamed from: c  reason: collision with root package name */
    private h f7737c;

    /* renamed from: d  reason: collision with root package name */
    private int f7738d = -1;
    private b e;

    public static boolean b(int i) {
        return i >= 0 && i < 8;
    }

    public ErrorCorrectionLevel a() {
        return this.f7736b;
    }

    public int b() {
        return this.f7738d;
    }

    public b c() {
        return this.e;
    }

    public Mode d() {
        return this.f7735a;
    }

    public h e() {
        return this.f7737c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f7735a);
        sb.append("\n ecLevel: ");
        sb.append(this.f7736b);
        sb.append("\n version: ");
        sb.append(this.f7737c);
        sb.append("\n maskPattern: ");
        sb.append(this.f7738d);
        if (this.e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.e);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    public void a(Mode mode) {
        this.f7735a = mode;
    }

    public void a(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f7736b = errorCorrectionLevel;
    }

    public void a(h hVar) {
        this.f7737c = hVar;
    }

    public void a(int i) {
        this.f7738d = i;
    }

    public void a(b bVar) {
        this.e = bVar;
    }
}

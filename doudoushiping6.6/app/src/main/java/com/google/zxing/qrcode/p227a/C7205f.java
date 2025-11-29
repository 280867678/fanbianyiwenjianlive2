package com.google.zxing.qrcode.p227a;

import com.google.zxing.qrcode.decoder.C7222g;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;

/* renamed from: com.google.zxing.qrcode.a.f */
/* loaded from: classes4.dex */
public final class C7205f {

    /* renamed from: a */
    public static final int f23789a = 8;

    /* renamed from: b */
    private Mode f23790b;

    /* renamed from: c */
    private ErrorCorrectionLevel f23791c;

    /* renamed from: d */
    private C7222g f23792d;

    /* renamed from: e */
    private int f23793e = -1;

    /* renamed from: f */
    private C7200b f23794f;

    /* renamed from: b */
    public static boolean m46076b(int i) {
        return i >= 0 && i < 8;
    }

    /* renamed from: a */
    public Mode m46083a() {
        return this.f23790b;
    }

    /* renamed from: b */
    public ErrorCorrectionLevel m46077b() {
        return this.f23791c;
    }

    /* renamed from: c */
    public C7222g m46075c() {
        return this.f23792d;
    }

    /* renamed from: d */
    public int m46074d() {
        return this.f23793e;
    }

    /* renamed from: e */
    public C7200b m46073e() {
        return this.f23794f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f23790b);
        sb.append("\n ecLevel: ");
        sb.append(this.f23791c);
        sb.append("\n version: ");
        sb.append(this.f23792d);
        sb.append("\n maskPattern: ");
        sb.append(this.f23793e);
        if (this.f23794f == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f23794f);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    /* renamed from: a */
    public void m46079a(Mode mode) {
        this.f23790b = mode;
    }

    /* renamed from: a */
    public void m46080a(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f23791c = errorCorrectionLevel;
    }

    /* renamed from: a */
    public void m46078a(C7222g gVar) {
        this.f23792d = gVar;
    }

    /* renamed from: a */
    public void m46082a(int i) {
        this.f23793e = i;
    }

    /* renamed from: a */
    public void m46081a(C7200b bVar) {
        this.f23794f = bVar;
    }
}

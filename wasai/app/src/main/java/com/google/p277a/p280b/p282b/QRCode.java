package com.google.p277a.p280b.p282b;

import com.google.p277a.p280b.p281a.C3034c;
import com.google.p277a.p280b.p281a.ErrorCorrectionLevel;
import com.google.p277a.p280b.p281a.Mode;

/* renamed from: com.google.a.b.b.f */
/* loaded from: classes.dex */
public final class QRCode {

    /* renamed from: a */
    private Mode f15065a;

    /* renamed from: b */
    private ErrorCorrectionLevel f15066b;

    /* renamed from: c */
    private C3034c f15067c;

    /* renamed from: d */
    private int f15068d = -1;

    /* renamed from: e */
    private ByteMatrix f15069e;

    /* renamed from: b */
    public static boolean m9713b(int i) {
        return i >= 0 && i < 8;
    }

    /* renamed from: a */
    public ByteMatrix m9719a() {
        return this.f15069e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f15065a);
        sb.append("\n ecLevel: ");
        sb.append(this.f15066b);
        sb.append("\n version: ");
        sb.append(this.f15067c);
        sb.append("\n maskPattern: ");
        sb.append(this.f15068d);
        if (this.f15069e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f15069e);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    /* renamed from: a */
    public void m9716a(Mode bVar) {
        this.f15065a = bVar;
    }

    /* renamed from: a */
    public void m9717a(ErrorCorrectionLevel aVar) {
        this.f15066b = aVar;
    }

    /* renamed from: a */
    public void m9715a(C3034c cVar) {
        this.f15067c = cVar;
    }

    /* renamed from: a */
    public void m9718a(int i) {
        this.f15068d = i;
    }

    /* renamed from: a */
    public void m9714a(ByteMatrix bVar) {
        this.f15069e = bVar;
    }
}

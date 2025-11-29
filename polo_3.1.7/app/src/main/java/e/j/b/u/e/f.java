package e.j.b.u.e;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import e.j.b.u.c.g;

/* compiled from: QRCode.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public Mode f11384a;

    /* renamed from: b  reason: collision with root package name */
    public ErrorCorrectionLevel f11385b;

    /* renamed from: c  reason: collision with root package name */
    public g f11386c;

    /* renamed from: d  reason: collision with root package name */
    public int f11387d = -1;

    /* renamed from: e  reason: collision with root package name */
    public b f11388e;

    public static boolean b(int i2) {
        return i2 >= 0 && i2 < 8;
    }

    public b a() {
        return this.f11388e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f11384a);
        sb.append("\n ecLevel: ");
        sb.append(this.f11385b);
        sb.append("\n version: ");
        sb.append(this.f11386c);
        sb.append("\n maskPattern: ");
        sb.append(this.f11387d);
        if (this.f11388e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f11388e);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    public void a(Mode mode) {
        this.f11384a = mode;
    }

    public void a(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f11385b = errorCorrectionLevel;
    }

    public void a(g gVar) {
        this.f11386c = gVar;
    }

    public void a(int i2) {
        this.f11387d = i2;
    }

    public void a(b bVar) {
        this.f11388e = bVar;
    }
}

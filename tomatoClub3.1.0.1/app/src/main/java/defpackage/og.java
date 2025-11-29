package defpackage;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;

/* compiled from: QRCode.java */
/* renamed from: og  reason: default package */
/* loaded from: classes.dex */
public final class og {
    private Mode a = null;
    private ErrorCorrectionLevel b = null;
    private int c = -1;
    private int d = -1;
    private int e = -1;
    private int f = -1;
    private int g = -1;
    private int h = -1;
    private int i = -1;
    private kg j = null;

    public static boolean h(int i) {
        return i >= 0 && i < 8;
    }

    public int a() {
        return this.e;
    }

    public kg b() {
        return this.j;
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.g;
    }

    public int e() {
        return this.i;
    }

    public int f() {
        return this.f;
    }

    public int g() {
        return this.c;
    }

    public boolean h() {
        int i;
        kg kgVar;
        return (this.a == null || this.b == null || this.c == -1 || this.d == -1 || (i = this.e) == -1 || this.f == -1 || this.g == -1 || this.h == -1 || this.i == -1 || !h(i) || this.f != this.g + this.h || (kgVar = this.j) == null || this.d != kgVar.c() || this.j.c() != this.j.b()) ? false : true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.a);
        sb.append("\n ecLevel: ");
        sb.append(this.b);
        sb.append("\n version: ");
        sb.append(this.c);
        sb.append("\n matrixWidth: ");
        sb.append(this.d);
        sb.append("\n maskPattern: ");
        sb.append(this.e);
        sb.append("\n numTotalBytes: ");
        sb.append(this.f);
        sb.append("\n numDataBytes: ");
        sb.append(this.g);
        sb.append("\n numECBytes: ");
        sb.append(this.h);
        sb.append("\n numRSBlocks: ");
        sb.append(this.i);
        if (this.j == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.j.toString());
        }
        sb.append(">>\n");
        return sb.toString();
    }

    public void a(Mode mode) {
        this.a = mode;
    }

    public void b(int i) {
        this.d = i;
    }

    public void c(int i) {
        this.g = i;
    }

    public void d(int i) {
        this.h = i;
    }

    public void e(int i) {
        this.i = i;
    }

    public void f(int i) {
        this.f = i;
    }

    public void g(int i) {
        this.c = i;
    }

    public void a(ErrorCorrectionLevel errorCorrectionLevel) {
        this.b = errorCorrectionLevel;
    }

    public void a(int i) {
        this.e = i;
    }

    public void a(kg kgVar) {
        this.j = kgVar;
    }
}

package p067e.p170j.p222b.p244u.p247e;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import p067e.p170j.p222b.p244u.p245c.C4690g;

/* renamed from: e.j.b.u.e.f */
/* loaded from: classes.dex */
public final class QRCode {

    /* renamed from: a */
    public Mode f17028a;

    /* renamed from: b */
    public ErrorCorrectionLevel f17029b;

    /* renamed from: c */
    public C4690g f17030c;

    /* renamed from: d */
    public int f17031d = -1;

    /* renamed from: e */
    public ByteMatrix f17032e;

    /* renamed from: b */
    public static boolean m5139b(int i) {
        return i >= 0 && i < 8;
    }

    /* renamed from: a */
    public ByteMatrix m5145a() {
        return this.f17032e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f17028a);
        sb.append("\n ecLevel: ");
        sb.append(this.f17029b);
        sb.append("\n version: ");
        sb.append(this.f17030c);
        sb.append("\n maskPattern: ");
        sb.append(this.f17031d);
        if (this.f17032e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f17032e);
        }
        sb.append(">>\n");
        return sb.toString();
    }

    /* renamed from: a */
    public void m5142a(Mode mode) {
        this.f17028a = mode;
    }

    /* renamed from: a */
    public void m5143a(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f17029b = errorCorrectionLevel;
    }

    /* renamed from: a */
    public void m5141a(C4690g gVar) {
        this.f17030c = gVar;
    }

    /* renamed from: a */
    public void m5144a(int i) {
        this.f17031d = i;
    }

    /* renamed from: a */
    public void m5140a(ByteMatrix bVar) {
        this.f17032e = bVar;
    }
}

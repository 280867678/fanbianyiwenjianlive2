package tencent.p031ab;

import tencent.p809za.ErrorCorrectionLevel;
import tencent.p809za.Mode;
import tencent.p809za.Version;

/* renamed from: tencent.ab.e */
/* loaded from: classes.dex */
public final class QRCode {

    /* renamed from: a */
    public Mode f5452a;

    /* renamed from: b */
    public ErrorCorrectionLevel f5453b;

    /* renamed from: c */
    public Version f5454c;

    /* renamed from: d */
    public int f5455d = -1;

    /* renamed from: e */
    public ByteMatrix f5456e;

    public String toString() {
        StringBuilder sb = new StringBuilder(200);
        sb.append("<<\n");
        sb.append(" mode: ");
        sb.append(this.f5452a);
        sb.append("\n ecLevel: ");
        sb.append(this.f5453b);
        sb.append("\n version: ");
        sb.append(this.f5454c);
        sb.append("\n maskPattern: ");
        sb.append(this.f5455d);
        if (this.f5456e == null) {
            sb.append("\n matrix: null\n");
        } else {
            sb.append("\n matrix:\n");
            sb.append(this.f5456e);
        }
        sb.append(">>\n");
        return sb.toString();
    }
}

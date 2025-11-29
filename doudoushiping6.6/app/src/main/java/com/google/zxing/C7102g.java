package com.google.zxing;

import com.google.zxing.aztec.C7017c;
import com.google.zxing.common.C7061b;
import com.google.zxing.datamatrix.C7078b;
import com.google.zxing.oned.C7118aa;
import com.google.zxing.oned.C7119b;
import com.google.zxing.oned.C7122e;
import com.google.zxing.oned.C7124g;
import com.google.zxing.oned.C7126i;
import com.google.zxing.oned.C7128k;
import com.google.zxing.oned.C7131n;
import com.google.zxing.oned.C7165t;
import com.google.zxing.oned.Code128Writer;
import com.google.zxing.pdf417.C7177d;
import com.google.zxing.qrcode.C7206b;
import java.util.Map;

/* renamed from: com.google.zxing.g */
/* loaded from: classes4.dex */
public final class C7102g implements AbstractC7116n {
    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46071a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException {
        return mo46070a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.AbstractC7116n
    /* renamed from: a */
    public C7061b mo46070a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        AbstractC7116n nVar;
        switch (barcodeFormat) {
            case EAN_8:
                nVar = new C7128k();
                break;
            case UPC_E:
                nVar = new C7118aa();
                break;
            case EAN_13:
                nVar = new C7126i();
                break;
            case UPC_A:
                nVar = new C7165t();
                break;
            case QR_CODE:
                nVar = new C7206b();
                break;
            case CODE_39:
                nVar = new C7122e();
                break;
            case CODE_93:
                nVar = new C7124g();
                break;
            case CODE_128:
                nVar = new Code128Writer();
                break;
            case ITF:
                nVar = new C7131n();
                break;
            case PDF_417:
                nVar = new C7177d();
                break;
            case CODABAR:
                nVar = new C7119b();
                break;
            case DATA_MATRIX:
                nVar = new C7078b();
                break;
            case AZTEC:
                nVar = new C7017c();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(barcodeFormat)));
        }
        return nVar.mo46070a(str, barcodeFormat, i, i2, map);
    }
}

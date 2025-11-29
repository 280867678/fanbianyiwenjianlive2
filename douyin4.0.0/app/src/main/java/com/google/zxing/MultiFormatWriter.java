package com.google.zxing;

import com.google.zxing.common.BitMatrix;
import com.google.zxing.datamatrix.DataMatrixWriter;
import com.google.zxing.p243a.AztecWriter;
import com.google.zxing.p253d.CodaBarWriter;
import com.google.zxing.p253d.Code128Writer;
import com.google.zxing.p253d.Code39Writer;
import com.google.zxing.p253d.Code93Writer;
import com.google.zxing.p253d.EAN13Writer;
import com.google.zxing.p253d.EAN8Writer;
import com.google.zxing.p253d.ITFWriter;
import com.google.zxing.p253d.UPCAWriter;
import com.google.zxing.p253d.UPCEWriter;
import com.google.zxing.pdf417.PDF417Writer;
import com.google.zxing.qrcode.QRCodeWriter;
import java.util.Map;

/* renamed from: com.google.zxing.g */
/* loaded from: classes2.dex */
public final class MultiFormatWriter implements Writer {
    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14990a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException {
        return mo14989a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.Writer
    /* renamed from: a */
    public BitMatrix mo14989a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        AztecWriter cVar;
        switch (barcodeFormat) {
            case EAN_8:
                cVar = new EAN8Writer();
                break;
            case UPC_E:
                cVar = new UPCEWriter();
                break;
            case EAN_13:
                cVar = new EAN13Writer();
                break;
            case UPC_A:
                cVar = new UPCAWriter();
                break;
            case QR_CODE:
                cVar = new QRCodeWriter();
                break;
            case CODE_39:
                cVar = new Code39Writer();
                break;
            case CODE_93:
                cVar = new Code93Writer();
                break;
            case CODE_128:
                cVar = new Code128Writer();
                break;
            case ITF:
                cVar = new ITFWriter();
                break;
            case PDF_417:
                cVar = new PDF417Writer();
                break;
            case CODABAR:
                cVar = new CodaBarWriter();
                break;
            case DATA_MATRIX:
                cVar = new DataMatrixWriter();
                break;
            case AZTEC:
                cVar = new AztecWriter();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(barcodeFormat)));
        }
        return cVar.mo14989a(str, barcodeFormat, i, i2, map);
    }
}

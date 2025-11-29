package p067e.p170j.p222b;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.oned.Code128Writer;
import java.util.Map;
import p067e.p170j.p222b.p223n.AztecWriter;
import p067e.p170j.p222b.p226o.BitMatrix;
import p067e.p170j.p222b.p229p.DataMatrixWriter;
import p067e.p170j.p222b.p235s.CodaBarWriter;
import p067e.p170j.p222b.p235s.Code39Writer;
import p067e.p170j.p222b.p235s.Code93Writer;
import p067e.p170j.p222b.p235s.EAN13Writer;
import p067e.p170j.p222b.p235s.EAN8Writer;
import p067e.p170j.p222b.p235s.ITFWriter;
import p067e.p170j.p222b.p235s.UPCAWriter;
import p067e.p170j.p222b.p235s.UPCEWriter;
import p067e.p170j.p222b.p239t.PDF417Writer;
import p067e.p170j.p222b.p244u.QRCodeWriter;

/* renamed from: e.j.b.f */
/* loaded from: classes.dex */
public final class MultiFormatWriter implements Writer {

    /* compiled from: MultiFormatWriter.java */
    /* renamed from: e.j.b.f$a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C4670a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16623a = new int[BarcodeFormat.values().length];

        static {
            try {
                f16623a[BarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16623a[BarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16623a[BarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16623a[BarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16623a[BarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16623a[BarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f16623a[BarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f16623a[BarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f16623a[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f16623a[BarcodeFormat.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f16623a[BarcodeFormat.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f16623a[BarcodeFormat.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f16623a[BarcodeFormat.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // p067e.p170j.p222b.Writer
    /* renamed from: a */
    public BitMatrix mo5271a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        Writer mVar;
        switch (C4670a.f16623a[barcodeFormat.ordinal()]) {
            case 1:
                mVar = new EAN8Writer();
                break;
            case 2:
                mVar = new UPCEWriter();
                break;
            case 3:
                mVar = new EAN13Writer();
                break;
            case 4:
                mVar = new UPCAWriter();
                break;
            case 5:
                mVar = new QRCodeWriter();
                break;
            case 6:
                mVar = new Code39Writer();
                break;
            case 7:
                mVar = new Code93Writer();
                break;
            case 8:
                mVar = new Code128Writer();
                break;
            case 9:
                mVar = new ITFWriter();
                break;
            case 10:
                mVar = new PDF417Writer();
                break;
            case 11:
                mVar = new CodaBarWriter();
                break;
            case 12:
                mVar = new DataMatrixWriter();
                break;
            case 13:
                mVar = new AztecWriter();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(barcodeFormat)));
        }
        return mVar.mo5271a(str, barcodeFormat, i, i2, map);
    }
}

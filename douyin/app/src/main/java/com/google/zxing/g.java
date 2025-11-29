package com.google.zxing;

import com.google.zxing.common.b;
import com.google.zxing.o.c;
import com.google.zxing.s.b0;
import com.google.zxing.s.d;
import com.google.zxing.s.f;
import com.google.zxing.s.h;
import com.google.zxing.s.j;
import com.google.zxing.s.l;
import com.google.zxing.s.o;
import com.google.zxing.s.u;
import java.util.Map;

/* compiled from: MultiFormatWriter.java */
/* loaded from: classes.dex */
public final class g implements n {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiFormatWriter.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f7411a = new int[BarcodeFormat.values().length];

        static {
            try {
                f7411a[BarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7411a[BarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7411a[BarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7411a[BarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7411a[BarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7411a[BarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7411a[BarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7411a[BarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7411a[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7411a[BarcodeFormat.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7411a[BarcodeFormat.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7411a[BarcodeFormat.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7411a[BarcodeFormat.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // com.google.zxing.n
    public b a(String str, BarcodeFormat barcodeFormat, int i, int i2) throws WriterException {
        return a(str, barcodeFormat, i, i2, null);
    }

    @Override // com.google.zxing.n
    public b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        n nVar;
        switch (a.f7411a[barcodeFormat.ordinal()]) {
            case 1:
                nVar = new l();
                break;
            case 2:
                nVar = new b0();
                break;
            case 3:
                nVar = new j();
                break;
            case 4:
                nVar = new u();
                break;
            case 5:
                nVar = new com.google.zxing.u.b();
                break;
            case 6:
                nVar = new f();
                break;
            case 7:
                nVar = new h();
                break;
            case 8:
                nVar = new d();
                break;
            case 9:
                nVar = new o();
                break;
            case 10:
                nVar = new com.google.zxing.t.d();
                break;
            case 11:
                nVar = new com.google.zxing.s.b();
                break;
            case 12:
                nVar = new com.google.zxing.p.b();
                break;
            case 13:
                nVar = new c();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(barcodeFormat)));
        }
        return nVar.a(str, barcodeFormat, i, i2, map);
    }
}

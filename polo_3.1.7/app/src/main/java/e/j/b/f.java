package e.j.b;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.oned.Code128Writer;
import e.j.b.n.c;
import e.j.b.o.b;
import e.j.b.s.a0;
import e.j.b.s.e;
import e.j.b.s.g;
import e.j.b.s.i;
import e.j.b.s.k;
import e.j.b.s.n;
import e.j.b.s.t;
import e.j.b.t.d;
import java.util.Map;

/* compiled from: MultiFormatWriter.java */
/* loaded from: classes.dex */
public final class f implements m {

    /* compiled from: MultiFormatWriter.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11001a = new int[BarcodeFormat.values().length];

        static {
            try {
                f11001a[BarcodeFormat.EAN_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11001a[BarcodeFormat.UPC_E.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11001a[BarcodeFormat.EAN_13.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11001a[BarcodeFormat.UPC_A.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11001a[BarcodeFormat.QR_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11001a[BarcodeFormat.CODE_39.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f11001a[BarcodeFormat.CODE_93.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f11001a[BarcodeFormat.CODE_128.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f11001a[BarcodeFormat.ITF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f11001a[BarcodeFormat.PDF_417.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f11001a[BarcodeFormat.CODABAR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f11001a[BarcodeFormat.DATA_MATRIX.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f11001a[BarcodeFormat.AZTEC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    @Override // e.j.b.m
    public b a(String str, BarcodeFormat barcodeFormat, int i2, int i3, Map<EncodeHintType, ?> map) throws WriterException {
        m mVar;
        switch (a.f11001a[barcodeFormat.ordinal()]) {
            case 1:
                mVar = new k();
                break;
            case 2:
                mVar = new a0();
                break;
            case 3:
                mVar = new i();
                break;
            case 4:
                mVar = new t();
                break;
            case 5:
                mVar = new e.j.b.u.b();
                break;
            case 6:
                mVar = new e();
                break;
            case 7:
                mVar = new g();
                break;
            case 8:
                mVar = new Code128Writer();
                break;
            case 9:
                mVar = new n();
                break;
            case 10:
                mVar = new d();
                break;
            case 11:
                mVar = new e.j.b.s.b();
                break;
            case 12:
                mVar = new e.j.b.p.b();
                break;
            case 13:
                mVar = new c();
                break;
            default:
                throw new IllegalArgumentException("No encoder available for format ".concat(String.valueOf(barcodeFormat)));
        }
        return mVar.a(str, barcodeFormat, i2, i3, map);
    }
}

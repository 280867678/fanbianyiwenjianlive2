package com.google.zxing.p249c.p250a;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.DetectorResult;
import com.google.zxing.p249c.MultipleBarcodeReader;
import com.google.zxing.p249c.p250a.p251a.MultiDetector;
import com.google.zxing.qrcode.QRCodeReader;
import com.google.zxing.qrcode.decoder.QRCodeDecoderMetaData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.zxing.c.a.a */
/* loaded from: classes2.dex */
public final class QRCodeMultiReader extends QRCodeReader implements MultipleBarcodeReader {

    /* renamed from: a */
    private static final Result[] f25754a = new Result[0];

    /* renamed from: b */
    private static final ResultPoint[] f25755b = new ResultPoint[0];

    @Override // com.google.zxing.p249c.MultipleBarcodeReader
    /* renamed from: a_ */
    public Result[] mo15122a_(BinaryBitmap bVar) throws NotFoundException {
        return mo15121a_(bVar, null);
    }

    @Override // com.google.zxing.p249c.MultipleBarcodeReader
    /* renamed from: a_ */
    public Result[] mo15121a_(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        DetectorResult[] a;
        ArrayList arrayList = new ArrayList();
        for (DetectorResult fVar : new MultiDetector(bVar.m15919c()).m15895a(map)) {
            try {
                DecoderResult a2 = m15038b().m14895a(fVar.m15649d(), map);
                ResultPoint[] e = fVar.m15648e();
                if (a2.m15653h() instanceof QRCodeDecoderMetaData) {
                    ((QRCodeDecoderMetaData) a2.m15653h()).m14884a(e);
                }
                Result kVar = new Result(a2.m15658c(), a2.m15664a(), e, BarcodeFormat.QR_CODE);
                List<byte[]> d = a2.m15657d();
                if (d != null) {
                    kVar.m15262a(ResultMetadataType.BYTE_SEGMENTS, d);
                }
                String e2 = a2.m15656e();
                if (e2 != null) {
                    kVar.m15262a(ResultMetadataType.ERROR_CORRECTION_LEVEL, e2);
                }
                if (a2.m15652i()) {
                    kVar.m15262a(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(a2.m15650k()));
                    kVar.m15262a(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(a2.m15651j()));
                }
                arrayList.add(kVar);
            } catch (ReaderException unused) {
            }
        }
        if (arrayList.isEmpty()) {
            return f25754a;
        }
        List<Result> a3 = m15897a(arrayList);
        return (Result[]) a3.toArray(new Result[a3.size()]);
    }

    /* renamed from: a */
    private static List<Result> m15897a(List<Result> list) {
        boolean z;
        Iterator<Result> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().m15255f().containsKey(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (!z) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<Result> arrayList2 = new ArrayList();
        for (Result kVar : list) {
            arrayList.add(kVar);
            if (kVar.m15255f().containsKey(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)) {
                arrayList2.add(kVar);
            }
        }
        Collections.sort(arrayList2, new C4626a());
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        for (Result kVar2 : arrayList2) {
            sb.append(kVar2.m15263a());
            i += kVar2.m15259b().length;
            if (kVar2.m15255f().containsKey(ResultMetadataType.BYTE_SEGMENTS)) {
                for (byte[] bArr : (Iterable) kVar2.m15255f().get(ResultMetadataType.BYTE_SEGMENTS)) {
                    i2 += bArr.length;
                }
            }
        }
        byte[] bArr2 = new byte[i];
        byte[] bArr3 = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        for (Result kVar3 : arrayList2) {
            System.arraycopy(kVar3.m15259b(), 0, bArr2, i3, kVar3.m15259b().length);
            i3 += kVar3.m15259b().length;
            if (kVar3.m15255f().containsKey(ResultMetadataType.BYTE_SEGMENTS)) {
                for (byte[] bArr4 : (Iterable) kVar3.m15255f().get(ResultMetadataType.BYTE_SEGMENTS)) {
                    System.arraycopy(bArr4, 0, bArr3, i4, bArr4.length);
                    i4 += bArr4.length;
                }
            }
        }
        Result kVar4 = new Result(sb.toString(), bArr2, f25755b, BarcodeFormat.QR_CODE);
        if (i2 > 0) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(bArr3);
            kVar4.m15262a(ResultMetadataType.BYTE_SEGMENTS, arrayList3);
        }
        arrayList.add(kVar4);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: QRCodeMultiReader.java */
    /* renamed from: com.google.zxing.c.a.a$a */
    /* loaded from: classes2.dex */
    public static final class C4626a implements Serializable, Comparator<Result> {
        private C4626a() {
        }

        /* renamed from: a */
        public int compare(Result kVar, Result kVar2) {
            return Integer.compare(((Integer) kVar.m15255f().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)).intValue(), ((Integer) kVar2.m15255f().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)).intValue());
        }
    }
}

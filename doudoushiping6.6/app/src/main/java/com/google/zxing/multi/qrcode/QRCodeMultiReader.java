package com.google.zxing.multi.qrcode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.C7019b;
import com.google.zxing.C7107k;
import com.google.zxing.C7108l;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.C7063d;
import com.google.zxing.common.C7065f;
import com.google.zxing.multi.AbstractC7112c;
import com.google.zxing.multi.qrcode.detector.C7115a;
import com.google.zxing.qrcode.C7198a;
import com.google.zxing.qrcode.decoder.C7221f;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class QRCodeMultiReader extends C7198a implements AbstractC7112c {

    /* renamed from: a */
    private static final C7107k[] f23399a = new C7107k[0];

    /* renamed from: b */
    private static final C7108l[] f23400b = new C7108l[0];

    @Override // com.google.zxing.multi.AbstractC7112c
    /* renamed from: a_ */
    public C7107k[] mo46339a_(C7019b bVar) throws NotFoundException {
        return mo46338a_(bVar, null);
    }

    @Override // com.google.zxing.multi.AbstractC7112c
    /* renamed from: a_ */
    public C7107k[] mo46338a_(C7019b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        C7065f[] a;
        ArrayList arrayList = new ArrayList();
        for (C7065f fVar : new C7115a(bVar.m46999c()).m46534a(map)) {
            try {
                C7063d a2 = m46145b().m46050a(fVar.m46753d(), map);
                C7108l[] e = fVar.m46752e();
                if (a2.m46757h() instanceof C7221f) {
                    ((C7221f) a2.m46757h()).m46039a(e);
                }
                C7107k kVar = new C7107k(a2.m46762c(), a2.m46768a(), e, BarcodeFormat.QR_CODE);
                List<byte[]> d = a2.m46761d();
                if (d != null) {
                    kVar.m46554a(ResultMetadataType.BYTE_SEGMENTS, d);
                }
                String e2 = a2.m46760e();
                if (e2 != null) {
                    kVar.m46554a(ResultMetadataType.ERROR_CORRECTION_LEVEL, e2);
                }
                if (a2.m46756i()) {
                    kVar.m46554a(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(a2.m46754k()));
                    kVar.m46554a(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(a2.m46755j()));
                }
                arrayList.add(kVar);
            } catch (ReaderException unused) {
            }
        }
        if (arrayList.isEmpty()) {
            return f23399a;
        }
        return (C7107k[]) m46537a(arrayList).toArray(f23399a);
    }

    /* renamed from: a */
    static List<C7107k> m46537a(List<C7107k> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<C7107k> arrayList2 = new ArrayList();
        for (C7107k kVar : list) {
            if (kVar.m46547f().containsKey(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)) {
                arrayList2.add(kVar);
            } else {
                arrayList.add(kVar);
            }
        }
        if (arrayList2.isEmpty()) {
            return list;
        }
        Collections.sort(arrayList2, new SAComparator());
        StringBuilder sb = new StringBuilder();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        for (C7107k kVar2 : arrayList2) {
            sb.append(kVar2.m46555a());
            byte[] b = kVar2.m46551b();
            byteArrayOutputStream.write(b, 0, b.length);
            Iterable<byte[]> iterable = (Iterable) kVar2.m46547f().get(ResultMetadataType.BYTE_SEGMENTS);
            if (iterable != null) {
                for (byte[] bArr : iterable) {
                    byteArrayOutputStream2.write(bArr, 0, bArr.length);
                }
            }
        }
        C7107k kVar3 = new C7107k(sb.toString(), byteArrayOutputStream.toByteArray(), f23400b, BarcodeFormat.QR_CODE);
        if (byteArrayOutputStream2.size() > 0) {
            kVar3.m46554a(ResultMetadataType.BYTE_SEGMENTS, Collections.singletonList(byteArrayOutputStream2.toByteArray()));
        }
        arrayList.add(kVar3);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public static final class SAComparator implements Serializable, Comparator<C7107k> {
        private SAComparator() {
        }

        public int compare(C7107k kVar, C7107k kVar2) {
            return Integer.compare(((Integer) kVar.m46547f().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)).intValue(), ((Integer) kVar2.m46547f().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)).intValue());
        }
    }
}

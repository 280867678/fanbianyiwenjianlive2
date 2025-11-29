package com.google.zxing.r.d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.common.d;
import com.google.zxing.common.f;
import com.google.zxing.k;
import com.google.zxing.l;
import com.google.zxing.qrcode.decoder.g;
import com.google.zxing.r.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: QRCodeMultiReader.java */
/* loaded from: classes2.dex */
public final class a extends com.google.zxing.u.a implements c {

    /* renamed from: c  reason: collision with root package name */
    private static final k[] f7544c = new k[0];

    /* renamed from: d  reason: collision with root package name */
    private static final l[] f7545d = new l[0];

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: QRCodeMultiReader.java */
    /* loaded from: classes2.dex */
    public static final class b implements Serializable, Comparator<k> {
        private b() {
        }

        /* renamed from: a */
        public int compare(k kVar, k kVar2) {
            return Integer.compare(((Integer) kVar.d().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)).intValue(), ((Integer) kVar2.d().get(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)).intValue());
        }
    }

    private static List<k> a(List<k> list) {
        boolean z;
        Iterator<k> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().d().containsKey(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)) {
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
        ArrayList<k> arrayList2 = new ArrayList();
        for (k kVar : list) {
            arrayList.add(kVar);
            if (kVar.d().containsKey(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE)) {
                arrayList2.add(kVar);
            }
        }
        Collections.sort(arrayList2, new b());
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        for (k kVar2 : arrayList2) {
            sb.append(kVar2.f());
            i += kVar2.c().length;
            if (kVar2.d().containsKey(ResultMetadataType.BYTE_SEGMENTS)) {
                for (byte[] bArr : (Iterable) kVar2.d().get(ResultMetadataType.BYTE_SEGMENTS)) {
                    i2 += bArr.length;
                }
            }
        }
        byte[] bArr2 = new byte[i];
        byte[] bArr3 = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        for (k kVar3 : arrayList2) {
            System.arraycopy(kVar3.c(), 0, bArr2, i3, kVar3.c().length);
            i3 += kVar3.c().length;
            if (kVar3.d().containsKey(ResultMetadataType.BYTE_SEGMENTS)) {
                for (byte[] bArr4 : (Iterable) kVar3.d().get(ResultMetadataType.BYTE_SEGMENTS)) {
                    System.arraycopy(bArr4, 0, bArr3, i4, bArr4.length);
                    i4 += bArr4.length;
                }
            }
        }
        k kVar4 = new k(sb.toString(), bArr2, f7545d, BarcodeFormat.QR_CODE);
        if (i2 > 0) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(bArr3);
            kVar4.a(ResultMetadataType.BYTE_SEGMENTS, arrayList3);
        }
        arrayList.add(kVar4);
        return arrayList;
    }

    @Override // com.google.zxing.r.c
    public k[] b(com.google.zxing.b bVar) throws NotFoundException {
        return b(bVar, null);
    }

    @Override // com.google.zxing.r.c
    public k[] b(com.google.zxing.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        f[] b2;
        ArrayList arrayList = new ArrayList();
        for (f fVar : new com.google.zxing.r.d.b.a(bVar.a()).b(map)) {
            try {
                d a2 = b().a(fVar.a(), map);
                l[] b3 = fVar.b();
                if (a2.f() instanceof g) {
                    ((g) a2.f()).a(b3);
                }
                k kVar = new k(a2.j(), a2.g(), b3, BarcodeFormat.QR_CODE);
                List<byte[]> a3 = a2.a();
                if (a3 != null) {
                    kVar.a(ResultMetadataType.BYTE_SEGMENTS, a3);
                }
                String b4 = a2.b();
                if (b4 != null) {
                    kVar.a(ResultMetadataType.ERROR_CORRECTION_LEVEL, b4);
                }
                if (a2.k()) {
                    kVar.a(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(a2.i()));
                    kVar.a(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(a2.h()));
                }
                arrayList.add(kVar);
            } catch (ReaderException unused) {
            }
        }
        if (arrayList.isEmpty()) {
            return f7544c;
        }
        List<k> a4 = a(arrayList);
        return (k[]) a4.toArray(new k[a4.size()]);
    }
}

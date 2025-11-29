package com.google.zxing.p233d;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.Map;

/* renamed from: com.google.zxing.d.t */
/* loaded from: classes.dex */
public final class UPCAReader extends UPCEANReader {

    /* renamed from: a */
    private final UPCEANReader f24120a = new EAN13Reader();

    @Override // com.google.zxing.p233d.UPCEANReader
    /* renamed from: a */
    public Result mo12843a(int i, BitArray aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return m12855a(this.f24120a.mo12843a(i, aVar, iArr, map));
    }

    @Override // com.google.zxing.p233d.UPCEANReader, com.google.zxing.p233d.OneDReader
    /* renamed from: a */
    public Result mo12844a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return m12855a(this.f24120a.mo12844a(i, aVar, map));
    }

    @Override // com.google.zxing.p233d.OneDReader, com.google.zxing.Reader
    /* renamed from: a */
    public Result mo12457a(BinaryBitmap bVar) throws NotFoundException, FormatException {
        return m12855a(this.f24120a.mo12457a(bVar));
    }

    @Override // com.google.zxing.p233d.OneDReader, com.google.zxing.Reader
    /* renamed from: a */
    public Result mo12456a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        return m12855a(this.f24120a.mo12456a(bVar, map));
    }

    @Override // com.google.zxing.p233d.UPCEANReader
    /* renamed from: b */
    BarcodeFormat mo12834b() {
        return BarcodeFormat.UPC_A;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.p233d.UPCEANReader
    /* renamed from: a */
    public int mo12837a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        return this.f24120a.mo12837a(aVar, iArr, sb);
    }

    /* renamed from: a */
    private static Result m12855a(Result kVar) throws FormatException {
        String a = kVar.m12678a();
        if (a.charAt(0) == '0') {
            Result kVar2 = new Result(a.substring(1), null, kVar.m12672d(), BarcodeFormat.UPC_A);
            if (kVar.m12670f() != null) {
                kVar2.m12676a(kVar.m12670f());
            }
            return kVar2;
        }
        throw FormatException.getFormatInstance();
    }
}

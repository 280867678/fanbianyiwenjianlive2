package com.google.zxing.p253d;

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
/* loaded from: classes2.dex */
public final class UPCAReader extends UPCEANReader {

    /* renamed from: a */
    private final UPCEANReader f26146a = new EAN13Reader();

    @Override // com.google.zxing.p253d.UPCEANReader
    /* renamed from: a */
    public Result mo15428a(int i, BitArray aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return m15440a(this.f26146a.mo15428a(i, aVar, iArr, map));
    }

    @Override // com.google.zxing.p253d.UPCEANReader, com.google.zxing.p253d.OneDReader
    /* renamed from: a */
    public Result mo15429a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return m15440a(this.f26146a.mo15429a(i, aVar, map));
    }

    @Override // com.google.zxing.p253d.OneDReader, com.google.zxing.Reader
    /* renamed from: a */
    public Result mo15042a(BinaryBitmap bVar) throws NotFoundException, FormatException {
        return m15440a(this.f26146a.mo15042a(bVar));
    }

    @Override // com.google.zxing.p253d.OneDReader, com.google.zxing.Reader
    /* renamed from: a */
    public Result mo15041a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        return m15440a(this.f26146a.mo15041a(bVar, map));
    }

    @Override // com.google.zxing.p253d.UPCEANReader
    /* renamed from: b */
    BarcodeFormat mo15419b() {
        return BarcodeFormat.UPC_A;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.zxing.p253d.UPCEANReader
    /* renamed from: a */
    public int mo15422a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        return this.f26146a.mo15422a(aVar, iArr, sb);
    }

    /* renamed from: a */
    private static Result m15440a(Result kVar) throws FormatException {
        String a = kVar.m15263a();
        if (a.charAt(0) == '0') {
            Result kVar2 = new Result(a.substring(1), null, kVar.m15257d(), BarcodeFormat.UPC_A);
            if (kVar.m15255f() != null) {
                kVar2.m15261a(kVar.m15255f());
            }
            return kVar2;
        }
        throw FormatException.getFormatInstance();
    }
}

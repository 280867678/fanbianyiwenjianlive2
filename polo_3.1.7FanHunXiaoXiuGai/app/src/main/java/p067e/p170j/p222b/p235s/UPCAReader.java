package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;
import p067e.p170j.p222b.BinaryBitmap;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.s */
/* loaded from: classes.dex */
public final class UPCAReader extends UPCEANReader {

    /* renamed from: i */
    public final UPCEANReader f16880i = new EAN13Reader();

    @Override // p067e.p170j.p222b.p235s.UPCEANReader
    /* renamed from: a */
    public Result mo5466a(int i, BitArray aVar, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return m5478a(this.f16880i.mo5466a(i, aVar, iArr, map));
    }

    @Override // p067e.p170j.p222b.p235s.UPCEANReader, p067e.p170j.p222b.p235s.OneDReader
    /* renamed from: a */
    public Result mo5467a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        return m5478a(this.f16880i.mo5467a(i, aVar, map));
    }

    @Override // p067e.p170j.p222b.p235s.OneDReader, p067e.p170j.p222b.Reader
    /* renamed from: a */
    public Result mo5275a(BinaryBitmap bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        return m5478a(this.f16880i.mo5275a(bVar, map));
    }

    @Override // p067e.p170j.p222b.p235s.UPCEANReader
    /* renamed from: a */
    public BarcodeFormat mo5458a() {
        return BarcodeFormat.UPC_A;
    }

    @Override // p067e.p170j.p222b.p235s.UPCEANReader
    /* renamed from: a */
    public int mo5456a(BitArray aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        return this.f16880i.mo5456a(aVar, iArr, sb);
    }

    /* renamed from: a */
    public static Result m5478a(Result jVar) throws FormatException {
        String e = jVar.m5909e();
        if (e.charAt(0) == '0') {
            Result jVar2 = new Result(e.substring(1), null, jVar.m5910d(), BarcodeFormat.UPC_A);
            if (jVar.m5911c() != null) {
                jVar2.m5914a(jVar.m5911c());
            }
            return jVar2;
        }
        throw FormatException.getFormatInstance();
    }
}

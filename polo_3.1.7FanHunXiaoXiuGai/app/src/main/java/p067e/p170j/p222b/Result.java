package p067e.p170j.p222b;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;

/* renamed from: e.j.b.j */
/* loaded from: classes.dex */
public final class Result {

    /* renamed from: a */
    public final String f16634a;

    /* renamed from: b */
    public final byte[] f16635b;

    /* renamed from: c */
    public ResultPoint[] f16636c;

    /* renamed from: d */
    public final BarcodeFormat f16637d;

    /* renamed from: e */
    public Map<ResultMetadataType, Object> f16638e;

    public Result(String str, byte[] bArr, ResultPoint[] kVarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, kVarArr, barcodeFormat, System.currentTimeMillis());
    }

    /* renamed from: a */
    public BarcodeFormat m5916a() {
        return this.f16637d;
    }

    /* renamed from: b */
    public byte[] m5912b() {
        return this.f16635b;
    }

    /* renamed from: c */
    public Map<ResultMetadataType, Object> m5911c() {
        return this.f16638e;
    }

    /* renamed from: d */
    public ResultPoint[] m5910d() {
        return this.f16636c;
    }

    /* renamed from: e */
    public String m5909e() {
        return this.f16634a;
    }

    public String toString() {
        return this.f16634a;
    }

    public Result(String str, byte[] bArr, ResultPoint[] kVarArr, BarcodeFormat barcodeFormat, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, kVarArr, barcodeFormat, j);
    }

    /* renamed from: a */
    public void m5915a(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f16638e == null) {
            this.f16638e = new EnumMap(ResultMetadataType.class);
        }
        this.f16638e.put(resultMetadataType, obj);
    }

    public Result(String str, byte[] bArr, int i, ResultPoint[] kVarArr, BarcodeFormat barcodeFormat, long j) {
        this.f16634a = str;
        this.f16635b = bArr;
        this.f16636c = kVarArr;
        this.f16637d = barcodeFormat;
        this.f16638e = null;
    }

    /* renamed from: a */
    public void m5914a(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.f16638e;
            if (map2 == null) {
                this.f16638e = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    /* renamed from: a */
    public void m5913a(ResultPoint[] kVarArr) {
        ResultPoint[] kVarArr2 = this.f16636c;
        if (kVarArr2 == null) {
            this.f16636c = kVarArr;
        } else if (kVarArr != null && kVarArr.length > 0) {
            ResultPoint[] kVarArr3 = new ResultPoint[kVarArr2.length + kVarArr.length];
            System.arraycopy(kVarArr2, 0, kVarArr3, 0, kVarArr2.length);
            System.arraycopy(kVarArr, 0, kVarArr3, kVarArr2.length, kVarArr.length);
            this.f16636c = kVarArr3;
        }
    }
}

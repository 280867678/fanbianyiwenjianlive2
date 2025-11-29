package e.j.b;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: Result.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final String f11012a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f11013b;

    /* renamed from: c  reason: collision with root package name */
    public k[] f11014c;

    /* renamed from: d  reason: collision with root package name */
    public final BarcodeFormat f11015d;

    /* renamed from: e  reason: collision with root package name */
    public Map<ResultMetadataType, Object> f11016e;

    public j(String str, byte[] bArr, k[] kVarArr, BarcodeFormat barcodeFormat) {
        this(str, bArr, kVarArr, barcodeFormat, System.currentTimeMillis());
    }

    public BarcodeFormat a() {
        return this.f11015d;
    }

    public byte[] b() {
        return this.f11013b;
    }

    public Map<ResultMetadataType, Object> c() {
        return this.f11016e;
    }

    public k[] d() {
        return this.f11014c;
    }

    public String e() {
        return this.f11012a;
    }

    public String toString() {
        return this.f11012a;
    }

    public j(String str, byte[] bArr, k[] kVarArr, BarcodeFormat barcodeFormat, long j) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, kVarArr, barcodeFormat, j);
    }

    public void a(ResultMetadataType resultMetadataType, Object obj) {
        if (this.f11016e == null) {
            this.f11016e = new EnumMap(ResultMetadataType.class);
        }
        this.f11016e.put(resultMetadataType, obj);
    }

    public j(String str, byte[] bArr, int i2, k[] kVarArr, BarcodeFormat barcodeFormat, long j) {
        this.f11012a = str;
        this.f11013b = bArr;
        this.f11014c = kVarArr;
        this.f11015d = barcodeFormat;
        this.f11016e = null;
    }

    public void a(Map<ResultMetadataType, Object> map) {
        if (map != null) {
            Map<ResultMetadataType, Object> map2 = this.f11016e;
            if (map2 == null) {
                this.f11016e = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public void a(k[] kVarArr) {
        k[] kVarArr2 = this.f11014c;
        if (kVarArr2 == null) {
            this.f11014c = kVarArr;
        } else if (kVarArr != null && kVarArr.length > 0) {
            k[] kVarArr3 = new k[kVarArr2.length + kVarArr.length];
            System.arraycopy(kVarArr2, 0, kVarArr3, 0, kVarArr2.length);
            System.arraycopy(kVarArr, 0, kVarArr3, kVarArr2.length, kVarArr.length);
            this.f11014c = kVarArr3;
        }
    }
}

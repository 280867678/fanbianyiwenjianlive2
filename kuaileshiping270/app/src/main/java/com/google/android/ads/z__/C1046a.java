package com.google.android.ads.z__;

import androidx.exifinterface.media.ExifInterface;
import java.util.HashMap;

/* renamed from: com.google.android.ads.z__.a */
/* loaded from: classes8.dex */
public class C1046a extends AbstractC1055b {

    /* renamed from: a */
    public String f1140a = ExifInterface.LONGITUDE_EAST;

    /* renamed from: b */
    public long f1141b = -1;

    /* renamed from: c */
    public String f1142c = ExifInterface.LONGITUDE_EAST;

    /* renamed from: d */
    public String f1143d = ExifInterface.LONGITUDE_EAST;

    /* renamed from: e */
    public String f1144e = ExifInterface.LONGITUDE_EAST;

    @Override // com.google.android.ads.z__.AbstractC1055b
    /* renamed from: a */
    protected HashMap mo1012a() {
        HashMap hashMap = new HashMap();
        hashMap.put(0, this.f1140a);
        hashMap.put(4, this.f1144e);
        hashMap.put(3, this.f1143d);
        hashMap.put(2, this.f1142c);
        hashMap.put(1, Long.valueOf(this.f1141b));
        return hashMap;
    }
}

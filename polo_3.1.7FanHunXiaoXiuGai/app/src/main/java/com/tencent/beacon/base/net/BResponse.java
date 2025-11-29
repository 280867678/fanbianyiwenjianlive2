package com.tencent.beacon.base.net;

import java.util.List;
import java.util.Map;

/* renamed from: com.tencent.beacon.base.net.a */
/* loaded from: classes2.dex */
public class BResponse {

    /* renamed from: a */
    public Map<String, List<String>> f9900a;

    /* renamed from: b */
    public int f9901b;

    /* renamed from: c */
    public String f9902c;

    /* renamed from: d */
    public byte[] f9903d;

    public BResponse(Map<String, List<String>> map, int i, String str, byte[] bArr) {
        this.f9900a = map;
        this.f9901b = i;
        this.f9902c = str;
        this.f9903d = bArr;
    }

    public String toString() {
        return "BResponse{code=" + this.f9901b + ", msg='" + this.f9902c + "'}";
    }
}

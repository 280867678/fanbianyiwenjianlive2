package com.tencent.beacon.base.net;

import java.util.List;
import java.util.Map;

/* compiled from: BResponse.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public Map<String, List<String>> f5992a;

    /* renamed from: b  reason: collision with root package name */
    public int f5993b;

    /* renamed from: c  reason: collision with root package name */
    public String f5994c;

    /* renamed from: d  reason: collision with root package name */
    public byte[] f5995d;

    public a(Map<String, List<String>> map, int i2, String str, byte[] bArr) {
        this.f5992a = map;
        this.f5993b = i2;
        this.f5994c = str;
        this.f5995d = bArr;
    }

    public String toString() {
        return "BResponse{code=" + this.f5993b + ", msg='" + this.f5994c + "'}";
    }
}

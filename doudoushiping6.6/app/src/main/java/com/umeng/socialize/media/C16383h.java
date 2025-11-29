package com.umeng.socialize.media;

import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.utils.C16443b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.socialize.media.h */
/* loaded from: classes5.dex */
public class C16383h extends AbstractC16378c {

    /* renamed from: f */
    private String f51217f;

    /* renamed from: g */
    private String f51218g;

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: h */
    public UMediaObject.MediaType mo23010h() {
        return UMediaObject.MediaType.WEBPAGE;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: g */
    public Map<String, Object> mo23012g() {
        HashMap hashMap = new HashMap();
        if (mo23073d()) {
            hashMap.put(C16443b.f51511w, this.f51196b);
            hashMap.put(C16443b.f51512x, mo23010h());
            hashMap.put(C16443b.f51513y, this.f51197c);
        }
        return hashMap;
    }

    public C16383h(String str) {
        super(str);
    }

    /* renamed from: c */
    public void m23033c(String str) {
        this.f51217f = str;
    }

    /* renamed from: i */
    public String m23031i() {
        return this.f51217f;
    }

    /* renamed from: d */
    public void m23032d(String str) {
        this.f51218g = str;
    }

    /* renamed from: j */
    public String m23030j() {
        return this.f51218g;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: f */
    public byte[] mo23014f() {
        if (this.f51199e != null) {
            return this.f51199e.mo23014f();
        }
        return null;
    }
}

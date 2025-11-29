package com.umeng.socialize.media;

import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.utils.C16443b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.socialize.media.j */
/* loaded from: classes5.dex */
public class C16385j extends AbstractC16378c {
    public C16385j(String str) {
        super(str);
    }

    public C16385j(String str, String str2, String str3, UMImage uMImage) {
        this.f51196b = str;
        mo23077a(uMImage);
        this.f51198d = str3;
        m23074b(str2);
    }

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
        }
        return hashMap;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: f */
    public byte[] mo23014f() {
        if (this.f51199e != null) {
            return this.f51199e.mo23014f();
        }
        return null;
    }

    @Override // com.umeng.socialize.media.AbstractC16378c
    public String toString() {
        return "UMWEB [media_url=" + this.f51196b + ", title=" + this.f51197c + "media_url=" + this.f51196b + ", des=" + this.f51198d + ", qzone_thumb=]";
    }
}

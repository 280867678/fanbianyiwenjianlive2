package com.umeng.socialize.media;

import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.utils.C16443b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.socialize.media.i */
/* loaded from: classes5.dex */
public class C16384i extends AbstractC16378c {

    /* renamed from: f */
    private String f51219f;

    /* renamed from: g */
    private String f51220g;

    /* renamed from: h */
    private String f51221h;

    /* renamed from: i */
    private String f51222i;

    /* renamed from: j */
    private int f51223j;

    /* renamed from: i */
    public int m23024i() {
        return this.f51223j;
    }

    /* renamed from: a */
    public void m23029a(int i) {
        this.f51223j = i;
    }

    public C16384i(String str) {
        super(str);
    }

    /* renamed from: j */
    public String m23023j() {
        return this.f51219f;
    }

    /* renamed from: k */
    public String m23022k() {
        return this.f51220g;
    }

    /* renamed from: c */
    public void m23028c(String str) {
        this.f51220g = str;
    }

    /* renamed from: l */
    public String m23021l() {
        return this.f51221h;
    }

    /* renamed from: d */
    public void m23027d(String str) {
        this.f51221h = str;
    }

    /* renamed from: m */
    public String m23020m() {
        return this.f51222i;
    }

    /* renamed from: e */
    public void m23026e(String str) {
        this.f51222i = str;
    }

    /* renamed from: f */
    public void m23025f(String str) {
        this.f51219f = str;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: h */
    public UMediaObject.MediaType mo23010h() {
        return UMediaObject.MediaType.VEDIO;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: g */
    public final Map<String, Object> mo23012g() {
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
        return "UMVedio [media_url=" + this.f51196b + ", qzone_title=" + this.f51197c + ", qzone_thumb=media_url=" + this.f51196b + ", qzone_title=" + this.f51197c + ", qzone_thumb=]";
    }
}

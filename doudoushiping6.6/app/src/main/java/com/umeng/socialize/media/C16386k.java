package com.umeng.socialize.media;

import android.os.Parcel;
import com.umeng.socialize.media.UMediaObject;
import com.umeng.socialize.net.utils.C16443b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.umeng.socialize.media.k */
/* loaded from: classes5.dex */
public class C16386k extends AbstractC16378c {

    /* renamed from: f */
    private String f51224f;

    /* renamed from: g */
    private String f51225g;

    /* renamed from: h */
    private String f51226h;

    /* renamed from: i */
    private String f51227i;

    /* renamed from: j */
    private int f51228j;

    /* renamed from: k */
    private String f51229k;

    /* renamed from: c */
    public void m23017c(String str) {
        this.f51229k = str;
    }

    /* renamed from: i */
    public String m23009i() {
        return this.f51229k;
    }

    /* renamed from: j */
    public int m23008j() {
        return this.f51228j;
    }

    /* renamed from: a */
    public void m23019a(int i) {
        this.f51228j = i;
    }

    /* renamed from: k */
    public String m23007k() {
        return this.f51227i;
    }

    /* renamed from: d */
    public void m23016d(String str) {
        this.f51227i = str;
    }

    public C16386k(String str) {
        super(str);
    }

    /* renamed from: l */
    public String m23006l() {
        return this.f51225g;
    }

    /* renamed from: e */
    public void m23015e(String str) {
        this.f51225g = str;
    }

    /* renamed from: m */
    public String m23005m() {
        return this.f51226h;
    }

    /* renamed from: f */
    public void m23013f(String str) {
        this.f51226h = str;
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: h */
    public UMediaObject.MediaType mo23010h() {
        return UMediaObject.MediaType.MUSIC;
    }

    protected C16386k(Parcel parcel) {
        super(parcel);
    }

    @Override // com.umeng.socialize.media.UMediaObject
    /* renamed from: g */
    public final Map<String, Object> mo23012g() {
        HashMap hashMap = new HashMap();
        if (mo23073d()) {
            hashMap.put(C16443b.f51511w, this.f51196b);
            hashMap.put(C16443b.f51512x, mo23010h());
            hashMap.put(C16443b.f51513y, this.f51197c);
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
        return "UMusic [title=" + this.f51197c + "media_url=" + this.f51196b + ", qzone_title=" + this.f51197c + ", qzone_thumb=]";
    }

    @Override // com.umeng.socialize.media.AbstractC16378c
    /* renamed from: c */
    public UMImage mo23018c() {
        return this.f51199e;
    }

    /* renamed from: n */
    public String m23004n() {
        return this.f51224f;
    }

    /* renamed from: g */
    public void m23011g(String str) {
        this.f51224f = str;
    }
}

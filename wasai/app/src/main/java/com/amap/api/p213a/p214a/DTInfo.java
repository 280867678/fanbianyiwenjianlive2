package com.amap.api.p213a.p214a;

import com.tencent.open.SocialConstants;

@EntityClass(m14729a = "update_item")
/* renamed from: com.amap.api.a.a.au */
/* loaded from: classes.dex */
public class DTInfo {
    @EntityField(m14727a = "localPath", m14726b = 6)

    /* renamed from: h */
    protected String f8694h;
    @EntityField(m14727a = "mCompleteCode", m14726b = 2)

    /* renamed from: j */
    protected int f8696j;
    @EntityField(m14727a = "mState", m14726b = 2)

    /* renamed from: l */
    public int f8698l;
    @EntityField(m14727a = "title", m14726b = 6)

    /* renamed from: a */
    protected String f8687a = null;
    @EntityField(m14727a = SocialConstants.PARAM_URL, m14726b = 6)

    /* renamed from: b */
    protected String f8688b = null;
    @EntityField(m14727a = "mAdcode", m14726b = 6)

    /* renamed from: c */
    protected String f8689c = null;
    @EntityField(m14727a = "fileName", m14726b = 6)

    /* renamed from: d */
    protected String f8690d = null;
    @EntityField(m14727a = "version", m14726b = 6)

    /* renamed from: e */
    protected String f8691e = "";
    @EntityField(m14727a = "lLocalLength", m14726b = 5)

    /* renamed from: f */
    protected long f8692f = 0;
    @EntityField(m14727a = "lRemoteLength", m14726b = 5)

    /* renamed from: g */
    protected long f8693g = 0;
    @EntityField(m14727a = "isProvince", m14726b = 2)

    /* renamed from: i */
    protected int f8695i = 0;
    @EntityField(m14727a = "mCityCode", m14726b = 6)

    /* renamed from: k */
    protected String f8697k = "";
    @EntityField(m14727a = "mPinyin", m14726b = 6)

    /* renamed from: m */
    public String f8699m = "";

    /* renamed from: d */
    public String m16054d() {
        return this.f8687a;
    }

    /* renamed from: e */
    public String m16052e() {
        return this.f8691e;
    }

    /* renamed from: f */
    public String m16050f() {
        return this.f8689c;
    }

    /* renamed from: c */
    public void m16055c(String str) {
        this.f8689c = str;
    }

    /* renamed from: g */
    public String m16048g() {
        return this.f8688b;
    }

    /* renamed from: h */
    public int m16047h() {
        return this.f8696j;
    }

    /* renamed from: d */
    public void m16053d(String str) {
        this.f8697k = str;
    }

    /* renamed from: i */
    public String m16046i() {
        return this.f8699m;
    }

    /* renamed from: e */
    public static String m16051e(String str) {
        return "mAdcode='" + str + "'";
    }

    /* renamed from: f */
    public static String m16049f(String str) {
        return "mPinyin='" + str + "'";
    }
}

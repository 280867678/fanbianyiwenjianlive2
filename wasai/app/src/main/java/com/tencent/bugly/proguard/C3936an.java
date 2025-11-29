package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.an */
/* loaded from: classes.dex */
public final class C3936an extends AbstractC3951k {

    /* renamed from: i */
    private static byte[] f18448i;

    /* renamed from: j */
    private static Map<String, String> f18449j = new HashMap();

    /* renamed from: a */
    public byte f18450a = 0;

    /* renamed from: b */
    public int f18451b = 0;

    /* renamed from: c */
    public byte[] f18452c = null;

    /* renamed from: f */
    private String f18455f = "";

    /* renamed from: d */
    public long f18453d = 0;

    /* renamed from: g */
    private String f18456g = "";

    /* renamed from: e */
    public String f18454e = "";

    /* renamed from: h */
    private Map<String, String> f18457h = null;

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5960a(C3950j jVar) {
        jVar.m5976a(this.f18450a, 0);
        jVar.m5974a(this.f18451b, 1);
        byte[] bArr = this.f18452c;
        if (bArr != null) {
            jVar.m5964a(bArr, 2);
        }
        String str = this.f18455f;
        if (str != null) {
            jVar.m5969a(str, 3);
        }
        jVar.m5973a(this.f18453d, 4);
        String str2 = this.f18456g;
        if (str2 != null) {
            jVar.m5969a(str2, 5);
        }
        String str3 = this.f18454e;
        if (str3 != null) {
            jVar.m5969a(str3, 6);
        }
        Map<String, String> map = this.f18457h;
        if (map != null) {
            jVar.m5967a((Map) map, 7);
        }
    }

    static {
        f18448i = r0;
        byte[] bArr = {0};
        f18449j.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5961a(C3948i iVar) {
        this.f18450a = iVar.m6002a(this.f18450a, 0, true);
        this.f18451b = iVar.m5998a(this.f18451b, 1, true);
        byte[] bArr = f18448i;
        this.f18452c = iVar.m5984c(2, false);
        this.f18455f = iVar.m5986b(3, false);
        this.f18453d = iVar.m5996a(this.f18453d, 4, false);
        this.f18456g = iVar.m5986b(5, false);
        this.f18454e = iVar.m5986b(6, false);
        this.f18457h = (Map) iVar.m5993a((C3948i) f18449j, 7, false);
    }
}

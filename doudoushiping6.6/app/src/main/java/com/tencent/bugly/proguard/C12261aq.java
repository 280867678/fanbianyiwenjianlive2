package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.aq */
/* loaded from: classes5.dex */
public final class C12261aq extends AbstractC12276k {

    /* renamed from: i */
    private static byte[] f41783i;

    /* renamed from: j */
    private static Map<String, String> f41784j = new HashMap();

    /* renamed from: a */
    public byte f41785a = 0;

    /* renamed from: b */
    public int f41786b = 0;

    /* renamed from: c */
    public byte[] f41787c = null;

    /* renamed from: d */
    public String f41788d = "";

    /* renamed from: e */
    public long f41789e = 0;

    /* renamed from: h */
    private String f41792h = "";

    /* renamed from: f */
    public String f41790f = "";

    /* renamed from: g */
    public Map<String, String> f41791g = null;

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30684a(C12275j jVar) {
        jVar.m30700a(this.f41785a, 0);
        jVar.m30698a(this.f41786b, 1);
        byte[] bArr = this.f41787c;
        if (bArr != null) {
            jVar.m30688a(bArr, 2);
        }
        String str = this.f41788d;
        if (str != null) {
            jVar.m30693a(str, 3);
        }
        jVar.m30697a(this.f41789e, 4);
        String str2 = this.f41792h;
        if (str2 != null) {
            jVar.m30693a(str2, 5);
        }
        String str3 = this.f41790f;
        if (str3 != null) {
            jVar.m30693a(str3, 6);
        }
        Map<String, String> map = this.f41791g;
        if (map != null) {
            jVar.m30691a((Map) map, 7);
        }
    }

    static {
        f41783i = r0;
        byte[] bArr = {0};
        f41784j.put("", "");
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30685a(C12273i iVar) {
        this.f41785a = iVar.m30726a(this.f41785a, 0, true);
        this.f41786b = iVar.m30722a(this.f41786b, 1, true);
        byte[] bArr = f41783i;
        this.f41787c = iVar.m30708c(2, false);
        this.f41788d = iVar.m30710b(3, false);
        this.f41789e = iVar.m30720a(this.f41789e, 4, false);
        this.f41792h = iVar.m30710b(5, false);
        this.f41790f = iVar.m30710b(6, false);
        this.f41791g = (Map) iVar.m30717a((C12273i) f41784j, 7, false);
    }
}

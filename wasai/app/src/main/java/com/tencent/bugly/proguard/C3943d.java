package com.tencent.bugly.proguard;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.d */
/* loaded from: classes.dex */
public final class C3943d extends C3942c {

    /* renamed from: f */
    private static HashMap<String, byte[]> f18494f;

    /* renamed from: g */
    private static HashMap<String, HashMap<String, byte[]>> f18495g;

    /* renamed from: e */
    private C3945f f18496e = new C3945f();

    public C3943d() {
        this.f18496e.f18501a = (short) 2;
    }

    @Override // com.tencent.bugly.proguard.C3942c, com.tencent.bugly.proguard.C3922a
    /* renamed from: a */
    public final <T> void mo6022a(String str, T t) {
        if (!str.startsWith(".")) {
            super.mo6022a(str, (String) t);
            return;
        }
        throw new IllegalArgumentException("put name can not startwith . , now is " + str);
    }

    @Override // com.tencent.bugly.proguard.C3942c
    /* renamed from: c */
    public final void mo6019c() {
        super.mo6019c();
        this.f18496e.f18501a = (short) 3;
    }

    @Override // com.tencent.bugly.proguard.C3942c, com.tencent.bugly.proguard.C3922a
    /* renamed from: a */
    public final byte[] mo6024a() {
        if (this.f18496e.f18501a != 2) {
            if (this.f18496e.f18503c == null) {
                this.f18496e.f18503c = "";
            }
            if (this.f18496e.f18504d == null) {
                this.f18496e.f18504d = "";
            }
        } else if (this.f18496e.f18503c.equals("")) {
            throw new IllegalArgumentException("servantName can not is null");
        } else if (this.f18496e.f18504d.equals("")) {
            throw new IllegalArgumentException("funcName can not is null");
        }
        C3950j jVar = new C3950j(0);
        jVar.m5970a(this.f18365b);
        if (this.f18496e.f18501a == 2) {
            jVar.m5967a((Map) this.f18364a, 0);
        } else {
            jVar.m5967a((Map) this.f18491d, 0);
        }
        this.f18496e.f18505e = C3952l.m5955a(jVar.m5977a());
        C3950j jVar2 = new C3950j(0);
        jVar2.m5970a(this.f18365b);
        this.f18496e.mo5960a(jVar2);
        byte[] a = C3952l.m5955a(jVar2.m5977a());
        int length = a.length + 4;
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length).put(a).flip();
        return allocate.array();
    }

    @Override // com.tencent.bugly.proguard.C3942c, com.tencent.bugly.proguard.C3922a
    /* renamed from: a */
    public final void mo6021a(byte[] bArr) {
        if (bArr.length >= 4) {
            try {
                C3948i iVar = new C3948i(bArr, 4);
                iVar.m5992a(this.f18365b);
                this.f18496e.mo5961a(iVar);
                if (this.f18496e.f18501a == 3) {
                    C3948i iVar2 = new C3948i(this.f18496e.f18505e);
                    iVar2.m5992a(this.f18365b);
                    if (f18494f == null) {
                        HashMap<String, byte[]> hashMap = new HashMap<>();
                        f18494f = hashMap;
                        hashMap.put("", new byte[0]);
                    }
                    this.f18491d = iVar2.m5991a((Map) f18494f, 0, false);
                    return;
                }
                C3948i iVar3 = new C3948i(this.f18496e.f18505e);
                iVar3.m5992a(this.f18365b);
                if (f18495g == null) {
                    f18495g = new HashMap<>();
                    HashMap<String, byte[]> hashMap2 = new HashMap<>();
                    hashMap2.put("", new byte[0]);
                    f18495g.put("", hashMap2);
                }
                this.f18364a = iVar3.m5991a((Map) f18495g, 0, false);
                new HashMap();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new IllegalArgumentException("decode package must include size head");
        }
    }

    /* renamed from: b */
    public final void m6020b(String str) {
        this.f18496e.f18503c = str;
    }

    /* renamed from: c */
    public final void m6018c(String str) {
        this.f18496e.f18504d = str;
    }

    /* renamed from: a */
    public final void m6023a(int i) {
        this.f18496e.f18502b = 1;
    }
}

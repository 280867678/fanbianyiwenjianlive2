package com.tencent.bugly.proguard;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.d */
/* loaded from: classes5.dex */
public final class C12268d extends C12267c {

    /* renamed from: f */
    private static HashMap<String, byte[]> f41829f;

    /* renamed from: g */
    private static HashMap<String, HashMap<String, byte[]>> f41830g;

    /* renamed from: e */
    private C12270f f41831e = new C12270f();

    public C12268d() {
        this.f41831e.f41836a = (short) 2;
    }

    @Override // com.tencent.bugly.proguard.C12267c, com.tencent.bugly.proguard.C12244a
    /* renamed from: a */
    public final <T> void mo30747a(String str, T t) {
        if (!str.startsWith(".")) {
            super.mo30747a(str, (String) t);
            return;
        }
        throw new IllegalArgumentException("put name can not startwith . , now is " + str);
    }

    @Override // com.tencent.bugly.proguard.C12267c
    /* renamed from: c */
    public final void mo30743c() {
        super.mo30743c();
        this.f41831e.f41836a = (short) 3;
    }

    @Override // com.tencent.bugly.proguard.C12267c, com.tencent.bugly.proguard.C12244a
    /* renamed from: a */
    public final byte[] mo30748a() {
        if (this.f41831e.f41836a != 2) {
            if (this.f41831e.f41838c == null) {
                this.f41831e.f41838c = "";
            }
            if (this.f41831e.f41839d == null) {
                this.f41831e.f41839d = "";
            }
        } else if (this.f41831e.f41838c.equals("")) {
            throw new IllegalArgumentException("servantName can not is null");
        } else if (this.f41831e.f41839d.equals("")) {
            throw new IllegalArgumentException("funcName can not is null");
        }
        C12275j jVar = new C12275j(0);
        jVar.m30694a(this.f41699b);
        if (this.f41831e.f41836a == 2) {
            jVar.m30691a((Map) this.f41698a, 0);
        } else {
            jVar.m30691a((Map) this.f41826d, 0);
        }
        this.f41831e.f41840e = C12277l.m30679a(jVar.m30701a());
        C12275j jVar2 = new C12275j(0);
        jVar2.m30694a(this.f41699b);
        this.f41831e.mo30684a(jVar2);
        byte[] a = C12277l.m30679a(jVar2.m30701a());
        int length = a.length + 4;
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length).put(a).flip();
        return allocate.array();
    }

    @Override // com.tencent.bugly.proguard.C12267c, com.tencent.bugly.proguard.C12244a
    /* renamed from: a */
    public final void mo30746a(byte[] bArr) {
        if (bArr.length >= 4) {
            try {
                C12273i iVar = new C12273i(bArr, 4);
                iVar.m30716a(this.f41699b);
                this.f41831e.mo30685a(iVar);
                if (this.f41831e.f41836a == 3) {
                    C12273i iVar2 = new C12273i(this.f41831e.f41840e);
                    iVar2.m30716a(this.f41699b);
                    if (f41829f == null) {
                        HashMap<String, byte[]> hashMap = new HashMap<>();
                        f41829f = hashMap;
                        hashMap.put("", new byte[0]);
                    }
                    this.f41826d = iVar2.m30715a((Map) f41829f, 0, false);
                    return;
                }
                C12273i iVar3 = new C12273i(this.f41831e.f41840e);
                iVar3.m30716a(this.f41699b);
                if (f41830g == null) {
                    f41830g = new HashMap<>();
                    HashMap<String, byte[]> hashMap2 = new HashMap<>();
                    hashMap2.put("", new byte[0]);
                    f41830g.put("", hashMap2);
                }
                this.f41698a = iVar3.m30715a((Map) f41830g, 0, false);
                new HashMap();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } else {
            throw new IllegalArgumentException("decode package must include size head");
        }
    }

    /* renamed from: b */
    public final void m30744b(String str) {
        this.f41831e.f41838c = str;
    }

    /* renamed from: c */
    public final void m30742c(String str) {
        this.f41831e.f41839d = str;
    }

    /* renamed from: b */
    public final void m30745b(int i) {
        this.f41831e.f41837b = 1;
    }
}

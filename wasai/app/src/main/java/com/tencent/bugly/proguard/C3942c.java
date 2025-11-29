package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.c */
/* loaded from: classes.dex */
public class C3942c extends C3922a {

    /* renamed from: d */
    protected HashMap<String, byte[]> f18491d = null;

    /* renamed from: e */
    private HashMap<String, Object> f18492e = new HashMap<>();

    /* renamed from: f */
    private C3948i f18493f = new C3948i();

    @Override // com.tencent.bugly.proguard.C3922a
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ void mo6026a(String str) {
        super.mo6026a(str);
    }

    /* renamed from: c */
    public void mo6019c() {
        this.f18491d = new HashMap<>();
    }

    @Override // com.tencent.bugly.proguard.C3922a
    /* renamed from: a */
    public <T> void mo6022a(String str, T t) {
        if (this.f18491d == null) {
            super.mo6022a(str, (String) t);
        } else if (str == null) {
            throw new IllegalArgumentException("put key can not is null");
        } else if (t == null) {
            throw new IllegalArgumentException("put value can not is null");
        } else if (!(t instanceof Set)) {
            C3950j jVar = new C3950j();
            jVar.m5970a(this.f18365b);
            jVar.m5971a(t, 0);
            this.f18491d.put(str, C3952l.m5955a(jVar.m5977a()));
        } else {
            throw new IllegalArgumentException("can not support Set");
        }
    }

    /* renamed from: b */
    public final <T> T m6025b(String str, T t) throws C3941b {
        HashMap<String, byte[]> hashMap = this.f18491d;
        if (hashMap != null) {
            if (!hashMap.containsKey(str)) {
                return null;
            }
            if (this.f18492e.containsKey(str)) {
                return (T) this.f18492e.get(str);
            }
            try {
                this.f18493f.m5988a(this.f18491d.get(str));
                this.f18493f.m5992a(this.f18365b);
                T t2 = (T) this.f18493f.m5993a((C3948i) t, 0, true);
                if (t2 != null) {
                    this.f18492e.put(str, t2);
                }
                return t2;
            } catch (Exception e) {
                throw new C3941b(e);
            }
        } else if (!this.f18364a.containsKey(str)) {
            return null;
        } else {
            if (this.f18492e.containsKey(str)) {
                return (T) this.f18492e.get(str);
            }
            byte[] bArr = new byte[0];
            Iterator<Map.Entry<String, byte[]>> it2 = this.f18364a.get(str).entrySet().iterator();
            if (it2.hasNext()) {
                Map.Entry<String, byte[]> next = it2.next();
                next.getKey();
                bArr = next.getValue();
            }
            try {
                this.f18493f.m5988a(bArr);
                this.f18493f.m5992a(this.f18365b);
                T t3 = (T) this.f18493f.m5993a((C3948i) t, 0, true);
                this.f18492e.put(str, t3);
                return t3;
            } catch (Exception e2) {
                throw new C3941b(e2);
            }
        }
    }

    @Override // com.tencent.bugly.proguard.C3922a
    /* renamed from: a */
    public byte[] mo6024a() {
        if (this.f18491d == null) {
            return super.mo6024a();
        }
        C3950j jVar = new C3950j(0);
        jVar.m5970a(this.f18365b);
        jVar.m5967a((Map) this.f18491d, 0);
        return C3952l.m5955a(jVar.m5977a());
    }

    @Override // com.tencent.bugly.proguard.C3922a
    /* renamed from: a */
    public void mo6021a(byte[] bArr) {
        try {
            super.mo6021a(bArr);
        } catch (Exception unused) {
            this.f18493f.m5988a(bArr);
            this.f18493f.m5992a(this.f18365b);
            HashMap hashMap = new HashMap(1);
            hashMap.put("", new byte[0]);
            this.f18491d = this.f18493f.m5991a((Map) hashMap, 0, false);
        }
    }
}

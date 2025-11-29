package com.tencent.bugly.proguard;

import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.proguard.f */
/* loaded from: classes.dex */
public final class C3945f extends AbstractC3951k {

    /* renamed from: e */
    public byte[] f18505e;

    /* renamed from: i */
    private Map<String, String> f18509i;

    /* renamed from: j */
    private Map<String, String> f18510j;

    /* renamed from: m */
    private static /* synthetic */ boolean f18500m = !C3945f.class.desiredAssertionStatus();

    /* renamed from: k */
    private static byte[] f18498k = null;

    /* renamed from: l */
    private static Map<String, String> f18499l = null;

    /* renamed from: a */
    public short f18501a = 0;

    /* renamed from: f */
    private byte f18506f = 0;

    /* renamed from: g */
    private int f18507g = 0;

    /* renamed from: b */
    public int f18502b = 0;

    /* renamed from: c */
    public String f18503c = null;

    /* renamed from: d */
    public String f18504d = null;

    /* renamed from: h */
    private int f18508h = 0;

    public final boolean equals(Object obj) {
        C3945f fVar = (C3945f) obj;
        return C3952l.m5958a(1, (int) fVar.f18501a) && C3952l.m5958a(1, (int) fVar.f18506f) && C3952l.m5958a(1, fVar.f18507g) && C3952l.m5958a(1, fVar.f18502b) && C3952l.m5956a((Object) 1, (Object) fVar.f18503c) && C3952l.m5956a((Object) 1, (Object) fVar.f18504d) && C3952l.m5956a((Object) 1, (Object) fVar.f18505e) && C3952l.m5958a(1, fVar.f18508h) && C3952l.m5956a((Object) 1, (Object) fVar.f18509i) && C3952l.m5956a((Object) 1, (Object) fVar.f18510j);
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (f18500m) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5960a(C3950j jVar) {
        jVar.m5966a(this.f18501a, 1);
        jVar.m5976a(this.f18506f, 2);
        jVar.m5974a(this.f18507g, 3);
        jVar.m5974a(this.f18502b, 4);
        jVar.m5969a(this.f18503c, 5);
        jVar.m5969a(this.f18504d, 6);
        jVar.m5964a(this.f18505e, 7);
        jVar.m5974a(this.f18508h, 8);
        jVar.m5967a((Map) this.f18509i, 9);
        jVar.m5967a((Map) this.f18510j, 10);
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5961a(C3948i iVar) {
        try {
            this.f18501a = iVar.m5989a(this.f18501a, 1, true);
            this.f18506f = iVar.m6002a(this.f18506f, 2, true);
            this.f18507g = iVar.m5998a(this.f18507g, 3, true);
            this.f18502b = iVar.m5998a(this.f18502b, 4, true);
            this.f18503c = iVar.m5986b(5, true);
            this.f18504d = iVar.m5986b(6, true);
            if (f18498k == null) {
                f18498k = new byte[]{0};
            }
            byte[] bArr = f18498k;
            this.f18505e = iVar.m5984c(7, true);
            this.f18508h = iVar.m5998a(this.f18508h, 8, true);
            if (f18499l == null) {
                HashMap hashMap = new HashMap();
                f18499l = hashMap;
                hashMap.put("", "");
            }
            this.f18509i = (Map) iVar.m5993a((C3948i) f18499l, 9, true);
            if (f18499l == null) {
                HashMap hashMap2 = new HashMap();
                f18499l = hashMap2;
                hashMap2.put("", "");
            }
            this.f18510j = (Map) iVar.m5993a((C3948i) f18499l, 10, true);
        } catch (Exception e) {
            e.printStackTrace();
            PrintStream printStream = System.out;
            printStream.println("RequestPacket decode error " + C3944e.m6017a(this.f18505e));
            throw new RuntimeException(e);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC3951k
    /* renamed from: a */
    public final void mo5959a(StringBuilder sb, int i) {
        C3947h hVar = new C3947h(sb, i);
        hVar.m6008a(this.f18501a, "iVersion");
        hVar.m6016a(this.f18506f, "cPacketType");
        hVar.m6015a(this.f18507g, "iMessageType");
        hVar.m6015a(this.f18502b, "iRequestId");
        hVar.m6010a(this.f18503c, "sServantName");
        hVar.m6010a(this.f18504d, "sFuncName");
        hVar.m6006a(this.f18505e, "sBuffer");
        hVar.m6015a(this.f18508h, "iTimeout");
        hVar.m6009a((Map) this.f18509i, "context");
        hVar.m6009a((Map) this.f18510j, "status");
    }
}

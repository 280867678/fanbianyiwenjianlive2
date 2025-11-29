package com.tencent.bugly.proguard;

import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.tencent.bugly.proguard.f */
/* loaded from: classes5.dex */
public final class C12270f extends AbstractC12276k {

    /* renamed from: e */
    public byte[] f41840e;

    /* renamed from: i */
    private Map<String, String> f41844i;

    /* renamed from: j */
    private Map<String, String> f41845j;

    /* renamed from: m */
    private static /* synthetic */ boolean f41835m = !C12270f.class.desiredAssertionStatus();

    /* renamed from: k */
    private static byte[] f41833k = null;

    /* renamed from: l */
    private static Map<String, String> f41834l = null;

    /* renamed from: a */
    public short f41836a = 0;

    /* renamed from: f */
    private byte f41841f = 0;

    /* renamed from: g */
    private int f41842g = 0;

    /* renamed from: b */
    public int f41837b = 0;

    /* renamed from: c */
    public String f41838c = null;

    /* renamed from: d */
    public String f41839d = null;

    /* renamed from: h */
    private int f41843h = 0;

    public final boolean equals(Object obj) {
        C12270f fVar = (C12270f) obj;
        return C12277l.m30682a(1, (int) fVar.f41836a) && C12277l.m30682a(1, (int) fVar.f41841f) && C12277l.m30682a(1, fVar.f41842g) && C12277l.m30682a(1, fVar.f41837b) && C12277l.m30680a((Object) 1, (Object) fVar.f41838c) && C12277l.m30680a((Object) 1, (Object) fVar.f41839d) && C12277l.m30680a((Object) 1, (Object) fVar.f41840e) && C12277l.m30682a(1, fVar.f41843h) && C12277l.m30680a((Object) 1, (Object) fVar.f41844i) && C12277l.m30680a((Object) 1, (Object) fVar.f41845j);
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (f41835m) {
                return null;
            }
            throw new AssertionError();
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30684a(C12275j jVar) {
        jVar.m30690a(this.f41836a, 1);
        jVar.m30700a(this.f41841f, 2);
        jVar.m30698a(this.f41842g, 3);
        jVar.m30698a(this.f41837b, 4);
        jVar.m30693a(this.f41838c, 5);
        jVar.m30693a(this.f41839d, 6);
        jVar.m30688a(this.f41840e, 7);
        jVar.m30698a(this.f41843h, 8);
        jVar.m30691a((Map) this.f41844i, 9);
        jVar.m30691a((Map) this.f41845j, 10);
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30685a(C12273i iVar) {
        try {
            this.f41836a = iVar.m30713a(this.f41836a, 1, true);
            this.f41841f = iVar.m30726a(this.f41841f, 2, true);
            this.f41842g = iVar.m30722a(this.f41842g, 3, true);
            this.f41837b = iVar.m30722a(this.f41837b, 4, true);
            this.f41838c = iVar.m30710b(5, true);
            this.f41839d = iVar.m30710b(6, true);
            if (f41833k == null) {
                f41833k = new byte[]{0};
            }
            byte[] bArr = f41833k;
            this.f41840e = iVar.m30708c(7, true);
            this.f41843h = iVar.m30722a(this.f41843h, 8, true);
            if (f41834l == null) {
                HashMap hashMap = new HashMap();
                f41834l = hashMap;
                hashMap.put("", "");
            }
            this.f41844i = (Map) iVar.m30717a((C12273i) f41834l, 9, true);
            if (f41834l == null) {
                HashMap hashMap2 = new HashMap();
                f41834l = hashMap2;
                hashMap2.put("", "");
            }
            this.f41845j = (Map) iVar.m30717a((C12273i) f41834l, 10, true);
        } catch (Exception e) {
            e.printStackTrace();
            PrintStream printStream = System.out;
            printStream.println("RequestPacket decode error " + C12269e.m30741a(this.f41840e));
            throw new RuntimeException(e);
        }
    }

    @Override // com.tencent.bugly.proguard.AbstractC12276k
    /* renamed from: a */
    public final void mo30683a(StringBuilder sb, int i) {
        C12272h hVar = new C12272h(sb, i);
        hVar.m30732a(this.f41836a, "iVersion");
        hVar.m30740a(this.f41841f, "cPacketType");
        hVar.m30739a(this.f41842g, "iMessageType");
        hVar.m30739a(this.f41837b, "iRequestId");
        hVar.m30734a(this.f41838c, "sServantName");
        hVar.m30734a(this.f41839d, "sFuncName");
        hVar.m30730a(this.f41840e, "sBuffer");
        hVar.m30739a(this.f41843h, "iTimeout");
        hVar.m30733a((Map) this.f41844i, "context");
        hVar.m30733a((Map) this.f41845j, "status");
    }
}

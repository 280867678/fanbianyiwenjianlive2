package cn.jiguang.p105bk;

import cn.jiguang.api.JCoreManager;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p100bf.C1055a;
import java.nio.ByteBuffer;

/* renamed from: cn.jiguang.bk.d */
/* loaded from: classes.dex */
public class C1122d {

    /* renamed from: a */
    public int f5898a;

    /* renamed from: b */
    public int f5899b;

    /* renamed from: c */
    public int f5900c;

    /* renamed from: d */
    public int f5901d;

    /* renamed from: e */
    private final C1121c f5902e;

    /* renamed from: f */
    private ByteBuffer f5903f;

    /* renamed from: g */
    private int f5904g;

    /* renamed from: h */
    private String f5905h;

    /* renamed from: i */
    private String f5906i;

    public C1122d(C1121c cVar, ByteBuffer byteBuffer) {
        this.f5902e = cVar;
        if (byteBuffer != null) {
            this.f5903f = byteBuffer;
            m19844a();
            return;
        }
        C1037c.m20337g("LoginResponse", "No body to parse.");
    }

    /* renamed from: a */
    private void m19844a() {
        try {
            this.f5898a = this.f5903f.getShort();
        } catch (Throwable unused) {
            this.f5898a = 10000;
        }
        if (this.f5898a > 0) {
            C1037c.m20335i("LoginResponse", "Response error - code:" + this.f5898a);
        }
        ByteBuffer byteBuffer = this.f5903f;
        this.f5901d = -1;
        int i = this.f5898a;
        if (i == 0) {
            try {
                this.f5899b = byteBuffer.getInt();
                this.f5904g = byteBuffer.getShort();
                this.f5905h = C1120b.m19846a(byteBuffer);
                this.f5900c = byteBuffer.getInt();
            } catch (Throwable unused2) {
                this.f5898a = 10000;
            }
            try {
                this.f5901d = byteBuffer.get();
                C1037c.m20344c("LoginResponse", "idc parse success, value:" + this.f5901d);
            } catch (Throwable th) {
                C1037c.m20337g("LoginResponse", "parse idc failed, error:" + th);
            }
        } else if (i == 1012) {
            try {
                this.f5906i = C1120b.m19846a(byteBuffer);
            } catch (Throwable unused3) {
                this.f5898a = 10000;
            }
            C1055a.m20232a(JCoreManager.getAppContext(null), this.f5906i);
        }
    }

    public String toString() {
        return "[LoginResponse] - code:" + this.f5898a + ",sid:" + this.f5899b + ", serverVersion:" + this.f5904g + ", sessionKey:" + this.f5905h + ", serverTime:" + this.f5900c + ", idc:" + this.f5901d + ", connectInfo:" + this.f5906i;
    }
}

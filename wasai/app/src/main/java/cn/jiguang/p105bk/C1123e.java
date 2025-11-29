package cn.jiguang.p105bk;

import cn.jiguang.api.JCoreManager;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p100bf.C1055a;
import java.nio.ByteBuffer;

/* renamed from: cn.jiguang.bk.e */
/* loaded from: classes.dex */
public class C1123e {

    /* renamed from: a */
    public int f5907a;

    /* renamed from: b */
    public long f5908b;

    /* renamed from: c */
    public String f5909c;

    /* renamed from: d */
    public String f5910d;

    /* renamed from: e */
    public String f5911e;

    /* renamed from: f */
    private final C1121c f5912f;

    /* renamed from: g */
    private ByteBuffer f5913g;

    /* renamed from: h */
    private String f5914h;

    /* renamed from: i */
    private String f5915i;

    public C1123e(C1121c cVar, ByteBuffer byteBuffer) {
        this.f5912f = cVar;
        if (byteBuffer != null) {
            this.f5913g = byteBuffer;
            m19843a();
            return;
        }
        C1037c.m20337g("RegisterResponse", "No body to parse.");
    }

    /* renamed from: a */
    private void m19843a() {
        try {
            this.f5907a = this.f5913g.getShort();
        } catch (Throwable unused) {
            this.f5907a = 10000;
        }
        if (this.f5907a > 0) {
            C1037c.m20335i("RegisterResponse", "Response error - code:" + this.f5907a);
        }
        ByteBuffer byteBuffer = this.f5913g;
        int i = this.f5907a;
        try {
            if (i == 0) {
                this.f5908b = byteBuffer.getLong();
                this.f5909c = C1120b.m19846a(byteBuffer);
                this.f5910d = C1120b.m19846a(byteBuffer);
            } else if (i == 1007) {
                this.f5914h = C1120b.m19846a(byteBuffer);
            } else if (i == 1012) {
                try {
                    this.f5915i = C1120b.m19846a(byteBuffer);
                } catch (Throwable unused2) {
                    this.f5907a = 10000;
                }
                C1055a.m20232a(JCoreManager.getAppContext(null), this.f5915i);
            }
        } catch (Throwable unused3) {
            this.f5907a = 10000;
        }
    }

    public String toString() {
        return "[RegisterResponse] - code:" + this.f5907a + ", juid:" + this.f5908b + ", password:" + this.f5909c + ", regId:" + this.f5910d + ", deviceId:" + this.f5911e + ", connectInfo:" + this.f5915i;
    }
}

package cn.jpush.android.p138aa;

import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushResponse;
import java.nio.ByteBuffer;

/* renamed from: cn.jpush.android.aa.f */
/* loaded from: classes.dex */
public class C1307f extends JPushResponse {

    /* renamed from: a */
    int f6470a;

    /* renamed from: b */
    String f6471b;

    public C1307f(int i, long j, long j2, ByteBuffer byteBuffer) {
        super(i, j, j2, byteBuffer);
        parseBody();
    }

    public C1307f(JPushResponse jPushResponse) {
        this(jPushResponse.getCmd(), jPushResponse.getRid(), jPushResponse.rquestId, jPushResponse.getBody());
    }

    /* renamed from: a */
    public String m18760a() {
        return this.f6471b;
    }

    @Override // cn.jpush.android.local.JPushResponse
    protected void parseBody() {
        try {
            if (this.cmd == 10) {
                this.f6470a = this.body.getShort();
            }
            if (this.f6470a > 0) {
                Logger.m18396e("TagaliasResponse", "Response error - code:" + this.f6470a);
                return;
            }
            byte[] bArr = new byte[this.body.getShort()];
            this.body.get(bArr);
            this.f6471b = new String(bArr, "UTF-8");
        } catch (Throwable th) {
            Logger.m18387ww("TagaliasResponse", "parse failed:" + th.getMessage());
        }
    }

    @Override // cn.jpush.android.local.JPushResponse
    public String toString() {
        return "[TagaliasResponse] - action:" + this.f6471b + " - " + super.toString();
    }
}

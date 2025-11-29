package cn.jpush.android.p138aa;

import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushResponse;
import java.nio.ByteBuffer;

/* renamed from: cn.jpush.android.aa.d */
/* loaded from: classes.dex */
public class C1305d extends JPushResponse {

    /* renamed from: a */
    int f6463a;

    /* renamed from: b */
    long f6464b;

    /* renamed from: c */
    String f6465c;

    public C1305d(int i, long j, long j2, ByteBuffer byteBuffer) {
        super(i, j, j2, byteBuffer);
        parseBody();
    }

    public C1305d(JPushResponse jPushResponse) {
        this(jPushResponse.getCmd(), jPushResponse.getRid(), jPushResponse.rquestId, jPushResponse.getBody());
    }

    /* renamed from: a */
    public int m18772a() {
        return this.f6463a;
    }

    /* renamed from: b */
    public long m18771b() {
        return this.f6464b;
    }

    /* renamed from: c */
    public String m18770c() {
        return this.f6465c;
    }

    @Override // cn.jpush.android.local.JPushResponse
    protected void parseBody() {
        try {
            this.f6463a = this.body.get();
            this.f6464b = this.body.getLong();
            byte[] bArr = new byte[this.body.getShort()];
            this.body.get(bArr);
            this.f6465c = new String(bArr, "UTF-8");
        } catch (Throwable unused) {
            Logger.m18387ww("MessagePush", "parse msg content failed");
        }
    }

    @Override // cn.jpush.android.local.JPushResponse
    public String toString() {
        return "[MessagePush] - msgType:" + this.f6463a + ", msgId:" + this.f6464b + ", msgContent:" + this.f6465c + " - " + super.toString();
    }
}

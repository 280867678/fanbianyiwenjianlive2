package cn.jpush.android.p138aa;

import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushResponse;
import java.nio.ByteBuffer;

/* renamed from: cn.jpush.android.aa.a */
/* loaded from: classes.dex */
public class C1302a extends JPushResponse {

    /* renamed from: a */
    private int f6459a;

    public C1302a(int i, long j, long j2, ByteBuffer byteBuffer) {
        super(i, j, j2, byteBuffer);
        parseBody();
    }

    public C1302a(JPushResponse jPushResponse) {
        this(jPushResponse.getCmd(), jPushResponse.getRid(), jPushResponse.rquestId, jPushResponse.getBody());
    }

    /* renamed from: a */
    public int m18784a() {
        return this.f6459a;
    }

    @Override // cn.jpush.android.local.JPushResponse
    protected void parseBody() {
        try {
            this.f6459a = this.body.getShort();
        } catch (Throwable th) {
            Logger.m18387ww("CommonResponse", "parse code failed :" + th.getMessage());
        }
    }

    @Override // cn.jpush.android.local.JPushResponse
    public String toString() {
        return "[CommonResponse] - " + this.f6459a;
    }
}

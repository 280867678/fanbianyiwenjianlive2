package cn.jpush.android.p155o;

import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushResponse;
import java.nio.ByteBuffer;

/* renamed from: cn.jpush.android.o.a */
/* loaded from: classes.dex */
public class C1395a extends JPushResponse {

    /* renamed from: a */
    private int f6849a;

    public C1395a(int i, long j, long j2, ByteBuffer byteBuffer) {
        super(i, j, j2, byteBuffer);
        this.f6849a = 0;
        parseBody();
    }

    public C1395a(JPushResponse jPushResponse) {
        this(jPushResponse.getCmd(), jPushResponse.getRid(), jPushResponse.rquestId, jPushResponse.getBody());
    }

    /* renamed from: a */
    public int m18280a() {
        return this.f6849a;
    }

    @Override // cn.jpush.android.local.JPushResponse
    protected void parseBody() {
        try {
            if (this.body != null) {
                this.f6849a = this.body.get();
                Logger.m18387ww("GeoControl", "control type:" + this.f6849a);
            }
        } catch (Throwable unused) {
            Logger.m18387ww("GeoControl", "parse geoContorl failed");
        }
    }

    @Override // cn.jpush.android.local.JPushResponse
    public String toString() {
        return "[GeoControl] - type:" + this.f6849a + " - " + super.toString();
    }
}

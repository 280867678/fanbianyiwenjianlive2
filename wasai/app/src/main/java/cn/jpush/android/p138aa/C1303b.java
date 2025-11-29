package cn.jpush.android.p138aa;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushResponse;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.aa.b */
/* loaded from: classes.dex */
public class C1303b extends JPushResponse {

    /* renamed from: a */
    private int f6460a;

    /* renamed from: b */
    private long f6461b;

    /* renamed from: c */
    private int f6462c;

    public C1303b(int i, long j, long j2, ByteBuffer byteBuffer) {
        super(i, j, j2, byteBuffer);
        this.f6460a = 0;
        this.f6461b = 300000L;
        this.f6462c = 5;
        parseBody();
    }

    public C1303b(JPushResponse jPushResponse) {
        this(jPushResponse.getCmd(), jPushResponse.getRid(), jPushResponse.rquestId, jPushResponse.getBody());
    }

    /* renamed from: a */
    public int m18783a() {
        return this.f6460a;
    }

    /* renamed from: b */
    public long m18782b() {
        return this.f6461b;
    }

    /* renamed from: c */
    public int m18781c() {
        return this.f6462c;
    }

    @Override // cn.jpush.android.local.JPushResponse
    protected void parseBody() {
        try {
            if (this.body != null) {
                byte[] bArr = new byte[this.body.getShort()];
                this.body.get(bArr);
                String str = new String(bArr, "UTF-8");
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject = new JSONObject(str);
                    this.f6460a = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE, 0);
                    this.f6461b = jSONObject.optLong("timeInterval", 300000L);
                    this.f6462c = jSONObject.optInt("limitCount", 5);
                }
                Logger.m18398d("MessagePush", "[parseBody]: code=" + this.f6460a + ", reqTimeInterval=" + this.f6461b + ", reqLimitCount=" + this.f6462c);
            }
        } catch (Throwable unused) {
            Logger.m18387ww("MessagePush", "parse in app pull response failed");
        }
    }

    @Override // cn.jpush.android.local.JPushResponse
    public String toString() {
        return "[InAppPullResponse] - code:" + this.f6460a + ", reqTimeInterval:" + this.f6461b + ", reqLimitCount:" + this.f6462c + " - " + super.toString();
    }
}

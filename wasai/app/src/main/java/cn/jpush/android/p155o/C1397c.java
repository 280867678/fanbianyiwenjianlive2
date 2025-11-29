package cn.jpush.android.p155o;

import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushResponse;
import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jpush.android.o.c */
/* loaded from: classes.dex */
public class C1397c extends JPushResponse {

    /* renamed from: a */
    private int f6850a;

    /* renamed from: b */
    private JSONObject f6851b;

    /* renamed from: c */
    private JSONArray f6852c;

    public C1397c(int i, long j, long j2, ByteBuffer byteBuffer) {
        super(i, j, j2, byteBuffer);
        this.f6850a = -1;
        parseBody();
    }

    public C1397c(JPushResponse jPushResponse) {
        this(jPushResponse.getCmd(), jPushResponse.getRid(), jPushResponse.rquestId, jPushResponse.getBody());
    }

    /* renamed from: a */
    public JSONObject m18277a() {
        return this.f6851b;
    }

    /* renamed from: b */
    public JSONArray m18276b() {
        return this.f6852c;
    }

    @Override // cn.jpush.android.local.JPushResponse
    protected void parseBody() {
        try {
            if (this.body == null) {
                Logger.m18387ww("GeoPullResponse", "geo pull response empty");
                return;
            }
            this.f6850a = this.body.getShort();
            if (this.f6850a != 0) {
                Logger.m18387ww("GeoPullResponse", "geo pull response error code :" + this.f6850a);
                return;
            }
            byte[] bArr = new byte[this.body.getShort()];
            this.body.get(bArr);
            String str = new String(bArr, "UTF-8");
            Logger.m18398d("GeoPullResponse", "receive content：" + str);
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                this.f6852c = jSONObject.getJSONArray("geofence");
                jSONObject.remove("geofence");
                this.f6851b = jSONObject;
            }
        } catch (Throwable unused) {
            Logger.m18387ww("GeoPullResponse", "parse geo pull response failed");
        }
    }

    @Override // cn.jpush.android.local.JPushResponse
    public String toString() {
        return "[GeoPullResponse] - limit:" + this.f6851b + " - geoArray:" + this.f6852c + " - " + super.toString();
    }
}

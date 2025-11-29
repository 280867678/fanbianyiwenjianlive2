package b.c.a;

import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.tomatolive.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.util.Date;
import org.json.JSONObject;

/* renamed from: b.c.a.f  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0134f implements AbstractC0146s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RunnableC0135g f221a;

    public C0134f(RunnableC0135g gVar) {
        this.f221a = gVar;
    }

    @Override // b.c.a.AbstractC0146s
    public void a(String str, String str2, int i, String str3, int i2, String str4) {
    }

    @Override // b.c.a.AbstractC0146s
    public void a(String str, byte[] bArr, String str2, int i) {
        RunnableC0135g gVar = this.f221a;
        String str3 = new String(bArr);
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "recvMsgCallback: " + str + ConstantUtils.PLACEHOLDER_STR_ONE + str3);
        try {
            JSONObject jSONObject = new JSONObject(str3).getJSONObject(AopConstants.APP_PROPERTIES_KEY);
            gVar.a(str, jSONObject.getInt("task"), (int) (jSONObject.getDouble("cpu") * 100.0d), new Date().getTime());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // b.c.a.AbstractC0146s
    public void b(String str, String str2, int i, String str3, int i2, String str4) {
    }
}

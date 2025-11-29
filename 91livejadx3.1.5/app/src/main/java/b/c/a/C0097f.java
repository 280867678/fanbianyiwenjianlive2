package b.c.a;

import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.util.Date;
import org.json.JSONObject;

/* renamed from: b.c.a.f  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0097f implements AbstractC0109s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RunnableC0098g f209a;

    public C0097f(RunnableC0098g gVar) {
        this.f209a = gVar;
    }

    @Override // b.c.a.AbstractC0109s
    public void a(String str, String str2, int i, String str3, int i2, String str4) {
    }

    @Override // b.c.a.AbstractC0109s
    public void a(String str, byte[] bArr, String str2, int i) {
        RunnableC0098g gVar = this.f209a;
        String str3 = new String(bArr);
        LogUtil.d(LogUtil.TAG_IPFS_SDK, "recvMsgCallback: " + str + ConstantUtils.PLACEHOLDER_STR_ONE + str3);
        try {
            JSONObject jSONObject = new JSONObject(str3).getJSONObject("data");
            gVar.a(str, jSONObject.getInt("task"), (int) (jSONObject.getDouble("cpu") * 100.0d), new Date().getTime());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // b.c.a.AbstractC0109s
    public void b(String str, String str2, int i, String str3, int i2, String str4) {
    }
}

package p007b.p023c.p024a;

import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.LogUtil;
import java.util.Date;
import org.json.JSONObject;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.f */
public class C0782f implements AbstractC0804s {

    /* renamed from: a */
    public final /* synthetic */ RunnableC0784g f635a;

    public C0782f(RunnableC0784g gVar) {
        this.f635a = gVar;
    }

    @Override // p007b.p023c.p024a.AbstractC0804s
    /* renamed from: a */
    public void mo11528a(String str, String str2, int i, String str3, int i2, String str4) {
    }

    @Override // p007b.p023c.p024a.AbstractC0804s
    /* renamed from: a */
    public void mo11529a(String str, byte[] bArr, String str2, int i) {
        RunnableC0784g gVar = this.f635a;
        String str3 = new String(bArr);
        LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "recvMsgCallback: " + str + ConstantUtils.PLACEHOLDER_STR_ONE + str3);
        try {
            JSONObject jSONObject = new JSONObject(str3).getJSONObject("data");
            gVar.mo11744a(str, jSONObject.getInt("task"), (int) (jSONObject.getDouble("cpu") * 100.0d), new Date().getTime());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p007b.p023c.p024a.AbstractC0804s
    /* renamed from: b */
    public void mo11530b(String str, String str2, int i, String str3, int i2, String str4) {
    }
}

package p007b.p023c.p024a;

import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.P2PUdpUtil;
import com.zzz.ipfssdk.callback.exception.CodeState;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import p007b.p023c.p024a.p025a.C0749a;
import p007b.p023c.p024a.p028d.RunnableC0771l;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.T */
public class C0741T implements AbstractC0804s {

    /* renamed from: a */
    public final /* synthetic */ P2PUdpUtil f430a;

    public C0741T(P2PUdpUtil p2PUdpUtil) {
        this.f430a = p2PUdpUtil;
    }

    @Override // p007b.p023c.p024a.AbstractC0804s
    /* renamed from: a */
    public void mo11528a(String str, String str2, int i, String str3, int i2, String str4) {
    }

    @Override // p007b.p023c.p024a.AbstractC0804s
    /* renamed from: a */
    public void mo11529a(String str, byte[] bArr, String str2, int i) {
        synchronized (this.f430a) {
            if (this.f430a.f2969g == null || this.f430a.f2970h == 0) {
                String str3 = new String(bArr);
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "recvRegisgerRes: " + str3);
                try {
                    JSONObject jSONObject = new JSONObject(str3).getJSONObject("data");
                    String string = jSONObject.getString("pubip");
                    int i2 = jSONObject.getInt("pubport");
                    String string2 = jSONObject.getString("priip");
                    P2PUdpUtil.m3273a().mo53748a(string2, jSONObject.getInt("priport"), string, i2);
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.add(string);
                    arrayList.add(string2);
                    RunnableC0771l.m670a().mo11715a(arrayList);
                } catch (JSONException e) {
                    e.printStackTrace();
                    C0749a.m517a().onException(new CodeState(2000, CodeState.MSGS.MSG_JSON_PARSE_ERROR, e));
                }
            }
        }
    }

    @Override // p007b.p023c.p024a.AbstractC0804s
    /* renamed from: b */
    public void mo11530b(String str, String str2, int i, String str3, int i2, String str4) {
    }
}

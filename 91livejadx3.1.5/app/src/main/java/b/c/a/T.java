package b.c.a;

import b.c.a.a.a;
import b.c.a.d.l;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.P2PUdpUtil;
import com.zzz.ipfssdk.callback.exception.CodeState;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class T implements AbstractC0109s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ P2PUdpUtil f153a;

    public T(P2PUdpUtil p2PUdpUtil) {
        this.f153a = p2PUdpUtil;
    }

    @Override // b.c.a.AbstractC0109s
    public void a(String str, String str2, int i, String str3, int i2, String str4) {
    }

    @Override // b.c.a.AbstractC0109s
    public void a(String str, byte[] bArr, String str2, int i) {
        String str3;
        int i2;
        synchronized (this.f153a) {
            str3 = this.f153a.g;
            if (str3 != null) {
                i2 = this.f153a.h;
                if (i2 != 0) {
                    return;
                }
            }
            String str4 = new String(bArr);
            LogUtil.d(LogUtil.TAG_IPFS_SDK, "recvRegisgerRes: " + str4);
            try {
                JSONObject jSONObject = new JSONObject(str4).getJSONObject("data");
                String string = jSONObject.getString("pubip");
                int i3 = jSONObject.getInt("pubport");
                String string2 = jSONObject.getString("priip");
                P2PUdpUtil.a().a(string2, jSONObject.getInt("priport"), string, i3);
                ArrayList<String> arrayList = new ArrayList<>();
                arrayList.add(string);
                arrayList.add(string2);
                l.a().a(arrayList);
            } catch (JSONException e) {
                e.printStackTrace();
                a.a().onException(new CodeState(2000, CodeState.MSGS.MSG_JSON_PARSE_ERROR, e));
            }
        }
    }

    @Override // b.c.a.AbstractC0109s
    public void b(String str, String str2, int i, String str3, int i2, String str4) {
    }
}

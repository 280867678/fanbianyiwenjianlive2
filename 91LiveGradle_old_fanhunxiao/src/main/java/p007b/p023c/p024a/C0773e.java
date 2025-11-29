package p007b.p023c.p024a;

import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.callback.exception.CodeState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007b.p023c.p024a.p025a.C0749a;

/* access modifiers changed from: package-private */
/* renamed from: b.c.a.e */
public class C0773e implements AbstractC0803r {

    /* renamed from: a */
    public RunnableC0784g f607a = this.f608b;

    /* renamed from: b */
    public final /* synthetic */ RunnableC0784g f608b;

    public C0773e(RunnableC0784g gVar) {
        this.f608b = gVar;
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11545a(int i, Map<String, List<String>> map) {
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11546a(Exception exc) {
        C0749a.m517a().onException(new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_HTTP_REQUEST_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_HTTP_REQUEST_ERR, exc));
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    /* renamed from: a */
    public void mo11547a(byte[] bArr, int i) {
        if (i != 0) {
            try {
                String a = C0748a.m515a(new JSONObject(new String(bArr)).getString("data"), this.f607a.f665h);
                LogUtil.m3267d(LogUtil.TAG_IPFS_SDK, "QueryResource2 resp: " + a);
                JSONObject jSONObject = new JSONObject(a);
                if (jSONObject.getInt("err_code") == 760) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    int i2 = jSONObject2.getInt("status_code");
                    int i3 = CodeState.CODES.CODE_QUERY_RESOURCE_NORMAL;
                    int i4 = 3;
                    if (i2 == 2) {
                        i3 = CodeState.CODES.CODE_QUERY_RESOURCE_P2P_DISABLE;
                    } else if (i2 == 3) {
                        i3 = CodeState.CODES.CODE_QUERY_RESOURCE_NODE_NOT_EXIST;
                    }
                    JSONArray jSONArray = jSONObject2.getJSONArray("cacheNodes");
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    int i5 = 0;
                    while (i5 < jSONArray.length()) {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i5);
                        String string = jSONArray2.getString(0);
                        String string2 = jSONArray2.getString(1);
                        short s = (short) jSONArray2.getInt(2);
                        String string3 = jSONArray2.getString(i4);
                        short s2 = (short) jSONArray2.getInt(4);
                        String string4 = jSONArray2.getString(5);
                        arrayList.add(new C0735M(string, string2, s, string3, s2, string4, jSONArray2.getString(6)));
                        arrayList2.add(string4);
                        i5++;
                        i4 = 3;
                    }
                    this.f607a.mo11737a(new C0772da(i3, arrayList, arrayList2));
                }
            } catch (JSONException e) {
                e.printStackTrace();
                C0749a.m517a().onException(new CodeState(3000, CodeState.MSGS.MSG_JSON_PARSE_ERROR, e));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // p007b.p023c.p024a.AbstractC0803r
    public void end(int i) {
    }
}

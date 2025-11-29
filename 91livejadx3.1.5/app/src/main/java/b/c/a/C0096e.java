package b.c.a;

import b.c.a.a.a;
import com.zzz.ipfssdk.LogUtil;
import com.zzz.ipfssdk.callback.exception.CodeState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: b.c.a.e  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0096e implements r {

    /* renamed from: a  reason: collision with root package name */
    public RunnableC0098g f200a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RunnableC0098g f201b;

    public C0096e(RunnableC0098g gVar) {
        this.f201b = gVar;
        this.f200a = this.f201b;
    }

    @Override // b.c.a.r
    public void a(int i, Map<String, List<String>> map) {
    }

    @Override // b.c.a.r
    public void a(Exception exc) {
        a.a().onException(new CodeState(CodeState.CODES.CODE_QUERY_RESOURCE_HTTP_REQUEST_ERR, CodeState.MSGS.MSG_QUERY_RESOURCE_HTTP_REQUEST_ERR, exc));
    }

    @Override // b.c.a.r
    public void a(byte[] bArr, int i) {
        byte[] bArr2;
        if (i != 0) {
            try {
                String string = new JSONObject(new String(bArr)).getString("data");
                bArr2 = this.f200a.h;
                String a2 = C0092a.a(string, bArr2);
                StringBuilder sb = new StringBuilder();
                sb.append("QueryResource2 resp: ");
                sb.append(a2);
                LogUtil.d(LogUtil.TAG_IPFS_SDK, sb.toString());
                JSONObject jSONObject = new JSONObject(a2);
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
                        String string2 = jSONArray2.getString(0);
                        String string3 = jSONArray2.getString(1);
                        short s = (short) jSONArray2.getInt(2);
                        String string4 = jSONArray2.getString(i4);
                        short s2 = (short) jSONArray2.getInt(4);
                        String string5 = jSONArray2.getString(5);
                        arrayList.add(new M(string2, string3, s, string4, s2, string5, jSONArray2.getString(6)));
                        arrayList2.add(string5);
                        i5++;
                        i4 = 3;
                    }
                    this.f200a.a(new da(i3, arrayList, arrayList2));
                }
            } catch (JSONException e) {
                e.printStackTrace();
                a.a().onException(new CodeState(3000, CodeState.MSGS.MSG_JSON_PARSE_ERROR, e));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // b.c.a.r
    public void end(int i) {
    }
}

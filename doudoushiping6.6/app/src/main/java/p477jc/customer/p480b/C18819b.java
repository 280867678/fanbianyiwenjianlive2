package p477jc.customer.p480b;

import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.one.cucumber.constants.C8911g;
import com.tencent.p387mm.opensdk.constants.ConstantsAPI;
import com.tomatolive.library.utils.LogConstants;
import com.umeng.commonsdk.internal.C15987c;
import java.util.HashMap;
import okhttp3.AbstractC19999e;

/* renamed from: jc.customer.b.b */
/* loaded from: classes.dex */
public class C18819b extends JCCoreHttpInterface implements AbstractC18818a {

    /* renamed from: a */
    public AbstractC19999e f59536a = null;

    /* renamed from: a */
    public void m14679a(RequestCallback requestCallback) {
        AbstractC19999e a = getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.PUT, "/application/api/work/contact/service", (HashMap<String, Object>) null, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), "1.6.0"));
        this.f59536a = a;
        a.mo8430a(requestCallback);
    }

    /* renamed from: a */
    public void m14678a(String str, float f, String str2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put("appUserId", JCCoreInterface.getInstance().getJcCoreUserData().getAppUserId());
        hashMap.put(ConstantsAPI.Token.WX_TOKEN_PLATFORMID_KEY, Integer.valueOf(JCCoreInterface.getInstance().getPlatformId()));
        hashMap.put("userClass", Integer.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getLevel()));
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put(C8911g.f28996F, JCCoreInterface.getInstance().getJcCoreUserData().getName());
        hashMap.put("userNickName", JCCoreInterface.getInstance().getJcCoreUserData().getNickname());
        hashMap.put("id", str);
        hashMap.put("star", Float.valueOf(f));
        hashMap.put("evaluation", str2);
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.PUT, "/application/api/work/update", hashMap)).mo8430a(requestCallback);
    }

    /* renamed from: a */
    public void m14677a(String str, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        JCCoreHttpInterface.RequestType requestType = JCCoreHttpInterface.RequestType.GET;
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(requestType, "/application/api/work/get/" + str, hashMap)).mo8430a(requestCallback);
    }

    /* renamed from: a */
    public void m14676a(String str, String str2, String str3, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put("userTinodeIdEncode", str2);
        hashMap.put("cstServiceTinodeIdEncode", str3);
        hashMap.put("id", str);
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.PUT, "/application/api/work/order/cancel", hashMap, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), C15987c.f49620d)).mo8430a(requestCallback);
    }

    /* renamed from: b */
    public void m14675b(String str, String str2, String str3, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put("userTinodeIdEncode", str2);
        hashMap.put("cstServiceTinodeIdEncode", str3);
        hashMap.put("id", str);
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.PUT, "/application/api/work/order/timeout", hashMap, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), C15987c.f49620d)).mo8430a(requestCallback);
    }
}

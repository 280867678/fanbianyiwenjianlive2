package p477jc.chat.p478a;

import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import okhttp3.AbstractC19999e;

/* renamed from: jc.chat.a.b */
/* loaded from: classes.dex */
public class C18767b extends JCCoreHttpInterface implements AbstractC18766a {
    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public AbstractC19999e mo14690a(String str, RequestCallback requestCallback) {
        JCCoreHttpInterface.RequestType requestType = JCCoreHttpInterface.RequestType.GET;
        AbstractC19999e a = getClient().mo7596a(JCCoreHttpInterface.getRequestBody(requestType, "/application/api/appUser/search/" + str, null));
        a.mo8430a(requestCallback);
        return a;
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14701a(int i, int i2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("page", Integer.valueOf(i));
        hashMap.put("size", Integer.valueOf(i2));
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/friendRequest/list", hashMap)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14700a(long j, int i, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("groupsId", Long.valueOf(j));
        if (i != 0) {
            hashMap.put("membership", Integer.valueOf(i));
        }
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/groupMember/list", hashMap)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14699a(long j, long j2, long j3, int i, int i2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("id", Long.valueOf(j));
        hashMap.put("applicantId", Long.valueOf(j2));
        hashMap.put("groupsId", Long.valueOf(j3));
        hashMap.put("status", Integer.valueOf(i));
        hashMap.put("type", Integer.valueOf(i2));
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/friendRequest/update", hashMap)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14698a(long j, long j2, RequestCallback requestCallback) {
        JCCoreHttpInterface.RequestType requestType = JCCoreHttpInterface.RequestType.POST;
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(requestType, "/application/api/groupMember/delete/" + j + "/" + j2, null)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14697a(long j, RequestCallback requestCallback) {
        JCCoreHttpInterface.RequestType requestType = JCCoreHttpInterface.RequestType.GET;
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(requestType, "/application/api/appuser/get/" + j, null)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14696a(long j, String str, long j2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", 2);
        hashMap.put("groupsId", Long.valueOf(j));
        hashMap.put("groupsName", str);
        hashMap.put("respondentId", Long.valueOf(j2));
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/friendRequest/add", hashMap)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14695a(long j, String str, String str2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("type", 1);
        hashMap.put("respondentId", Long.valueOf(j));
        hashMap.put("respondentName", str);
        hashMap.put("otherTinodeIdEncode", str2);
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/friendRequest/add", hashMap)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14694a(long j, Long[] lArr, int i, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("groupsId", Long.valueOf(j));
        hashMap.put("list", lArr);
        hashMap.put("membership", Integer.valueOf(i));
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/groupMember/update", hashMap)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14693a(long j, Long[] lArr, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("groupsId", Long.valueOf(j));
        hashMap.put("members", lArr);
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/groupMember/add", hashMap)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14692a(RequestCallback requestCallback) {
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/groups/list", new HashMap())).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14691a(String str, int i, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51310e, str);
        hashMap.put("targetId", Integer.valueOf(i));
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/complaint", hashMap)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14689a(String str, String str2, long[] jArr, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("logo", str);
        hashMap.put("name", str2);
        hashMap.put("members", jArr);
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/group/add", hashMap)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: a */
    public void mo14688a(HashMap<String, Object> hashMap, RequestCallback requestCallback) {
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/appuser/update", hashMap)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: b */
    public void mo14687b(long j, RequestCallback requestCallback) {
        JCCoreHttpInterface.RequestType requestType = JCCoreHttpInterface.RequestType.DELETE;
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(requestType, "/application/api/friend/delete/" + j, null)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: b */
    public void mo14686b(long j, String str, String str2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("id", Long.valueOf(j));
        if (!JCCoreHttpInterface.isNull(str)) {
            hashMap.put("logo", str);
        }
        if (!JCCoreHttpInterface.isNull(str2)) {
            hashMap.put("name", str2);
        }
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.PUT, "/application/api/group/update", hashMap)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: b */
    public void mo14685b(RequestCallback requestCallback) {
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.GET, "/application/api/sensitive/list", null)).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: b */
    public void mo14684b(String str, RequestCallback requestCallback) {
        JCCoreHttpInterface.RequestType requestType = JCCoreHttpInterface.RequestType.GET;
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(requestType, "/application/api/group/getByTopic/" + str, null)).mo8430a(requestCallback);
    }

    /* renamed from: c */
    public void m14683c(long j, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("id", Long.valueOf(j));
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/friendRequest/markRead", hashMap)).mo8430a(requestCallback);
    }

    /* renamed from: c */
    public void m14682c(RequestCallback requestCallback) {
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/friend/list", new HashMap())).mo8430a(requestCallback);
    }

    @Override // p477jc.chat.p478a.AbstractC18766a
    /* renamed from: c */
    public void mo14681c(String str, RequestCallback requestCallback) {
        JCCoreHttpInterface.RequestType requestType = JCCoreHttpInterface.RequestType.GET;
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(requestType, "/application/api/appuser/tinode/" + str, null)).mo8430a(requestCallback);
    }

    /* renamed from: d */
    public void m14680d(RequestCallback requestCallback) {
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.GET, "/application/api/friendRequest/unread", null)).mo8430a(requestCallback);
    }
}

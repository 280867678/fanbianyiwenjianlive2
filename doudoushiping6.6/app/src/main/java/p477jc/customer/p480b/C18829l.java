package p477jc.customer.p480b;

import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.p041db.TopicDb;
import java.util.HashMap;

/* renamed from: jc.customer.b.l */
/* loaded from: classes.dex */
public class C18829l extends JCCoreHttpInterface implements AbstractC18828k {
    /* renamed from: a */
    public void m14668a(int i, int i2, int i3, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
        hashMap.put("page", Integer.valueOf(i));
        hashMap.put("size", Integer.valueOf(i2));
        hashMap.put("type", Integer.valueOf(i3));
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/work/list", hashMap, false, false, true)).mo8430a(requestCallback);
    }
}

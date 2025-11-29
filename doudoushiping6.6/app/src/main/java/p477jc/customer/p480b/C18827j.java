package p477jc.customer.p480b;

import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.util.HashMap;

/* renamed from: jc.customer.b.j */
/* loaded from: classes.dex */
public class C18827j extends JCCoreHttpInterface implements AbstractC18826i {
    /* renamed from: a */
    public void m14670a(String str, int i, String str2, int i2, int i3, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(TransferTable.f7663g, str);
        hashMap.put("id", str2);
        hashMap.put("page", Integer.valueOf(i2));
        hashMap.put("size", Integer.valueOf(i3));
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/problem/related", hashMap)).mo8430a(requestCallback);
    }

    /* renamed from: a */
    public void m14669a(String str, RequestCallback requestCallback) {
        JCCoreHttpInterface.RequestType requestType = JCCoreHttpInterface.RequestType.GET;
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(requestType, "/application/api/problem/get/" + str, null)).mo8430a(requestCallback);
    }
}

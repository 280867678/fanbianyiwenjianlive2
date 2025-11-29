package p477jc.customer.p480b;

import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import com.toad.jccustomer.JCCustomerInterface;
import com.tomatolive.library.utils.LogConstants;
import java.util.HashMap;

/* renamed from: jc.customer.b.f */
/* loaded from: classes.dex */
public class C18823f extends JCCoreHttpInterface implements AbstractC18822e {
    /* renamed from: a */
    public void m14672a(String str, String str2, String str3, String str4, String str5, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("problemType", str);
        hashMap.put("problemCategory", str2);
        hashMap.put("problemTitle", str3);
        hashMap.put("problemRemark", str4);
        hashMap.put("system", "2");
        if (!JCCoreHttpInterface.isNull(str5)) {
            hashMap.put("problemImageUrl", str5);
        }
        if (!JCCoreHttpInterface.isNull(JCCustomerInterface.getInstance().getAppCode())) {
            hashMap.put("appCode", JCCustomerInterface.getInstance().getAppCode());
        }
        if (!JCCoreHttpInterface.isNull(JCCustomerInterface.getInstance().getAppVersion())) {
            hashMap.put(LogConstants.APP_VERSION, JCCustomerInterface.getInstance().getAppVersion());
        }
        if (!JCCoreHttpInterface.isNull(JCCustomerInterface.getInstance().getSourceCodeValue())) {
            hashMap.put("sourceCodeValue", JCCustomerInterface.getInstance().getSourceCodeValue());
        }
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/work/insert", hashMap)).mo8430a(requestCallback);
    }
}

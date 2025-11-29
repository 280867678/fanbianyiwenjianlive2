package p477jc.customer.p480b;

import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import com.toad.jccustomer.JCCustomerInterface;
import java.util.HashMap;
import okhttp3.AbstractC19999e;

/* renamed from: jc.customer.b.h */
/* loaded from: classes.dex */
public class C18825h extends JCCoreHttpInterface implements AbstractC18824g {

    /* renamed from: a */
    public AbstractC19999e f59537a;

    /* renamed from: a */
    public void m14671a(RequestCallback requestCallback) {
        AbstractC19999e eVar = this.f59537a;
        if (eVar != null) {
            eVar.mo8428c();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("system", "2");
        String sourceCodeValue = JCCustomerInterface.getInstance().getSourceCodeValue();
        if (JCCoreHttpInterface.isNull(sourceCodeValue)) {
            sourceCodeValue = "";
        }
        hashMap.put("sourceCodeValue", sourceCodeValue);
        AbstractC19999e a = getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/work/add", hashMap, JCCoreInterface.getInstance().getJcCoreUserData().getToken(), "1.6.0"));
        this.f59537a = a;
        a.mo8430a(requestCallback);
    }
}

package p477jc.customer.p480b;

import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.tencent.p387mm.opensdk.constants.ConstantsAPI;
import com.tomatolive.library.utils.LogConstants;
import java.util.HashMap;

/* renamed from: jc.customer.b.d */
/* loaded from: classes.dex */
public class C18821d extends JCCoreHttpInterface implements AbstractC18820c {
    /* renamed from: a */
    public void m14674a(int i, int i2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put("page", Integer.valueOf(i));
        hashMap.put("size", Integer.valueOf(i2));
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/problem/types", hashMap)).mo8430a(requestCallback);
    }

    /* renamed from: a */
    public void m14673a(String str, String str2, int i, int i2, RequestCallback requestCallback) {
        HashMap hashMap = new HashMap();
        hashMap.put(LogConstants.APP_ID, Integer.valueOf(JCCoreInterface.getInstance().getJcAppConfigData().getAppId()));
        hashMap.put(ConstantsAPI.Token.WX_TOKEN_PLATFORMID_KEY, Integer.valueOf(JCCoreInterface.getInstance().getPlatformId()));
        hashMap.put(TransferTable.f7663g, str);
        hashMap.put("page", Integer.valueOf(i));
        hashMap.put("size", Integer.valueOf(i2));
        if (!JCCoreHttpInterface.isNull(str2)) {
            hashMap.put("problemType", str2);
        }
        getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/problem/list", hashMap)).mo8430a(requestCallback);
    }
}

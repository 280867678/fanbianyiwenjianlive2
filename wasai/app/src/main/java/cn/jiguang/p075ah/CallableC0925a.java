package cn.jiguang.p075ah;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.supp.MittIdSupplierv2;
import com.bun.miitmdid.core.MdidSdkHelper;
import com.bun.supplier.IdSupplier;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONObject;

/* renamed from: cn.jiguang.ah.a */
/* loaded from: classes.dex */
public class CallableC0925a implements Callable<String> {

    /* renamed from: a */
    public final LinkedBlockingQueue<String> f5233a = new LinkedBlockingQueue<>(1);

    /* renamed from: b */
    private Context f5234b;

    public CallableC0925a(Context context) {
        this.f5234b = context;
    }

    /* renamed from: a */
    public String call() {
        try {
            int InitSdk = MdidSdkHelper.InitSdk(this.f5234b, false, new MittIdSupplierv2(this));
            return (InitSdk == 0 || InitSdk == 1008614) ? this.f5233a.take() : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public void m20834a(boolean z, IdSupplier idSupplier) {
        try {
            try {
                if (idSupplier == null) {
                    this.f5233a.put("");
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                String oaid = idSupplier.getOAID();
                String vaid = idSupplier.getVAID();
                String aaid = idSupplier.getAAID();
                if (!TextUtils.isEmpty(oaid)) {
                    jSONObject.put("oaid", oaid);
                }
                if (!TextUtils.isEmpty(vaid)) {
                    jSONObject.put("vaid", vaid);
                }
                if (!TextUtils.isEmpty(aaid)) {
                    jSONObject.put("aaid", aaid);
                }
                this.f5233a.put(jSONObject.toString());
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            this.f5233a.put("");
        }
    }
}

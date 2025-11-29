package cn.jiguang.p074ag;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.supp.MittIdSupplier;
import com.bun.miitmdid.core.MdidSdkHelper;
import com.bun.miitmdid.supplier.IdSupplier;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONObject;

/* renamed from: cn.jiguang.ag.a */
/* loaded from: classes.dex */
public class CallableC0924a implements Callable<String> {

    /* renamed from: a */
    public final LinkedBlockingQueue<String> f5231a = new LinkedBlockingQueue<>(1);

    /* renamed from: b */
    private Context f5232b;

    public CallableC0924a(Context context) {
        this.f5232b = context;
    }

    /* renamed from: a */
    public String call() {
        try {
            int InitSdk = MdidSdkHelper.InitSdk(this.f5232b, false, new MittIdSupplier(this));
            return (InitSdk == 0 || InitSdk == 1008614) ? this.f5231a.take() : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    public void m20836a(boolean z, IdSupplier idSupplier) {
        try {
            try {
                if (idSupplier == null) {
                    this.f5231a.put("");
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
                this.f5231a.put(jSONObject.toString());
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            this.f5231a.put("");
        }
    }
}

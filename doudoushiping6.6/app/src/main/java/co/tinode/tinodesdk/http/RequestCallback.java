package co.tinode.tinodesdk.http;

import android.os.Looper;
import android.util.Log;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import okhttp3.AbstractC19999e;
import okhttp3.AbstractC20001f;
import okhttp3.C19977ad;

/* loaded from: classes3.dex */
public abstract class RequestCallback implements AbstractC20001f {
    private static final String TAG = "co.tinode.tinodesdk.http.RequestCallback";

    public void onFailure(int i, String str) {
    }

    public abstract void onSuccess(ResponseBean responseBean);

    @Override // okhttp3.AbstractC20001f
    public void onFailure(AbstractC19999e eVar, IOException iOException) {
        iOException.printStackTrace();
        new Thread(new Runnable() { // from class: co.tinode.tinodesdk.http.RequestCallback.1
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                RequestCallback.this.onFailure(0, "操作失败，网络或服务器异常", null);
                Looper.loop();
            }
        }).start();
    }

    @Override // okhttp3.AbstractC20001f
    public void onResponse(AbstractC19999e eVar, final C19977ad adVar) throws IOException {
        new Thread(new Runnable() { // from class: co.tinode.tinodesdk.http.RequestCallback.2
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                if (adVar.m8536c() == 200) {
                    try {
                        ResponseBean parseObject = JCCoreHttpInterface.parseObject(adVar.m8531h().m8496g());
                        if (parseObject.getResultCode() == 200) {
                            RequestCallback.this.onSuccess(parseObject);
                        } else {
                            RequestCallback.this.onFailure(parseObject.getResultCode(), parseObject.getResultMsg(), parseObject);
                            RequestCallback.this.onFailure(parseObject.getResultCode(), parseObject.getResultMsg());
                            if (!(100402 == parseObject.getResultCode() || 100408 == parseObject.getResultCode())) {
                                if (100501 == parseObject.getResultCode()) {
                                    JCCoreApplication.showJcBanDialog();
                                }
                            }
                            JCCoreInterface.getInstance().forceOut();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        RequestCallback.this.onFailure(adVar.m8536c(), "操作失败，数据解析异常", null);
                    }
                } else {
                    String str = RequestCallback.TAG;
                    Log.e(str, adVar.m8536c() + C16737c.f52603s + adVar.m8534e());
                    RequestCallback.this.onFailure(adVar.m8536c(), "操作失败，网络或服务器异常", null);
                }
                Looper.loop();
            }
        }).start();
    }

    public void onFailure(int i, String str, ResponseBean responseBean) {
        Log.i(TAG, "未实现");
    }
}

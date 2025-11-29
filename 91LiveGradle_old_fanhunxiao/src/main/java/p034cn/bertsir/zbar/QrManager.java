package p034cn.bertsir.zbar;

import android.app.Activity;
import android.content.Intent;
import android.widget.Toast;
import com.gen.p060mh.webapp_extensions.rxpermission.RxPermissions;
import p034cn.bertsir.zbar.QrConfig;
import p034cn.bertsir.zbar.p035Qr.ScanResult;
import p114io.reactivex.functions.Consumer;

/* renamed from: cn.bertsir.zbar.QrManager */
public class QrManager {
    private static QrManager instance;
    private QrConfig options;
    public OnScanResultCallback resultCallback;

    /* renamed from: cn.bertsir.zbar.QrManager$OnScanResultCallback */
    public interface OnScanResultCallback {
        void onFailure(Exception exc);

        void onScanSuccess(ScanResult scanResult);
    }

    public static synchronized QrManager getInstance() {
        QrManager qrManager;
        synchronized (QrManager.class) {
            if (instance == null) {
                instance = new QrManager();
            }
            qrManager = instance;
        }
        return qrManager;
    }

    public OnScanResultCallback getResultCallback() {
        return this.resultCallback;
    }

    public QrManager init(QrConfig qrConfig) {
        this.options = qrConfig;
        return this;
    }

    public void startScan(final Activity activity, OnScanResultCallback onScanResultCallback) {
        if (this.options == null) {
            this.options = new QrConfig.Builder().create();
        }
        new RxPermissions(activity).request("android.permission.CAMERA", "android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new Consumer<Boolean>() {
            /* class p034cn.bertsir.zbar.QrManager.C08271 */

            public void accept(Boolean bool) throws Exception {
                if (bool.booleanValue()) {
                    Intent intent = new Intent(activity, QRActivity.class);
                    intent.putExtra(QrConfig.EXTRA_THIS_CONFIG, QrManager.this.options);
                    activity.startActivity(intent);
                    return;
                }
                Toast.makeText(activity, "摄像头权限被拒绝！", 0).show();
                QrManager.getInstance().getResultCallback().onFailure(new Exception("camera storage permissionsDenied"));
            }
        });
        this.resultCallback = onScanResultCallback;
    }
}

package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.util.Log;
import cn.bertsir.zbar.Qr.ScanResult;
import cn.bertsir.zbar.QrManager;
import cn.bertsir.zbar.QrManager.OnScanResultCallback;
import io.reactivex.functions.Consumer;

class ScanCodeImpl$1$1 implements Consumer<Boolean> {
    final /* synthetic */ ScanCodeImpl$1 this$1;

    ScanCodeImpl$1$1(ScanCodeImpl$1 scanCodeImpl$1) {
        this.this$1 = scanCodeImpl$1;
    }

    public void accept(Boolean bool) throws Exception {
        if (bool.booleanValue() != null) {
            Log.e(this.this$1.this$0.TAG, "允许了权限");
            bool = this.this$1;
            QrManager.getInstance().init(bool.this$0.configQr(bool.val$paramsBean)).startScan(this.this$1.val$webViewFragment.getActivity(), new OnScanResultCallback() {
                public void onScanSuccess(ScanResult scanResult) {
                    ScanCodeImpl$1 scanCodeImpl$1 = ScanCodeImpl$1$1.this.this$1;
                    scanCodeImpl$1.this$0.scanSuccess(scanResult, scanCodeImpl$1.val$pluginCallback);
                }

                public void onFailure(Exception exception) {
                    exception.printStackTrace();
                    exception = ScanCodeImpl$1$1.this.this$1;
                    exception.this$0.responseFailure(exception.val$pluginCallback);
                }
            });
            return;
        }
        Log.e(this.this$1.this$0.TAG, "未授权权限，部分功能不能使用");
        bool = this.this$1;
        bool.this$0.responseFailure(bool.val$pluginCallback);
    }
}

package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.annotation.SuppressLint;
import android.util.Base64;
import android.util.Log;
import com.gen.p060mh.webapp_extensions.R$raw;
import com.gen.p060mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.gen.p060mh.webapps.utils.Logger;
import com.p076mh.webappStart.android_plugin_impl.beans.ScanCodeParamsBean;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p076mh.webappStart.util.MainHandler;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p034cn.bertsir.zbar.QrConfig;
import p034cn.bertsir.zbar.QrManager;
import p034cn.bertsir.zbar.format_control.BarcodeFormat;
import p034cn.bertsir.zbar.format_control.BarcodeType;
import p034cn.bertsir.zbar.p035Qr.ScanResult;
import p114io.reactivex.functions.Consumer;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl */
public class ScanCodeImpl extends BasePluginImpl<ScanCodeParamsBean> {
    private final int REQUEST_CODE_SCAN = 100;
    private final Map map = new HashMap();

    @SuppressLint({"CheckResult"})
    public void action(final IWebFragmentController iWebFragmentController, final ScanCodeParamsBean scanCodeParamsBean, final Plugin.PluginCallback pluginCallback) {
        MainHandler.getInstance().post(new Runnable() {
            /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl.RunnableC22721 */

            public void run() {
                new RxPermissions(iWebFragmentController.getActivity()).request("android.permission.CAMERA").subscribe(new Consumer<Boolean>() {
                    /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl.RunnableC22721.C22731 */

                    public void accept(Boolean bool) throws Exception {
                        if (bool.booleanValue()) {
                            Log.e(((BasePluginImpl) ScanCodeImpl.this).TAG, "允许了权限");
                            RunnableC22721 r3 = RunnableC22721.this;
                            QrManager.getInstance().init(ScanCodeImpl.this.configQr(scanCodeParamsBean)).startScan(iWebFragmentController.getActivity(), new QrManager.OnScanResultCallback() {
                                /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl.RunnableC22721.C22731.C22741 */

                                @Override // p034cn.bertsir.zbar.QrManager.OnScanResultCallback
                                public void onScanSuccess(ScanResult scanResult) {
                                    RunnableC22721 r0 = RunnableC22721.this;
                                    ScanCodeImpl.this.scanSuccess(scanResult, pluginCallback);
                                }

                                @Override // p034cn.bertsir.zbar.QrManager.OnScanResultCallback
                                public void onFailure(Exception exc) {
                                    exc.printStackTrace();
                                    RunnableC22721 r2 = RunnableC22721.this;
                                    ScanCodeImpl.this.responseFailure(pluginCallback);
                                }
                            });
                            return;
                        }
                        Log.e(((BasePluginImpl) ScanCodeImpl.this).TAG, "未授权权限，部分功能不能使用");
                        RunnableC22721 r32 = RunnableC22721.this;
                        ScanCodeImpl.this.responseFailure(pluginCallback);
                    }
                });
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private QrConfig configQr(ScanCodeParamsBean scanCodeParamsBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(BarcodeFormat.I25);
        return new QrConfig.Builder().setDesText("(识别二维码)").setShowDes(false).setShowLight(true).setShowTitle(true).setShowAlbum(!scanCodeParamsBean.isOnlyFromCamera()).setCornerColor(-1).setLineColor(-1).setLineSpeed(3000).setScanType(BarcodeType.ALL).setScanViewType(1).setCustomBarcodeFormatList(arrayList).setPlaySound(true).setNeedCrop(false).setDingPath(R$raw.qrcode).setIsOnlyCenter(true).setTitleText("扫描二维码").setTitleBackgroudColor(-1).setTitleTextColor(-16777216).setShowZoom(false).setAutoZoom(false).setFingerZoom(false).setScreenOrientation(1).setDoubleEngine(false).setOpenAlbumText("选择要识别的图片").setLooperScan(false).setLooperWaitTime(5000).create();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void scanSuccess(ScanResult scanResult, Plugin.PluginCallback pluginCallback) {
        String str = this.TAG;
        Logger.m1712i(str, "onScanSuccess: " + scanResult);
        try {
            this.map.clear();
            this.map.put("result", scanResult.getResult());
            this.map.put("scanType", scanResult.getScanType());
            this.map.put("charSet", EncryptUtil.CHARSET);
            this.map.put("path", "TODO");
            this.map.put("rawData", Base64.encodeToString(scanResult.getResult().getBytes(EncryptUtil.CHARSET), 0));
            this.map.put("success", true);
            this.map.put("complete", true);
            responseSuccess(pluginCallback, this.map);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            responseFailure(pluginCallback);
        }
    }
}

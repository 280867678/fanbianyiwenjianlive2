package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.util.Base64;
import android.util.Log;
import cn.bertsir.zbar.Qr.ScanResult;
import cn.bertsir.zbar.QrConfig;
import cn.bertsir.zbar.QrManager;
import cn.bertsir.zbar.format_control.BarcodeFormat;
import cn.bertsir.zbar.format_control.BarcodeType;
import com.RNFetchBlob.RNFetchBlobConst;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.beans.ScanCodeParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.MainHandler;
import com.slzhibo.library.http.utils.EncryptUtil;
import io.reactivex.functions.Consumer;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ScanCodeImpl extends BasePluginImpl<ScanCodeParamsBean> {
    private final int REQUEST_CODE_SCAN = 100;
    private final Map map = new HashMap();

    public void action(final IWebFragmentController iWebFragmentController, final ScanCodeParamsBean scanCodeParamsBean, final Plugin.PluginCallback pluginCallback) {
        MainHandler.getInstance().post(new Runnable() {
            /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl.AnonymousClass1 */

            public void run() {
                new RxPermissions(iWebFragmentController.getActivity()).request("android.permission.CAMERA").subscribe(new Consumer<Boolean>() {
                    /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl.AnonymousClass1.AnonymousClass1 */

                    public void accept(Boolean bool) throws Exception {
                        if (bool.booleanValue()) {
                            Log.e(ScanCodeImpl.this.TAG, "允许了权限");
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(BarcodeFormat.I25);
                            QrManager.getInstance().init(new QrConfig.Builder().setDesText("(识别二维码)").setShowDes(false).setShowLight(true).setShowTitle(true).setShowAlbum(!scanCodeParamsBean.isOnlyFromCamera()).setCornerColor(-1).setLineColor(-1).setLineSpeed(3000).setScanType(BarcodeType.ALL).setScanViewType(1).setCustomBarcodeFormatList(arrayList).setPlaySound(true).setNeedCrop(false).setDingPath(R.raw.qrcode).setIsOnlyCenter(true).setTitleText("扫描二维码").setTitleBackgroudColor(-1).setTitleTextColor(-16777216).setShowZoom(false).setAutoZoom(false).setFingerZoom(false).setScreenOrientation(1).setDoubleEngine(false).setOpenAlbumText("选择要识别的图片").setLooperScan(false).setLooperWaitTime(5000).create()).startScan(iWebFragmentController.getActivity(), new QrManager.OnScanResultCallback() {
                                /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl.AnonymousClass1.AnonymousClass1.AnonymousClass1 */

                                @Override // cn.bertsir.zbar.QrManager.OnScanResultCallback
                                public void onScanSuccess(ScanResult scanResult) {
                                    String str = ScanCodeImpl.this.TAG;
                                    Logger.i(str, "onScanSuccess: " + scanResult);
                                    try {
                                        ScanCodeImpl.this.map.clear();
                                        ScanCodeImpl.this.map.put("result", scanResult.getResult());
                                        ScanCodeImpl.this.map.put("scanType", scanResult.getScanType());
                                        ScanCodeImpl.this.map.put("charSet", EncryptUtil.CHARSET);
                                        ScanCodeImpl.this.map.put(RNFetchBlobConst.RNFB_RESPONSE_PATH, "TODO");
                                        ScanCodeImpl.this.map.put("rawData", Base64.encodeToString(scanResult.getResult().getBytes(EncryptUtil.CHARSET), 0));
                                        ScanCodeImpl.this.map.put("success", true);
                                        ScanCodeImpl.this.map.put("complete", true);
                                        ScanCodeImpl.this.responseSuccess(pluginCallback, ScanCodeImpl.this.map);
                                    } catch (UnsupportedEncodingException e) {
                                        e.printStackTrace();
                                        ScanCodeImpl.this.responseFailure(pluginCallback);
                                    }
                                }

                                @Override // cn.bertsir.zbar.QrManager.OnScanResultCallback
                                public void onFailure(Exception exc) {
                                    ScanCodeImpl.this.responseFailure(pluginCallback);
                                }
                            });
                            return;
                        }
                        Log.e(ScanCodeImpl.this.TAG, "未授权权限，部分功能不能使用");
                        ScanCodeImpl.this.responseFailure(pluginCallback);
                    }
                });
            }
        });
    }
}

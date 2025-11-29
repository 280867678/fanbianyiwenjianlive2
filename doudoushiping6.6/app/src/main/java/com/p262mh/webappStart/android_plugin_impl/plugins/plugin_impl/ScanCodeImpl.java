package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.util.Base64;
import android.util.Log;
import cn.bertsir.zbar.QrConfig;
import cn.bertsir.zbar.QrManager;
import cn.bertsir.zbar.format_control.BarcodeFormat;
import cn.bertsir.zbar.format_control.BarcodeType;
import cn.bertsir.zbar.p038Qr.ScanResult;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.beans.ScanCodeParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.umeng.socialize.net.dplus.C16398a;
import io.reactivex.p468c.AbstractC17773g;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl */
/* loaded from: classes4.dex */
public class ScanCodeImpl extends BasePluginImpl<ScanCodeParamsBean> {
    private final int REQUEST_CODE_SCAN = 100;
    private final Map map = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl$1 */
    /* loaded from: classes4.dex */
    public class RunnableC81811 implements Runnable {
        final /* synthetic */ ScanCodeParamsBean val$paramsBean;
        final /* synthetic */ Plugin.AbstractC5681b val$pluginCallback;
        final /* synthetic */ IWebFragmentController val$webViewFragment;

        RunnableC81811(IWebFragmentController iWebFragmentController, ScanCodeParamsBean scanCodeParamsBean, Plugin.AbstractC5681b bVar) {
            this.val$webViewFragment = iWebFragmentController;
            this.val$paramsBean = scanCodeParamsBean;
            this.val$pluginCallback = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            new RxPermissions(this.val$webViewFragment.getActivity()).request("android.permission.CAMERA").m15126j(new AbstractC17773g<Boolean>() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl.1.1
                public void accept(Boolean bool) throws Exception {
                    if (bool.booleanValue()) {
                        Log.e(ScanCodeImpl.this.TAG, "允许了权限");
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(BarcodeFormat.I25);
                        QrManager.getInstance().init(new QrConfig.Builder().setDesText("(识别二维码)").setShowDes(false).setShowLight(true).setShowTitle(true).setShowAlbum(!RunnableC81811.this.val$paramsBean.isOnlyFromCamera()).setCornerColor(-1).setLineColor(-1).setLineSpeed(3000).setScanType(BarcodeType.ALL).setScanViewType(1).setCustomBarcodeFormatList(arrayList).setPlaySound(true).setNeedCrop(false).setDingPath(C5201R.raw.qrcode).setIsOnlyCenter(true).setTitleText("扫描二维码").setTitleBackgroudColor(-1).setTitleTextColor(-16777216).setShowZoom(false).setAutoZoom(false).setFingerZoom(false).setScreenOrientation(1).setDoubleEngine(false).setOpenAlbumText("选择要识别的图片").setLooperScan(false).setLooperWaitTime(5000).create()).startScan(RunnableC81811.this.val$webViewFragment.getActivity(), new QrManager.OnScanResultCallback() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl.1.1.1
                            @Override // cn.bertsir.zbar.QrManager.OnScanResultCallback
                            public void onScanSuccess(ScanResult scanResult) {
                                String str = ScanCodeImpl.this.TAG;
                                Logger.m51440i(str, "onScanSuccess: " + scanResult);
                                try {
                                    ScanCodeImpl.this.map.clear();
                                    ScanCodeImpl.this.map.put("result", scanResult.getResult());
                                    ScanCodeImpl.this.map.put("scanType", scanResult.getScanType());
                                    ScanCodeImpl.this.map.put("charSet", "utf-8");
                                    ScanCodeImpl.this.map.put("path", "TODO");
                                    ScanCodeImpl.this.map.put("rawData", Base64.encodeToString(scanResult.getResult().getBytes("utf-8"), 0));
                                    ScanCodeImpl.this.map.put(C16398a.f51290X, true);
                                    ScanCodeImpl.this.map.put("complete", true);
                                    ScanCodeImpl.this.responseSuccess(RunnableC81811.this.val$pluginCallback, ScanCodeImpl.this.map);
                                } catch (UnsupportedEncodingException e) {
                                    e.printStackTrace();
                                    ScanCodeImpl.this.responseFailure(RunnableC81811.this.val$pluginCallback);
                                }
                            }

                            @Override // cn.bertsir.zbar.QrManager.OnScanResultCallback
                            public void onFailure(Exception exc) {
                                ScanCodeImpl.this.responseFailure(RunnableC81811.this.val$pluginCallback);
                            }
                        });
                        return;
                    }
                    Log.e(ScanCodeImpl.this.TAG, "未授权权限，部分功能不能使用");
                    ScanCodeImpl.this.responseFailure(RunnableC81811.this.val$pluginCallback);
                }
            });
        }
    }

    public void action(IWebFragmentController iWebFragmentController, ScanCodeParamsBean scanCodeParamsBean, Plugin.AbstractC5681b bVar) {
        HandlerC8254i.m43332a().post(new RunnableC81811(iWebFragmentController, scanCodeParamsBean, bVar));
    }
}

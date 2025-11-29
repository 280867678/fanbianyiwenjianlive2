package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.annotation.SuppressLint;
import android.util.Base64;
import cn.bertsir.zbar.Qr.ScanResult;
import cn.bertsir.zbar.QrConfig;
import cn.bertsir.zbar.QrConfig.Builder;
import cn.bertsir.zbar.format_control.BarcodeFormat;
import cn.bertsir.zbar.format_control.BarcodeType;
import com.alipay.sdk.util.l;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.beans.ScanCodeParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.MainHandler;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScanCodeImpl extends BasePluginImpl<ScanCodeParamsBean> {
    private final int REQUEST_CODE_SCAN = 100;
    private final Map map = new HashMap();

    @SuppressLint({"CheckResult"})
    public void action(IWebFragmentController iWebFragmentController, ScanCodeParamsBean scanCodeParamsBean, PluginCallback pluginCallback) {
        MainHandler.getInstance().post(new ScanCodeImpl$1(this, iWebFragmentController, scanCodeParamsBean, pluginCallback));
    }

    private QrConfig configQr(ScanCodeParamsBean scanCodeParamsBean) {
        List arrayList = new ArrayList();
        arrayList.add(BarcodeFormat.I25);
        return new Builder().setDesText("(识别二维码)").setShowDes(false).setShowLight(true).setShowTitle(true).setShowAlbum(scanCodeParamsBean.isOnlyFromCamera() ^ 1).setCornerColor(-1).setLineColor(-1).setLineSpeed(3000).setScanType(BarcodeType.ALL).setScanViewType(1).setCustomBarcodeFormatList(arrayList).setPlaySound(true).setNeedCrop(false).setDingPath(R.raw.qrcode).setIsOnlyCenter(true).setTitleText("扫描二维码").setTitleBackgroudColor(-1).setTitleTextColor(-16777216).setShowZoom(false).setAutoZoom(false).setFingerZoom(false).setScreenOrientation(1).setDoubleEngine(false).setOpenAlbumText("选择要识别的图片").setLooperScan(false).setLooperWaitTime(5000).create();
    }

    private void scanSuccess(ScanResult scanResult, PluginCallback pluginCallback) {
        String str = EncryptUtil.CHARSET;
        String str2 = this.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onScanSuccess: ");
        stringBuilder.append(scanResult);
        Logger.i(str2, stringBuilder.toString());
        try {
            this.map.clear();
            this.map.put(l.c, scanResult.getResult());
            this.map.put("scanType", scanResult.getScanType());
            this.map.put("charSet", str);
            this.map.put("path", "TODO");
            this.map.put("rawData", Base64.encodeToString(scanResult.getResult().getBytes(str), 0));
            this.map.put("success", Boolean.valueOf(true));
            this.map.put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
            responseSuccess(pluginCallback, this.map);
        } catch (ScanResult scanResult2) {
            scanResult2.printStackTrace();
            responseFailure(pluginCallback);
        }
    }
}

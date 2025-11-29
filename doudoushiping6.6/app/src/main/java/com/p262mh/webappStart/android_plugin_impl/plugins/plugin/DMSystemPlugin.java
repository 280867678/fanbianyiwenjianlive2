package com.p262mh.webappStart.android_plugin_impl.plugins.plugin;

import com.gen.p172mh.webapps.Plugin;
import com.p262mh.webappStart.android_plugin_impl.beans.ChooseVideoParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.ClipboardDataParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.DownloadFileParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.DownloadTaskParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.KeepScreenOnParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.MakePhoneCallParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.ScanCodeParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.ScreenBrightnessParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.ShowLoadingParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.StartDeviceAccelerometerParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.StartDeviceMotionListeningParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.ToastParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.VibrateParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetBatteryForLowVersionImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetClipboardDataImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetScreenBrightnessImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.MakePhoneCallImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.OnMemoryWarningImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetClipboardDataImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetKeepScreenOnImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetScreenBrightnessImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.UserCaptureScreenImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.VibrateImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer.DeviceAccelerometerListeningImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer.DeviceAccelerometerSwitchImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass.DeviceCompassListeningImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass.DeviceCompassSwitchImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion.DeviceMotionListeningImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion.DeviceMotionSwitchImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadFileRequestImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTaskActionImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.network.GetNetworkTypeImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.network.NetworkStatusChangeImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.p264ui.LoadingImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.p264ui.ToastImpl;
import com.p262mh.webappStart.util.C8248g;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin.DMSystemPlugin */
/* loaded from: classes4.dex */
public class DMSystemPlugin extends BasePlugin {
    public DMSystemPlugin() {
        super("system.tools");
    }

    private void getBattery(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(GetBatteryForLowVersionImpl.class).action(getWebViewFragment(), str, bVar);
    }

    private void getClipboard(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(GetClipboardDataImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) ClipboardDataParamsBean.class), bVar);
    }

    private void setClipboard(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(SetClipboardDataImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) ClipboardDataParamsBean.class), bVar);
    }

    private void getNetwork(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(GetNetworkTypeImpl.class).action(getWebViewFragment(), str, bVar);
    }

    private void keepScreenOn(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(SetKeepScreenOnImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) KeepScreenOnParamsBean.class), bVar);
    }

    private void phoneCall(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(MakePhoneCallImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) MakePhoneCallParamsBean.class), bVar);
    }

    private void setBright(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(SetScreenBrightnessImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) ScreenBrightnessParamsBean.class), bVar);
    }

    private void vibrate(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(VibrateImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) VibrateParamsBean.class), bVar);
    }

    private void getBright(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(GetScreenBrightnessImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) ScreenBrightnessParamsBean.class), bVar);
    }

    private void scanCode(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(ScanCodeImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) ScanCodeParamsBean.class), bVar);
    }

    private void startDevice(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceMotionSwitchImpl.class, true).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) StartDeviceMotionListeningParamsBean.class), bVar);
    }

    private void stopDevice(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceMotionSwitchImpl.class, false).action(getWebViewFragment(), null, bVar);
    }

    private void onDevice(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceMotionListeningImpl.class, true).action(getWebViewFragment(), str, bVar);
    }

    private void offDevice(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceMotionListeningImpl.class, false).action(getWebViewFragment(), str, bVar);
    }

    private void onCapture(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(UserCaptureScreenImpl.class, true).action(getWebViewFragment(), str, bVar);
    }

    private void offCapture(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(UserCaptureScreenImpl.class, false).action(getWebViewFragment(), str, bVar);
    }

    private void onNetworkChange(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(NetworkStatusChangeImpl.class, true).action(getWebViewFragment(), str, bVar);
    }

    private void offNetworkChange(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(NetworkStatusChangeImpl.class, false).action(getWebViewFragment(), str, bVar);
    }

    private void chooseVideo(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(ChooseVideoImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) ChooseVideoParamsBean.class), bVar);
    }

    private void showLoading(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(LoadingImpl.class, true).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) ShowLoadingParamsBean.class), bVar);
    }

    private void hideLoading(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(LoadingImpl.class, false).action(getWebViewFragment(), null, bVar);
    }

    private void showToast1(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(ToastImpl.class, true).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) ToastParamsBean.class), bVar);
    }

    private void hideToast1(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(ToastImpl.class, false).action(getWebViewFragment(), null, bVar);
    }

    private void memoryWarning(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(OnMemoryWarningImpl.class).action(getWebViewFragment(), null, bVar);
    }

    private void startCompass(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceCompassSwitchImpl.class, true).action(getWebViewFragment(), null, bVar);
    }

    private void stopCompass(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceCompassSwitchImpl.class, false).action(getWebViewFragment(), null, bVar);
    }

    private void onCompass(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceCompassListeningImpl.class, true).action(getWebViewFragment(), null, bVar);
    }

    private void offCompass(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceCompassListeningImpl.class, false).action(getWebViewFragment(), null, bVar);
    }

    private void startAccelerometer(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceAccelerometerSwitchImpl.class, true).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) StartDeviceAccelerometerParamsBean.class), bVar);
    }

    private void stopAccelerometer(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceAccelerometerSwitchImpl.class, false).action(getWebViewFragment(), null, bVar);
    }

    private void onAccelerometer(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceAccelerometerListeningImpl.class, true).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) StartDeviceAccelerometerParamsBean.class), bVar);
    }

    private void offAccelerometer(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePairSharePluginImpl(DeviceAccelerometerListeningImpl.class, false).action(getWebViewFragment(), null, bVar);
    }

    private void downloadFile(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(DownloadFileRequestImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) DownloadFileParamsBean.class), bVar);
    }

    private void abort(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(DownloadTaskActionImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) DownloadTaskParamsBean.class), bVar);
    }

    private void onHeadersReceived(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(DownloadTaskActionImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) DownloadTaskParamsBean.class), bVar);
    }

    private void offHeadersReceived(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(DownloadTaskActionImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) DownloadTaskParamsBean.class), bVar);
    }

    private void onProgressUpdate(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(DownloadTaskActionImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) DownloadTaskParamsBean.class), bVar);
    }

    private void offProgressUpdate(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(DownloadTaskActionImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) DownloadTaskParamsBean.class), bVar);
    }
}

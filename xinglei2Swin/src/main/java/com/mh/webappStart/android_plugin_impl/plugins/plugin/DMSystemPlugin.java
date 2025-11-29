package com.mh.webappStart.android_plugin_impl.plugins.plugin;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.mh.webappStart.android_plugin_impl.beans.ChooseVideoParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.ClipboardDataParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.DownloadFileParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.DownloadTaskParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.KeepScreenOnParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.MakePhoneCallParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.ScanCodeParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.ScreenBrightnessParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.ShowLoadingParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.StartDeviceAccelerometerParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.StartDeviceMotionListeningParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.ToastParamsBean;
import com.mh.webappStart.android_plugin_impl.beans.VibrateParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ChooseVideoImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetBatteryForLowVersionImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetClipboardDataImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetScreenBrightnessImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.MakePhoneCallImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.OnMemoryWarningImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ScanCodeImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetClipboardDataImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetKeepScreenOnImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetScreenBrightnessImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.UserCaptureScreenImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.VibrateImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer.DeviceAccelerometerListeningImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer.DeviceAccelerometerSwitchImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass.DeviceCompassListeningImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass.DeviceCompassSwitchImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion.DeviceMotionListeningImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion.DeviceMotionSwitchImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadFileRequestImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTaskActionImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.network.GetNetworkTypeImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.network.NetworkStatusChangeImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.LoadingImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ToastImpl;
import com.mh.webappStart.util.GsonUtil;

public class DMSystemPlugin extends BasePlugin {
    public DMSystemPlugin() {
        super("system.tools");
    }

    private void getBattery(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(GetBatteryForLowVersionImpl.class).action(getWebViewFragment(), str, pluginCallback);
    }

    private void getClipboard(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(GetClipboardDataImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, ClipboardDataParamsBean.class), pluginCallback);
    }

    private void setClipboard(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(SetClipboardDataImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, ClipboardDataParamsBean.class), pluginCallback);
    }

    private void getNetwork(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(GetNetworkTypeImpl.class).action(getWebViewFragment(), str, pluginCallback);
    }

    private void keepScreenOn(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(SetKeepScreenOnImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, KeepScreenOnParamsBean.class), pluginCallback);
    }

    private void phoneCall(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(MakePhoneCallImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, MakePhoneCallParamsBean.class), pluginCallback);
    }

    private void setBright(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(SetScreenBrightnessImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, ScreenBrightnessParamsBean.class), pluginCallback);
    }

    private void vibrate(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(VibrateImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, VibrateParamsBean.class), pluginCallback);
    }

    private void getBright(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(GetScreenBrightnessImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, ScreenBrightnessParamsBean.class), pluginCallback);
    }

    private void scanCode(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(ScanCodeImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, ScanCodeParamsBean.class), pluginCallback);
    }

    private void startDevice(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceMotionSwitchImpl.class, true).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, StartDeviceMotionListeningParamsBean.class), pluginCallback);
    }

    private void stopDevice(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceMotionSwitchImpl.class, false).action(getWebViewFragment(), null, pluginCallback);
    }

    private void onDevice(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceMotionListeningImpl.class, true).action(getWebViewFragment(), str, pluginCallback);
    }

    private void offDevice(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceMotionListeningImpl.class, false).action(getWebViewFragment(), str, pluginCallback);
    }

    private void onCapture(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(UserCaptureScreenImpl.class, true).action(getWebViewFragment(), str, pluginCallback);
    }

    private void offCapture(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(UserCaptureScreenImpl.class, false).action(getWebViewFragment(), str, pluginCallback);
    }

    private void onNetworkChange(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(NetworkStatusChangeImpl.class, true).action(getWebViewFragment(), str, pluginCallback);
    }

    private void offNetworkChange(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(NetworkStatusChangeImpl.class, false).action(getWebViewFragment(), str, pluginCallback);
    }

    private void chooseVideo(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(ChooseVideoImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, ChooseVideoParamsBean.class), pluginCallback);
    }

    private void showLoading(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(LoadingImpl.class, true).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, ShowLoadingParamsBean.class), pluginCallback);
    }

    private void hideLoading(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(LoadingImpl.class, false).action(getWebViewFragment(), null, pluginCallback);
    }

    private void showToast1(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(ToastImpl.class, true).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, ToastParamsBean.class), pluginCallback);
    }

    private void hideToast1(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(ToastImpl.class, false).action(getWebViewFragment(), null, pluginCallback);
    }

    private void memoryWarning(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(OnMemoryWarningImpl.class).action(getWebViewFragment(), null, pluginCallback);
    }

    private void startCompass(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceCompassSwitchImpl.class, true).action(getWebViewFragment(), null, pluginCallback);
    }

    private void stopCompass(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceCompassSwitchImpl.class, false).action(getWebViewFragment(), null, pluginCallback);
    }

    private void onCompass(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceCompassListeningImpl.class, true).action(getWebViewFragment(), null, pluginCallback);
    }

    private void offCompass(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceCompassListeningImpl.class, false).action(getWebViewFragment(), null, pluginCallback);
    }

    private void startAccelerometer(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceAccelerometerSwitchImpl.class, true).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, StartDeviceAccelerometerParamsBean.class), pluginCallback);
    }

    private void stopAccelerometer(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceAccelerometerSwitchImpl.class, false).action(getWebViewFragment(), null, pluginCallback);
    }

    private void onAccelerometer(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceAccelerometerListeningImpl.class, true).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, StartDeviceAccelerometerParamsBean.class), pluginCallback);
    }

    private void offAccelerometer(String str, PluginCallback pluginCallback) throws Exception {
        getBasePairSharePluginImpl(DeviceAccelerometerListeningImpl.class, false).action(getWebViewFragment(), null, pluginCallback);
    }

    private void downloadFile(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(DownloadFileRequestImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, DownloadFileParamsBean.class), pluginCallback);
    }

    private void abort(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(DownloadTaskActionImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, DownloadTaskParamsBean.class), pluginCallback);
    }

    private void onHeadersReceived(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(DownloadTaskActionImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, DownloadTaskParamsBean.class), pluginCallback);
    }

    private void offHeadersReceived(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(DownloadTaskActionImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, DownloadTaskParamsBean.class), pluginCallback);
    }

    private void onProgressUpdate(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(DownloadTaskActionImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, DownloadTaskParamsBean.class), pluginCallback);
    }

    private void offProgressUpdate(String str, PluginCallback pluginCallback) throws Exception {
        getBasePluginImpl(DownloadTaskActionImpl.class).action(getWebViewFragment(), GsonUtil.getInstance().fromJson(str, DownloadTaskParamsBean.class), pluginCallback);
    }
}

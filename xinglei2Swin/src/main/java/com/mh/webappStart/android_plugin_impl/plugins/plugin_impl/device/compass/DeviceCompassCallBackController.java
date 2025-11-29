package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.compass;

class DeviceCompassCallBackController {
    private static final DeviceCompassCallBackController ourInstance = new DeviceCompassCallBackController();
    private boolean isOn = false;

    static DeviceCompassCallBackController getInstance() {
        return ourInstance;
    }

    private DeviceCompassCallBackController() {
    }

    public boolean isOn() {
        return this.isOn;
    }

    public void setOn(boolean z) {
        this.isOn = z;
    }
}

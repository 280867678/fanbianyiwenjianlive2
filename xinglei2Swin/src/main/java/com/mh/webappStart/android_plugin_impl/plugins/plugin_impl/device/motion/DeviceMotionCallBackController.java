package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.motion;

class DeviceMotionCallBackController {
    private static final DeviceMotionCallBackController ourInstance = new DeviceMotionCallBackController();
    private boolean isOn = false;

    static DeviceMotionCallBackController getInstance() {
        return ourInstance;
    }

    private DeviceMotionCallBackController() {
    }

    public boolean isOn() {
        return this.isOn;
    }

    public void setOn(boolean z) {
        this.isOn = z;
    }
}

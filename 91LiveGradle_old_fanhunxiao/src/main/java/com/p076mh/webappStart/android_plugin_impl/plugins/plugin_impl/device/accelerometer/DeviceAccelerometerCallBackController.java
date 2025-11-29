package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.accelerometer.DeviceAccelerometerCallBackController */
class DeviceAccelerometerCallBackController {
    private static final DeviceAccelerometerCallBackController ourInstance = new DeviceAccelerometerCallBackController();
    private boolean isOn = false;

    static DeviceAccelerometerCallBackController getInstance() {
        return ourInstance;
    }

    private DeviceAccelerometerCallBackController() {
    }

    public boolean isOn() {
        return this.isOn;
    }

    public void setOn(boolean z) {
        this.isOn = z;
    }
}

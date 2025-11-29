package com.mh.webappStart.android_plugin_impl.beans;

public enum CameraType {
    CAMERA_TYPE_FRONT("front"),
    CAMERA_TYPE_BACK("back");
    
    private String desc;

    private CameraType(String str) {
        this.desc = str;
    }

    public String toString() {
        return this.desc;
    }
}

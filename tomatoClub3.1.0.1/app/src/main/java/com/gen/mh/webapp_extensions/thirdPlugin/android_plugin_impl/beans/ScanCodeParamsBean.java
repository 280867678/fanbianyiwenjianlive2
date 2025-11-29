package com.gen.mh.webapp_extensions.thirdPlugin.android_plugin_impl.beans;

import java.util.List;

/* loaded from: classes.dex */
public class ScanCodeParamsBean {
    private boolean onlyFromCamera = false;
    private List<String> scanType;

    public List<String> getScanType() {
        return this.scanType;
    }

    public boolean isOnlyFromCamera() {
        return this.onlyFromCamera;
    }

    public void setOnlyFromCamera(boolean z) {
        this.onlyFromCamera = z;
    }

    public void setScanType(List<String> list) {
        this.scanType = list;
    }

    public String toString() {
        return "ScanCodeParamsBean{onlyFromCamera=" + this.onlyFromCamera + ", scanType=" + this.scanType + '}';
    }
}

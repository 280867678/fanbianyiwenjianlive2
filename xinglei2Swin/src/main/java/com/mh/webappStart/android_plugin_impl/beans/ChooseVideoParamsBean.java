package com.mh.webappStart.android_plugin_impl.beans;

import com.mh.webappStart.android_plugin_impl.beans.base.BasePluginParamsBean;
import java.util.List;

public class ChooseVideoParamsBean extends BasePluginParamsBean {
    private String camera = "back";
    private boolean compressed = true;
    private int maxDuration = 60;
    private List<String> sourceType;

    public List<String> getSourceType() {
        return this.sourceType;
    }

    public void setSourceType(List<String> list) {
        this.sourceType = list;
    }

    public boolean isCompressed() {
        return this.compressed;
    }

    public void setCompressed(boolean z) {
        this.compressed = z;
    }

    public int getMaxDuration() {
        return this.maxDuration;
    }

    public void setMaxDuration(int i) {
        this.maxDuration = i;
    }

    public String getCamera() {
        return this.camera;
    }

    public void setCamera(String str) {
        this.camera = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ChooseVideoParamsBean{sourceType=");
        stringBuilder.append(this.sourceType);
        stringBuilder.append(", compressed=");
        stringBuilder.append(this.compressed);
        stringBuilder.append(", maxDuration=");
        stringBuilder.append(this.maxDuration);
        stringBuilder.append(", camera='");
        stringBuilder.append(this.camera);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

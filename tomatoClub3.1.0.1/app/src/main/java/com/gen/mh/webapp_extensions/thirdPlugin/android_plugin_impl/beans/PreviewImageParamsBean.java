package com.gen.mh.webapp_extensions.thirdPlugin.android_plugin_impl.beans;

import java.util.List;

/* loaded from: classes.dex */
public class PreviewImageParamsBean extends BasePluginParamsBean {
    private String current;
    private List<String> urls;

    public String getCurrent() {
        return this.current;
    }

    public List<String> getUrls() {
        return this.urls;
    }

    public void setCurrent(String str) {
        this.current = str;
    }

    public void setUrls(List<String> list) {
        this.urls = list;
    }

    public String toString() {
        return "PreviewImageParamsBean{urls=" + this.urls + ", current='" + this.current + "'}";
    }
}

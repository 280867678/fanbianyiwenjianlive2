package com.mh.webappStart.android_plugin_impl.beans;

import com.mh.webappStart.android_plugin_impl.beans.base.BasePluginParamsBean;
import java.util.Map;

public class DownloadFileParamsBean extends BasePluginParamsBean {
    private String downloadID = null;
    private String filePath = null;
    private Map<String, String> header = null;
    private String url;

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public Map<String, String> getHeader() {
        return this.header;
    }

    public void setHeader(Map<String, String> map) {
        this.header = map;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String str) {
        this.filePath = str;
    }

    public String getDownloadID() {
        return this.downloadID;
    }

    public void setDownloadID(String str) {
        this.downloadID = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DownloadFileParamsBean{url='");
        stringBuilder.append(this.url);
        stringBuilder.append('\'');
        stringBuilder.append(", header=");
        stringBuilder.append(this.header);
        stringBuilder.append(", filePath='");
        stringBuilder.append(this.filePath);
        stringBuilder.append('\'');
        stringBuilder.append(", downloadID='");
        stringBuilder.append(this.downloadID);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

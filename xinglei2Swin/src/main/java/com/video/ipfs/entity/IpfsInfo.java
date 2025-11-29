package com.video.ipfs.entity;

import android.text.TextUtils;

public class IpfsInfo {
    private boolean hasIpfs;
    private String hostUrl;
    private String ipfsVideoUrl;
    private String originVideoUrl;
    private String videoId;
    private String videoLabel;

    public String getOriginVideoUrl() {
        return this.originVideoUrl;
    }

    public void setOriginVideoUrl(String str) {
        this.originVideoUrl = str;
    }

    public String getIpfsVideoUrl() {
        return this.ipfsVideoUrl;
    }

    public void setIpfsVideoUrl(String str) {
        this.ipfsVideoUrl = str;
    }

    public String getHostUrl() {
        return this.hostUrl;
    }

    public void setHostUrl(String str) {
        this.hostUrl = str;
    }

    public boolean isHasIpfs() {
        return this.hasIpfs;
    }

    public void setHasIpfs(boolean z) {
        this.hasIpfs = z;
    }

    public String getVideoLabel() {
        return this.videoLabel;
    }

    public void setVideoLabel(String str) {
        this.videoLabel = str;
    }

    public String getM3U8Url() {
        if (!this.hasIpfs) {
            return this.originVideoUrl;
        }
        if (TextUtils.isEmpty(this.ipfsVideoUrl)) {
            return this.originVideoUrl;
        }
        return this.ipfsVideoUrl;
    }

    public String getIPFSTsUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = "/";
        String rootUrl;
        StringBuilder stringBuilder;
        if (TextUtils.isEmpty(this.hostUrl)) {
            rootUrl = getRootUrl(this.originVideoUrl);
            stringBuilder = new StringBuilder();
            stringBuilder.append(rootUrl);
            stringBuilder.append(str2);
            stringBuilder.append(str);
            return stringBuilder.toString();
        } else if (this.hasIpfs) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(this.hostUrl);
            stringBuilder2.append(str2);
            stringBuilder2.append(str);
            return stringBuilder2.toString();
        } else {
            rootUrl = getRootUrl(this.originVideoUrl);
            stringBuilder = new StringBuilder();
            stringBuilder.append(rootUrl);
            stringBuilder.append(str2);
            stringBuilder.append(str);
            return stringBuilder.toString();
        }
    }

    public String getIPFSTsFullUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (TextUtils.isEmpty(this.hostUrl) || !this.hasIpfs) {
            return str;
        }
        str = generateFileName(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.hostUrl);
        stringBuilder.append("/");
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    public String generateFileName(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        int lastIndexOf3 = str.lastIndexOf(63);
        String str2 = "";
        if (lastIndexOf3 != -1) {
            if (lastIndexOf != -1 && lastIndexOf > lastIndexOf2) {
                str2 = str.substring(lastIndexOf2 + 1, lastIndexOf3);
            }
            return str2;
        }
        if (lastIndexOf != -1 && lastIndexOf > lastIndexOf2 && (lastIndexOf + 2) + 8 > str.length()) {
            str2 = str.substring(lastIndexOf2 + 1, str.length());
        }
        return str2;
    }

    private String getRootUrl(String str) {
        return str.substring(0, str.lastIndexOf(47));
    }

    public String getVideoId() {
        return this.videoId;
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }
}

package com.video.ipfs.entity;

import android.text.TextUtils;

/* loaded from: classes13.dex */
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
        return TextUtils.isEmpty(this.ipfsVideoUrl) ? this.originVideoUrl : this.ipfsVideoUrl;
    }

    public String getIPFSTsUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (TextUtils.isEmpty(this.hostUrl)) {
            String rootUrl = getRootUrl(this.originVideoUrl);
            return rootUrl + "/" + str;
        } else if (!this.hasIpfs) {
            String rootUrl2 = getRootUrl(this.originVideoUrl);
            return rootUrl2 + "/" + str;
        } else {
            return this.hostUrl + "/" + str;
        }
    }

    public String getIPFSTsFullUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (TextUtils.isEmpty(this.hostUrl) || !this.hasIpfs) {
            return str;
        }
        String generateFileName = generateFileName(str);
        return this.hostUrl + "/" + generateFileName;
    }

    public String generateFileName(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        int lastIndexOf3 = str.lastIndexOf(63);
        return lastIndexOf3 != -1 ? (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2) ? "" : str.substring(lastIndexOf2 + 1, lastIndexOf3) : (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 8 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, str.length());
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

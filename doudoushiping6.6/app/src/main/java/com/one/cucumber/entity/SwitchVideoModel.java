package com.one.cucumber.entity;

import android.text.TextUtils;
import com.one.cucumber.video.model.VideoClarity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class SwitchVideoModel {
    private static final String AUTO_TEXT = "自动";
    @Deprecated
    private int clarityIndex;
    private final boolean isAuto;
    private String size;
    private String urlHost;
    private String urlPath;
    private final VideoClarity videoClarity;

    public SwitchVideoModel(boolean z, VideoClarity videoClarity, String str, String str2) {
        this.isAuto = z;
        this.videoClarity = videoClarity;
        this.urlHost = str;
        this.urlPath = str2;
    }

    public SwitchVideoModel(VideoClarity videoClarity, String str, String str2) {
        this.isAuto = false;
        this.videoClarity = videoClarity;
        this.urlHost = str;
        this.urlPath = str2;
    }

    public int getType() {
        return this.videoClarity.getType();
    }

    public String getName() {
        return this.isAuto ? AUTO_TEXT : this.videoClarity.getName();
    }

    public String getClarityName() {
        return this.videoClarity.getClarity();
    }

    public VideoClarity getVideoClarity() {
        return this.videoClarity;
    }

    public boolean isAuto() {
        return this.isAuto;
    }

    public String getNameAndClarity() {
        if (isAuto()) {
            return AUTO_TEXT;
        }
        return this.videoClarity.getName() + "(" + this.videoClarity.getClarity() + ")";
    }

    public String getSize() {
        return this.size;
    }

    public void setSize(String str) {
        this.size = str;
    }

    public String getUrlHost() {
        return this.urlHost;
    }

    public void setUrlHost(String str) {
        this.urlHost = str;
    }

    public String getUrlPath() {
        return this.urlPath;
    }

    public void setUrlPath(String str) {
        this.urlPath = str;
    }

    public int getClarityIndex() {
        return this.clarityIndex;
    }

    public void setClarityIndex(int i) {
        this.clarityIndex = i;
    }

    public String toString() {
        return "SwitchVideoModel{videoClarity=" + this.videoClarity + ", size='" + this.size + "', urlHost='" + this.urlHost + "', urlPath='" + this.urlPath + "', clarityIndex=" + this.clarityIndex + '}';
    }

    public static ArrayList<SwitchVideoModel> getSwitchVideoModelList(AddressBean addressBean, String str) {
        ArrayList<SwitchVideoModel> arrayList = new ArrayList<>();
        if (addressBean != null) {
            String _$240p = addressBean.get_$240P();
            if (!TextUtils.isEmpty(_$240p)) {
                arrayList.add(new SwitchVideoModel(VideoClarity.TYPE_240P, str, _$240p));
            }
            String _$360p = addressBean.get_$360P();
            if (!TextUtils.isEmpty(_$360p)) {
                arrayList.add(new SwitchVideoModel(VideoClarity.TYPE_360P, str, _$360p));
            }
            String _$480p = addressBean.get_$480P();
            if (!TextUtils.isEmpty(_$480p)) {
                arrayList.add(new SwitchVideoModel(VideoClarity.TYPE_480P, str, _$480p));
            }
            String _$720p = addressBean.get_$720P();
            if (!TextUtils.isEmpty(_$720p)) {
                arrayList.add(new SwitchVideoModel(VideoClarity.TYPE_720P, str, _$720p));
            }
            String _$1080p = addressBean.get_$1080P();
            if (!TextUtils.isEmpty(_$1080p)) {
                arrayList.add(new SwitchVideoModel(VideoClarity.TYPE_1080P, str, _$1080p));
            }
        }
        return arrayList;
    }
}

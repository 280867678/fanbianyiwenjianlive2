package com.seven.movie.commonservice.ad.bean;

import com.google.gson.annotations.Expose;
import java.util.List;

public class PBootADs {
    public static final int AD_TARGET_COLUMN = 3;
    public static final int AD_TARGET_COMMUNITY_DETAIL = 22;
    public static final int AD_TARGET_COMMUNITY_TAG = 21;
    public static final int AD_TARGET_GAME = 20;
    public static final int AD_TARGET_GAME_ACTIVITY = 25;
    public static final int AD_TARGET_IN_BROWER = 2;
    public static final int AD_TARGET_LITTLE_GAME = 100;
    public static final int AD_TARGET_MODLE = 6;
    public static final int AD_TARGET_MOVIE = 4;
    public static final int AD_TARGET_OUTER_BROWER = 1;
    public static final int AD_TARGET_SMALL_WEB = 5;
    public static final int AD_THIRD_GAME = 10;
    public static final int AD_TYPE_AV = 2;
    public static final int AD_TYPE_FIND = 21;
    public static final int AD_TYPE_GAME_PROMOTION = 15;
    public static final int AD_TYPE_MY_PAGE = 11;
    public static final int AD_TYPE_SPLASH = 1;
    public static final int AD_TYPE_SVIDEO = 3;
    public static final int AD_TYPE_SVIDEO_CLICK = 31;
    public static final int AD_TYPE_VIDEO_AV_FLOW = 9;
    public static final int AD_TYPE_VIDEO_BANNER = 7;
    public static final int AD_TYPE_VIDEO_DETAIL = 4;
    public static final int AD_TYPE_VIDEO_HOME_FLOW = 10;
    public static final int AD_TYPE_VIDEO_INCLUDE = 6;
    public static final int AD_TYPE_VIDEO_PLAY = 5;
    public static final int AD_TYPE_VIDEO_TOP = 8;
    public static final String AD_USER_TYPE_PROMOTION = "2";
    public static final String AD_USER_TYPE_REGISTER = "1";
    public static final String AD_USER_TYPE_TOURIST = "0";
    public static final String AD_USER_TYPE_VIP = "3";
    public static final int ENTER_SOURCE_TYPE_NORMAL = 1;
    public static final int ENTER_SOURCE_TYPE_VIDEO = 2;
    public static final int SOURCE_TYPE_BRAND = 1;
    public static final int SOURCE_TYPE_OPERATION = 2;
    private String androidUrl;
    private AppletBean applet;
    private String content;
    @Expose
    private int enterSourceType = 1;
    private String icon;
    private int id;
    private boolean isFromVideo = false;
    private String jumpButtonName;
    private List<String> linkUrlList;
    private boolean noRecord;
    private int orderNum;
    private int paramsSwitch = 1;
    private long shelfTime;
    private String showRule;
    private int sourceType;
    private int targetType;
    private String targetValue;
    private String thumbnailUrl;
    private String title;
    private int type;
    private String upName;
    private String upPhoto;
    private String videoAddress;
    private String videoCover;

    public String getJumpButtonName() {
        return this.jumpButtonName;
    }

    public void setJumpButtonName(String str) {
        this.jumpButtonName = str;
    }

    public String getUpName() {
        return this.upName;
    }

    public void setUpName(String str) {
        this.upName = str;
    }

    public String getUpPhoto() {
        return this.upPhoto;
    }

    public void setUpPhoto(String str) {
        this.upPhoto = str;
    }

    public String getVideoAddress() {
        return this.videoAddress;
    }

    public void setVideoAddress(String str) {
        this.videoAddress = str;
    }

    public String getVideoCover() {
        return this.videoCover;
    }

    public void setVideoCover(String str) {
        this.videoCover = str;
    }

    public AppletBean getApplet() {
        return this.applet;
    }

    public void setApplet(AppletBean appletBean) {
        this.applet = appletBean;
    }

    public boolean isFromVideo() {
        return this.isFromVideo;
    }

    public void setFromVideo(boolean z) {
        this.isFromVideo = z;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getShowRule() {
        return this.showRule;
    }

    public void setShowRule(String str) {
        this.showRule = str;
    }

    public List<String> getLinkUrlList() {
        return this.linkUrlList;
    }

    public void setLinkUrlList(List<String> list) {
        this.linkUrlList = list;
    }

    public int getTargetType() {
        return this.targetType;
    }

    public void setTargetType(int i) {
        this.targetType = i;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getTargetValue() {
        return this.targetValue;
    }

    public void setTargetValue(String str) {
        this.targetValue = str;
    }

    public boolean isNoRecord() {
        return this.noRecord;
    }

    public void setNoRecord(boolean z) {
        this.noRecord = z;
    }

    public int getOrderNum() {
        return this.orderNum;
    }

    public void setOrderNum(int i) {
        this.orderNum = i;
    }

    public long getShelfTime() {
        return this.shelfTime;
    }

    public void setShelfTime(long j) {
        this.shelfTime = j;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public void setSourceType(int i) {
        this.sourceType = i;
    }

    public String getAndroidUrl() {
        return this.androidUrl;
    }

    public void setAndroidUrl(String str) {
        this.androidUrl = str;
    }

    public int getParamsSwitch() {
        return this.paramsSwitch;
    }

    public void setParamsSwitch(int i) {
        this.paramsSwitch = i;
    }

    public boolean isSwitchParam() {
        return this.paramsSwitch == 1;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getEnterSourceType() {
        return this.enterSourceType;
    }

    public void setEnterSourceType(int i) {
        this.enterSourceType = i;
    }

    public void currentPageIsVideo() {
        this.enterSourceType = 2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PBootADs{id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", noRecord=");
        stringBuilder.append(this.noRecord);
        stringBuilder.append(", linkUrlList=");
        stringBuilder.append(this.linkUrlList);
        stringBuilder.append(", targetType=");
        stringBuilder.append(this.targetType);
        stringBuilder.append(", thumbnailUrl='");
        stringBuilder.append(this.thumbnailUrl);
        stringBuilder.append('\'');
        stringBuilder.append(", title='");
        stringBuilder.append(this.title);
        stringBuilder.append('\'');
        stringBuilder.append(", type=");
        stringBuilder.append(this.type);
        stringBuilder.append(", targetValue='");
        stringBuilder.append(this.targetValue);
        stringBuilder.append('\'');
        stringBuilder.append(", isFromVideo=");
        stringBuilder.append(this.isFromVideo);
        stringBuilder.append(", orderNum=");
        stringBuilder.append(this.orderNum);
        stringBuilder.append(", shelfTime=");
        stringBuilder.append(this.shelfTime);
        stringBuilder.append(", showRule='");
        stringBuilder.append(this.showRule);
        stringBuilder.append('\'');
        stringBuilder.append(", sourceType=");
        stringBuilder.append(this.sourceType);
        stringBuilder.append(", androidUrl='");
        stringBuilder.append(this.androidUrl);
        stringBuilder.append('\'');
        stringBuilder.append(", paramsSwitch=");
        stringBuilder.append(this.paramsSwitch);
        stringBuilder.append(", icon='");
        stringBuilder.append(this.icon);
        stringBuilder.append('\'');
        stringBuilder.append(", content='");
        stringBuilder.append(this.content);
        stringBuilder.append('\'');
        stringBuilder.append(", applet=");
        stringBuilder.append(this.applet);
        stringBuilder.append(", upName='");
        stringBuilder.append(this.upName);
        stringBuilder.append('\'');
        stringBuilder.append(", upPhoto='");
        stringBuilder.append(this.upPhoto);
        stringBuilder.append('\'');
        stringBuilder.append(", videoAddress='");
        stringBuilder.append(this.videoAddress);
        stringBuilder.append('\'');
        stringBuilder.append(", videoCover='");
        stringBuilder.append(this.videoCover);
        stringBuilder.append('\'');
        stringBuilder.append(", jumpButtonName='");
        stringBuilder.append(this.jumpButtonName);
        stringBuilder.append('\'');
        stringBuilder.append(", enterSourceType='");
        stringBuilder.append(this.enterSourceType);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

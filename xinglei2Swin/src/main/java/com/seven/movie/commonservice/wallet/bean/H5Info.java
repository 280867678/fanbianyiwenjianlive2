package com.seven.movie.commonservice.wallet.bean;

import com.common.use.util.StringUtils;
import com.gen.mh.webapps.utils.Utils;
import com.seven.movie.commonservice.cache.session.SessionManager;

public class H5Info {
    private String closeCoordinate;
    private int closeHeight;
    private String closeImg;
    private int closeWidth;
    private String coordinate;
    private int frameHeight;
    private int frameInterval;
    private int frameWidth;
    private int frames;
    private String img;
    private String loadingImg;

    public String getCloseCoordinate() {
        return StringUtils.emptyString(this.closeCoordinate);
    }

    public void setCloseCoordinate(String str) {
        this.closeCoordinate = str;
    }

    public int getCloseHeight() {
        return this.closeHeight;
    }

    public void setCloseHeight(int i) {
        this.closeHeight = i;
    }

    public String getCloseImg() {
        return StringUtils.emptyString(getImgUrl(this.closeImg));
    }

    public void setCloseImg(String str) {
        this.closeImg = str;
    }

    public int getCloseWidth() {
        return this.closeWidth;
    }

    public void setCloseWidth(int i) {
        this.closeWidth = i;
    }

    public String getCoordinate() {
        return StringUtils.emptyString(this.coordinate);
    }

    public void setCoordinate(String str) {
        this.coordinate = str;
    }

    public int getFrameHeight() {
        return this.frameHeight;
    }

    public void setFrameHeight(int i) {
        this.frameHeight = i;
    }

    public int getFrameInterval() {
        return this.frameInterval;
    }

    public void setFrameInterval(int i) {
        this.frameInterval = i;
    }

    public int getFrameWidth() {
        return this.frameWidth;
    }

    public void setFrameWidth(int i) {
        this.frameWidth = i;
    }

    public int getFrames() {
        return this.frames;
    }

    public void setFrames(int i) {
        this.frames = i;
    }

    public String getImg() {
        return StringUtils.emptyString(getImgUrl(this.img));
    }

    public void setImg(String str) {
        this.img = str;
    }

    public String getLoadingImg() {
        return StringUtils.emptyString(getImgUrl(this.loadingImg));
    }

    public void setLoadingImg(String str) {
        this.loadingImg = str;
    }

    public String getImgUrl(String str) {
        if (str == null) {
            return "";
        }
        str = SessionManager.getDefault().getImgHost(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(Utils.DECODE_END);
        return stringBuilder.toString();
    }
}

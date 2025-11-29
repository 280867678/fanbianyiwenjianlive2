package com.seven.movie.commonservice.lvideo.bean;

import com.alipay.sdk.util.i;

public class UploadInfoConfig {
    private int longMaxDuration;
    private int longMaxPrice;
    private int longMaxSize;
    private int longMinDuration;
    private Integer[] longPaidVodUpload;
    private int maxDuration;
    private int maxPrice;
    private int maxSize;
    private int minDuration;
    private int openBuy;
    private int openDownload;
    private Integer[] paidVodUpload;
    private String videoTrialDuration;

    public boolean isLongVideo(int i) {
        return i == 1;
    }

    public Integer[] getLongPaidVodUpload() {
        return this.longPaidVodUpload;
    }

    public void setLongPaidVodUpload(Integer[] numArr) {
        this.longPaidVodUpload = numArr;
    }

    public String getVideoTrialDuration() {
        CharSequence charSequence = "";
        return this.videoTrialDuration.replace("{", charSequence).replace(i.d, charSequence);
    }

    public void setVideoTrialDuration(String str) {
        this.videoTrialDuration = str;
    }

    public int getLongMaxDuration() {
        return this.longMaxDuration;
    }

    public void setLongMaxDuration(int i) {
        this.longMaxDuration = i;
    }

    public int getLongMaxPrice() {
        return this.longMaxPrice;
    }

    public void setLongMaxPrice(int i) {
        this.longMaxPrice = i;
    }

    public int getLongMaxSize() {
        return this.longMaxSize;
    }

    public void setLongMaxSize(int i) {
        this.longMaxSize = i;
    }

    public int getLongMinDuration() {
        return this.longMinDuration;
    }

    public void setLongMinDuration(int i) {
        this.longMinDuration = i;
    }

    public Integer[] getPaidVodUpload() {
        return this.paidVodUpload;
    }

    public void setPaidVodUpload(Integer[] numArr) {
        this.paidVodUpload = numArr;
    }

    public int getMaxDuration() {
        return this.maxDuration;
    }

    public void setMaxDuration(int i) {
        this.maxDuration = i;
    }

    public int getMaxPrice() {
        return this.maxPrice;
    }

    public void setMaxPrice(int i) {
        this.maxPrice = i;
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public void setMaxSize(int i) {
        this.maxSize = i;
    }

    public int getMinDuration() {
        return this.minDuration;
    }

    public void setMinDuration(int i) {
        this.minDuration = i;
    }

    public int getOpenBuy() {
        return this.openBuy;
    }

    public boolean isOpenBuy() {
        return this.openBuy == 1;
    }

    public void setOpenBuy(int i) {
        this.openBuy = i;
    }

    public int getOpenDownload() {
        return this.openDownload;
    }

    public void setOpenDownload(int i) {
        this.openDownload = i;
    }
}

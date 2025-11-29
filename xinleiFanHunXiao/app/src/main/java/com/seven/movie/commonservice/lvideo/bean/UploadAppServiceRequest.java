package com.seven.movie.commonservice.lvideo.bean;

import java.util.List;

/* loaded from: classes10.dex */
public class UploadAppServiceRequest {
    private int canDownload;
    private String coverAddr;
    private String dimension;
    private int duration;
    private int[] freeTime;
    private String playAddr;
    private int price;
    private int rotate;
    private int size;
    private String title;
    private int transcode;
    private String vodTable;
    private List<String> vodTagNames;
    private List<String> vodTypeList;

    public int[] getFreeTime() {
        return this.freeTime;
    }

    public void setFreeTime(int[] iArr) {
        this.freeTime = iArr;
    }

    public String getVodTable() {
        return this.vodTable;
    }

    public void setVodTable(String str) {
        this.vodTable = str;
    }

    public List<String> getVodTypeList() {
        return this.vodTypeList;
    }

    public void setVodTypeList(List<String> list) {
        this.vodTypeList = list;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public int getCanDownload() {
        return this.canDownload;
    }

    public void setCanDownload(int i) {
        this.canDownload = i;
    }

    public String getCoverAddr() {
        return this.coverAddr;
    }

    public void setCoverAddr(String str) {
        this.coverAddr = str;
    }

    public String getDimension() {
        return this.dimension;
    }

    public void setDimension(String str) {
        this.dimension = str;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public String getPlayAddr() {
        return this.playAddr;
    }

    public void setPlayAddr(String str) {
        this.playAddr = str;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public int getSize() {
        return this.size;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getTranscode() {
        return this.transcode;
    }

    public void setTranscode(int i) {
        this.transcode = i;
    }

    public List<String> getVodTagNames() {
        return this.vodTagNames;
    }

    public void setVodTagNames(List<String> list) {
        this.vodTagNames = list;
    }
}

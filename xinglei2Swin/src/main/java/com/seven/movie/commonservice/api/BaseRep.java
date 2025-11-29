package com.seven.movie.commonservice.api;

import com.google.gson.annotations.SerializedName;
import kotlin.text.Typography;

public class BaseRep<T> {
    public static final int NEXT_PAGE_HAS = 1;
    private String code;
    private int currentPage;
    @SerializedName("data")
    public T data;
    private String description;
    private int hasNextPage;
    private String imgAddr;
    private int pageSize;
    private boolean success;
    private int totalCount;
    private int totalPage;
    private String videoAddr;

    public T getData() {
        return this.data;
    }

    public void setData(T t) {
        this.data = t;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public String getVideoAddr() {
        return this.videoAddr;
    }

    public void setVideoAddr(String str) {
        this.videoAddr = str;
    }

    public String getImgAddr() {
        return this.imgAddr;
    }

    public void setImgAddr(String str) {
        this.imgAddr = str;
    }

    public int getCurrentPage() {
        return this.currentPage;
    }

    public void setCurrentPage(int i) {
        this.currentPage = i;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }

    public int getTotalPage() {
        return this.totalPage;
    }

    public void setTotalPage(int i) {
        this.totalPage = i;
    }

    public int getHasNextPage() {
        return this.hasNextPage;
    }

    public void setHasNextPage(int i) {
        this.hasNextPage = i;
    }

    public boolean hasNextPage() {
        return this.hasNextPage == 1;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"data\":");
        stringBuilder.append(this.data);
        stringBuilder.append(",\"code\":\"");
        stringBuilder.append(this.code);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"description\":\"");
        stringBuilder.append(this.description);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"success\":");
        stringBuilder.append(this.success);
        stringBuilder.append(",\"videoAddr\":\"");
        stringBuilder.append(this.videoAddr);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"imgAddr\":\"");
        stringBuilder.append(this.imgAddr);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"currentPage\":");
        stringBuilder.append(this.currentPage);
        stringBuilder.append(",\"pageSize\":");
        stringBuilder.append(this.pageSize);
        stringBuilder.append(",\"totalCount\":");
        stringBuilder.append(this.totalCount);
        stringBuilder.append(",\"totalPage\":");
        stringBuilder.append(this.totalPage);
        stringBuilder.append(",\"hasNextPage\":");
        stringBuilder.append(this.hasNextPage);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

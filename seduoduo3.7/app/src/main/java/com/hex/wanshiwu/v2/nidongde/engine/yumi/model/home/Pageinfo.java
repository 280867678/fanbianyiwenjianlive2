package com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yumi.model.home.Pageinfo */
/* loaded from: classes2.dex */
public class Pageinfo {
    @SerializedName("curr_url")
    public Object mCurrUrl;
    @SerializedName("end")
    public Long mEnd;
    @SerializedName("first_url")
    public Object mFirstUrl;
    @SerializedName("last_url")
    public Object mLastUrl;
    @SerializedName("next")
    public Long mNext;
    @SerializedName("next_url")
    public Object mNextUrl;
    @SerializedName("page")
    public Long mPage;
    @SerializedName("page_url")
    public Object mPageUrl;
    @SerializedName("pages")
    public List<Object> mPages;
    @SerializedName("pagesize")
    public Long mPagesize;
    @SerializedName("plist")
    public List<Object> mPlist;
    @SerializedName("prev")
    public Long mPrev;
    @SerializedName("prev_url")
    public Object mPrevUrl;
    @SerializedName("start")
    public Long mStart;
    @SerializedName("total")
    public Long mTotal;
    @SerializedName("totalpage")
    public Long mTotalpage;

    public Object getCurrUrl() {
        return this.mCurrUrl;
    }

    public Long getEnd() {
        return this.mEnd;
    }

    public Object getFirstUrl() {
        return this.mFirstUrl;
    }

    public Object getLastUrl() {
        return this.mLastUrl;
    }

    public Long getNext() {
        return this.mNext;
    }

    public Object getNextUrl() {
        return this.mNextUrl;
    }

    public Long getPage() {
        return this.mPage;
    }

    public Object getPageUrl() {
        return this.mPageUrl;
    }

    public List<Object> getPages() {
        return this.mPages;
    }

    public Long getPagesize() {
        return this.mPagesize;
    }

    public List<Object> getPlist() {
        return this.mPlist;
    }

    public Long getPrev() {
        return this.mPrev;
    }

    public Object getPrevUrl() {
        return this.mPrevUrl;
    }

    public Long getStart() {
        return this.mStart;
    }

    public Long getTotal() {
        return this.mTotal;
    }

    public Long getTotalpage() {
        return this.mTotalpage;
    }

    public void setCurrUrl(Object obj) {
        this.mCurrUrl = obj;
    }

    public void setEnd(Long l) {
        this.mEnd = l;
    }

    public void setFirstUrl(Object obj) {
        this.mFirstUrl = obj;
    }

    public void setLastUrl(Object obj) {
        this.mLastUrl = obj;
    }

    public void setNext(Long l) {
        this.mNext = l;
    }

    public void setNextUrl(Object obj) {
        this.mNextUrl = obj;
    }

    public void setPage(Long l) {
        this.mPage = l;
    }

    public void setPageUrl(Object obj) {
        this.mPageUrl = obj;
    }

    public void setPages(List<Object> list) {
        this.mPages = list;
    }

    public void setPagesize(Long l) {
        this.mPagesize = l;
    }

    public void setPlist(List<Object> list) {
        this.mPlist = list;
    }

    public void setPrev(Long l) {
        this.mPrev = l;
    }

    public void setPrevUrl(Object obj) {
        this.mPrevUrl = obj;
    }

    public void setStart(Long l) {
        this.mStart = l;
    }

    public void setTotal(Long l) {
        this.mTotal = l;
    }

    public void setTotalpage(Long l) {
        this.mTotalpage = l;
    }
}

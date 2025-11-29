package com.one.cucumber.entity;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class SearchResult {
    private AddressBean address;
    private String cover;

    /* renamed from: id */
    private int f29547id;
    private int isHot;
    private int isLimit;
    private int isOriginal;
    private String mins;
    private String movName;
    private int movPackageId;
    private String movScore;
    private String movSn;
    private String movSnOri;
    private int playCnt;
    private ArrayList<RelTagNameBean> relTagName;
    private int score;
    private String selector;
    private String strPlayCnt;
    private String thumbnail;
    private int vipFlag;

    public int getIsHot() {
        return this.isHot;
    }

    public void setIsHot(int i) {
        this.isHot = i;
    }

    public int getIsLimit() {
        return this.isLimit;
    }

    public void setIsLimit(int i) {
        this.isLimit = i;
    }

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public String getMovSn() {
        return this.movSn;
    }

    public void setMovSn(String str) {
        this.movSn = str;
    }

    public String getMovSnOri() {
        return this.movSnOri;
    }

    public void setMovSnOri(String str) {
        this.movSnOri = str;
    }

    public String getMovScore() {
        return this.movScore;
    }

    public void setMovScore(String str) {
        this.movScore = str;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getId() {
        return this.f29547id;
    }

    public void setId(int i) {
        this.f29547id = i;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public int getPlayCnt() {
        return this.playCnt;
    }

    public void setPlayCnt(int i) {
        this.playCnt = i;
    }

    public int getScore() {
        return this.score;
    }

    public void setScore(int i) {
        this.score = i;
    }

    public String getSelector() {
        return this.selector;
    }

    public void setSelector(String str) {
        this.selector = str;
    }

    public String getStrPlayCnt() {
        return this.strPlayCnt;
    }

    public void setStrPlayCnt(String str) {
        this.strPlayCnt = str;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public ArrayList<RelTagNameBean> getRelTagName() {
        return this.relTagName;
    }

    public void setRelTagName(ArrayList<RelTagNameBean> arrayList) {
        this.relTagName = arrayList;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }

    /* loaded from: classes4.dex */
    public static class RelTagNameBean {

        /* renamed from: id */
        private int f29548id;
        private String name;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public int getId() {
            return this.f29548id;
        }

        public void setId(int i) {
            this.f29548id = i;
        }
    }

    public MyVideoBean toMyVideoBean() {
        MyVideoBean myVideoBean = new MyVideoBean();
        myVideoBean.setCover(this.thumbnail);
        myVideoBean.setId(this.f29547id);
        myVideoBean.setPlayCnt(this.playCnt);
        myVideoBean.setPlayCntStr(this.strPlayCnt);
        myVideoBean.setThumbnail(this.thumbnail);
        myVideoBean.setMovScore(this.movScore);
        myVideoBean.setMins(this.mins);
        myVideoBean.setVipFlag(this.vipFlag);
        myVideoBean.setAddress(this.address);
        myVideoBean.setMovName(this.movName);
        String str = this.movSnOri;
        if (str == null) {
            str = "";
        }
        myVideoBean.setMovSnOri(str);
        myVideoBean.setMovPackageId(this.movPackageId);
        myVideoBean.setIsHot(this.isHot);
        myVideoBean.setIsLimit(this.isLimit);
        myVideoBean.setIsOriginal(this.isOriginal);
        return myVideoBean;
    }

    public static List<MyVideoBean> toMyVideoBeanList(List<SearchResult> list) {
        ArrayList arrayList = new ArrayList();
        if (!(list == null || list.size() == 0)) {
            for (SearchResult searchResult : list) {
                arrayList.add(searchResult.toMyVideoBean());
            }
        }
        return arrayList;
    }
}

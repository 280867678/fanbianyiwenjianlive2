package com.one.cucumber.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes4.dex */
public class SearchBean {
    private AddressBean address;
    private AllCoversBean allCovers;
    private String cover;

    /* renamed from: id */
    private int f29545id;
    private int isHot;
    private String mins;
    private String movName;
    private int movPackageId;
    private String movScore;
    private MovSizeBean movSize;
    private String movSn;
    private String movSnOri;
    private int playCnt;
    private List<RelTagNameBean> relTagName;
    private int score;
    private String selector;
    private String strPlayCnt;
    private String thumbnail;
    private Object userId;
    private int vipFlag;

    public int getIsHot() {
        return this.isHot;
    }

    public void setIsHot(int i) {
        this.isHot = i;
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

    public AllCoversBean getAllCovers() {
        return this.allCovers;
    }

    public void setAllCovers(AllCoversBean allCoversBean) {
        this.allCovers = allCoversBean;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getId() {
        return this.f29545id;
    }

    public void setId(int i) {
        this.f29545id = i;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public String getMovScore() {
        return this.movScore;
    }

    public void setMovScore(String str) {
        this.movScore = str;
    }

    public MovSizeBean getMovSize() {
        return this.movSize;
    }

    public void setMovSize(MovSizeBean movSizeBean) {
        this.movSize = movSizeBean;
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

    public Object getUserId() {
        return this.userId;
    }

    public void setUserId(Object obj) {
        this.userId = obj;
    }

    public List<RelTagNameBean> getRelTagName() {
        return this.relTagName;
    }

    public void setRelTagName(List<RelTagNameBean> list) {
        this.relTagName = list;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    /* loaded from: classes4.dex */
    public static class AllCoversBean {
        private String horizontal_large;
        private String horizontal_small;
        private String vertical_large;
        private String vertical_small;

        public String getHorizontal_large() {
            return this.horizontal_large;
        }

        public void setHorizontal_large(String str) {
            this.horizontal_large = str;
        }

        public String getVertical_small() {
            return this.vertical_small;
        }

        public void setVertical_small(String str) {
            this.vertical_small = str;
        }

        public String getHorizontal_small() {
            return this.horizontal_small;
        }

        public void setHorizontal_small(String str) {
            this.horizontal_small = str;
        }

        public String getVertical_large() {
            return this.vertical_large;
        }

        public void setVertical_large(String str) {
            this.vertical_large = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class MovSizeBean {
        @SerializedName("360P")
        private String _$360P;

        public String get_$360P() {
            return this._$360P;
        }

        public void set_$360P(String str) {
            this._$360P = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class RelTagNameBean {

        /* renamed from: id */
        private int f29546id;
        private String name;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public int getId() {
            return this.f29546id;
        }

        public void setId(int i) {
            this.f29546id = i;
        }
    }
}

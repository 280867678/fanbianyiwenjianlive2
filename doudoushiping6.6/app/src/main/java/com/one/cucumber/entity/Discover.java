package com.one.cucumber.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes4.dex */
public class Discover extends Type {
    private AddressBean address;
    private AllCovers allCovers;
    private String cover;
    private String gmtCreate;
    private String icon;

    /* renamed from: id */
    private int f29505id;
    private String inviteCode;
    private String jCover;
    private String jThumbnail;
    private int movId;
    private String movName;
    private String movScore;
    private String movTime;
    private int playCnt;
    private List<RelTagNameBean> relTagName;
    private int score;
    private String selector;
    private int state;
    private String strPlayCnt;
    private String thumbnail;

    public String getMovTime() {
        return this.movTime;
    }

    public void setMovTime(String str) {
        this.movTime = str;
    }

    public AllCovers getAllCovers() {
        return this.allCovers;
    }

    public void setAllCovers(AllCovers allCovers) {
        this.allCovers = allCovers;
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
        return this.f29505id;
    }

    public void setId(int i) {
        this.f29505id = i;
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

    public List<RelTagNameBean> getRelTagName() {
        return this.relTagName;
    }

    public void setRelTagName(List<RelTagNameBean> list) {
        this.relTagName = list;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public void setInviteCode(String str) {
        this.inviteCode = str;
    }

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public String getjCover() {
        return this.jCover;
    }

    public void setjCover(String str) {
        this.jCover = str;
    }

    public String getjThumbnail() {
        return this.jThumbnail;
    }

    public void setjThumbnail(String str) {
        this.jThumbnail = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    /* loaded from: classes4.dex */
    public static class MovSizeBean {
        @SerializedName("360P")
        private String _$360P;
        @SerializedName("480P")
        private String _$480P;
        @SerializedName("720P")
        private String _$720P;

        public String get_$720P() {
            return this._$720P;
        }

        public void set_$720P(String str) {
            this._$720P = str;
        }

        public String get_$360P() {
            return this._$360P;
        }

        public void set_$360P(String str) {
            this._$360P = str;
        }

        public String get_$480P() {
            return this._$480P;
        }

        public void set_$480P(String str) {
            this._$480P = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class RelTagNameBean {

        /* renamed from: id */
        private int f29506id;
        private String name;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public int getId() {
            return this.f29506id;
        }

        public void setId(int i) {
            this.f29506id = i;
        }
    }

    /* loaded from: classes4.dex */
    public class AllCovers {
        private String horizontal_large;
        private String horizontal_small;
        private String vertical_large;
        private String vertical_small;

        public AllCovers() {
        }

        public String getHorizontal_large() {
            return this.horizontal_large;
        }

        public void setHorizontal_large(String str) {
            this.horizontal_large = str;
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

        public String getVertical_small() {
            return this.vertical_small;
        }

        public void setVertical_small(String str) {
            this.vertical_small = str;
        }
    }
}

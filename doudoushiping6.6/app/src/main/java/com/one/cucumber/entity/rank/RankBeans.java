package com.one.cucumber.entity.rank;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.gson.annotations.SerializedName;
import com.one.cucumber.entity.AddressBean;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class RankBeans implements Serializable {
    private List<ResultBean> actorsResult;
    private List<ResultBean> hotsearchResult;
    private List<ResultBean> movpayResult;
    private List<ResultBean> uperResult;
    private List<ResultBean> viewResult;

    public List<ResultBean> getHotsearchResult() {
        return this.hotsearchResult;
    }

    public void setHotsearchResult(List<ResultBean> list) {
        this.hotsearchResult = list;
    }

    public List<ResultBean> getActorsResult() {
        return this.actorsResult;
    }

    public void setActorsResult(List<ResultBean> list) {
        this.actorsResult = list;
    }

    public List<ResultBean> getUperResult() {
        return this.uperResult;
    }

    public void setUperResult(List<ResultBean> list) {
        this.uperResult = list;
    }

    public List<ResultBean> getViewResult() {
        return this.viewResult;
    }

    public void setViewResult(List<ResultBean> list) {
        this.viewResult = list;
    }

    public List<ResultBean> getMovpayResult() {
        return this.movpayResult;
    }

    public void setMovpayResult(List<ResultBean> list) {
        this.movpayResult = list;
    }

    /* loaded from: classes4.dex */
    public static class ResultBean implements MultiItemEntity, Serializable {
        private int actorsId;
        private AddressBean address;
        private String aliasName;
        private int arrowState;
        private int collectNumber;
        private int disNumber;
        private int downloadNumber;
        private int fansNumber;
        private boolean hasFavor;
        private String icon;
        private int isMcn;
        private int isOfficial;
        private int isUpser;
        private int isWanghong;
        private int isZhenren;
        private int isZhubo;
        private int itemType;
        private String keyWord;
        private String mins;
        private int movId;
        private int movNumber;
        private int movPackageId;
        private MovSizeBean movSize;
        private int movType;
        private int mov_index;
        private String myInviteCode;
        private String name;
        private OriUrlBean oriUrl;
        private String photoUrl;
        private int playNumber;
        private int popularityNumber;
        private int ranking;
        private int release_time;
        private String starLevel;
        private int type;
        private int uploadNumber;
        private UrlBean url;
        private int vipFlag;

        public int getIsZhubo() {
            return this.isZhubo;
        }

        public int getIsOfficial() {
            return this.isOfficial;
        }

        public boolean isHasFavor() {
            return this.hasFavor;
        }

        public void setHasFavor(boolean z) {
            this.hasFavor = z;
        }

        public void setItemType(int i) {
            this.itemType = i;
        }

        @Override // com.chad.library.adapter.base.entity.MultiItemEntity
        public int getItemType() {
            return this.itemType;
        }

        public int getPopularityNumber() {
            return this.popularityNumber;
        }

        public void setPopularityNumber(int i) {
            this.popularityNumber = i;
        }

        public int getType() {
            return this.type;
        }

        public void setType(int i) {
            this.type = i;
        }

        public String getKeyWord() {
            return this.keyWord;
        }

        public void setKeyWord(String str) {
            this.keyWord = str;
        }

        public String getPhotoUrl() {
            return this.photoUrl;
        }

        public void setPhotoUrl(String str) {
            this.photoUrl = str;
        }

        public int getActorsId() {
            return this.actorsId;
        }

        public void setActorsId(int i) {
            this.actorsId = i;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getStarLevel() {
            return this.starLevel;
        }

        public void setStarLevel(String str) {
            this.starLevel = str;
        }

        public String getMyInviteCode() {
            return this.myInviteCode;
        }

        public void setMyInviteCode(String str) {
            this.myInviteCode = str;
        }

        public int getMovNumber() {
            return this.movNumber;
        }

        public void setMovNumber(int i) {
            this.movNumber = i;
        }

        public String getAliasName() {
            return this.aliasName;
        }

        public void setAliasName(String str) {
            this.aliasName = str;
        }

        public String getIcon() {
            return this.icon;
        }

        public void setIcon(String str) {
            this.icon = str;
        }

        public int getUploadNumber() {
            return this.uploadNumber;
        }

        public void setUploadNumber(int i) {
            this.uploadNumber = i;
        }

        public int getIsMcn() {
            return this.isMcn;
        }

        public void setIsMcn(int i) {
            this.isMcn = i;
        }

        public int getIsUpser() {
            return this.isUpser;
        }

        public void setIsUpser(int i) {
            this.isUpser = i;
        }

        public int getFansNumber() {
            return this.fansNumber;
        }

        public void setFansNumber(int i) {
            this.fansNumber = i;
        }

        public int getIsWanghong() {
            return this.isWanghong;
        }

        public void setIsWanghong(int i) {
            this.isWanghong = i;
        }

        public int getCollectNumber() {
            return this.collectNumber;
        }

        public void setCollectNumber(int i) {
            this.collectNumber = i;
        }

        public int getIsZhenren() {
            return this.isZhenren;
        }

        public void setIsZhenren(int i) {
            this.isZhenren = i;
        }

        public MovSizeBean getMovSize() {
            return this.movSize;
        }

        public void setMovSize(MovSizeBean movSizeBean) {
            this.movSize = movSizeBean;
        }

        public int getDownloadNumber() {
            return this.downloadNumber;
        }

        public void setDownloadNumber(int i) {
            this.downloadNumber = i;
        }

        public AddressBean getAddress() {
            return this.address;
        }

        public void setAddress(AddressBean addressBean) {
            this.address = addressBean;
        }

        public OriUrlBean getOriUrl() {
            return this.oriUrl;
        }

        public void setOriUrl(OriUrlBean oriUrlBean) {
            this.oriUrl = oriUrlBean;
        }

        public UrlBean getUrl() {
            return this.url;
        }

        public void setUrl(UrlBean urlBean) {
            this.url = urlBean;
        }

        public int getMovPackageId() {
            return this.movPackageId;
        }

        public void setMovPackageId(int i) {
            this.movPackageId = i;
        }

        public String getMins() {
            return this.mins;
        }

        public void setMins(String str) {
            this.mins = str;
        }

        public int getDisNumber() {
            return this.disNumber;
        }

        public void setDisNumber(int i) {
            this.disNumber = i;
        }

        public int getArrowState() {
            return this.arrowState;
        }

        public void setArrowState(int i) {
            this.arrowState = i;
        }

        public int getRanking() {
            return this.ranking;
        }

        public void setRanking(int i) {
            this.ranking = i;
        }

        public int getMov_index() {
            return this.mov_index;
        }

        public void setMov_index(int i) {
            this.mov_index = i;
        }

        public int getMovId() {
            return this.movId;
        }

        public void setMovId(int i) {
            this.movId = i;
        }

        public int getVipFlag() {
            return this.vipFlag;
        }

        public void setVipFlag(int i) {
            this.vipFlag = i;
        }

        public int getPlayNumber() {
            return this.playNumber;
        }

        public void setPlayNumber(int i) {
            this.playNumber = i;
        }

        public int getRelease_time() {
            return this.release_time;
        }

        public void setRelease_time(int i) {
            this.release_time = i;
        }

        public int getMovType() {
            return this.movType;
        }

        public void setMovType(int i) {
            this.movType = i;
        }
    }

    /* loaded from: classes4.dex */
    public static class MovSizeBean implements Serializable {
        @SerializedName("240P")
        private String _$240P;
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

        public String get_$240P() {
            return this._$240P;
        }

        public void set_$240P(String str) {
            this._$240P = str;
        }

        public String get_$480P() {
            return this._$480P;
        }

        public void set_$480P(String str) {
            this._$480P = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class OriUrlBean implements Serializable {
        private String horizontal_large;
        private String horizontal_small;
        private String vertical_large;
        private String vertical_small;

        public String getVertical_small() {
            return this.vertical_small;
        }

        public void setVertical_small(String str) {
            this.vertical_small = str;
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
    }

    /* loaded from: classes4.dex */
    public static class UrlBean implements Serializable {
        private String horizontal_large;
        private String horizontal_small;
        private String vertical_large;
        private String vertical_small;

        public String getVertical_small() {
            return this.vertical_small;
        }

        public void setVertical_small(String str) {
            this.vertical_small = str;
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
    }
}

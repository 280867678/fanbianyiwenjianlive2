package com.one.cucumber.entity.main;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.gson.annotations.SerializedName;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.Type;
import com.success.wtsecret.base.C11999d;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class MovBean extends Type implements MultiItemEntity, Serializable {
    private AddressBean address;
    private String aliasName;
    private AllCoversBean allCovers;
    private AllCoversBean allJCovers;
    private int clsId;
    private int commentCnt;
    private String cover;
    private int downCnt;
    private int favorCnt;
    private String gmtCreate;
    private boolean hasDownload;
    private boolean hasFavor;
    private String icon;

    /* renamed from: id */
    private int f29576id;
    private String inviteCode;
    private int isHot;
    private int isLimit;
    private int isOriginal;
    private int isUped;
    private int itemType;
    private String jCover;
    private String jThumbnail;
    private String mins;
    private int movCount;
    private String movDesc;
    private int movId;
    private List<MovBean> movList;
    private String movName;
    private int movPackageId;
    private String movScore;
    private MovSizeBean movSize;
    private String movSnOri;
    private String name;
    private int navId;
    private int orignalPrice;
    private int playCnt;
    private String playCntStr;
    private List<RelTagNameBean> relTag;
    private int resourceType;
    private int selectionType;
    private String selector;
    private long size;
    private int state;
    private String tag;
    private String thumbnail;
    private int vipFlag;
    private int vipPrice;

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

    public int getDownCnt() {
        return this.downCnt;
    }

    public void setDownCnt(int i) {
        this.downCnt = i;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public int getMovCount() {
        return this.movCount;
    }

    public void setMovCount(int i) {
        this.movCount = i;
    }

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
    }

    public MovBean(int i) {
        this.itemType = i;
    }

    public void setItemType(int i) {
        this.itemType = i;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public String getPlayCntStr() {
        if (!C11999d.m31839a(this.playCntStr)) {
            return this.playCntStr;
        }
        return this.playCnt + "次播放";
    }

    public void setPlayCntStr(String str) {
        this.playCntStr = str;
    }

    public List<RelTagNameBean> getRelTag() {
        return this.relTag;
    }

    public void setRelTag(List<RelTagNameBean> list) {
        this.relTag = list;
    }

    public int getClsId() {
        return this.clsId;
    }

    public void setClsId(int i) {
        this.clsId = i;
    }

    public int getId() {
        return this.f29576id;
    }

    public void setId(int i) {
        this.f29576id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getNavId() {
        return this.navId;
    }

    public void setNavId(int i) {
        this.navId = i;
    }

    public int getSelectionType() {
        return this.selectionType;
    }

    public void setSelectionType(int i) {
        this.selectionType = i;
    }

    public List<MovBean> getMovList() {
        return this.movList;
    }

    public void setMovList(List<MovBean> list) {
        this.movList = list;
    }

    public String getSelector() {
        return this.selector;
    }

    public void setSelector(String str) {
        this.selector = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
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

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public boolean getHasFavor() {
        return this.hasFavor;
    }

    public void setHasFavor(boolean z) {
        this.hasFavor = z;
    }

    public boolean isHasDownload() {
        return this.hasDownload;
    }

    public void setHasDownload(boolean z) {
        this.hasDownload = z;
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

    public AllCoversBean getAllJCovers() {
        return this.allJCovers;
    }

    public void setAllJCovers(AllCoversBean allCoversBean) {
        this.allJCovers = allCoversBean;
    }

    public int getMovId() {
        int i = this.movId;
        return i == 0 ? this.f29576id : i;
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

    public String getAliasName() {
        return this.aliasName;
    }

    public void setAliasName(String str) {
        this.aliasName = str;
    }

    public int getIsUped() {
        return this.isUped;
    }

    public void setIsUped(int i) {
        this.isUped = i;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public void setResourceType(int i) {
        this.resourceType = i;
    }

    public int getCommentCnt() {
        return this.commentCnt;
    }

    public void setCommentCnt(int i) {
        this.commentCnt = i;
    }

    public int getFavorCnt() {
        return this.favorCnt;
    }

    public void setFavorCnt(int i) {
        this.favorCnt = i;
    }

    public String getMovDesc() {
        return this.movDesc;
    }

    public void setMovDesc(String str) {
        this.movDesc = str;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public int getOrignalPrice() {
        return this.orignalPrice;
    }

    public void setOrignalPrice(int i) {
        this.orignalPrice = i;
    }

    public int getVipPrice() {
        return this.vipPrice;
    }

    public void setVipPrice(int i) {
        this.vipPrice = i;
    }

    /* loaded from: classes4.dex */
    public static class AllCoversBean implements Serializable {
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
    public static class MovSizeBean implements Serializable {
        @SerializedName("useless1080P")
        private String _$1080P;
        @SerializedName("240P")
        private String _$240P;
        @SerializedName("360P")
        private String _$360P;
        @SerializedName("480P")
        private String _$480P;
        @SerializedName("720P")
        private String _$720P;

        public String get_$240P() {
            return this._$240P;
        }

        public void set_$240P(String str) {
            this._$240P = str;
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

        public String get_$720P() {
            return this._$720P;
        }

        public void set_$720P(String str) {
            this._$720P = str;
        }

        public String get_$1080P() {
            return this._$1080P;
        }

        public void set_$1080P(String str) {
            this._$1080P = str;
        }
    }

    /* loaded from: classes4.dex */
    public static class RelTagNameBean implements Serializable {

        /* renamed from: id */
        private int f29577id;
        private String name;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public int getId() {
            return this.f29577id;
        }

        public void setId(int i) {
            this.f29577id = i;
        }
    }

    public boolean isHasFavor() {
        return this.hasFavor;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }
}

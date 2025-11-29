package com.one.cucumber.entity.main;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.google.gson.annotations.SerializedName;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.Type;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class MovBeanUpload extends Type implements MultiItemEntity, Serializable {
    private AddressBean address;
    private AllCoversBean allCovers;
    private int clsId;
    private String cover;
    private String gmtCreate;
    private boolean hasDownload;
    private boolean hasFavor;
    private String icon;

    /* renamed from: id */
    private int f29578id;
    private String inviteCode;
    private int itemType;
    private String mins;
    private List<MovBeanUpload> movList;
    private String movName;
    private String movScore;
    private MovSizeBean movSize;
    private String movSnOri;
    private String name;
    private int navId;
    private int playCnt;
    private String playCntStr;
    private List<RelTagNameBean> relTag;
    private int selectionType;
    private String selector;
    private String thumbnail;
    private int vipFlag;

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public MovBeanUpload(int i) {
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
        return this.playCntStr;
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
        return this.f29578id;
    }

    public void setId(int i) {
        this.f29578id = i;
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

    public List<MovBeanUpload> getMovList() {
        return this.movList;
    }

    public void setMovList(List<MovBeanUpload> list) {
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

    /* loaded from: classes4.dex */
    public static class AllCoversBean {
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
        private int f29579id;
        private String name;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public int getId() {
            return this.f29579id;
        }

        public void setId(int i) {
            this.f29579id = i;
        }
    }
}

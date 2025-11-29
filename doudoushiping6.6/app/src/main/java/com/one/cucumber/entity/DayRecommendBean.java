package com.one.cucumber.entity;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes4.dex */
public class DayRecommendBean implements MultiItemEntity, Serializable {
    private int actionNum;
    private AddressBean address;
    private AllCoversBean allCovers;
    private AllJCoversBean allJCovers;
    private int faceNum;

    /* renamed from: id */
    private int f29502id;
    private int isHot;
    private int isLimit;
    private int isOriginal;
    private int itemType;
    private int movId;
    private String movName;
    private int movPackageId;
    private String recommendDate;
    private String recommendDesc;
    private List<RelTagNameBean> relTagName;
    private int storyNum;
    private int vipFlag;

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
    }

    public void setItemType(int i) {
        this.itemType = i;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public int getActionNum() {
        return this.actionNum;
    }

    public void setActionNum(int i) {
        this.actionNum = i;
    }

    public int getStoryNum() {
        return this.storyNum;
    }

    public void setStoryNum(int i) {
        this.storyNum = i;
    }

    public AllJCoversBean getAllJCovers() {
        return this.allJCovers;
    }

    public void setAllJCovers(AllJCoversBean allJCoversBean) {
        this.allJCovers = allJCoversBean;
    }

    public String getRecommendDesc() {
        return this.recommendDesc;
    }

    public void setRecommendDesc(String str) {
        this.recommendDesc = str;
    }

    public int getFaceNum() {
        return this.faceNum;
    }

    public void setFaceNum(int i) {
        this.faceNum = i;
    }

    public int getId() {
        return this.f29502id;
    }

    public void setId(int i) {
        this.f29502id = i;
    }

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public AllCoversBean getAllCovers() {
        return this.allCovers;
    }

    public void setAllCovers(AllCoversBean allCoversBean) {
        this.allCovers = allCoversBean;
    }

    public String getRecommendDate() {
        return this.recommendDate;
    }

    public void setRecommendDate(String str) {
        this.recommendDate = str;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public List<RelTagNameBean> getRelTagName() {
        return this.relTagName;
    }

    public void setRelTagName(List<RelTagNameBean> list) {
        this.relTagName = list;
    }

    /* loaded from: classes4.dex */
    public static class AllJCoversBean implements Serializable {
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
    public static class AllCoversBean implements Serializable {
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
    public static class RelTagNameBean implements Serializable {

        /* renamed from: id */
        private int f29503id;
        private String name;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public int getId() {
            return this.f29503id;
        }

        public void setId(int i) {
            this.f29503id = i;
        }
    }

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

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }
}

package com.one.cucumber.entity.notification;

import com.one.cucumber.entity.AddressBean;

/* loaded from: classes4.dex */
public class UpBean {
    private AddressBean address;
    private String aliasName;
    private AllCoversBean allCovers;
    private AllJCoversBean allJCovers;
    private String createTime;
    private boolean hasAuthor;
    private String icon;
    private String inviteCode;
    private String movDesc;
    private int movId;
    private String movName;
    private String tag;
    private int type;

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public String getMovDesc() {
        return this.movDesc;
    }

    public void setMovDesc(String str) {
        this.movDesc = str;
    }

    public void setHasAuthor(boolean z) {
        this.hasAuthor = z;
    }

    public boolean isHasAuthor() {
        return this.hasAuthor;
    }

    public String getAliasName() {
        return this.aliasName;
    }

    public void setAliasName(String str) {
        this.aliasName = str;
    }

    public AllCoversBean getAllCovers() {
        return this.allCovers;
    }

    public void setAllCovers(AllCoversBean allCoversBean) {
        this.allCovers = allCoversBean;
    }

    public AllJCoversBean getAllJCovers() {
        return this.allJCovers;
    }

    public void setAllJCovers(AllJCoversBean allJCoversBean) {
        this.allJCovers = allJCoversBean;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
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

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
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
    public static class AllJCoversBean {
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

    public String getTag() {
        return this.tag;
    }

    public void setTag(String str) {
        this.tag = str;
    }
}

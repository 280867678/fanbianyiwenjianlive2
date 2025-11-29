package com.seven.movie.commonservice.lvideo.bean;

public class UpUserStat {
    private Integer attestType;
    private int attestVid;
    private int beLikedCount;
    private String coverAddr;
    private boolean createFlag;
    private int fansCount;
    private int followerCount;
    private String gender;
    private int lLikeCount;
    private int lUploadCount;
    private int lWorksCount;
    private int lbeLikedCount;
    private int likeCount;
    private int postsLikedCount;
    private String signature;
    private boolean svipFlag;
    private int upLevel;
    private int upUid;
    private int uploadCount;
    private int vipType;
    private int worksCount;

    public int getPostsLikedCount() {
        return this.postsLikedCount;
    }

    public void setPostsLikedCount(int i) {
        this.postsLikedCount = i;
    }

    public String getCoverAddr() {
        return this.coverAddr;
    }

    public void setCoverAddr(String str) {
        this.coverAddr = str;
    }

    public int isVipType() {
        return this.vipType;
    }

    public void setVipType(int i) {
        this.vipType = i;
    }

    public String getGender() {
        return this.gender;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public int getUpLevel() {
        return this.upLevel;
    }

    public void setUpLevel(int i) {
        this.upLevel = i;
    }

    public int getAttestType() {
        return this.attestType.intValue();
    }

    public boolean showEditor() {
        Integer num = this.attestType;
        return num != null && num.intValue() == 2;
    }

    public boolean showVerify() {
        Integer num = this.attestType;
        return num != null && num.intValue() == 1;
    }

    public boolean showLouFeng() {
        Integer num = this.attestType;
        return num != null && num.intValue() == 3;
    }

    public void setAttestType(int i) {
        this.attestType = Integer.valueOf(i);
    }

    public int getAttestVid() {
        return this.attestVid;
    }

    public void setAttestVid(int i) {
        this.attestVid = i;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public boolean isSvipFlag() {
        return this.svipFlag;
    }

    public void setSvipFlag(boolean z) {
        this.svipFlag = z;
    }

    public boolean isCreateFlag() {
        return this.createFlag;
    }

    public void setCreateFlag(boolean z) {
        this.createFlag = z;
    }

    public int getlWorksCount() {
        return this.lWorksCount;
    }

    public void setlWorksCount(int i) {
        this.lWorksCount = i;
    }

    public int getlUploadCount() {
        return this.lUploadCount;
    }

    public void setlUploadCount(int i) {
        this.lUploadCount = i;
    }

    public int getlLikeCount() {
        return this.lLikeCount;
    }

    public void setlLikeCount(int i) {
        this.lLikeCount = i;
    }

    public int getlBeLikedCount() {
        return this.lbeLikedCount;
    }

    public void setlBeLikedCount(int i) {
        this.lbeLikedCount = i;
    }

    public int getBeLikedCount() {
        return this.beLikedCount;
    }

    public int getLongAndShortLikeCount() {
        return (this.beLikedCount + this.lbeLikedCount) + this.postsLikedCount;
    }

    public void setBeLikedCount(int i) {
        this.beLikedCount = i;
    }

    public int getFansCount() {
        return this.fansCount;
    }

    public void setFansCount(int i) {
        this.fansCount = i;
    }

    public int getFollowerCount() {
        return this.followerCount;
    }

    public void setFollowerCount(int i) {
        this.followerCount = i;
    }

    public int getLikeCount() {
        return this.likeCount;
    }

    public void setLikeCount(int i) {
        this.likeCount = i;
    }

    public int getUpUid() {
        return this.upUid;
    }

    public void setUpUid(int i) {
        this.upUid = i;
    }

    public int getWorksCount() {
        return this.worksCount;
    }

    public void setWorksCount(int i) {
        this.worksCount = i;
    }

    public int getUploadCount() {
        return this.uploadCount;
    }

    public void setUploadCount(int i) {
        this.uploadCount = i;
    }

    public boolean isShowVip() {
        int i = this.vipType;
        if (!(i == 1 || i == 2 || i == 3 || i == 7)) {
            if (i != 8) {
                return false;
            }
        }
        return true;
    }

    public boolean showVipIcon() {
        int i = this.vipType;
        if (!(i == 1 || i == 2)) {
            if (i != 3) {
                return false;
            }
        }
        return true;
    }

    public boolean showSVipIcon() {
        int i = this.vipType;
        if (i != 7) {
            if (i != 8) {
                return false;
            }
        }
        return true;
    }

    public int getTotalLikeCount() {
        return (this.beLikedCount + this.lbeLikedCount) + this.postsLikedCount;
    }
}

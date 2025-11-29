package com.seven.movie.commondata.entity.rep;

import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public class UpFilePoster {
    private int buyIncomeTotal;
    private int buyPeopleTotal;
    private int canDownload;
    private int commentCount;
    private int duration;
    private int favoritesCount;
    private int freeDuration;
    private String gmtModified;
    private boolean hasBuy;

    /* renamed from: id */
    private int f1822id;
    private int isFree;
    private Map<String, String> m3u8FormatMap;
    private String name;
    private int price;
    private int rotate;
    private int showState;
    private Map<String, String> sizeMap;
    private int totalPlayNum;
    private int type;
    private List<String> typeNameList;
    private UpIdInfoBean upIdInfo;
    private VodImgRsBean vodImgRs;
    private String vodIssuer;
    private int vodIssuerId;
    private String vodNumber;
    private String vodTags;

    public int getFreeDuration() {
        return this.freeDuration;
    }

    public void setFreeDuration(int i) {
        this.freeDuration = i;
    }

    public int getId() {
        return this.f1822id;
    }

    public void setId(int i) {
        this.f1822id = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getTotalPlayNum() {
        return this.totalPlayNum;
    }

    public void setTotalPlayNum(int i) {
        this.totalPlayNum = i;
    }

    public int getFavoritesCount() {
        return this.favoritesCount;
    }

    public void setFavoritesCount(int i) {
        this.favoritesCount = i;
    }

    public int getCommentCount() {
        return this.commentCount;
    }

    public void setCommentCount(int i) {
        this.commentCount = i;
    }

    public VodImgRsBean getVodImgRs() {
        return this.vodImgRs;
    }

    public void setVodImgRs(VodImgRsBean vodImgRsBean) {
        this.vodImgRs = vodImgRsBean;
    }

    public int getIsFree() {
        return this.isFree;
    }

    public void setIsFree(int i) {
        this.isFree = i;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public UpIdInfoBean getUpIdInfo() {
        return this.upIdInfo;
    }

    public void setUpIdInfo(UpIdInfoBean upIdInfoBean) {
        this.upIdInfo = upIdInfoBean;
    }

    public int getVodIssuerId() {
        return this.vodIssuerId;
    }

    public void setVodIssuerId(int i) {
        this.vodIssuerId = i;
    }

    public String getVodIssuer() {
        return this.vodIssuer;
    }

    public void setVodIssuer(String str) {
        this.vodIssuer = str;
    }

    public String getVodNumber() {
        return this.vodNumber;
    }

    public void setVodNumber(String str) {
        this.vodNumber = str;
    }

    public int getCanDownload() {
        return this.canDownload;
    }

    public void setCanDownload(int i) {
        this.canDownload = i;
    }

    public int getBuyPeopleTotal() {
        return this.buyPeopleTotal;
    }

    public void setBuyPeopleTotal(int i) {
        this.buyPeopleTotal = i;
    }

    public int getBuyIncomeTotal() {
        return this.buyIncomeTotal;
    }

    public void setBuyIncomeTotal(int i) {
        this.buyIncomeTotal = i;
    }

    public int getShowState() {
        return this.showState;
    }

    public void setShowState(int i) {
        this.showState = i;
    }

    public String getGmtModified() {
        return this.gmtModified;
    }

    public void setGmtModified(String str) {
        this.gmtModified = str;
    }

    public String getVodTags() {
        return this.vodTags;
    }

    public void setVodTags(String str) {
        this.vodTags = str;
    }

    public Map<String, String> getM3u8FormatMap() {
        return this.m3u8FormatMap;
    }

    public void setM3u8FormatMap(Map<String, String> map) {
        this.m3u8FormatMap = map;
    }

    public Map<String, String> getSizeMap() {
        return this.sizeMap;
    }

    public void setSizeMap(Map<String, String> map) {
        this.sizeMap = map;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public boolean isHasBuy() {
        return this.hasBuy;
    }

    public void setHasBuy(boolean z) {
        this.hasBuy = z;
    }

    public List<String> getTypeNameList() {
        return this.typeNameList;
    }

    public void setTypeNameList(List<String> list) {
        this.typeNameList = list;
    }

    public String getRealPrice() {
        return SessionManager.getDefault().getSessionUser().getBuyRealPrice(this.price);
    }

    /* loaded from: classes10.dex */
    public static class VodImgRsBean {
        private Object cycleLarge;
        private String horizontalLarge;
        private Object verticalLarge;

        public Object getVerticalLarge() {
            return this.verticalLarge;
        }

        public void setVerticalLarge(Object obj) {
            this.verticalLarge = obj;
        }

        public String getHorizontalLarge() {
            return this.horizontalLarge;
        }

        public void setHorizontalLarge(String str) {
            this.horizontalLarge = str;
        }

        public Object getCycleLarge() {
            return this.cycleLarge;
        }

        public void setCycleLarge(Object obj) {
            this.cycleLarge = obj;
        }
    }

    /* loaded from: classes10.dex */
    public static class UpIdInfoBean {
        private boolean createFlag;
        private int relation;
        private String upAvatar;
        private String upName;
        private int upUid;
        private int vipType;

        public int getVipType() {
            return this.vipType;
        }

        public void setVipType(int i) {
            this.vipType = i;
        }

        public int getUserType() {
            return SessionManager.getDefault().getVipType(Integer.valueOf(this.vipType));
        }

        public int getUpUid() {
            return this.upUid;
        }

        public void setUpUid(int i) {
            this.upUid = i;
        }

        public boolean isCreateFlag() {
            return this.createFlag;
        }

        public void setCreateFlag(boolean z) {
            this.createFlag = z;
        }

        public String getUpName() {
            return this.upName;
        }

        public void setUpName(String str) {
            this.upName = str;
        }

        public String getUpAvatar() {
            return this.upAvatar;
        }

        public void setUpAvatar(String str) {
            this.upAvatar = str;
        }

        public int getRelation() {
            return this.relation;
        }

        public void setRelation(int i) {
            this.relation = i;
        }
    }
}

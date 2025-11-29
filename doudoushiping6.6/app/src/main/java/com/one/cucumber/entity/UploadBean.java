package com.one.cucumber.entity;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class UploadBean implements MultiItemEntity, Serializable {
    private AddressBean address;
    private String aliasName;
    private AllCoversBean allCovers;
    private AllJCoversBean allJCovers;
    private boolean check;
    private int clsId;
    private int commentCnt;
    private String content;
    private String cover;
    private Object downCnt;
    private int favorCnt;
    private String gmtCreate;
    private boolean hasDownload;
    private boolean hasFavor;
    private String icon;

    /* renamed from: id */
    private int f29561id;
    private String inviteCode;
    private int isFavoed;
    private int isHot;
    private int isLimit;
    private int isMcn;
    private int isOfficial;
    private int isOriginal;
    private int isUped;
    private int isUper;
    private int isWanghong;
    private int isZhenren;
    private String jCover;
    private String jThumbnail;
    private String mins;
    private String movDesc;
    private int movId;
    private Object movList;
    private String movName;
    private int movPackageId;
    private String movScore;
    private MovSizeBean movSize;
    private String movSnOri;
    private String name;
    private int navId;
    private int playCnt;
    private String playCntStr;
    private String primevalCover;
    private Object relTag;
    private int resourceType;
    private int selectionType;
    private String selector;
    private boolean showCheck;
    private Object size;
    private int squareId;
    private int state;
    private String tag;
    private ArrayList<LabelsBean> tagName;
    private String thumbnail;
    private int topicId;
    private String topicName;
    private Object type;
    private int upState;
    private Object userId;
    private int vipFlag;

    /* loaded from: classes4.dex */
    public static class AllJCoversBean implements Serializable {
    }

    /* loaded from: classes4.dex */
    public static class MovSizeBean implements Serializable {
    }

    public int getIsOfficial() {
        return this.isOfficial;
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

    public String getTopicName() {
        return this.topicName;
    }

    public void setTopicName(String str) {
        this.topicName = str;
    }

    public int getTopicId() {
        return this.topicId;
    }

    public void setTopicId(int i) {
        this.topicId = i;
    }

    public ArrayList<LabelsBean> getTagName() {
        return this.tagName;
    }

    public void setTagName(ArrayList<LabelsBean> arrayList) {
        this.tagName = arrayList;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getSquareId() {
        return this.squareId;
    }

    public void setSquareId(int i) {
        this.squareId = i;
    }

    public boolean isShowCheck() {
        return this.showCheck;
    }

    public void setShowCheck(boolean z) {
        this.showCheck = z;
    }

    public String getjThumbnail() {
        return this.jThumbnail;
    }

    public void setjThumbnail(String str) {
        this.jThumbnail = str;
    }

    public boolean isCheck() {
        return this.check;
    }

    public void setCheck(boolean z) {
        this.check = z;
    }

    public String getjCover() {
        return this.jCover;
    }

    public void setjCover(String str) {
        this.jCover = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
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

    public int getClsId() {
        return this.clsId;
    }

    public void setClsId(int i) {
        this.clsId = i;
    }

    public int getCommentCnt() {
        return this.commentCnt;
    }

    public void setCommentCnt(int i) {
        this.commentCnt = i;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public Object getDownCnt() {
        return this.downCnt;
    }

    public void setDownCnt(Object obj) {
        this.downCnt = obj;
    }

    public int getFavorCnt() {
        return this.favorCnt;
    }

    public void setFavorCnt(int i) {
        this.favorCnt = i;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public boolean isHasDownload() {
        return this.hasDownload;
    }

    public void setHasDownload(boolean z) {
        this.hasDownload = z;
    }

    public boolean isHasFavor() {
        return this.hasFavor;
    }

    public void setHasFavor(boolean z) {
        this.hasFavor = z;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public int getId() {
        return this.f29561id;
    }

    public void setId(int i) {
        this.f29561id = i;
    }

    public String getInviteCode() {
        return this.inviteCode;
    }

    public void setInviteCode(String str) {
        this.inviteCode = str;
    }

    public int getIsFavoed() {
        return this.isFavoed;
    }

    public void setIsFavoed(int i) {
        this.isFavoed = i;
    }

    public int getIsMcn() {
        return this.isMcn;
    }

    public void setIsMcn(int i) {
        this.isMcn = i;
    }

    public int getIsUped() {
        return this.isUped;
    }

    public void setIsUped(int i) {
        this.isUped = i;
    }

    public int getIsUper() {
        return this.isUper;
    }

    public void setIsUper(int i) {
        this.isUper = i;
    }

    public int getIsWanghong() {
        return this.isWanghong;
    }

    public void setIsWanghong(int i) {
        this.isWanghong = i;
    }

    public int getIsZhenren() {
        return this.isZhenren;
    }

    public void setIsZhenren(int i) {
        this.isZhenren = i;
    }

    public String getJCover() {
        return this.jCover;
    }

    public void setJCover(String str) {
        this.jCover = str;
    }

    public String getJThumbnail() {
        return this.jThumbnail;
    }

    public void setJThumbnail(String str) {
        this.jThumbnail = str;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public String getMovDesc() {
        return this.movDesc;
    }

    public void setMovDesc(String str) {
        this.movDesc = str;
    }

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    public Object getMovList() {
        return this.movList;
    }

    public void setMovList(Object obj) {
        this.movList = obj;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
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

    public int getPlayCnt() {
        return this.playCnt;
    }

    public void setPlayCnt(int i) {
        this.playCnt = i;
    }

    public String getPlayCntStr() {
        return this.playCntStr;
    }

    public void setPlayCntStr(String str) {
        this.playCntStr = str;
    }

    public String getPrimevalCover() {
        return this.primevalCover;
    }

    public void setPrimevalCover(String str) {
        this.primevalCover = str;
    }

    public Object getRelTag() {
        return this.relTag;
    }

    public void setRelTag(Object obj) {
        this.relTag = obj;
    }

    public int getResourceType() {
        return this.resourceType;
    }

    public void setResourceType(int i) {
        this.resourceType = i;
    }

    public int getSelectionType() {
        return this.selectionType;
    }

    public void setSelectionType(int i) {
        this.selectionType = i;
    }

    public String getSelector() {
        return this.selector;
    }

    public void setSelector(String str) {
        this.selector = str;
    }

    public Object getSize() {
        return this.size;
    }

    public void setSize(Object obj) {
        this.size = obj;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public Object getType() {
        return this.type;
    }

    public void setType(Object obj) {
        this.type = obj;
    }

    public int getUpState() {
        return this.upState;
    }

    public void setUpState(int i) {
        this.upState = i;
    }

    public Object getUserId() {
        return this.userId;
    }

    public void setUserId(Object obj) {
        this.userId = obj;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        int i = this.resourceType;
        if (i == 1) {
            return 1001;
        }
        if (i == 2) {
            return 1003;
        }
        if (i == 3) {
            return 1002;
        }
        if (i == 4 || i == 5) {
            return 1004;
        }
        if (i == 6) {
            return 1005;
        }
        return i == 10 ? 1006 : -1;
    }

    /* loaded from: classes4.dex */
    public static class AllCoversBean implements Serializable {
        private String horizontal_large;
        private String vertical_large;

        public String getHorizontal_large() {
            return this.horizontal_large;
        }

        public void setHorizontal_large(String str) {
            this.horizontal_large = str;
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

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }
}

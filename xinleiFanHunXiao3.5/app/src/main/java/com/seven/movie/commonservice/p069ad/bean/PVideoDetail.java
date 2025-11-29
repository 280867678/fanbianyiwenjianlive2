package com.seven.movie.commonservice.p069ad.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.StringUtils;
import com.common.use.util.TimeUtils;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.IssueBean;
import com.seven.movie.commonservice.content.bean.TypeBean;
import com.seven.movie.commonservice.content.bean.UpInfop;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.content.bean.VideoPageListBean;
import com.seven.movie.commonservice.content.bean.VideoSize;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.operation.bean.VodTagLog;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.utils.MoneyUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.seven.movie.commonservice.ad.bean.PVideoDetail */
/* loaded from: classes10.dex */
public class PVideoDetail implements Parcelable {
    public static final int BALANCE = 2;
    public static final Parcelable.Creator<PVideoDetail> CREATOR = new Parcelable.Creator<PVideoDetail>() { // from class: com.seven.movie.commonservice.ad.bean.PVideoDetail.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PVideoDetail createFromParcel(Parcel parcel) {
            return new PVideoDetail(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PVideoDetail[] newArray(int i) {
            return new PVideoDetail[i];
        }
    };
    public static final int FREE = 0;
    public static final int VIP = 1;
    private int buyIncomeTotal;
    private int buyPeopleTotal;
    private boolean canDownload;
    private boolean canPlay;
    private int chineseSubtitle;
    private int commentCount;
    private String defaultSharpness;
    private String director;
    private Double doubanScore;
    private int duration;
    private List<VideoListBean> episodeList;
    private int episodeState;
    private List<VideoPageListBean> episodeTabList;
    private int episodeTotalCount;
    private int episodeUploadCount;
    private int favoritesCount;
    private ArrayList<PActress> femaleList;
    private String freeAddr;
    private Integer gameRandomWeight;
    private HeaderVodInfo headerVodInfo;
    private long howTimeShow;

    /* renamed from: id */
    private int f1900id;
    private String intro;
    private boolean isDownload;
    private int isFree;
    private boolean isHasLike;
    private boolean isHasNoLike;
    private boolean isLike;
    private int isMosaic;
    private IssueBean issueResult;
    private String issuerTime;
    private String lastPeriod;
    private int likeNum;
    private VideoType m3u8FormatMap;
    private String name;
    private boolean needPay;
    private int noLikeNum;
    private String playDetail;
    private String playInsert;
    private String playPause;
    private int position;
    private String previewGif;
    private PPreview previewJpg;
    private int price;
    private String shareHtmlAddr;
    private int showType;
    private VideoSize sizeMap;
    private String staring;
    private boolean subscription;
    private boolean thirdpartyVideoRecommandList;
    private int totalPlayNum;
    private int type;
    private ArrayList<TypeBean> typeList;
    private String upAddr;
    private int upId;
    private UpInfop upIdInfo;
    private String upName;
    private int upTimeStr;
    private VodImgRsBean vodImgRs;
    private String vodIssuer;
    private String vodNumber;
    private ArrayList<String> vodTagList;
    private PVideoAddr.ThumbnailBean vodThumbnailRs;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public IssueBean getIssueResult() {
        return this.issueResult;
    }

    public boolean isAuthor() {
        UpInfop upInfop = this.upIdInfo;
        return upInfop != null && upInfop.getUpUid() == SessionManager.getDefault().getUserId();
    }

    public int getAuthorUserId() {
        UpInfop upInfop = this.upIdInfo;
        if (upInfop == null) {
            return -1;
        }
        return upInfop.getUpUid();
    }

    public void setIssueResult(IssueBean issueBean) {
        this.issueResult = issueBean;
    }

    public boolean isThirdpartyVideoRecommandList() {
        return this.thirdpartyVideoRecommandList;
    }

    public void setThirdpartyVideoRecommandList(boolean z) {
        this.thirdpartyVideoRecommandList = z;
    }

    public int getBuyIncomeTotal() {
        return this.buyIncomeTotal;
    }

    public void setBuyIncomeTotal(int i) {
        this.buyIncomeTotal = i;
    }

    public int getBuyPeopleTotal() {
        return this.buyPeopleTotal;
    }

    public void setBuyPeopleTotal(int i) {
        this.buyPeopleTotal = i;
    }

    public boolean isCanDownload() {
        return this.canDownload;
    }

    public void setCanDownload(boolean z) {
        this.canDownload = z;
    }

    public UpInfop getUpIdInfo() {
        return this.upIdInfo;
    }

    public void setUpIdInfo(UpInfop upInfop) {
        this.upIdInfo = upInfop;
    }

    public int getPrice() {
        return this.price;
    }

    public String getRealPrice() {
        return MoneyUtils.getRealMoneyCent(this.price);
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public Integer getGameRandomWeight() {
        return this.gameRandomWeight;
    }

    public void setGameRandomWeight(Integer num) {
        this.gameRandomWeight = num;
    }

    public boolean isNeedPay() {
        return this.needPay;
    }

    public void setNeedPay(boolean z) {
        this.needPay = z;
    }

    public long getHowTimeShow() {
        return this.howTimeShow;
    }

    public void setHowTimeShow(long j) {
        this.howTimeShow = j;
    }

    public int getId() {
        return this.f1900id;
    }

    public void setId(int i) {
        this.f1900id = i;
    }

    public int getUpTimeStr() {
        return this.upTimeStr;
    }

    public void setUpTimeStr(int i) {
        this.upTimeStr = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public VodImgRsBean getVodImgRs() {
        return this.vodImgRs;
    }

    public void setVodImgRs(VodImgRsBean vodImgRsBean) {
        this.vodImgRs = vodImgRsBean;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getVideoDuration() {
        return TimeUtils.stringForTime(this.duration * 1000);
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getChineseSubtitle() {
        return this.chineseSubtitle;
    }

    public void setChineseSubtitle(int i) {
        this.chineseSubtitle = i;
    }

    public int getIsMosaic() {
        return this.isMosaic;
    }

    public void setIsMosaic(int i) {
        this.isMosaic = i;
    }

    public String getVodNumber() {
        return this.vodNumber;
    }

    public void setVodNumber(String str) {
        this.vodNumber = str;
    }

    public String getIssuerTime() {
        return this.issuerTime;
    }

    public void setIssuerTime(String str) {
        this.issuerTime = str;
    }

    public int isIsFree() {
        return this.isFree;
    }

    public void setIsFree(int i) {
        this.isFree = i;
    }

    public boolean isIsLike() {
        return this.isLike;
    }

    public void setIsLike(boolean z) {
        this.isLike = z;
    }

    public ArrayList<PActress> getFemaleList() {
        return this.femaleList;
    }

    public void setFemaleList(ArrayList<PActress> arrayList) {
        this.femaleList = arrayList;
    }

    public int getShowType() {
        return this.showType;
    }

    public void setShowType(int i) {
        this.showType = i;
    }

    public String getVodIssuer() {
        return this.vodIssuer;
    }

    public void setVodIssuer(String str) {
        this.vodIssuer = str;
    }

    public ArrayList<TypeBean> getTypeList() {
        return this.typeList;
    }

    public void setTypeList(ArrayList<TypeBean> arrayList) {
        this.typeList = arrayList;
    }

    public ArrayList<String> getVodTagList() {
        return this.vodTagList;
    }

    public void setVodTagList(ArrayList<String> arrayList) {
        this.vodTagList = arrayList;
    }

    public String getShareHtmlAddr() {
        return StringUtils.emptyString(this.shareHtmlAddr);
    }

    public void setShareHtmlAddr(String str) {
        this.shareHtmlAddr = str;
    }

    public boolean isIsDownload() {
        return this.isDownload;
    }

    public void setCanPlay(boolean z) {
        this.canPlay = z;
    }

    public boolean isCanPlay() {
        return this.canPlay;
    }

    public void setIsDownload(boolean z) {
        this.isDownload = z;
    }

    public VideoType getM3u8FormatMap() {
        return this.m3u8FormatMap;
    }

    public void setM3u8FormatMap(VideoType videoType) {
        this.m3u8FormatMap = videoType;
    }

    public PVideoAddr.ThumbnailBean getVodThumbnailRs() {
        return this.vodThumbnailRs;
    }

    public void setVodThumbnailRs(PVideoAddr.ThumbnailBean thumbnailBean) {
        this.vodThumbnailRs = thumbnailBean;
    }

    public VideoSize getSizeMap() {
        return this.sizeMap;
    }

    public void setSizeMap(VideoSize videoSize) {
        this.sizeMap = videoSize;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public PPreview getPreviewJpg() {
        return this.previewJpg;
    }

    public void setPreviewJpg(PPreview pPreview) {
        this.previewJpg = pPreview;
    }

    public int getTotalPlayNum() {
        return this.totalPlayNum;
    }

    public void setTotalPlayNum(int i) {
        this.totalPlayNum = i;
    }

    public boolean isHasLike() {
        return this.isHasLike;
    }

    public void setHasLike(boolean z) {
        this.isHasLike = z;
    }

    public boolean isHasNoLike() {
        return this.isHasNoLike;
    }

    public void setHasNoLike(boolean z) {
        this.isHasNoLike = z;
    }

    public int getLikeNum() {
        return this.likeNum;
    }

    public void setLikeNum(int i) {
        this.likeNum = i;
    }

    public int getNoLikeNum() {
        return this.noLikeNum;
    }

    public void setNoLikeNum(int i) {
        this.noLikeNum = i;
    }

    public String getPlayDetail() {
        return this.playDetail;
    }

    public void setPlayDetail(String str) {
        this.playDetail = str;
    }

    public String getPlayInsert() {
        return this.playInsert;
    }

    public void setPlayInsert(String str) {
        this.playInsert = str;
    }

    public String getPlayPause() {
        return this.playPause;
    }

    public void setPlayPause(String str) {
        this.playPause = str;
    }

    public String getPreviewGif() {
        return this.previewGif;
    }

    public void setPreviewGif(String str) {
        this.previewGif = str;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public HeaderVodInfo getHeaderVodInfo() {
        return this.headerVodInfo;
    }

    public void setHeaderVodInfo(HeaderVodInfo headerVodInfo) {
        this.headerVodInfo = headerVodInfo;
    }

    public String getDirector() {
        return this.director;
    }

    public void setDirector(String str) {
        this.director = str;
    }

    public Double getDoubanScore() {
        return this.doubanScore;
    }

    public void setDoubanScore(Double d) {
        this.doubanScore = d;
    }

    public List<VideoListBean> getEpisodeList() {
        return this.episodeList;
    }

    public void setEpisodeList(List<VideoListBean> list) {
        this.episodeList = list;
    }

    public int getEpisodeState() {
        return this.episodeState;
    }

    public void setEpisodeState(int i) {
        this.episodeState = i;
    }

    public List<VideoPageListBean> getEpisodeTabList() {
        return this.episodeTabList;
    }

    public void setEpisodeTabList(List<VideoPageListBean> list) {
        this.episodeTabList = list;
    }

    public int getEpisodeTotalCount() {
        return this.episodeTotalCount;
    }

    public void setEpisodeTotalCount(int i) {
        this.episodeTotalCount = i;
    }

    public int getEpisodeUploadCount() {
        return this.episodeUploadCount;
    }

    public void setEpisodeUploadCount(int i) {
        this.episodeUploadCount = i;
    }

    public String getLastPeriod() {
        return this.lastPeriod;
    }

    public void setLastPeriod(String str) {
        this.lastPeriod = str;
    }

    public String getStaring() {
        return this.staring;
    }

    public void setStaring(String str) {
        this.staring = str;
    }

    public int getUpId() {
        return this.upId;
    }

    public void setUpId(int i) {
        this.upId = i;
    }

    public String getUpAddr() {
        return this.upAddr;
    }

    public void setUpAddr(String str) {
        this.upAddr = str;
    }

    public String getUpName() {
        return this.upName;
    }

    public void setUpName(String str) {
        this.upName = str;
    }

    public boolean isSubscription() {
        return this.subscription;
    }

    public void setSubscription(boolean z) {
        this.subscription = z;
    }

    public String getFreeUrl() {
        return this.freeAddr;
    }

    public void setFreeUrl(String str) {
        this.freeAddr = str;
    }

    public String getDefaultSharpness() {
        return this.defaultSharpness;
    }

    public void setDefaultSharpness(String str) {
        this.defaultSharpness = str;
    }

    public int getIsFree() {
        return this.isFree;
    }

    public boolean isLike() {
        return this.isLike;
    }

    public void setLike(boolean z) {
        this.isLike = z;
    }

    public boolean isDownload() {
        return this.isDownload;
    }

    public void setDownload(boolean z) {
        this.isDownload = z;
    }

    public String getFreeAddr() {
        return this.freeAddr;
    }

    public void setFreeAddr(String str) {
        this.freeAddr = str;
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

    public boolean isNeedDeductTimes() {
        return !SessionManager.getDefault().getSessionUser().isViewNoLimit() && !this.canPlay && this.needPay;
    }

    /* renamed from: com.seven.movie.commonservice.ad.bean.PVideoDetail$VodImgRsBean */
    /* loaded from: classes10.dex */
    public static class VodImgRsBean implements Parcelable {
        public static final Parcelable.Creator<VodImgRsBean> CREATOR = new Parcelable.Creator<VodImgRsBean>() { // from class: com.seven.movie.commonservice.ad.bean.PVideoDetail.VodImgRsBean.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public VodImgRsBean createFromParcel(Parcel parcel) {
                return new VodImgRsBean(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public VodImgRsBean[] newArray(int i) {
                return new VodImgRsBean[i];
            }
        };
        private String horizontalLarge;
        private String horizontalPath;
        private String verticalLarge;
        private String verticallyPath;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getHorizontalPath() {
            return this.horizontalPath;
        }

        public void setHorizontalPath(String str) {
            this.horizontalPath = str;
        }

        public String getVerticallyPath() {
            return this.verticallyPath;
        }

        public void setVerticallyPath(String str) {
            this.verticallyPath = str;
        }

        public String getVerticalLarge() {
            return this.verticalLarge;
        }

        public void setVerticalLarge(String str) {
            this.verticalLarge = str;
        }

        public String getHorizontalLarge() {
            return this.horizontalLarge;
        }

        public void setHorizontalLarge(String str) {
            this.horizontalLarge = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.verticalLarge);
            parcel.writeString(this.horizontalLarge);
            parcel.writeString(this.horizontalPath);
            parcel.writeString(this.verticallyPath);
        }

        public VodImgRsBean() {
        }

        protected VodImgRsBean(Parcel parcel) {
            this.verticalLarge = parcel.readString();
            this.horizontalLarge = parcel.readString();
            this.horizontalPath = parcel.readString();
            this.verticallyPath = parcel.readString();
        }
    }

    /* renamed from: com.seven.movie.commonservice.ad.bean.PVideoDetail$HeaderVodInfo */
    /* loaded from: classes10.dex */
    public static class HeaderVodInfo implements Parcelable {
        public static final Parcelable.Creator<HeaderVodInfo> CREATOR = new Parcelable.Creator<HeaderVodInfo>() { // from class: com.seven.movie.commonservice.ad.bean.PVideoDetail.HeaderVodInfo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public HeaderVodInfo createFromParcel(Parcel parcel) {
                return new HeaderVodInfo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public HeaderVodInfo[] newArray(int i) {
                return new HeaderVodInfo[i];
            }
        };
        private int vodHeaderDuration;
        private String vodHeaderSize;
        private String vodHeaderUrl;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getVodHeaderDuration() {
            return this.vodHeaderDuration;
        }

        public void setVodHeaderDuration(int i) {
            this.vodHeaderDuration = i;
        }

        public String getVodHeaderSize() {
            return this.vodHeaderSize;
        }

        public void setVodHeaderSize(String str) {
            this.vodHeaderSize = str;
        }

        public String getVodHeaderUrl() {
            return this.vodHeaderUrl;
        }

        public void setVodHeaderUrl(String str) {
            this.vodHeaderUrl = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.vodHeaderDuration);
            parcel.writeString(this.vodHeaderSize);
            parcel.writeString(this.vodHeaderUrl);
        }

        public HeaderVodInfo() {
        }

        protected HeaderVodInfo(Parcel parcel) {
            this.vodHeaderDuration = parcel.readInt();
            this.vodHeaderSize = parcel.readString();
            this.vodHeaderUrl = parcel.readString();
        }
    }

    public String getImgUrl() {
        String horizontalLarge = this.vodImgRs.getHorizontalLarge();
        return StringUtils.isEmpty(horizontalLarge) ? this.vodImgRs.getVerticalLarge() : horizontalLarge;
    }

    public boolean showPreviewJpg() {
        return this.previewJpg != null;
    }

    public boolean isPaidVideo() {
        return !isCanPlay() && isIsFree() == 2 && getPrice() > 0;
    }

    public PlayLog toPlayLog(long j, long j2, String str) {
        PlayLog playLog = new PlayLog();
        playLog.setPlayTime(j / 1000);
        playLog.setVodType(0);
        playLog.setTagList(getTagList());
        playLog.setVodId(this.f1900id);
        playLog.setSearchKey(str);
        playLog.setStartTime(j2 / 1000);
        playLog.setVodDuration(getDuration());
        return playLog;
    }

    public ArrayList<VodTagLog> getTagList() {
        ArrayList<TypeBean> arrayList = this.typeList;
        if (arrayList == null || arrayList.size() <= 0) {
            return new ArrayList<>();
        }
        ArrayList<VodTagLog> arrayList2 = new ArrayList<>();
        for (int i = 0; i < this.typeList.size(); i++) {
            arrayList2.add(new VodTagLog(this.typeList.get(i).getId(), this.typeList.get(i).getName()));
        }
        return arrayList2;
    }

    public String toString() {
        return "PVideoDetail{id=" + this.f1900id + ", upTimeStr=" + this.upTimeStr + ", name='" + this.name + "', type=" + this.type + ", vodImgRs=" + this.vodImgRs + ", duration=" + this.duration + ", chineseSubtitle=" + this.chineseSubtitle + ", isMosaic=" + this.isMosaic + ", vodNumber='" + this.vodNumber + "', issuerTime='" + this.issuerTime + "', isFree=" + this.isFree + ", isLike=" + this.isLike + ", femaleList=" + this.femaleList + ", showType=" + this.showType + ", vodIssuer='" + this.vodIssuer + "', typeList=" + this.typeList + ", vodTagList=" + this.vodTagList + ", shareHtmlAddr='" + this.shareHtmlAddr + "', isDownload=" + this.isDownload + ", m3u8FormatMap=" + this.m3u8FormatMap + ", intro='" + this.intro + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1900id);
        parcel.writeInt(this.upTimeStr);
        parcel.writeString(this.name);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.vodImgRs, i);
        parcel.writeInt(this.duration);
        parcel.writeInt(this.chineseSubtitle);
        parcel.writeInt(this.isMosaic);
        parcel.writeString(this.vodNumber);
        parcel.writeString(this.issuerTime);
        parcel.writeInt(this.isFree);
        parcel.writeByte(this.isLike ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.femaleList);
        parcel.writeInt(this.showType);
        parcel.writeString(this.vodIssuer);
        parcel.writeList(this.typeList);
        parcel.writeStringList(this.vodTagList);
        parcel.writeString(this.shareHtmlAddr);
        parcel.writeByte(this.isDownload ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.m3u8FormatMap, i);
        parcel.writeParcelable(this.vodThumbnailRs, i);
        parcel.writeParcelable(this.sizeMap, i);
        parcel.writeString(this.intro);
        parcel.writeByte(this.canPlay ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.previewJpg, i);
        parcel.writeLong(this.howTimeShow);
        parcel.writeInt(this.totalPlayNum);
        parcel.writeByte(this.isHasLike ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isHasNoLike ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.likeNum);
        parcel.writeInt(this.noLikeNum);
        parcel.writeString(this.playDetail);
        parcel.writeString(this.playInsert);
        parcel.writeString(this.playPause);
        parcel.writeString(this.previewGif);
        parcel.writeInt(this.position);
        parcel.writeParcelable(this.headerVodInfo, i);
        parcel.writeByte(this.needPay ? (byte) 1 : (byte) 0);
        parcel.writeString(this.director);
        parcel.writeValue(this.doubanScore);
        parcel.writeList(this.episodeList);
        parcel.writeInt(this.episodeState);
        parcel.writeTypedList(this.episodeTabList);
        parcel.writeInt(this.episodeTotalCount);
        parcel.writeInt(this.episodeUploadCount);
        parcel.writeString(this.lastPeriod);
        parcel.writeString(this.staring);
        parcel.writeInt(this.upId);
        parcel.writeString(this.upAddr);
        parcel.writeString(this.upName);
        parcel.writeByte(this.subscription ? (byte) 1 : (byte) 0);
        parcel.writeString(this.freeAddr);
        parcel.writeValue(this.gameRandomWeight);
        parcel.writeInt(this.price);
        parcel.writeParcelable(this.upIdInfo, i);
        parcel.writeInt(this.buyIncomeTotal);
        parcel.writeInt(this.buyPeopleTotal);
        parcel.writeByte(this.canDownload ? (byte) 1 : (byte) 0);
        parcel.writeString(this.defaultSharpness);
        parcel.writeInt(this.favoritesCount);
    }

    public PVideoDetail() {
    }

    protected PVideoDetail(Parcel parcel) {
        this.f1900id = parcel.readInt();
        this.upTimeStr = parcel.readInt();
        this.name = parcel.readString();
        this.type = parcel.readInt();
        this.vodImgRs = (VodImgRsBean) parcel.readParcelable(VodImgRsBean.class.getClassLoader());
        this.duration = parcel.readInt();
        this.chineseSubtitle = parcel.readInt();
        this.isMosaic = parcel.readInt();
        this.vodNumber = parcel.readString();
        this.issuerTime = parcel.readString();
        this.isFree = parcel.readInt();
        boolean z = true;
        this.isLike = parcel.readByte() != 0;
        this.femaleList = parcel.createTypedArrayList(PActress.CREATOR);
        this.showType = parcel.readInt();
        this.vodIssuer = parcel.readString();
        this.typeList = new ArrayList<>();
        parcel.readList(this.typeList, TypeBean.class.getClassLoader());
        this.vodTagList = parcel.createStringArrayList();
        this.shareHtmlAddr = parcel.readString();
        this.isDownload = parcel.readByte() != 0;
        this.m3u8FormatMap = (VideoType) parcel.readParcelable(VideoType.class.getClassLoader());
        this.vodThumbnailRs = (PVideoAddr.ThumbnailBean) parcel.readParcelable(PVideoAddr.ThumbnailBean.class.getClassLoader());
        this.sizeMap = (VideoSize) parcel.readParcelable(VideoSize.class.getClassLoader());
        this.intro = parcel.readString();
        this.canPlay = parcel.readByte() != 0;
        this.previewJpg = (PPreview) parcel.readParcelable(PPreview.class.getClassLoader());
        this.howTimeShow = parcel.readLong();
        this.totalPlayNum = parcel.readInt();
        this.isHasLike = parcel.readByte() != 0;
        this.isHasNoLike = parcel.readByte() != 0;
        this.likeNum = parcel.readInt();
        this.noLikeNum = parcel.readInt();
        this.playDetail = parcel.readString();
        this.playInsert = parcel.readString();
        this.playPause = parcel.readString();
        this.previewGif = parcel.readString();
        this.position = parcel.readInt();
        this.headerVodInfo = (HeaderVodInfo) parcel.readParcelable(HeaderVodInfo.class.getClassLoader());
        this.needPay = parcel.readByte() != 0;
        this.director = parcel.readString();
        this.doubanScore = (Double) parcel.readValue(Double.class.getClassLoader());
        this.episodeList = new ArrayList();
        parcel.readList(this.episodeList, VideoListBean.class.getClassLoader());
        this.episodeState = parcel.readInt();
        this.episodeTabList = parcel.createTypedArrayList(VideoPageListBean.CREATOR);
        this.episodeTotalCount = parcel.readInt();
        this.episodeUploadCount = parcel.readInt();
        this.lastPeriod = parcel.readString();
        this.staring = parcel.readString();
        this.upId = parcel.readInt();
        this.upAddr = parcel.readString();
        this.upName = parcel.readString();
        this.subscription = parcel.readByte() != 0;
        this.freeAddr = parcel.readString();
        this.gameRandomWeight = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.price = parcel.readInt();
        this.upIdInfo = (UpInfop) parcel.readParcelable(UpInfop.class.getClassLoader());
        this.buyIncomeTotal = parcel.readInt();
        this.buyPeopleTotal = parcel.readInt();
        this.canDownload = parcel.readByte() == 0 ? false : z;
        this.defaultSharpness = parcel.readString();
        this.favoritesCount = parcel.readInt();
    }
}

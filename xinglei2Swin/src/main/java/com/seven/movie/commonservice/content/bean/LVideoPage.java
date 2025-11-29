package com.seven.movie.commonservice.content.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.operation.bean.VodTagLog;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Typography;

public class LVideoPage implements Parcelable {
    public static final int CANNOT_DOWNLOAD = 0;
    public static final int CAN_DOWNLOAD = 1;
    public static final Creator<LVideoPage> CREATOR = new Creator<LVideoPage>() {
        public LVideoPage createFromParcel(Parcel parcel) {
            return new LVideoPage(parcel);
        }

        public LVideoPage[] newArray(int i) {
            return new LVideoPage[i];
        }
    };
    public static final int STATE_AUDITING = 1;
    public static final int STATE_AUDIT_FAIL = 2;
    public static final int STATE_OFF_SALE = 4;
    public static final int STATE_ON_SALE = 3;
    private String auditFailedReason;
    private String auditState;
    private int buyIncomeTotal;
    private int buyPeopleTotal;
    private int canDownload;
    private int commentCount;
    private int count;
    private String coverAddr;
    private String dimension;
    private String feeType;
    private int fullDuration;
    private Boolean hasPlay;
    private int id;
    private String ipfsPlayAddr;
    private boolean isErrorId = false;
    private int isLike;
    private boolean isSelect;
    private int isTop;
    private int likeCount;
    private int limitTime;
    private VideoType m3u8FormatMap;
    private PBootADs pBootADs;
    private String playAddr;
    private int price;
    private String reviewName;
    private int rotate;
    private int shareCount;
    private int showState;
    private VideoSize sizeMap;
    private String title;
    private ShortAuthorRep upUser;
    private List<VodTagMapsBean> vodTagMaps = new ArrayList();

    public static class VodTagMapsBean implements Parcelable {
        public static final Creator<VodTagMapsBean> CREATOR = new Creator<VodTagMapsBean>() {
            public VodTagMapsBean createFromParcel(Parcel parcel) {
                return new VodTagMapsBean(parcel);
            }

            public VodTagMapsBean[] newArray(int i) {
                return new VodTagMapsBean[i];
            }
        };
        private int id;
        private String name;

        public int describeContents() {
            return 0;
        }

        protected VodTagMapsBean(Parcel parcel) {
            this.id = parcel.readInt();
            this.name = parcel.readString();
        }

        public int getId() {
            return this.id;
        }

        public void setId(int i) {
            this.id = i;
        }

        public String getName() {
            return StringUtils.emptyString(this.name);
        }

        public void setName(String str) {
            this.name = str;
        }

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.id);
            parcel.writeString(this.name);
        }
    }

    public int describeContents() {
        return 0;
    }

    public boolean isErrorId() {
        return this.isErrorId;
    }

    public void setErrorId(boolean z) {
        this.isErrorId = z;
    }

    public boolean isTop() {
        return this.isTop == 1;
    }

    public void setTop(int i) {
        this.isTop = i;
    }

    public String getAuditFailedReason() {
        return this.auditFailedReason;
    }

    public void setAuditFailedReason(String str) {
        this.auditFailedReason = str;
    }

    public String getAuditState() {
        return this.auditState;
    }

    public void setAuditState(String str) {
        this.auditState = str;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public Boolean isHasPlay() {
        return this.hasPlay;
    }

    public void setHasPlay(Boolean bool) {
        this.hasPlay = bool;
    }

    public boolean isPaidVideo() {
        if (this.upUser == null) {
            return false;
        }
        if (!"balance".equals(getFeeType()) || this.upUser.getUpId() == SessionManager.getDefault().getSessionUser().getUserId() || this.fullDuration <= 10) {
            return false;
        }
        return true;
    }

    public PBootADs getpBootADs() {
        return this.pBootADs;
    }

    public void setpBootADs(PBootADs pBootADs) {
        this.pBootADs = pBootADs;
    }

    public VideoType getM3u8FormatMap() {
        return this.m3u8FormatMap;
    }

    public void setM3u8FormatMap(VideoType videoType) {
        this.m3u8FormatMap = videoType;
    }

    public VideoSize getSizeMap() {
        return this.sizeMap;
    }

    public void setSizeMap(VideoSize videoSize) {
        this.sizeMap = videoSize;
    }

    public String getPlayAddr() {
        return this.playAddr;
    }

    public void setPlayAddr(String str) {
        this.playAddr = str;
    }

    public String getIpfsPlayAddr() {
        return this.ipfsPlayAddr;
    }

    public void setIpfsPlayAddr(String str) {
        this.ipfsPlayAddr = str;
    }

    public String getDimension() {
        return this.dimension;
    }

    public void setDimension(String str) {
        this.dimension = str;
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

    public int getCommentCount() {
        return this.commentCount;
    }

    public void setCommentCount(int i) {
        this.commentCount = i;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public String getCoverAddr() {
        return this.coverAddr;
    }

    public void setCoverAddr(String str) {
        this.coverAddr = str;
    }

    public String getFeeType() {
        return StringUtils.emptyString(this.feeType);
    }

    public void setFeeType(String str) {
        this.feeType = str;
    }

    public int getFullDuration() {
        return this.fullDuration;
    }

    public void setFullDuration(int i) {
        this.fullDuration = i;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public int getIsLike() {
        return this.isLike;
    }

    public void setIsLike(int i) {
        this.isLike = i;
    }

    public int getLikeCount() {
        return this.likeCount;
    }

    public void setLikeCount(int i) {
        this.likeCount = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public ShortAuthorRep getUpUser() {
        return this.upUser;
    }

    public void setUpUser(ShortAuthorRep shortAuthorRep) {
        this.upUser = shortAuthorRep;
    }

    public List<VodTagMapsBean> getVodTagMaps() {
        return this.vodTagMaps;
    }

    public void setVodTagMaps(List<VodTagMapsBean> list) {
        this.vodTagMaps = list;
    }

    public boolean isLike() {
        return this.isLike == 1;
    }

    public void unLick() {
        this.isLike = 0;
    }

    public void like() {
        this.isLike = 1;
    }

    public int getShowState() {
        return this.showState;
    }

    public void setShowState(int i) {
        this.showState = i;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public int getCanDownload() {
        return this.canDownload;
    }

    public void setCanDownload(int i) {
        this.canDownload = i;
    }

    public int getShareCount() {
        return this.shareCount;
    }

    public void setShareCount(int i) {
        this.shareCount = i;
    }

    public String getReviewName() {
        return this.reviewName;
    }

    public void setReviewName(String str) {
        this.reviewName = str;
    }

    public int getLimitTime() {
        return this.limitTime;
    }

    public void setLimitTime(int i) {
        this.limitTime = i;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public PlayLog toPlayLog(long j, long j2, String str) {
        PlayLog playLog = new PlayLog();
        playLog.setVodId(this.id);
        playLog.setSearchKey(StringUtils.emptyString(str));
        playLog.setVodType(1);
        playLog.setPlayTime(j / 1000);
        playLog.setTagList(getTagList());
        playLog.setStartTime(j2 / 1000);
        playLog.setVodDuration(this.fullDuration);
        return playLog;
    }

    public ArrayList<VodTagLog> getTagList() {
        List list = this.vodTagMaps;
        if (list == null || list.size() <= 0) {
            return new ArrayList();
        }
        ArrayList<VodTagLog> arrayList = new ArrayList();
        for (int i = 0; i < this.vodTagMaps.size(); i++) {
            arrayList.add(new VodTagLog(((VodTagMapsBean) this.vodTagMaps.get(i)).getId(), ((VodTagMapsBean) this.vodTagMaps.get(i)).getName()));
        }
        return arrayList;
    }

    public boolean isShowPrice() {
        return this.feeType.equals("balance") && this.price > 0;
    }

    public String getState() {
        int i = this.showState;
        if (i == 1) {
            return "审核中";
        }
        if (i == 2) {
            return "审核不通过";
        }
        if (i != 3) {
            return i != 4 ? "" : "已下架";
        } else {
            return "上架中";
        }
    }

    public boolean isUploadByYourself() {
        ShortAuthorRep shortAuthorRep = this.upUser;
        return shortAuthorRep != null && shortAuthorRep.getUpId() == SessionManager.getDefault().getUserId();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.commentCount);
        parcel.writeInt(this.count);
        parcel.writeString(this.coverAddr);
        parcel.writeString(this.feeType);
        parcel.writeInt(this.fullDuration);
        parcel.writeInt(this.id);
        parcel.writeInt(this.isLike);
        parcel.writeInt(this.likeCount);
        parcel.writeString(this.title);
        parcel.writeInt(this.showState);
        parcel.writeInt(this.price);
        parcel.writeInt(this.canDownload);
        parcel.writeInt(this.shareCount);
        parcel.writeParcelable(this.upUser, i);
        parcel.writeTypedList(this.vodTagMaps);
        parcel.writeString(this.playAddr);
        parcel.writeString(this.ipfsPlayAddr);
        parcel.writeString(this.dimension);
        parcel.writeInt(this.buyPeopleTotal);
        parcel.writeInt(this.buyIncomeTotal);
        parcel.writeString(this.reviewName);
        parcel.writeInt(this.limitTime);
        parcel.writeInt(this.rotate);
        parcel.writeParcelable(this.m3u8FormatMap, i);
        parcel.writeParcelable(this.sizeMap, i);
    }

    protected LVideoPage(Parcel parcel) {
        this.commentCount = parcel.readInt();
        this.count = parcel.readInt();
        this.coverAddr = parcel.readString();
        this.feeType = parcel.readString();
        this.fullDuration = parcel.readInt();
        this.id = parcel.readInt();
        this.isLike = parcel.readInt();
        this.likeCount = parcel.readInt();
        this.title = parcel.readString();
        this.showState = parcel.readInt();
        this.price = parcel.readInt();
        this.canDownload = parcel.readInt();
        this.shareCount = parcel.readInt();
        this.upUser = (ShortAuthorRep) parcel.readParcelable(ShortAuthorRep.class.getClassLoader());
        this.vodTagMaps = parcel.createTypedArrayList(VodTagMapsBean.CREATOR);
        this.playAddr = parcel.readString();
        this.ipfsPlayAddr = parcel.readString();
        this.dimension = parcel.readString();
        this.buyPeopleTotal = parcel.readInt();
        this.buyIncomeTotal = parcel.readInt();
        this.reviewName = parcel.readString();
        this.limitTime = parcel.readInt();
        this.rotate = parcel.readInt();
        this.m3u8FormatMap = (VideoType) parcel.readParcelable(VideoType.class.getClassLoader());
        this.sizeMap = (VideoSize) parcel.readParcelable(VideoSize.class.getClassLoader());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"commentCount\":");
        stringBuilder.append(this.commentCount);
        stringBuilder.append(",\"count\":");
        stringBuilder.append(this.count);
        stringBuilder.append(",\"coverAddr\":\"");
        stringBuilder.append(this.coverAddr);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"feeType\":\"");
        stringBuilder.append(this.feeType);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"fullDuration\":");
        stringBuilder.append(this.fullDuration);
        stringBuilder.append(",\"id\":");
        stringBuilder.append(this.id);
        stringBuilder.append(",\"isLike\":");
        stringBuilder.append(this.isLike);
        stringBuilder.append(",\"likeCount\":");
        stringBuilder.append(this.likeCount);
        stringBuilder.append(",\"title\":\"");
        stringBuilder.append(this.title);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"showState\":");
        stringBuilder.append(this.showState);
        stringBuilder.append(",\"price\":");
        stringBuilder.append(this.price);
        stringBuilder.append(",\"canDownload\":");
        stringBuilder.append(this.canDownload);
        stringBuilder.append(",\"shareCount\":");
        stringBuilder.append(this.shareCount);
        stringBuilder.append(",\"upUser\":");
        stringBuilder.append(this.upUser);
        stringBuilder.append(",\"vodTagMaps\":");
        stringBuilder.append(this.vodTagMaps);
        stringBuilder.append(",\"playAddr\":\"");
        stringBuilder.append(this.playAddr);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"ipfsPlayAddr\":\"");
        stringBuilder.append(this.ipfsPlayAddr);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"dimension\":\"");
        stringBuilder.append(this.dimension);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"buyPeopleTotal\":");
        stringBuilder.append(this.buyPeopleTotal);
        stringBuilder.append(",\"buyIncomeTotal\":");
        stringBuilder.append(this.buyIncomeTotal);
        stringBuilder.append(",\"reviewName\":\"");
        stringBuilder.append(this.reviewName);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"limitTime\":");
        stringBuilder.append(this.limitTime);
        stringBuilder.append(",\"rotate\":");
        stringBuilder.append(this.rotate);
        stringBuilder.append(",\"m3u8FormatMap\":");
        stringBuilder.append(this.m3u8FormatMap);
        stringBuilder.append(",\"sizeMap\":");
        stringBuilder.append(this.sizeMap);
        stringBuilder.append(",\"pBootADs\":");
        stringBuilder.append(this.pBootADs);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

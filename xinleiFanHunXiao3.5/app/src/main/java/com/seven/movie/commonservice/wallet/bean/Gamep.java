package com.seven.movie.commonservice.wallet.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.StringUtils;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class Gamep implements Parcelable {
    public static final Parcelable.Creator<Gamep> CREATOR = new Parcelable.Creator<Gamep>() { // from class: com.seven.movie.commonservice.wallet.bean.Gamep.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Gamep createFromParcel(Parcel parcel) {
            return new Gamep(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Gamep[] newArray(int i) {
            return new Gamep[i];
        }
    };
    public static final String DDQP = "dd";
    public static final String GAME_AD = "game_ad";
    public static final String HISTORY = "history";
    private String gameName;
    private byte group;
    private String groupName;
    private String iconUrl;

    /* renamed from: id */
    private int f1970id;
    private boolean isSelect;
    private Boolean likeFlag;
    private String newIconUrl;
    private String platformCode;
    private int platformId;
    private String platformName;
    private int recommendNo;
    private int showLocation;
    private int state;
    private String[] tags;
    private String threeIconUrl;
    private String wordUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getThreeIconUrl() {
        return this.threeIconUrl;
    }

    public void setThreeIconUrl(String str) {
        this.threeIconUrl = str;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public Boolean getLikeFlag() {
        Boolean bool = this.likeFlag;
        if (bool == null) {
            return false;
        }
        return bool;
    }

    public void setLikeFlag(Boolean bool) {
        this.likeFlag = bool;
    }

    public String getWordUrl() {
        return StringUtils.emptyString(this.wordUrl);
    }

    public void setWordUrl(String str) {
        this.wordUrl = str;
    }

    public int getShowLocation() {
        return this.showLocation;
    }

    public void setShowLocation(int i) {
        this.showLocation = i;
    }

    public int getRecommendNo() {
        return this.recommendNo;
    }

    public boolean isRecomendNo() {
        return this.recommendNo == 1;
    }

    public void setRecommendNo(int i) {
        this.recommendNo = i;
    }

    public byte getGroup() {
        return this.group;
    }

    public void setGroup(byte b) {
        this.group = b;
    }

    public String getNewIconUrl() {
        return StringUtils.emptyString(this.newIconUrl);
    }

    public void setNewIconUrl(String str) {
        this.newIconUrl = str;
    }

    public String getPlatformName() {
        return StringUtils.emptyString(this.platformName);
    }

    public void setPlatformName(String str) {
        this.platformName = str;
    }

    public String getPlatformCode() {
        return StringUtils.emptyString(this.platformCode);
    }

    public void setPlatformCode(String str) {
        this.platformCode = str;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public int getId() {
        return this.f1970id;
    }

    public void setId(int i) {
        this.f1970id = i;
    }

    public String getGameName() {
        return StringUtils.emptyString(this.gameName);
    }

    public void setGameName(String str) {
        this.gameName = str;
    }

    public String getIconUrl() {
        return StringUtils.emptyString(this.iconUrl);
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public int getPlatformId() {
        return this.platformId;
    }

    public void setPlatformId(int i) {
        this.platformId = i;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int i) {
        this.state = i;
    }

    public String[] getTags() {
        return this.tags;
    }

    public void setTags(String[] strArr) {
        this.tags = strArr;
    }

    public boolean isState() {
        return this.state == 2;
    }

    public String getTagsText() {
        String[] strArr = this.tags;
        return (strArr == null || strArr.length <= 0) ? "" : strArr[0].equals("1") ? "热门" : this.tags[0].equals("2") ? "最新" : this.tags[0].equals("3") ? "推荐" : this.tags[0].equals("3") ? "头奖" : "";
    }

    public int getTagsIcon() {
        String[] strArr = this.tags;
        if (strArr == null || strArr.length <= 0) {
            return -1;
        }
        if (strArr[0].equals("1")) {
            return 0;
        }
        if (this.tags[0].equals("2")) {
            return 1;
        }
        if (this.tags[0].equals("3")) {
            return 2;
        }
        return this.tags[0].equals("4") ? 3 : -1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1970id);
        parcel.writeString(this.gameName);
        parcel.writeString(this.iconUrl);
        parcel.writeInt(this.platformId);
        parcel.writeInt(this.state);
        parcel.writeStringArray(this.tags);
        parcel.writeByte(this.isSelect ? (byte) 1 : (byte) 0);
        parcel.writeString(this.platformCode);
    }

    public Gamep() {
    }

    protected Gamep(Parcel parcel) {
        this.f1970id = parcel.readInt();
        this.gameName = parcel.readString();
        this.iconUrl = parcel.readString();
        this.platformId = parcel.readInt();
        this.state = parcel.readInt();
        this.tags = parcel.createStringArray();
        this.isSelect = parcel.readByte() != 0;
        this.platformCode = parcel.readString();
    }

    public String toString() {
        return "Gamep{id=" + this.f1970id + ", gameName='" + this.gameName + "', iconUrl='" + this.iconUrl + "', platformId=" + this.platformId + ", state=" + this.state + ", tags=" + Arrays.toString(this.tags) + ", isSelect=" + this.isSelect + ", platformCode='" + this.platformCode + "', platformName='" + this.platformName + "', recommendNo=" + this.recommendNo + ", group=" + ((int) this.group) + ", newIconUrl='" + this.newIconUrl + "', showLocation=" + this.showLocation + '}';
    }
}

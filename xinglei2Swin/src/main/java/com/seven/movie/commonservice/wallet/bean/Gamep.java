package com.seven.movie.commonservice.wallet.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.common.use.util.StringUtils;
import java.util.Arrays;

public class Gamep implements Parcelable {
    public static final Creator<Gamep> CREATOR = new Creator<Gamep>() {
        public Gamep createFromParcel(Parcel parcel) {
            return new Gamep(parcel);
        }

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
    private int id;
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
        return bool == null ? Boolean.valueOf(false) : bool;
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
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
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
        if (strArr != null && strArr.length > 0) {
            if (strArr[0].equals("1")) {
                return "热门";
            }
            if (this.tags[0].equals("2")) {
                return "最新";
            }
            String str = "3";
            if (this.tags[0].equals(str)) {
                return "推荐";
            }
            if (this.tags[0].equals(str)) {
                return "头奖";
            }
        }
        return "";
    }

    public int getTagsIcon() {
        String[] strArr = this.tags;
        if (strArr != null && strArr.length > 0) {
            if (strArr[0].equals("1")) {
                return 0;
            }
            if (this.tags[0].equals("2")) {
                return 1;
            }
            if (this.tags[0].equals("3")) {
                return 2;
            }
            if (this.tags[0].equals("4")) {
                return 3;
            }
        }
        return -1;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.gameName);
        parcel.writeString(this.iconUrl);
        parcel.writeInt(this.platformId);
        parcel.writeInt(this.state);
        parcel.writeStringArray(this.tags);
        parcel.writeByte(this.isSelect);
        parcel.writeString(this.platformCode);
    }

    protected Gamep(Parcel parcel) {
        this.id = parcel.readInt();
        this.gameName = parcel.readString();
        this.iconUrl = parcel.readString();
        this.platformId = parcel.readInt();
        this.state = parcel.readInt();
        this.tags = parcel.createStringArray();
        this.isSelect = parcel.readByte() != (byte) 0;
        this.platformCode = parcel.readString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Gamep{id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", gameName='");
        stringBuilder.append(this.gameName);
        stringBuilder.append('\'');
        stringBuilder.append(", iconUrl='");
        stringBuilder.append(this.iconUrl);
        stringBuilder.append('\'');
        stringBuilder.append(", platformId=");
        stringBuilder.append(this.platformId);
        stringBuilder.append(", state=");
        stringBuilder.append(this.state);
        stringBuilder.append(", tags=");
        stringBuilder.append(Arrays.toString(this.tags));
        stringBuilder.append(", isSelect=");
        stringBuilder.append(this.isSelect);
        stringBuilder.append(", platformCode='");
        stringBuilder.append(this.platformCode);
        stringBuilder.append('\'');
        stringBuilder.append(", platformName='");
        stringBuilder.append(this.platformName);
        stringBuilder.append('\'');
        stringBuilder.append(", recommendNo=");
        stringBuilder.append(this.recommendNo);
        stringBuilder.append(", group=");
        stringBuilder.append(this.group);
        stringBuilder.append(", newIconUrl='");
        stringBuilder.append(this.newIconUrl);
        stringBuilder.append('\'');
        stringBuilder.append(", showLocation=");
        stringBuilder.append(this.showLocation);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

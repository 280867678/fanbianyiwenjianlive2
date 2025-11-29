package com.limit.cache.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.basics.frame.bean.Advertisment;
import java.util.ArrayList;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class StarDetailData implements Parcelable {
    public static final Parcelable.Creator<StarDetailData> CREATOR = new Creator();
    private final String avatar;
    private final String boobs;
    private final String bwh;
    private final Integer click_num;
    private final String country;
    private final String detail;
    private Integer follow_num;
    private final int height;

    /* renamed from: id */
    private final int f20709id;
    private int is_subscrib;
    private final String job;
    private final List<Advertisment> middle_adv;
    private final Integer movie_num;
    private final List<Pic> pics;
    private final List<TopMovie> top5;
    private final String uname;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<StarDetailData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final StarDetailData mo33116createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            C7234l.m30617e(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            int readInt3 = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt4 = parcel.readInt();
                arrayList = new ArrayList(readInt4);
                for (int i = 0; i != readInt4; i++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            Integer valueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            int readInt5 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(readInt5);
            for (int i2 = 0; i2 != readInt5; i2++) {
                arrayList2.add(parcel.readValue(StarDetailData.class.getClassLoader()));
            }
            Integer valueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer valueOf3 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            int readInt6 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(readInt6);
            int i3 = 0;
            while (i3 != readInt6) {
                arrayList3.add(parcel.readValue(StarDetailData.class.getClassLoader()));
                i3++;
                readInt6 = readInt6;
            }
            return new StarDetailData(readString, readString2, readString3, readString4, readString5, readInt, readInt2, readInt3, arrayList, valueOf, arrayList2, valueOf2, valueOf3, arrayList3, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final StarDetailData[] mo33117newArray(int i) {
            return new StarDetailData[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StarDetailData(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, List<? extends Advertisment> list, Integer num, List<Pic> list2, Integer num2, Integer num3, List<TopMovie> list3, String str6, String str7) {
        C7234l.m30617e(str, "avatar");
        C7234l.m30617e(str2, "bwh");
        C7234l.m30617e(str5, "detail");
        C7234l.m30617e(list2, "pics");
        C7234l.m30617e(list3, "top5");
        C7234l.m30617e(str6, "uname");
        C7234l.m30617e(str7, "job");
        this.avatar = str;
        this.bwh = str2;
        this.country = str3;
        this.boobs = str4;
        this.detail = str5;
        this.height = i;
        this.f20709id = i2;
        this.is_subscrib = i3;
        this.middle_adv = list;
        this.movie_num = num;
        this.pics = list2;
        this.click_num = num2;
        this.follow_num = num3;
        this.top5 = list3;
        this.uname = str6;
        this.job = str7;
    }

    public final String component1() {
        return this.avatar;
    }

    public final Integer component10() {
        return this.movie_num;
    }

    public final List<Pic> component11() {
        return this.pics;
    }

    public final Integer component12() {
        return this.click_num;
    }

    public final Integer component13() {
        return this.follow_num;
    }

    public final List<TopMovie> component14() {
        return this.top5;
    }

    public final String component15() {
        return this.uname;
    }

    public final String component16() {
        return this.job;
    }

    public final String component2() {
        return this.bwh;
    }

    public final String component3() {
        return this.country;
    }

    public final String component4() {
        return this.boobs;
    }

    public final String component5() {
        return this.detail;
    }

    public final int component6() {
        return this.height;
    }

    public final int component7() {
        return this.f20709id;
    }

    public final int component8() {
        return this.is_subscrib;
    }

    public final List<Advertisment> component9() {
        return this.middle_adv;
    }

    public final StarDetailData copy(String str, String str2, String str3, String str4, String str5, int i, int i2, int i3, List<? extends Advertisment> list, Integer num, List<Pic> list2, Integer num2, Integer num3, List<TopMovie> list3, String str6, String str7) {
        C7234l.m30617e(str, "avatar");
        C7234l.m30617e(str2, "bwh");
        C7234l.m30617e(str5, "detail");
        C7234l.m30617e(list2, "pics");
        C7234l.m30617e(list3, "top5");
        C7234l.m30617e(str6, "uname");
        C7234l.m30617e(str7, "job");
        return new StarDetailData(str, str2, str3, str4, str5, i, i2, i3, list, num, list2, num2, num3, list3, str6, str7);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StarDetailData)) {
            return false;
        }
        StarDetailData starDetailData = (StarDetailData) obj;
        return C7234l.m30613a(this.avatar, starDetailData.avatar) && C7234l.m30613a(this.bwh, starDetailData.bwh) && C7234l.m30613a(this.country, starDetailData.country) && C7234l.m30613a(this.boobs, starDetailData.boobs) && C7234l.m30613a(this.detail, starDetailData.detail) && this.height == starDetailData.height && this.f20709id == starDetailData.f20709id && this.is_subscrib == starDetailData.is_subscrib && C7234l.m30613a(this.middle_adv, starDetailData.middle_adv) && C7234l.m30613a(this.movie_num, starDetailData.movie_num) && C7234l.m30613a(this.pics, starDetailData.pics) && C7234l.m30613a(this.click_num, starDetailData.click_num) && C7234l.m30613a(this.follow_num, starDetailData.follow_num) && C7234l.m30613a(this.top5, starDetailData.top5) && C7234l.m30613a(this.uname, starDetailData.uname) && C7234l.m30613a(this.job, starDetailData.job);
    }

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getBoobs() {
        return this.boobs;
    }

    public final String getBwh() {
        return this.bwh;
    }

    public final Integer getClick_num() {
        return this.click_num;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final Integer getFollow_num() {
        return this.follow_num;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getId() {
        return this.f20709id;
    }

    public final String getJob() {
        return this.job;
    }

    public final List<Advertisment> getMiddle_adv() {
        return this.middle_adv;
    }

    public final Integer getMovie_num() {
        return this.movie_num;
    }

    public final List<Pic> getPics() {
        return this.pics;
    }

    public final List<TopMovie> getTop5() {
        return this.top5;
    }

    public final String getUname() {
        return this.uname;
    }

    public int hashCode() {
        int hashCode = ((this.avatar.hashCode() * 31) + this.bwh.hashCode()) * 31;
        String str = this.country;
        int i = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.boobs;
        int hashCode3 = (((((((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.detail.hashCode()) * 31) + this.height) * 31) + this.f20709id) * 31) + this.is_subscrib) * 31;
        List<Advertisment> list = this.middle_adv;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.movie_num;
        int hashCode5 = (((hashCode4 + (num == null ? 0 : num.hashCode())) * 31) + this.pics.hashCode()) * 31;
        Integer num2 = this.click_num;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.follow_num;
        if (num3 != null) {
            i = num3.hashCode();
        }
        return ((((((hashCode6 + i) * 31) + this.top5.hashCode()) * 31) + this.uname.hashCode()) * 31) + this.job.hashCode();
    }

    public final int is_subscrib() {
        return this.is_subscrib;
    }

    public final void setFollow_num(Integer num) {
        this.follow_num = num;
    }

    public final void set_subscrib(int i) {
        this.is_subscrib = i;
    }

    public String toString() {
        return "StarDetailData(avatar=" + this.avatar + ", bwh=" + this.bwh + ", country=" + ((Object) this.country) + ", boobs=" + ((Object) this.boobs) + ", detail=" + this.detail + ", height=" + this.height + ", id=" + this.f20709id + ", is_subscrib=" + this.is_subscrib + ", middle_adv=" + this.middle_adv + ", movie_num=" + this.movie_num + ", pics=" + this.pics + ", click_num=" + this.click_num + ", follow_num=" + this.follow_num + ", top5=" + this.top5 + ", uname=" + this.uname + ", job=" + this.job + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7234l.m30617e(parcel, "out");
        parcel.writeString(this.avatar);
        parcel.writeString(this.bwh);
        parcel.writeString(this.country);
        parcel.writeString(this.boobs);
        parcel.writeString(this.detail);
        parcel.writeInt(this.height);
        parcel.writeInt(this.f20709id);
        parcel.writeInt(this.is_subscrib);
        List<Advertisment> list = this.middle_adv;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (Advertisment advertisment : list) {
                parcel.writeSerializable(advertisment);
            }
        }
        Integer num = this.movie_num;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        List<Pic> list2 = this.pics;
        parcel.writeInt(list2.size());
        for (Pic pic : list2) {
            parcel.writeValue(pic);
        }
        Integer num2 = this.click_num;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.follow_num;
        if (num3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num3.intValue());
        }
        List<TopMovie> list3 = this.top5;
        parcel.writeInt(list3.size());
        for (TopMovie topMovie : list3) {
            parcel.writeValue(topMovie);
        }
        parcel.writeString(this.uname);
        parcel.writeString(this.job);
    }
}

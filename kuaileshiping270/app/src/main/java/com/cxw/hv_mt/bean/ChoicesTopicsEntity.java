package com.cxw.hv_mt.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class ChoicesTopicsEntity {
    public final String domain;
    public final List<Data> list;

    /* loaded from: classes5.dex */
    public static final class Data {
        public final String background;
        public final int choiceId;
        public final String choiceTitle;
        public final String coverImg;
        public final String createdAt;
        public final String desc;

        /* renamed from: id */
        public final String f823id;
        public final int newVideoNum;
        public final int sortNum;
        public final String stationImg;
        public final int style;
        public final String subTitle;
        public final String updatedAt;
        public final List<CoverTitleEntity> videoList;
        public final int videoNum;

        public Data(String str, int i, String str2, String str3, String str4, String str5, String str6, int i2, int i3, String str7, int i4, String str8, String str9, List<CoverTitleEntity> list, int i5) {
            C1907tw.OooO0o0(str, NotificationCompat.WearableExtender.KEY_BACKGROUND);
            C1907tw.OooO0o0(str2, "choiceTitle");
            C1907tw.OooO0o0(str3, "coverImg");
            C1907tw.OooO0o0(str4, "createdAt");
            C1907tw.OooO0o0(str5, "desc");
            C1907tw.OooO0o0(str6, "id");
            C1907tw.OooO0o0(str7, "stationImg");
            C1907tw.OooO0o0(str8, "subTitle");
            C1907tw.OooO0o0(str9, "updatedAt");
            C1907tw.OooO0o0(list, "videoList");
            this.background = str;
            this.choiceId = i;
            this.choiceTitle = str2;
            this.coverImg = str3;
            this.createdAt = str4;
            this.desc = str5;
            this.f823id = str6;
            this.newVideoNum = i2;
            this.sortNum = i3;
            this.stationImg = str7;
            this.style = i4;
            this.subTitle = str8;
            this.updatedAt = str9;
            this.videoList = list;
            this.videoNum = i5;
        }

        public final String component1() {
            return this.background;
        }

        public final String component10() {
            return this.stationImg;
        }

        public final int component11() {
            return this.style;
        }

        public final String component12() {
            return this.subTitle;
        }

        public final String component13() {
            return this.updatedAt;
        }

        public final List<CoverTitleEntity> component14() {
            return this.videoList;
        }

        public final int component15() {
            return this.videoNum;
        }

        public final int component2() {
            return this.choiceId;
        }

        public final String component3() {
            return this.choiceTitle;
        }

        public final String component4() {
            return this.coverImg;
        }

        public final String component5() {
            return this.createdAt;
        }

        public final String component6() {
            return this.desc;
        }

        public final String component7() {
            return this.f823id;
        }

        public final int component8() {
            return this.newVideoNum;
        }

        public final int component9() {
            return this.sortNum;
        }

        public final Data copy(String str, int i, String str2, String str3, String str4, String str5, String str6, int i2, int i3, String str7, int i4, String str8, String str9, List<CoverTitleEntity> list, int i5) {
            C1907tw.OooO0o0(str, NotificationCompat.WearableExtender.KEY_BACKGROUND);
            C1907tw.OooO0o0(str2, "choiceTitle");
            C1907tw.OooO0o0(str3, "coverImg");
            C1907tw.OooO0o0(str4, "createdAt");
            C1907tw.OooO0o0(str5, "desc");
            C1907tw.OooO0o0(str6, "id");
            C1907tw.OooO0o0(str7, "stationImg");
            C1907tw.OooO0o0(str8, "subTitle");
            C1907tw.OooO0o0(str9, "updatedAt");
            C1907tw.OooO0o0(list, "videoList");
            return new Data(str, i, str2, str3, str4, str5, str6, i2, i3, str7, i4, str8, str9, list, i5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.background, data.background) && this.choiceId == data.choiceId && C1907tw.OooO00o(this.choiceTitle, data.choiceTitle) && C1907tw.OooO00o(this.coverImg, data.coverImg) && C1907tw.OooO00o(this.createdAt, data.createdAt) && C1907tw.OooO00o(this.desc, data.desc) && C1907tw.OooO00o(this.f823id, data.f823id) && this.newVideoNum == data.newVideoNum && this.sortNum == data.sortNum && C1907tw.OooO00o(this.stationImg, data.stationImg) && this.style == data.style && C1907tw.OooO00o(this.subTitle, data.subTitle) && C1907tw.OooO00o(this.updatedAt, data.updatedAt) && C1907tw.OooO00o(this.videoList, data.videoList) && this.videoNum == data.videoNum;
        }

        public final String getBackground() {
            return this.background;
        }

        public final int getChoiceId() {
            return this.choiceId;
        }

        public final String getChoiceTitle() {
            return this.choiceTitle;
        }

        public final String getCoverImg() {
            return this.coverImg;
        }

        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final String getId() {
            return this.f823id;
        }

        public final int getNewVideoNum() {
            return this.newVideoNum;
        }

        public final int getSortNum() {
            return this.sortNum;
        }

        public final String getStationImg() {
            return this.stationImg;
        }

        public final int getStyle() {
            return this.style;
        }

        public final String getSubTitle() {
            return this.subTitle;
        }

        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public final List<CoverTitleEntity> getVideoList() {
            return this.videoList;
        }

        public final int getVideoNum() {
            return this.videoNum;
        }

        public int hashCode() {
            String str = this.background;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.choiceId) * 31;
            String str2 = this.choiceTitle;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.coverImg;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.createdAt;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.desc;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.f823id;
            int hashCode6 = (((((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.newVideoNum) * 31) + this.sortNum) * 31;
            String str7 = this.stationImg;
            int hashCode7 = (((hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.style) * 31;
            String str8 = this.subTitle;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.updatedAt;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            List<CoverTitleEntity> list = this.videoList;
            if (list != null) {
                i = list.hashCode();
            }
            return ((hashCode9 + i) * 31) + this.videoNum;
        }

        public String toString() {
            return "Data(background=" + this.background + ", choiceId=" + this.choiceId + ", choiceTitle=" + this.choiceTitle + ", coverImg=" + this.coverImg + ", createdAt=" + this.createdAt + ", desc=" + this.desc + ", id=" + this.f823id + ", newVideoNum=" + this.newVideoNum + ", sortNum=" + this.sortNum + ", stationImg=" + this.stationImg + ", style=" + this.style + ", subTitle=" + this.subTitle + ", updatedAt=" + this.updatedAt + ", videoList=" + this.videoList + ", videoNum=" + this.videoNum + ")";
        }
    }

    public ChoicesTopicsEntity(String str, List<Data> list) {
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list, "list");
        this.domain = str;
        this.list = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChoicesTopicsEntity copy$default(ChoicesTopicsEntity choicesTopicsEntity, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = choicesTopicsEntity.domain;
        }
        if ((i & 2) != 0) {
            list = choicesTopicsEntity.list;
        }
        return choicesTopicsEntity.copy(str, list);
    }

    public final String component1() {
        return this.domain;
    }

    public final List<Data> component2() {
        return this.list;
    }

    public final ChoicesTopicsEntity copy(String str, List<Data> list) {
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list, "list");
        return new ChoicesTopicsEntity(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChoicesTopicsEntity)) {
            return false;
        }
        ChoicesTopicsEntity choicesTopicsEntity = (ChoicesTopicsEntity) obj;
        return C1907tw.OooO00o(this.domain, choicesTopicsEntity.domain) && C1907tw.OooO00o(this.list, choicesTopicsEntity.list);
    }

    public final String getDomain() {
        return this.domain;
    }

    public final List<Data> getList() {
        return this.list;
    }

    public int hashCode() {
        String str = this.domain;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<Data> list = this.list;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ChoicesTopicsEntity(domain=" + this.domain + ", list=" + this.list + ")";
    }
}

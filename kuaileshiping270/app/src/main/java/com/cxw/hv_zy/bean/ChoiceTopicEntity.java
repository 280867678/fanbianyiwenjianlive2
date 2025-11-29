package com.cxw.hv_zy.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class ChoiceTopicEntity {
    public final List<Data> data;
    public final String domain;

    /* loaded from: classes6.dex */
    public static final class Data {
        public final String background;
        public final int choiceId;
        public final String choiceTitle;
        public final String coverImg;
        public final String desc;
        public final Object headImg;

        /* renamed from: id */
        public final String f1136id;
        public final Object newVideoNum;
        public final String stationImg;
        public final String updatedAt;
        public final List<Video> videoList;
        public final int videoNum;

        public Data(String str, int i, String str2, String str3, String str4, String str5, Object obj, String str6, Object obj2, String str7, int i2, List<Video> list) {
            C1907tw.OooO0o0(str, NotificationCompat.WearableExtender.KEY_BACKGROUND);
            C1907tw.OooO0o0(str2, "choiceTitle");
            C1907tw.OooO0o0(str3, "coverImg");
            C1907tw.OooO0o0(str4, "updatedAt");
            C1907tw.OooO0o0(str5, "desc");
            C1907tw.OooO0o0(obj, "headImg");
            C1907tw.OooO0o0(str6, "id");
            C1907tw.OooO0o0(obj2, "newVideoNum");
            C1907tw.OooO0o0(str7, "stationImg");
            C1907tw.OooO0o0(list, "videoList");
            this.background = str;
            this.choiceId = i;
            this.choiceTitle = str2;
            this.coverImg = str3;
            this.updatedAt = str4;
            this.desc = str5;
            this.headImg = obj;
            this.f1136id = str6;
            this.newVideoNum = obj2;
            this.stationImg = str7;
            this.videoNum = i2;
            this.videoList = list;
        }

        public final String component1() {
            return this.background;
        }

        public final String component10() {
            return this.stationImg;
        }

        public final int component11() {
            return this.videoNum;
        }

        public final List<Video> component12() {
            return this.videoList;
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
            return this.updatedAt;
        }

        public final String component6() {
            return this.desc;
        }

        public final Object component7() {
            return this.headImg;
        }

        public final String component8() {
            return this.f1136id;
        }

        public final Object component9() {
            return this.newVideoNum;
        }

        public final Data copy(String str, int i, String str2, String str3, String str4, String str5, Object obj, String str6, Object obj2, String str7, int i2, List<Video> list) {
            C1907tw.OooO0o0(str, NotificationCompat.WearableExtender.KEY_BACKGROUND);
            C1907tw.OooO0o0(str2, "choiceTitle");
            C1907tw.OooO0o0(str3, "coverImg");
            C1907tw.OooO0o0(str4, "updatedAt");
            C1907tw.OooO0o0(str5, "desc");
            C1907tw.OooO0o0(obj, "headImg");
            C1907tw.OooO0o0(str6, "id");
            C1907tw.OooO0o0(obj2, "newVideoNum");
            C1907tw.OooO0o0(str7, "stationImg");
            C1907tw.OooO0o0(list, "videoList");
            return new Data(str, i, str2, str3, str4, str5, obj, str6, obj2, str7, i2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.background, data.background) && this.choiceId == data.choiceId && C1907tw.OooO00o(this.choiceTitle, data.choiceTitle) && C1907tw.OooO00o(this.coverImg, data.coverImg) && C1907tw.OooO00o(this.updatedAt, data.updatedAt) && C1907tw.OooO00o(this.desc, data.desc) && C1907tw.OooO00o(this.headImg, data.headImg) && C1907tw.OooO00o(this.f1136id, data.f1136id) && C1907tw.OooO00o(this.newVideoNum, data.newVideoNum) && C1907tw.OooO00o(this.stationImg, data.stationImg) && this.videoNum == data.videoNum && C1907tw.OooO00o(this.videoList, data.videoList);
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

        public final String getDesc() {
            return this.desc;
        }

        public final Object getHeadImg() {
            return this.headImg;
        }

        public final String getId() {
            return this.f1136id;
        }

        public final Object getNewVideoNum() {
            return this.newVideoNum;
        }

        public final String getStationImg() {
            return this.stationImg;
        }

        public final String getUpdatedAt() {
            return this.updatedAt;
        }

        public final List<Video> getVideoList() {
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
            String str4 = this.updatedAt;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.desc;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            Object obj = this.headImg;
            int hashCode6 = (hashCode5 + (obj != null ? obj.hashCode() : 0)) * 31;
            String str6 = this.f1136id;
            int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
            Object obj2 = this.newVideoNum;
            int hashCode8 = (hashCode7 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
            String str7 = this.stationImg;
            int hashCode9 = (((hashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.videoNum) * 31;
            List<Video> list = this.videoList;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode9 + i;
        }

        public String toString() {
            return "Data(background=" + this.background + ", choiceId=" + this.choiceId + ", choiceTitle=" + this.choiceTitle + ", coverImg=" + this.coverImg + ", updatedAt=" + this.updatedAt + ", desc=" + this.desc + ", headImg=" + this.headImg + ", id=" + this.f1136id + ", newVideoNum=" + this.newVideoNum + ", stationImg=" + this.stationImg + ", videoNum=" + this.videoNum + ", videoList=" + this.videoList + ")";
        }
    }

    public ChoiceTopicEntity(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChoiceTopicEntity copy$default(ChoiceTopicEntity choiceTopicEntity, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = choiceTopicEntity.data;
        }
        if ((i & 2) != 0) {
            str = choiceTopicEntity.domain;
        }
        return choiceTopicEntity.copy(list, str);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final ChoiceTopicEntity copy(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new ChoiceTopicEntity(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChoiceTopicEntity)) {
            return false;
        }
        ChoiceTopicEntity choiceTopicEntity = (ChoiceTopicEntity) obj;
        return C1907tw.OooO00o(this.data, choiceTopicEntity.data) && C1907tw.OooO00o(this.domain, choiceTopicEntity.domain);
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public int hashCode() {
        List<Data> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ChoiceTopicEntity(data=" + this.data + ", domain=" + this.domain + ")";
    }
}

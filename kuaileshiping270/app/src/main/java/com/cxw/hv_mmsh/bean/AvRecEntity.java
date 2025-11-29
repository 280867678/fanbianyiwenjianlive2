package com.cxw.hv_mmsh.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class AvRecEntity {
    public final List<Data> data;
    public final String domain;

    /* loaded from: classes5.dex */
    public static final class Data {
        public final String info;
        public final int num;
        public final int stationId;
        public final String stationName;
        public final String subName;
        public final int type;
        public final List<Video> videoList;

        public Data(String str, int i, int i2, String str2, String str3, int i3, List<Video> list) {
            C1907tw.OooO0o0(str, "info");
            C1907tw.OooO0o0(str2, "stationName");
            C1907tw.OooO0o0(str3, "subName");
            C1907tw.OooO0o0(list, "videoList");
            this.info = str;
            this.num = i;
            this.stationId = i2;
            this.stationName = str2;
            this.subName = str3;
            this.type = i3;
            this.videoList = list;
        }

        public static /* synthetic */ Data copy$default(Data data, String str, int i, int i2, String str2, String str3, int i3, List list, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = data.info;
            }
            if ((i4 & 2) != 0) {
                i = data.num;
            }
            int i5 = i;
            if ((i4 & 4) != 0) {
                i2 = data.stationId;
            }
            int i6 = i2;
            if ((i4 & 8) != 0) {
                str2 = data.stationName;
            }
            String str4 = str2;
            if ((i4 & 16) != 0) {
                str3 = data.subName;
            }
            String str5 = str3;
            if ((i4 & 32) != 0) {
                i3 = data.type;
            }
            int i7 = i3;
            List<Video> list2 = list;
            if ((i4 & 64) != 0) {
                list2 = data.videoList;
            }
            return data.copy(str, i5, i6, str4, str5, i7, list2);
        }

        public final String component1() {
            return this.info;
        }

        public final int component2() {
            return this.num;
        }

        public final int component3() {
            return this.stationId;
        }

        public final String component4() {
            return this.stationName;
        }

        public final String component5() {
            return this.subName;
        }

        public final int component6() {
            return this.type;
        }

        public final List<Video> component7() {
            return this.videoList;
        }

        public final Data copy(String str, int i, int i2, String str2, String str3, int i3, List<Video> list) {
            C1907tw.OooO0o0(str, "info");
            C1907tw.OooO0o0(str2, "stationName");
            C1907tw.OooO0o0(str3, "subName");
            C1907tw.OooO0o0(list, "videoList");
            return new Data(str, i, i2, str2, str3, i3, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.info, data.info) && this.num == data.num && this.stationId == data.stationId && C1907tw.OooO00o(this.stationName, data.stationName) && C1907tw.OooO00o(this.subName, data.subName) && this.type == data.type && C1907tw.OooO00o(this.videoList, data.videoList);
        }

        public final String getInfo() {
            return this.info;
        }

        public final int getNum() {
            return this.num;
        }

        public final int getStationId() {
            return this.stationId;
        }

        public final String getStationName() {
            return this.stationName;
        }

        public final String getSubName() {
            return this.subName;
        }

        public final int getType() {
            return this.type;
        }

        public final List<Video> getVideoList() {
            return this.videoList;
        }

        public int hashCode() {
            String str = this.info;
            int i = 0;
            int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.num) * 31) + this.stationId) * 31;
            String str2 = this.stationName;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.subName;
            int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.type) * 31;
            List<Video> list = this.videoList;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "Data(info=" + this.info + ", num=" + this.num + ", stationId=" + this.stationId + ", stationName=" + this.stationName + ", subName=" + this.subName + ", type=" + this.type + ", videoList=" + this.videoList + ")";
        }
    }

    public AvRecEntity(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AvRecEntity copy$default(AvRecEntity avRecEntity, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = avRecEntity.data;
        }
        if ((i & 2) != 0) {
            str = avRecEntity.domain;
        }
        return avRecEntity.copy(list, str);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final AvRecEntity copy(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new AvRecEntity(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AvRecEntity)) {
            return false;
        }
        AvRecEntity avRecEntity = (AvRecEntity) obj;
        return C1907tw.OooO00o(this.data, avRecEntity.data) && C1907tw.OooO00o(this.domain, avRecEntity.domain);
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
        return "AvRecEntity(data=" + this.data + ", domain=" + this.domain + ")";
    }
}

package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class V6Entity {
    public final List<Data> data;
    public final String domain;
    public final int total;

    /* loaded from: classes4.dex */
    public static final class Data {
        public final int stationId;
        public final String stationName;
        public final int type;
        public final List<C1005T> videos;

        public Data(int i, String str, int i2, List<C1005T> list) {
            C1907tw.OooO0o0(str, "stationName");
            C1907tw.OooO0o0(list, "videos");
            this.stationId = i;
            this.stationName = str;
            this.type = i2;
            this.videos = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Data copy$default(Data data, int i, String str, int i2, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = data.stationId;
            }
            if ((i3 & 2) != 0) {
                str = data.stationName;
            }
            if ((i3 & 4) != 0) {
                i2 = data.type;
            }
            if ((i3 & 8) != 0) {
                list = data.videos;
            }
            return data.copy(i, str, i2, list);
        }

        public final int component1() {
            return this.stationId;
        }

        public final String component2() {
            return this.stationName;
        }

        public final int component3() {
            return this.type;
        }

        public final List<C1005T> component4() {
            return this.videos;
        }

        public final Data copy(int i, String str, int i2, List<C1005T> list) {
            C1907tw.OooO0o0(str, "stationName");
            C1907tw.OooO0o0(list, "videos");
            return new Data(i, str, i2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return this.stationId == data.stationId && C1907tw.OooO00o(this.stationName, data.stationName) && this.type == data.type && C1907tw.OooO00o(this.videos, data.videos);
        }

        public final int getStationId() {
            return this.stationId;
        }

        public final String getStationName() {
            return this.stationName;
        }

        public final int getType() {
            return this.type;
        }

        public final List<C1005T> getVideos() {
            return this.videos;
        }

        public int hashCode() {
            int i = this.stationId * 31;
            String str = this.stationName;
            int i2 = 0;
            int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.type) * 31;
            List<C1005T> list = this.videos;
            if (list != null) {
                i2 = list.hashCode();
            }
            return hashCode + i2;
        }

        public String toString() {
            return "Data(stationId=" + this.stationId + ", stationName=" + this.stationName + ", type=" + this.type + ", videos=" + this.videos + ")";
        }
    }

    public V6Entity(List<Data> list, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
        this.total = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ V6Entity copy$default(V6Entity v6Entity, List list, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = v6Entity.data;
        }
        if ((i2 & 2) != 0) {
            str = v6Entity.domain;
        }
        if ((i2 & 4) != 0) {
            i = v6Entity.total;
        }
        return v6Entity.copy(list, str, i);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final int component3() {
        return this.total;
    }

    public final V6Entity copy(List<Data> list, String str, int i) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new V6Entity(list, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V6Entity)) {
            return false;
        }
        V6Entity v6Entity = (V6Entity) obj;
        return C1907tw.OooO00o(this.data, v6Entity.data) && C1907tw.OooO00o(this.domain, v6Entity.domain) && this.total == v6Entity.total;
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        List<Data> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return ((hashCode + i) * 31) + this.total;
    }

    public String toString() {
        return "V6Entity(data=" + this.data + ", domain=" + this.domain + ", total=" + this.total + ")";
    }
}

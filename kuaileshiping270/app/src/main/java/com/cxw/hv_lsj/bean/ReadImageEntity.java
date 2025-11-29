package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class ReadImageEntity {
    public final List<Data> data;
    public final String domain;

    /* loaded from: classes4.dex */
    public static final class Data {

        /* renamed from: id */
        public final String f586id;
        public final String imgUrl;

        public Data(String str, String str2) {
            C1907tw.OooO0o0(str, "id");
            C1907tw.OooO0o0(str2, "imgUrl");
            this.f586id = str;
            this.imgUrl = str2;
        }

        public static /* synthetic */ Data copy$default(Data data, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = data.f586id;
            }
            if ((i & 2) != 0) {
                str2 = data.imgUrl;
            }
            return data.copy(str, str2);
        }

        public final String component1() {
            return this.f586id;
        }

        public final String component2() {
            return this.imgUrl;
        }

        public final Data copy(String str, String str2) {
            C1907tw.OooO0o0(str, "id");
            C1907tw.OooO0o0(str2, "imgUrl");
            return new Data(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.f586id, data.f586id) && C1907tw.OooO00o(this.imgUrl, data.imgUrl);
        }

        public final String getId() {
            return this.f586id;
        }

        public final String getImgUrl() {
            return this.imgUrl;
        }

        public int hashCode() {
            String str = this.f586id;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.imgUrl;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "Data(id=" + this.f586id + ", imgUrl=" + this.imgUrl + ")";
        }
    }

    public ReadImageEntity(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReadImageEntity copy$default(ReadImageEntity readImageEntity, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = readImageEntity.data;
        }
        if ((i & 2) != 0) {
            str = readImageEntity.domain;
        }
        return readImageEntity.copy(list, str);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final ReadImageEntity copy(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new ReadImageEntity(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReadImageEntity)) {
            return false;
        }
        ReadImageEntity readImageEntity = (ReadImageEntity) obj;
        return C1907tw.OooO00o(this.data, readImageEntity.data) && C1907tw.OooO00o(this.domain, readImageEntity.domain);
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
        return "ReadImageEntity(data=" + this.data + ", domain=" + this.domain + ")";
    }
}

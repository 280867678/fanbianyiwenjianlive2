package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class AuthorEntity {
    public final List<Data> data;
    public final String domain;

    /* loaded from: classes4.dex */
    public static final class Data {
        public final String logo;
        public final String nickName;
        public final int userId;

        public Data(String str, String str2, int i) {
            C1907tw.OooO0o0(str, "logo");
            C1907tw.OooO0o0(str2, "nickName");
            this.logo = str;
            this.nickName = str2;
            this.userId = i;
        }

        public static /* synthetic */ Data copy$default(Data data, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = data.logo;
            }
            if ((i2 & 2) != 0) {
                str2 = data.nickName;
            }
            if ((i2 & 4) != 0) {
                i = data.userId;
            }
            return data.copy(str, str2, i);
        }

        public final String component1() {
            return this.logo;
        }

        public final String component2() {
            return this.nickName;
        }

        public final int component3() {
            return this.userId;
        }

        public final Data copy(String str, String str2, int i) {
            C1907tw.OooO0o0(str, "logo");
            C1907tw.OooO0o0(str2, "nickName");
            return new Data(str, str2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.logo, data.logo) && C1907tw.OooO00o(this.nickName, data.nickName) && this.userId == data.userId;
        }

        public final String getLogo() {
            return this.logo;
        }

        public final String getNickName() {
            return this.nickName;
        }

        public final int getUserId() {
            return this.userId;
        }

        public int hashCode() {
            String str = this.logo;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.nickName;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return ((hashCode + i) * 31) + this.userId;
        }

        public String toString() {
            return "Data(logo=" + this.logo + ", nickName=" + this.nickName + ", userId=" + this.userId + ")";
        }
    }

    public AuthorEntity(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AuthorEntity copy$default(AuthorEntity authorEntity, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = authorEntity.data;
        }
        if ((i & 2) != 0) {
            str = authorEntity.domain;
        }
        return authorEntity.copy(list, str);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final AuthorEntity copy(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new AuthorEntity(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthorEntity)) {
            return false;
        }
        AuthorEntity authorEntity = (AuthorEntity) obj;
        return C1907tw.OooO00o(this.data, authorEntity.data) && C1907tw.OooO00o(this.domain, authorEntity.domain);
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
        return "AuthorEntity(data=" + this.data + ", domain=" + this.domain + ")";
    }
}

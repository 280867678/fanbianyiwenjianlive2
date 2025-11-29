package com.cxw.hv_lusir.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class AvSortEntity {
    public final List<C1009T> data;
    public final int status;

    /* renamed from: com.cxw.hv_lusir.bean.AvSortEntity$T */
    /* loaded from: classes4.dex */
    public static final class C1009T {
        public final String ico;

        /* renamed from: id */
        public final int f626id;
        public final String name;
        public final String tags;

        public C1009T(String str, int i, String str2, String str3) {
            C1907tw.OooO0o0(str, "ico");
            C1907tw.OooO0o0(str2, "name");
            C1907tw.OooO0o0(str3, "tags");
            this.ico = str;
            this.f626id = i;
            this.name = str2;
            this.tags = str3;
        }

        public static /* synthetic */ C1009T copy$default(C1009T t, String str, int i, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = t.ico;
            }
            if ((i2 & 2) != 0) {
                i = t.f626id;
            }
            if ((i2 & 4) != 0) {
                str2 = t.name;
            }
            if ((i2 & 8) != 0) {
                str3 = t.tags;
            }
            return t.copy(str, i, str2, str3);
        }

        public final String component1() {
            return this.ico;
        }

        public final int component2() {
            return this.f626id;
        }

        public final String component3() {
            return this.name;
        }

        public final String component4() {
            return this.tags;
        }

        public final C1009T copy(String str, int i, String str2, String str3) {
            C1907tw.OooO0o0(str, "ico");
            C1907tw.OooO0o0(str2, "name");
            C1907tw.OooO0o0(str3, "tags");
            return new C1009T(str, i, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1009T)) {
                return false;
            }
            C1009T t = (C1009T) obj;
            return C1907tw.OooO00o(this.ico, t.ico) && this.f626id == t.f626id && C1907tw.OooO00o(this.name, t.name) && C1907tw.OooO00o(this.tags, t.tags);
        }

        public final String getIco() {
            return this.ico;
        }

        public final int getId() {
            return this.f626id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getTags() {
            return this.tags;
        }

        public int hashCode() {
            String str = this.ico;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f626id) * 31;
            String str2 = this.name;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.tags;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "T(ico=" + this.ico + ", id=" + this.f626id + ", name=" + this.name + ", tags=" + this.tags + ")";
        }
    }

    public AvSortEntity(List<C1009T> list, int i) {
        C1907tw.OooO0o0(list, "data");
        this.data = list;
        this.status = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AvSortEntity copy$default(AvSortEntity avSortEntity, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = avSortEntity.data;
        }
        if ((i2 & 2) != 0) {
            i = avSortEntity.status;
        }
        return avSortEntity.copy(list, i);
    }

    public final List<C1009T> component1() {
        return this.data;
    }

    public final int component2() {
        return this.status;
    }

    public final AvSortEntity copy(List<C1009T> list, int i) {
        C1907tw.OooO0o0(list, "data");
        return new AvSortEntity(list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AvSortEntity)) {
            return false;
        }
        AvSortEntity avSortEntity = (AvSortEntity) obj;
        return C1907tw.OooO00o(this.data, avSortEntity.data) && this.status == avSortEntity.status;
    }

    public final List<C1009T> getData() {
        return this.data;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        List<C1009T> list = this.data;
        return ((list != null ? list.hashCode() : 0) * 31) + this.status;
    }

    public String toString() {
        return "AvSortEntity(data=" + this.data + ", status=" + this.status + ")";
    }
}

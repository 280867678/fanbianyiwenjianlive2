package com.cxw.hv_sgp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class AnchorColumnEntity {
    public final String currentPage;
    public final int hasNextPage;
    public final List<C1024T> list;
    public final int totalPage;

    /* renamed from: com.cxw.hv_sgp.bean.AnchorColumnEntity$T */
    /* loaded from: classes5.dex */
    public static final class C1024T {
        public final int columnist_id;
        public final String columnist_img;
        public final String columnist_name;
        public final String description;
        public final int library_count;

        public C1024T(int i, String str, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "columnist_img");
            C1907tw.OooO0o0(str2, "columnist_name");
            C1907tw.OooO0o0(str3, "description");
            this.columnist_id = i;
            this.columnist_img = str;
            this.columnist_name = str2;
            this.description = str3;
            this.library_count = i2;
        }

        public static /* synthetic */ C1024T copy$default(C1024T t, int i, String str, String str2, String str3, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = t.columnist_id;
            }
            if ((i3 & 2) != 0) {
                str = t.columnist_img;
            }
            String str4 = str;
            if ((i3 & 4) != 0) {
                str2 = t.columnist_name;
            }
            String str5 = str2;
            if ((i3 & 8) != 0) {
                str3 = t.description;
            }
            String str6 = str3;
            if ((i3 & 16) != 0) {
                i2 = t.library_count;
            }
            return t.copy(i, str4, str5, str6, i2);
        }

        public final int component1() {
            return this.columnist_id;
        }

        public final String component2() {
            return this.columnist_img;
        }

        public final String component3() {
            return this.columnist_name;
        }

        public final String component4() {
            return this.description;
        }

        public final int component5() {
            return this.library_count;
        }

        public final C1024T copy(int i, String str, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "columnist_img");
            C1907tw.OooO0o0(str2, "columnist_name");
            C1907tw.OooO0o0(str3, "description");
            return new C1024T(i, str, str2, str3, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1024T)) {
                return false;
            }
            C1024T t = (C1024T) obj;
            return this.columnist_id == t.columnist_id && C1907tw.OooO00o(this.columnist_img, t.columnist_img) && C1907tw.OooO00o(this.columnist_name, t.columnist_name) && C1907tw.OooO00o(this.description, t.description) && this.library_count == t.library_count;
        }

        public final int getColumnist_id() {
            return this.columnist_id;
        }

        public final String getColumnist_img() {
            return this.columnist_img;
        }

        public final String getColumnist_name() {
            return this.columnist_name;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getLibrary_count() {
            return this.library_count;
        }

        public int hashCode() {
            int i = this.columnist_id * 31;
            String str = this.columnist_img;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.columnist_name;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.description;
            if (str3 != null) {
                i2 = str3.hashCode();
            }
            return ((hashCode2 + i2) * 31) + this.library_count;
        }

        public String toString() {
            return "T(columnist_id=" + this.columnist_id + ", columnist_img=" + this.columnist_img + ", columnist_name=" + this.columnist_name + ", description=" + this.description + ", library_count=" + this.library_count + ")";
        }
    }

    public AnchorColumnEntity(String str, int i, List<C1024T> list, int i2) {
        C1907tw.OooO0o0(str, "currentPage");
        C1907tw.OooO0o0(list, "list");
        this.currentPage = str;
        this.hasNextPage = i;
        this.list = list;
        this.totalPage = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnchorColumnEntity copy$default(AnchorColumnEntity anchorColumnEntity, String str, int i, List list, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = anchorColumnEntity.currentPage;
        }
        if ((i3 & 2) != 0) {
            i = anchorColumnEntity.hasNextPage;
        }
        if ((i3 & 4) != 0) {
            list = anchorColumnEntity.list;
        }
        if ((i3 & 8) != 0) {
            i2 = anchorColumnEntity.totalPage;
        }
        return anchorColumnEntity.copy(str, i, list, i2);
    }

    public final String component1() {
        return this.currentPage;
    }

    public final int component2() {
        return this.hasNextPage;
    }

    public final List<C1024T> component3() {
        return this.list;
    }

    public final int component4() {
        return this.totalPage;
    }

    public final AnchorColumnEntity copy(String str, int i, List<C1024T> list, int i2) {
        C1907tw.OooO0o0(str, "currentPage");
        C1907tw.OooO0o0(list, "list");
        return new AnchorColumnEntity(str, i, list, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorColumnEntity)) {
            return false;
        }
        AnchorColumnEntity anchorColumnEntity = (AnchorColumnEntity) obj;
        return C1907tw.OooO00o(this.currentPage, anchorColumnEntity.currentPage) && this.hasNextPage == anchorColumnEntity.hasNextPage && C1907tw.OooO00o(this.list, anchorColumnEntity.list) && this.totalPage == anchorColumnEntity.totalPage;
    }

    public final String getCurrentPage() {
        return this.currentPage;
    }

    public final int getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<C1024T> getList() {
        return this.list;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        String str = this.currentPage;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.hasNextPage) * 31;
        List<C1024T> list = this.list;
        if (list != null) {
            i = list.hashCode();
        }
        return ((hashCode + i) * 31) + this.totalPage;
    }

    public String toString() {
        return "AnchorColumnEntity(currentPage=" + this.currentPage + ", hasNextPage=" + this.hasNextPage + ", list=" + this.list + ", totalPage=" + this.totalPage + ")";
    }
}

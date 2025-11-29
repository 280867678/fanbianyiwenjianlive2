package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class NovelPageEntity {
    public final Success success;

    /* loaded from: classes5.dex */
    public static final class Success {
        public final List<Novel> data;
        public final int lastPage;
        public final int total;

        public Success(List<Novel> list, int i, int i2) {
            C1907tw.OooO0o0(list, "data");
            this.data = list;
            this.lastPage = i;
            this.total = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                list = success.data;
            }
            if ((i3 & 2) != 0) {
                i = success.lastPage;
            }
            if ((i3 & 4) != 0) {
                i2 = success.total;
            }
            return success.copy(list, i, i2);
        }

        public final List<Novel> component1() {
            return this.data;
        }

        public final int component2() {
            return this.lastPage;
        }

        public final int component3() {
            return this.total;
        }

        public final Success copy(List<Novel> list, int i, int i2) {
            C1907tw.OooO0o0(list, "data");
            return new Success(list, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Success)) {
                return false;
            }
            Success success = (Success) obj;
            return C1907tw.OooO00o(this.data, success.data) && this.lastPage == success.lastPage && this.total == success.total;
        }

        public final List<Novel> getData() {
            return this.data;
        }

        public final int getLastPage() {
            return this.lastPage;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            List<Novel> list = this.data;
            return ((((list != null ? list.hashCode() : 0) * 31) + this.lastPage) * 31) + this.total;
        }

        public String toString() {
            return "Success(data=" + this.data + ", lastPage=" + this.lastPage + ", total=" + this.total + ")";
        }
    }

    public NovelPageEntity(Success success) {
        C1907tw.OooO0o0(success, "success");
        this.success = success;
    }

    public static /* synthetic */ NovelPageEntity copy$default(NovelPageEntity novelPageEntity, Success success, int i, Object obj) {
        if ((i & 1) != 0) {
            success = novelPageEntity.success;
        }
        return novelPageEntity.copy(success);
    }

    public final Success component1() {
        return this.success;
    }

    public final NovelPageEntity copy(Success success) {
        C1907tw.OooO0o0(success, "success");
        return new NovelPageEntity(success);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof NovelPageEntity) && C1907tw.OooO00o(this.success, ((NovelPageEntity) obj).success);
        }
        return true;
    }

    public final Success getSuccess() {
        return this.success;
    }

    public int hashCode() {
        Success success = this.success;
        if (success != null) {
            return success.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "NovelPageEntity(success=" + this.success + ")";
    }
}

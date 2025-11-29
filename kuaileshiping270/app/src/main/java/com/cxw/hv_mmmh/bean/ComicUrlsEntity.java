package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class ComicUrlsEntity {
    public final Success success;

    /* loaded from: classes5.dex */
    public static final class Success {
        public final List<String> data;

        public Success(List<String> list) {
            C1907tw.OooO0o0(list, "data");
            this.data = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = success.data;
            }
            return success.copy(list);
        }

        public final List<String> component1() {
            return this.data;
        }

        public final Success copy(List<String> list) {
            C1907tw.OooO0o0(list, "data");
            return new Success(list);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof Success) && C1907tw.OooO00o(this.data, ((Success) obj).data);
            }
            return true;
        }

        public final List<String> getData() {
            return this.data;
        }

        public int hashCode() {
            List<String> list = this.data;
            if (list != null) {
                return list.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Success(data=" + this.data + ")";
        }
    }

    public ComicUrlsEntity(Success success) {
        C1907tw.OooO0o0(success, "success");
        this.success = success;
    }

    public static /* synthetic */ ComicUrlsEntity copy$default(ComicUrlsEntity comicUrlsEntity, Success success, int i, Object obj) {
        if ((i & 1) != 0) {
            success = comicUrlsEntity.success;
        }
        return comicUrlsEntity.copy(success);
    }

    public final Success component1() {
        return this.success;
    }

    public final ComicUrlsEntity copy(Success success) {
        C1907tw.OooO0o0(success, "success");
        return new ComicUrlsEntity(success);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ComicUrlsEntity) && C1907tw.OooO00o(this.success, ((ComicUrlsEntity) obj).success);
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
        return "ComicUrlsEntity(success=" + this.success + ")";
    }
}

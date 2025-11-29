package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class ComicChapterEntity {
    public final Success success;

    /* loaded from: classes5.dex */
    public static final class Success {
        public final List<Comic> data;

        public Success(List<Comic> list) {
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

        public final List<Comic> component1() {
            return this.data;
        }

        public final Success copy(List<Comic> list) {
            C1907tw.OooO0o0(list, "data");
            return new Success(list);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof Success) && C1907tw.OooO00o(this.data, ((Success) obj).data);
            }
            return true;
        }

        public final List<Comic> getData() {
            return this.data;
        }

        public int hashCode() {
            List<Comic> list = this.data;
            if (list != null) {
                return list.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Success(data=" + this.data + ")";
        }
    }

    public ComicChapterEntity(Success success) {
        C1907tw.OooO0o0(success, "success");
        this.success = success;
    }

    public static /* synthetic */ ComicChapterEntity copy$default(ComicChapterEntity comicChapterEntity, Success success, int i, Object obj) {
        if ((i & 1) != 0) {
            success = comicChapterEntity.success;
        }
        return comicChapterEntity.copy(success);
    }

    public final Success component1() {
        return this.success;
    }

    public final ComicChapterEntity copy(Success success) {
        C1907tw.OooO0o0(success, "success");
        return new ComicChapterEntity(success);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ComicChapterEntity) && C1907tw.OooO00o(this.success, ((ComicChapterEntity) obj).success);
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
        return "ComicChapterEntity(success=" + this.success + ")";
    }
}

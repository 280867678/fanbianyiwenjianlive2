package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class NovelClassifyNavEntity {
    public final Success success;

    /* loaded from: classes5.dex */
    public static final class Success {
        public final List<Data> data;

        /* loaded from: classes5.dex */
        public static final class Data {

            /* renamed from: id */
            public final int f760id;
            public final String name;

            public Data(int i, String str) {
                C1907tw.OooO0o0(str, "name");
                this.f760id = i;
                this.name = str;
            }

            public static /* synthetic */ Data copy$default(Data data, int i, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = data.f760id;
                }
                if ((i2 & 2) != 0) {
                    str = data.name;
                }
                return data.copy(i, str);
            }

            public final int component1() {
                return this.f760id;
            }

            public final String component2() {
                return this.name;
            }

            public final Data copy(int i, String str) {
                C1907tw.OooO0o0(str, "name");
                return new Data(i, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Data)) {
                    return false;
                }
                Data data = (Data) obj;
                return this.f760id == data.f760id && C1907tw.OooO00o(this.name, data.name);
            }

            public final int getId() {
                return this.f760id;
            }

            public final String getName() {
                return this.name;
            }

            public int hashCode() {
                int i = this.f760id * 31;
                String str = this.name;
                return i + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                return "Data(id=" + this.f760id + ", name=" + this.name + ")";
            }
        }

        public Success(List<Data> list) {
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

        public final List<Data> component1() {
            return this.data;
        }

        public final Success copy(List<Data> list) {
            C1907tw.OooO0o0(list, "data");
            return new Success(list);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof Success) && C1907tw.OooO00o(this.data, ((Success) obj).data);
            }
            return true;
        }

        public final List<Data> getData() {
            return this.data;
        }

        public int hashCode() {
            List<Data> list = this.data;
            if (list != null) {
                return list.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Success(data=" + this.data + ")";
        }
    }

    public NovelClassifyNavEntity(Success success) {
        C1907tw.OooO0o0(success, "success");
        this.success = success;
    }

    public static /* synthetic */ NovelClassifyNavEntity copy$default(NovelClassifyNavEntity novelClassifyNavEntity, Success success, int i, Object obj) {
        if ((i & 1) != 0) {
            success = novelClassifyNavEntity.success;
        }
        return novelClassifyNavEntity.copy(success);
    }

    public final Success component1() {
        return this.success;
    }

    public final NovelClassifyNavEntity copy(Success success) {
        C1907tw.OooO0o0(success, "success");
        return new NovelClassifyNavEntity(success);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof NovelClassifyNavEntity) && C1907tw.OooO00o(this.success, ((NovelClassifyNavEntity) obj).success);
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
        return "NovelClassifyNavEntity(success=" + this.success + ")";
    }
}

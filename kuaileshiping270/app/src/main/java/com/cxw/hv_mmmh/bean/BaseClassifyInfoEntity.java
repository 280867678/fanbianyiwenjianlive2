package com.cxw.hv_mmmh.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class BaseClassifyInfoEntity {
    public final Success success;

    /* loaded from: classes5.dex */
    public static final class Success {
        public final Data data;

        /* loaded from: classes5.dex */
        public static final class Data {
            public final List<Global> global;
            public final List<User> user;

            /* loaded from: classes5.dex */
            public static final class Global {

                /* renamed from: id */
                public final int f755id;
                public final String name;
                public final int order;
                public final String tag;

                public Global(int i, String str, int i2, String str2) {
                    C1907tw.OooO0o0(str, "name");
                    C1907tw.OooO0o0(str2, "tag");
                    this.f755id = i;
                    this.name = str;
                    this.order = i2;
                    this.tag = str2;
                }

                public static /* synthetic */ Global copy$default(Global global, int i, String str, int i2, String str2, int i3, Object obj) {
                    if ((i3 & 1) != 0) {
                        i = global.f755id;
                    }
                    if ((i3 & 2) != 0) {
                        str = global.name;
                    }
                    if ((i3 & 4) != 0) {
                        i2 = global.order;
                    }
                    if ((i3 & 8) != 0) {
                        str2 = global.tag;
                    }
                    return global.copy(i, str, i2, str2);
                }

                public final int component1() {
                    return this.f755id;
                }

                public final String component2() {
                    return this.name;
                }

                public final int component3() {
                    return this.order;
                }

                public final String component4() {
                    return this.tag;
                }

                public final Global copy(int i, String str, int i2, String str2) {
                    C1907tw.OooO0o0(str, "name");
                    C1907tw.OooO0o0(str2, "tag");
                    return new Global(i, str, i2, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Global)) {
                        return false;
                    }
                    Global global = (Global) obj;
                    return this.f755id == global.f755id && C1907tw.OooO00o(this.name, global.name) && this.order == global.order && C1907tw.OooO00o(this.tag, global.tag);
                }

                public final int getId() {
                    return this.f755id;
                }

                public final String getName() {
                    return this.name;
                }

                public final int getOrder() {
                    return this.order;
                }

                public final String getTag() {
                    return this.tag;
                }

                public int hashCode() {
                    int i = this.f755id * 31;
                    String str = this.name;
                    int i2 = 0;
                    int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.order) * 31;
                    String str2 = this.tag;
                    if (str2 != null) {
                        i2 = str2.hashCode();
                    }
                    return hashCode + i2;
                }

                public String toString() {
                    return "Global(id=" + this.f755id + ", name=" + this.name + ", order=" + this.order + ", tag=" + this.tag + ")";
                }
            }

            /* loaded from: classes5.dex */
            public static final class User {

                /* renamed from: id */
                public final int f756id;
                public final String name;
                public final int order;
                public final String tag;

                public User(int i, String str, int i2, String str2) {
                    C1907tw.OooO0o0(str, "name");
                    C1907tw.OooO0o0(str2, "tag");
                    this.f756id = i;
                    this.name = str;
                    this.order = i2;
                    this.tag = str2;
                }

                public static /* synthetic */ User copy$default(User user, int i, String str, int i2, String str2, int i3, Object obj) {
                    if ((i3 & 1) != 0) {
                        i = user.f756id;
                    }
                    if ((i3 & 2) != 0) {
                        str = user.name;
                    }
                    if ((i3 & 4) != 0) {
                        i2 = user.order;
                    }
                    if ((i3 & 8) != 0) {
                        str2 = user.tag;
                    }
                    return user.copy(i, str, i2, str2);
                }

                public final int component1() {
                    return this.f756id;
                }

                public final String component2() {
                    return this.name;
                }

                public final int component3() {
                    return this.order;
                }

                public final String component4() {
                    return this.tag;
                }

                public final User copy(int i, String str, int i2, String str2) {
                    C1907tw.OooO0o0(str, "name");
                    C1907tw.OooO0o0(str2, "tag");
                    return new User(i, str, i2, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof User)) {
                        return false;
                    }
                    User user = (User) obj;
                    return this.f756id == user.f756id && C1907tw.OooO00o(this.name, user.name) && this.order == user.order && C1907tw.OooO00o(this.tag, user.tag);
                }

                public final int getId() {
                    return this.f756id;
                }

                public final String getName() {
                    return this.name;
                }

                public final int getOrder() {
                    return this.order;
                }

                public final String getTag() {
                    return this.tag;
                }

                public int hashCode() {
                    int i = this.f756id * 31;
                    String str = this.name;
                    int i2 = 0;
                    int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.order) * 31;
                    String str2 = this.tag;
                    if (str2 != null) {
                        i2 = str2.hashCode();
                    }
                    return hashCode + i2;
                }

                public String toString() {
                    return "User(id=" + this.f756id + ", name=" + this.name + ", order=" + this.order + ", tag=" + this.tag + ")";
                }
            }

            public Data(List<Global> list, List<User> list2) {
                C1907tw.OooO0o0(list, "global");
                C1907tw.OooO0o0(list2, "user");
                this.global = list;
                this.user = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Data copy$default(Data data, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = data.global;
                }
                if ((i & 2) != 0) {
                    list2 = data.user;
                }
                return data.copy(list, list2);
            }

            public final List<Global> component1() {
                return this.global;
            }

            public final List<User> component2() {
                return this.user;
            }

            public final Data copy(List<Global> list, List<User> list2) {
                C1907tw.OooO0o0(list, "global");
                C1907tw.OooO0o0(list2, "user");
                return new Data(list, list2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Data)) {
                    return false;
                }
                Data data = (Data) obj;
                return C1907tw.OooO00o(this.global, data.global) && C1907tw.OooO00o(this.user, data.user);
            }

            public final List<Global> getGlobal() {
                return this.global;
            }

            public final List<User> getUser() {
                return this.user;
            }

            public int hashCode() {
                List<Global> list = this.global;
                int i = 0;
                int hashCode = (list != null ? list.hashCode() : 0) * 31;
                List<User> list2 = this.user;
                if (list2 != null) {
                    i = list2.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Data(global=" + this.global + ", user=" + this.user + ")";
            }
        }

        public Success(Data data) {
            C1907tw.OooO0o0(data, "data");
            this.data = data;
        }

        public static /* synthetic */ Success copy$default(Success success, Data data, int i, Object obj) {
            if ((i & 1) != 0) {
                data = success.data;
            }
            return success.copy(data);
        }

        public final Data component1() {
            return this.data;
        }

        public final Success copy(Data data) {
            C1907tw.OooO0o0(data, "data");
            return new Success(data);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof Success) && C1907tw.OooO00o(this.data, ((Success) obj).data);
            }
            return true;
        }

        public final Data getData() {
            return this.data;
        }

        public int hashCode() {
            Data data = this.data;
            if (data != null) {
                return data.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Success(data=" + this.data + ")";
        }
    }

    public BaseClassifyInfoEntity(Success success) {
        C1907tw.OooO0o0(success, "success");
        this.success = success;
    }

    public static /* synthetic */ BaseClassifyInfoEntity copy$default(BaseClassifyInfoEntity baseClassifyInfoEntity, Success success, int i, Object obj) {
        if ((i & 1) != 0) {
            success = baseClassifyInfoEntity.success;
        }
        return baseClassifyInfoEntity.copy(success);
    }

    public final Success component1() {
        return this.success;
    }

    public final BaseClassifyInfoEntity copy(Success success) {
        C1907tw.OooO0o0(success, "success");
        return new BaseClassifyInfoEntity(success);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof BaseClassifyInfoEntity) && C1907tw.OooO00o(this.success, ((BaseClassifyInfoEntity) obj).success);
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
        return "BaseClassifyInfoEntity(success=" + this.success + ")";
    }
}

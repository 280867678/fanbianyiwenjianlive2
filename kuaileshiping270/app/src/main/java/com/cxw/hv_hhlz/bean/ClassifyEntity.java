package com.cxw.hv_hhlz.bean;

import androidx.core.app.NotificationCompatJellybean;
import com.cxw.hv_hhlz.bean.BaseMoreEntity;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;

/* loaded from: classes4.dex */
public final class ClassifyEntity {
    public BaseMoreEntity.C0997I info;
    public final List<SearchBox> search_box;

    /* loaded from: classes4.dex */
    public static final class SearchBox {
        public final String field;
        public final String label;
        public final List<C1000G> list;

        /* renamed from: com.cxw.hv_hhlz.bean.ClassifyEntity$SearchBox$G */
        /* loaded from: classes4.dex */
        public static final class C1000G {
            public final int checked;
            public final String display;
            public final Object value;

            public C1000G(int i, String str, Object obj) {
                C1907tw.OooO0o0(str, "display");
                C1907tw.OooO0o0(obj, AppMeasurementSdk.ConditionalUserProperty.VALUE);
                this.checked = i;
                this.display = str;
                this.value = obj;
            }

            public static /* synthetic */ C1000G copy$default(C1000G g, int i, String str, Object obj, int i2, Object obj2) {
                if ((i2 & 1) != 0) {
                    i = g.checked;
                }
                if ((i2 & 2) != 0) {
                    str = g.display;
                }
                if ((i2 & 4) != 0) {
                    obj = g.value;
                }
                return g.copy(i, str, obj);
            }

            public final int component1() {
                return this.checked;
            }

            public final String component2() {
                return this.display;
            }

            public final Object component3() {
                return this.value;
            }

            public final C1000G copy(int i, String str, Object obj) {
                C1907tw.OooO0o0(str, "display");
                C1907tw.OooO0o0(obj, AppMeasurementSdk.ConditionalUserProperty.VALUE);
                return new C1000G(i, str, obj);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1000G)) {
                    return false;
                }
                C1000G g = (C1000G) obj;
                return this.checked == g.checked && C1907tw.OooO00o(this.display, g.display) && C1907tw.OooO00o(this.value, g.value);
            }

            public final int getChecked() {
                return this.checked;
            }

            public final String getDisplay() {
                return this.display;
            }

            public final Object getValue() {
                return this.value;
            }

            public int hashCode() {
                int i = this.checked * 31;
                String str = this.display;
                int i2 = 0;
                int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
                Object obj = this.value;
                if (obj != null) {
                    i2 = obj.hashCode();
                }
                return hashCode + i2;
            }

            public String toString() {
                return "G(checked=" + this.checked + ", display=" + this.display + ", value=" + this.value + ")";
            }
        }

        public SearchBox(String str, String str2, List<C1000G> list) {
            C1907tw.OooO0o0(str, "field");
            C1907tw.OooO0o0(str2, NotificationCompatJellybean.KEY_LABEL);
            C1907tw.OooO0o0(list, "list");
            this.field = str;
            this.label = str2;
            this.list = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SearchBox copy$default(SearchBox searchBox, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = searchBox.field;
            }
            if ((i & 2) != 0) {
                str2 = searchBox.label;
            }
            if ((i & 4) != 0) {
                list = searchBox.list;
            }
            return searchBox.copy(str, str2, list);
        }

        public final String component1() {
            return this.field;
        }

        public final String component2() {
            return this.label;
        }

        public final List<C1000G> component3() {
            return this.list;
        }

        public final SearchBox copy(String str, String str2, List<C1000G> list) {
            C1907tw.OooO0o0(str, "field");
            C1907tw.OooO0o0(str2, NotificationCompatJellybean.KEY_LABEL);
            C1907tw.OooO0o0(list, "list");
            return new SearchBox(str, str2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SearchBox)) {
                return false;
            }
            SearchBox searchBox = (SearchBox) obj;
            return C1907tw.OooO00o(this.field, searchBox.field) && C1907tw.OooO00o(this.label, searchBox.label) && C1907tw.OooO00o(this.list, searchBox.list);
        }

        public final String getField() {
            return this.field;
        }

        public final String getLabel() {
            return this.label;
        }

        public final List<C1000G> getList() {
            return this.list;
        }

        public int hashCode() {
            String str = this.field;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.label;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            List<C1000G> list = this.list;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "SearchBox(field=" + this.field + ", label=" + this.label + ", list=" + this.list + ")";
        }
    }

    public ClassifyEntity(BaseMoreEntity.C0997I i, List<SearchBox> list) {
        C1907tw.OooO0o0(i, "info");
        C1907tw.OooO0o0(list, "search_box");
        this.info = i;
        this.search_box = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ClassifyEntity copy$default(ClassifyEntity classifyEntity, BaseMoreEntity.C0997I i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = classifyEntity.info;
        }
        if ((i2 & 2) != 0) {
            list = classifyEntity.search_box;
        }
        return classifyEntity.copy(i, list);
    }

    public final BaseMoreEntity.C0997I component1() {
        return this.info;
    }

    public final List<SearchBox> component2() {
        return this.search_box;
    }

    public final ClassifyEntity copy(BaseMoreEntity.C0997I i, List<SearchBox> list) {
        C1907tw.OooO0o0(i, "info");
        C1907tw.OooO0o0(list, "search_box");
        return new ClassifyEntity(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassifyEntity)) {
            return false;
        }
        ClassifyEntity classifyEntity = (ClassifyEntity) obj;
        return C1907tw.OooO00o(this.info, classifyEntity.info) && C1907tw.OooO00o(this.search_box, classifyEntity.search_box);
    }

    public final BaseMoreEntity.C0997I getInfo() {
        return this.info;
    }

    public final List<SearchBox> getSearch_box() {
        return this.search_box;
    }

    public int hashCode() {
        BaseMoreEntity.C0997I i = this.info;
        int i2 = 0;
        int hashCode = (i != null ? i.hashCode() : 0) * 31;
        List<SearchBox> list = this.search_box;
        if (list != null) {
            i2 = list.hashCode();
        }
        return hashCode + i2;
    }

    public final void setInfo(BaseMoreEntity.C0997I i) {
        C1907tw.OooO0o0(i, "<set-?>");
        this.info = i;
    }

    public String toString() {
        return "ClassifyEntity(info=" + this.info + ", search_box=" + this.search_box + ")";
    }
}

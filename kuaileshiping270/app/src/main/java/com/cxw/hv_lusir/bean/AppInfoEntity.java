package com.cxw.hv_lusir.bean;

import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class AppInfoEntity {
    public final Data data;
    public final int status;

    /* loaded from: classes4.dex */
    public static final class Data {
        public final List<AvTag> avTag;

        /* renamed from: h */
        public final String f619h;

        /* renamed from: k */
        public final String f620k;
        public final List<Line> line;

        /* renamed from: r */
        public final String f621r;
        public final List<XiaoTag> xiaoTag;

        /* loaded from: classes4.dex */
        public static final class AvTag {

            /* renamed from: id */
            public final int f622id;
            public final String name;
            public final String tag;
            public final String type;

            public AvTag(int i, String str, String str2, String str3) {
                C1907tw.OooO0o0(str, "name");
                C1907tw.OooO0o0(str2, "tag");
                C1907tw.OooO0o0(str3, "type");
                this.f622id = i;
                this.name = str;
                this.tag = str2;
                this.type = str3;
            }

            public static /* synthetic */ AvTag copy$default(AvTag avTag, int i, String str, String str2, String str3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = avTag.f622id;
                }
                if ((i2 & 2) != 0) {
                    str = avTag.name;
                }
                if ((i2 & 4) != 0) {
                    str2 = avTag.tag;
                }
                if ((i2 & 8) != 0) {
                    str3 = avTag.type;
                }
                return avTag.copy(i, str, str2, str3);
            }

            public final int component1() {
                return this.f622id;
            }

            public final String component2() {
                return this.name;
            }

            public final String component3() {
                return this.tag;
            }

            public final String component4() {
                return this.type;
            }

            public final AvTag copy(int i, String str, String str2, String str3) {
                C1907tw.OooO0o0(str, "name");
                C1907tw.OooO0o0(str2, "tag");
                C1907tw.OooO0o0(str3, "type");
                return new AvTag(i, str, str2, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AvTag)) {
                    return false;
                }
                AvTag avTag = (AvTag) obj;
                return this.f622id == avTag.f622id && C1907tw.OooO00o(this.name, avTag.name) && C1907tw.OooO00o(this.tag, avTag.tag) && C1907tw.OooO00o(this.type, avTag.type);
            }

            public final int getId() {
                return this.f622id;
            }

            public final String getName() {
                return this.name;
            }

            public final String getTag() {
                return this.tag;
            }

            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                int i = this.f622id * 31;
                String str = this.name;
                int i2 = 0;
                int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
                String str2 = this.tag;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.type;
                if (str3 != null) {
                    i2 = str3.hashCode();
                }
                return hashCode2 + i2;
            }

            public String toString() {
                return "AvTag(id=" + this.f622id + ", name=" + this.name + ", tag=" + this.tag + ", type=" + this.type + ")";
            }
        }

        /* loaded from: classes4.dex */
        public static final class Line {
            public final String area;

            /* renamed from: id */
            public final int f623id;
            public final String url;

            public Line(String str, int i, String str2) {
                C1907tw.OooO0o0(str, "area");
                C1907tw.OooO0o0(str2, "url");
                this.area = str;
                this.f623id = i;
                this.url = str2;
            }

            public static /* synthetic */ Line copy$default(Line line, String str, int i, String str2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = line.area;
                }
                if ((i2 & 2) != 0) {
                    i = line.f623id;
                }
                if ((i2 & 4) != 0) {
                    str2 = line.url;
                }
                return line.copy(str, i, str2);
            }

            public final String component1() {
                return this.area;
            }

            public final int component2() {
                return this.f623id;
            }

            public final String component3() {
                return this.url;
            }

            public final Line copy(String str, int i, String str2) {
                C1907tw.OooO0o0(str, "area");
                C1907tw.OooO0o0(str2, "url");
                return new Line(str, i, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Line)) {
                    return false;
                }
                Line line = (Line) obj;
                return C1907tw.OooO00o(this.area, line.area) && this.f623id == line.f623id && C1907tw.OooO00o(this.url, line.url);
            }

            public final String getArea() {
                return this.area;
            }

            public final int getId() {
                return this.f623id;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                String str = this.area;
                int i = 0;
                int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f623id) * 31;
                String str2 = this.url;
                if (str2 != null) {
                    i = str2.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Line(area=" + this.area + ", id=" + this.f623id + ", url=" + this.url + ")";
            }
        }

        /* loaded from: classes4.dex */
        public static final class XiaoTag {

            /* renamed from: id */
            public final int f624id;
            public final String name;
            public final String tag;
            public final String type;

            public XiaoTag(int i, String str, String str2, String str3) {
                C1907tw.OooO0o0(str, "name");
                C1907tw.OooO0o0(str2, "tag");
                C1907tw.OooO0o0(str3, "type");
                this.f624id = i;
                this.name = str;
                this.tag = str2;
                this.type = str3;
            }

            public static /* synthetic */ XiaoTag copy$default(XiaoTag xiaoTag, int i, String str, String str2, String str3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = xiaoTag.f624id;
                }
                if ((i2 & 2) != 0) {
                    str = xiaoTag.name;
                }
                if ((i2 & 4) != 0) {
                    str2 = xiaoTag.tag;
                }
                if ((i2 & 8) != 0) {
                    str3 = xiaoTag.type;
                }
                return xiaoTag.copy(i, str, str2, str3);
            }

            public final int component1() {
                return this.f624id;
            }

            public final String component2() {
                return this.name;
            }

            public final String component3() {
                return this.tag;
            }

            public final String component4() {
                return this.type;
            }

            public final XiaoTag copy(int i, String str, String str2, String str3) {
                C1907tw.OooO0o0(str, "name");
                C1907tw.OooO0o0(str2, "tag");
                C1907tw.OooO0o0(str3, "type");
                return new XiaoTag(i, str, str2, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof XiaoTag)) {
                    return false;
                }
                XiaoTag xiaoTag = (XiaoTag) obj;
                return this.f624id == xiaoTag.f624id && C1907tw.OooO00o(this.name, xiaoTag.name) && C1907tw.OooO00o(this.tag, xiaoTag.tag) && C1907tw.OooO00o(this.type, xiaoTag.type);
            }

            public final int getId() {
                return this.f624id;
            }

            public final String getName() {
                return this.name;
            }

            public final String getTag() {
                return this.tag;
            }

            public final String getType() {
                return this.type;
            }

            public int hashCode() {
                int i = this.f624id * 31;
                String str = this.name;
                int i2 = 0;
                int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
                String str2 = this.tag;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.type;
                if (str3 != null) {
                    i2 = str3.hashCode();
                }
                return hashCode2 + i2;
            }

            public String toString() {
                return "XiaoTag(id=" + this.f624id + ", name=" + this.name + ", tag=" + this.tag + ", type=" + this.type + ")";
            }
        }

        public Data(List<AvTag> list, String str, String str2, List<Line> list2, String str3, List<XiaoTag> list3) {
            C1907tw.OooO0o0(list, "avTag");
            C1907tw.OooO0o0(str, "h");
            C1907tw.OooO0o0(str2, "k");
            C1907tw.OooO0o0(list2, "line");
            C1907tw.OooO0o0(str3, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
            C1907tw.OooO0o0(list3, "xiaoTag");
            this.avTag = list;
            this.f619h = str;
            this.f620k = str2;
            this.line = list2;
            this.f621r = str3;
            this.xiaoTag = list3;
        }

        public static /* synthetic */ Data copy$default(Data data, List list, String str, String str2, List list2, String str3, List list3, int i, Object obj) {
            List<AvTag> list4 = list;
            if ((i & 1) != 0) {
                list4 = data.avTag;
            }
            if ((i & 2) != 0) {
                str = data.f619h;
            }
            String str4 = str;
            if ((i & 4) != 0) {
                str2 = data.f620k;
            }
            String str5 = str2;
            List<Line> list5 = list2;
            if ((i & 8) != 0) {
                list5 = data.line;
            }
            List list6 = list5;
            if ((i & 16) != 0) {
                str3 = data.f621r;
            }
            String str6 = str3;
            List<XiaoTag> list7 = list3;
            if ((i & 32) != 0) {
                list7 = data.xiaoTag;
            }
            return data.copy(list4, str4, str5, list6, str6, list7);
        }

        public final List<AvTag> component1() {
            return this.avTag;
        }

        public final String component2() {
            return this.f619h;
        }

        public final String component3() {
            return this.f620k;
        }

        public final List<Line> component4() {
            return this.line;
        }

        public final String component5() {
            return this.f621r;
        }

        public final List<XiaoTag> component6() {
            return this.xiaoTag;
        }

        public final Data copy(List<AvTag> list, String str, String str2, List<Line> list2, String str3, List<XiaoTag> list3) {
            C1907tw.OooO0o0(list, "avTag");
            C1907tw.OooO0o0(str, "h");
            C1907tw.OooO0o0(str2, "k");
            C1907tw.OooO0o0(list2, "line");
            C1907tw.OooO0o0(str3, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
            C1907tw.OooO0o0(list3, "xiaoTag");
            return new Data(list, str, str2, list2, str3, list3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return C1907tw.OooO00o(this.avTag, data.avTag) && C1907tw.OooO00o(this.f619h, data.f619h) && C1907tw.OooO00o(this.f620k, data.f620k) && C1907tw.OooO00o(this.line, data.line) && C1907tw.OooO00o(this.f621r, data.f621r) && C1907tw.OooO00o(this.xiaoTag, data.xiaoTag);
        }

        public final List<AvTag> getAvTag() {
            return this.avTag;
        }

        public final String getH() {
            return this.f619h;
        }

        public final String getK() {
            return this.f620k;
        }

        public final List<Line> getLine() {
            return this.line;
        }

        public final String getR() {
            return this.f621r;
        }

        public final List<XiaoTag> getXiaoTag() {
            return this.xiaoTag;
        }

        public int hashCode() {
            List<AvTag> list = this.avTag;
            int i = 0;
            int hashCode = (list != null ? list.hashCode() : 0) * 31;
            String str = this.f619h;
            int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f620k;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            List<Line> list2 = this.line;
            int hashCode4 = (hashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31;
            String str3 = this.f621r;
            int hashCode5 = (hashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
            List<XiaoTag> list3 = this.xiaoTag;
            if (list3 != null) {
                i = list3.hashCode();
            }
            return hashCode5 + i;
        }

        public String toString() {
            return "Data(avTag=" + this.avTag + ", h=" + this.f619h + ", k=" + this.f620k + ", line=" + this.line + ", r=" + this.f621r + ", xiaoTag=" + this.xiaoTag + ")";
        }
    }

    public AppInfoEntity(Data data, int i) {
        C1907tw.OooO0o0(data, "data");
        this.data = data;
        this.status = i;
    }

    public static /* synthetic */ AppInfoEntity copy$default(AppInfoEntity appInfoEntity, Data data, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            data = appInfoEntity.data;
        }
        if ((i2 & 2) != 0) {
            i = appInfoEntity.status;
        }
        return appInfoEntity.copy(data, i);
    }

    public final Data component1() {
        return this.data;
    }

    public final int component2() {
        return this.status;
    }

    public final AppInfoEntity copy(Data data, int i) {
        C1907tw.OooO0o0(data, "data");
        return new AppInfoEntity(data, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppInfoEntity)) {
            return false;
        }
        AppInfoEntity appInfoEntity = (AppInfoEntity) obj;
        return C1907tw.OooO00o(this.data, appInfoEntity.data) && this.status == appInfoEntity.status;
    }

    public final Data getData() {
        return this.data;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        Data data = this.data;
        return ((data != null ? data.hashCode() : 0) * 31) + this.status;
    }

    public String toString() {
        return "AppInfoEntity(data=" + this.data + ", status=" + this.status + ")";
    }
}

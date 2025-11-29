package com.cxw.hv_lusir.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class VideoUrlLineEntity {
    public final C1012T data;
    public final List<Line> line;
    public final int status;

    /* loaded from: classes4.dex */
    public static final class Line {
        public final C2872Line line;

        /* renamed from: com.cxw.hv_lusir.bean.VideoUrlLineEntity$Line$Line  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C2872Line {
            public final String s240;
            public final String s720;

            public C2872Line(String str, String str2) {
                C1907tw.OooO0o0(str, "s240");
                C1907tw.OooO0o0(str2, "s720");
                this.s240 = str;
                this.s720 = str2;
            }

            public static /* synthetic */ C2872Line copy$default(C2872Line line, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = line.s240;
                }
                if ((i & 2) != 0) {
                    str2 = line.s720;
                }
                return line.copy(str, str2);
            }

            public final String component1() {
                return this.s240;
            }

            public final String component2() {
                return this.s720;
            }

            public final C2872Line copy(String str, String str2) {
                C1907tw.OooO0o0(str, "s240");
                C1907tw.OooO0o0(str2, "s720");
                return new C2872Line(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C2872Line)) {
                    return false;
                }
                C2872Line line = (C2872Line) obj;
                return C1907tw.OooO00o(this.s240, line.s240) && C1907tw.OooO00o(this.s720, line.s720);
            }

            public final String getS240() {
                return this.s240;
            }

            public final String getS720() {
                return this.s720;
            }

            public int hashCode() {
                String str = this.s240;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.s720;
                if (str2 != null) {
                    i = str2.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Line(s240=" + this.s240 + ", s720=" + this.s720 + ")";
            }
        }

        public Line(C2872Line line) {
            C1907tw.OooO0o0(line, "line");
            this.line = line;
        }

        public static /* synthetic */ Line copy$default(Line line, C2872Line line2, int i, Object obj) {
            if ((i & 1) != 0) {
                line2 = line.line;
            }
            return line.copy(line2);
        }

        public final C2872Line component1() {
            return this.line;
        }

        public final Line copy(C2872Line line) {
            C1907tw.OooO0o0(line, "line");
            return new Line(line);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof Line) && C1907tw.OooO00o(this.line, ((Line) obj).line);
            }
            return true;
        }

        public final C2872Line getLine() {
            return this.line;
        }

        public int hashCode() {
            C2872Line line = this.line;
            if (line != null) {
                return line.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "Line(line=" + this.line + ")";
        }
    }

    /* renamed from: com.cxw.hv_lusir.bean.VideoUrlLineEntity$T */
    /* loaded from: classes4.dex */
    public static final class C1012T {
        public final String cover_thumb;

        /* renamed from: id */
        public final int f629id;
        public final String title;
        public final String v_ext;

        public C1012T(String str, int i, String str2, String str3) {
            C1907tw.OooO0o0(str, "cover_thumb");
            C1907tw.OooO0o0(str2, "title");
            C1907tw.OooO0o0(str3, "v_ext");
            this.cover_thumb = str;
            this.f629id = i;
            this.title = str2;
            this.v_ext = str3;
        }

        public static /* synthetic */ C1012T copy$default(C1012T t, String str, int i, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = t.cover_thumb;
            }
            if ((i2 & 2) != 0) {
                i = t.f629id;
            }
            if ((i2 & 4) != 0) {
                str2 = t.title;
            }
            if ((i2 & 8) != 0) {
                str3 = t.v_ext;
            }
            return t.copy(str, i, str2, str3);
        }

        public final String component1() {
            return this.cover_thumb;
        }

        public final int component2() {
            return this.f629id;
        }

        public final String component3() {
            return this.title;
        }

        public final String component4() {
            return this.v_ext;
        }

        public final C1012T copy(String str, int i, String str2, String str3) {
            C1907tw.OooO0o0(str, "cover_thumb");
            C1907tw.OooO0o0(str2, "title");
            C1907tw.OooO0o0(str3, "v_ext");
            return new C1012T(str, i, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1012T)) {
                return false;
            }
            C1012T t = (C1012T) obj;
            return C1907tw.OooO00o(this.cover_thumb, t.cover_thumb) && this.f629id == t.f629id && C1907tw.OooO00o(this.title, t.title) && C1907tw.OooO00o(this.v_ext, t.v_ext);
        }

        public final String getCover_thumb() {
            return this.cover_thumb;
        }

        public final int getId() {
            return this.f629id;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getV_ext() {
            return this.v_ext;
        }

        public int hashCode() {
            String str = this.cover_thumb;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f629id) * 31;
            String str2 = this.title;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.v_ext;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "T(cover_thumb=" + this.cover_thumb + ", id=" + this.f629id + ", title=" + this.title + ", v_ext=" + this.v_ext + ")";
        }
    }

    public VideoUrlLineEntity(C1012T t, List<Line> list, int i) {
        C1907tw.OooO0o0(t, "data");
        C1907tw.OooO0o0(list, "line");
        this.data = t;
        this.line = list;
        this.status = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoUrlLineEntity copy$default(VideoUrlLineEntity videoUrlLineEntity, C1012T t, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            t = videoUrlLineEntity.data;
        }
        if ((i2 & 2) != 0) {
            list = videoUrlLineEntity.line;
        }
        if ((i2 & 4) != 0) {
            i = videoUrlLineEntity.status;
        }
        return videoUrlLineEntity.copy(t, list, i);
    }

    public final C1012T component1() {
        return this.data;
    }

    public final List<Line> component2() {
        return this.line;
    }

    public final int component3() {
        return this.status;
    }

    public final VideoUrlLineEntity copy(C1012T t, List<Line> list, int i) {
        C1907tw.OooO0o0(t, "data");
        C1907tw.OooO0o0(list, "line");
        return new VideoUrlLineEntity(t, list, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoUrlLineEntity)) {
            return false;
        }
        VideoUrlLineEntity videoUrlLineEntity = (VideoUrlLineEntity) obj;
        return C1907tw.OooO00o(this.data, videoUrlLineEntity.data) && C1907tw.OooO00o(this.line, videoUrlLineEntity.line) && this.status == videoUrlLineEntity.status;
    }

    public final C1012T getData() {
        return this.data;
    }

    public final List<Line> getLine() {
        return this.line;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        C1012T t = this.data;
        int i = 0;
        int hashCode = (t != null ? t.hashCode() : 0) * 31;
        List<Line> list = this.line;
        if (list != null) {
            i = list.hashCode();
        }
        return ((hashCode + i) * 31) + this.status;
    }

    public String toString() {
        return "VideoUrlLineEntity(data=" + this.data + ", line=" + this.line + ", status=" + this.status + ")";
    }
}

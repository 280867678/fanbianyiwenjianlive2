package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes4.dex */
public final class StationsEntity {
    public final List<Value> data;
    public final String domain;

    /* loaded from: classes4.dex */
    public static final class Value {
        public final int stationId;
        public final String stationName;
        public final int type;
        public final List<Video> videoList;

        /* loaded from: classes4.dex */
        public static final class Video {
            public final List<String> coverImg;
            public final int fakeLikes;

            /* renamed from: id */
            public final String f587id;
            public final List<String> newTags;
            public final String previewUrl;
            public final String title;
            public final List<String> verticalImg;
            public final int videoId;
            public final String videoUrl;

            public Video() {
                this(null, 0, null, null, null, null, null, null, 0, 511, null);
            }

            public Video(String str, int i, String str2, String str3, String str4, List<String> list, List<String> list2, List<String> list3, int i2) {
                C1907tw.OooO0o0(str, "id");
                C1907tw.OooO0o0(str2, "title");
                C1907tw.OooO0o0(str3, "videoUrl");
                C1907tw.OooO0o0(str4, "previewUrl");
                C1907tw.OooO0o0(list, "coverImg");
                C1907tw.OooO0o0(list2, "verticalImg");
                C1907tw.OooO0o0(list3, "newTags");
                this.f587id = str;
                this.videoId = i;
                this.title = str2;
                this.videoUrl = str3;
                this.previewUrl = str4;
                this.coverImg = list;
                this.verticalImg = list2;
                this.newTags = list3;
                this.fakeLikes = i2;
            }

            public final String component1() {
                return this.f587id;
            }

            public final int component2() {
                return this.videoId;
            }

            public final String component3() {
                return this.title;
            }

            public final String component4() {
                return this.videoUrl;
            }

            public final String component5() {
                return this.previewUrl;
            }

            public final List<String> component6() {
                return this.coverImg;
            }

            public final List<String> component7() {
                return this.verticalImg;
            }

            public final List<String> component8() {
                return this.newTags;
            }

            public final int component9() {
                return this.fakeLikes;
            }

            public final Video copy(String str, int i, String str2, String str3, String str4, List<String> list, List<String> list2, List<String> list3, int i2) {
                C1907tw.OooO0o0(str, "id");
                C1907tw.OooO0o0(str2, "title");
                C1907tw.OooO0o0(str3, "videoUrl");
                C1907tw.OooO0o0(str4, "previewUrl");
                C1907tw.OooO0o0(list, "coverImg");
                C1907tw.OooO0o0(list2, "verticalImg");
                C1907tw.OooO0o0(list3, "newTags");
                return new Video(str, i, str2, str3, str4, list, list2, list3, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Video)) {
                    return false;
                }
                Video video = (Video) obj;
                return C1907tw.OooO00o(this.f587id, video.f587id) && this.videoId == video.videoId && C1907tw.OooO00o(this.title, video.title) && C1907tw.OooO00o(this.videoUrl, video.videoUrl) && C1907tw.OooO00o(this.previewUrl, video.previewUrl) && C1907tw.OooO00o(this.coverImg, video.coverImg) && C1907tw.OooO00o(this.verticalImg, video.verticalImg) && C1907tw.OooO00o(this.newTags, video.newTags) && this.fakeLikes == video.fakeLikes;
            }

            public final List<String> getCoverImg() {
                return this.coverImg;
            }

            public final int getFakeLikes() {
                return this.fakeLikes;
            }

            public final String getId() {
                return this.f587id;
            }

            public final List<String> getNewTags() {
                return this.newTags;
            }

            public final String getPreviewUrl() {
                return this.previewUrl;
            }

            public final String getTitle() {
                return this.title;
            }

            public final List<String> getVerticalImg() {
                return this.verticalImg;
            }

            public final int getVideoId() {
                return this.videoId;
            }

            public final String getVideoUrl() {
                return this.videoUrl;
            }

            public int hashCode() {
                String str = this.f587id;
                int i = 0;
                int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.videoId) * 31;
                String str2 = this.title;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.videoUrl;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.previewUrl;
                int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
                List<String> list = this.coverImg;
                int hashCode5 = (hashCode4 + (list != null ? list.hashCode() : 0)) * 31;
                List<String> list2 = this.verticalImg;
                int hashCode6 = (hashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31;
                List<String> list3 = this.newTags;
                if (list3 != null) {
                    i = list3.hashCode();
                }
                return ((hashCode6 + i) * 31) + this.fakeLikes;
            }

            public String toString() {
                return "Video(id=" + this.f587id + ", videoId=" + this.videoId + ", title=" + this.title + ", videoUrl=" + this.videoUrl + ", previewUrl=" + this.previewUrl + ", coverImg=" + this.coverImg + ", verticalImg=" + this.verticalImg + ", newTags=" + this.newTags + ", fakeLikes=" + this.fakeLikes + ")";
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public /* synthetic */ Video(java.lang.String r11, int r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.util.List r16, java.util.List r17, java.util.List r18, int r19, int r20, com.google.android.exoplayer2.util.C1728ow r21) {
                /*
                    r10 = this;
                    r0 = r20
                    r1 = r0 & 1
                    java.lang.String r2 = ""
                    if (r1 == 0) goto La
                    r1 = r2
                    goto Lb
                La:
                    r1 = r11
                Lb:
                    r3 = r0 & 2
                    r4 = 0
                    if (r3 == 0) goto L12
                    r3 = 0
                    goto L13
                L12:
                    r3 = r12
                L13:
                    r5 = r0 & 4
                    if (r5 == 0) goto L19
                    r5 = r2
                    goto L1a
                L19:
                    r5 = r13
                L1a:
                    r6 = r0 & 8
                    if (r6 == 0) goto L20
                    r6 = r2
                    goto L21
                L20:
                    r6 = r14
                L21:
                    r7 = r0 & 16
                    if (r7 == 0) goto L26
                    goto L27
                L26:
                    r2 = r15
                L27:
                    r7 = r0 & 32
                    if (r7 == 0) goto L31
                    java.util.ArrayList r7 = new java.util.ArrayList
                    r7.<init>()
                    goto L33
                L31:
                    r7 = r16
                L33:
                    r8 = r0 & 64
                    if (r8 == 0) goto L3d
                    java.util.ArrayList r8 = new java.util.ArrayList
                    r8.<init>()
                    goto L3f
                L3d:
                    r8 = r17
                L3f:
                    r9 = r0 & 128(0x80, float:1.794E-43)
                    if (r9 == 0) goto L49
                    java.util.ArrayList r9 = new java.util.ArrayList
                    r9.<init>()
                    goto L4b
                L49:
                    r9 = r18
                L4b:
                    r0 = r0 & 256(0x100, float:3.59E-43)
                    if (r0 == 0) goto L50
                    goto L52
                L50:
                    r4 = r19
                L52:
                    r11 = r10
                    r12 = r1
                    r13 = r3
                    r14 = r5
                    r15 = r6
                    r16 = r2
                    r17 = r7
                    r18 = r8
                    r19 = r9
                    r20 = r4
                    r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.cxw.hv_lsj.bean.StationsEntity.Value.Video.<init>(java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.util.List, java.util.List, int, int, com.google.android.exoplayer2.util.ow):void");
            }
        }

        public Value(int i, String str, int i2, List<Video> list) {
            C1907tw.OooO0o0(str, "stationName");
            C1907tw.OooO0o0(list, "videoList");
            this.stationId = i;
            this.stationName = str;
            this.type = i2;
            this.videoList = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Value copy$default(Value value, int i, String str, int i2, List list, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = value.stationId;
            }
            if ((i3 & 2) != 0) {
                str = value.stationName;
            }
            if ((i3 & 4) != 0) {
                i2 = value.type;
            }
            if ((i3 & 8) != 0) {
                list = value.videoList;
            }
            return value.copy(i, str, i2, list);
        }

        public final int component1() {
            return this.stationId;
        }

        public final String component2() {
            return this.stationName;
        }

        public final int component3() {
            return this.type;
        }

        public final List<Video> component4() {
            return this.videoList;
        }

        public final Value copy(int i, String str, int i2, List<Video> list) {
            C1907tw.OooO0o0(str, "stationName");
            C1907tw.OooO0o0(list, "videoList");
            return new Value(i, str, i2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Value)) {
                return false;
            }
            Value value = (Value) obj;
            return this.stationId == value.stationId && C1907tw.OooO00o(this.stationName, value.stationName) && this.type == value.type && C1907tw.OooO00o(this.videoList, value.videoList);
        }

        public final int getStationId() {
            return this.stationId;
        }

        public final String getStationName() {
            return this.stationName;
        }

        public final int getType() {
            return this.type;
        }

        public final List<Video> getVideoList() {
            return this.videoList;
        }

        public int hashCode() {
            int i = this.stationId * 31;
            String str = this.stationName;
            int i2 = 0;
            int hashCode = (((i + (str != null ? str.hashCode() : 0)) * 31) + this.type) * 31;
            List<Video> list = this.videoList;
            if (list != null) {
                i2 = list.hashCode();
            }
            return hashCode + i2;
        }

        public String toString() {
            return "Value(stationId=" + this.stationId + ", stationName=" + this.stationName + ", type=" + this.type + ", videoList=" + this.videoList + ")";
        }
    }

    public StationsEntity(List<Value> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StationsEntity copy$default(StationsEntity stationsEntity, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = stationsEntity.data;
        }
        if ((i & 2) != 0) {
            str = stationsEntity.domain;
        }
        return stationsEntity.copy(list, str);
    }

    public final List<Value> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final StationsEntity copy(List<Value> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new StationsEntity(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StationsEntity)) {
            return false;
        }
        StationsEntity stationsEntity = (StationsEntity) obj;
        return C1907tw.OooO00o(this.data, stationsEntity.data) && C1907tw.OooO00o(this.domain, stationsEntity.domain);
    }

    public final List<Value> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public int hashCode() {
        List<Value> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "StationsEntity(data=" + this.data + ", domain=" + this.domain + ")";
    }
}

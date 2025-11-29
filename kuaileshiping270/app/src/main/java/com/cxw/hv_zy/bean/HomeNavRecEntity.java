package com.cxw.hv_zy.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class HomeNavRecEntity {
    public final List<Data> data;
    public final String domain;

    /* loaded from: classes6.dex */
    public static final class Data {
        public final String coverImg;
        public final String info;
        public final Resp listMainVideoResp;
        public final int stationId;
        public final String stationName;
        public final int type;
        public final List<VideoChoice> videoChoiceList;
        public final List<Video> videoList;

        /* loaded from: classes6.dex */
        public static final class Resp {
            public final List<Video> list;
            public final List<Video> mainVideo;

            public Resp(List<Video> list, List<Video> list2) {
                C1907tw.OooO0o0(list, "mainVideo");
                C1907tw.OooO0o0(list2, "list");
                this.mainVideo = list;
                this.list = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Resp copy$default(Resp resp, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = resp.mainVideo;
                }
                if ((i & 2) != 0) {
                    list2 = resp.list;
                }
                return resp.copy(list, list2);
            }

            public final List<Video> component1() {
                return this.mainVideo;
            }

            public final List<Video> component2() {
                return this.list;
            }

            public final Resp copy(List<Video> list, List<Video> list2) {
                C1907tw.OooO0o0(list, "mainVideo");
                C1907tw.OooO0o0(list2, "list");
                return new Resp(list, list2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Resp)) {
                    return false;
                }
                Resp resp = (Resp) obj;
                return C1907tw.OooO00o(this.mainVideo, resp.mainVideo) && C1907tw.OooO00o(this.list, resp.list);
            }

            public final List<Video> getList() {
                return this.list;
            }

            public final List<Video> getMainVideo() {
                return this.mainVideo;
            }

            public int hashCode() {
                List<Video> list = this.mainVideo;
                int i = 0;
                int hashCode = (list != null ? list.hashCode() : 0) * 31;
                List<Video> list2 = this.list;
                if (list2 != null) {
                    i = list2.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Resp(mainVideo=" + this.mainVideo + ", list=" + this.list + ")";
            }
        }

        /* loaded from: classes6.dex */
        public static final class VideoChoice {
            public final int choiceId;
            public final String choiceTitle;
            public final String stationImg;
            public final List<Video> videoList;

            public VideoChoice(int i, String str, String str2, List<Video> list) {
                C1907tw.OooO0o0(str, "choiceTitle");
                C1907tw.OooO0o0(str2, "stationImg");
                C1907tw.OooO0o0(list, "videoList");
                this.choiceId = i;
                this.choiceTitle = str;
                this.stationImg = str2;
                this.videoList = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ VideoChoice copy$default(VideoChoice videoChoice, int i, String str, String str2, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = videoChoice.choiceId;
                }
                if ((i2 & 2) != 0) {
                    str = videoChoice.choiceTitle;
                }
                if ((i2 & 4) != 0) {
                    str2 = videoChoice.stationImg;
                }
                if ((i2 & 8) != 0) {
                    list = videoChoice.videoList;
                }
                return videoChoice.copy(i, str, str2, list);
            }

            public final int component1() {
                return this.choiceId;
            }

            public final String component2() {
                return this.choiceTitle;
            }

            public final String component3() {
                return this.stationImg;
            }

            public final List<Video> component4() {
                return this.videoList;
            }

            public final VideoChoice copy(int i, String str, String str2, List<Video> list) {
                C1907tw.OooO0o0(str, "choiceTitle");
                C1907tw.OooO0o0(str2, "stationImg");
                C1907tw.OooO0o0(list, "videoList");
                return new VideoChoice(i, str, str2, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof VideoChoice)) {
                    return false;
                }
                VideoChoice videoChoice = (VideoChoice) obj;
                return this.choiceId == videoChoice.choiceId && C1907tw.OooO00o(this.choiceTitle, videoChoice.choiceTitle) && C1907tw.OooO00o(this.stationImg, videoChoice.stationImg) && C1907tw.OooO00o(this.videoList, videoChoice.videoList);
            }

            public final int getChoiceId() {
                return this.choiceId;
            }

            public final String getChoiceTitle() {
                return this.choiceTitle;
            }

            public final String getStationImg() {
                return this.stationImg;
            }

            public final List<Video> getVideoList() {
                return this.videoList;
            }

            public int hashCode() {
                int i = this.choiceId * 31;
                String str = this.choiceTitle;
                int i2 = 0;
                int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
                String str2 = this.stationImg;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                List<Video> list = this.videoList;
                if (list != null) {
                    i2 = list.hashCode();
                }
                return hashCode2 + i2;
            }

            public String toString() {
                return "VideoChoice(choiceId=" + this.choiceId + ", choiceTitle=" + this.choiceTitle + ", stationImg=" + this.stationImg + ", videoList=" + this.videoList + ")";
            }
        }

        public Data(int i, String str, String str2, int i2, String str3, Resp resp, List<VideoChoice> list, List<Video> list2) {
            C1907tw.OooO0o0(str, "stationName");
            C1907tw.OooO0o0(str2, "coverImg");
            C1907tw.OooO0o0(str3, "info");
            C1907tw.OooO0o0(resp, "listMainVideoResp");
            C1907tw.OooO0o0(list, "videoChoiceList");
            C1907tw.OooO0o0(list2, "videoList");
            this.stationId = i;
            this.stationName = str;
            this.coverImg = str2;
            this.type = i2;
            this.info = str3;
            this.listMainVideoResp = resp;
            this.videoChoiceList = list;
            this.videoList = list2;
        }

        public final int component1() {
            return this.stationId;
        }

        public final String component2() {
            return this.stationName;
        }

        public final String component3() {
            return this.coverImg;
        }

        public final int component4() {
            return this.type;
        }

        public final String component5() {
            return this.info;
        }

        public final Resp component6() {
            return this.listMainVideoResp;
        }

        public final List<VideoChoice> component7() {
            return this.videoChoiceList;
        }

        public final List<Video> component8() {
            return this.videoList;
        }

        public final Data copy(int i, String str, String str2, int i2, String str3, Resp resp, List<VideoChoice> list, List<Video> list2) {
            C1907tw.OooO0o0(str, "stationName");
            C1907tw.OooO0o0(str2, "coverImg");
            C1907tw.OooO0o0(str3, "info");
            C1907tw.OooO0o0(resp, "listMainVideoResp");
            C1907tw.OooO0o0(list, "videoChoiceList");
            C1907tw.OooO0o0(list2, "videoList");
            return new Data(i, str, str2, i2, str3, resp, list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return this.stationId == data.stationId && C1907tw.OooO00o(this.stationName, data.stationName) && C1907tw.OooO00o(this.coverImg, data.coverImg) && this.type == data.type && C1907tw.OooO00o(this.info, data.info) && C1907tw.OooO00o(this.listMainVideoResp, data.listMainVideoResp) && C1907tw.OooO00o(this.videoChoiceList, data.videoChoiceList) && C1907tw.OooO00o(this.videoList, data.videoList);
        }

        public final String getCoverImg() {
            return this.coverImg;
        }

        public final String getInfo() {
            return this.info;
        }

        public final Resp getListMainVideoResp() {
            return this.listMainVideoResp;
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

        public final List<VideoChoice> getVideoChoiceList() {
            return this.videoChoiceList;
        }

        public final List<Video> getVideoList() {
            return this.videoList;
        }

        public int hashCode() {
            int i = this.stationId * 31;
            String str = this.stationName;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.coverImg;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.type) * 31;
            String str3 = this.info;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            Resp resp = this.listMainVideoResp;
            int hashCode4 = (hashCode3 + (resp != null ? resp.hashCode() : 0)) * 31;
            List<VideoChoice> list = this.videoChoiceList;
            int hashCode5 = (hashCode4 + (list != null ? list.hashCode() : 0)) * 31;
            List<Video> list2 = this.videoList;
            if (list2 != null) {
                i2 = list2.hashCode();
            }
            return hashCode5 + i2;
        }

        public String toString() {
            return "Data(stationId=" + this.stationId + ", stationName=" + this.stationName + ", coverImg=" + this.coverImg + ", type=" + this.type + ", info=" + this.info + ", listMainVideoResp=" + this.listMainVideoResp + ", videoChoiceList=" + this.videoChoiceList + ", videoList=" + this.videoList + ")";
        }
    }

    public HomeNavRecEntity(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        this.data = list;
        this.domain = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeNavRecEntity copy$default(HomeNavRecEntity homeNavRecEntity, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = homeNavRecEntity.data;
        }
        if ((i & 2) != 0) {
            str = homeNavRecEntity.domain;
        }
        return homeNavRecEntity.copy(list, str);
    }

    public final List<Data> component1() {
        return this.data;
    }

    public final String component2() {
        return this.domain;
    }

    public final HomeNavRecEntity copy(List<Data> list, String str) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "domain");
        return new HomeNavRecEntity(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeNavRecEntity)) {
            return false;
        }
        HomeNavRecEntity homeNavRecEntity = (HomeNavRecEntity) obj;
        return C1907tw.OooO00o(this.data, homeNavRecEntity.data) && C1907tw.OooO00o(this.domain, homeNavRecEntity.domain);
    }

    public final List<Data> getData() {
        return this.data;
    }

    public final String getDomain() {
        return this.domain;
    }

    public int hashCode() {
        List<Data> list = this.data;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.domain;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "HomeNavRecEntity(data=" + this.data + ", domain=" + this.domain + ")";
    }
}

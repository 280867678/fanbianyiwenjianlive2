package com.cxw.hv_bl.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes3.dex */
public final class ActorEntity {
    public final List<AllArtist> allArtist;
    public final List<HotArtist> hotArtist;

    /* loaded from: classes3.dex */
    public static final class AllArtist {
        public final String letter;
        public final List<C0985T> list;

        /* renamed from: com.cxw.hv_bl.bean.ActorEntity$AllArtist$T */
        /* loaded from: classes3.dex */
        public static final class C0985T {
            public final String artist;

            /* renamed from: id */
            public final int f214id;
            public final String image;
            public final Imagebase64 imagebase64;
            public final int isHot;
            public final String letter;

            /* renamed from: com.cxw.hv_bl.bean.ActorEntity$AllArtist$T$Imagebase64 */
            /* loaded from: classes3.dex */
            public static final class Imagebase64 {
                public final String type;
                public final String url;

                public Imagebase64(String str, String str2) {
                    C1907tw.OooO0o0(str, "type");
                    C1907tw.OooO0o0(str2, "url");
                    this.type = str;
                    this.url = str2;
                }

                public static /* synthetic */ Imagebase64 copy$default(Imagebase64 imagebase64, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = imagebase64.type;
                    }
                    if ((i & 2) != 0) {
                        str2 = imagebase64.url;
                    }
                    return imagebase64.copy(str, str2);
                }

                public final String component1() {
                    return this.type;
                }

                public final String component2() {
                    return this.url;
                }

                public final Imagebase64 copy(String str, String str2) {
                    C1907tw.OooO0o0(str, "type");
                    C1907tw.OooO0o0(str2, "url");
                    return new Imagebase64(str, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Imagebase64)) {
                        return false;
                    }
                    Imagebase64 imagebase64 = (Imagebase64) obj;
                    return C1907tw.OooO00o(this.type, imagebase64.type) && C1907tw.OooO00o(this.url, imagebase64.url);
                }

                public final String getType() {
                    return this.type;
                }

                public final String getUrl() {
                    return this.url;
                }

                public int hashCode() {
                    String str = this.type;
                    int i = 0;
                    int hashCode = (str != null ? str.hashCode() : 0) * 31;
                    String str2 = this.url;
                    if (str2 != null) {
                        i = str2.hashCode();
                    }
                    return hashCode + i;
                }

                public String toString() {
                    return "Imagebase64(type=" + this.type + ", url=" + this.url + ")";
                }
            }

            public C0985T(String str, int i, int i2, String str2, String str3, Imagebase64 imagebase64) {
                C1907tw.OooO0o0(str, "artist");
                C1907tw.OooO0o0(str2, TtmlNode.TAG_IMAGE);
                C1907tw.OooO0o0(str3, "letter");
                C1907tw.OooO0o0(imagebase64, "imagebase64");
                this.artist = str;
                this.f214id = i;
                this.isHot = i2;
                this.image = str2;
                this.letter = str3;
                this.imagebase64 = imagebase64;
            }

            public static /* synthetic */ C0985T copy$default(C0985T t, String str, int i, int i2, String str2, String str3, Imagebase64 imagebase64, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    str = t.artist;
                }
                if ((i3 & 2) != 0) {
                    i = t.f214id;
                }
                int i4 = i;
                if ((i3 & 4) != 0) {
                    i2 = t.isHot;
                }
                int i5 = i2;
                if ((i3 & 8) != 0) {
                    str2 = t.image;
                }
                String str4 = str2;
                if ((i3 & 16) != 0) {
                    str3 = t.letter;
                }
                String str5 = str3;
                if ((i3 & 32) != 0) {
                    imagebase64 = t.imagebase64;
                }
                return t.copy(str, i4, i5, str4, str5, imagebase64);
            }

            public final String component1() {
                return this.artist;
            }

            public final int component2() {
                return this.f214id;
            }

            public final int component3() {
                return this.isHot;
            }

            public final String component4() {
                return this.image;
            }

            public final String component5() {
                return this.letter;
            }

            public final Imagebase64 component6() {
                return this.imagebase64;
            }

            public final C0985T copy(String str, int i, int i2, String str2, String str3, Imagebase64 imagebase64) {
                C1907tw.OooO0o0(str, "artist");
                C1907tw.OooO0o0(str2, TtmlNode.TAG_IMAGE);
                C1907tw.OooO0o0(str3, "letter");
                C1907tw.OooO0o0(imagebase64, "imagebase64");
                return new C0985T(str, i, i2, str2, str3, imagebase64);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0985T)) {
                    return false;
                }
                C0985T t = (C0985T) obj;
                return C1907tw.OooO00o(this.artist, t.artist) && this.f214id == t.f214id && this.isHot == t.isHot && C1907tw.OooO00o(this.image, t.image) && C1907tw.OooO00o(this.letter, t.letter) && C1907tw.OooO00o(this.imagebase64, t.imagebase64);
            }

            public final String getArtist() {
                return this.artist;
            }

            public final int getId() {
                return this.f214id;
            }

            public final String getImage() {
                return this.image;
            }

            public final Imagebase64 getImagebase64() {
                return this.imagebase64;
            }

            public final String getLetter() {
                return this.letter;
            }

            public int hashCode() {
                String str = this.artist;
                int i = 0;
                int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.f214id) * 31) + this.isHot) * 31;
                String str2 = this.image;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.letter;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                Imagebase64 imagebase64 = this.imagebase64;
                if (imagebase64 != null) {
                    i = imagebase64.hashCode();
                }
                return hashCode3 + i;
            }

            public final int isHot() {
                return this.isHot;
            }

            public String toString() {
                return "T(artist=" + this.artist + ", id=" + this.f214id + ", isHot=" + this.isHot + ", image=" + this.image + ", letter=" + this.letter + ", imagebase64=" + this.imagebase64 + ")";
            }
        }

        public AllArtist(String str, List<C0985T> list) {
            C1907tw.OooO0o0(str, "letter");
            C1907tw.OooO0o0(list, "list");
            this.letter = str;
            this.list = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AllArtist copy$default(AllArtist allArtist, String str, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = allArtist.letter;
            }
            if ((i & 2) != 0) {
                list = allArtist.list;
            }
            return allArtist.copy(str, list);
        }

        public final String component1() {
            return this.letter;
        }

        public final List<C0985T> component2() {
            return this.list;
        }

        public final AllArtist copy(String str, List<C0985T> list) {
            C1907tw.OooO0o0(str, "letter");
            C1907tw.OooO0o0(list, "list");
            return new AllArtist(str, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AllArtist)) {
                return false;
            }
            AllArtist allArtist = (AllArtist) obj;
            return C1907tw.OooO00o(this.letter, allArtist.letter) && C1907tw.OooO00o(this.list, allArtist.list);
        }

        public final String getLetter() {
            return this.letter;
        }

        public final List<C0985T> getList() {
            return this.list;
        }

        public int hashCode() {
            String str = this.letter;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            List<C0985T> list = this.list;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "AllArtist(letter=" + this.letter + ", list=" + this.list + ")";
        }
    }

    /* loaded from: classes3.dex */
    public static final class HotArtist {
        public final String artist;

        /* renamed from: id */
        public final int f215id;
        public final String image;
        public final Imagebase64 imagebase64;
        public final int isHot;
        public final String letter;

        /* loaded from: classes3.dex */
        public static final class Imagebase64 {
            public final String type;
            public final String url;

            public Imagebase64(String str, String str2) {
                C1907tw.OooO0o0(str, "type");
                C1907tw.OooO0o0(str2, "url");
                this.type = str;
                this.url = str2;
            }

            public static /* synthetic */ Imagebase64 copy$default(Imagebase64 imagebase64, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = imagebase64.type;
                }
                if ((i & 2) != 0) {
                    str2 = imagebase64.url;
                }
                return imagebase64.copy(str, str2);
            }

            public final String component1() {
                return this.type;
            }

            public final String component2() {
                return this.url;
            }

            public final Imagebase64 copy(String str, String str2) {
                C1907tw.OooO0o0(str, "type");
                C1907tw.OooO0o0(str2, "url");
                return new Imagebase64(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Imagebase64)) {
                    return false;
                }
                Imagebase64 imagebase64 = (Imagebase64) obj;
                return C1907tw.OooO00o(this.type, imagebase64.type) && C1907tw.OooO00o(this.url, imagebase64.url);
            }

            public final String getType() {
                return this.type;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                String str = this.type;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.url;
                if (str2 != null) {
                    i = str2.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Imagebase64(type=" + this.type + ", url=" + this.url + ")";
            }
        }

        public HotArtist(String str, String str2, int i, int i2, String str3, Imagebase64 imagebase64) {
            C1907tw.OooO0o0(str, "artist");
            C1907tw.OooO0o0(str2, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str3, "letter");
            C1907tw.OooO0o0(imagebase64, "imagebase64");
            this.artist = str;
            this.image = str2;
            this.f215id = i;
            this.isHot = i2;
            this.letter = str3;
            this.imagebase64 = imagebase64;
        }

        public static /* synthetic */ HotArtist copy$default(HotArtist hotArtist, String str, String str2, int i, int i2, String str3, Imagebase64 imagebase64, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = hotArtist.artist;
            }
            if ((i3 & 2) != 0) {
                str2 = hotArtist.image;
            }
            String str4 = str2;
            if ((i3 & 4) != 0) {
                i = hotArtist.f215id;
            }
            int i4 = i;
            if ((i3 & 8) != 0) {
                i2 = hotArtist.isHot;
            }
            int i5 = i2;
            if ((i3 & 16) != 0) {
                str3 = hotArtist.letter;
            }
            String str5 = str3;
            if ((i3 & 32) != 0) {
                imagebase64 = hotArtist.imagebase64;
            }
            return hotArtist.copy(str, str4, i4, i5, str5, imagebase64);
        }

        public final String component1() {
            return this.artist;
        }

        public final String component2() {
            return this.image;
        }

        public final int component3() {
            return this.f215id;
        }

        public final int component4() {
            return this.isHot;
        }

        public final String component5() {
            return this.letter;
        }

        public final Imagebase64 component6() {
            return this.imagebase64;
        }

        public final HotArtist copy(String str, String str2, int i, int i2, String str3, Imagebase64 imagebase64) {
            C1907tw.OooO0o0(str, "artist");
            C1907tw.OooO0o0(str2, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str3, "letter");
            C1907tw.OooO0o0(imagebase64, "imagebase64");
            return new HotArtist(str, str2, i, i2, str3, imagebase64);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HotArtist)) {
                return false;
            }
            HotArtist hotArtist = (HotArtist) obj;
            return C1907tw.OooO00o(this.artist, hotArtist.artist) && C1907tw.OooO00o(this.image, hotArtist.image) && this.f215id == hotArtist.f215id && this.isHot == hotArtist.isHot && C1907tw.OooO00o(this.letter, hotArtist.letter) && C1907tw.OooO00o(this.imagebase64, hotArtist.imagebase64);
        }

        public final String getArtist() {
            return this.artist;
        }

        public final int getId() {
            return this.f215id;
        }

        public final String getImage() {
            return this.image;
        }

        public final Imagebase64 getImagebase64() {
            return this.imagebase64;
        }

        public final String getLetter() {
            return this.letter;
        }

        public int hashCode() {
            String str = this.artist;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.image;
            int hashCode2 = (((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f215id) * 31) + this.isHot) * 31;
            String str3 = this.letter;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            Imagebase64 imagebase64 = this.imagebase64;
            if (imagebase64 != null) {
                i = imagebase64.hashCode();
            }
            return hashCode3 + i;
        }

        public final int isHot() {
            return this.isHot;
        }

        public String toString() {
            return "HotArtist(artist=" + this.artist + ", image=" + this.image + ", id=" + this.f215id + ", isHot=" + this.isHot + ", letter=" + this.letter + ", imagebase64=" + this.imagebase64 + ")";
        }
    }

    public ActorEntity(List<AllArtist> list, List<HotArtist> list2) {
        C1907tw.OooO0o0(list, "allArtist");
        C1907tw.OooO0o0(list2, "hotArtist");
        this.allArtist = list;
        this.hotArtist = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ActorEntity copy$default(ActorEntity actorEntity, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = actorEntity.allArtist;
        }
        if ((i & 2) != 0) {
            list2 = actorEntity.hotArtist;
        }
        return actorEntity.copy(list, list2);
    }

    public final List<AllArtist> component1() {
        return this.allArtist;
    }

    public final List<HotArtist> component2() {
        return this.hotArtist;
    }

    public final ActorEntity copy(List<AllArtist> list, List<HotArtist> list2) {
        C1907tw.OooO0o0(list, "allArtist");
        C1907tw.OooO0o0(list2, "hotArtist");
        return new ActorEntity(list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActorEntity)) {
            return false;
        }
        ActorEntity actorEntity = (ActorEntity) obj;
        return C1907tw.OooO00o(this.allArtist, actorEntity.allArtist) && C1907tw.OooO00o(this.hotArtist, actorEntity.hotArtist);
    }

    public final List<AllArtist> getAllArtist() {
        return this.allArtist;
    }

    public final List<HotArtist> getHotArtist() {
        return this.hotArtist;
    }

    public int hashCode() {
        List<AllArtist> list = this.allArtist;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<HotArtist> list2 = this.hotArtist;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ActorEntity(allArtist=" + this.allArtist + ", hotArtist=" + this.hotArtist + ")";
    }
}

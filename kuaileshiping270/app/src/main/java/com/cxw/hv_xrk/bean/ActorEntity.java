package com.cxw.hv_xrk.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class ActorEntity {
    public final List<AllArtist> allArtist;
    public final List<AllArtist.C1028T> hotArtist;

    /* loaded from: classes5.dex */
    public static final class AllArtist {
        public final String letter;
        public final List<C1028T> list;

        /* renamed from: com.cxw.hv_xrk.bean.ActorEntity$AllArtist$T */
        /* loaded from: classes5.dex */
        public static final class C1028T {
            public final String artist;

            /* renamed from: id */
            public final int f990id;
            public final String image;
            public final Imagebase64 imagebase64;

            /* renamed from: com.cxw.hv_xrk.bean.ActorEntity$AllArtist$T$Imagebase64 */
            /* loaded from: classes5.dex */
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

            public C1028T(int i, String str, String str2, Imagebase64 imagebase64) {
                C1907tw.OooO0o0(str, "artist");
                C1907tw.OooO0o0(str2, TtmlNode.TAG_IMAGE);
                C1907tw.OooO0o0(imagebase64, "imagebase64");
                this.f990id = i;
                this.artist = str;
                this.image = str2;
                this.imagebase64 = imagebase64;
            }

            public static /* synthetic */ C1028T copy$default(C1028T t, int i, String str, String str2, Imagebase64 imagebase64, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = t.f990id;
                }
                if ((i2 & 2) != 0) {
                    str = t.artist;
                }
                if ((i2 & 4) != 0) {
                    str2 = t.image;
                }
                if ((i2 & 8) != 0) {
                    imagebase64 = t.imagebase64;
                }
                return t.copy(i, str, str2, imagebase64);
            }

            public final int component1() {
                return this.f990id;
            }

            public final String component2() {
                return this.artist;
            }

            public final String component3() {
                return this.image;
            }

            public final Imagebase64 component4() {
                return this.imagebase64;
            }

            public final C1028T copy(int i, String str, String str2, Imagebase64 imagebase64) {
                C1907tw.OooO0o0(str, "artist");
                C1907tw.OooO0o0(str2, TtmlNode.TAG_IMAGE);
                C1907tw.OooO0o0(imagebase64, "imagebase64");
                return new C1028T(i, str, str2, imagebase64);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C1028T)) {
                    return false;
                }
                C1028T t = (C1028T) obj;
                return this.f990id == t.f990id && C1907tw.OooO00o(this.artist, t.artist) && C1907tw.OooO00o(this.image, t.image) && C1907tw.OooO00o(this.imagebase64, t.imagebase64);
            }

            public final String getArtist() {
                return this.artist;
            }

            public final int getId() {
                return this.f990id;
            }

            public final String getImage() {
                return this.image;
            }

            public final Imagebase64 getImagebase64() {
                return this.imagebase64;
            }

            public int hashCode() {
                int i = this.f990id * 31;
                String str = this.artist;
                int i2 = 0;
                int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
                String str2 = this.image;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                Imagebase64 imagebase64 = this.imagebase64;
                if (imagebase64 != null) {
                    i2 = imagebase64.hashCode();
                }
                return hashCode2 + i2;
            }

            public String toString() {
                return "T(id=" + this.f990id + ", artist=" + this.artist + ", image=" + this.image + ", imagebase64=" + this.imagebase64 + ")";
            }
        }

        public AllArtist(String str, List<C1028T> list) {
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

        public final List<C1028T> component2() {
            return this.list;
        }

        public final AllArtist copy(String str, List<C1028T> list) {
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

        public final List<C1028T> getList() {
            return this.list;
        }

        public int hashCode() {
            String str = this.letter;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            List<C1028T> list = this.list;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "AllArtist(letter=" + this.letter + ", list=" + this.list + ")";
        }
    }

    public ActorEntity(List<AllArtist> list, List<AllArtist.C1028T> list2) {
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

    public final List<AllArtist.C1028T> component2() {
        return this.hotArtist;
    }

    public final ActorEntity copy(List<AllArtist> list, List<AllArtist.C1028T> list2) {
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

    public final List<AllArtist.C1028T> getHotArtist() {
        return this.hotArtist;
    }

    public int hashCode() {
        List<AllArtist> list = this.allArtist;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<AllArtist.C1028T> list2 = this.hotArtist;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "ActorEntity(allArtist=" + this.allArtist + ", hotArtist=" + this.hotArtist + ")";
    }
}

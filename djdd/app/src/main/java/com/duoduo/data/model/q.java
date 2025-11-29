package com.duoduo.data.model;

import com.duoduo.ui.video.j;
import com.duoduo.ui.video.u;
import com.duoduo.ui.video.v;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.d.c0;
import d.e.d.e0;
import d.e.d.g1.d;
import d.e.d.g1.f;
import d.e.d.h;
import d.e.d.i1.e;
import d.e.d.k;
import d.e.d.m0;
import d.e.d.n;
import d.e.d.p;
import d.e.d.r;
import d.e.d.z0.g;
import java.io.Serializable;

/* compiled from: RequestItem.java */
/* loaded from: classes.dex */
public class q implements Serializable {

    /* renamed from: h  reason: collision with root package name */
    private static final String f3675h = "RequestItem";

    /* renamed from: i  reason: collision with root package name */
    private static final long f3676i = 1;

    /* renamed from: a  reason: collision with root package name */
    public b f3677a;

    /* renamed from: b  reason: collision with root package name */
    public c f3678b;

    /* renamed from: c  reason: collision with root package name */
    public c f3679c;

    /* renamed from: d  reason: collision with root package name */
    public c f3680d;

    /* renamed from: e  reason: collision with root package name */
    public int f3681e;

    /* renamed from: f  reason: collision with root package name */
    public String f3682f;

    /* renamed from: g  reason: collision with root package name */
    public String f3683g;

    /* compiled from: RequestItem.java */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3684a = new int[b.values().length];

        static {
            try {
                f3684a[b.HotSongList.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3684a[b.SongList.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3684a[b.ConcernList.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3684a[b.MVList.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3684a[b.Video.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3684a[b.VideoDetail.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3684a[b.SelNetSong.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3684a[b.SelLocalSong.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3684a[b.SelLocalVideo.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3684a[b.USongList.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3684a[b.User.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3684a[b.CommentList.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3684a[b.RankList.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3684a[b.Rank.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3684a[b.Category.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3684a[b.ChannelList.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3684a[b.Favorite.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f3684a[b.History.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f3684a[b.Local.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f3684a[b.Download.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f3684a[b.DownloadMV.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f3684a[b.Gift.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f3684a[b.FansList.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f3684a[b.MessageList.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f3684a[b.HiFiList.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f3684a[b.SongMenuList.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
        }

        /* renamed from: ًٌٍٍٍََََُُِْْْْٕٖٟٟٖٞٗٞٝٛٔٝٙٝٔٙٛٓٚٞٞٚٔ٘  reason: not valid java name and contains not printable characters */
        private static String m2597(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62663));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 14954));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57730));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٍَُُُُِِِْْْْْٜٟٖٕٕٖٔٙٝٚٔٔٔ٘ٛٙٔٞٙٓ  reason: not valid java name and contains not printable characters */
        private static int m2598(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2008121812;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: RequestItem.java */
    /* loaded from: classes.dex */
    public enum b {
        SongList,
        ConcernList,
        RankList,
        MVList,
        FeedList,
        Feed,
        Rank,
        Category,
        USongList,
        User,
        ChannelList,
        Download,
        DownloadMV,
        BatchDownload,
        DownloadList,
        History,
        Local,
        Favorite,
        Playing,
        SelNetSong,
        SelLocalSong,
        SelLocalVideo,
        SongDetail,
        VideoDetail,
        CommentList,
        FansList,
        HotSongList,
        Gift,
        Video,
        MessageList,
        HiFiList,
        ShortVideoList,
        SongMenuList;

        /* renamed from: ًٍٍٍََََُُُُْْٜٖٕٖٜٕٔٝٛٔٓٗٙٓ٘ٞٓٓٗٞٛٛٙ٘ٞٚ  reason: not valid java name and contains not printable characters */
        private static int m2599(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1819777526);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍٍََََُُِِِّّٕٖٕٕٜٕٜٕٓٞٗٔٛ٘ٙٔٙٓٞٚٚٗٚ  reason: not valid java name and contains not printable characters */
        private static String m2600(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35502));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50561));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20840));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: RequestItem.java */
    /* loaded from: classes.dex */
    public enum c {
        None,
        Recommend,
        Category,
        ChannelList,
        Channel,
        User,
        MVCategory,
        Search,
        Mine,
        MusicLib,
        Latest,
        Hottest,
        Concern,
        Soarest,
        ULatest,
        UHottest,
        Sex,
        SubCategory,
        Detail,
        Batch,
        HotSearch,
        UserSearch,
        Download,
        DownloadMV,
        History,
        Favorite,
        Local,
        MVAlbum,
        Rank,
        Playing,
        CatNetSong,
        CatElect,
        CatSexy,
        CatMC,
        Cat3D,
        CatSad,
        CatChinese,
        CatCar,
        CatRing,
        CatFunny,
        CatPop,
        CatSQ,
        CatOldies,
        CatOri,
        CatForeign,
        DJ,
        SelSongList,
        SongDetail,
        CommentList,
        Fans,
        Follower,
        Songlist,
        MSonglist,
        HSonglist,
        HotUser,
        Gift,
        SongGift,
        MyUserFond,
        UserFond,
        GiftBang,
        Video,
        VideoDetail,
        VideoGift,
        LyricUser,
        Chat,
        Comment,
        AtMe,
        Notification,
        HiFi,
        HomeChn,
        Special,
        Upload;

        /* renamed from: ًًٌٌٌٌٍٍَََُُُِِّْْٟٜٜٖٟٖٗٝٛٙٚٗٗٗٔٚٔٔٞٛٝ  reason: not valid java name and contains not printable characters */
        private static int m2601(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1921679976;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌَُِّّّّّْْْْٜٖٖٜٖٟٗ٘ٗٚٓٙٛٗٔٗٗٚٛٚ٘ٞٞٓٚ  reason: not valid java name and contains not printable characters */
        private static String m2602(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14129));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 3153));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 1424));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    public q(b bVar) {
        this.f3677a = bVar;
    }

    /* renamed from: ًًََُُُُُِِِِْٖٟٟٖٖٜٖٟٜٟٕٕٔ٘ٚٚٙٛٓٝٔٙٞٛ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m2595(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1669724969;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍُِِّّٜٕٜٖٜٖٕٟٟٕ٘ٗٓ٘٘ٗٔ٘ٚٔٓٙٚٛٞٗٓٗٔٔٛ  reason: not valid java name and contains not printable characters */
    private static String m2596(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52202));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35875));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 27432));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public q a() {
        return new q(this.f3677a, this.f3678b, this.f3679c, this.f3681e, this.f3682f);
    }

    public String b() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3677a);
        String intern = m2596("쯇").intern();
        sb.append(intern);
        sb.append(this.f3678b);
        sb.append(intern);
        sb.append(this.f3679c);
        return sb.toString();
    }

    public String c() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3677a);
        String intern = m2596("쯐").intern();
        sb.append(intern);
        sb.append(this.f3678b);
        sb.append(intern);
        sb.append(this.f3679c);
        sb.append(intern);
        sb.append(this.f3681e);
        return sb.toString();
    }

    public static d.e.d.h1.c a(q qVar) {
        d.e.d.h1.c cVar;
        switch (a.f3684a[qVar.f3677a.ordinal()]) {
            case 1:
                return r.a(qVar);
            case 2:
                return m0.a(qVar);
            case 3:
                return h.a(qVar);
            case 4:
                return g.a(qVar);
            case 5:
                return v.a(qVar);
            case 6:
                return u.a(qVar);
            case 7:
                return d.e.d.g1.h.a(qVar);
            case 8:
                return d.e.d.g1.g.a(qVar);
            case 9:
                return j.a(qVar);
            case 10:
                return d.e.d.g1.q.a(qVar);
            case 11:
                return d.e.d.g1.u.a(qVar);
            case 12:
                return d.a(qVar);
            case 13:
                return e0.a(qVar);
            case 14:
                return c0.a(qVar);
            case 15:
            case 16:
                return d.e.d.g.a(qVar);
            case 17:
                return n.a(qVar);
            case 18:
                return p.a(qVar);
            case 19:
                return d.e.d.u.a(qVar);
            case 20:
                return k.C0();
            case 21:
                return d.e.d.z0.b.F0();
            case 22:
                return e.a(qVar);
            case 23:
                return f.a(qVar);
            case 24:
                return d.e.d.y0.e.a(qVar);
            case 25:
                return d.e.d.d.M0();
            case 26:
                if (qVar.f3679c != c.HSonglist) {
                    cVar = d.e.d.e1.g.a(qVar);
                    break;
                } else {
                    cVar = d.e.d.e1.e.a(qVar);
                    break;
                }
            default:
                cVar = null;
                break;
        }
        com.duoduo.util.v0.a.b(m2596("쮸豆歙ﾊ쮏豐歜ﾶ쮞豆歅").intern(), m2596("긊\ue0f6ザ끴飼߆ᝓ꡴㓰").intern() + qVar.f3677a);
        return cVar;
    }

    public q(b bVar, c cVar, c cVar2, int i2, String str) {
        this.f3677a = bVar;
        this.f3678b = cVar;
        this.f3679c = cVar2;
        this.f3681e = i2;
        this.f3682f = str;
    }
}

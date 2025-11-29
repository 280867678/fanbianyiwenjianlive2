package com.hex.wanshiwu.v2.nidongde.p364sg.util;

import com.fanchen.imovie.AbstractMovieApplication;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.glide.p346bl.BLImageUtil;
import com.hex.wanshiwu.v2.core.glide.p351qk.QKImageUtil;
import com.hex.wanshiwu.v2.nidongde.engine.common.Channel;
import com.hex.wanshiwu.v2.nidongde.p364sg.api.model.SGVideoWrapper;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.QKSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.QKVideo;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.SGSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.SGVideo;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.XRKSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.XRKVideo;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.YTBSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.YTBVideo;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.hex.wanshiwu.v2.util.RandomStringGenerator;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p072g.p077c.p306z.p309c.C2450a;
import p013c.p059c.p060a.p072g.p077c.p306z.p309c.C2451b;
import p013c.p059c.p060a.p072g.p077c.p306z.p309c.C2452c;
import p013c.p059c.p060a.p072g.p077c.p306z.p309c.C2453d;
import p013c.p059c.p060a.p072g.p077c.p306z.p309c.C2454e;
import p013c.p059c.p060a.p072g.p077c.p306z.p309c.C2455f;
import p013c.p059c.p060a.p072g.p077c.p306z.p309c.C2456g;
import p013c.p059c.p060a.p072g.p077c.p306z.p309c.C2457h;

/* compiled from: SGHandler.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.util.SGHandler */
/* loaded from: classes2.dex */
public final class SGHandler {
    @NotNull

    /* renamed from: a */
    public static final SGHandler f31271a = new SGHandler();
    @NotNull

    /* renamed from: b */
    public static Platform f31272b = Platform.SG;

    /* compiled from: SGHandler.kt */
    /* renamed from: com.hex.wanshiwu.v2.nidongde.sg.util.SGHandler$WhenMappings */
    /* loaded from: classes2.dex */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f31273a;

        static {
            int[] iArr = new int[Platform.values().length];
            iArr[Platform.XRK.ordinal()] = 1;
            iArr[Platform.QK.ordinal()] = 2;
            iArr[Platform.YTB.ordinal()] = 3;
            f31273a = iArr;
        }
    }

    /* renamed from: d */
    public static final List m11259d(List sgSorts) {
        Intrinsics.m3923c(sgSorts, "sgSorts");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(sgSorts, 10));
        Iterator it = sgSorts.iterator();
        while (it.hasNext()) {
            SGSort sGSort = (SGSort) it.next();
            arrayList.add(new Channel(sGSort.m11300b(), String.valueOf(sGSort.m11301a())));
        }
        return arrayList;
    }

    /* renamed from: e */
    public static final List m11258e(List sgVideos) {
        Intrinsics.m3923c(sgVideos, "sgVideos");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(sgVideos, 10));
        Iterator it = sgVideos.iterator();
        while (it.hasNext()) {
            QKVideo qKVideo = (QKVideo) it.next();
            arrayList.add(new SGVideoWrapper(qKVideo.m11304b(), qKVideo.m11303c(), qKVideo.m11305a(), qKVideo.m11302d()));
        }
        return arrayList;
    }

    /* renamed from: f */
    public static final List m11257f(List sgVideos) {
        Intrinsics.m3923c(sgVideos, "sgVideos");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(sgVideos, 10));
        Iterator it = sgVideos.iterator();
        while (it.hasNext()) {
            YTBVideo yTBVideo = (YTBVideo) it.next();
            arrayList.add(new SGVideoWrapper(yTBVideo.m11288b(), yTBVideo.m11287c(), yTBVideo.m11289a(), yTBVideo.m11286d()));
        }
        return arrayList;
    }

    /* renamed from: g */
    public static final List m11256g(List sgVideos) {
        Intrinsics.m3923c(sgVideos, "sgVideos");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(sgVideos, 10));
        Iterator it = sgVideos.iterator();
        while (it.hasNext()) {
            SGVideo sGVideo = (SGVideo) it.next();
            arrayList.add(new SGVideoWrapper(sGVideo.m11298b(), sGVideo.m11297c(), sGVideo.m11299a(), null, 8, null));
        }
        return arrayList;
    }

    /* renamed from: h */
    public static final List m11255h(List sgVideos) {
        Intrinsics.m3923c(sgVideos, "sgVideos");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(sgVideos, 10));
        Iterator it = sgVideos.iterator();
        while (it.hasNext()) {
            XRKVideo xRKVideo = (XRKVideo) it.next();
            arrayList.add(new SGVideoWrapper(xRKVideo.m11293b(), xRKVideo.m11292c(), xRKVideo.m11294a(), null, 8, null));
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m11269a(@NotNull Platform platform) {
        Intrinsics.m3923c(platform, "<set-?>");
        f31272b = platform;
    }

    @NotNull
    /* renamed from: b */
    public final String m11265b() {
        int i = WhenMappings.f31273a[f31272b.ordinal()];
        if (i == 1) {
            String API_URL = AppConst.XRKConfig.f28938a;
            Intrinsics.m3926b(API_URL, "API_URL");
            return API_URL;
        } else if (i == 2) {
            String API_URL2 = AppConst.QKConfig.f28884a;
            Intrinsics.m3926b(API_URL2, "API_URL");
            return API_URL2;
        } else if (i != 3) {
            String API_URL3 = AppConst.SGConfig.f28907a;
            Intrinsics.m3926b(API_URL3, "API_URL");
            return API_URL3;
        } else {
            String API_URL4 = AppConst.YTBConfig.f28969a;
            Intrinsics.m3926b(API_URL4, "API_URL");
            return API_URL4;
        }
    }

    @NotNull
    /* renamed from: c */
    public final String m11262c() {
        int i = WhenMappings.f31273a[f31272b.ordinal()];
        if (i == 1) {
            String IMAGE_URL = AppConst.XRKConfig.f28939b;
            Intrinsics.m3926b(IMAGE_URL, "IMAGE_URL");
            return IMAGE_URL;
        } else if (i == 2) {
            String IMAGE_URL2 = AppConst.QKConfig.f28885b;
            Intrinsics.m3926b(IMAGE_URL2, "IMAGE_URL");
            return IMAGE_URL2;
        } else if (i != 3) {
            String IMAGE_URL3 = AppConst.SGConfig.f28908b;
            Intrinsics.m3926b(IMAGE_URL3, "IMAGE_URL");
            return IMAGE_URL3;
        } else {
            String IMAGE_URL4 = AppConst.YTBConfig.f28970b;
            Intrinsics.m3926b(IMAGE_URL4, "IMAGE_URL");
            return IMAGE_URL4;
        }
    }

    @NotNull
    /* renamed from: a */
    public final String m11268a(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        if (url.length() == 0) {
            return url;
        }
        if (WhenMappings.f31273a[f31272b.ordinal()] == 3) {
            return Intrinsics.m3930a(AppConst.YTBConfig.f28971c, (Object) url);
        }
        return Intrinsics.m3930a(AppConst.QKConfig.f28886c, (Object) url);
    }

    @NotNull
    /* renamed from: a */
    public final Single<List<Channel>> m11270a() {
        int i = WhenMappings.f31273a[f31272b.ordinal()];
        if (i == 1) {
            Single a = AbstractMovieApplication.fetchSGDao().mo11314b().m5665a(C2457h.f8578a);
            Intrinsics.m3926b(a, "fetchSGDao().fetchAllXRKSorts().map { sgSorts ->//向日葵\n                sgSorts.map {\n                    Channel(it.sortName, it.id.toString())\n                }\n            }");
            return a;
        } else if (i == 2) {
            Single a2 = AbstractMovieApplication.fetchSGDao().mo11312c().m5665a(C2450a.f8571a);
            Intrinsics.m3926b(a2, "fetchSGDao().fetchAllQKSorts().map { sgSorts ->//秋葵(蕾丝)\n                sgSorts.map {\n                    Channel(it.sortName, it.id.toString())\n                }\n            }");
            return a2;
        } else if (i != 3) {
            Single a3 = AbstractMovieApplication.fetchSGDao().mo11310d().m5665a(C2452c.f8573a);
            Intrinsics.m3926b(a3, "fetchSGDao().fetchAllSGSorts().map { sgSorts ->//丝瓜\n                sgSorts.map {\n                    Channel(it.sortName, it.id.toString())\n                }\n            }");
            return a3;
        } else {
            Single a4 = AbstractMovieApplication.fetchSGDao().mo11317a().m5665a(C2453d.f8574a);
            Intrinsics.m3926b(a4, "fetchSGDao().fetchAllYTBSorts()\n                .map { sgSorts ->//秋葵(蕾丝)\n                    sgSorts.map {\n                        Channel(it.sortName, it.id.toString())\n                    }\n                }");
            return a4;
        }
    }

    @NotNull
    /* renamed from: b */
    public final String m11264b(@NotNull String path) {
        Intrinsics.m3923c(path, "path");
        return m11265b() + "/api/videoplay/" + path + "?uuid=" + ((Object) RandomStringGenerator.m8916a(16)) + "&device=0";
    }

    @NotNull
    /* renamed from: c */
    public final String m11261c(@NotNull String url) {
        Intrinsics.m3923c(url, "url");
        int i = WhenMappings.f31273a[f31272b.ordinal()];
        if (i == 2 || i == 3) {
            String b = QKImageUtil.m14549b(m11262c() + '/' + url);
            Intrinsics.m3926b(b, "pack(fetchCurrentImgUrl() + \"/\" + url)");
            return b;
        }
        String a = BLImageUtil.m14592a(m11262c() + '/' + url);
        Intrinsics.m3926b(a, "pack(fetchCurrentImgUrl() + \"/\" + url)");
        return a;
    }

    /* renamed from: b */
    public static final List m11263b(List sgSorts) {
        Intrinsics.m3923c(sgSorts, "sgSorts");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(sgSorts, 10));
        Iterator it = sgSorts.iterator();
        while (it.hasNext()) {
            QKSort qKSort = (QKSort) it.next();
            arrayList.add(new Channel(qKSort.m11306b(), String.valueOf(qKSort.m11307a())));
        }
        return arrayList;
    }

    /* renamed from: c */
    public static final List m11260c(List sgSorts) {
        Intrinsics.m3923c(sgSorts, "sgSorts");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(sgSorts, 10));
        Iterator it = sgSorts.iterator();
        while (it.hasNext()) {
            YTBSort yTBSort = (YTBSort) it.next();
            arrayList.add(new Channel(yTBSort.m11290b(), String.valueOf(yTBSort.m11291a())));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: a */
    public final Single<List<SGVideoWrapper>> m11267a(@NotNull String sortId, int i) {
        Intrinsics.m3923c(sortId, "sortId");
        int i2 = WhenMappings.f31273a[f31272b.ordinal()];
        if (i2 == 1) {
            Single a = AbstractMovieApplication.fetchSGDao().mo11311c(sortId, 50, i * 50).m5665a(C2451b.f8572a);
            Intrinsics.m3926b(a, "fetchSGDao().fetchXRKVideoBySort(\n                sortId,\n                pageSize, page * pageSize\n            ).map { sgVideos ->\n                sgVideos.map {\n                    SGVideoWrapper(it.id, it.videoName, it.cover)\n                }\n            }");
            return a;
        } else if (i2 == 2) {
            Single a2 = AbstractMovieApplication.fetchSGDao().mo11309d(sortId, 50, i * 50).m5665a(C2456g.f8577a);
            Intrinsics.m3926b(a2, "fetchSGDao().fetchQKVideoBySort(\n                sortId,\n                pageSize, page * pageSize\n            ).map { sgVideos ->\n                sgVideos.map {\n                    SGVideoWrapper(it.id, it.videoName, it.cover, it.videoUrl)\n                }\n            }");
            return a2;
        } else if (i2 != 3) {
            Single a3 = AbstractMovieApplication.fetchSGDao().mo11315a(sortId, 50, i * 50).m5665a(C2455f.f8576a);
            Intrinsics.m3926b(a3, "fetchSGDao().fetchSGVideoBySort(\n                sortId,\n                pageSize, page * pageSize\n            ).map { sgVideos ->\n                sgVideos.map {\n                    SGVideoWrapper(it.id, it.videoName, it.cover)\n                }\n            }");
            return a3;
        } else {
            Single a4 = AbstractMovieApplication.fetchSGDao().mo11313b(sortId, 50, i * 50).m5665a(C2454e.f8575a);
            Intrinsics.m3926b(a4, "fetchSGDao().fetchYTBVideoBySort(\n                sortId,\n                pageSize, page * pageSize\n            ).map { sgVideos ->\n                sgVideos.map {\n                    SGVideoWrapper(it.id, it.videoName, it.cover, it.videoUrl)\n                }\n            }");
            return a4;
        }
    }

    /* renamed from: a */
    public static final List m11266a(List sgSorts) {
        Intrinsics.m3923c(sgSorts, "sgSorts");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.m4204a(sgSorts, 10));
        Iterator it = sgSorts.iterator();
        while (it.hasNext()) {
            XRKSort xRKSort = (XRKSort) it.next();
            arrayList.add(new Channel(xRKSort.m11295b(), String.valueOf(xRKSort.m11296a())));
        }
        return arrayList;
    }
}

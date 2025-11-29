package com.hex.wanshiwu.v2.nidongde.engine.lutube;

import android.os.Build;
import android.util.Log;
import com.hex.wanshiwu.v2.config.AppConst;
import com.hex.wanshiwu.v2.core.glide.nana.NaNaImgUtil;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTKeyUtil;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTPlatformUtil;
import com.hex.wanshiwu.v2.nidongde.lutube.util.LTRequestUtil;
import com.hex.wanshiwu.v2.nidongde.videolist.Platform;
import com.swift.sandhook.annotation.MethodReflectParams;
import java.net.URLEncoder;
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: LutubeHandler.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.lutube.LutubeHandler */
/* loaded from: classes2.dex */
public final class LutubeHandler {
    @NotNull

    /* renamed from: b */
    public static final String f29619b;
    @NotNull

    /* renamed from: d */
    public static String f29621d;
    @NotNull

    /* renamed from: a */
    public static final LutubeHandler f29618a = new LutubeHandler();
    @NotNull

    /* renamed from: c */
    public static Platform f29620c = Platform.LuTubeAv;

    static {
        String simpleName = LutubeHandler.class.getSimpleName();
        Intrinsics.m3926b(simpleName, "LutubeHandler::class.java.simpleName");
        f29619b = simpleName;
        String str = AppConst.LutubeConfig.f28833b;
        Intrinsics.m3934a((Object) str);
        f29621d = str;
    }

    /* renamed from: a */
    public final void m13784a(@NotNull Platform platform) {
        Intrinsics.m3923c(platform, "<set-?>");
        f29620c = platform;
    }

    @NotNull
    /* renamed from: b */
    public final String m13778b(@NotNull String path, int i) {
        Map map;
        Intrinsics.m3923c(path, "path");
        if (Intrinsics.m3933a((Object) path, (Object) "%E6%8E%92%E8%A1%8C")) {
            map = m13785a(this, m13783a(path), String.valueOf(i), "views", null, 8, null);
            map.put("top", "day");
        } else {
            map = m13785a(this, m13783a(path), String.valueOf(i), null, null, 12, null);
        }
        String a = LTRequestUtil.m12240a(map);
        Intrinsics.m3926b(a, "buildRequestParam(paramsMap)");
        return a;
    }

    @NotNull
    /* renamed from: c */
    public final String m13775c(@NotNull String word, int i) {
        Intrinsics.m3923c(word, "word");
        String str = m13762o() ? MethodReflectParams.LONG : MethodReflectParams.SHORT;
        Map a = m13785a(this, "v1/videos/" + str + "/keyword/" + ((Object) URLEncoder.encode(word)), String.valueOf(i), null, null, 12, null);
        a.remove("order");
        a.remove("video_type");
        String a2 = LTRequestUtil.m12240a(a);
        Intrinsics.m3926b(a2, "buildRequestParam(paramsMap)");
        return a2;
    }

    /* renamed from: d */
    public final void m13773d(@NotNull String str) {
        Intrinsics.m3923c(str, "<set-?>");
        f29621d = str;
    }

    @NotNull
    /* renamed from: e */
    public final String m13772e() {
        String a = LTRequestUtil.m12240a(MapsKt__MapsKt.m4152a(TuplesKt.m4405a("path", "v1/user/init"), TuplesKt.m4405a("method", "POST"), TuplesKt.m4405a("install", "nana"), TuplesKt.m4405a("source", ""), TuplesKt.m4405a("token", m13766k()), TuplesKt.m4405a("timestamp", String.valueOf(System.currentTimeMillis() / 1000))));
        Intrinsics.m3926b(a, "buildRequestParam(paramsMap)");
        return a;
    }

    @NotNull
    /* renamed from: f */
    public final String m13771f() {
        String str = m13762o() ? MethodReflectParams.LONG : MethodReflectParams.SHORT;
        Map a = m13785a(this, "v1/videos/" + str + "/top", "-1", null, null, 12, null);
        a.remove("page");
        a.remove("order");
        a.remove("video_type");
        String a2 = LTRequestUtil.m12240a(a);
        Intrinsics.m3926b(a2, "buildRequestParam(paramsMap)");
        return a2;
    }

    @NotNull
    /* renamed from: g */
    public final String m13770g() {
        String HOST_URL = LTPlatformUtil.m12242a(f29620c) ? AppConst.LutubeConfig.f28832a : AppConst.NaNaConfig.f28870a;
        Intrinsics.m3926b(HOST_URL, "HOST_URL");
        return HOST_URL;
    }

    /* renamed from: h */
    public final String m13769h() {
        String BASE_IMAGE_URL = LTPlatformUtil.m12242a(f29620c) ? AppConst.LutubeConfig.f28834c : AppConst.NaNaConfig.f28872c;
        Intrinsics.m3926b(BASE_IMAGE_URL, "BASE_IMAGE_URL");
        return BASE_IMAGE_URL;
    }

    /* renamed from: i */
    public final String m13768i() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = "";
        if (str != null) {
            str3 = Intrinsics.m3930a(str3, (Object) str);
        }
        return str2 == null ? str3 : Intrinsics.m3930a(str3, (Object) str2);
    }

    @NotNull
    /* renamed from: j */
    public final String m13767j() {
        return Intrinsics.m3930a(f29621d, (Object) "/api");
    }

    /* renamed from: k */
    public final String m13766k() {
        return LTPlatformUtil.m12242a(f29620c) ? AppConst.LutubeConfig.f28837f : AppConst.NaNaConfig.f28874e;
    }

    @NotNull
    /* renamed from: l */
    public final String m13765l() {
        String BASE_VIDEO_URL = LTPlatformUtil.m12242a(f29620c) ? AppConst.LutubeConfig.f28835d : AppConst.NaNaConfig.f28873d;
        Intrinsics.m3926b(BASE_VIDEO_URL, "BASE_VIDEO_URL");
        return BASE_VIDEO_URL;
    }

    @NotNull
    /* renamed from: m */
    public final Platform m13764m() {
        return f29620c;
    }

    /* renamed from: n */
    public final String m13763n() {
        return LTPlatformUtil.m12242a(f29620c) ? "v2" : "v1";
    }

    /* renamed from: o */
    public final boolean m13762o() {
        return f29620c == Platform.LuTubeAv || f29620c == Platform.NaNaAv;
    }

    /* renamed from: a */
    public static /* synthetic */ Map m13785a(LutubeHandler lutubeHandler, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "time";
        }
        if ((i & 8) != 0) {
            str4 = "GET";
        }
        return lutubeHandler.m13781a(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: d */
    public final String m13774d() {
        String a = LTRequestUtil.m12240a(MapsKt__MapsKt.m4152a(TuplesKt.m4405a("path", "v1/user/info"), TuplesKt.m4405a("method", "POST"), TuplesKt.m4405a("token", m13766k()), TuplesKt.m4405a("timestamp", String.valueOf(System.currentTimeMillis() / 1000))));
        Intrinsics.m3926b(a, "buildRequestParam(paramsMap)");
        return a;
    }

    /* renamed from: a */
    public final Map<String, String> m13781a(String str, String str2, String str3, String str4) {
        return MapsKt__MapsKt.m4149b(TuplesKt.m4405a("path", str), TuplesKt.m4405a("method", str4), TuplesKt.m4405a("page", str2), TuplesKt.m4405a("token", m13766k()), TuplesKt.m4405a("video_type", m13762o() ? MethodReflectParams.LONG : MethodReflectParams.SHORT), TuplesKt.m4405a("order", str3), TuplesKt.m4405a("timestamp", String.valueOf(System.currentTimeMillis() / 1000)));
    }

    @NotNull
    /* renamed from: c */
    public final String m13776c(@NotNull String path) {
        Intrinsics.m3923c(path, "path");
        Map a = m13785a(this, Intrinsics.m3930a("v1/video/info/", (Object) path), "-1", null, null, 12, null);
        a.remove("order");
        a.remove("video_type");
        a.remove("page");
        String a2 = LTRequestUtil.m12240a(a);
        Intrinsics.m3926b(a2, "buildRequestParam(paramsMap)");
        return a2;
    }

    @NotNull
    /* renamed from: b */
    public final String m13779b(@NotNull String path) {
        String str;
        String str2;
        Intrinsics.m3923c(path, "path");
        String a = Intrinsics.m3930a(m13769h(), (Object) path);
        if (LTPlatformUtil.m12242a(f29620c)) {
            str = NaNaImgUtil.m14558b(a);
            str2 = "pack(imgUrl)";
        } else {
            str = NaNaImgUtil.m14558b(a);
            str2 = "pack(\n            imgUrl\n        )";
        }
        Intrinsics.m3926b(str, str2);
        return str;
    }

    @NotNull
    /* renamed from: b */
    public final String m13780b() {
        return f29621d + "/v1/appinfo2?client_version=" + ((Object) AppConst.LutubeConfig.f28836e) + "&token=";
    }

    @NotNull
    /* renamed from: a */
    public final String m13787a(int i) {
        Map a = m13785a(this, "v1/actors", String.valueOf(i), "views", null, 8, null);
        a.remove("video_type");
        String a2 = LTRequestUtil.m12240a(a);
        Intrinsics.m3926b(a2, "buildRequestParam(paramsMap)");
        return a2;
    }

    @NotNull
    /* renamed from: c */
    public final String m13777c() {
        String uuid = UUID.randomUUID().toString();
        Intrinsics.m3926b(uuid, "randomUUID().toString()");
        String a = LTKeyUtil.m12245a(uuid);
        String SERIAL = Build.SERIAL;
        Intrinsics.m3926b(SERIAL, "SERIAL");
        Map a2 = MapsKt__MapsKt.m4152a(TuplesKt.m4405a("path", "v1/register/token"), TuplesKt.m4405a("device_id", uuid), TuplesKt.m4405a("method", "POST"), TuplesKt.m4405a("model", m13768i()), TuplesKt.m4405a("universal_id", StringsKt__StringsKt.m3697a((CharSequence) SERIAL, (CharSequence) IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN, true) ? uuid : Build.SERIAL), TuplesKt.m4405a("platform", "Android"), TuplesKt.m4405a("key", a), TuplesKt.m4405a("timestamp", String.valueOf(System.currentTimeMillis() / 1000)));
        Log.d(f29619b, a2.toString());
        String a3 = LTRequestUtil.m12240a(a2);
        Intrinsics.m3926b(a3, "buildRequestParam(paramsMap)");
        return a3;
    }

    @NotNull
    /* renamed from: a */
    public final String m13788a() {
        Map a = m13785a(this, Intrinsics.m3930a("v1/category/", (Object) (m13762o() ? MethodReflectParams.LONG : MethodReflectParams.SHORT)), "views", null, null, 12, null);
        a.remove("page");
        a.remove("order");
        a.remove("video_type");
        String a2 = LTRequestUtil.m12240a(a);
        Intrinsics.m3926b(a2, "buildRequestParam(paramsMap)");
        return a2;
    }

    @NotNull
    /* renamed from: a */
    public final String m13782a(@NotNull String actorId, int i) {
        Intrinsics.m3923c(actorId, "actorId");
        Map a = m13785a(this, Intrinsics.m3930a("v1/actor/", (Object) actorId), String.valueOf(i), null, null, 12, null);
        a.remove("order");
        a.remove("video_type");
        String a2 = LTRequestUtil.m12240a(a);
        Intrinsics.m3926b(a2, "buildRequestParam(paramsMap)");
        return a2;
    }

    @NotNull
    /* renamed from: a */
    public final String m13786a(int i, @NotNull String category, @NotNull String order) {
        Intrinsics.m3923c(category, "category");
        Intrinsics.m3923c(order, "order");
        Map a = m13785a(this, Intrinsics.m3930a(m13763n(), (Object) "/videos/menu/0"), String.valueOf(i), order, null, 8, null);
        a.put("category", category);
        a.put("menu_id", "0");
        String a2 = LTRequestUtil.m12240a(a);
        Intrinsics.m3926b(a2, "buildRequestParam(paramsMap)");
        return a2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
        if (r5.equals("SWAG") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
        if (r5.equals("%E8%87%AA%E6%8B%8D") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
        if (r5.equals("%E5%81%B7%E6%8B%8D") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r5.equals("%E5%9B%BD%E4%BA%A7") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001f, code lost:
        if (r5.equals("%E5%A4%A7%E7%A5%9E") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
        if (r5.equals("%E5%AD%A6%E7%94%9F") == false) goto L39;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m13783a(java.lang.String r5) {
        /*
            r4 = this;
            int r0 = r5.hashCode()
            java.lang.String r1 = "11"
            java.lang.String r2 = "6"
            java.lang.String r3 = "7"
            switch(r0) {
                case -1651678931: goto L98;
                case -1169745017: goto L8d;
                case -771624406: goto L81;
                case -334981985: goto L76;
                case -227846729: goto L6a;
                case -29042922: goto L5e;
                case 69397: goto L52;
                case 2558346: goto L49;
                case 64158263: goto L3b;
                case 121569146: goto L2d;
                case 176979842: goto L23;
                case 387365111: goto L19;
                case 1901269885: goto Lf;
                default: goto Ld;
            }
        Ld:
            goto La4
        Lf:
            java.lang.String r0 = "%E5%9B%BD%E4%BA%A7"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L7f
            goto La4
        L19:
            java.lang.String r0 = "%E5%A4%A7%E7%A5%9E"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L96
            goto La4
        L23:
            java.lang.String r0 = "%E5%AD%A6%E7%94%9F"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto La6
            goto La4
        L2d:
            java.lang.String r0 = "%E6%97%A0%E7%A0%81"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L37
            goto La4
        L37:
            java.lang.String r1 = "10"
            goto La6
        L3b:
            java.lang.String r0 = "%E4%B8%AD%E6%96%87"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L45
            goto La4
        L45:
            java.lang.String r1 = "9"
            goto La6
        L49:
            java.lang.String r0 = "SWAG"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto La6
            goto La4
        L52:
            java.lang.String r0 = "FC2"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L5b
            goto La4
        L5b:
            java.lang.String r1 = "16"
            goto La6
        L5e:
            java.lang.String r0 = "%E7%8B%AC%E5%AE%B6"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L67
            goto La4
        L67:
            java.lang.String r1 = "2"
            goto La6
        L6a:
            java.lang.String r0 = "%E6%AC%A7%E7%BE%8E"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L73
            goto La4
        L73:
            java.lang.String r1 = "14"
            goto La6
        L76:
            java.lang.String r0 = "%E8%87%AA%E6%8B%8D"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L7f
            goto La4
        L7f:
            r1 = r2
            goto La6
        L81:
            java.lang.String r0 = "%E9%9F%A9%E5%9B%BD"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L8a
            goto La4
        L8a:
            java.lang.String r1 = "15"
            goto La6
        L8d:
            java.lang.String r0 = "%E5%81%B7%E6%8B%8D"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L96
            goto La4
        L96:
            r1 = r3
            goto La6
        L98:
            java.lang.String r0 = "%E5%8F%B0%E6%B9%BE"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto La1
            goto La4
        La1:
            java.lang.String r1 = "13"
            goto La6
        La4:
            java.lang.String r1 = "0"
        La6:
            java.lang.String r5 = r4.m13763n()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r5 = "/videos/menu/"
            r0.append(r5)
            r0.append(r1)
            java.lang.String r5 = r0.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hex.wanshiwu.p345v2.nidongde.engine.lutube.LutubeHandler.m13783a(java.lang.String):java.lang.String");
    }
}

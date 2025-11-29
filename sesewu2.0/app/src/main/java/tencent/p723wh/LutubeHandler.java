package tencent.p723wh;

import android.util.Base64;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p077bq.SharedPreferencesUtil;
import tencent.p127dc.C1535j;
import tencent.p127dc.C1551r;
import tencent.p127dc.C1565y;
import tencent.p444nh.LSJUtil;
import tencent.p455ns.Tuples;
import tencent.p468oa.C4098j;
import tencent.p486os.C4211b;
import tencent.p542qm.EnumC4689a;
import tencent.p583s1.outline;
import tencent.p594sc.NaNaImgUtil;
import tencent.p703vs.C5964j;
import tencent.p762xp.SPRepo;

/* renamed from: tencent.wh.b */
/* loaded from: classes.dex */
public final class LutubeHandler {

    /* renamed from: a */
    public static final LutubeHandler f23749a = new LutubeHandler();

    /* renamed from: b */
    public static EnumC4689a f23750b;

    /* renamed from: c */
    public static String f23751c;

    static {
        String str;
        C5964j.m2154d(LutubeHandler.class.getSimpleName(), "LutubeHandler::class.java.simpleName");
        EnumC4689a aVar = EnumC4689a.LuTubeAv;
        f23750b = aVar;
        if (LSJUtil.m6765A(aVar)) {
            str = C1551r.f7693b;
            C5964j.m2154d(str, "{\n            AppConst.L…Config.BASE_URL\n        }");
        } else if (LSJUtil.m6736x(f23750b)) {
            str = C1535j.f7611b;
            C5964j.m2154d(str, "{\n            AppConst.F…Config.BASE_URL\n        }");
        } else {
            str = C1565y.f7786d;
            C5964j.m2154d(str, "{\n            AppConst.N…Config.BASE_URL\n        }");
        }
        f23751c = str;
    }

    /* renamed from: i */
    public static Map m1777i(LutubeHandler bVar, String str, String str2, String str3, String str4, int i) {
        if ((i & 4) != 0) {
            str3 = "time";
        }
        return C4211b.m5263h(new Tuples("path", str), new Tuples("method", (i & 8) != 0 ? "GET" : null), new Tuples("page", str2), new Tuples("token", bVar.m1778h()), new Tuples("video_type", bVar.m1775k() ? "long" : "short"), new Tuples("order", str3), new Tuples("timestamp", String.valueOf(System.currentTimeMillis() / 1000)));
    }

    /* renamed from: a */
    public final String m1785a() {
        Map<String, String> h = C4211b.m5263h(new Tuples("path", "v1/menu/type"), new Tuples("method", "GET"), new Tuples("token", m1778h()), new Tuples("timestamp", String.valueOf(System.currentTimeMillis() / 1000)));
        if (LSJUtil.m6737w()) {
            h.remove("method");
        }
        return m1776j(h);
    }

    /* renamed from: b */
    public final String m1784b(String str) {
        if (C5964j.m2157a(str, C1551r.f7700i)) {
            str = "0";
        }
        return outline.m3661E(LSJUtil.m6765A(f23750b) ? "v2" : "v1", "/videos/menu/", str);
    }

    /* renamed from: c */
    public final String m1783c(String str) {
        String str2;
        C5964j.m2153e(str, "path");
        if (LSJUtil.m6735y()) {
            str2 = C1551r.f7694c;
            C5964j.m2154d(str2, "{\n                AppCon…E_IMAGE_URL\n            }");
        } else if (LSJUtil.m6737w()) {
            str2 = C1535j.f7612c;
            C5964j.m2154d(str2, "{\n                AppCon…E_IMAGE_URL\n            }");
        } else {
            str2 = C1565y.f7787e;
            C5964j.m2154d(str2, "{\n                AppCon…E_IMAGE_URL\n            }");
        }
        String i = C5964j.m2149i(str2, str);
        boolean A = LSJUtil.m6765A(f23750b);
        String a = NaNaImgUtil.m3521a(i);
        C5964j.m2154d(a, A ? "pack(imgUrl)" : "pack(\n            imgUrl\n        )");
        return a;
    }

    /* renamed from: d */
    public final String m1782d(String str, int i) {
        C5964j.m2153e(str, "word");
        String str2 = f23750b.type == EnumC4689a.FuLaoWuMa_GuoNei.type ? "uncensored" : "censored";
        Map<String, String> i2 = m1777i(this, "v2/search/" + str2 + '/' + ((Object) URLEncoder.encode(str)), String.valueOf(i), null, null, 12);
        i2.remove("order");
        i2.remove("video_type");
        i2.remove("method");
        i2.put("type", "0");
        i2.put("category", "0");
        i2.put("cup", "0");
        i2.put("minute", "0");
        return m1776j(i2);
    }

    /* renamed from: e */
    public final String m1781e(String str, int i) {
        String str2;
        C5964j.m2153e(str, "word");
        String str3 = m1775k() ? "long" : "short";
        if (LSJUtil.m6765A(f23750b)) {
            str2 = "v2/videos/" + str3 + "/keyword/" + str;
        } else {
            StringBuilder W = outline.m3643W("v1/videos/", str3, "/keyword/");
            W.append((Object) URLEncoder.encode(str));
            str2 = W.toString();
        }
        Map<String, String> i2 = m1777i(this, str2, String.valueOf(i), null, null, 12);
        i2.remove("order");
        i2.remove("video_type");
        return m1776j(i2);
    }

    /* renamed from: f */
    public final String m1780f(String str) {
        C5964j.m2153e(str, "path");
        Map<String, String> i = m1777i(this, C5964j.m2149i("v1/video/info/", str), "-1", null, null, 12);
        i.remove("order");
        i.remove("video_type");
        i.remove("page");
        if (LSJUtil.m6737w()) {
            i.remove("method");
            i.put("an_quality", "240");
            String str2 = C1535j.f7613d;
            C5964j.m2154d(str2, "BASE_VIDEO_URL");
            i.put("an_stream", str2);
        }
        return m1776j(i);
    }

    /* renamed from: g */
    public final String m1779g() {
        return C5964j.m2149i(f23751c, "/api");
    }

    /* renamed from: h */
    public final String m1778h() {
        if (LSJUtil.m6735y()) {
            String str = C1551r.f7697f;
            C5964j.m2154d(str, "{\n                AppCon…onfig.TOKEN\n            }");
            return str;
        } else if (LSJUtil.m6737w()) {
            String str2 = C1535j.f7614e;
            C5964j.m2154d(str2, "{\n                AppCon…onfig.TOKEN\n            }");
            return str2;
        } else {
            String str3 = C1565y.f7789g;
            C5964j.m2154d(str3, "{\n                AppCon…onfig.TOKEN\n            }");
            return str3;
        }
    }

    /* renamed from: j */
    public final String m1776j(Map<String, String> map) {
        String str;
        String str2;
        if (LSJUtil.m6735y() || LSJUtil.m6737w()) {
            String a = LTRequestUtil.m1786a(map, Boolean.valueOf(LSJUtil.m6737w()));
            C5964j.m2154d(a, "{\n            LTRequestU…uLaoPlatform())\n        }");
            return a;
        }
        String h = new C4098j().m5363h(map);
        byte[] decode = Base64.decode("hdmEIkLwIpcrNhhcyS6IlWt7vEBAA+bmfz/dimqwV9o=", 0);
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        try {
            str = Base64.encodeToString(bArr, 0).trim();
        } catch (NullPointerException e) {
            e.printStackTrace();
            str = "";
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(decode, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            str2 = Base64.encodeToString(cipher.doFinal(h.getBytes("UTF-8")), 2);
        } catch (Exception e2) {
            e2.printStackTrace();
            str2 = null;
        }
        String str3 = str + "." + str2;
        C5964j.m2154d(str3, "{\n            NaNaReques…aram(paramsMap)\n        }");
        return str3;
    }

    /* renamed from: k */
    public final boolean m1775k() {
        return f23750b == EnumC4689a.LuTubeAv || f23750b == EnumC4689a.NaNaAv || f23750b == EnumC4689a.FuLaoWuMa_GuoNei || f23750b == EnumC4689a.FuLaoYouMa_AV;
    }

    /* renamed from: l */
    public final void m1774l(String str) {
        C5964j.m2153e(str, "token");
        if (LSJUtil.m6735y()) {
            C1551r.f7697f = str;
            Objects.requireNonNull(SPRepo.m1193e());
            SharedPreferencesUtil dVar = SPRepo.f25592c;
            dVar.f6190b.putString("sp_lt_token", str);
            dVar.f6190b.apply();
        } else if (LSJUtil.m6737w()) {
            C1535j.f7614e = str;
            Objects.requireNonNull(SPRepo.m1193e());
            SharedPreferencesUtil dVar2 = SPRepo.f25592c;
            dVar2.f6190b.putString("sp_fu_lao_token_v2", str);
            dVar2.f6190b.apply();
        } else {
            C1565y.f7789g = str;
            Objects.requireNonNull(SPRepo.m1193e());
            SharedPreferencesUtil dVar3 = SPRepo.f25592c;
            dVar3.f6190b.putString("sp_nana_token", str);
            dVar3.f6190b.apply();
        }
    }
}

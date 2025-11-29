package com.hex.wanshiwu.v2.config;

import android.graphics.Bitmap;
import android.util.Pair;
import com.aiyouni.sdd67.R;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.request.RequestOptions;
import com.hex.wanshiwu.v2.core.cache.InMemoryRepo;
import com.hex.wanshiwu.v2.nidongde.engine.aiqu.AiQuService;
import com.hex.wanshiwu.v2.nidongde.engine.bale.BaleService;
import com.hex.wanshiwu.v2.nidongde.engine.p355cm.CMService;
import com.hex.wanshiwu.v2.nidongde.engine.xiaozhu.XiaoZhuShiPinService;
import com.lody.virtual.server.p371pm.VUserManagerService;
import com.tencent.smtt.utils.TbsLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.config.AppConst */
/* loaded from: classes2.dex */
public interface AppConst {

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$AVFConfig */
    /* loaded from: classes2.dex */
    public static class AVFConfig {

        /* renamed from: a */
        public static String f28753a = "https://avfapp.cugvma.xyz";

        /* renamed from: b */
        public static String f28754b = "00000000-0000-0000-0000-000000000000";

        /* renamed from: c */
        public static String f28755c = "https://videobd.arcadetalent.club";

        /* renamed from: d */
        public static String f28756d = "";

        /* renamed from: e */
        public static String f28757e = "1.9.5";

        /* renamed from: f */
        public static String f28758f = "https://imagess.ifbkj.vip";

        /* renamed from: g */
        public static List<Integer> f28759g = new ArrayList();

        /* renamed from: h */
        public static List<String> f28760h = new ArrayList();

        /* renamed from: i */
        public static final RequestOptions f28761i = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.avf_img_holder).mo14616a(DiskCacheStrategy.f11559a);

        static {
            f28760h.add("dav");
            f28759g.add(4);
        }

        /* renamed from: a */
        public static String m14676a() {
            return InMemoryRepo.m14647c().f29017g + ";SuiRui/d/ver=" + f28757e;
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$AiQuConfig */
    /* loaded from: classes2.dex */
    public static class AiQuConfig {

        /* renamed from: a */
        public static String f28762a = "http://az730099xj222.com";

        /* renamed from: b */
        public static final RequestOptions f28763b = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.aq_placeholder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$BaLeConfig */
    /* loaded from: classes2.dex */
    public static class BaLeConfig {

        /* renamed from: a */
        public static String f28764a = "https://api.blbe2.xyz";

        /* renamed from: b */
        public static final RequestOptions f28765b = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.xz_place_holder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$CLConfig */
    /* loaded from: classes2.dex */
    public static class CLConfig {

        /* renamed from: a */
        public static final RequestOptions f28766a = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.cl_img_placeholder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$CMConfig */
    /* loaded from: classes2.dex */
    public static class CMConfig {

        /* renamed from: a */
        public static String f28767a = "https://api.cmbe2.xyz";

        /* renamed from: b */
        public static String f28768b = "https://cdn.yuedongnet.com";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$DEFAULT_SEARCH_ENGINE */
    /* loaded from: classes2.dex */
    public static class DEFAULT_SEARCH_ENGINE {

        /* renamed from: a */
        public static int f28769a;

        /* renamed from: b */
        public static List<String> f28770b = new ArrayList(4);

        static {
            f28770b.add(AiQuService.class.getName());
            f28770b.add(XiaoZhuShiPinService.class.getName());
            f28770b.add(BaleService.class.getName());
            f28770b.add(CMService.class.getName());
        }

        /* renamed from: a */
        public static String m14675a() {
            String str = f28770b.get(f28769a % 4);
            f28769a++;
            return str;
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$DXJConfig */
    /* loaded from: classes2.dex */
    public static class DXJConfig {

        /* renamed from: a */
        public static String f28771a = "https://apizbsp.com";

        /* renamed from: b */
        public static String f28772b = "https://126.34885.xyz/changpian";

        /* renamed from: c */
        public static String f28773c = "https://126.34885.xyz/duanpian";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$FGConfig */
    /* loaded from: classes2.dex */
    public static class FGConfig {

        /* renamed from: a */
        public static String f28774a = "";

        /* renamed from: b */
        public static String f28775b = "";

        /* renamed from: c */
        public static String f28776c = "069C5AD3F6B297FB2BE3261A5D5559BBC82D8D0C:2";

        /* renamed from: d */
        public static String f28777d = "a1000";

        /* renamed from: e */
        public static String f28778e = "5.5.2";

        /* renamed from: f */
        public static String f28779f = "7205a6c3883caf95b52db5b534e12ec3";

        /* renamed from: g */
        public static String f28780g = "";

        /* renamed from: h */
        public static String f28781h = "";

        /* renamed from: i */
        public static List<String> f28782i = new ArrayList();

        /* renamed from: j */
        public static final RequestOptions f28783j = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.fg_place_holder).mo14616a(DiskCacheStrategy.f11559a);

        /* renamed from: k */
        public static List<String> f28784k = new ArrayList();

        /* renamed from: l */
        public static String f28785l = "http://api50.fiftymvapi.org:8080";

        static {
            f28782i.add("%E6%8E%A8%E8%8D%90");
            f28782i.add("%E6%8B%BC%E5%A4%9A%E5%A4%9A");
            f28782i.add("%E4%BB%8A%E6%97%A5%E5%A4%B4%E6%9D%A1");
            f28782i.add("%E6%9C%80%E6%96%B0");
            f28782i.add("%E5%B0%91%E5%A5%B3");
            f28782i.add("%E5%81%B7%E7%AA%A5");
            f28782i.add("SM");
            f28782i.add("%E4%BA%BA%E5%A6%96");
            f28782i.add("%E4%BA%BA%E5%85%BD");
            f28782i.add("%E6%81%8B%E7%89%A9");
            f28784k.add("http://api.fiftymvapi.com:8080");
            f28784k.add("http://api.fiftymvapi.net:8080");
            f28784k.add("http://api50.fiftymvapi.org:8080");
            f28784k.add("http://api.fiftymvapi.info:8080");
        }

        /* renamed from: a */
        public static String m14674a() {
            return f28785l;
        }

        /* renamed from: a */
        public static void m14673a(String str) {
            f28785l = str;
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$HGConfig */
    /* loaded from: classes2.dex */
    public static class HGConfig {

        /* renamed from: a */
        public static String f28786a = "https://api66.capcom.work";

        /* renamed from: b */
        public static String f28787b = "molika@webSecret#12021!0219";

        /* renamed from: c */
        public static String f28788c = "8f966d17ae1749699c124e1f1ca89662C30mC30mCJ8sC3G";

        /* renamed from: d */
        public static String f28789d = "05a7bb2e98b23c05c1bdeae2496337562a58fb34eb5ffb846e8e79072bfa0bc04800fa01c79417dbb4";

        /* renamed from: e */
        public static String f28790e = "beb48d9dasdas221112d8f213eeb9";

        /* renamed from: f */
        public static String f28791f = "https://hgustp.sekiro.info";

        /* renamed from: g */
        public static String f28792g = "https://shyv2.sekiro.info";

        /* renamed from: h */
        public static String f28793h = "https://hgapi6.scxhht.com";

        /* renamed from: i */
        public static String f28794i = "405";

        /* renamed from: j */
        public static final RequestOptions f28795j = new RequestOptions().mo14627c().mo14626d().mo14608b(R.color.hg_img_place_holder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$HXConfig */
    /* loaded from: classes2.dex */
    public static class HXConfig {

        /* renamed from: a */
        public static String f28796a = "https://v1.chifanlemei.com";

        /* renamed from: b */
        public static String f28797b = "http://static.uosbp.com";

        /* renamed from: c */
        public static final RequestOptions f28798c = new RequestOptions().mo14627c().mo14626d().mo14608b(R.color.hx_place_holder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$KHConfig */
    /* loaded from: classes2.dex */
    public static class KHConfig {

        /* renamed from: a */
        public static String f28799a = "https://api4.kuaihuoapi.com";

        /* renamed from: b */
        public static String f28800b = "https://flc.fashlandcn.com";

        /* renamed from: c */
        public static String f28801c = "https://bllj.baolailuju.com";

        /* renamed from: d */
        public static String f28802d = "https://mmt.maimaitom.com";

        /* renamed from: e */
        public static String f28803e = "https://search1.kuaihuoapi.com";

        /* renamed from: f */
        public static String f28804f = "7.1";

        /* renamed from: g */
        public static String f28805g = "";

        /* renamed from: h */
        public static String f28806h = "";

        /* renamed from: i */
        public static final RequestOptions f28807i = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.kh_holder_resource_list).mo14616a(DiskCacheStrategy.f11559a);

        /* renamed from: j */
        public static final RequestOptions f28808j = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.kh_default_label_icon).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$KSConfig */
    /* loaded from: classes2.dex */
    public static class KSConfig {

        /* renamed from: a */
        public static String f28809a = "ca3a2848d4e4417eb6ebfbffdc1f3212";

        /* renamed from: b */
        public static String f28810b = "";

        /* renamed from: c */
        public static String f28811c = "2.0.0";

        /* renamed from: d */
        public static String f28812d = "https://play.nbaidu.com";

        /* renamed from: e */
        public static String f28813e = "http://v2.ksapi002.me:2052";

        /* renamed from: f */
        public static List<String> f28814f = new ArrayList();

        /* renamed from: g */
        public static HashMap<String, String> f28815g = new HashMap<>();

        static {
            f28814f.add("http://v2.ksapi003.me:2052");
            f28814f.add("http://v2.ksapi002.me:2052");
            f28814f.add("http://api.ksapi.me");
            f28815g.put("user-agent", InMemoryRepo.m14647c().f29018h);
            f28815g.put("Accept-Language", "zh-CN,zh;q=0.8");
        }

        /* renamed from: a */
        public static String m14672a() {
            return f28813e;
        }

        /* renamed from: a */
        public static void m14671a(String str) {
            f28813e = str;
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$LSJConfig */
    /* loaded from: classes2.dex */
    public static class LSJConfig {

        /* renamed from: a */
        public static String f28816a = "00000000-0000-0000-0000-000000000000";

        /* renamed from: b */
        public static String f28817b = "";

        /* renamed from: c */
        public static String f28818c = "5.1.4";

        /* renamed from: d */
        public static List<Integer> f28819d = new ArrayList();

        /* renamed from: e */
        public static String f28820e = "https://imagebd.sichu.store";

        /* renamed from: f */
        public static List<String> f28821f = new ArrayList();

        /* renamed from: g */
        public static List<String> f28822g = new ArrayList();

        /* renamed from: h */
        public static String f28823h = "https://app.clapic.me";

        /* renamed from: i */
        public static final RequestOptions f28824i = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.lsj_img_holder).mo14616a(DiskCacheStrategy.f11559a);

        static {
            f28821f.add("dev");
            f28819d.add(4);
            f28822g.add("https://app.clapic.me");
            f28822g.add("https://app.clapib.me");
            f28822g.add("https://app.clapid.me");
            f28822g.add("https://app.clapia.me");
        }

        /* renamed from: a */
        public static String m14670a() {
            return f28823h;
        }

        /* renamed from: b */
        public static String m14668b() {
            return InMemoryRepo.m14647c().f29017g + ";SuiRui/d/ver=" + f28818c;
        }

        /* renamed from: a */
        public static void m14669a(String str) {
            f28823h = str;
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$LaiLiaoConfig */
    /* loaded from: classes2.dex */
    public static class LaiLiaoConfig {

        /* renamed from: b */
        public static String f28826b = "";

        /* renamed from: c */
        public static String f28827c = "";

        /* renamed from: d */
        public static String f28828d = "";

        /* renamed from: a */
        public static String f28825a = "http://3jk.r2253.com";

        /* renamed from: e */
        public static String f28829e = f28825a + "/api/public/?service=";

        /* renamed from: f */
        public static String f28830f = "";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$LouFengConfig */
    /* loaded from: classes2.dex */
    public static class LouFengConfig {

        /* renamed from: a */
        public static String f28831a = "http://s8xxapp.com:80";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$LutubeConfig */
    /* loaded from: classes2.dex */
    public static class LutubeConfig {

        /* renamed from: a */
        public static String f28832a = "https://luinstall.oss-cn-hongkong.aliyuncs.com/android.txt?token=";

        /* renamed from: b */
        public static String f28833b = "";

        /* renamed from: c */
        public static String f28834c = "";

        /* renamed from: d */
        public static String f28835d = "";

        /* renamed from: e */
        public static String f28836e = "2.63";

        /* renamed from: f */
        public static String f28837f = "";

        /* renamed from: g */
        public static List<String> f28838g = new ArrayList();

        /* renamed from: h */
        public static List<String> f28839h = new ArrayList();

        static {
            f28838g.add("%E6%9C%80%E6%96%B0");
            f28838g.add("%E6%8E%92%E8%A1%8C");
            f28838g.add("%E7%8B%AC%E5%AE%B6");
            f28838g.add("%E4%B8%AD%E6%96%87");
            f28838g.add("%E6%97%A0%E7%A0%81");
            f28839h.add("%E6%9C%80%E6%96%B0");
            f28839h.add("%E6%8E%92%E8%A1%8C");
            f28839h.add("%E8%87%AA%E6%8B%8D");
            f28839h.add("%E5%81%B7%E6%8B%8D");
            f28839h.add("%E5%AD%A6%E7%94%9F");
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$MDConfig */
    /* loaded from: classes2.dex */
    public static class MDConfig {

        /* renamed from: a */
        public static String f28840a = "http://api1111.yuanyuanliuliu.com:80/api/";

        /* renamed from: b */
        public static String f28841b = "";

        /* renamed from: c */
        public static String f28842c = "";

        /* renamed from: d */
        public static String f28843d = "";

        /* renamed from: e */
        public static Integer f28844e = null;

        /* renamed from: f */
        public static String f28845f = "5.0.2";

        /* renamed from: g */
        public static Integer f28846g = null;

        /* renamed from: h */
        public static Integer f28847h = null;

        /* renamed from: i */
        public static String f28848i = null;

        /* renamed from: j */
        public static String f28849j = "";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$MTConfig */
    /* loaded from: classes2.dex */
    public static class MTConfig {

        /* renamed from: a */
        public static String f28850a = "https://51smt3.xyz";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$ManManLuConfig */
    /* loaded from: classes2.dex */
    public static class ManManLuConfig {

        /* renamed from: a */
        public static String f28851a = "https://manmanlu-install.oss-accelerate.aliyuncs.com/host.txt";

        /* renamed from: b */
        public static String f28852b = "";

        /* renamed from: c */
        public static String f28853c = "";

        /* renamed from: d */
        public static String f28854d = "";

        /* renamed from: e */
        public static String f28855e = "";

        /* renamed from: f */
        public static String f28856f = "1.2.0";

        /* renamed from: g */
        public static String f28857g = "";

        /* renamed from: h */
        public static String f28858h = "okhttp/3.12.0";

        /* renamed from: i */
        public static String f28859i = "";

        /* renamed from: j */
        public static List<Pair<String, Integer>> f28860j = new ArrayList();

        /* renamed from: k */
        public static HashMap<String, String> f28861k = new HashMap<>();

        static {
            f28860j.add(new Pair<>("%E9%9F%A9%E6%BC%AB", 4));
            f28860j.add(new Pair<>("CG%E5%9C%88", 5));
            f28860j.add(new Pair<>("%E5%8D%95%E8%A1%8C%E6%9C%AC", 1));
            f28860j.add(new Pair<>("%E5%90%8C%E4%BA%BA", 3));
            f28860j.add(new Pair<>("COS", 6));
            f28860j.add(new Pair<>("%E7%9F%AD%E7%AF%87", 2));
            f28861k.put("platform", "Android");
            f28861k.put(VUserManagerService.ATTR_USER_VERSION, f28856f);
            f28861k.put("user-agent", f28858h);
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$MaoMiConfig */
    /* loaded from: classes2.dex */
    public static class MaoMiConfig {

        /* renamed from: a */
        public static String f28862a = "http://124.156.133.116:8089";

        /* renamed from: b */
        public static final RequestOptions f28863b = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.mm_image_holder).mo14616a(DiskCacheStrategy.f11559a);

        /* renamed from: c */
        public static final RequestOptions f28864c = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.mm_image_holder).mo14616a(DiskCacheStrategy.f11559a).mo14617a((Transformation<Bitmap>) new CircleCrop());

        /* renamed from: a */
        public static String m14667a() {
            return f28862a;
        }

        /* renamed from: a */
        public static void m14666a(String str) {
            f28862a = str;
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$MeiMengConfig */
    /* loaded from: classes2.dex */
    public static class MeiMengConfig {

        /* renamed from: a */
        public static String f28865a = "";

        /* renamed from: b */
        public static String f28866b = "";

        /* renamed from: c */
        public static String f28867c = "";

        /* renamed from: d */
        public static String f28868d = "http://49.234.72.103";

        /* renamed from: e */
        public static String f28869e = "http://v2.hebei-minmetals.com.cn:80";

        /* renamed from: a */
        public static String m14664a(String str) {
            f28868d = str;
            return str;
        }

        /* renamed from: a */
        public static String m14665a() {
            return f28868d;
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$NaNaConfig */
    /* loaded from: classes2.dex */
    public static class NaNaConfig {

        /* renamed from: a */
        public static String f28870a = "https://public.zhengfengkeji.cn/host.txt";

        /* renamed from: b */
        public static String f28871b = "";

        /* renamed from: c */
        public static String f28872c = "";

        /* renamed from: d */
        public static String f28873d = "";

        /* renamed from: e */
        public static String f28874e = "";

        /* renamed from: f */
        public static final RequestOptions f28875f = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.nana_ic_image_default_horizontal).mo14616a(DiskCacheStrategy.f11559a);

        /* renamed from: g */
        public static List<String> f28876g = new ArrayList();

        /* renamed from: h */
        public static List<String> f28877h = new ArrayList();

        static {
            f28877h.add("%E6%9C%80%E6%96%B0");
            f28877h.add("%E6%8E%92%E8%A1%8C");
            f28877h.add("%E5%9B%BD%E4%BA%A7");
            f28877h.add("%E5%A4%A7%E7%A5%9E");
            f28877h.add("SWAG");
            f28877h.add("%E5%8F%B0%E6%B9%BE");
            f28877h.add("%E6%AC%A7%E7%BE%8E");
            f28877h.add("%E9%9F%A9%E5%9B%BD");
            f28877h.add("FC2");
            f28876g.add("%E6%9C%80%E6%96%B0");
            f28876g.add("%E6%8E%92%E8%A1%8C");
            f28876g.add("%E7%8B%AC%E5%AE%B6");
            f28876g.add("%E4%B8%AD%E6%96%87");
            f28876g.add("%E6%97%A0%E7%A0%81");
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$NingMengConfig */
    /* loaded from: classes2.dex */
    public static class NingMengConfig {

        /* renamed from: a */
        public static String f28878a = "http://www.xabg1.com:80";

        /* renamed from: b */
        public static String f28879b = "";

        /* renamed from: c */
        public static String f28880c = "9067";

        /* renamed from: d */
        public static String f28881d = "xiao_ai";

        /* renamed from: e */
        public static String f28882e = "";

        /* renamed from: f */
        public static final RequestOptions f28883f = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.nm_place_holder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$QKConfig */
    /* loaded from: classes2.dex */
    public static class QKConfig {

        /* renamed from: a */
        public static String f28884a = "http://fsfanteriormanagement.com:80";

        /* renamed from: b */
        public static String f28885b = "https://www.taoerye.com";

        /* renamed from: c */
        public static String f28886c = "http://fsfcjanaturalbuilding.com:80/api/index.m3u8?m3u8=";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$QiYouConfig */
    /* loaded from: classes2.dex */
    public static class QiYouConfig {

        /* renamed from: a */
        public static String f28887a = "http://api.iwanna.asia:80";

        /* renamed from: b */
        public static String f28888b = "3.3.5";

        /* renamed from: c */
        public static String f28889c = "";

        /* renamed from: d */
        public static String f28890d = "https://p.puc5.com";

        /* renamed from: e */
        public static String f28891e = "https://image.thpjfbv.cn";

        /* renamed from: f */
        public static final RequestOptions f28892f = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.qiyou_img_place_holder).mo14616a(DiskCacheStrategy.f11559a);

        /* renamed from: g */
        public static String f28893g = "a1000";

        /* renamed from: h */
        public static String f28894h = "com.hurts.person";

        /* renamed from: i */
        public static String f28895i = "android";

        /* renamed from: j */
        public static String f28896j = "e79465cfbb39cjdusihcuekd3b066a6e";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$QiuKuiConfig */
    /* loaded from: classes2.dex */
    public static class QiuKuiConfig {

        /* renamed from: a */
        public static String f28897a = "http://fsfanteriormanagement.com";

        /* renamed from: b */
        public static final RequestOptions f28898b = new RequestOptions().mo14627c().mo14626d().mo14608b(R.color.hx_place_holder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$RiYeConfig */
    /* loaded from: classes2.dex */
    public static class RiYeConfig {

        /* renamed from: a */
        public static String f28899a = "http://ryimg.hubeixny.net";

        /* renamed from: b */
        public static String f28900b = "http://43.129.190.172";

        /* renamed from: c */
        public static String f28901c = "";

        /* renamed from: d */
        public static String f28902d = "";

        /* renamed from: e */
        public static String f28903e = "";

        /* renamed from: f */
        public static List<Pair<String, Integer>> f28904f = new ArrayList();

        /* renamed from: g */
        public static String f28905g = "http://159.75.251.194";

        /* renamed from: h */
        public static List<String> f28906h = new ArrayList();

        static {
            f28904f.add(new Pair<>("%E6%8E%A8%E8%8D%90", 1));
            f28904f.add(new Pair<>("%E6%9C%80%E6%96%B0", 2));
            f28904f.add(new Pair<>("%E5%9B%BD%E4%BA%A7", 3));
            f28904f.add(new Pair<>("%E6%97%A5%E9%9F%A9", 4));
            f28904f.add(new Pair<>("%E6%AC%A7%E7%BE%8E", 5));
            f28904f.add(new Pair<>("%E7%83%AD%E9%97%A8", Integer.valueOf((int) TbsLog.TBSLOG_CODE_SDK_INIT)));
            f28904f.add(new Pair<>("%E7%B2%BE%E9%80%89", -1));
            f28906h.add("http://106.54.191.171");
            f28906h.add("http://159.75.251.194");
        }

        /* renamed from: a */
        public static String m14663a() {
            return f28905g;
        }

        /* renamed from: a */
        public static void m14662a(String str) {
            f28905g = str;
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$SGConfig */
    /* loaded from: classes2.dex */
    public static class SGConfig {

        /* renamed from: a */
        public static String f28907a = "https://api.sgbe2.xyz";

        /* renamed from: b */
        public static String f28908b = "https://cdn.yongze.cc";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$SMTConfig */
    /* loaded from: classes2.dex */
    public static class SMTConfig {

        /* renamed from: a */
        public static String f28909a = "http://api.mtaoapi006.com:8080";

        /* renamed from: b */
        public static String f28910b = "2.1.2";

        /* renamed from: c */
        public static String f28911c = "";

        /* renamed from: d */
        public static String f28912d = "";

        /* renamed from: e */
        public static final RequestOptions f28913e = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.smt_img_place_holder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$ShanQueConfig */
    /* loaded from: classes2.dex */
    public static class ShanQueConfig {

        /* renamed from: a */
        public static String f28914a = "http://api.gdonvgz.cn:80";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$TJJConfig */
    /* loaded from: classes2.dex */
    public static class TJJConfig {

        /* renamed from: a */
        public static Integer f28915a = 6;

        /* renamed from: b */
        public static Integer f28916b = 17;

        /* renamed from: c */
        public static Integer f28917c = 13;

        /* renamed from: d */
        public static Integer f28918d = 12;

        /* renamed from: e */
        public static Integer f28919e = 16;

        /* renamed from: f */
        public static final RequestOptions f28920f = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.tjj_img_holder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$TaiYangConfig */
    /* loaded from: classes2.dex */
    public static class TaiYangConfig {

        /* renamed from: a */
        public static String f28921a = "";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$TianMeiFakeConfig */
    /* loaded from: classes2.dex */
    public static class TianMeiFakeConfig {

        /* renamed from: a */
        public static String f28922a = "";

        /* renamed from: b */
        public static String f28923b = "okhttp/3.9.0";

        /* renamed from: c */
        public static String f28924c = "https://www.hahaha.hehe/";

        /* renamed from: d */
        public static List<String> f28925d = new ArrayList();

        /* renamed from: e */
        public static String f28926e = "https://api.901clo.cn";

        /* renamed from: f */
        public static List<String> f28927f = new ArrayList();

        static {
            f28925d.add("%E6%8E%A8%E8%8D%90");
            f28925d.add("%E7%B2%BE%E9%80%89");
            f28925d.add("%E5%88%86%E7%B1%BB");
            f28927f.add("https://api.901clo.cn");
            f28927f.add("https://api.liuxiaoyan123.com");
            f28927f.add("https://api.xsg-sanhe.com");
            f28927f.add("https://api.tangnvshi.com");
        }

        /* renamed from: a */
        public static String m14661a() {
            return f28926e;
        }

        /* renamed from: a */
        public static void m14660a(String str) {
            f28926e = str;
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$TomConfig */
    /* loaded from: classes2.dex */
    public static class TomConfig {

        /* renamed from: a */
        public static String f28928a = "https://092tom.com";

        /* renamed from: b */
        public static String f28929b = "352530080875693";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$VAppType */
    /* loaded from: classes2.dex */
    public static class VAppType {
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$VideoPlayConfig */
    /* loaded from: classes2.dex */
    public static class VideoPlayConfig {

        /* renamed from: a */
        public static int f28930a = 60;

        /* renamed from: b */
        public static int f28931b = 120;

        /* renamed from: c */
        public static int f28932c = 10;
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$WQSQConfig */
    /* loaded from: classes2.dex */
    public static class WQSQConfig {

        /* renamed from: a */
        public static String f28933a = "http://ws.bz-cf.com";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$WoWoConfig */
    /* loaded from: classes2.dex */
    public static class WoWoConfig {

        /* renamed from: a */
        public static String f28934a = "http://api.xmdsyey.com";

        /* renamed from: b */
        public static String f28935b = "eyJhbGciOiJIUzI1NiJ9.eyJleHQiOjE1OTg1MjU1OTYwMzIsInVpZCI6MTQ4NDk1LCJpYXQiOjE1OTc1ODY0OTc5MjB9.RTid5mewe0Ffz8Cidmzyu5Yui7H71YUItaReLUkAeVM";

        /* renamed from: c */
        public static final RequestOptions f28936c = new RequestOptions().mo14627c().mo14626d().mo14608b(R.color.wowo_place_holder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$XFBConfig */
    /* loaded from: classes2.dex */
    public static class XFBConfig {

        /* renamed from: a */
        public static String f28937a = "https://apiet.cdzxjc.com/api";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$XRKConfig */
    /* loaded from: classes2.dex */
    public static class XRKConfig {

        /* renamed from: a */
        public static String f28938a = "https://api.xrkbe2.xyz";

        /* renamed from: b */
        public static String f28939b = "https://cdn.fresh580.com";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$XiangJiaoConfig */
    /* loaded from: classes2.dex */
    public static class XiangJiaoConfig {

        /* renamed from: a */
        public static String f28940a = "https://872ey03f0i299fp2m4ee.lagoapps.com";

        /* renamed from: b */
        public static final RequestOptions f28941b = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.xj_place_holder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$XiangYaoConfig */
    /* loaded from: classes2.dex */
    public static class XiangYaoConfig {

        /* renamed from: a */
        public static String f28942a = "";

        /* renamed from: b */
        public static String f28943b = "27";

        /* renamed from: c */
        public static String f28944c = "okhttp/3.9.1";

        /* renamed from: d */
        public static String f28945d = "http://hengkai66.com";

        /* renamed from: e */
        public static List<String> f28946e = new ArrayList();

        static {
            f28946e.add("http://bctlabels.com");
            f28946e.add("http://ucardway.com");
            f28946e.add("http://hengkai66.com");
        }

        /* renamed from: a */
        public static String m14659a() {
            return f28945d;
        }

        /* renamed from: a */
        public static void m14658a(String str) {
            f28945d = str;
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$XiaoZhuConfig */
    /* loaded from: classes2.dex */
    public static class XiaoZhuConfig {

        /* renamed from: a */
        public static String f28947a = "https://api.pv123.app";

        /* renamed from: b */
        public static String f28948b = "https://pv-oa-huawei.jijiyiyiwealth.com";

        /* renamed from: c */
        public static String f28949c = "https://pv-oa-huawei.jijiyiyiwealth.com";

        /* renamed from: d */
        public static String f28950d = "pv123";

        /* renamed from: e */
        public static final RequestOptions f28951e = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.xz_place_holder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$XiongMaoConfig */
    /* loaded from: classes2.dex */
    public static class XiongMaoConfig {

        /* renamed from: a */
        public static String f28952a = "http://domain.yachuangcm.com:80/api/census/domain/";

        /* renamed from: b */
        public static String f28953b = "https://api.kkiik.com";

        /* renamed from: c */
        public static String f28954c = "1.4.3";

        /* renamed from: d */
        public static String f28955d = "14";

        /* renamed from: e */
        public static String f28956e = "";

        /* renamed from: f */
        public static String f28957f = "";

        /* renamed from: g */
        public static String f28958g = "";

        /* renamed from: h */
        public static String f28959h = "";

        /* renamed from: i */
        public static String f28960i = "";

        /* renamed from: j */
        public static String f28961j = "5";

        /* renamed from: k */
        public static String f28962k = "com.llhmebho";

        /* renamed from: l */
        public static String f28963l = "308204a830820390a0030";

        /* renamed from: m */
        public static String f28964m = "熊猫视频";

        /* renamed from: n */
        public static String f28965n = "";

        /* renamed from: o */
        public static String f28966o = "https://www.hahaha.hehe/";

        /* renamed from: p */
        public static final RequestOptions f28967p = new RequestOptions().mo14627c().mo14626d().mo14608b(R.color.fg_action_bar_bg).mo14616a(DiskCacheStrategy.f11559a);

        /* renamed from: q */
        public static final RequestOptions f28968q = new RequestOptions().mo14627c().mo14626d().mo14608b(R.color.fg_img_holder_color).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$YTBConfig */
    /* loaded from: classes2.dex */
    public static class YTBConfig {

        /* renamed from: a */
        public static String f28969a = "http://fsfapermanentcosmeticartistry.com:80";

        /* renamed from: b */
        public static String f28970b = "https://www.taoerye.com";

        /* renamed from: c */
        public static String f28971c = "http://sekihfde.com:80/api/index.m3u8?m3u8=";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$YTConfig */
    /* loaded from: classes2.dex */
    public static class YTConfig {

        /* renamed from: a */
        public static String f28972a = "https://qcfem364cngtx9jq66.amitaoapps.com";

        /* renamed from: b */
        public static String f28973b = "";

        /* renamed from: c */
        public static String f28974c = "c4ca4238a0b923820dcc509a6f75849b";

        /* renamed from: d */
        public static String f28975d = "28c8edde3d61a0411511d3b1866f0636";

        /* renamed from: e */
        public static String f28976e = "https://5hktcyrqxfgyi7ans9.hmitaoapps.com";

        /* renamed from: f */
        public static String f28977f = "http://big.gfapp6.xyz:80";

        /* renamed from: g */
        public static String f28978g = "android";

        /* renamed from: h */
        public static String f28979h = "";

        /* renamed from: i */
        public static String f28980i = "";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$YaBoYuLeConfig */
    /* loaded from: classes2.dex */
    public static class YaBoYuLeConfig {

        /* renamed from: a */
        public static String f28981a = "https://xxxfuck.app";

        /* renamed from: b */
        public static String f28982b = "https://yaboxxxapp05.com";

        /* renamed from: c */
        public static String f28983c = "bbin.mobile.xbbPorn.kitkat37";

        /* renamed from: d */
        public static String f28984d = "okhttp/4.1.0";

        /* renamed from: e */
        public static String f28985e = "https://y0100a.com";

        /* renamed from: f */
        public static String f28986f = "3.2.363";

        /* renamed from: g */
        public static String f28987g = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJkYXRhIjoiMSJ9.7FEqsvErYGlvmExqBOB2xNnsgcKA4pskl51W5M4tkdc";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$YaoJingConfig */
    /* loaded from: classes2.dex */
    public static class YaoJingConfig {

        /* renamed from: a */
        public static String f28988a = "https://yjjk4.top";

        /* renamed from: b */
        public static String f28989b = "47";
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$YouShouConfig */
    /* loaded from: classes2.dex */
    public static class YouShouConfig {

        /* renamed from: a */
        public static String f28990a = "https://api.dhfndd.com";

        /* renamed from: b */
        public static String f28991b = "https://tp.biandikeji.com";

        /* renamed from: c */
        public static String f28992c = "";

        /* renamed from: d */
        public static String f28993d = "3333333333333333";

        /* renamed from: e */
        public static String f28994e = "1111111111111111";

        /* renamed from: f */
        public static String f28995f = "";

        /* renamed from: g */
        public static List<String> f28996g = new ArrayList();

        static {
            f28996g.add("%E6%8E%A8%E8%8D%90");
            f28996g.add("%E6%8E%92%E8%A1%8C");
            f28996g.add("%E6%9C%80%E6%96%B0");
            f28996g.add("%E7%B2%BE%E9%80%89");
            f28996g.add("%E7%83%AD%E9%97%A8");
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$YuMiConfig */
    /* loaded from: classes2.dex */
    public static class YuMiConfig {

        /* renamed from: a */
        public static String f28997a = "https://45ba16tqg7rbwcu6574l.zxzymyf.com";

        /* renamed from: b */
        public static final RequestOptions f28998b = new RequestOptions().mo14627c().mo14626d().mo14608b(R.drawable.ym_place_holder).mo14616a(DiskCacheStrategy.f11559a);
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$ZYDConfig */
    /* loaded from: classes2.dex */
    public static class ZYDConfig {

        /* renamed from: a */
        public static String f28999a = "https://www.ipjiekou.com/api/v1/get_ip";

        /* renamed from: b */
        public static String f29000b = "";

        /* renamed from: c */
        public static String f29001c = "https://eksaweb.xyz:8888";

        /* renamed from: d */
        public static String f29002d = "";

        /* renamed from: e */
        public static List<String> f29003e = new ArrayList();

        /* renamed from: f */
        public static List<String> f29004f = new ArrayList();

        static {
            f29003e.add("%E6%9C%80%E6%96%B0");
            f29003e.add("%E6%8E%92%E8%A1%8C");
            f29004f.add("%E7%8B%AC%E5%AE%B6");
            f29004f.add("%E5%9B%BD%E4%BA%A7");
            f29004f.add("%E6%97%A5%E9%9F%A9");
            f29004f.add("%E6%AC%A7%E7%BE%8E");
        }
    }

    /* renamed from: com.hex.wanshiwu.v2.config.AppConst$ZhiBoConfig */
    /* loaded from: classes2.dex */
    public static class ZhiBoConfig {

        /* renamed from: a */
        public static String f29005a = "http://l.lzpeng.com/api/public/?service=Home.getHot";

        /* renamed from: b */
        public static String f29006b = "http://api.vipmisss.com:81/xcdsw/json.txt";

        /* renamed from: c */
        public static final RequestOptions f29007c = new RequestOptions().mo14627c().mo14626d().mo14608b(R.color.wowo_place_holder).mo14616a(DiskCacheStrategy.f11559a);
    }
}

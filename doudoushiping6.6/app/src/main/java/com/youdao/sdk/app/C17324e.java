package com.youdao.sdk.app;

import com.umeng.socialize.net.utils.C16443b;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: com.youdao.sdk.app.e */
/* loaded from: classes5.dex */
public class C17324e {

    /* renamed from: a */
    public static final String f55076a = "oppo";

    /* renamed from: b */
    public static final String f55077b = "aicloud";

    /* renamed from: c */
    public static final String f55078c = "zhangyue";

    /* renamed from: d */
    public static String f55079d = "aicloud";

    /* renamed from: e */
    public static Set<String> f55080e = new HashSet();

    /* renamed from: f */
    public static final String[] f55081f = {"自动", "中文", "日文", "英文", "韩文", "法文", "俄文", "西班牙文", "葡萄牙文", "越南文", "繁体中文", "印地文"};

    /* renamed from: j */
    private static Map<String, Language> f55085j = new HashMap();

    /* renamed from: k */
    private static Map<String, Language> f55086k = new HashMap();

    /* renamed from: g */
    public static Set<String> f55082g = new HashSet();

    /* renamed from: h */
    public static Set<String> f55083h = new HashSet();

    /* renamed from: i */
    public static Set<String> f55084i = new HashSet();

    static {
        f55085j.put("自动", Language.AUTO);
        f55085j.put("中文", Language.CHINESE);
        f55085j.put("日文", Language.JAPANESE);
        f55085j.put("英文", Language.ENGLISH);
        f55085j.put("韩文", Language.KOREAN);
        f55085j.put("法文", Language.FRENCH);
        f55085j.put("西班牙文", Language.SPANISH);
        f55085j.put("俄文", Language.RUSSIAN);
        f55085j.put("葡萄牙文", Language.PORTUGUESE);
        f55085j.put("越南文", Language.Vietnamese);
        f55085j.put("繁体中文", Language.TraditionalChinese);
        f55085j.put("印地文", Language.INDO);
        f55086k.put(Language.AUTO.getCode(), Language.AUTO);
        f55086k.put(Language.CHINESE.getCode(), Language.CHINESE);
        f55086k.put(Language.JAPANESE.getCode(), Language.JAPANESE);
        f55086k.put(Language.ENGLISH.getCode(), Language.ENGLISH);
        f55086k.put(Language.KOREAN.getCode(), Language.KOREAN);
        f55086k.put(Language.FRENCH.getCode(), Language.FRENCH);
        f55086k.put(Language.SPANISH.getCode(), Language.SPANISH);
        f55086k.put(Language.RUSSIAN.getCode(), Language.RUSSIAN);
        f55086k.put(Language.PORTUGUESE.getCode(), Language.PORTUGUESE);
        f55086k.put(Language.Vietnamese.getCode(), Language.Vietnamese);
        f55086k.put(Language.TraditionalChinese.getCode(), Language.TraditionalChinese);
        f55086k.put(Language.INDO.getCode(), Language.INDO);
        f55083h.add("zh-CHS");
        f55083h.add(C16443b.f51497i);
        f55082g.add("zh-CHS");
        f55082g.add(C16443b.f51497i);
        f55082g.add("ja");
        f55082g.add("ko");
        f55082g.add(C16443b.f51469F);
        f55082g.add("es");
        f55082g.add("vi");
        f55080e.add(f55076a);
        f55080e.add(f55077b);
        f55080e.add(f55078c);
        f55084i.add(C16443b.f51497i);
        f55084i.add("hi");
    }

    /* renamed from: a */
    public static Language m18756a(String str) {
        return f55085j.get(str);
    }

    /* renamed from: b */
    public static Language m18753b(String str) {
        return f55086k.get(str);
    }

    /* renamed from: a */
    public static boolean m18755a(String str, String str2) {
        if (f55079d.equals(f55078c)) {
            return f55083h.contains(str) && f55083h.contains(str2);
        }
        if (!f55082g.contains(str) || !f55082g.contains(str2) || (!"zh-CHS".equals(str) && !"zh-CHS".equals(str2))) {
            return f55079d.equals(f55076a) && f55084i.contains(str) && f55084i.contains(str2);
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m18757a() {
        return f55079d.equals(f55076a);
    }

    /* renamed from: b */
    public static boolean m18754b() {
        return !f55079d.equals(f55076a);
    }
}

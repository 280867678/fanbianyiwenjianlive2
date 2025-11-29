package com.youdao.sdk.app;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class e {
    public static String a = "aicloud";
    public static Set<String> b = new HashSet();
    private static Map<String, Language> c = new HashMap();
    private static Map<String, Language> d = new HashMap();
    public static Set<String> e = new HashSet();
    public static Set<String> f = new HashSet();
    public static Set<String> g = new HashSet();

    static {
        new String[]{"自动", "中文", "日文", "英文", "韩文", "法文", "俄文", "西班牙文", "葡萄牙文", "越南文", "繁体中文", "印地文"};
        c.put("自动", Language.AUTO);
        c.put("中文", Language.CHINESE);
        c.put("日文", Language.JAPANESE);
        c.put("英文", Language.ENGLISH);
        c.put("韩文", Language.KOREAN);
        c.put("法文", Language.FRENCH);
        c.put("西班牙文", Language.SPANISH);
        c.put("俄文", Language.RUSSIAN);
        c.put("葡萄牙文", Language.PORTUGUESE);
        c.put("越南文", Language.Vietnamese);
        c.put("繁体中文", Language.TraditionalChinese);
        c.put("印地文", Language.INDO);
        d.put(Language.AUTO.getCode(), Language.AUTO);
        d.put(Language.CHINESE.getCode(), Language.CHINESE);
        d.put(Language.JAPANESE.getCode(), Language.JAPANESE);
        d.put(Language.ENGLISH.getCode(), Language.ENGLISH);
        d.put(Language.KOREAN.getCode(), Language.KOREAN);
        d.put(Language.FRENCH.getCode(), Language.FRENCH);
        d.put(Language.SPANISH.getCode(), Language.SPANISH);
        d.put(Language.RUSSIAN.getCode(), Language.RUSSIAN);
        d.put(Language.PORTUGUESE.getCode(), Language.PORTUGUESE);
        d.put(Language.Vietnamese.getCode(), Language.Vietnamese);
        d.put(Language.TraditionalChinese.getCode(), Language.TraditionalChinese);
        d.put(Language.INDO.getCode(), Language.INDO);
        f.add("zh-CHS");
        f.add("en");
        e.add("zh-CHS");
        e.add("en");
        e.add("ja");
        e.add("ko");
        e.add("fr");
        e.add("es");
        e.add("vi");
        b.add("oppo");
        b.add("aicloud");
        b.add("zhangyue");
        g.add("en");
        g.add("hi");
    }

    public static Language a(String str) {
        return d.get(str);
    }

    public static Language b(String str) {
        return c.get(str);
    }
}

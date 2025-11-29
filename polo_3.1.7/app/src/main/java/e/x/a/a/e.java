package e.x.a.a;

import com.youdao.sdk.app.Language;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static String f14207a = "aicloud";

    /* renamed from: b  reason: collision with root package name */
    public static Set<String> f14208b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    public static Map<String, Language> f14209c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public static Map<String, Language> f14210d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    public static Set<String> f14211e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public static Set<String> f14212f = new HashSet();

    /* renamed from: g  reason: collision with root package name */
    public static Set<String> f14213g = new HashSet();

    static {
        new String[]{"自动", "中文", "日文", "英文", "韩文", "法文", "俄文", "西班牙文", "葡萄牙文", "越南文", "繁体中文", "印地文"};
        f14209c.put("自动", Language.AUTO);
        f14209c.put("中文", Language.CHINESE);
        f14209c.put("日文", Language.JAPANESE);
        f14209c.put("英文", Language.ENGLISH);
        f14209c.put("韩文", Language.KOREAN);
        f14209c.put("法文", Language.FRENCH);
        f14209c.put("西班牙文", Language.SPANISH);
        f14209c.put("俄文", Language.RUSSIAN);
        f14209c.put("葡萄牙文", Language.PORTUGUESE);
        f14209c.put("越南文", Language.Vietnamese);
        f14209c.put("繁体中文", Language.TraditionalChinese);
        f14209c.put("印地文", Language.INDO);
        f14210d.put(Language.AUTO.getCode(), Language.AUTO);
        f14210d.put(Language.CHINESE.getCode(), Language.CHINESE);
        f14210d.put(Language.JAPANESE.getCode(), Language.JAPANESE);
        f14210d.put(Language.ENGLISH.getCode(), Language.ENGLISH);
        f14210d.put(Language.KOREAN.getCode(), Language.KOREAN);
        f14210d.put(Language.FRENCH.getCode(), Language.FRENCH);
        f14210d.put(Language.SPANISH.getCode(), Language.SPANISH);
        f14210d.put(Language.RUSSIAN.getCode(), Language.RUSSIAN);
        f14210d.put(Language.PORTUGUESE.getCode(), Language.PORTUGUESE);
        f14210d.put(Language.Vietnamese.getCode(), Language.Vietnamese);
        f14210d.put(Language.TraditionalChinese.getCode(), Language.TraditionalChinese);
        f14210d.put(Language.INDO.getCode(), Language.INDO);
        f14212f.add("zh-CHS");
        f14212f.add("en");
        f14211e.add("zh-CHS");
        f14211e.add("en");
        f14211e.add("ja");
        f14211e.add("ko");
        f14211e.add("fr");
        f14211e.add("es");
        f14211e.add("vi");
        f14208b.add("oppo");
        f14208b.add("aicloud");
        f14208b.add("zhangyue");
        f14213g.add("en");
        f14213g.add("hi");
    }

    public static Language a(String str) {
        return f14210d.get(str);
    }

    public static Language b(String str) {
        return f14209c.get(str);
    }
}

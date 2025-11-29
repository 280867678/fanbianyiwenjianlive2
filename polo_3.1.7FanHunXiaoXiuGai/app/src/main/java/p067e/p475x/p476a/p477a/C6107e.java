package p067e.p475x.p476a.p477a;

import com.youdao.sdk.app.Language;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* renamed from: e.x.a.a.e */
/* loaded from: classes2.dex */
public class C6107e {

    /* renamed from: a */
    public static String f20470a = "aicloud";

    /* renamed from: b */
    public static Set<String> f20471b = new HashSet();

    /* renamed from: c */
    public static Map<String, Language> f20472c = new HashMap();

    /* renamed from: d */
    public static Map<String, Language> f20473d = new HashMap();

    /* renamed from: e */
    public static Set<String> f20474e = new HashSet();

    /* renamed from: f */
    public static Set<String> f20475f = new HashSet();

    /* renamed from: g */
    public static Set<String> f20476g = new HashSet();

    static {
        new String[]{"自动", "中文", "日文", "英文", "韩文", "法文", "俄文", "西班牙文", "葡萄牙文", "越南文", "繁体中文", "印地文"};
        f20472c.put("自动", Language.AUTO);
        f20472c.put("中文", Language.CHINESE);
        f20472c.put("日文", Language.JAPANESE);
        f20472c.put("英文", Language.ENGLISH);
        f20472c.put("韩文", Language.KOREAN);
        f20472c.put("法文", Language.FRENCH);
        f20472c.put("西班牙文", Language.SPANISH);
        f20472c.put("俄文", Language.RUSSIAN);
        f20472c.put("葡萄牙文", Language.PORTUGUESE);
        f20472c.put("越南文", Language.Vietnamese);
        f20472c.put("繁体中文", Language.TraditionalChinese);
        f20472c.put("印地文", Language.INDO);
        f20473d.put(Language.AUTO.getCode(), Language.AUTO);
        f20473d.put(Language.CHINESE.getCode(), Language.CHINESE);
        f20473d.put(Language.JAPANESE.getCode(), Language.JAPANESE);
        f20473d.put(Language.ENGLISH.getCode(), Language.ENGLISH);
        f20473d.put(Language.KOREAN.getCode(), Language.KOREAN);
        f20473d.put(Language.FRENCH.getCode(), Language.FRENCH);
        f20473d.put(Language.SPANISH.getCode(), Language.SPANISH);
        f20473d.put(Language.RUSSIAN.getCode(), Language.RUSSIAN);
        f20473d.put(Language.PORTUGUESE.getCode(), Language.PORTUGUESE);
        f20473d.put(Language.Vietnamese.getCode(), Language.Vietnamese);
        f20473d.put(Language.TraditionalChinese.getCode(), Language.TraditionalChinese);
        f20473d.put(Language.INDO.getCode(), Language.INDO);
        f20475f.add("zh-CHS");
        f20475f.add("en");
        f20474e.add("zh-CHS");
        f20474e.add("en");
        f20474e.add("ja");
        f20474e.add("ko");
        f20474e.add("fr");
        f20474e.add("es");
        f20474e.add("vi");
        f20471b.add("oppo");
        f20471b.add("aicloud");
        f20471b.add("zhangyue");
        f20476g.add("en");
        f20476g.add("hi");
    }

    /* renamed from: a */
    public static Language m822a(String str) {
        return f20473d.get(str);
    }

    /* renamed from: b */
    public static Language m821b(String str) {
        return f20472c.get(str);
    }
}

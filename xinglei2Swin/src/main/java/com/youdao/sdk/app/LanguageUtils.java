package com.youdao.sdk.app;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LanguageUtils {
    public static final String AICLOUD_PROFILE = "aicloud";
    public static Set<String> OPPO_OFFLINE_SUPPORT_LANGUAGE_SET = new HashSet();
    public static final String OPPO_PROFILE = "oppo";
    public static String USER_PROFILE = "aicloud";
    public static Set<String> USER_PROFILE_SET = new HashSet();
    public static Set<String> YOUDAO_OFFLINE_SUPPORT_LANGUAGE_SET = new HashSet();
    public static Set<String> ZHANGYUE_OFFLINE_SUPPORT_LANGUAGE_SET = new HashSet();
    public static final String ZHANGYUE_PROFILE = "zhangyue";
    public static final String[] langs = new String[]{"自动", "中文", "日文", "英文", "韩文", "法文", "俄文", "西班牙文", "葡萄牙文", "越南文", "繁体中文", "印地文"};
    private static Map<String, Language> languageCodeMap = new HashMap();
    private static Map<String, Language> languageNameMap = new HashMap();

    static {
        languageNameMap.put("自动", Language.AUTO);
        languageNameMap.put("中文", Language.CHINESE);
        languageNameMap.put("日文", Language.JAPANESE);
        languageNameMap.put("英文", Language.ENGLISH);
        languageNameMap.put("韩文", Language.KOREAN);
        languageNameMap.put("法文", Language.FRENCH);
        languageNameMap.put("西班牙文", Language.SPANISH);
        languageNameMap.put("俄文", Language.RUSSIAN);
        languageNameMap.put("葡萄牙文", Language.PORTUGUESE);
        languageNameMap.put("越南文", Language.Vietnamese);
        languageNameMap.put("繁体中文", Language.TraditionalChinese);
        languageNameMap.put("印地文", Language.INDO);
        languageCodeMap.put(Language.AUTO.getCode(), Language.AUTO);
        languageCodeMap.put(Language.CHINESE.getCode(), Language.CHINESE);
        languageCodeMap.put(Language.JAPANESE.getCode(), Language.JAPANESE);
        languageCodeMap.put(Language.ENGLISH.getCode(), Language.ENGLISH);
        languageCodeMap.put(Language.KOREAN.getCode(), Language.KOREAN);
        languageCodeMap.put(Language.FRENCH.getCode(), Language.FRENCH);
        languageCodeMap.put(Language.SPANISH.getCode(), Language.SPANISH);
        languageCodeMap.put(Language.RUSSIAN.getCode(), Language.RUSSIAN);
        languageCodeMap.put(Language.PORTUGUESE.getCode(), Language.PORTUGUESE);
        languageCodeMap.put(Language.Vietnamese.getCode(), Language.Vietnamese);
        languageCodeMap.put(Language.TraditionalChinese.getCode(), Language.TraditionalChinese);
        languageCodeMap.put(Language.INDO.getCode(), Language.INDO);
        String str = "zh-CHS";
        ZHANGYUE_OFFLINE_SUPPORT_LANGUAGE_SET.add(str);
        String str2 = "en";
        ZHANGYUE_OFFLINE_SUPPORT_LANGUAGE_SET.add(str2);
        YOUDAO_OFFLINE_SUPPORT_LANGUAGE_SET.add(str);
        YOUDAO_OFFLINE_SUPPORT_LANGUAGE_SET.add(str2);
        YOUDAO_OFFLINE_SUPPORT_LANGUAGE_SET.add("ja");
        YOUDAO_OFFLINE_SUPPORT_LANGUAGE_SET.add("ko");
        YOUDAO_OFFLINE_SUPPORT_LANGUAGE_SET.add("fr");
        YOUDAO_OFFLINE_SUPPORT_LANGUAGE_SET.add("es");
        YOUDAO_OFFLINE_SUPPORT_LANGUAGE_SET.add("vi");
        USER_PROFILE_SET.add(OPPO_PROFILE);
        USER_PROFILE_SET.add(AICLOUD_PROFILE);
        USER_PROFILE_SET.add(ZHANGYUE_PROFILE);
        OPPO_OFFLINE_SUPPORT_LANGUAGE_SET.add(str2);
        OPPO_OFFLINE_SUPPORT_LANGUAGE_SET.add("hi");
    }

    public static Language getLangByName(String str) {
        return (Language) languageNameMap.get(str);
    }

    public static Language getLangByCode(String str) {
        return (Language) languageCodeMap.get(str);
    }

    public static boolean isOfflineSuppurtLang(String str, String str2) {
        if (USER_PROFILE.equals(ZHANGYUE_PROFILE)) {
            return (ZHANGYUE_OFFLINE_SUPPORT_LANGUAGE_SET.contains(str) == null || ZHANGYUE_OFFLINE_SUPPORT_LANGUAGE_SET.contains(str2) == null) ? false : true;
        } else {
            if (YOUDAO_OFFLINE_SUPPORT_LANGUAGE_SET.contains(str) && YOUDAO_OFFLINE_SUPPORT_LANGUAGE_SET.contains(str2)) {
                String str3 = "zh-CHS";
                if (str3.equals(str) || str3.equals(str2)) {
                    return true;
                }
            }
            return (!USER_PROFILE.equals(OPPO_PROFILE) || OPPO_OFFLINE_SUPPORT_LANGUAGE_SET.contains(str) == null || OPPO_OFFLINE_SUPPORT_LANGUAGE_SET.contains(str2) == null) ? false : true;
        }
    }

    public static boolean isSupportNMT() {
        return USER_PROFILE.equals(OPPO_PROFILE);
    }

    public static boolean isSupportSMT() {
        return !USER_PROFILE.equals(OPPO_PROFILE);
    }
}

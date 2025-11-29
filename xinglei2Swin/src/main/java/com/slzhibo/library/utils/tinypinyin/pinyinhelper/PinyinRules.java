package com.slzhibo.library.utils.tinypinyin.pinyinhelper;

import java.util.HashMap;
import java.util.Map;

public final class PinyinRules {
    private final Map<String, String[]> mOverrides = new HashMap();

    public PinyinRules add(char c, String str) {
        this.mOverrides.put(String.valueOf(c), new String[]{str});
        return this;
    }

    public PinyinRules add(String str, String str2) {
        this.mOverrides.put(str, new String[]{str2});
        return this;
    }

    String toPinyin(char c) {
        return ((String[]) this.mOverrides.get(String.valueOf(c)))[0];
    }

    PinyinMapDict toPinyinMapDict() {
        return new PinyinMapDict() {
            public Map<String, String[]> mapping() {
                return PinyinRules.this.mOverrides;
            }
        };
    }
}

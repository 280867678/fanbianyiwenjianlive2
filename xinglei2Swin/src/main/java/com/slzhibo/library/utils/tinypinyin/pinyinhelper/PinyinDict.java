package com.slzhibo.library.utils.tinypinyin.pinyinhelper;

import java.util.Set;

public interface PinyinDict {
    String[] toPinyin(String str);

    Set<String> words();
}

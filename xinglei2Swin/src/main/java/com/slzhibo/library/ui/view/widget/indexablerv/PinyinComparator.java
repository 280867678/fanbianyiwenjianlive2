package com.slzhibo.library.ui.view.widget.indexablerv;

import androidx.annotation.NonNull;
import java.util.Comparator;

class PinyinComparator<T extends IndexableEntity> implements Comparator<EntityWrapper<T>> {
    PinyinComparator() {
    }

    public int compare(EntityWrapper<T> entityWrapper, EntityWrapper<T> entityWrapper2) {
        entityWrapper = entityWrapper.getIndexByField();
        entityWrapper2 = entityWrapper2.getIndexByField();
        String str = "";
        if (entityWrapper == null) {
            entityWrapper = str;
        }
        if (entityWrapper2 == null) {
            entityWrapper2 = str;
        }
        return compareIndexName(entityWrapper.trim(), entityWrapper2.trim());
    }

    private int compareIndexName(String str, String str2) {
        int i = 0;
        String word = getWord(str, 0);
        String word2 = getWord(str2, 0);
        while (word.equals(word2) && !word.equals("")) {
            i++;
            word = getWord(str, i);
            word2 = getWord(str2, i);
        }
        return word.compareTo(word2);
    }

    @NonNull
    private String getWord(String str, int i) {
        int i2 = i + 1;
        if (str.length() < i2) {
            return "";
        }
        if (PinyinUtil.matchingPolyphone(str)) {
            str = PinyinUtil.getPingYin(PinyinUtil.getPolyphoneRealHanzi(str).substring(i, i2));
        } else {
            str = PinyinUtil.getPingYin(str.substring(i, i2));
        }
        return str;
    }
}

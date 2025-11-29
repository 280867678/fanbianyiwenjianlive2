package org.eclipse.jetty.util;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;

public class HostMap<TYPE> extends HashMap<String, TYPE> {
    public HostMap() {
        super(11);
    }

    public HostMap(int i) {
        super(i);
    }

    public TYPE put(String str, TYPE type) throws IllegalArgumentException {
        return super.put(str, type);
    }

    public TYPE get(Object obj) {
        return super.get(obj);
    }

    public Object getLazyMatches(String str) {
        if (str == null) {
            return LazyList.getList(super.entrySet());
        }
        str = str.trim();
        HashSet hashSet = new HashSet();
        int indexOf;
        do {
            hashSet.add(str);
            indexOf = str.indexOf(46);
            if (indexOf > 0) {
                str = str.substring(indexOf + 1);
                continue;
            }
        } while (indexOf > 0);
        str = null;
        for (Entry entry : super.entrySet()) {
            if (hashSet.contains(entry.getKey())) {
                str = LazyList.add(str, entry);
            }
        }
        return str;
    }
}

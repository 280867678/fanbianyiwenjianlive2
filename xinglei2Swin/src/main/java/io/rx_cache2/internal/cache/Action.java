package io.rx_cache2.internal.cache;

import io.rx_cache2.internal.Memory;
import io.rx_cache2.internal.Persistence;
import java.util.ArrayList;
import java.util.List;

abstract class Action {
    private static final String PREFIX_DYNAMIC_KEY = "$d$d$d$";
    private static final String PREFIX_DYNAMIC_KEY_GROUP = "$g$g$g$";
    protected final Memory memory;
    protected final Persistence persistence;

    public Action(Memory memory, Persistence persistence) {
        this.memory = memory;
        this.persistence = persistence;
    }

    protected String composeKey(String str, String str2, String str3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(PREFIX_DYNAMIC_KEY);
        stringBuilder.append(str2);
        stringBuilder.append(PREFIX_DYNAMIC_KEY_GROUP);
        stringBuilder.append(str3);
        return stringBuilder.toString();
    }

    protected List<String> getKeysOnMemoryMatchingProviderKey(String str) {
        List<String> arrayList = new ArrayList();
        for (String str2 : this.memory.keySet()) {
            if (str.equals(str2.substring(0, str2.lastIndexOf(PREFIX_DYNAMIC_KEY)))) {
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    protected List<String> getKeysOnMemoryMatchingDynamicKey(String str, String str2) {
        List<String> arrayList = new ArrayList();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(PREFIX_DYNAMIC_KEY);
        stringBuilder.append(str2);
        str = stringBuilder.toString();
        for (String str3 : this.memory.keySet()) {
            if (str.equals(str3.substring(0, str3.lastIndexOf(PREFIX_DYNAMIC_KEY_GROUP)))) {
                arrayList.add(str3);
            }
        }
        return arrayList;
    }

    protected String getKeyOnMemoryMatchingDynamicKeyGroup(String str, String str2, String str3) {
        return composeKey(str, str2, str3);
    }
}

package org.bouncycastle.util;

import java.util.ArrayList;

class Strings$StringListImpl extends ArrayList<String> implements StringList {
    private Strings$StringListImpl() {
    }

    public void add(int i, String str) {
        super.add(i, str);
    }

    public boolean add(String str) {
        return super.add(str);
    }

    public /* bridge */ /* synthetic */ String get(int i) {
        return (String) super.get(i);
    }

    public String set(int i, String str) {
        return (String) super.set(i, str);
    }

    public String[] toStringArray() {
        String[] strArr = new String[size()];
        for (int i = 0; i != strArr.length; i++) {
            strArr[i] = (String) get(i);
        }
        return strArr;
    }

    public String[] toStringArray(int i, int i2) {
        String[] strArr = new String[(i2 - i)];
        int i3 = i;
        while (i3 != size() && i3 != i2) {
            strArr[i3 - i] = (String) get(i3);
            i3++;
        }
        return strArr;
    }
}

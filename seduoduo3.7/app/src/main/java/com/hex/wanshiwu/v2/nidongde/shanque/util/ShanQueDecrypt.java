package com.hex.wanshiwu.v2.nidongde.shanque.util;

import android.text.TextUtils;

/* renamed from: com.hex.wanshiwu.v2.nidongde.shanque.util.ShanQueDecrypt */
/* loaded from: classes2.dex */
public class ShanQueDecrypt {
    /* renamed from: a */
    public static String m11200a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.delete(0, sb.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            for (int i2 = 0; i2 < 70; i2++) {
                if (str.charAt(i) == "HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8VFNIlbfM/D74WjS_EUzYuw?1ecxXyLRB=&".charAt(i2)) {
                    int i3 = i2 - 1;
                    if (i3 < 0) {
                        sb.append("HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8VFNIlbfM/D74WjS_EUzYuw?1ecxXyLRB=&".charAt(69));
                    } else {
                        sb.append("HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8VFNIlbfM/D74WjS_EUzYuw?1ecxXyLRB=&".charAt(i3));
                    }
                }
            }
        }
        return sb.toString();
    }
}

package com.hex.wanshiwu.v2.nidongde.lailiao.util;

import android.text.TextUtils;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lailiao.util.LaiLiaoDecryptPlayUrlUtil */
/* loaded from: classes2.dex */
public class LaiLiaoDecryptPlayUrlUtil {
    /* renamed from: a */
    public static String m12674a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.delete(0, sb.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            for (int i2 = 0; i2 < 71; i2++) {
                if (str.charAt(i) == "HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8V;FNIlbfM/D74Wj&S_E=UzYuw?1ecxXyLRB".charAt(i2)) {
                    int i3 = i2 - 1;
                    if (i3 < 0) {
                        sb.append("HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8V;FNIlbfM/D74Wj&S_E=UzYuw?1ecxXyLRB".charAt(70));
                    } else {
                        sb.append("HmTPvkJ3otK5gp.COdrAi:q09Z62ash-QGn8V;FNIlbfM/D74Wj&S_E=UzYuw?1ecxXyLRB".charAt(i3));
                    }
                }
            }
        }
        return sb.toString();
    }
}

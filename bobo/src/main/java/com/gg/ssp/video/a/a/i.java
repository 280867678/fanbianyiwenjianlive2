package com.gg.ssp.video.a.a;

import android.text.TextUtils;
import com.gg.ssp.video.a.x;

/* compiled from: Md5FileNameGenerator */
public class i implements c {
    @Override // com.gg.ssp.video.a.a.c
    public String a(String str) {
        String b = b(str);
        String d = x.d(str);
        if (TextUtils.isEmpty(b)) {
            return d;
        }
        return d + "." + b;
    }

    private String b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }
}

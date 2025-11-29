package com.danikula.videocache.p152a;

import android.text.TextUtils;
import com.danikula.videocache.ProxyCacheUtils;

/* renamed from: com.danikula.videocache.a.f */
/* loaded from: classes.dex */
public class Md5FileNameGenerator implements FileNameGenerator {

    /* renamed from: a */
    private static final int f12729a = 4;

    @Override // com.danikula.videocache.p152a.FileNameGenerator
    /* renamed from: a */
    public String mo24057a(String str) {
        String b = m24056b(str);
        String d = ProxyCacheUtils.m23935d(str);
        if (TextUtils.isEmpty(b)) {
            return d;
        }
        return d + "." + b;
    }

    /* renamed from: b */
    private String m24056b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }
}

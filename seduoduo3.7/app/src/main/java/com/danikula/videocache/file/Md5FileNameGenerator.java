package com.danikula.videocache.file;

import android.text.TextUtils;
import com.danikula.videocache.ProxyCacheUtils;

/* loaded from: classes.dex */
public class Md5FileNameGenerator implements FileNameGenerator {
    @Override // com.danikula.videocache.file.FileNameGenerator
    /* renamed from: a */
    public String mo31667a(String str) {
        String b = m31666b(str);
        String a = ProxyCacheUtils.m31693a(str);
        if (TextUtils.isEmpty(b)) {
            return a;
        }
        return a + "." + b;
    }

    /* renamed from: b */
    public final String m31666b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1);
    }
}

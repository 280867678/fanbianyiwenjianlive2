package com.danikula.videocache.t;

import android.text.TextUtils;
import com.danikula.videocache.p;

/* compiled from: Md5FileNameGenerator.java */
/* loaded from: classes.dex */
public class f implements c {

    /* renamed from: a  reason: collision with root package name */
    private static final int f4382a = 4;

    private String b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return (lastIndexOf == -1 || lastIndexOf <= str.lastIndexOf(47) || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf + 1, str.length());
    }

    @Override // com.danikula.videocache.t.c
    public String a(String str) {
        String b2 = b(str);
        String a2 = p.a(str);
        if (TextUtils.isEmpty(b2)) {
            return a2;
        }
        return a2 + "." + b2;
    }
}

package defpackage;

import cn.jiguang.net.HttpUtils;
import com.danikula.videocache.l;

/* compiled from: Md5FileNameGenerator.java */
/* renamed from: r4  reason: default package */
/* loaded from: classes.dex */
public class r4 implements n4 {
    @Override // defpackage.n4
    public String a(String str) {
        String c = c(str);
        String b = b(str);
        return c + HttpUtils.PATHS_SEPARATOR + b;
    }

    public String b(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        int lastIndexOf2 = str.lastIndexOf(47);
        return (lastIndexOf == -1 || lastIndexOf <= lastIndexOf2 || (lastIndexOf + 2) + 4 <= str.length()) ? "" : str.substring(lastIndexOf2 + 1, str.length());
    }

    public String c(String str) {
        return l.a(str);
    }
}

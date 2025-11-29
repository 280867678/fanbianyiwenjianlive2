package cn.jiguang.g;

import cn.jiguang.d.h.c;
import java.util.Date;

/* loaded from: classes.dex */
public final class l {
    private long a = System.currentTimeMillis();

    public final void a(String str) {
        long currentTimeMillis = System.currentTimeMillis() - this.a;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" | cost time:");
        sb.append(c.a("mm:ss:SSS").format(new Date(currentTimeMillis)));
    }
}

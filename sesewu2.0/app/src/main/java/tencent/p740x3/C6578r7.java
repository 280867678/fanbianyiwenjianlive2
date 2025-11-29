package tencent.p740x3;

import java.text.SimpleDateFormat;
import java.util.Locale;
import tencent.p583s1.outline;

/* renamed from: tencent.x3.r7 */
/* loaded from: classes.dex */
public final class C6578r7 {

    /* renamed from: c */
    public static SimpleDateFormat f24610c = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US);

    /* renamed from: a */
    public String f24611a;

    /* renamed from: b */
    public long f24612b;

    public C6578r7(String str, long j) {
        this.f24611a = str;
        this.f24612b = j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(f24610c.format(Long.valueOf(this.f24612b)));
        sb.append(": ");
        return outline.m3653M(sb, this.f24611a, "\n");
    }
}

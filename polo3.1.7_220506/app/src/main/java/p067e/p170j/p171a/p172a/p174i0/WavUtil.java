package p067e.p170j.p171a.p172a.p174i0;

import com.alibaba.fastjson.asm.Label;
import com.lzy.okgo.cache.CacheEntity;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.i0.y */
/* loaded from: classes.dex */
public final class WavUtil {

    /* renamed from: a */
    public static final int f13642a = C4643i0.m6238b("RIFF");

    /* renamed from: b */
    public static final int f13643b = C4643i0.m6238b("WAVE");

    /* renamed from: c */
    public static final int f13644c = C4643i0.m6238b("fmt ");

    static {
        C4643i0.m6238b(CacheEntity.DATA);
    }

    /* renamed from: a */
    public static int m8525a(int i, int i2) {
        if (i != 1) {
            if (i == 3) {
                return i2 == 32 ? 4 : 0;
            }
            if (i != 65534) {
                if (i == 6) {
                    return Label.FORWARD_REFERENCE_TYPE_WIDE;
                }
                if (i != 7) {
                    return 0;
                }
                return Label.FORWARD_REFERENCE_TYPE_SHORT;
            }
        }
        return C4643i0.m6233c(i2);
    }
}

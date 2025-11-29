package e.j.a.a.i0;

import com.alibaba.fastjson.asm.Label;
import com.lzy.okgo.cache.CacheEntity;
import e.j.a.a.w0.i0;

/* compiled from: WavUtil.java */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    public static final int f9071a = i0.b("RIFF");

    /* renamed from: b  reason: collision with root package name */
    public static final int f9072b = i0.b("WAVE");

    /* renamed from: c  reason: collision with root package name */
    public static final int f9073c = i0.b("fmt ");

    static {
        i0.b(CacheEntity.DATA);
    }

    public static int a(int i2, int i3) {
        if (i2 != 1) {
            if (i2 == 3) {
                return i3 == 32 ? 4 : 0;
            }
            if (i2 != 65534) {
                if (i2 == 6) {
                    return Label.FORWARD_REFERENCE_TYPE_WIDE;
                }
                if (i2 != 7) {
                    return 0;
                }
                return Label.FORWARD_REFERENCE_TYPE_SHORT;
            }
        }
        return i0.c(i3);
    }
}

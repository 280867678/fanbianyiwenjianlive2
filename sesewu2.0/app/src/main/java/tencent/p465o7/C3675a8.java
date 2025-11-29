package tencent.p465o7;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.a8 */
/* loaded from: classes.dex */
public final class C3675a8 {

    /* renamed from: a */
    public static final Charset f15512a = Charset.forName("UTF-8");

    /* renamed from: b */
    public static final byte[] f15513b;

    static {
        Charset.forName("US-ASCII");
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f15513b = bArr;
        ByteBuffer.wrap(bArr);
        int i = 0 + 0;
    }

    /* renamed from: a */
    public static int m6401a(boolean z) {
        return z ? 1231 : 1237;
    }

    /* renamed from: b */
    public static int m6400b(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: c */
    public static Object m6399c(Object obj, Object obj2) {
        AbstractC4005w8 w8Var = (AbstractC4005w8) obj2;
        AbstractC3823k6 k6Var = (AbstractC3823k6) ((AbstractC4005w8) obj).mo5604c();
        Objects.requireNonNull(k6Var);
        C3914q7 q7Var = (C3914q7) k6Var;
        if (q7Var.f16028a.getClass().isInstance(w8Var)) {
            q7Var.m5791g((AbstractC3974u7) ((AbstractC3838l6) w8Var));
            return q7Var.m5788j();
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }
}

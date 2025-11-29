package tencent.p465o7;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.b6 */
/* loaded from: classes.dex */
public abstract class AbstractC3688b6 {
    @Nullable

    /* renamed from: g */
    public static volatile AbstractC3673a6 f15524g;

    /* renamed from: a */
    public final C4045z5 f15526a;

    /* renamed from: b */
    public final String f15527b;

    /* renamed from: c */
    public final Object f15528c;

    /* renamed from: d */
    public volatile int f15529d = -1;

    /* renamed from: e */
    public volatile Object f15530e;

    /* renamed from: f */
    public static final Object f15523f = new Object();

    /* renamed from: h */
    public static final AtomicInteger f15525h = new AtomicInteger();

    static {
        new AtomicReference();
    }

    public /* synthetic */ AbstractC3688b6(C4045z5 z5Var, String str, Object obj) {
        if (z5Var.f16170a != null) {
            this.f15526a = z5Var;
            this.f15527b = str;
            this.f15528c = obj;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    /* renamed from: a */
    public abstract Object mo5548a(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0015, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:18:0x0058, B:20:0x005e, B:22:0x006c, B:27:0x0088, B:29:0x0098, B:33:0x00a1, B:35:0x00a7, B:38:0x00b7, B:39:0x00b9, B:41:0x00bf, B:44:0x00c7, B:45:0x00c9, B:47:0x00d9, B:49:0x00ea, B:52:0x00f9, B:54:0x010c, B:55:0x010f, B:56:0x0113, B:57:0x0118, B:58:0x0122, B:59:0x0123, B:60:0x0128, B:61:0x0129), top: B:67:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0015, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:18:0x0058, B:20:0x005e, B:22:0x006c, B:27:0x0088, B:29:0x0098, B:33:0x00a1, B:35:0x00a7, B:38:0x00b7, B:39:0x00b9, B:41:0x00bf, B:44:0x00c7, B:45:0x00c9, B:47:0x00d9, B:49:0x00ea, B:52:0x00f9, B:54:0x010c, B:55:0x010f, B:56:0x0113, B:57:0x0118, B:58:0x0122, B:59:0x0123, B:60:0x0128, B:61:0x0129), top: B:67:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d9 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0015, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:18:0x0058, B:20:0x005e, B:22:0x006c, B:27:0x0088, B:29:0x0098, B:33:0x00a1, B:35:0x00a7, B:38:0x00b7, B:39:0x00b9, B:41:0x00bf, B:44:0x00c7, B:45:0x00c9, B:47:0x00d9, B:49:0x00ea, B:52:0x00f9, B:54:0x010c, B:55:0x010f, B:56:0x0113, B:57:0x0118, B:58:0x0122, B:59:0x0123, B:60:0x0128, B:61:0x0129), top: B:67:0x000b }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m6361b() {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.AbstractC3688b6.m6361b():java.lang.Object");
    }

    /* renamed from: c */
    public final String m6360c() {
        Objects.requireNonNull(this.f15526a);
        return this.f15527b;
    }
}

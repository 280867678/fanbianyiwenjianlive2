package kotlin.random;

import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.Serializable;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Random.kt */
/* loaded from: classes.dex */
public abstract class Random {
    @NotNull

    /* renamed from: b */
    public static final Default f40612b = new Default(null);

    /* renamed from: a */
    public static final Random f40611a = PlatformImplementationsKt.f40467a.m3994a();

    /* compiled from: Random.kt */
    /* loaded from: classes.dex */
    public static final class Default extends Random implements Serializable {

        /* compiled from: Random.kt */
        /* loaded from: classes.dex */
        private static final class Serialized implements Serializable {
            @NotNull

            /* renamed from: a */
            public static final Serialized f40613a = new Serialized();
        }

        public Default() {
        }

        @Override // kotlin.random.Random
        /* renamed from: a */
        public int mo3855a(int i) {
            return Random.f40611a.mo3855a(i);
        }

        @Override // kotlin.random.Random
        /* renamed from: b */
        public int mo3864b(int i) {
            return Random.f40611a.mo3864b(i);
        }

        @Override // kotlin.random.Random
        /* renamed from: c */
        public boolean mo3863c() {
            return Random.f40611a.mo3863c();
        }

        @Override // kotlin.random.Random
        /* renamed from: d */
        public double mo3862d() {
            return Random.f40611a.mo3862d();
        }

        @Override // kotlin.random.Random
        /* renamed from: e */
        public float mo3861e() {
            return Random.f40611a.mo3861e();
        }

        @Override // kotlin.random.Random
        /* renamed from: f */
        public int mo3854f() {
            return Random.f40611a.mo3854f();
        }

        @Override // kotlin.random.Random
        /* renamed from: g */
        public long mo3860g() {
            return Random.f40611a.mo3860g();
        }

        public /* synthetic */ Default(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // kotlin.random.Random
        /* renamed from: a */
        public int mo3867a(int i, int i2) {
            return Random.f40611a.mo3867a(i, i2);
        }

        @Override // kotlin.random.Random
        @NotNull
        /* renamed from: a */
        public byte[] mo3866a(@NotNull byte[] array) {
            Intrinsics.m3923c(array, "array");
            return Random.f40611a.mo3866a(array);
        }

        @Override // kotlin.random.Random
        @NotNull
        /* renamed from: a */
        public byte[] mo3865a(@NotNull byte[] array, int i, int i2) {
            Intrinsics.m3923c(array, "array");
            return Random.f40611a.mo3865a(array, i, i2);
        }
    }

    /* renamed from: a */
    public abstract int mo3855a(int i);

    /* renamed from: a */
    public int mo3867a(int i, int i2) {
        int i3;
        int f;
        int i4;
        RandomKt.m3858a(i, i2);
        int i5 = i2 - i;
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                i3 = mo3855a(RandomKt.m3859a(i5));
            } else {
                do {
                    f = mo3854f() >>> 1;
                    i4 = f % i5;
                } while ((f - i4) + (i5 - 1) < 0);
                i3 = i4;
            }
            return i + i3;
        }
        while (true) {
            int f2 = mo3854f();
            if (i <= f2 && i2 > f2) {
                return f2;
            }
        }
    }

    /* renamed from: c */
    public boolean mo3863c() {
        return mo3855a(1) != 0;
    }

    /* renamed from: d */
    public double mo3862d() {
        return PlatformRandomKt.m3869a(mo3855a(26), mo3855a(27));
    }

    /* renamed from: e */
    public float mo3861e() {
        return mo3855a(24) / ((float) SKWinNTUtils.MEM_RESET_UNDO);
    }

    /* renamed from: f */
    public int mo3854f() {
        return mo3855a(32);
    }

    /* renamed from: g */
    public long mo3860g() {
        return (mo3854f() << 32) + mo3854f();
    }

    /* renamed from: b */
    public int mo3864b(int i) {
        return mo3867a(0, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] mo3865a(@org.jetbrains.annotations.NotNull byte[] r7, int r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.Intrinsics.m3923c(r7, r0)
            int r0 = r7.length
            r1 = 0
            r2 = 1
            if (r8 >= 0) goto Lb
            goto L15
        Lb:
            if (r0 < r8) goto L15
            int r0 = r7.length
            if (r9 >= 0) goto L11
            goto L15
        L11:
            if (r0 < r9) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            java.lang.String r3 = "fromIndex ("
            if (r0 == 0) goto L85
            if (r8 > r9) goto L1d
            goto L1e
        L1d:
            r2 = 0
        L1e:
            if (r2 == 0) goto L5f
            int r0 = r9 - r8
            int r0 = r0 / 4
            r2 = r8
            r8 = 0
        L26:
            if (r8 >= r0) goto L49
            int r3 = r6.mo3854f()
            byte r4 = (byte) r3
            r7[r2] = r4
            int r4 = r2 + 1
            int r5 = r3 >>> 8
            byte r5 = (byte) r5
            r7[r4] = r5
            int r4 = r2 + 2
            int r5 = r3 >>> 16
            byte r5 = (byte) r5
            r7[r4] = r5
            int r4 = r2 + 3
            int r3 = r3 >>> 24
            byte r3 = (byte) r3
            r7[r4] = r3
            int r2 = r2 + 4
            int r8 = r8 + 1
            goto L26
        L49:
            int r9 = r9 - r2
            int r8 = r9 * 8
            int r8 = r6.mo3855a(r8)
        L50:
            if (r1 >= r9) goto L5e
            int r0 = r2 + r1
            int r3 = r1 * 8
            int r3 = r8 >>> r3
            byte r3 = (byte) r3
            r7[r0] = r3
            int r1 = r1 + 1
            goto L50
        L5e:
            return r7
        L5f:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r3)
            r7.append(r8)
            java.lang.String r8 = ") must be not greater than toIndex ("
            r7.append(r8)
            r7.append(r9)
            java.lang.String r8 = ")."
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        L85:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            r0.append(r8)
            java.lang.String r8 = ") or toIndex ("
            r0.append(r8)
            r0.append(r9)
            java.lang.String r8 = ") are out of range: 0.."
            r0.append(r8)
            int r7 = r7.length
            r0.append(r7)
            r7 = 46
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.random.Random.mo3865a(byte[], int, int):byte[]");
    }

    @NotNull
    /* renamed from: a */
    public byte[] mo3866a(@NotNull byte[] array) {
        Intrinsics.m3923c(array, "array");
        return mo3865a(array, 0, array.length);
    }
}

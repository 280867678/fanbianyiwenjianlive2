package tencent.p465o7;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import sun.misc.Unsafe;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;
import tv.danmaku.ijk.media.exo2.C7298R;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.y8 */
/* loaded from: classes.dex */
public final class C4034y8<T> implements AbstractC3766g9<T> {

    /* renamed from: o */
    public static final int[] f16149o = new int[0];

    /* renamed from: p */
    public static final Unsafe f16150p = C3737ea.m6258k();

    /* renamed from: a */
    public final int[] f16151a;

    /* renamed from: b */
    public final Object[] f16152b;

    /* renamed from: c */
    public final int f16153c;

    /* renamed from: d */
    public final int f16154d;

    /* renamed from: e */
    public final AbstractC4005w8 f16155e;

    /* renamed from: f */
    public final boolean f16156f;

    /* renamed from: g */
    public final boolean f16157g;

    /* renamed from: h */
    public final int[] f16158h;

    /* renamed from: i */
    public final int f16159i;

    /* renamed from: j */
    public final int f16160j;

    /* renamed from: k */
    public final AbstractC3810j8 f16161k;

    /* renamed from: l */
    public final AbstractC3976u9 f16162l;

    /* renamed from: m */
    public final AbstractC3779h7 f16163m;

    /* renamed from: n */
    public final C3930r8 f16164n;

    public C4034y8(int[] iArr, Object[] objArr, int i, int i2, AbstractC4005w8 w8Var, boolean z, int[] iArr2, int i3, int i4, C3676a9 a9Var, AbstractC3810j8 j8Var, AbstractC3976u9 u9Var, AbstractC3779h7 h7Var, C3930r8 r8Var) {
        this.f16151a = iArr;
        this.f16152b = objArr;
        this.f16153c = i;
        this.f16154d = i2;
        this.f16157g = z;
        this.f16156f = h7Var != null && h7Var.mo6162c(w8Var);
        this.f16158h = iArr2;
        this.f16159i = i3;
        this.f16160j = i4;
        this.f16161k = j8Var;
        this.f16162l = u9Var;
        this.f16163m = h7Var;
        this.f16155e = w8Var;
        this.f16164n = r8Var;
    }

    /* renamed from: B */
    public static C3991v9 m5544B(Object obj) {
        AbstractC3974u7 u7Var = (AbstractC3974u7) obj;
        C3991v9 v9Var = u7Var.zzc;
        if (v9Var != C3991v9.f16109f) {
            return v9Var;
        }
        C3991v9 b = C3991v9.m5614b();
        u7Var.zzc = b;
        return b;
    }

    /* renamed from: C */
    public static C4034y8 m5543C(AbstractC3960t8 t8Var, C3676a9 a9Var, AbstractC3810j8 j8Var, AbstractC3976u9 u9Var, AbstractC3779h7 h7Var, C3930r8 r8Var) {
        if (t8Var instanceof C3751f9) {
            return m5542D((C3751f9) t8Var, a9Var, j8Var, u9Var, h7Var, r8Var);
        }
        C3946s9 s9Var = (C3946s9) t8Var;
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0293  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p465o7.C4034y8 m5542D(tencent.p465o7.C3751f9 r35, tencent.p465o7.C3676a9 r36, tencent.p465o7.AbstractC3810j8 r37, tencent.p465o7.AbstractC3976u9 r38, tencent.p465o7.AbstractC3779h7 r39, tencent.p465o7.C3930r8 r40) {
        /*
            Method dump skipped, instructions count: 1042
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.C4034y8.m5542D(tencent.o7.f9, tencent.o7.a9, tencent.o7.j8, tencent.o7.u9, tencent.o7.h7, tencent.o7.r8):tencent.o7.y8");
    }

    /* renamed from: E */
    public static double m5541E(Object obj, long j) {
        return ((Double) C3737ea.m6259j(obj, j)).doubleValue();
    }

    /* renamed from: F */
    public static float m5540F(Object obj, long j) {
        return ((Float) C3737ea.m6259j(obj, j)).floatValue();
    }

    /* renamed from: I */
    public static int m5537I(Object obj, long j) {
        return ((Integer) C3737ea.m6259j(obj, j)).intValue();
    }

    /* renamed from: k */
    public static long m5529k(Object obj, long j) {
        return ((Long) C3737ea.m6259j(obj, j)).longValue();
    }

    /* renamed from: o */
    public static Field m5525o(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder X = outline.m3642X("Field ", str, " for ", name, " not found. Known fields are ");
            X.append(arrays);
            throw new RuntimeException(X.toString());
        }
    }

    /* renamed from: y */
    public static boolean m5515y(Object obj, long j) {
        return ((Boolean) C3737ea.m6259j(obj, j)).booleanValue();
    }

    /* renamed from: z */
    public static final void m5514z(int i, Object obj, AbstractC3857ma maVar) {
        if (obj instanceof String) {
            ((C3719d7) maVar).f15602a.mo5472l(i, (String) obj);
            return;
        }
        ((C3719d7) maVar).f15602a.mo5479e(i, (AbstractC4018x6) obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:0x04a4, code lost:
        if (r5 == 1048575) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x04a6, code lost:
        r30.putInt(r12, r5, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x04ac, code lost:
        r3 = r8.f16159i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x04b0, code lost:
        if (r3 >= r8.f16160j) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x04b2, code lost:
        r4 = r8.f16158h[r3];
        r5 = r8.f16151a[r4];
        r5 = tencent.p465o7.C3737ea.m6259j(r12, r8.m5530j(r4) & 1048575);
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x04c4, code lost:
        if (r5 != null) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x04cb, code lost:
        if (r8.m5528l(r4) != null) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x04cd, code lost:
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x04d0, code lost:
        r5 = (tencent.p465o7.C3915q8) r5;
        r0 = (tencent.p465o7.C3900p8) r8.m5526n(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x04d8, code lost:
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x04d9, code lost:
        if (r1 != 0) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x04dd, code lost:
        if (r0 != r36) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x04e4, code lost:
        throw tencent.p465o7.C3705c8.m6309c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x04e7, code lost:
        if (r0 > r36) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x04e9, code lost:
        if (r9 != r1) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x04eb, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x04f0, code lost:
        throw tencent.p465o7.C3705c8.m6309c();
     */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m5545A(java.lang.Object r33, byte[] r34, int r35, int r36, int r37, tencent.p465o7.C3883o6 r38) {
        /*
            Method dump skipped, instructions count: 1304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.C4034y8.m5545A(java.lang.Object, byte[], int, int, int, tencent.o7.o6):int");
    }

    /* renamed from: G */
    public final int m5539G(Object obj) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        Unsafe unsafe = f16150p;
        int i22 = 1048575;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 1048575;
        while (i23 < this.f16151a.length) {
            int j = m5530j(i23);
            int[] iArr = this.f16151a;
            int i27 = iArr[i23];
            int i28 = (j >>> 20) & NeuQuant.maxnetpos;
            if (i28 <= 17) {
                int i29 = iArr[i23 + 2];
                int i30 = i29 & i22;
                i = 1 << (i29 >>> 20);
                if (i30 != i26) {
                    i25 = unsafe.getInt(obj, i30);
                    i26 = i30;
                }
            } else {
                i = 0;
            }
            long j2 = i22 & j;
            switch (i28) {
                case 0:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        i3 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i3 + 8;
                        i24 += i2;
                        break;
                    }
                case 1:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        i4 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i4 + 4;
                        i24 += i2;
                        break;
                    }
                case 2:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        long j3 = unsafe.getLong(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i27 << 3);
                        i5 = AbstractC3704c7.m6318b(j3);
                        i2 = i6 + i5;
                        i24 += i2;
                        break;
                    }
                case 3:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        long j4 = unsafe.getLong(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i27 << 3);
                        i5 = AbstractC3704c7.m6318b(j4);
                        i2 = i6 + i5;
                        i24 += i2;
                        break;
                    }
                case 4:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        int i31 = unsafe.getInt(obj, j2);
                        i7 = AbstractC3704c7.m6319a(i27 << 3);
                        i8 = AbstractC3704c7.m6315t(i31);
                        i2 = i8 + i7;
                        i24 += i2;
                        break;
                    }
                case 5:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        i3 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i3 + 8;
                        i24 += i2;
                        break;
                    }
                case 6:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        i4 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i4 + 4;
                        i24 += i2;
                        break;
                    }
                case 7:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        i9 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i9 + 1;
                        i24 += i2;
                        break;
                    }
                case 8:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(obj, j2);
                        if (!(object instanceof AbstractC4018x6)) {
                            i7 = AbstractC3704c7.m6319a(i27 << 3);
                            i8 = AbstractC3704c7.m6313v((String) object);
                            i2 = i8 + i7;
                            i24 += i2;
                            break;
                        } else {
                            i11 = AbstractC3704c7.m6319a(i27 << 3);
                            i12 = ((AbstractC4018x6) object).mo5563h();
                            i10 = AbstractC3704c7.m6319a(i12);
                            i24 = i10 + i12 + i11 + i24;
                            break;
                        }
                    }
                case 9:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        i2 = C3796i9.m6154H(i27, unsafe.getObject(obj, j2), m5527m(i23));
                        i24 += i2;
                        break;
                    }
                case 10:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        i11 = AbstractC3704c7.m6319a(i27 << 3);
                        i12 = ((AbstractC4018x6) unsafe.getObject(obj, j2)).mo5563h();
                        i10 = AbstractC3704c7.m6319a(i12);
                        i24 = i10 + i12 + i11 + i24;
                        break;
                    }
                case 11:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        int i32 = unsafe.getInt(obj, j2);
                        i7 = AbstractC3704c7.m6319a(i27 << 3);
                        i8 = AbstractC3704c7.m6319a(i32);
                        i2 = i8 + i7;
                        i24 += i2;
                        break;
                    }
                case 12:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        int i33 = unsafe.getInt(obj, j2);
                        i7 = AbstractC3704c7.m6319a(i27 << 3);
                        i8 = AbstractC3704c7.m6315t(i33);
                        i2 = i8 + i7;
                        i24 += i2;
                        break;
                    }
                case 13:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        i4 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i4 + 4;
                        i24 += i2;
                        break;
                    }
                case 14:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        i3 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i3 + 8;
                        i24 += i2;
                        break;
                    }
                case 15:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        int i34 = unsafe.getInt(obj, j2);
                        i7 = AbstractC3704c7.m6319a(i27 << 3);
                        i8 = AbstractC3704c7.m6319a((i34 >> 31) ^ (i34 + i34));
                        i2 = i8 + i7;
                        i24 += i2;
                        break;
                    }
                case 16:
                    if ((i & i25) == 0) {
                        break;
                    } else {
                        long j5 = unsafe.getLong(obj, j2);
                        i13 = AbstractC3704c7.m6319a(i27 << 3);
                        i14 = AbstractC3704c7.m6318b((j5 >> 63) ^ (j5 + j5));
                        i2 = i14 + i13;
                        i24 += i2;
                        break;
                    }
                case 17:
                    if ((i25 & i) == 0) {
                        break;
                    } else {
                        i2 = AbstractC3704c7.m6316s(i27, (AbstractC4005w8) unsafe.getObject(obj, j2), m5527m(i23));
                        i24 += i2;
                        break;
                    }
                case 18:
                    i2 = C3796i9.m6161A(i27, (List) unsafe.getObject(obj, j2));
                    i24 += i2;
                    break;
                case 19:
                    i2 = C3796i9.m6119y(i27, (List) unsafe.getObject(obj, j2));
                    i24 += i2;
                    break;
                case 20:
                    i2 = C3796i9.m6156F(i27, (List) unsafe.getObject(obj, j2));
                    i24 += i2;
                    break;
                case 21:
                    i2 = C3796i9.m6145Q(i27, (List) unsafe.getObject(obj, j2), false);
                    i24 += i2;
                    break;
                case 22:
                    i2 = C3796i9.m6158D(i27, (List) unsafe.getObject(obj, j2), false);
                    i24 += i2;
                    break;
                case 23:
                    i2 = C3796i9.m6161A(i27, (List) unsafe.getObject(obj, j2));
                    i24 += i2;
                    break;
                case 24:
                    i2 = C3796i9.m6119y(i27, (List) unsafe.getObject(obj, j2));
                    i24 += i2;
                    break;
                case 25:
                    i2 = C3796i9.m6124t(i27, (List) unsafe.getObject(obj, j2));
                    i24 += i2;
                    break;
                case 26:
                    i2 = C3796i9.m6148N(i27, (List) unsafe.getObject(obj, j2));
                    i24 += i2;
                    break;
                case 27:
                    i2 = C3796i9.m6153I(i27, (List) unsafe.getObject(obj, j2), m5527m(i23));
                    i24 += i2;
                    break;
                case 28:
                    i2 = C3796i9.m6122v(i27, (List) unsafe.getObject(obj, j2));
                    i24 += i2;
                    break;
                case 29:
                    i2 = C3796i9.m6147O(i27, (List) unsafe.getObject(obj, j2), false);
                    i24 += i2;
                    break;
                case 30:
                    i2 = C3796i9.m6121w(i27, (List) unsafe.getObject(obj, j2), false);
                    i24 += i2;
                    break;
                case 31:
                    i2 = C3796i9.m6119y(i27, (List) unsafe.getObject(obj, j2));
                    i24 += i2;
                    break;
                case 32:
                    i2 = C3796i9.m6161A(i27, (List) unsafe.getObject(obj, j2));
                    i24 += i2;
                    break;
                case C7298R.styleable.StyledPlayerView_unplayed_color /* 33 */:
                    i2 = C3796i9.m6152J(i27, (List) unsafe.getObject(obj, j2), false);
                    i24 += i2;
                    break;
                case C7298R.styleable.StyledPlayerView_use_artwork /* 34 */:
                    i2 = C3796i9.m6150L(i27, (List) unsafe.getObject(obj, j2), false);
                    i24 += i2;
                    break;
                case C7298R.styleable.StyledPlayerView_use_controller /* 35 */:
                    i18 = C3796i9.m6160B((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 36:
                    i18 = C3796i9.m6118z((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 37:
                    i18 = C3796i9.m6155G((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 38:
                    i18 = C3796i9.m6144R((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 39:
                    i18 = C3796i9.m6157E((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 40:
                    i18 = C3796i9.m6160B((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 41:
                    i18 = C3796i9.m6118z((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 42:
                    Class cls = C3796i9.f15716a;
                    i18 = ((List) unsafe.getObject(obj, j2)).size();
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 43:
                    i18 = C3796i9.m6146P((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                    i18 = C3796i9.m6120x((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 45:
                    i18 = C3796i9.m6118z((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 46:
                    i18 = C3796i9.m6160B((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 47:
                    i18 = C3796i9.m6151K((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 48:
                    i18 = C3796i9.m6149M((List) unsafe.getObject(obj, j2));
                    if (i18 <= 0) {
                        break;
                    } else {
                        i17 = AbstractC3704c7.m6312w(i27);
                        i16 = AbstractC3704c7.m6319a(i18);
                        i15 = i16 + i17 + i18;
                        i24 += i15;
                        break;
                    }
                case 49:
                    i2 = C3796i9.m6159C(i27, (List) unsafe.getObject(obj, j2), m5527m(i23));
                    i24 += i2;
                    break;
                case 50:
                    C3930r8.m5740a(i27, unsafe.getObject(obj, j2), m5526n(i23));
                    break;
                case 51:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        i3 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i3 + 8;
                        i24 += i2;
                        break;
                    }
                case 52:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        i4 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i4 + 4;
                        i24 += i2;
                        break;
                    }
                case 53:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        long k = m5529k(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i27 << 3);
                        i5 = AbstractC3704c7.m6318b(k);
                        i2 = i6 + i5;
                        i24 += i2;
                        break;
                    }
                case 54:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        long k2 = m5529k(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i27 << 3);
                        i5 = AbstractC3704c7.m6318b(k2);
                        i2 = i6 + i5;
                        i24 += i2;
                        break;
                    }
                case 55:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        int I = m5537I(obj, j2);
                        i7 = AbstractC3704c7.m6319a(i27 << 3);
                        i8 = AbstractC3704c7.m6315t(I);
                        i2 = i8 + i7;
                        i24 += i2;
                        break;
                    }
                case 56:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        i3 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i3 + 8;
                        i24 += i2;
                        break;
                    }
                case 57:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        i4 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i4 + 4;
                        i24 += i2;
                        break;
                    }
                case 58:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        i9 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i9 + 1;
                        i24 += i2;
                        break;
                    }
                case 59:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (!(object2 instanceof AbstractC4018x6)) {
                            i7 = AbstractC3704c7.m6319a(i27 << 3);
                            i8 = AbstractC3704c7.m6313v((String) object2);
                            i2 = i8 + i7;
                            i24 += i2;
                            break;
                        } else {
                            i20 = AbstractC3704c7.m6319a(i27 << 3);
                            i21 = ((AbstractC4018x6) object2).mo5563h();
                            i19 = AbstractC3704c7.m6319a(i21);
                            i15 = i19 + i21 + i20;
                            i24 += i15;
                            break;
                        }
                    }
                case 60:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        i2 = C3796i9.m6154H(i27, unsafe.getObject(obj, j2), m5527m(i23));
                        i24 += i2;
                        break;
                    }
                case 61:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        i20 = AbstractC3704c7.m6319a(i27 << 3);
                        i21 = ((AbstractC4018x6) unsafe.getObject(obj, j2)).mo5563h();
                        i19 = AbstractC3704c7.m6319a(i21);
                        i15 = i19 + i21 + i20;
                        i24 += i15;
                        break;
                    }
                case 62:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        int I2 = m5537I(obj, j2);
                        i7 = AbstractC3704c7.m6319a(i27 << 3);
                        i8 = AbstractC3704c7.m6319a(I2);
                        i2 = i8 + i7;
                        i24 += i2;
                        break;
                    }
                case 63:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        int I3 = m5537I(obj, j2);
                        i7 = AbstractC3704c7.m6319a(i27 << 3);
                        i8 = AbstractC3704c7.m6315t(I3);
                        i2 = i8 + i7;
                        i24 += i2;
                        break;
                    }
                case 64:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        i4 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i4 + 4;
                        i24 += i2;
                        break;
                    }
                case 65:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        i3 = AbstractC3704c7.m6319a(i27 << 3);
                        i2 = i3 + 8;
                        i24 += i2;
                        break;
                    }
                case IjkMediaMeta.FF_PROFILE_H264_BASELINE /* 66 */:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        int I4 = m5537I(obj, j2);
                        i7 = AbstractC3704c7.m6319a(i27 << 3);
                        i8 = AbstractC3704c7.m6319a((I4 >> 31) ^ (I4 + I4));
                        i2 = i8 + i7;
                        i24 += i2;
                        break;
                    }
                case 67:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        long k3 = m5529k(obj, j2);
                        i13 = AbstractC3704c7.m6319a(i27 << 3);
                        i14 = AbstractC3704c7.m6318b((k3 >> 63) ^ (k3 + k3));
                        i2 = i14 + i13;
                        i24 += i2;
                        break;
                    }
                case 68:
                    if (!m5516x(obj, i27, i23)) {
                        break;
                    } else {
                        i2 = AbstractC3704c7.m6316s(i27, (AbstractC4005w8) unsafe.getObject(obj, j2), m5527m(i23));
                        i24 += i2;
                        break;
                    }
            }
            i23 += 3;
            i22 = 1048575;
        }
        AbstractC3976u9 u9Var = this.f16162l;
        int a = u9Var.mo5601a(u9Var.mo5599c(obj)) + i24;
        if (!this.f16156f) {
            return a;
        }
        this.f16163m.mo6164a(obj);
        throw null;
    }

    /* renamed from: H */
    public final int m5538H(Object obj) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Unsafe unsafe = f16150p;
        int i16 = 0;
        for (int i17 = 0; i17 < this.f16151a.length; i17 += 3) {
            int j = m5530j(i17);
            int i18 = (j >>> 20) & NeuQuant.maxnetpos;
            int i19 = this.f16151a[i17];
            long j2 = j & 1048575;
            if (i18 >= EnumC3854m7.DOUBLE_LIST_PACKED.m5854c() && i18 <= EnumC3854m7.SINT64_LIST_PACKED.m5854c()) {
                int i20 = this.f16151a[i17 + 2];
            }
            switch (i18) {
                case 0:
                    if (m5518v(obj, i17)) {
                        i2 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 1:
                    if (m5518v(obj, i17)) {
                        i3 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i3 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    if (m5518v(obj, i17)) {
                        long h = C3737ea.m6261h(obj, j2);
                        i4 = AbstractC3704c7.m6319a(i19 << 3);
                        i5 = AbstractC3704c7.m6318b(h);
                        i = i5 + i4;
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    if (m5518v(obj, i17)) {
                        long h2 = C3737ea.m6261h(obj, j2);
                        i4 = AbstractC3704c7.m6319a(i19 << 3);
                        i5 = AbstractC3704c7.m6318b(h2);
                        i = i5 + i4;
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    if (m5518v(obj, i17)) {
                        int g = C3737ea.m6262g(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i19 << 3);
                        i7 = AbstractC3704c7.m6315t(g);
                        i = i7 + i6;
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    if (m5518v(obj, i17)) {
                        i2 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if (m5518v(obj, i17)) {
                        i3 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i3 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    if (m5518v(obj, i17)) {
                        i8 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i8 + 1;
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    if (m5518v(obj, i17)) {
                        Object j3 = C3737ea.m6259j(obj, j2);
                        if (!(j3 instanceof AbstractC4018x6)) {
                            i6 = AbstractC3704c7.m6319a(i19 << 3);
                            i7 = AbstractC3704c7.m6313v((String) j3);
                            i = i7 + i6;
                            break;
                        } else {
                            i11 = AbstractC3704c7.m6319a(i19 << 3);
                            i12 = ((AbstractC4018x6) j3).mo5563h();
                            i10 = AbstractC3704c7.m6319a(i12);
                            i9 = i10 + i12 + i11;
                            i16 += i9;
                        }
                    } else {
                        continue;
                    }
                case 9:
                    if (m5518v(obj, i17)) {
                        i = C3796i9.m6154H(i19, C3737ea.m6259j(obj, j2), m5527m(i17));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if (m5518v(obj, i17)) {
                        i11 = AbstractC3704c7.m6319a(i19 << 3);
                        i12 = ((AbstractC4018x6) C3737ea.m6259j(obj, j2)).mo5563h();
                        i10 = AbstractC3704c7.m6319a(i12);
                        i9 = i10 + i12 + i11;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 11:
                    if (m5518v(obj, i17)) {
                        int g2 = C3737ea.m6262g(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i19 << 3);
                        i7 = AbstractC3704c7.m6319a(g2);
                        i = i7 + i6;
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    if (m5518v(obj, i17)) {
                        int g3 = C3737ea.m6262g(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i19 << 3);
                        i7 = AbstractC3704c7.m6315t(g3);
                        i = i7 + i6;
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    if (m5518v(obj, i17)) {
                        i3 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i3 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if (m5518v(obj, i17)) {
                        i2 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    if (m5518v(obj, i17)) {
                        int g4 = C3737ea.m6262g(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i19 << 3);
                        i7 = AbstractC3704c7.m6319a((g4 >> 31) ^ (g4 + g4));
                        i = i7 + i6;
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (m5518v(obj, i17)) {
                        long h3 = C3737ea.m6261h(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i19 << 3);
                        i7 = AbstractC3704c7.m6318b((h3 >> 63) ^ (h3 + h3));
                        i = i7 + i6;
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    if (m5518v(obj, i17)) {
                        i = AbstractC3704c7.m6316s(i19, (AbstractC4005w8) C3737ea.m6259j(obj, j2), m5527m(i17));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    i = C3796i9.m6161A(i19, (List) C3737ea.m6259j(obj, j2));
                    break;
                case 19:
                    i = C3796i9.m6119y(i19, (List) C3737ea.m6259j(obj, j2));
                    break;
                case 20:
                    i = C3796i9.m6156F(i19, (List) C3737ea.m6259j(obj, j2));
                    break;
                case 21:
                    i = C3796i9.m6145Q(i19, (List) C3737ea.m6259j(obj, j2), false);
                    break;
                case 22:
                    i = C3796i9.m6158D(i19, (List) C3737ea.m6259j(obj, j2), false);
                    break;
                case 23:
                    i = C3796i9.m6161A(i19, (List) C3737ea.m6259j(obj, j2));
                    break;
                case 24:
                    i = C3796i9.m6119y(i19, (List) C3737ea.m6259j(obj, j2));
                    break;
                case 25:
                    i = C3796i9.m6124t(i19, (List) C3737ea.m6259j(obj, j2));
                    break;
                case 26:
                    i = C3796i9.m6148N(i19, (List) C3737ea.m6259j(obj, j2));
                    break;
                case 27:
                    i = C3796i9.m6153I(i19, (List) C3737ea.m6259j(obj, j2), m5527m(i17));
                    break;
                case 28:
                    i = C3796i9.m6122v(i19, (List) C3737ea.m6259j(obj, j2));
                    break;
                case 29:
                    i = C3796i9.m6147O(i19, (List) C3737ea.m6259j(obj, j2), false);
                    break;
                case 30:
                    i = C3796i9.m6121w(i19, (List) C3737ea.m6259j(obj, j2), false);
                    break;
                case 31:
                    i = C3796i9.m6119y(i19, (List) C3737ea.m6259j(obj, j2));
                    break;
                case 32:
                    i = C3796i9.m6161A(i19, (List) C3737ea.m6259j(obj, j2));
                    break;
                case C7298R.styleable.StyledPlayerView_unplayed_color /* 33 */:
                    i = C3796i9.m6152J(i19, (List) C3737ea.m6259j(obj, j2), false);
                    break;
                case C7298R.styleable.StyledPlayerView_use_artwork /* 34 */:
                    i = C3796i9.m6150L(i19, (List) C3737ea.m6259j(obj, j2), false);
                    break;
                case C7298R.styleable.StyledPlayerView_use_controller /* 35 */:
                    i15 = C3796i9.m6160B((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 36:
                    i15 = C3796i9.m6118z((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 37:
                    i15 = C3796i9.m6155G((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 38:
                    i15 = C3796i9.m6144R((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 39:
                    i15 = C3796i9.m6157E((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 40:
                    i15 = C3796i9.m6160B((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 41:
                    i15 = C3796i9.m6118z((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 42:
                    Class cls = C3796i9.f15716a;
                    i15 = ((List) unsafe.getObject(obj, j2)).size();
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 43:
                    i15 = C3796i9.m6146P((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                    i15 = C3796i9.m6120x((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 45:
                    i15 = C3796i9.m6118z((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 46:
                    i15 = C3796i9.m6160B((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 47:
                    i15 = C3796i9.m6151K((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 48:
                    i15 = C3796i9.m6149M((List) unsafe.getObject(obj, j2));
                    if (i15 > 0) {
                        i14 = AbstractC3704c7.m6312w(i19);
                        i13 = AbstractC3704c7.m6319a(i15);
                        i9 = i13 + i14 + i15;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 49:
                    i = C3796i9.m6159C(i19, (List) C3737ea.m6259j(obj, j2), m5527m(i17));
                    break;
                case 50:
                    C3930r8.m5740a(i19, C3737ea.m6259j(obj, j2), m5526n(i17));
                    continue;
                case 51:
                    if (m5516x(obj, i19, i17)) {
                        i2 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 52:
                    if (m5516x(obj, i19, i17)) {
                        i3 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i3 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 53:
                    if (m5516x(obj, i19, i17)) {
                        long k = m5529k(obj, j2);
                        i4 = AbstractC3704c7.m6319a(i19 << 3);
                        i5 = AbstractC3704c7.m6318b(k);
                        i = i5 + i4;
                        break;
                    } else {
                        continue;
                    }
                case 54:
                    if (m5516x(obj, i19, i17)) {
                        long k2 = m5529k(obj, j2);
                        i4 = AbstractC3704c7.m6319a(i19 << 3);
                        i5 = AbstractC3704c7.m6318b(k2);
                        i = i5 + i4;
                        break;
                    } else {
                        continue;
                    }
                case 55:
                    if (m5516x(obj, i19, i17)) {
                        int I = m5537I(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i19 << 3);
                        i7 = AbstractC3704c7.m6315t(I);
                        i = i7 + i6;
                        break;
                    } else {
                        continue;
                    }
                case 56:
                    if (m5516x(obj, i19, i17)) {
                        i2 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case 57:
                    if (m5516x(obj, i19, i17)) {
                        i3 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i3 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 58:
                    if (m5516x(obj, i19, i17)) {
                        i8 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i8 + 1;
                        break;
                    } else {
                        continue;
                    }
                case 59:
                    if (m5516x(obj, i19, i17)) {
                        Object j4 = C3737ea.m6259j(obj, j2);
                        if (!(j4 instanceof AbstractC4018x6)) {
                            i6 = AbstractC3704c7.m6319a(i19 << 3);
                            i7 = AbstractC3704c7.m6313v((String) j4);
                            i = i7 + i6;
                            break;
                        } else {
                            i11 = AbstractC3704c7.m6319a(i19 << 3);
                            i12 = ((AbstractC4018x6) j4).mo5563h();
                            i10 = AbstractC3704c7.m6319a(i12);
                            i9 = i10 + i12 + i11;
                            i16 += i9;
                        }
                    } else {
                        continue;
                    }
                case 60:
                    if (m5516x(obj, i19, i17)) {
                        i = C3796i9.m6154H(i19, C3737ea.m6259j(obj, j2), m5527m(i17));
                        break;
                    } else {
                        continue;
                    }
                case 61:
                    if (m5516x(obj, i19, i17)) {
                        i11 = AbstractC3704c7.m6319a(i19 << 3);
                        i12 = ((AbstractC4018x6) C3737ea.m6259j(obj, j2)).mo5563h();
                        i10 = AbstractC3704c7.m6319a(i12);
                        i9 = i10 + i12 + i11;
                        i16 += i9;
                    } else {
                        continue;
                    }
                case 62:
                    if (m5516x(obj, i19, i17)) {
                        int I2 = m5537I(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i19 << 3);
                        i7 = AbstractC3704c7.m6319a(I2);
                        i = i7 + i6;
                        break;
                    } else {
                        continue;
                    }
                case 63:
                    if (m5516x(obj, i19, i17)) {
                        int I3 = m5537I(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i19 << 3);
                        i7 = AbstractC3704c7.m6315t(I3);
                        i = i7 + i6;
                        break;
                    } else {
                        continue;
                    }
                case 64:
                    if (m5516x(obj, i19, i17)) {
                        i3 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i3 + 4;
                        break;
                    } else {
                        continue;
                    }
                case 65:
                    if (m5516x(obj, i19, i17)) {
                        i2 = AbstractC3704c7.m6319a(i19 << 3);
                        i = i2 + 8;
                        break;
                    } else {
                        continue;
                    }
                case IjkMediaMeta.FF_PROFILE_H264_BASELINE /* 66 */:
                    if (m5516x(obj, i19, i17)) {
                        int I4 = m5537I(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i19 << 3);
                        i7 = AbstractC3704c7.m6319a((I4 >> 31) ^ (I4 + I4));
                        i = i7 + i6;
                        break;
                    } else {
                        continue;
                    }
                case 67:
                    if (m5516x(obj, i19, i17)) {
                        long k3 = m5529k(obj, j2);
                        i6 = AbstractC3704c7.m6319a(i19 << 3);
                        i7 = AbstractC3704c7.m6318b((k3 >> 63) ^ (k3 + k3));
                        i = i7 + i6;
                        break;
                    } else {
                        continue;
                    }
                case 68:
                    if (m5516x(obj, i19, i17)) {
                        i = AbstractC3704c7.m6316s(i19, (AbstractC4005w8) C3737ea.m6259j(obj, j2), m5527m(i17));
                        break;
                    } else {
                        continue;
                    }
                default:
            }
            i16 += i;
        }
        AbstractC3976u9 u9Var = this.f16162l;
        return u9Var.mo5601a(u9Var.mo5599c(obj)) + i16;
    }

    /* renamed from: J */
    public final int m5536J(Object obj, byte[] bArr, int i, int i2, int i3, long j) {
        Unsafe unsafe = f16150p;
        Object n = m5526n(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((C3915q8) object).m5785b()) {
            C3915q8 q8Var = C3915q8.f16031a;
            C3915q8 q8Var2 = q8Var.isEmpty() ? new C3915q8() : new C3915q8(q8Var);
            C3930r8.m5739b(q8Var2, object);
            unsafe.putObject(obj, j, q8Var2);
        }
        C3900p8 p8Var = (C3900p8) n;
        throw null;
    }

    /* renamed from: K */
    public final int m5535K(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, C3883o6 o6Var) {
        Unsafe unsafe = f16150p;
        long j2 = this.f16151a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(C5817h0.m2431o1(bArr, i))));
                    unsafe.putInt(obj, j2, i4);
                    return i + 8;
                }
                break;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(C5817h0.m2516F0(bArr, i))));
                    unsafe.putInt(obj, j2, i4);
                    return i + 4;
                }
                break;
            case 53:
            case 54:
                if (i5 == 0) {
                    int n1 = C5817h0.m2434n1(bArr, i, o6Var);
                    unsafe.putObject(obj, j, Long.valueOf(o6Var.f15980b));
                    unsafe.putInt(obj, j2, i4);
                    return n1;
                }
                break;
            case 55:
            case 62:
                if (i5 == 0) {
                    int h1 = C5817h0.m2452h1(bArr, i, o6Var);
                    unsafe.putObject(obj, j, Integer.valueOf(o6Var.f15979a));
                    unsafe.putInt(obj, j2, i4);
                    return h1;
                }
                break;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(obj, j, Long.valueOf(C5817h0.m2431o1(bArr, i)));
                    unsafe.putInt(obj, j2, i4);
                    return i + 8;
                }
                break;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(obj, j, Integer.valueOf(C5817h0.m2516F0(bArr, i)));
                    unsafe.putInt(obj, j2, i4);
                    return i + 4;
                }
                break;
            case 58:
                if (i5 == 0) {
                    int n12 = C5817h0.m2434n1(bArr, i, o6Var);
                    unsafe.putObject(obj, j, Boolean.valueOf(o6Var.f15980b != 0));
                    unsafe.putInt(obj, j2, i4);
                    return n12;
                }
                break;
            case 59:
                if (i5 == 2) {
                    int h12 = C5817h0.m2452h1(bArr, i, o6Var);
                    int i9 = o6Var.f15979a;
                    if (i9 == 0) {
                        unsafe.putObject(obj, j, "");
                    } else if ((i6 & 536870912) == 0 || C3812ja.m6096d(bArr, h12, h12 + i9)) {
                        unsafe.putObject(obj, j, new String(bArr, h12, i9, C3675a8.f15512a));
                        h12 += i9;
                    } else {
                        throw C3705c8.m6311a();
                    }
                    unsafe.putInt(obj, j2, i4);
                    return h12;
                }
                break;
            case 60:
                if (i5 == 2) {
                    int S0 = C5817h0.m2490S0(m5527m(i8), bArr, i, i2, o6Var);
                    Object object = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j, o6Var.f15981c);
                    } else {
                        unsafe.putObject(obj, j, C3675a8.m6399c(object, o6Var.f15981c));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return S0;
                }
                break;
            case 61:
                if (i5 == 2) {
                    int s0 = C5817h0.m2423s0(bArr, i, o6Var);
                    unsafe.putObject(obj, j, o6Var.f15981c);
                    unsafe.putInt(obj, j2, i4);
                    return s0;
                }
                break;
            case 63:
                if (i5 == 0) {
                    int h13 = C5817h0.m2452h1(bArr, i, o6Var);
                    int i10 = o6Var.f15979a;
                    AbstractC4004w7 l = m5528l(i8);
                    if (l == null || l.mo5583a(i10)) {
                        unsafe.putObject(obj, j, Integer.valueOf(i10));
                        unsafe.putInt(obj, j2, i4);
                    } else {
                        m5544B(obj).m5613c(i3, Long.valueOf(i10));
                    }
                    return h13;
                }
                break;
            case IjkMediaMeta.FF_PROFILE_H264_BASELINE /* 66 */:
                if (i5 == 0) {
                    int h14 = C5817h0.m2452h1(bArr, i, o6Var);
                    unsafe.putObject(obj, j, Integer.valueOf(C4032y6.m5547a(o6Var.f15979a)));
                    unsafe.putInt(obj, j2, i4);
                    return h14;
                }
                break;
            case 67:
                if (i5 == 0) {
                    int n13 = C5817h0.m2434n1(bArr, i, o6Var);
                    unsafe.putObject(obj, j, Long.valueOf(C4032y6.m5546b(o6Var.f15980b)));
                    unsafe.putInt(obj, j2, i4);
                    return n13;
                }
                break;
            case 68:
                if (i5 == 3) {
                    int P0 = C5817h0.m2496P0(m5527m(i8), bArr, i, i2, (i3 & (-8)) | 4, o6Var);
                    Object object2 = unsafe.getInt(obj, j2) == i4 ? unsafe.getObject(obj, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(obj, j, o6Var.f15981c);
                    } else {
                        unsafe.putObject(obj, j, C3675a8.m6399c(object2, o6Var.f15981c));
                    }
                    unsafe.putInt(obj, j2, i4);
                    return P0;
                }
                break;
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x02f9, code lost:
        if (r0 != r3) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x02fc, code lost:
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0349, code lost:
        if (r0 != r14) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x034b, code lost:
        r5 = r15;
        r6 = r21;
        r2 = r22;
     */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m5534L(java.lang.Object r31, byte[] r32, int r33, int r34, tencent.p465o7.C3883o6 r35) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.C4034y8.m5534L(java.lang.Object, byte[], int, int, tencent.o7.o6):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01bf  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x0239 -> B:118:0x023a). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:137:0x0287 -> B:138:0x0288). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x01bc -> B:87:0x01bd). Please submit an issue!!! */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m5533M(java.lang.Object r18, byte[] r19, int r20, int r21, int r22, int r23, int r24, int r25, long r26, int r28, long r29, tencent.p465o7.C3883o6 r31) {
        /*
            Method dump skipped, instructions count: 1286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.C4034y8.m5533M(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, tencent.o7.o6):int");
    }

    /* renamed from: N */
    public final int m5532N(int i) {
        return this.f16151a[i + 2];
    }

    /* renamed from: O */
    public final int m5531O(int i, int i2) {
        int length = (this.f16151a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.f16151a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: a */
    public final Object mo5460a() {
        return ((AbstractC3974u7) this.f16155e).mo5488r(4, null, null);
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: b */
    public final void mo5459b(Object obj) {
        int i;
        int i2 = this.f16159i;
        while (true) {
            i = this.f16160j;
            if (i2 >= i) {
                break;
            }
            long j = m5530j(this.f16158h[i2]) & 1048575;
            Object j2 = C3737ea.m6259j(obj, j);
            if (j2 != null) {
                ((C3915q8) j2).m5786a();
                C3737ea.f15636d.m6282p(obj, j, j2);
            }
            i2++;
        }
        int length = this.f16158h.length;
        while (i < length) {
            this.f16161k.mo6101a(obj, this.f16158h[i]);
            i++;
        }
        this.f16162l.mo5595g(obj);
        if (this.f16156f) {
            this.f16163m.mo6163b(obj);
        }
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: c */
    public final int mo5458c(Object obj) {
        return this.f16157g ? m5538H(obj) : m5539G(obj);
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: d */
    public final void mo5457d(Object obj, Object obj2) {
        Objects.requireNonNull(obj2);
        for (int i = 0; i < this.f16151a.length; i += 3) {
            int j = m5530j(i);
            long j2 = 1048575 & j;
            int i2 = this.f16151a[i];
            switch ((j >>> 20) & NeuQuant.maxnetpos) {
                case 0:
                    if (m5518v(obj2, i)) {
                        C3737ea.m6256m(obj, j2, C3737ea.m6264e(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (m5518v(obj2, i)) {
                        C3737ea.f15636d.mo6292f(obj, j2, C3737ea.m6263f(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (m5518v(obj2, i)) {
                        C3737ea.m6255n(obj, j2, C3737ea.m6261h(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (m5518v(obj2, i)) {
                        C3737ea.m6255n(obj, j2, C3737ea.m6261h(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (m5518v(obj2, i)) {
                        C3737ea.f15636d.m6284n(obj, j2, C3737ea.m6262g(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (m5518v(obj2, i)) {
                        C3737ea.m6255n(obj, j2, C3737ea.m6261h(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (m5518v(obj2, i)) {
                        C3737ea.f15636d.m6284n(obj, j2, C3737ea.m6262g(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (m5518v(obj2, i)) {
                        C3737ea.f15636d.mo6295c(obj, j2, C3737ea.m6251r(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (m5518v(obj2, i)) {
                        C3737ea.f15636d.m6282p(obj, j2, C3737ea.m6259j(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    m5524p(obj, obj2, i);
                    break;
                case 10:
                    if (m5518v(obj2, i)) {
                        C3737ea.f15636d.m6282p(obj, j2, C3737ea.m6259j(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (m5518v(obj2, i)) {
                        C3737ea.f15636d.m6284n(obj, j2, C3737ea.m6262g(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (m5518v(obj2, i)) {
                        C3737ea.f15636d.m6284n(obj, j2, C3737ea.m6262g(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (m5518v(obj2, i)) {
                        C3737ea.f15636d.m6284n(obj, j2, C3737ea.m6262g(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (m5518v(obj2, i)) {
                        C3737ea.m6255n(obj, j2, C3737ea.m6261h(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (m5518v(obj2, i)) {
                        C3737ea.f15636d.m6284n(obj, j2, C3737ea.m6262g(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (m5518v(obj2, i)) {
                        C3737ea.m6255n(obj, j2, C3737ea.m6261h(obj2, j2));
                        m5522r(obj, i);
                        break;
                    } else {
                        break;
                    }
                case 17:
                    m5524p(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case C7298R.styleable.StyledPlayerView_unplayed_color /* 33 */:
                case C7298R.styleable.StyledPlayerView_use_artwork /* 34 */:
                case C7298R.styleable.StyledPlayerView_use_controller /* 35 */:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f16161k.mo6100b(obj, obj2, j2);
                    break;
                case 50:
                    Class cls = C3796i9.f15716a;
                    C3737ea.f15636d.m6282p(obj, j2, C3930r8.m5739b(C3737ea.m6259j(obj, j2), C3737ea.m6259j(obj2, j2)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (m5516x(obj2, i2, i)) {
                        C3737ea.f15636d.m6282p(obj, j2, C3737ea.m6259j(obj2, j2));
                        m5521s(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    m5523q(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case IjkMediaMeta.FF_PROFILE_H264_BASELINE /* 66 */:
                case 67:
                    if (m5516x(obj2, i2, i)) {
                        C3737ea.f15636d.m6282p(obj, j2, C3737ea.m6259j(obj2, j2));
                        m5521s(obj, i2, i);
                        break;
                    } else {
                        break;
                    }
                case 68:
                    m5523q(obj, obj2, i);
                    break;
            }
        }
        AbstractC3976u9 u9Var = this.f16162l;
        Class cls2 = C3796i9.f15716a;
        u9Var.mo5594h(obj, u9Var.mo5598d(u9Var.mo5599c(obj), u9Var.mo5599c(obj2)));
        if (this.f16156f) {
            this.f16163m.mo6164a(obj2);
            throw null;
        }
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: e */
    public final void mo5456e(Object obj, byte[] bArr, int i, int i2, C3883o6 o6Var) {
        if (this.f16157g) {
            m5534L(obj, bArr, i, i2, o6Var);
        } else {
            m5545A(obj, bArr, i, i2, 0, o6Var);
        }
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: f */
    public final void mo5455f(Object obj, AbstractC3857ma maVar) {
        if (!this.f16157g) {
            m5520t(obj, maVar);
        } else if (!this.f16156f) {
            int length = this.f16151a.length;
            for (int i = 0; i < length; i += 3) {
                int j = m5530j(i);
                int i2 = this.f16151a[i];
                switch ((j >>> 20) & NeuQuant.maxnetpos) {
                    case 0:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).m6303c(i2, C3737ea.m6264e(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).m6302d(i2, C3737ea.m6263f(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).f15602a.mo5468p(i2, C3737ea.m6261h(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).f15602a.mo5468p(i2, C3737ea.m6261h(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).f15602a.mo5474j(i2, C3737ea.m6262g(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).f15602a.mo5476h(i2, C3737ea.m6261h(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).f15602a.mo5478f(i2, C3737ea.m6262g(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).f15602a.mo5480d(i2, C3737ea.m6251r(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (m5518v(obj, i)) {
                            m5514z(i2, C3737ea.m6259j(obj, j & 1048575), maVar);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).m6300f(i2, C3737ea.m6259j(obj, j & 1048575), m5527m(i));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).f15602a.mo5479e(i2, (AbstractC4018x6) C3737ea.m6259j(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).f15602a.mo5470n(i2, C3737ea.m6262g(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).f15602a.mo5474j(i2, C3737ea.m6262g(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).f15602a.mo5478f(i2, C3737ea.m6262g(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).f15602a.mo5476h(i2, C3737ea.m6261h(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).m6305a(i2, C3737ea.m6262g(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).m6304b(i2, C3737ea.m6261h(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (m5518v(obj, i)) {
                            ((C3719d7) maVar).m6301e(i2, C3737ea.m6259j(obj, j & 1048575), m5527m(i));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        C3796i9.m6141c(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case 19:
                        C3796i9.m6137g(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case 20:
                        C3796i9.m6134j(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case 21:
                        C3796i9.m6126r(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case 22:
                        C3796i9.m6135i(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case 23:
                        C3796i9.m6138f(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case 24:
                        C3796i9.m6139e(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case 25:
                        C3796i9.m6143a(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case 26:
                        C3796i9.m6128p(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar);
                        break;
                    case 27:
                        C3796i9.m6133k(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, m5527m(i));
                        break;
                    case 28:
                        C3796i9.m6142b(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar);
                        break;
                    case 29:
                        C3796i9.m6127q(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case 30:
                        C3796i9.m6140d(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case 31:
                        C3796i9.m6132l(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case 32:
                        C3796i9.m6131m(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case C7298R.styleable.StyledPlayerView_unplayed_color /* 33 */:
                        C3796i9.m6130n(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case C7298R.styleable.StyledPlayerView_use_artwork /* 34 */:
                        C3796i9.m6129o(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, false);
                        break;
                    case C7298R.styleable.StyledPlayerView_use_controller /* 35 */:
                        C3796i9.m6141c(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 36:
                        C3796i9.m6137g(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 37:
                        C3796i9.m6134j(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 38:
                        C3796i9.m6126r(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 39:
                        C3796i9.m6135i(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 40:
                        C3796i9.m6138f(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 41:
                        C3796i9.m6139e(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 42:
                        C3796i9.m6143a(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 43:
                        C3796i9.m6127q(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                        C3796i9.m6140d(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 45:
                        C3796i9.m6132l(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 46:
                        C3796i9.m6131m(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 47:
                        C3796i9.m6130n(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 48:
                        C3796i9.m6129o(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, true);
                        break;
                    case 49:
                        C3796i9.m6136h(i2, (List) C3737ea.m6259j(obj, j & 1048575), maVar, m5527m(i));
                        break;
                    case 50:
                        if (C3737ea.m6259j(obj, j & 1048575) == null) {
                            break;
                        } else {
                            C3900p8 p8Var = (C3900p8) m5526n(i);
                            throw null;
                        }
                    case 51:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).m6303c(i2, m5541E(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).m6302d(i2, m5540F(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).f15602a.mo5468p(i2, m5529k(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).f15602a.mo5468p(i2, m5529k(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).f15602a.mo5474j(i2, m5537I(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).f15602a.mo5476h(i2, m5529k(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).f15602a.mo5478f(i2, m5537I(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).f15602a.mo5480d(i2, m5515y(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (m5516x(obj, i2, i)) {
                            m5514z(i2, C3737ea.m6259j(obj, j & 1048575), maVar);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).m6300f(i2, C3737ea.m6259j(obj, j & 1048575), m5527m(i));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).f15602a.mo5479e(i2, (AbstractC4018x6) C3737ea.m6259j(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).f15602a.mo5470n(i2, m5537I(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).f15602a.mo5474j(i2, m5537I(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).f15602a.mo5478f(i2, m5537I(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).f15602a.mo5476h(i2, m5529k(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case IjkMediaMeta.FF_PROFILE_H264_BASELINE /* 66 */:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).m6305a(i2, m5537I(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).m6304b(i2, m5529k(obj, j & 1048575));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (m5516x(obj, i2, i)) {
                            ((C3719d7) maVar).m6301e(i2, C3737ea.m6259j(obj, j & 1048575), m5527m(i));
                            break;
                        } else {
                            break;
                        }
                }
            }
            AbstractC3976u9 u9Var = this.f16162l;
            u9Var.mo5593i(u9Var.mo5599c(obj), maVar);
        } else {
            this.f16163m.mo6164a(obj);
            throw null;
        }
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: g */
    public final boolean mo5454g(Object obj, Object obj2) {
        boolean z;
        int length = this.f16151a.length;
        for (int i = 0; i < length; i += 3) {
            int j = m5530j(i);
            long j2 = j & 1048575;
            switch ((j >>> 20) & NeuQuant.maxnetpos) {
                case 0:
                    if (m5519u(obj, obj2, i) && Double.doubleToLongBits(C3737ea.m6264e(obj, j2)) == Double.doubleToLongBits(C3737ea.m6264e(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 1:
                    if (m5519u(obj, obj2, i) && Float.floatToIntBits(C3737ea.m6263f(obj, j2)) == Float.floatToIntBits(C3737ea.m6263f(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 2:
                    if (m5519u(obj, obj2, i) && C3737ea.m6261h(obj, j2) == C3737ea.m6261h(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 3:
                    if (m5519u(obj, obj2, i) && C3737ea.m6261h(obj, j2) == C3737ea.m6261h(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 4:
                    if (m5519u(obj, obj2, i) && C3737ea.m6262g(obj, j2) == C3737ea.m6262g(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 5:
                    if (m5519u(obj, obj2, i) && C3737ea.m6261h(obj, j2) == C3737ea.m6261h(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 6:
                    if (m5519u(obj, obj2, i) && C3737ea.m6262g(obj, j2) == C3737ea.m6262g(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 7:
                    if (m5519u(obj, obj2, i) && C3737ea.m6251r(obj, j2) == C3737ea.m6251r(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 8:
                    if (m5519u(obj, obj2, i) && C3796i9.m6125s(C3737ea.m6259j(obj, j2), C3737ea.m6259j(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 9:
                    if (m5519u(obj, obj2, i) && C3796i9.m6125s(C3737ea.m6259j(obj, j2), C3737ea.m6259j(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 10:
                    if (m5519u(obj, obj2, i) && C3796i9.m6125s(C3737ea.m6259j(obj, j2), C3737ea.m6259j(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 11:
                    if (m5519u(obj, obj2, i) && C3737ea.m6262g(obj, j2) == C3737ea.m6262g(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 12:
                    if (m5519u(obj, obj2, i) && C3737ea.m6262g(obj, j2) == C3737ea.m6262g(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 13:
                    if (m5519u(obj, obj2, i) && C3737ea.m6262g(obj, j2) == C3737ea.m6262g(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 14:
                    if (m5519u(obj, obj2, i) && C3737ea.m6261h(obj, j2) == C3737ea.m6261h(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 15:
                    if (m5519u(obj, obj2, i) && C3737ea.m6262g(obj, j2) == C3737ea.m6262g(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 16:
                    if (m5519u(obj, obj2, i) && C3737ea.m6261h(obj, j2) == C3737ea.m6261h(obj2, j2)) {
                        continue;
                    }
                    return false;
                case 17:
                    if (m5519u(obj, obj2, i) && C3796i9.m6125s(C3737ea.m6259j(obj, j2), C3737ea.m6259j(obj2, j2))) {
                        continue;
                    }
                    return false;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case C7298R.styleable.StyledPlayerView_unplayed_color /* 33 */:
                case C7298R.styleable.StyledPlayerView_use_artwork /* 34 */:
                case C7298R.styleable.StyledPlayerView_use_controller /* 35 */:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    z = C3796i9.m6125s(C3737ea.m6259j(obj, j2), C3737ea.m6259j(obj2, j2));
                    break;
                case 50:
                    z = C3796i9.m6125s(C3737ea.m6259j(obj, j2), C3737ea.m6259j(obj2, j2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case IjkMediaMeta.FF_PROFILE_H264_BASELINE /* 66 */:
                case 67:
                case 68:
                    long N = m5532N(i) & 1048575;
                    if (C3737ea.m6262g(obj, N) == C3737ea.m6262g(obj2, N) && C3796i9.m6125s(C3737ea.m6259j(obj, j2), C3737ea.m6259j(obj2, j2))) {
                        continue;
                    }
                    return false;
                default:
            }
            if (!z) {
                return false;
            }
        }
        if (!this.f16162l.mo5599c(obj).equals(this.f16162l.mo5599c(obj2))) {
            return false;
        }
        if (!this.f16156f) {
            return true;
        }
        this.f16163m.mo6164a(obj);
        this.f16163m.mo6164a(obj2);
        throw null;
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: h */
    public final boolean mo5453h(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.f16159i) {
            int i6 = this.f16158h[i4];
            int i7 = this.f16151a[i6];
            int j = m5530j(i6);
            int i8 = this.f16151a[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i3 = f16150p.getInt(obj, i9);
                }
                i = i3;
                i2 = i9;
            } else {
                i2 = i5;
                i = i3;
            }
            if (!((268435456 & j) == 0 || m5517w(obj, i6, i2, i, i10))) {
                return false;
            }
            int i11 = (j >>> 20) & NeuQuant.maxnetpos;
            if (i11 != 9 && i11 != 17) {
                if (i11 != 27) {
                    if (i11 == 60 || i11 == 68) {
                        if (m5516x(obj, i7, i6) && !m5527m(i6).mo5453h(C3737ea.m6259j(obj, j & 1048575))) {
                            return false;
                        }
                    } else if (i11 != 49) {
                        if (i11 == 50 && !((C3915q8) C3737ea.m6259j(obj, j & 1048575)).isEmpty()) {
                            C3900p8 p8Var = (C3900p8) m5526n(i6);
                            throw null;
                        }
                    }
                }
                List list = (List) C3737ea.m6259j(obj, j & 1048575);
                if (!list.isEmpty()) {
                    AbstractC3766g9 m = m5527m(i6);
                    for (int i12 = 0; i12 < list.size(); i12++) {
                        if (!m.mo5453h(list.get(i12))) {
                            return false;
                        }
                    }
                    continue;
                } else {
                    continue;
                }
            } else if (m5517w(obj, i6, i2, i, i10) && !m5527m(i6).mo5453h(C3737ea.m6259j(obj, j & 1048575))) {
                return false;
            }
            i4++;
            i5 = i2;
            i3 = i;
        }
        if (!this.f16156f) {
            return true;
        }
        this.f16163m.mo6164a(obj);
        throw null;
    }

    @Override // tencent.p465o7.AbstractC3766g9
    /* renamed from: i */
    public final int mo5452i(Object obj) {
        int i;
        int i2;
        int length = this.f16151a.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int j = m5530j(i4);
            int i5 = this.f16151a[i4];
            long j2 = 1048575 & j;
            int i6 = 37;
            switch ((j >>> 20) & NeuQuant.maxnetpos) {
                case 0:
                    i2 = i3 * 53;
                    i = C3675a8.m6400b(Double.doubleToLongBits(C3737ea.m6264e(obj, j2)));
                    i3 = i + i2;
                    break;
                case 1:
                    i2 = i3 * 53;
                    i = Float.floatToIntBits(C3737ea.m6263f(obj, j2));
                    i3 = i + i2;
                    break;
                case 2:
                    i2 = i3 * 53;
                    i = C3675a8.m6400b(C3737ea.m6261h(obj, j2));
                    i3 = i + i2;
                    break;
                case 3:
                    i2 = i3 * 53;
                    i = C3675a8.m6400b(C3737ea.m6261h(obj, j2));
                    i3 = i + i2;
                    break;
                case 4:
                    i2 = i3 * 53;
                    i = C3737ea.m6262g(obj, j2);
                    i3 = i + i2;
                    break;
                case 5:
                    i2 = i3 * 53;
                    i = C3675a8.m6400b(C3737ea.m6261h(obj, j2));
                    i3 = i + i2;
                    break;
                case 6:
                    i2 = i3 * 53;
                    i = C3737ea.m6262g(obj, j2);
                    i3 = i + i2;
                    break;
                case 7:
                    i2 = i3 * 53;
                    i = C3675a8.m6401a(C3737ea.m6251r(obj, j2));
                    i3 = i + i2;
                    break;
                case 8:
                    i2 = i3 * 53;
                    i = ((String) C3737ea.m6259j(obj, j2)).hashCode();
                    i3 = i + i2;
                    break;
                case 9:
                    Object j3 = C3737ea.m6259j(obj, j2);
                    if (j3 != null) {
                        i6 = j3.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 10:
                    i2 = i3 * 53;
                    i = C3737ea.m6259j(obj, j2).hashCode();
                    i3 = i + i2;
                    break;
                case 11:
                    i2 = i3 * 53;
                    i = C3737ea.m6262g(obj, j2);
                    i3 = i + i2;
                    break;
                case 12:
                    i2 = i3 * 53;
                    i = C3737ea.m6262g(obj, j2);
                    i3 = i + i2;
                    break;
                case 13:
                    i2 = i3 * 53;
                    i = C3737ea.m6262g(obj, j2);
                    i3 = i + i2;
                    break;
                case 14:
                    i2 = i3 * 53;
                    i = C3675a8.m6400b(C3737ea.m6261h(obj, j2));
                    i3 = i + i2;
                    break;
                case 15:
                    i2 = i3 * 53;
                    i = C3737ea.m6262g(obj, j2);
                    i3 = i + i2;
                    break;
                case 16:
                    i2 = i3 * 53;
                    i = C3675a8.m6400b(C3737ea.m6261h(obj, j2));
                    i3 = i + i2;
                    break;
                case 17:
                    Object j4 = C3737ea.m6259j(obj, j2);
                    if (j4 != null) {
                        i6 = j4.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case C7298R.styleable.StyledPlayerView_unplayed_color /* 33 */:
                case C7298R.styleable.StyledPlayerView_use_artwork /* 34 */:
                case C7298R.styleable.StyledPlayerView_use_controller /* 35 */:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i3 * 53;
                    i = C3737ea.m6259j(obj, j2).hashCode();
                    i3 = i + i2;
                    break;
                case 50:
                    i2 = i3 * 53;
                    i = C3737ea.m6259j(obj, j2).hashCode();
                    i3 = i + i2;
                    break;
                case 51:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = C3675a8.m6400b(Double.doubleToLongBits(m5541E(obj, j2)));
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = Float.floatToIntBits(m5540F(obj, j2));
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = C3675a8.m6400b(m5529k(obj, j2));
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = C3675a8.m6400b(m5529k(obj, j2));
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = m5537I(obj, j2);
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = C3675a8.m6400b(m5529k(obj, j2));
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = m5537I(obj, j2);
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = C3675a8.m6401a(m5515y(obj, j2));
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = ((String) C3737ea.m6259j(obj, j2)).hashCode();
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = C3737ea.m6259j(obj, j2).hashCode();
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = C3737ea.m6259j(obj, j2).hashCode();
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = m5537I(obj, j2);
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = m5537I(obj, j2);
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = m5537I(obj, j2);
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = C3675a8.m6400b(m5529k(obj, j2));
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case IjkMediaMeta.FF_PROFILE_H264_BASELINE /* 66 */:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = m5537I(obj, j2);
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = C3675a8.m6400b(m5529k(obj, j2));
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m5516x(obj, i5, i4)) {
                        i2 = i3 * 53;
                        i = C3737ea.m6259j(obj, j2).hashCode();
                        i3 = i + i2;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = this.f16162l.mo5599c(obj).hashCode() + (i3 * 53);
        if (!this.f16156f) {
            return hashCode;
        }
        this.f16163m.mo6164a(obj);
        throw null;
    }

    /* renamed from: j */
    public final int m5530j(int i) {
        return this.f16151a[i + 1];
    }

    /* renamed from: l */
    public final AbstractC4004w7 m5528l(int i) {
        int i2 = i / 3;
        return (AbstractC4004w7) this.f16152b[i2 + i2 + 1];
    }

    /* renamed from: m */
    public final AbstractC3766g9 m5527m(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.f16152b;
        AbstractC3766g9 g9Var = (AbstractC3766g9) objArr[i3];
        if (g9Var != null) {
            return g9Var;
        }
        AbstractC3766g9 a = C3721d9.f15614c.m6298a((Class) objArr[i3 + 1]);
        this.f16152b[i3] = a;
        return a;
    }

    /* renamed from: n */
    public final Object m5526n(int i) {
        int i2 = i / 3;
        return this.f16152b[i2 + i2];
    }

    /* renamed from: p */
    public final void m5524p(Object obj, Object obj2, int i) {
        long j = this.f16151a[i + 1] & 1048575;
        if (m5518v(obj2, i)) {
            Object j2 = C3737ea.m6259j(obj, j);
            Object j3 = C3737ea.m6259j(obj2, j);
            if (j2 != null && j3 != null) {
                C3737ea.f15636d.m6282p(obj, j, C3675a8.m6399c(j2, j3));
                m5522r(obj, i);
            } else if (j3 != null) {
                C3737ea.f15636d.m6282p(obj, j, j3);
                m5522r(obj, i);
            }
        }
    }

    /* renamed from: q */
    public final void m5523q(Object obj, Object obj2, int i) {
        int[] iArr = this.f16151a;
        int i2 = iArr[i + 1];
        int i3 = iArr[i];
        long j = i2 & 1048575;
        if (m5516x(obj2, i3, i)) {
            Object j2 = m5516x(obj, i3, i) ? C3737ea.m6259j(obj, j) : null;
            Object j3 = C3737ea.m6259j(obj2, j);
            if (j2 != null && j3 != null) {
                C3737ea.f15636d.m6282p(obj, j, C3675a8.m6399c(j2, j3));
                m5521s(obj, i3, i);
            } else if (j3 != null) {
                C3737ea.f15636d.m6282p(obj, j, j3);
                m5521s(obj, i3, i);
            }
        }
    }

    /* renamed from: r */
    public final void m5522r(Object obj, int i) {
        int i2 = this.f16151a[i + 2];
        long j = 1048575 & i2;
        if (j != 1048575) {
            C3737ea.f15636d.m6284n(obj, j, (1 << (i2 >>> 20)) | C3737ea.m6262g(obj, j));
        }
    }

    /* renamed from: s */
    public final void m5521s(Object obj, int i, int i2) {
        C3737ea.f15636d.m6284n(obj, this.f16151a[i2 + 2] & 1048575, i);
    }

    /* renamed from: t */
    public final void m5520t(Object obj, AbstractC3857ma maVar) {
        int i;
        if (!this.f16156f) {
            int length = this.f16151a.length;
            Unsafe unsafe = f16150p;
            int i2 = 1048575;
            int i3 = 1048575;
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                int j = m5530j(i4);
                int[] iArr = this.f16151a;
                int i6 = iArr[i4];
                int i7 = (j >>> 20) & NeuQuant.maxnetpos;
                if (i7 <= 17) {
                    int i8 = iArr[i4 + 2];
                    int i9 = i8 & i2;
                    if (i9 != i3) {
                        i5 = unsafe.getInt(obj, i9);
                        i3 = i9;
                    }
                    i = 1 << (i8 >>> 20);
                } else {
                    i = 0;
                }
                long j2 = j & i2;
                switch (i7) {
                    case 0:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).m6303c(i6, C3737ea.m6264e(obj, j2));
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 1:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).m6302d(i6, C3737ea.m6263f(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 2:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).f15602a.mo5468p(i6, unsafe.getLong(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 3:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).f15602a.mo5468p(i6, unsafe.getLong(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 4:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).f15602a.mo5474j(i6, unsafe.getInt(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 5:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).f15602a.mo5476h(i6, unsafe.getLong(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 6:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).f15602a.mo5478f(i6, unsafe.getInt(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 7:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).f15602a.mo5480d(i6, C3737ea.m6251r(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 8:
                        if ((i5 & i) != 0) {
                            m5514z(i6, unsafe.getObject(obj, j2), maVar);
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 9:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).m6300f(i6, unsafe.getObject(obj, j2), m5527m(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 10:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).f15602a.mo5479e(i6, (AbstractC4018x6) unsafe.getObject(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 11:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).f15602a.mo5470n(i6, unsafe.getInt(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 12:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).f15602a.mo5474j(i6, unsafe.getInt(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 13:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).f15602a.mo5478f(i6, unsafe.getInt(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 14:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).f15602a.mo5476h(i6, unsafe.getLong(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 15:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).m6305a(i6, unsafe.getInt(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 16:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).m6304b(i6, unsafe.getLong(obj, j2));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 17:
                        if ((i5 & i) != 0) {
                            ((C3719d7) maVar).m6301e(i6, unsafe.getObject(obj, j2), m5527m(i4));
                        } else {
                            continue;
                        }
                        i4 += 3;
                        i2 = 1048575;
                    case 18:
                        C3796i9.m6141c(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        continue;
                        i4 += 3;
                        i2 = 1048575;
                    case 19:
                        C3796i9.m6137g(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        continue;
                        i4 += 3;
                        i2 = 1048575;
                    case 20:
                        C3796i9.m6134j(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        continue;
                        i4 += 3;
                        i2 = 1048575;
                    case 21:
                        C3796i9.m6126r(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        continue;
                        i4 += 3;
                        i2 = 1048575;
                    case 22:
                        C3796i9.m6135i(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        continue;
                        i4 += 3;
                        i2 = 1048575;
                    case 23:
                        C3796i9.m6138f(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        continue;
                        i4 += 3;
                        i2 = 1048575;
                    case 24:
                        C3796i9.m6139e(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        continue;
                        i4 += 3;
                        i2 = 1048575;
                    case 25:
                        C3796i9.m6143a(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        continue;
                        i4 += 3;
                        i2 = 1048575;
                    case 26:
                        C3796i9.m6128p(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar);
                        break;
                    case 27:
                        C3796i9.m6133k(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, m5527m(i4));
                        break;
                    case 28:
                        C3796i9.m6142b(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar);
                        break;
                    case 29:
                        C3796i9.m6127q(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        break;
                    case 30:
                        C3796i9.m6140d(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        break;
                    case 31:
                        C3796i9.m6132l(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        break;
                    case 32:
                        C3796i9.m6131m(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        break;
                    case C7298R.styleable.StyledPlayerView_unplayed_color /* 33 */:
                        C3796i9.m6130n(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        break;
                    case C7298R.styleable.StyledPlayerView_use_artwork /* 34 */:
                        C3796i9.m6129o(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, false);
                        break;
                    case C7298R.styleable.StyledPlayerView_use_controller /* 35 */:
                        C3796i9.m6141c(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 36:
                        C3796i9.m6137g(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 37:
                        C3796i9.m6134j(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 38:
                        C3796i9.m6126r(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 39:
                        C3796i9.m6135i(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 40:
                        C3796i9.m6138f(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 41:
                        C3796i9.m6139e(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 42:
                        C3796i9.m6143a(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 43:
                        C3796i9.m6127q(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case IjkMediaMeta.FF_PROFILE_H264_CAVLC_444 /* 44 */:
                        C3796i9.m6140d(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 45:
                        C3796i9.m6132l(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 46:
                        C3796i9.m6131m(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 47:
                        C3796i9.m6130n(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 48:
                        C3796i9.m6129o(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, true);
                        break;
                    case 49:
                        C3796i9.m6136h(this.f16151a[i4], (List) unsafe.getObject(obj, j2), maVar, m5527m(i4));
                        break;
                    case 50:
                        if (unsafe.getObject(obj, j2) != null) {
                            C3900p8 p8Var = (C3900p8) m5526n(i4);
                            throw null;
                        }
                        break;
                    case 51:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).m6303c(i6, m5541E(obj, j2));
                            break;
                        }
                        break;
                    case 52:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).m6302d(i6, m5540F(obj, j2));
                            break;
                        }
                        break;
                    case 53:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).f15602a.mo5468p(i6, m5529k(obj, j2));
                            break;
                        }
                        break;
                    case 54:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).f15602a.mo5468p(i6, m5529k(obj, j2));
                            break;
                        }
                        break;
                    case 55:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).f15602a.mo5474j(i6, m5537I(obj, j2));
                            break;
                        }
                        break;
                    case 56:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).f15602a.mo5476h(i6, m5529k(obj, j2));
                            break;
                        }
                        break;
                    case 57:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).f15602a.mo5478f(i6, m5537I(obj, j2));
                            break;
                        }
                        break;
                    case 58:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).f15602a.mo5480d(i6, m5515y(obj, j2));
                            break;
                        }
                        break;
                    case 59:
                        if (m5516x(obj, i6, i4)) {
                            m5514z(i6, unsafe.getObject(obj, j2), maVar);
                            break;
                        }
                        break;
                    case 60:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).m6300f(i6, unsafe.getObject(obj, j2), m5527m(i4));
                            break;
                        }
                        break;
                    case 61:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).f15602a.mo5479e(i6, (AbstractC4018x6) unsafe.getObject(obj, j2));
                            break;
                        }
                        break;
                    case 62:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).f15602a.mo5470n(i6, m5537I(obj, j2));
                            break;
                        }
                        break;
                    case 63:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).f15602a.mo5474j(i6, m5537I(obj, j2));
                            break;
                        }
                        break;
                    case 64:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).f15602a.mo5478f(i6, m5537I(obj, j2));
                            break;
                        }
                        break;
                    case 65:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).f15602a.mo5476h(i6, m5529k(obj, j2));
                            break;
                        }
                        break;
                    case IjkMediaMeta.FF_PROFILE_H264_BASELINE /* 66 */:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).m6305a(i6, m5537I(obj, j2));
                            break;
                        }
                        break;
                    case 67:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).m6304b(i6, m5529k(obj, j2));
                            break;
                        }
                        break;
                    case 68:
                        if (m5516x(obj, i6, i4)) {
                            ((C3719d7) maVar).m6301e(i6, unsafe.getObject(obj, j2), m5527m(i4));
                            break;
                        }
                        break;
                }
                i4 += 3;
                i2 = 1048575;
            }
            AbstractC3976u9 u9Var = this.f16162l;
            u9Var.mo5593i(u9Var.mo5599c(obj), maVar);
            return;
        }
        this.f16163m.mo6164a(obj);
        throw null;
    }

    /* renamed from: u */
    public final boolean m5519u(Object obj, Object obj2, int i) {
        return m5518v(obj, i) == m5518v(obj2, i);
    }

    /* renamed from: v */
    public final boolean m5518v(Object obj, int i) {
        int[] iArr = this.f16151a;
        int i2 = iArr[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            return (C3737ea.m6262g(obj, j) & (1 << (i2 >>> 20))) != 0;
        }
        int i3 = iArr[i + 1];
        long j2 = i3 & 1048575;
        switch ((i3 >>> 20) & NeuQuant.maxnetpos) {
            case 0:
                return Double.doubleToRawLongBits(C3737ea.m6264e(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(C3737ea.m6263f(obj, j2)) != 0;
            case 2:
                return C3737ea.m6261h(obj, j2) != 0;
            case 3:
                return C3737ea.m6261h(obj, j2) != 0;
            case 4:
                return C3737ea.m6262g(obj, j2) != 0;
            case 5:
                return C3737ea.m6261h(obj, j2) != 0;
            case 6:
                return C3737ea.m6262g(obj, j2) != 0;
            case 7:
                return C3737ea.m6251r(obj, j2);
            case 8:
                Object j3 = C3737ea.m6259j(obj, j2);
                if (j3 instanceof String) {
                    return !((String) j3).isEmpty();
                }
                if (j3 instanceof AbstractC4018x6) {
                    return !AbstractC4018x6.f16140a.equals(j3);
                }
                throw new IllegalArgumentException();
            case 9:
                return C3737ea.m6259j(obj, j2) != null;
            case 10:
                return !AbstractC4018x6.f16140a.equals(C3737ea.m6259j(obj, j2));
            case 11:
                return C3737ea.m6262g(obj, j2) != 0;
            case 12:
                return C3737ea.m6262g(obj, j2) != 0;
            case 13:
                return C3737ea.m6262g(obj, j2) != 0;
            case 14:
                return C3737ea.m6261h(obj, j2) != 0;
            case 15:
                return C3737ea.m6262g(obj, j2) != 0;
            case 16:
                return C3737ea.m6261h(obj, j2) != 0;
            case 17:
                return C3737ea.m6259j(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    /* renamed from: w */
    public final boolean m5517w(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return m5518v(obj, i);
        }
        return (i3 & i4) != 0;
    }

    /* renamed from: x */
    public final boolean m5516x(Object obj, int i, int i2) {
        return C3737ea.m6262g(obj, (long) (this.f16151a[i2 + 2] & 1048575)) == i;
    }
}

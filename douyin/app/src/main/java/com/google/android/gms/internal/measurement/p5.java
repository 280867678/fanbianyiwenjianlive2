package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d4;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class p5<T> implements b6<T> {
    private static final int[] r = new int[0];
    private static final Unsafe s = z6.c();

    /* renamed from: a  reason: collision with root package name */
    private final int[] f6282a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f6283b;

    /* renamed from: c  reason: collision with root package name */
    private final int f6284c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6285d;
    private final l5 e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private final int[] j;
    private final int k;
    private final int l;
    private final t5 m;
    private final v4 n;
    private final t6<?, ?> o;
    private final s3<?> p;
    private final f5 q;

    private p5(int[] iArr, Object[] objArr, int i, int i2, l5 l5Var, boolean z, boolean z2, int[] iArr2, int i3, int i4, t5 t5Var, v4 v4Var, t6<?, ?> t6Var, s3<?> s3Var, f5 f5Var) {
        this.f6282a = iArr;
        this.f6283b = objArr;
        this.f6284c = i;
        this.f6285d = i2;
        this.g = l5Var instanceof d4;
        this.h = z;
        this.f = s3Var != null && s3Var.a(l5Var);
        this.i = false;
        this.j = iArr2;
        this.k = i3;
        this.l = i4;
        this.m = t5Var;
        this.n = v4Var;
        this.o = t6Var;
        this.p = s3Var;
        this.e = l5Var;
        this.q = f5Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> p5<T> a(Class<T> cls, j5 j5Var, t5 t5Var, v4 v4Var, t6<?, ?> t6Var, s3<?> s3Var, f5 f5Var) {
        int i;
        int i2;
        int i3;
        int[] iArr;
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
        Field field;
        int i15;
        char charAt;
        int i16;
        Field field2;
        Field field3;
        int i17;
        char charAt2;
        int i18;
        char charAt3;
        int i19;
        char charAt4;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        char charAt5;
        int i26;
        char charAt6;
        int i27;
        char charAt7;
        int i28;
        char charAt8;
        char charAt9;
        char charAt10;
        char charAt11;
        char charAt12;
        char charAt13;
        char charAt14;
        if (j5Var instanceof z5) {
            z5 z5Var = (z5) j5Var;
            int i29 = 0;
            boolean z = z5Var.zza() == d4.e.j;
            String a2 = z5Var.a();
            int length = a2.length();
            int charAt15 = a2.charAt(0);
            if (charAt15 >= 55296) {
                int i30 = charAt15 & 8191;
                int i31 = 1;
                int i32 = 13;
                while (true) {
                    i = i31 + 1;
                    charAt14 = a2.charAt(i31);
                    if (charAt14 < 55296) {
                        break;
                    }
                    i30 |= (charAt14 & 8191) << i32;
                    i32 += 13;
                    i31 = i;
                }
                charAt15 = (charAt14 << i32) | i30;
            } else {
                i = 1;
            }
            int i33 = i + 1;
            int charAt16 = a2.charAt(i);
            if (charAt16 >= 55296) {
                int i34 = charAt16 & 8191;
                int i35 = 13;
                while (true) {
                    i2 = i33 + 1;
                    charAt13 = a2.charAt(i33);
                    if (charAt13 < 55296) {
                        break;
                    }
                    i34 |= (charAt13 & 8191) << i35;
                    i35 += 13;
                    i33 = i2;
                }
                charAt16 = i34 | (charAt13 << i35);
            } else {
                i2 = i33;
            }
            if (charAt16 == 0) {
                iArr = r;
                i7 = 0;
                i6 = 0;
                i8 = 0;
                i5 = 0;
                i4 = 0;
                i3 = 0;
            } else {
                int i36 = i2 + 1;
                int charAt17 = a2.charAt(i2);
                if (charAt17 >= 55296) {
                    int i37 = charAt17 & 8191;
                    int i38 = 13;
                    while (true) {
                        i20 = i36 + 1;
                        charAt12 = a2.charAt(i36);
                        if (charAt12 < 55296) {
                            break;
                        }
                        i37 |= (charAt12 & 8191) << i38;
                        i38 += 13;
                        i36 = i20;
                    }
                    charAt17 = (charAt12 << i38) | i37;
                } else {
                    i20 = i36;
                }
                int i39 = i20 + 1;
                int charAt18 = a2.charAt(i20);
                if (charAt18 >= 55296) {
                    int i40 = charAt18 & 8191;
                    int i41 = 13;
                    while (true) {
                        i21 = i39 + 1;
                        charAt11 = a2.charAt(i39);
                        if (charAt11 < 55296) {
                            break;
                        }
                        i40 |= (charAt11 & 8191) << i41;
                        i41 += 13;
                        i39 = i21;
                    }
                    charAt18 = i40 | (charAt11 << i41);
                } else {
                    i21 = i39;
                }
                int i42 = i21 + 1;
                i6 = a2.charAt(i21);
                if (i6 >= 55296) {
                    int i43 = i6 & 8191;
                    int i44 = 13;
                    while (true) {
                        i22 = i42 + 1;
                        charAt10 = a2.charAt(i42);
                        if (charAt10 < 55296) {
                            break;
                        }
                        i43 |= (charAt10 & 8191) << i44;
                        i44 += 13;
                        i42 = i22;
                    }
                    i6 = (charAt10 << i44) | i43;
                } else {
                    i22 = i42;
                }
                int i45 = i22 + 1;
                i5 = a2.charAt(i22);
                if (i5 >= 55296) {
                    int i46 = i5 & 8191;
                    int i47 = 13;
                    while (true) {
                        i23 = i45 + 1;
                        charAt9 = a2.charAt(i45);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i46 |= (charAt9 & 8191) << i47;
                        i47 += 13;
                        i45 = i23;
                    }
                    i5 = (charAt9 << i47) | i46;
                } else {
                    i23 = i45;
                }
                int i48 = i23 + 1;
                i4 = a2.charAt(i23);
                if (i4 >= 55296) {
                    int i49 = i4 & 8191;
                    int i50 = 13;
                    while (true) {
                        i28 = i48 + 1;
                        charAt8 = a2.charAt(i48);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i49 |= (charAt8 & 8191) << i50;
                        i50 += 13;
                        i48 = i28;
                    }
                    i4 = (charAt8 << i50) | i49;
                    i48 = i28;
                }
                int i51 = i48 + 1;
                i7 = a2.charAt(i48);
                if (i7 >= 55296) {
                    int i52 = i7 & 8191;
                    int i53 = 13;
                    while (true) {
                        i27 = i51 + 1;
                        charAt7 = a2.charAt(i51);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i52 |= (charAt7 & 8191) << i53;
                        i53 += 13;
                        i51 = i27;
                    }
                    i7 = i52 | (charAt7 << i53);
                    i51 = i27;
                }
                int i54 = i51 + 1;
                int charAt19 = a2.charAt(i51);
                if (charAt19 >= 55296) {
                    int i55 = charAt19 & 8191;
                    int i56 = 13;
                    int i57 = i54;
                    while (true) {
                        i26 = i57 + 1;
                        charAt6 = a2.charAt(i57);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i55 |= (charAt6 & 8191) << i56;
                        i56 += 13;
                        i57 = i26;
                    }
                    charAt19 = i55 | (charAt6 << i56);
                    i24 = i26;
                } else {
                    i24 = i54;
                }
                i2 = i24 + 1;
                i29 = a2.charAt(i24);
                if (i29 >= 55296) {
                    int i58 = i29 & 8191;
                    int i59 = 13;
                    int i60 = i2;
                    while (true) {
                        i25 = i60 + 1;
                        charAt5 = a2.charAt(i60);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i58 |= (charAt5 & 8191) << i59;
                        i59 += 13;
                        i60 = i25;
                    }
                    i29 = i58 | (charAt5 << i59);
                    i2 = i25;
                }
                iArr = new int[i29 + i7 + charAt19];
                i8 = (charAt17 << 1) + charAt18;
                i3 = charAt17;
            }
            Unsafe unsafe = s;
            Object[] b2 = z5Var.b();
            Class<?> cls2 = z5Var.c().getClass();
            int[] iArr2 = new int[i4 * 3];
            Object[] objArr = new Object[i4 << 1];
            int i61 = i29 + i7;
            int i62 = i29;
            int i63 = i61;
            int i64 = 0;
            int i65 = 0;
            while (i2 < length) {
                int i66 = i2 + 1;
                int charAt20 = a2.charAt(i2);
                char c2 = 55296;
                if (charAt20 >= 55296) {
                    int i67 = charAt20 & 8191;
                    int i68 = 13;
                    int i69 = i66;
                    while (true) {
                        i19 = i69 + 1;
                        charAt4 = a2.charAt(i69);
                        if (charAt4 < c2) {
                            break;
                        }
                        i67 |= (charAt4 & 8191) << i68;
                        i68 += 13;
                        i69 = i19;
                        c2 = 55296;
                    }
                    charAt20 = i67 | (charAt4 << i68);
                    i9 = i19;
                } else {
                    i9 = i66;
                }
                int i70 = i9 + 1;
                int charAt21 = a2.charAt(i9);
                char c3 = 55296;
                if (charAt21 >= 55296) {
                    int i71 = charAt21 & 8191;
                    int i72 = 13;
                    int i73 = i70;
                    while (true) {
                        i18 = i73 + 1;
                        charAt3 = a2.charAt(i73);
                        if (charAt3 < c3) {
                            break;
                        }
                        i71 |= (charAt3 & 8191) << i72;
                        i72 += 13;
                        i73 = i18;
                        c3 = 55296;
                    }
                    charAt21 = i71 | (charAt3 << i72);
                    i10 = i18;
                } else {
                    i10 = i70;
                }
                int i74 = charAt21 & 255;
                if ((charAt21 & 1024) != 0) {
                    i64++;
                    iArr[i64] = i65;
                }
                if (i74 >= 51) {
                    i2 = i10 + 1;
                    int charAt22 = a2.charAt(i10);
                    char c4 = 55296;
                    if (charAt22 >= 55296) {
                        int i75 = charAt22 & 8191;
                        int i76 = 13;
                        while (true) {
                            i17 = i2 + 1;
                            charAt2 = a2.charAt(i2);
                            if (charAt2 < c4) {
                                break;
                            }
                            i75 |= (charAt2 & 8191) << i76;
                            i76 += 13;
                            i2 = i17;
                            c4 = 55296;
                        }
                        charAt22 = i75 | (charAt2 << i76);
                        i2 = i17;
                    }
                    int i77 = i74 - 51;
                    if (i77 == 9 || i77 == 17) {
                        i16 = 1;
                        i8++;
                        objArr[((i65 / 3) << 1) + 1] = b2[i8];
                    } else {
                        if (i77 == 12 && (charAt15 & 1) == 1) {
                            i8++;
                            objArr[((i65 / 3) << 1) + 1] = b2[i8];
                        }
                        i16 = 1;
                    }
                    int i78 = charAt22 << i16;
                    Object obj = b2[i78];
                    if (obj instanceof Field) {
                        field2 = (Field) obj;
                    } else {
                        field2 = a(cls2, (String) obj);
                        b2[i78] = field2;
                    }
                    i12 = (int) unsafe.objectFieldOffset(field2);
                    int i79 = i78 + 1;
                    Object obj2 = b2[i79];
                    if (obj2 instanceof Field) {
                        field3 = (Field) obj2;
                    } else {
                        field3 = a(cls2, (String) obj2);
                        b2[i79] = field3;
                    }
                    i13 = (int) unsafe.objectFieldOffset(field3);
                    a2 = a2;
                    cls2 = cls2;
                    i14 = 0;
                    i6 = i6;
                    i5 = i5;
                    i11 = charAt20;
                } else {
                    int i80 = i8 + 1;
                    Field a3 = a(cls2, (String) b2[i8]);
                    i5 = i5;
                    if (i74 == 9 || i74 == 17) {
                        i6 = i6;
                        objArr[((i65 / 3) << 1) + 1] = a3.getType();
                    } else {
                        if (i74 == 27 || i74 == 49) {
                            i6 = i6;
                            i80++;
                            objArr[((i65 / 3) << 1) + 1] = b2[i80];
                        } else if (i74 == 12 || i74 == 30 || i74 == 44) {
                            i6 = i6;
                            if ((charAt15 & 1) == 1) {
                                i80++;
                                objArr[((i65 / 3) << 1) + 1] = b2[i80];
                            }
                        } else if (i74 == 50) {
                            int i81 = i62 + 1;
                            iArr[i62] = i65;
                            int i82 = (i65 / 3) << 1;
                            int i83 = i80 + 1;
                            objArr[i82] = b2[i80];
                            if ((charAt21 & 2048) != 0) {
                                i80 = i83 + 1;
                                objArr[i82 + 1] = b2[i83];
                                i6 = i6;
                                i62 = i81;
                            } else {
                                i62 = i81;
                                i80 = i83;
                                i6 = i6;
                            }
                        } else {
                            i6 = i6;
                        }
                        i11 = charAt20;
                        i12 = (int) unsafe.objectFieldOffset(a3);
                        if ((charAt15 & 1) == 1 || i74 > 17) {
                            a2 = a2;
                            cls2 = cls2;
                            i8 = i80;
                            i2 = i10;
                            i14 = 0;
                            i13 = 0;
                        } else {
                            i2 = i10 + 1;
                            int charAt23 = a2.charAt(i10);
                            if (charAt23 >= 55296) {
                                int i84 = charAt23 & 8191;
                                int i85 = 13;
                                while (true) {
                                    i15 = i2 + 1;
                                    charAt = a2.charAt(i2);
                                    if (charAt < 55296) {
                                        break;
                                    }
                                    i84 |= (charAt & 8191) << i85;
                                    i85 += 13;
                                    i2 = i15;
                                }
                                charAt23 = i84 | (charAt << i85);
                                i2 = i15;
                            }
                            int i86 = (i3 << 1) + (charAt23 / 32);
                            Object obj3 = b2[i86];
                            a2 = a2;
                            if (obj3 instanceof Field) {
                                field = (Field) obj3;
                            } else {
                                field = a(cls2, (String) obj3);
                                b2[i86] = field;
                            }
                            cls2 = cls2;
                            i8 = i80;
                            i13 = (int) unsafe.objectFieldOffset(field);
                            i14 = charAt23 % 32;
                        }
                        if (i74 >= 18 && i74 <= 49) {
                            i63++;
                            iArr[i63] = i12;
                        }
                    }
                    i11 = charAt20;
                    i12 = (int) unsafe.objectFieldOffset(a3);
                    if ((charAt15 & 1) == 1) {
                    }
                    a2 = a2;
                    cls2 = cls2;
                    i8 = i80;
                    i2 = i10;
                    i14 = 0;
                    i13 = 0;
                    if (i74 >= 18) {
                        i63++;
                        iArr[i63] = i12;
                    }
                }
                int i87 = i65 + 1;
                iArr2[i65] = i11;
                int i88 = i87 + 1;
                iArr2[i87] = (i74 << 20) | ((charAt21 & 256) != 0 ? 268435456 : 0) | ((charAt21 & 512) != 0 ? 536870912 : 0) | i12;
                i65 = i88 + 1;
                iArr2[i88] = (i14 << 20) | i13;
                i29 = i29;
                length = length;
                z = z;
            }
            return new p5<>(iArr2, objArr, i6, i5, z5Var.c(), z, false, iArr, i29, i61, t5Var, v4Var, t6Var, s3Var, f5Var);
        }
        ((q6) j5Var).zza();
        int i89 = d4.e.j;
        throw new NoSuchMethodError();
    }

    private final k4 c(int i) {
        return (k4) this.f6283b[((i / 3) << 1) + 1];
    }

    private static v6 e(Object obj) {
        d4 d4Var = (d4) obj;
        v6 v6Var = d4Var.zzb;
        if (v6Var != v6.d()) {
            return v6Var;
        }
        v6 e = v6.e();
        d4Var.zzb = e;
        return e;
    }

    private static boolean f(int i) {
        return (i & 536870912) != 0;
    }

    private static <T> boolean f(T t, long j) {
        return ((Boolean) z6.f(t, j)).booleanValue();
    }

    private final int g(int i) {
        if (i < this.f6284c || i > this.f6285d) {
            return -1;
        }
        return b(i, 0);
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final void b(T t, T t2) {
        if (t2 != null) {
            for (int i = 0; i < this.f6282a.length; i += 3) {
                int d2 = d(i);
                long j = 1048575 & d2;
                int i2 = this.f6282a[i];
                switch ((d2 & 267386880) >>> 20) {
                    case 0:
                        if (a((p5<T>) t2, i)) {
                            z6.a(t, j, z6.e(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.d(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.b(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.b(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.a(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.b(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.a(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (a((p5<T>) t2, i)) {
                            z6.a(t, j, z6.c(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (a((p5<T>) t2, i)) {
                            z6.a(t, j, z6.f(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        a(t, t2, i);
                        break;
                    case 10:
                        if (a((p5<T>) t2, i)) {
                            z6.a(t, j, z6.f(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.a(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.a(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.a(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.b(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.a(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (a((p5<T>) t2, i)) {
                            z6.a((Object) t, j, z6.b(t2, j));
                            b((p5<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        a(t, t2, i);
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
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        this.n.a(t, t2, j);
                        break;
                    case 50:
                        d6.a(this.q, t, t2, j);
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
                        if (a((p5<T>) t2, i2, i)) {
                            z6.a(t, j, z6.f(t2, j));
                            b((p5<T>) t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        b(t, t2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (a((p5<T>) t2, i2, i)) {
                            z6.a(t, j, z6.f(t2, j));
                            b((p5<T>) t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        b(t, t2, i);
                        break;
                }
            }
            if (!this.h) {
                d6.a(this.o, t, t2);
                if (this.f) {
                    d6.a(this.p, t, t2);
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.b6
    public final int d(T t) {
        int i;
        int i2;
        long j;
        int i3;
        int b2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int b3;
        int i9;
        int i10;
        int i11;
        int i12 = 267386880;
        int i13 = 1048575;
        int i14 = 1;
        if (this.h) {
            Unsafe unsafe = s;
            int i15 = 0;
            int i16 = 0;
            while (i15 < this.f6282a.length) {
                int d2 = d(i15);
                int i17 = (d2 & i12) >>> 20;
                int i18 = this.f6282a[i15];
                long j2 = d2 & 1048575;
                int i19 = (i17 < zzex.DOUBLE_LIST_PACKED.zza() || i17 > zzex.SINT64_LIST_PACKED.zza()) ? 0 : this.f6282a[i15 + 2] & 1048575;
                switch (i17) {
                    case 0:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.b(i18, 0.0d);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 1:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.b(i18, 0.0f);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 2:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.d(i18, z6.b(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 3:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.e(i18, z6.b(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 4:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.f(i18, z6.a(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 5:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.g(i18, 0L);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 6:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.i(i18, 0);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 7:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.b(i18, true);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 8:
                        if (a((p5<T>) t, i15)) {
                            Object f = z6.f(t, j2);
                            if (f instanceof zzdu) {
                                b3 = zzen.c(i18, (zzdu) f);
                                break;
                            } else {
                                b3 = zzen.b(i18, (String) f);
                                break;
                            }
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 9:
                        if (a((p5<T>) t, i15)) {
                            b3 = d6.a(i18, z6.f(t, j2), a(i15));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 10:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.c(i18, (zzdu) z6.f(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 11:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.g(i18, z6.a(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 12:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.k(i18, z6.a(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 13:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.j(i18, 0);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 14:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.h(i18, 0L);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 15:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.h(i18, z6.a(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 16:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.f(i18, z6.b(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 17:
                        if (a((p5<T>) t, i15)) {
                            b3 = zzen.c(i18, (l5) z6.f(t, j2), a(i15));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 18:
                        b3 = d6.i(i18, a(t, j2), false);
                        break;
                    case 19:
                        b3 = d6.h(i18, a(t, j2), false);
                        break;
                    case 20:
                        b3 = d6.a(i18, (List<Long>) a(t, j2), false);
                        break;
                    case 21:
                        b3 = d6.b(i18, (List<Long>) a(t, j2), false);
                        break;
                    case 22:
                        b3 = d6.e(i18, a(t, j2), false);
                        break;
                    case 23:
                        b3 = d6.i(i18, a(t, j2), false);
                        break;
                    case 24:
                        b3 = d6.h(i18, a(t, j2), false);
                        break;
                    case 25:
                        b3 = d6.j(i18, a(t, j2), false);
                        break;
                    case 26:
                        b3 = d6.a(i18, a(t, j2));
                        break;
                    case 27:
                        b3 = d6.a(i18, a(t, j2), a(i15));
                        break;
                    case 28:
                        b3 = d6.b(i18, a(t, j2));
                        break;
                    case 29:
                        b3 = d6.f(i18, a(t, j2), false);
                        break;
                    case 30:
                        b3 = d6.d(i18, a(t, j2), false);
                        break;
                    case 31:
                        b3 = d6.h(i18, a(t, j2), false);
                        break;
                    case 32:
                        b3 = d6.i(i18, a(t, j2), false);
                        break;
                    case 33:
                        b3 = d6.g(i18, a(t, j2), false);
                        break;
                    case 34:
                        b3 = d6.c(i18, a(t, j2), false);
                        break;
                    case 35:
                        i10 = d6.i((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 36:
                        i10 = d6.h((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 37:
                        i10 = d6.a((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 38:
                        i10 = d6.b((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 39:
                        i10 = d6.e((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 40:
                        i10 = d6.i((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 41:
                        i10 = d6.h((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 42:
                        i10 = d6.j((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 43:
                        i10 = d6.f((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 44:
                        i10 = d6.d((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 45:
                        i10 = d6.h((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 46:
                        i10 = d6.i((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 47:
                        i10 = d6.g((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 48:
                        i10 = d6.c((List) unsafe.getObject(t, j2));
                        if (i10 > 0) {
                            if (this.i) {
                                unsafe.putInt(t, i19, i10);
                            }
                            i11 = zzen.e(i18);
                            i9 = zzen.g(i10);
                            b3 = i11 + i9 + i10;
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 49:
                        b3 = d6.b(i18, (List<l5>) a(t, j2), a(i15));
                        break;
                    case 50:
                        b3 = this.q.a(i18, z6.f(t, j2), b(i15));
                        break;
                    case 51:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.b(i18, 0.0d);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 52:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.b(i18, 0.0f);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 53:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.d(i18, e(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 54:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.e(i18, e(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 55:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.f(i18, d(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 56:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.g(i18, 0L);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 57:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.i(i18, 0);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 58:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.b(i18, true);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 59:
                        if (a((p5<T>) t, i18, i15)) {
                            Object f2 = z6.f(t, j2);
                            if (f2 instanceof zzdu) {
                                b3 = zzen.c(i18, (zzdu) f2);
                                break;
                            } else {
                                b3 = zzen.b(i18, (String) f2);
                                break;
                            }
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 60:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = d6.a(i18, z6.f(t, j2), a(i15));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 61:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.c(i18, (zzdu) z6.f(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 62:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.g(i18, d(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 63:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.k(i18, d(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 64:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.j(i18, 0);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 65:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.h(i18, 0L);
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 66:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.h(i18, d(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 67:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.f(i18, e(t, j2));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    case 68:
                        if (a((p5<T>) t, i18, i15)) {
                            b3 = zzen.c(i18, (l5) z6.f(t, j2), a(i15));
                            break;
                        } else {
                            continue;
                            i15 += 3;
                            i12 = 267386880;
                        }
                    default:
                        i15 += 3;
                        i12 = 267386880;
                }
                i16 += b3;
                i15 += 3;
                i12 = 267386880;
            }
            return i16 + a((t6) this.o, (Object) t);
        }
        Unsafe unsafe2 = s;
        int i20 = 0;
        int i21 = 0;
        int i22 = -1;
        int i23 = 0;
        while (i20 < this.f6282a.length) {
            int d3 = d(i20);
            int[] iArr = this.f6282a;
            int i24 = iArr[i20];
            int i25 = (d3 & 267386880) >>> 20;
            if (i25 <= 17) {
                i2 = iArr[i20 + 2];
                i22 = i2 & i13;
                i = i14 << (i2 >>> 20);
                if (i22 != i22) {
                    i23 = unsafe2.getInt(t, i22);
                } else {
                    i22 = i22;
                }
            } else {
                i2 = (!this.i || i25 < zzex.DOUBLE_LIST_PACKED.zza() || i25 > zzex.SINT64_LIST_PACKED.zza()) ? 0 : this.f6282a[i20 + 2] & i13;
                i = 0;
            }
            long j3 = d3 & i13;
            switch (i25) {
                case 0:
                    j = 0;
                    if ((i23 & i) != 0) {
                        i21 += zzen.b(i24, 0.0d);
                        continue;
                        i20 += 3;
                        i13 = 1048575;
                        i14 = 1;
                    }
                    break;
                case 1:
                    j = 0;
                    if ((i23 & i) != 0) {
                        i21 += zzen.b(i24, 0.0f);
                        break;
                    }
                    break;
                case 2:
                    j = 0;
                    if ((i23 & i) != 0) {
                        i3 = zzen.d(i24, unsafe2.getLong(t, j3));
                        i21 += i3;
                        break;
                    }
                    break;
                case 3:
                    j = 0;
                    if ((i23 & i) != 0) {
                        i3 = zzen.e(i24, unsafe2.getLong(t, j3));
                        i21 += i3;
                        break;
                    }
                    break;
                case 4:
                    j = 0;
                    if ((i23 & i) != 0) {
                        i3 = zzen.f(i24, unsafe2.getInt(t, j3));
                        i21 += i3;
                        break;
                    }
                    break;
                case 5:
                    j = 0;
                    if ((i23 & i) != 0) {
                        i3 = zzen.g(i24, 0L);
                        i21 += i3;
                        break;
                    }
                    break;
                case 6:
                    if ((i23 & i) != 0) {
                        i21 += zzen.i(i24, 0);
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 7:
                    if ((i23 & i) != 0) {
                        i21 += zzen.b(i24, true);
                        j = 0;
                        i20 += 3;
                        i13 = 1048575;
                        i14 = 1;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 8:
                    if ((i23 & i) != 0) {
                        Object object = unsafe2.getObject(t, j3);
                        if (object instanceof zzdu) {
                            b2 = zzen.c(i24, (zzdu) object);
                        } else {
                            b2 = zzen.b(i24, (String) object);
                        }
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 9:
                    if ((i23 & i) != 0) {
                        b2 = d6.a(i24, unsafe2.getObject(t, j3), a(i20));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 10:
                    if ((i23 & i) != 0) {
                        b2 = zzen.c(i24, (zzdu) unsafe2.getObject(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 11:
                    if ((i23 & i) != 0) {
                        b2 = zzen.g(i24, unsafe2.getInt(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 12:
                    if ((i23 & i) != 0) {
                        b2 = zzen.k(i24, unsafe2.getInt(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 13:
                    if ((i23 & i) != 0) {
                        i4 = zzen.j(i24, 0);
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 14:
                    if ((i23 & i) != 0) {
                        b2 = zzen.h(i24, 0L);
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 15:
                    if ((i23 & i) != 0) {
                        b2 = zzen.h(i24, unsafe2.getInt(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 16:
                    if ((i23 & i) != 0) {
                        b2 = zzen.f(i24, unsafe2.getLong(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 17:
                    if ((i23 & i) != 0) {
                        b2 = zzen.c(i24, (l5) unsafe2.getObject(t, j3), a(i20));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 18:
                    b2 = d6.i(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += b2;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 19:
                    i5 = d6.h(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 20:
                    i5 = d6.a(i24, (List<Long>) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 21:
                    i5 = d6.b(i24, (List<Long>) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 22:
                    i5 = d6.e(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 23:
                    i5 = d6.i(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 24:
                    i5 = d6.h(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 25:
                    i5 = d6.j(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 26:
                    b2 = d6.a(i24, (List) unsafe2.getObject(t, j3));
                    i21 += b2;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 27:
                    b2 = d6.a(i24, (List<?>) unsafe2.getObject(t, j3), a(i20));
                    i21 += b2;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 28:
                    b2 = d6.b(i24, (List) unsafe2.getObject(t, j3));
                    i21 += b2;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 29:
                    b2 = d6.f(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += b2;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 30:
                    i5 = d6.d(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 31:
                    i5 = d6.h(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 32:
                    i5 = d6.i(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 33:
                    i5 = d6.g(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 34:
                    i5 = d6.c(i24, (List) unsafe2.getObject(t, j3), false);
                    i21 += i5;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 35:
                    i8 = d6.i((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 36:
                    i8 = d6.h((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 37:
                    i8 = d6.a((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 38:
                    i8 = d6.b((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 39:
                    i8 = d6.e((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 40:
                    i8 = d6.i((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 41:
                    i8 = d6.h((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 42:
                    i8 = d6.j((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 43:
                    i8 = d6.f((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 44:
                    i8 = d6.d((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 45:
                    i8 = d6.h((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 46:
                    i8 = d6.i((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 47:
                    i8 = d6.g((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 48:
                    i8 = d6.c((List) unsafe2.getObject(t, j3));
                    if (i8 > 0) {
                        if (this.i) {
                            unsafe2.putInt(t, i2, i8);
                        }
                        i7 = zzen.e(i24);
                        i6 = zzen.g(i8);
                        i4 = i7 + i6 + i8;
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 49:
                    b2 = d6.b(i24, (List) unsafe2.getObject(t, j3), a(i20));
                    i21 += b2;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 50:
                    b2 = this.q.a(i24, unsafe2.getObject(t, j3), b(i20));
                    i21 += b2;
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 51:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.b(i24, 0.0d);
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 52:
                    if (a((p5<T>) t, i24, i20)) {
                        i4 = zzen.b(i24, 0.0f);
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 53:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.d(i24, e(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 54:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.e(i24, e(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 55:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.f(i24, d(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 56:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.g(i24, 0L);
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 57:
                    if (a((p5<T>) t, i24, i20)) {
                        i4 = zzen.i(i24, 0);
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 58:
                    if (a((p5<T>) t, i24, i20)) {
                        i4 = zzen.b(i24, true);
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 59:
                    if (a((p5<T>) t, i24, i20)) {
                        Object object2 = unsafe2.getObject(t, j3);
                        if (object2 instanceof zzdu) {
                            b2 = zzen.c(i24, (zzdu) object2);
                        } else {
                            b2 = zzen.b(i24, (String) object2);
                        }
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 60:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = d6.a(i24, unsafe2.getObject(t, j3), a(i20));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 61:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.c(i24, (zzdu) unsafe2.getObject(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 62:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.g(i24, d(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 63:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.k(i24, d(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 64:
                    if (a((p5<T>) t, i24, i20)) {
                        i4 = zzen.j(i24, 0);
                        i21 += i4;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 65:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.h(i24, 0L);
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 66:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.h(i24, d(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 67:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.f(i24, e(t, j3));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                case 68:
                    if (a((p5<T>) t, i24, i20)) {
                        b2 = zzen.c(i24, (l5) unsafe2.getObject(t, j3), a(i20));
                        i21 += b2;
                    }
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
                default:
                    j = 0;
                    i20 += 3;
                    i13 = 1048575;
                    i14 = 1;
            }
            i20 += 3;
            i13 = 1048575;
            i14 = 1;
        }
        int a2 = i21 + a((t6) this.o, (Object) t);
        if (!this.f) {
            return a2;
        }
        w3<?> a3 = this.p.a(t);
        int i26 = 0;
        for (int i27 = 0; i27 < a3.f6357a.c(); i27++) {
            Map.Entry<?, Object> a4 = a3.f6357a.a(i27);
            i26 += w3.a((x3) a4.getKey(), a4.getValue());
        }
        for (Map.Entry<?, Object> entry : a3.f6357a.d()) {
            i26 += w3.a((x3) entry.getKey(), entry.getValue());
        }
        return a2 + i26;
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final T zza() {
        return (T) this.m.a(this.e);
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final void c(T t) {
        int i;
        int i2 = this.k;
        while (true) {
            i = this.l;
            if (i2 >= i) {
                break;
            }
            long d2 = d(this.j[i2]) & 1048575;
            Object f = z6.f(t, d2);
            if (f != null) {
                z6.a(t, d2, this.q.b(f));
            }
            i2++;
        }
        int length = this.j.length;
        while (i < length) {
            this.n.b(t, this.j[i]);
            i++;
        }
        this.o.d(t);
        if (this.f) {
            this.p.c(t);
        }
    }

    private final int e(int i) {
        return this.f6282a[i + 2];
    }

    private static <T> long e(T t, long j) {
        return ((Long) z6.f(t, j)).longValue();
    }

    private static <T> float c(T t, long j) {
        return ((Float) z6.f(t, j)).floatValue();
    }

    private final boolean c(T t, T t2, int i) {
        return a((p5<T>) t, i) == a((p5<T>) t2, i);
    }

    private final void b(T t, T t2, int i) {
        int d2 = d(i);
        int i2 = this.f6282a[i];
        long j = d2 & 1048575;
        if (a((p5<T>) t2, i2, i)) {
            Object f = z6.f(t, j);
            Object f2 = z6.f(t2, j);
            if (f != null && f2 != null) {
                z6.a(t, j, f4.a(f, f2));
                b((p5<T>) t, i2, i);
            } else if (f2 != null) {
                z6.a(t, j, f2);
                b((p5<T>) t, i2, i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void b(T r19, com.google.android.gms.internal.measurement.o7 r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.p5.b(java.lang.Object, com.google.android.gms.internal.measurement.o7):void");
    }

    private static Field a(Class<?> cls, String str) {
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
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(arrays).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(arrays);
            throw new RuntimeException(sb.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
        if (com.google.android.gms.internal.measurement.d6.a(com.google.android.gms.internal.measurement.z6.f(r10, r6), com.google.android.gms.internal.measurement.z6.f(r11, r6)) != false) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
        if (com.google.android.gms.internal.measurement.d6.a(com.google.android.gms.internal.measurement.z6.f(r10, r6), com.google.android.gms.internal.measurement.z6.f(r11, r6)) != false) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
        if (com.google.android.gms.internal.measurement.z6.b(r10, r6) == com.google.android.gms.internal.measurement.z6.b(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
        if (com.google.android.gms.internal.measurement.z6.a(r10, r6) == com.google.android.gms.internal.measurement.z6.a(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
        if (com.google.android.gms.internal.measurement.z6.b(r10, r6) == com.google.android.gms.internal.measurement.z6.b(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
        if (com.google.android.gms.internal.measurement.z6.a(r10, r6) == com.google.android.gms.internal.measurement.z6.a(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
        if (com.google.android.gms.internal.measurement.z6.a(r10, r6) == com.google.android.gms.internal.measurement.z6.a(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
        if (com.google.android.gms.internal.measurement.z6.a(r10, r6) == com.google.android.gms.internal.measurement.z6.a(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f0, code lost:
        if (com.google.android.gms.internal.measurement.d6.a(com.google.android.gms.internal.measurement.z6.f(r10, r6), com.google.android.gms.internal.measurement.z6.f(r11, r6)) != false) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:
        if (com.google.android.gms.internal.measurement.d6.a(com.google.android.gms.internal.measurement.z6.f(r10, r6), com.google.android.gms.internal.measurement.z6.f(r11, r6)) != false) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
        if (com.google.android.gms.internal.measurement.d6.a(com.google.android.gms.internal.measurement.z6.f(r10, r6), com.google.android.gms.internal.measurement.z6.f(r11, r6)) != false) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
        if (com.google.android.gms.internal.measurement.z6.c(r10, r6) == com.google.android.gms.internal.measurement.z6.c(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
        if (com.google.android.gms.internal.measurement.z6.a(r10, r6) == com.google.android.gms.internal.measurement.z6.a(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0154, code lost:
        if (com.google.android.gms.internal.measurement.z6.b(r10, r6) == com.google.android.gms.internal.measurement.z6.b(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0165, code lost:
        if (com.google.android.gms.internal.measurement.z6.a(r10, r6) == com.google.android.gms.internal.measurement.z6.a(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0178, code lost:
        if (com.google.android.gms.internal.measurement.z6.b(r10, r6) == com.google.android.gms.internal.measurement.z6.b(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018b, code lost:
        if (com.google.android.gms.internal.measurement.z6.b(r10, r6) == com.google.android.gms.internal.measurement.z6.b(r11, r6)) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
        if (java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.z6.d(r10, r6)) == java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.z6.d(r11, r6))) goto L_0x01c2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bf, code lost:
        if (java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.z6.e(r10, r6)) == java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.z6.e(r11, r6))) goto L_0x01c2;
     */
    @Override // com.google.android.gms.internal.measurement.b6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(T r10, T r11) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.p5.a(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final int a(T t) {
        int i;
        int i2;
        int length = this.f6282a.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int d2 = d(i4);
            int i5 = this.f6282a[i4];
            long j = 1048575 & d2;
            int i6 = 37;
            switch ((d2 & 267386880) >>> 20) {
                case 0:
                    i2 = i3 * 53;
                    i = f4.a(Double.doubleToLongBits(z6.e(t, j)));
                    i3 = i2 + i;
                    break;
                case 1:
                    i2 = i3 * 53;
                    i = Float.floatToIntBits(z6.d(t, j));
                    i3 = i2 + i;
                    break;
                case 2:
                    i2 = i3 * 53;
                    i = f4.a(z6.b(t, j));
                    i3 = i2 + i;
                    break;
                case 3:
                    i2 = i3 * 53;
                    i = f4.a(z6.b(t, j));
                    i3 = i2 + i;
                    break;
                case 4:
                    i2 = i3 * 53;
                    i = z6.a(t, j);
                    i3 = i2 + i;
                    break;
                case 5:
                    i2 = i3 * 53;
                    i = f4.a(z6.b(t, j));
                    i3 = i2 + i;
                    break;
                case 6:
                    i2 = i3 * 53;
                    i = z6.a(t, j);
                    i3 = i2 + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    i = f4.a(z6.c(t, j));
                    i3 = i2 + i;
                    break;
                case 8:
                    i2 = i3 * 53;
                    i = ((String) z6.f(t, j)).hashCode();
                    i3 = i2 + i;
                    break;
                case 9:
                    Object f = z6.f(t, j);
                    if (f != null) {
                        i6 = f.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 10:
                    i2 = i3 * 53;
                    i = z6.f(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 11:
                    i2 = i3 * 53;
                    i = z6.a(t, j);
                    i3 = i2 + i;
                    break;
                case 12:
                    i2 = i3 * 53;
                    i = z6.a(t, j);
                    i3 = i2 + i;
                    break;
                case 13:
                    i2 = i3 * 53;
                    i = z6.a(t, j);
                    i3 = i2 + i;
                    break;
                case 14:
                    i2 = i3 * 53;
                    i = f4.a(z6.b(t, j));
                    i3 = i2 + i;
                    break;
                case 15:
                    i2 = i3 * 53;
                    i = z6.a(t, j);
                    i3 = i2 + i;
                    break;
                case 16:
                    i2 = i3 * 53;
                    i = f4.a(z6.b(t, j));
                    i3 = i2 + i;
                    break;
                case 17:
                    Object f2 = z6.f(t, j);
                    if (f2 != null) {
                        i6 = f2.hashCode();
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
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i2 = i3 * 53;
                    i = z6.f(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 50:
                    i2 = i3 * 53;
                    i = z6.f(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 51:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = f4.a(Double.doubleToLongBits(b(t, j)));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = Float.floatToIntBits(c(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = f4.a(e(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = f4.a(e(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = f4.a(e(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = f4.a(f(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = ((String) z6.f(t, j)).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = z6.f(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = z6.f(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = f4.a(e(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = f4.a(e(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (a((p5<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = z6.f(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i3 * 53) + this.o.b(t).hashCode();
        return this.f ? (hashCode * 53) + this.p.a(t).hashCode() : hashCode;
    }

    private final void a(T t, T t2, int i) {
        long d2 = d(i) & 1048575;
        if (a((p5<T>) t2, i)) {
            Object f = z6.f(t, d2);
            Object f2 = z6.f(t2, d2);
            if (f != null && f2 != null) {
                z6.a(t, d2, f4.a(f, f2));
                b((p5<T>) t, i);
            } else if (f2 != null) {
                z6.a(t, d2, f2);
                b((p5<T>) t, i);
            }
        }
    }

    private static <UT, UB> int a(t6<UT, UB> t6Var, T t) {
        return t6Var.f(t6Var.b(t));
    }

    private static List<?> a(Object obj, long j) {
        return (List) z6.f(obj, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0a2b  */
    @Override // com.google.android.gms.internal.measurement.b6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(T r14, com.google.android.gms.internal.measurement.o7 r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.p5.a(java.lang.Object, com.google.android.gms.internal.measurement.o7):void");
    }

    private final Object b(int i) {
        return this.f6283b[(i / 3) << 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14, types: [com.google.android.gms.internal.measurement.b6] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.android.gms.internal.measurement.b6] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.google.android.gms.internal.measurement.b6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(T r14) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.p5.b(java.lang.Object):boolean");
    }

    private static <T> double b(T t, long j) {
        return ((Double) z6.f(t, j)).doubleValue();
    }

    private final void b(T t, int i) {
        if (!this.h) {
            int e = e(i);
            long j = e & 1048575;
            z6.a((Object) t, j, z6.a(t, j) | (1 << (e >>> 20)));
        }
    }

    private final void b(T t, int i, int i2) {
        z6.a((Object) t, e(i2) & 1048575, i);
    }

    private final int b(int i, int i2) {
        int length = (this.f6282a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.f6282a[i4];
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

    private final int d(int i) {
        return this.f6282a[i + 1];
    }

    private static <T> int d(T t, long j) {
        return ((Integer) z6.f(t, j)).intValue();
    }

    private final <K, V> void a(o7 o7Var, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            o7Var.a(i, this.q.e(b(i2)), this.q.d(obj));
        }
    }

    private static <UT, UB> void a(t6<UT, UB> t6Var, T t, o7 o7Var) throws IOException {
        t6Var.a((t6<UT, UB>) t6Var.b(t), o7Var);
    }

    @Override // com.google.android.gms.internal.measurement.b6
    public final void a(T t, c6 c6Var, q3 q3Var) throws IOException {
        if (q3Var != null) {
            t6 t6Var = this.o;
            s3<?> s3Var = this.p;
            w3<?> w3Var = null;
            Object obj = null;
            while (true) {
                try {
                    int zza = c6Var.zza();
                    int g = g(zza);
                    if (g >= 0) {
                        int d2 = d(g);
                        switch ((267386880 & d2) >>> 20) {
                            case 0:
                                z6.a(t, d2 & 1048575, c6Var.d());
                                b((p5<T>) t, g);
                                break;
                            case 1:
                                z6.a((Object) t, d2 & 1048575, c6Var.e());
                                b((p5<T>) t, g);
                                break;
                            case 2:
                                z6.a((Object) t, d2 & 1048575, c6Var.p());
                                b((p5<T>) t, g);
                                break;
                            case 3:
                                z6.a((Object) t, d2 & 1048575, c6Var.o());
                                b((p5<T>) t, g);
                                break;
                            case 4:
                                z6.a((Object) t, d2 & 1048575, c6Var.m());
                                b((p5<T>) t, g);
                                break;
                            case 5:
                                z6.a((Object) t, d2 & 1048575, c6Var.n());
                                b((p5<T>) t, g);
                                break;
                            case 6:
                                z6.a((Object) t, d2 & 1048575, c6Var.w());
                                b((p5<T>) t, g);
                                break;
                            case 7:
                                z6.a(t, d2 & 1048575, c6Var.x());
                                b((p5<T>) t, g);
                                break;
                            case 8:
                                a(t, d2, c6Var);
                                b((p5<T>) t, g);
                                break;
                            case 9:
                                if (a((p5<T>) t, g)) {
                                    long j = d2 & 1048575;
                                    z6.a(t, j, f4.a(z6.f(t, j), c6Var.a(a(g), q3Var)));
                                    break;
                                } else {
                                    z6.a(t, d2 & 1048575, c6Var.a(a(g), q3Var));
                                    b((p5<T>) t, g);
                                    break;
                                }
                            case 10:
                                z6.a(t, d2 & 1048575, c6Var.f());
                                b((p5<T>) t, g);
                                break;
                            case 11:
                                z6.a((Object) t, d2 & 1048575, c6Var.s());
                                b((p5<T>) t, g);
                                break;
                            case 12:
                                int r2 = c6Var.r();
                                k4 c2 = c(g);
                                if (c2 != null && !c2.zza(r2)) {
                                    obj = d6.a(zza, r2, obj, t6Var);
                                    break;
                                }
                                z6.a((Object) t, d2 & 1048575, r2);
                                b((p5<T>) t, g);
                                break;
                            case 13:
                                z6.a((Object) t, d2 & 1048575, c6Var.a());
                                b((p5<T>) t, g);
                                break;
                            case 14:
                                z6.a((Object) t, d2 & 1048575, c6Var.b());
                                b((p5<T>) t, g);
                                break;
                            case 15:
                                z6.a((Object) t, d2 & 1048575, c6Var.t());
                                b((p5<T>) t, g);
                                break;
                            case 16:
                                z6.a((Object) t, d2 & 1048575, c6Var.u());
                                b((p5<T>) t, g);
                                break;
                            case 17:
                                if (a((p5<T>) t, g)) {
                                    long j2 = d2 & 1048575;
                                    z6.a(t, j2, f4.a(z6.f(t, j2), c6Var.b(a(g), q3Var)));
                                    break;
                                } else {
                                    z6.a(t, d2 & 1048575, c6Var.b(a(g), q3Var));
                                    b((p5<T>) t, g);
                                    break;
                                }
                            case 18:
                                c6Var.g(this.n.a(t, d2 & 1048575));
                                break;
                            case 19:
                                c6Var.m(this.n.a(t, d2 & 1048575));
                                break;
                            case 20:
                                c6Var.q(this.n.a(t, d2 & 1048575));
                                break;
                            case 21:
                                c6Var.k(this.n.a(t, d2 & 1048575));
                                break;
                            case 22:
                                c6Var.o(this.n.a(t, d2 & 1048575));
                                break;
                            case 23:
                                c6Var.e(this.n.a(t, d2 & 1048575));
                                break;
                            case 24:
                                c6Var.b(this.n.a(t, d2 & 1048575));
                                break;
                            case 25:
                                c6Var.a(this.n.a(t, d2 & 1048575));
                                break;
                            case 26:
                                if (f(d2)) {
                                    c6Var.f(this.n.a(t, d2 & 1048575));
                                    break;
                                } else {
                                    c6Var.h(this.n.a(t, d2 & 1048575));
                                    break;
                                }
                            case 27:
                                c6Var.b(this.n.a(t, d2 & 1048575), a(g), q3Var);
                                break;
                            case 28:
                                c6Var.l(this.n.a(t, d2 & 1048575));
                                break;
                            case 29:
                                c6Var.j(this.n.a(t, d2 & 1048575));
                                break;
                            case 30:
                                List<Integer> a2 = this.n.a(t, d2 & 1048575);
                                c6Var.p(a2);
                                obj = d6.a(zza, a2, c(g), obj, t6Var);
                                break;
                            case 31:
                                c6Var.n(this.n.a(t, d2 & 1048575));
                                break;
                            case 32:
                                c6Var.d(this.n.a(t, d2 & 1048575));
                                break;
                            case 33:
                                c6Var.c(this.n.a(t, d2 & 1048575));
                                break;
                            case 34:
                                c6Var.i(this.n.a(t, d2 & 1048575));
                                break;
                            case 35:
                                c6Var.g(this.n.a(t, d2 & 1048575));
                                break;
                            case 36:
                                c6Var.m(this.n.a(t, d2 & 1048575));
                                break;
                            case 37:
                                c6Var.q(this.n.a(t, d2 & 1048575));
                                break;
                            case 38:
                                c6Var.k(this.n.a(t, d2 & 1048575));
                                break;
                            case 39:
                                c6Var.o(this.n.a(t, d2 & 1048575));
                                break;
                            case 40:
                                c6Var.e(this.n.a(t, d2 & 1048575));
                                break;
                            case 41:
                                c6Var.b(this.n.a(t, d2 & 1048575));
                                break;
                            case 42:
                                c6Var.a(this.n.a(t, d2 & 1048575));
                                break;
                            case 43:
                                c6Var.j(this.n.a(t, d2 & 1048575));
                                break;
                            case 44:
                                List<Integer> a3 = this.n.a(t, d2 & 1048575);
                                c6Var.p(a3);
                                obj = d6.a(zza, a3, c(g), obj, t6Var);
                                break;
                            case 45:
                                c6Var.n(this.n.a(t, d2 & 1048575));
                                break;
                            case 46:
                                c6Var.d(this.n.a(t, d2 & 1048575));
                                break;
                            case 47:
                                c6Var.c(this.n.a(t, d2 & 1048575));
                                break;
                            case 48:
                                c6Var.i(this.n.a(t, d2 & 1048575));
                                break;
                            case 49:
                                c6Var.a(this.n.a(t, d2 & 1048575), a(g), q3Var);
                                break;
                            case 50:
                                Object b2 = b(g);
                                long d3 = d(g) & 1048575;
                                Object f = z6.f(t, d3);
                                if (f == null) {
                                    f = this.q.f(b2);
                                    z6.a(t, d3, f);
                                } else if (this.q.c(f)) {
                                    Object f2 = this.q.f(b2);
                                    this.q.a(f2, f);
                                    z6.a(t, d3, f2);
                                    f = f2;
                                }
                                c6Var.a(this.q.a(f), this.q.e(b2), q3Var);
                                break;
                            case 51:
                                z6.a(t, d2 & 1048575, Double.valueOf(c6Var.d()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 52:
                                z6.a(t, d2 & 1048575, Float.valueOf(c6Var.e()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 53:
                                z6.a(t, d2 & 1048575, Long.valueOf(c6Var.p()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 54:
                                z6.a(t, d2 & 1048575, Long.valueOf(c6Var.o()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 55:
                                z6.a(t, d2 & 1048575, Integer.valueOf(c6Var.m()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 56:
                                z6.a(t, d2 & 1048575, Long.valueOf(c6Var.n()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 57:
                                z6.a(t, d2 & 1048575, Integer.valueOf(c6Var.w()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 58:
                                z6.a(t, d2 & 1048575, Boolean.valueOf(c6Var.x()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 59:
                                a(t, d2, c6Var);
                                b((p5<T>) t, zza, g);
                                break;
                            case 60:
                                if (a((p5<T>) t, zza, g)) {
                                    long j3 = d2 & 1048575;
                                    z6.a(t, j3, f4.a(z6.f(t, j3), c6Var.a(a(g), q3Var)));
                                } else {
                                    z6.a(t, d2 & 1048575, c6Var.a(a(g), q3Var));
                                    b((p5<T>) t, g);
                                }
                                b((p5<T>) t, zza, g);
                                break;
                            case 61:
                                z6.a(t, d2 & 1048575, c6Var.f());
                                b((p5<T>) t, zza, g);
                                break;
                            case 62:
                                z6.a(t, d2 & 1048575, Integer.valueOf(c6Var.s()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 63:
                                int r3 = c6Var.r();
                                k4 c3 = c(g);
                                if (c3 != null && !c3.zza(r3)) {
                                    obj = d6.a(zza, r3, obj, t6Var);
                                    break;
                                }
                                z6.a(t, d2 & 1048575, Integer.valueOf(r3));
                                b((p5<T>) t, zza, g);
                                break;
                            case 64:
                                z6.a(t, d2 & 1048575, Integer.valueOf(c6Var.a()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 65:
                                z6.a(t, d2 & 1048575, Long.valueOf(c6Var.b()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 66:
                                z6.a(t, d2 & 1048575, Integer.valueOf(c6Var.t()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 67:
                                z6.a(t, d2 & 1048575, Long.valueOf(c6Var.u()));
                                b((p5<T>) t, zza, g);
                                break;
                            case 68:
                                z6.a(t, d2 & 1048575, c6Var.b(a(g), q3Var));
                                b((p5<T>) t, zza, g);
                                break;
                            default:
                                if (obj == null) {
                                    try {
                                        obj = t6Var.a();
                                    } catch (zzfn unused) {
                                        t6Var.a(c6Var);
                                        if (obj == null) {
                                            obj = t6Var.c(t);
                                        }
                                        if (t6Var.a((t6) obj, c6Var)) {
                                            break;
                                        } else {
                                            for (int i = this.k; i < this.l; i++) {
                                                obj = a((Object) t, this.j[i], (int) obj, (t6<UT, int>) t6Var);
                                            }
                                            if (obj != null) {
                                                t6Var.b((Object) t, (T) obj);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                                if (t6Var.a((t6) obj, c6Var)) {
                                    break;
                                } else {
                                    for (int i2 = this.k; i2 < this.l; i2++) {
                                        obj = a((Object) t, this.j[i2], (int) obj, (t6<UT, int>) t6Var);
                                    }
                                    if (obj != null) {
                                        t6Var.b((Object) t, (T) obj);
                                        return;
                                    }
                                    return;
                                }
                        }
                    } else if (zza == Integer.MAX_VALUE) {
                        for (int i3 = this.k; i3 < this.l; i3++) {
                            obj = a((Object) t, this.j[i3], (int) obj, (t6<UT, int>) t6Var);
                        }
                        if (obj != null) {
                            t6Var.b((Object) t, (T) obj);
                            return;
                        }
                        return;
                    } else {
                        Object a4 = !this.f ? null : s3Var.a(q3Var, this.e, zza);
                        if (a4 != null) {
                            if (w3Var == null) {
                                w3Var = s3Var.b(t);
                            }
                            obj = s3Var.a(c6Var, a4, q3Var, w3Var, obj, t6Var);
                            w3Var = w3Var;
                        } else {
                            t6Var.a(c6Var);
                            if (obj == null) {
                                obj = t6Var.c(t);
                            }
                            if (!t6Var.a((t6) obj, c6Var)) {
                                for (int i4 = this.k; i4 < this.l; i4++) {
                                    obj = a((Object) t, this.j[i4], (int) obj, (t6<UT, int>) t6Var);
                                }
                                if (obj != null) {
                                    t6Var.b((Object) t, (T) obj);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                } catch (Throwable th) {
                    for (int i5 = this.k; i5 < this.l; i5++) {
                        obj = a((Object) t, this.j[i5], (int) obj, (t6<UT, int>) t6Var);
                    }
                    if (obj != null) {
                        t6Var.b((Object) t, (T) obj);
                    }
                    throw th;
                }
            }
        } else {
            throw new NullPointerException();
        }
    }

    private static int a(byte[] bArr, int i, int i2, zzim zzimVar, Class<?> cls, u2 u2Var) throws IOException {
        switch (o5.f6279a[zzimVar.ordinal()]) {
            case 1:
                int b2 = r2.b(bArr, i, u2Var);
                u2Var.f6330c = Boolean.valueOf(u2Var.f6329b != 0);
                return b2;
            case 2:
                return r2.e(bArr, i, u2Var);
            case 3:
                u2Var.f6330c = Double.valueOf(r2.c(bArr, i));
                return i + 8;
            case 4:
            case 5:
                u2Var.f6330c = Integer.valueOf(r2.a(bArr, i));
                return i + 4;
            case 6:
            case 7:
                u2Var.f6330c = Long.valueOf(r2.b(bArr, i));
                return i + 8;
            case 8:
                u2Var.f6330c = Float.valueOf(r2.d(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int a2 = r2.a(bArr, i, u2Var);
                u2Var.f6330c = Integer.valueOf(u2Var.f6328a);
                return a2;
            case 12:
            case 13:
                int b3 = r2.b(bArr, i, u2Var);
                u2Var.f6330c = Long.valueOf(u2Var.f6329b);
                return b3;
            case 14:
                return r2.a(w5.a().a((Class) cls), bArr, i, i2, u2Var);
            case 15:
                int a3 = r2.a(bArr, i, u2Var);
                u2Var.f6330c = Integer.valueOf(h3.e(u2Var.f6328a));
                return a3;
            case 16:
                int b4 = r2.b(bArr, i, u2Var);
                u2Var.f6330c = Long.valueOf(h3.a(u2Var.f6329b));
                return b4;
            case 17:
                return r2.d(bArr, i, u2Var);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01eb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x0236 -> B:113:0x0237). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x016e -> B:64:0x016f). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x01e8 -> B:93:0x01e9). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int a(T r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, long r25, int r27, long r28, com.google.android.gms.internal.measurement.u2 r30) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1128
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.p5.a(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.measurement.u2):int");
    }

    private final <K, V> int a(T t, byte[] bArr, int i, int i2, int i3, long j, u2 u2Var) throws IOException {
        Unsafe unsafe = s;
        Object b2 = b(i3);
        Object object = unsafe.getObject(t, j);
        if (this.q.c(object)) {
            Object f = this.q.f(b2);
            this.q.a(f, object);
            unsafe.putObject(t, j, f);
            object = f;
        }
        d5<?, ?> e = this.q.e(b2);
        Map<?, ?> a2 = this.q.a(object);
        int a3 = r2.a(bArr, i, u2Var);
        int i4 = u2Var.f6328a;
        if (i4 < 0 || i4 > i2 - a3) {
            throw zzfo.a();
        }
        int i5 = i4 + a3;
        Object obj = (K) e.f6190b;
        Object obj2 = (V) e.f6192d;
        while (a3 < i5) {
            int i6 = a3 + 1;
            int i7 = bArr[a3];
            if (i7 < 0) {
                i6 = r2.a(i7, bArr, i6, u2Var);
                i7 = u2Var.f6328a;
            }
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i8 != 1) {
                if (i8 == 2 && i9 == e.f6191c.zzb()) {
                    a3 = a(bArr, i6, i2, e.f6191c, e.f6192d.getClass(), u2Var);
                    obj2 = (V) u2Var.f6330c;
                }
                a3 = r2.a(i7, bArr, i6, i2, u2Var);
            } else if (i9 == e.f6189a.zzb()) {
                a3 = a(bArr, i6, i2, e.f6189a, (Class<?>) null, u2Var);
                obj = (K) u2Var.f6330c;
            } else {
                a3 = r2.a(i7, bArr, i6, i2, u2Var);
            }
        }
        if (a3 == i5) {
            a2.put(obj, obj2);
            return i5;
        }
        throw zzfo.g();
    }

    private final int a(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, u2 u2Var) throws IOException {
        int i9;
        Unsafe unsafe = s;
        long j2 = this.f6282a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(r2.c(bArr, i)));
                    i9 = i + 8;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(r2.d(bArr, i)));
                    i9 = i + 4;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 53:
            case 54:
                if (i5 == 0) {
                    i9 = r2.b(bArr, i, u2Var);
                    unsafe.putObject(t, j, Long.valueOf(u2Var.f6329b));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 55:
            case 62:
                if (i5 == 0) {
                    i9 = r2.a(bArr, i, u2Var);
                    unsafe.putObject(t, j, Integer.valueOf(u2Var.f6328a));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(r2.b(bArr, i)));
                    i9 = i + 8;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(r2.a(bArr, i)));
                    i9 = i + 4;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 58:
                if (i5 == 0) {
                    i9 = r2.b(bArr, i, u2Var);
                    unsafe.putObject(t, j, Boolean.valueOf(u2Var.f6329b != 0));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 59:
                if (i5 == 2) {
                    int a2 = r2.a(bArr, i, u2Var);
                    int i10 = u2Var.f6328a;
                    if (i10 == 0) {
                        unsafe.putObject(t, j, "");
                    } else if ((i6 & 536870912) == 0 || c7.a(bArr, a2, a2 + i10)) {
                        unsafe.putObject(t, j, new String(bArr, a2, i10, f4.f6199a));
                        a2 += i10;
                    } else {
                        throw zzfo.h();
                    }
                    unsafe.putInt(t, j2, i4);
                    return a2;
                }
                return i;
            case 60:
                if (i5 == 2) {
                    int a3 = r2.a(a(i8), bArr, i, i2, u2Var);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, u2Var.f6330c);
                    } else {
                        unsafe.putObject(t, j, f4.a(object, u2Var.f6330c));
                    }
                    unsafe.putInt(t, j2, i4);
                    return a3;
                }
                return i;
            case 61:
                if (i5 == 2) {
                    i9 = r2.e(bArr, i, u2Var);
                    unsafe.putObject(t, j, u2Var.f6330c);
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 63:
                if (i5 == 0) {
                    int a4 = r2.a(bArr, i, u2Var);
                    int i11 = u2Var.f6328a;
                    k4 c2 = c(i8);
                    if (c2 == null || c2.zza(i11)) {
                        unsafe.putObject(t, j, Integer.valueOf(i11));
                        i9 = a4;
                        unsafe.putInt(t, j2, i4);
                        return i9;
                    }
                    e(t).a(i3, Long.valueOf(i11));
                    return a4;
                }
                return i;
            case 66:
                if (i5 == 0) {
                    i9 = r2.a(bArr, i, u2Var);
                    unsafe.putObject(t, j, Integer.valueOf(h3.e(u2Var.f6328a)));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 67:
                if (i5 == 0) {
                    i9 = r2.b(bArr, i, u2Var);
                    unsafe.putObject(t, j, Long.valueOf(h3.a(u2Var.f6329b)));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 68:
                if (i5 == 3) {
                    i9 = r2.a(a(i8), bArr, i, i2, (i3 & (-8)) | 4, u2Var);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, u2Var.f6330c);
                    } else {
                        unsafe.putObject(t, j, f4.a(object2, u2Var.f6330c));
                    }
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            default:
                return i;
        }
    }

    private final b6 a(int i) {
        int i2 = (i / 3) << 1;
        b6 b6Var = (b6) this.f6283b[i2];
        if (b6Var != null) {
            return b6Var;
        }
        b6<T> a2 = w5.a().a((Class) ((Class) this.f6283b[i2 + 1]));
        this.f6283b[i2] = a2;
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int a(T t, byte[] bArr, int i, int i2, int i3, u2 u2Var) throws IOException {
        int i4;
        T t2;
        p5<T> p5Var;
        int i5;
        int i6;
        int i7;
        byte b2;
        int i8;
        int i9;
        p5<T> p5Var2 = this;
        T t3 = t;
        byte[] bArr2 = bArr;
        int i10 = i2;
        int i11 = i3;
        u2 u2Var2 = u2Var;
        Unsafe unsafe = s;
        int i12 = i;
        int i13 = -1;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = -1;
        while (true) {
            if (i12 < i10) {
                int i18 = i12 + 1;
                byte b3 = bArr2[i12];
                if (b3 < 0) {
                    i8 = r2.a(b3, bArr2, i18, u2Var2);
                    b2 = u2Var2.f6328a;
                } else {
                    b2 = b3;
                    i8 = i18;
                }
                int i19 = b2 >>> 3;
                int i20 = b2 & 7;
                if (i19 > i13) {
                    i9 = p5Var2.a(i19, i14 / 3);
                } else {
                    i9 = p5Var2.g(i19);
                }
                if (i9 == -1) {
                    i13 = i19;
                    i12 = i8;
                    i16 = i16;
                    i17 = i17;
                    unsafe = unsafe;
                    i4 = i11;
                    i14 = 0;
                    i15 = b2;
                } else {
                    int[] iArr = p5Var2.f6282a;
                    int i21 = iArr[i9 + 1];
                    int i22 = (i21 & 267386880) >>> 20;
                    long j = i21 & 1048575;
                    if (i22 <= 17) {
                        int i23 = iArr[i9 + 2];
                        int i24 = 1 << (i23 >>> 20);
                        int i25 = i23 & 1048575;
                        if (i25 != i17) {
                            if (i17 != -1) {
                                unsafe.putInt(t3, i17, i16);
                            }
                            i16 = unsafe.getInt(t3, i25);
                            i17 = i25;
                        }
                        switch (i22) {
                            case 0:
                                i14 = i9;
                                i13 = i19;
                                i17 = i17;
                                i15 = b2;
                                bArr2 = bArr;
                                u2Var2 = u2Var;
                                i12 = i8;
                                if (i20 == 1) {
                                    z6.a(t3, j, r2.c(bArr2, i12));
                                    i12 += 8;
                                    i16 |= i24;
                                    i10 = i2;
                                    i11 = i3;
                                    break;
                                } else {
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 1:
                                i14 = i9;
                                i13 = i19;
                                i17 = i17;
                                i15 = b2;
                                bArr2 = bArr;
                                u2Var2 = u2Var;
                                i12 = i8;
                                if (i20 == 5) {
                                    z6.a((Object) t3, j, r2.d(bArr2, i12));
                                    i12 += 4;
                                    i16 |= i24;
                                    i10 = i2;
                                    i11 = i3;
                                    break;
                                } else {
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 2:
                            case 3:
                                i14 = i9;
                                i13 = i19;
                                i17 = i17;
                                i15 = b2;
                                bArr2 = bArr;
                                i12 = i8;
                                if (i20 == 0) {
                                    int b4 = r2.b(bArr2, i12, u2Var);
                                    unsafe.putLong(t, j, u2Var.f6329b);
                                    i16 |= i24;
                                    i12 = b4;
                                    i15 = i15;
                                    i14 = i14;
                                    i13 = i13;
                                    u2Var2 = u2Var;
                                    i17 = i17;
                                    i10 = i2;
                                    i11 = i3;
                                    break;
                                } else {
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 4:
                            case 11:
                                i14 = i9;
                                i13 = i19;
                                i17 = i17;
                                i15 = b2;
                                bArr2 = bArr;
                                u2Var2 = u2Var;
                                i12 = i8;
                                if (i20 == 0) {
                                    i12 = r2.a(bArr2, i12, u2Var2);
                                    unsafe.putInt(t3, j, u2Var2.f6328a);
                                    i16 |= i24;
                                    i10 = i2;
                                    i11 = i3;
                                    break;
                                } else {
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 5:
                            case 14:
                                i14 = i9;
                                i13 = i19;
                                i15 = b2;
                                bArr2 = bArr;
                                u2Var2 = u2Var;
                                if (i20 == 1) {
                                    i17 = i17;
                                    i12 = i8;
                                    unsafe.putLong(t, j, r2.b(bArr2, i8));
                                    i12 += 8;
                                    i16 |= i24;
                                    i10 = i2;
                                    i11 = i3;
                                    break;
                                } else {
                                    i17 = i17;
                                    i12 = i8;
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 6:
                            case 13:
                                i10 = i2;
                                i14 = i9;
                                i13 = i19;
                                i15 = b2;
                                bArr2 = bArr;
                                u2Var2 = u2Var;
                                if (i20 == 5) {
                                    unsafe.putInt(t3, j, r2.a(bArr2, i8));
                                    i12 = i8 + 4;
                                    i16 |= i24;
                                    i11 = i3;
                                    break;
                                } else {
                                    i17 = i17;
                                    i12 = i8;
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 7:
                                i10 = i2;
                                i14 = i9;
                                i13 = i19;
                                i15 = b2;
                                bArr2 = bArr;
                                u2Var2 = u2Var;
                                if (i20 == 0) {
                                    int b5 = r2.b(bArr2, i8, u2Var2);
                                    z6.a(t3, j, u2Var2.f6329b != 0);
                                    i16 |= i24;
                                    i12 = b5;
                                    i11 = i3;
                                    break;
                                } else {
                                    i17 = i17;
                                    i12 = i8;
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 8:
                                i10 = i2;
                                i14 = i9;
                                i13 = i19;
                                i15 = b2;
                                bArr2 = bArr;
                                u2Var2 = u2Var;
                                if (i20 == 2) {
                                    if ((i21 & 536870912) == 0) {
                                        i12 = r2.c(bArr2, i8, u2Var2);
                                    } else {
                                        i12 = r2.d(bArr2, i8, u2Var2);
                                    }
                                    unsafe.putObject(t3, j, u2Var2.f6330c);
                                    i16 |= i24;
                                    i11 = i3;
                                    break;
                                } else {
                                    i17 = i17;
                                    i12 = i8;
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 9:
                                i14 = i9;
                                i13 = i19;
                                i15 = b2;
                                bArr2 = bArr;
                                u2Var2 = u2Var;
                                if (i20 == 2) {
                                    i10 = i2;
                                    i12 = r2.a(p5Var2.a(i14), bArr2, i8, i10, u2Var2);
                                    if ((i16 & i24) == 0) {
                                        unsafe.putObject(t3, j, u2Var2.f6330c);
                                    } else {
                                        unsafe.putObject(t3, j, f4.a(unsafe.getObject(t3, j), u2Var2.f6330c));
                                    }
                                    i16 |= i24;
                                    i11 = i3;
                                    break;
                                } else {
                                    i17 = i17;
                                    i12 = i8;
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 10:
                                i14 = i9;
                                i13 = i19;
                                i15 = b2;
                                bArr2 = bArr;
                                u2Var2 = u2Var;
                                if (i20 == 2) {
                                    i12 = r2.e(bArr2, i8, u2Var2);
                                    unsafe.putObject(t3, j, u2Var2.f6330c);
                                    i16 |= i24;
                                    i10 = i2;
                                    i11 = i3;
                                    break;
                                } else {
                                    i17 = i17;
                                    i12 = i8;
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 12:
                                i14 = i9;
                                i13 = i19;
                                i15 = b2;
                                bArr2 = bArr;
                                u2Var2 = u2Var;
                                if (i20 != 0) {
                                    i17 = i17;
                                    i12 = i8;
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                } else {
                                    i12 = r2.a(bArr2, i8, u2Var2);
                                    int i26 = u2Var2.f6328a;
                                    k4 c2 = p5Var2.c(i14);
                                    if (c2 == null || c2.zza(i26)) {
                                        unsafe.putInt(t3, j, i26);
                                        i16 |= i24;
                                        i10 = i2;
                                        i11 = i3;
                                        break;
                                    } else {
                                        e(t).a(i15, Long.valueOf(i26));
                                        i10 = i2;
                                        i11 = i3;
                                    }
                                }
                                break;
                            case 15:
                                i14 = i9;
                                i13 = i19;
                                i15 = b2;
                                bArr2 = bArr;
                                u2Var2 = u2Var;
                                if (i20 == 0) {
                                    i12 = r2.a(bArr2, i8, u2Var2);
                                    unsafe.putInt(t3, j, h3.e(u2Var2.f6328a));
                                    i16 |= i24;
                                    i10 = i2;
                                    i11 = i3;
                                    break;
                                } else {
                                    i17 = i17;
                                    i12 = i8;
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 16:
                                i14 = i9;
                                i13 = i19;
                                i15 = b2;
                                if (i20 == 0) {
                                    bArr2 = bArr;
                                    int b6 = r2.b(bArr2, i8, u2Var);
                                    u2Var2 = u2Var;
                                    unsafe.putLong(t, j, h3.a(u2Var.f6329b));
                                    i16 |= i24;
                                    i12 = b6;
                                    i10 = i2;
                                    i11 = i3;
                                    break;
                                } else {
                                    i17 = i17;
                                    i12 = i8;
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            case 17:
                                if (i20 == 3) {
                                    i12 = r2.a(p5Var2.a(i9), bArr, i8, i2, (i19 << 3) | 4, u2Var);
                                    if ((i16 & i24) == 0) {
                                        u2Var2 = u2Var;
                                        unsafe.putObject(t3, j, u2Var2.f6330c);
                                    } else {
                                        u2Var2 = u2Var;
                                        unsafe.putObject(t3, j, f4.a(unsafe.getObject(t3, j), u2Var2.f6330c));
                                    }
                                    i16 |= i24;
                                    bArr2 = bArr;
                                    i10 = i2;
                                    i15 = b2;
                                    i14 = i9;
                                    i13 = i19;
                                    i11 = i3;
                                    break;
                                } else {
                                    i14 = i9;
                                    i13 = i19;
                                    i15 = b2;
                                    i17 = i17;
                                    i12 = i8;
                                    i16 = i16;
                                    unsafe = unsafe;
                                    i4 = i3;
                                    break;
                                }
                            default:
                                i14 = i9;
                                i13 = i19;
                                i17 = i17;
                                i15 = b2;
                                i12 = i8;
                                i16 = i16;
                                unsafe = unsafe;
                                i4 = i3;
                                break;
                        }
                    } else {
                        i17 = i17;
                        bArr2 = bArr;
                        if (i22 != 27) {
                            i16 = i16;
                            if (i22 <= 49) {
                                i13 = i19;
                                i15 = b2;
                                i14 = i9;
                                unsafe = unsafe;
                                i12 = a((p5<T>) t, bArr, i8, i2, b2, i19, i20, i9, i21, i22, j, u2Var);
                                if (i12 != i8) {
                                    p5Var2 = this;
                                    t3 = t;
                                    bArr2 = bArr;
                                    i10 = i2;
                                    i11 = i3;
                                    u2Var2 = u2Var;
                                    i17 = i17;
                                    i16 = i16;
                                }
                                i4 = i3;
                            } else {
                                i13 = i19;
                                i12 = i8;
                                i15 = b2;
                                i14 = i9;
                                unsafe = unsafe;
                                if (i22 != 50) {
                                    i12 = a((p5<T>) t, bArr, i12, i2, i15, i13, i20, i21, i22, j, i14, u2Var);
                                    if (i12 != i12) {
                                        i13 = i13;
                                        p5Var2 = this;
                                        t3 = t;
                                        bArr2 = bArr;
                                        i10 = i2;
                                        i11 = i3;
                                        u2Var2 = u2Var;
                                        i15 = i15;
                                    }
                                } else if (i20 == 2) {
                                    i12 = a((p5<T>) t, bArr, i12, i2, i14, j, u2Var);
                                    if (i12 != i12) {
                                        p5Var2 = this;
                                        t3 = t;
                                        bArr2 = bArr;
                                        i10 = i2;
                                        i11 = i3;
                                        u2Var2 = u2Var;
                                        i17 = i17;
                                        i16 = i16;
                                    }
                                }
                                i4 = i3;
                            }
                        } else if (i20 == 2) {
                            l4 l4Var = (l4) unsafe.getObject(t3, j);
                            if (!l4Var.zza()) {
                                int size = l4Var.size();
                                l4Var = l4Var.zza(size == 0 ? 10 : size << 1);
                                unsafe.putObject(t3, j, l4Var);
                            }
                            i12 = r2.a(p5Var2.a(i9), b2, bArr, i8, i2, l4Var, u2Var);
                            i11 = i3;
                            i13 = i19;
                            i15 = b2;
                            i14 = i9;
                            u2Var2 = u2Var2;
                            i17 = i17;
                            i16 = i16;
                            i10 = i2;
                        } else {
                            i16 = i16;
                            i13 = i19;
                            i12 = i8;
                            i15 = b2;
                            i14 = i9;
                            unsafe = unsafe;
                        }
                        i4 = i3;
                    }
                }
                if (i15 != i4 || i4 == 0) {
                    if (this.f) {
                        u2Var2 = u2Var;
                        if (u2Var2.f6331d != q3.a()) {
                            i13 = i13;
                            if (u2Var2.f6331d.a(this.e, i13) == null) {
                                i12 = r2.a(i15, bArr, i12, i2, e(t), u2Var);
                                t3 = t;
                                bArr2 = bArr;
                                i10 = i2;
                                i11 = i4;
                                i15 = i15;
                                p5Var2 = this;
                            } else {
                                d4.d dVar = (d4.d) t;
                                dVar.zza();
                                w3<d4.c> w3Var = dVar.zzc;
                                throw new NoSuchMethodError();
                            }
                        } else {
                            t3 = t;
                        }
                    } else {
                        t3 = t;
                        u2Var2 = u2Var;
                    }
                    i12 = r2.a(i15, bArr, i12, i2, e(t), u2Var);
                    bArr2 = bArr;
                    i10 = i2;
                    i15 = i15;
                    p5Var2 = this;
                    i13 = i13;
                    i17 = i17;
                    i14 = i14;
                    unsafe = unsafe;
                    i11 = i4;
                    i16 = i16;
                } else {
                    i7 = -1;
                    p5Var = this;
                    t2 = t;
                    i15 = i15;
                    i5 = i17;
                    i6 = i16;
                }
            } else {
                unsafe = unsafe;
                i4 = i11;
                t2 = t3;
                p5Var = p5Var2;
                i12 = i12;
                i5 = i17;
                i6 = i16;
                i7 = -1;
            }
        }
        if (i5 != i7) {
            unsafe.putInt(t2, i5, i6);
        }
        v6 v6Var = null;
        for (int i27 = p5Var.k; i27 < p5Var.l; i27++) {
            v6Var = (v6) p5Var.a((Object) t2, p5Var.j[i27], (int) v6Var, (t6<UT, int>) p5Var.o);
        }
        if (v6Var != null) {
            p5Var.o.b((Object) t2, (T) v6Var);
        }
        if (i4 == 0) {
            if (i12 != i2) {
                throw zzfo.g();
            }
        } else if (i12 > i2 || i15 != i4) {
            throw zzfo.g();
        }
        return i12;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01e2, code lost:
        if (r0 == r8) goto L_0x0230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x020f, code lost:
        if (r0 == r15) goto L_0x0230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x022e, code lost:
        if (r0 == r15) goto L_0x0230;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    @Override // com.google.android.gms.internal.measurement.b6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(T r28, byte[] r29, int r30, int r31, com.google.android.gms.internal.measurement.u2 r32) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.p5.a(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.u2):void");
    }

    private final <UT, UB> UB a(Object obj, int i, UB ub, t6<UT, UB> t6Var) {
        k4 c2;
        int i2 = this.f6282a[i];
        Object f = z6.f(obj, d(i) & 1048575);
        return (f == null || (c2 = c(i)) == null) ? ub : (UB) a(i, i2, this.q.a(f), c2, (k4) ub, (t6<UT, k4>) t6Var);
    }

    private final <K, V, UT, UB> UB a(int i, int i2, Map<K, V> map, k4 k4Var, UB ub, t6<UT, UB> t6Var) {
        d5<?, ?> e = this.q.e(b(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!k4Var.zza(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = t6Var.a();
                }
                d3 i3 = zzdu.i(e5.a(e, next.getKey(), next.getValue()));
                try {
                    e5.a(i3.b(), e, next.getKey(), next.getValue());
                    t6Var.a((t6<UT, UB>) ub, i2, i3.a());
                    it.remove();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean a(Object obj, int i, b6 b6Var) {
        return b6Var.b(z6.f(obj, i & 1048575));
    }

    private static void a(int i, Object obj, o7 o7Var) throws IOException {
        if (obj instanceof String) {
            o7Var.a(i, (String) obj);
        } else {
            o7Var.a(i, (zzdu) obj);
        }
    }

    private final void a(Object obj, int i, c6 c6Var) throws IOException {
        if (f(i)) {
            z6.a(obj, i & 1048575, c6Var.l());
        } else if (this.g) {
            z6.a(obj, i & 1048575, c6Var.v());
        } else {
            z6.a(obj, i & 1048575, c6Var.f());
        }
    }

    private final boolean a(T t, int i, int i2, int i3) {
        if (this.h) {
            return a((p5<T>) t, i);
        }
        return (i2 & i3) != 0;
    }

    private final boolean a(T t, int i) {
        if (this.h) {
            int d2 = d(i);
            long j = d2 & 1048575;
            switch ((d2 & 267386880) >>> 20) {
                case 0:
                    return z6.e(t, j) != 0.0d;
                case 1:
                    return z6.d(t, j) != 0.0f;
                case 2:
                    return z6.b(t, j) != 0;
                case 3:
                    return z6.b(t, j) != 0;
                case 4:
                    return z6.a(t, j) != 0;
                case 5:
                    return z6.b(t, j) != 0;
                case 6:
                    return z6.a(t, j) != 0;
                case 7:
                    return z6.c(t, j);
                case 8:
                    Object f = z6.f(t, j);
                    if (f instanceof String) {
                        return !((String) f).isEmpty();
                    }
                    if (f instanceof zzdu) {
                        return !zzdu.zza.equals(f);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return z6.f(t, j) != null;
                case 10:
                    return !zzdu.zza.equals(z6.f(t, j));
                case 11:
                    return z6.a(t, j) != 0;
                case 12:
                    return z6.a(t, j) != 0;
                case 13:
                    return z6.a(t, j) != 0;
                case 14:
                    return z6.b(t, j) != 0;
                case 15:
                    return z6.a(t, j) != 0;
                case 16:
                    return z6.b(t, j) != 0;
                case 17:
                    return z6.f(t, j) != null;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            int e = e(i);
            return (z6.a(t, (long) (e & 1048575)) & (1 << (e >>> 20))) != 0;
        }
    }

    private final boolean a(T t, int i, int i2) {
        return z6.a(t, (long) (e(i2) & 1048575)) == i;
    }

    private final int a(int i, int i2) {
        if (i < this.f6284c || i > this.f6285d) {
            return -1;
        }
        return b(i, i2);
    }
}

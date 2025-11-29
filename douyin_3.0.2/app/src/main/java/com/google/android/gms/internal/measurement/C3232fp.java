package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3187ed;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.fp */
/* loaded from: classes.dex */
public final class C3232fp<T> implements AbstractC3245gb<T> {

    /* renamed from: a */
    private static final int[] f20163a = new int[0];

    /* renamed from: b */
    private static final Unsafe f20164b = C3269gz.m17636c();

    /* renamed from: c */
    private final int[] f20165c;

    /* renamed from: d */
    private final Object[] f20166d;

    /* renamed from: e */
    private final int f20167e;

    /* renamed from: f */
    private final int f20168f;

    /* renamed from: g */
    private final AbstractC3228fl f20169g;

    /* renamed from: h */
    private final boolean f20170h;

    /* renamed from: i */
    private final boolean f20171i;

    /* renamed from: j */
    private final boolean f20172j;

    /* renamed from: k */
    private final boolean f20173k;

    /* renamed from: l */
    private final int[] f20174l;

    /* renamed from: m */
    private final int f20175m;

    /* renamed from: n */
    private final int f20176n;

    /* renamed from: o */
    private final AbstractC3236ft f20177o;

    /* renamed from: p */
    private final AbstractC3211ev f20178p;

    /* renamed from: q */
    private final AbstractC3263gt<?, ?> f20179q;

    /* renamed from: r */
    private final AbstractC3175ds<?> f20180r;

    /* renamed from: s */
    private final AbstractC3222ff f20181s;

    private C3232fp(int[] iArr, Object[] objArr, int i, int i2, AbstractC3228fl flVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, AbstractC3236ft ftVar, AbstractC3211ev evVar, AbstractC3263gt<?, ?> gtVar, AbstractC3175ds<?> dsVar, AbstractC3222ff ffVar) {
        this.f20165c = iArr;
        this.f20166d = objArr;
        this.f20167e = i;
        this.f20168f = i2;
        this.f20171i = flVar instanceof AbstractC3187ed;
        this.f20172j = z;
        this.f20170h = dsVar != null && dsVar.mo18031a(flVar);
        this.f20173k = false;
        this.f20174l = iArr2;
        this.f20175m = i3;
        this.f20176n = i4;
        this.f20177o = ftVar;
        this.f20178p = evVar;
        this.f20179q = gtVar;
        this.f20180r = dsVar;
        this.f20169g = flVar;
        this.f20181s = ffVar;
    }

    /* renamed from: f */
    private static boolean m17850f(int i) {
        return (i & 536870912) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> C3232fp<T> m17880a(Class<T> cls, AbstractC3226fj fjVar, AbstractC3236ft ftVar, AbstractC3211ev evVar, AbstractC3263gt<?, ?> gtVar, AbstractC3175ds<?> dsVar, AbstractC3222ff ffVar) {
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
        int i15;
        Field field;
        int i16;
        char charAt;
        int i17;
        Field field2;
        Field field3;
        int i18;
        char charAt2;
        int i19;
        char charAt3;
        int i20;
        char charAt4;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        char charAt5;
        int i27;
        char charAt6;
        int i28;
        char charAt7;
        int i29;
        char charAt8;
        char charAt9;
        char charAt10;
        char charAt11;
        char charAt12;
        char charAt13;
        char charAt14;
        if (fjVar instanceof C3242fz) {
            C3242fz fzVar = (C3242fz) fjVar;
            int i30 = 0;
            boolean z = fzVar.mo17695a() == AbstractC3187ed.C3192e.f20119i;
            String d = fzVar.m17833d();
            int length = d.length();
            int charAt15 = d.charAt(0);
            if (charAt15 >= 55296) {
                int i31 = charAt15 & 8191;
                int i32 = 1;
                int i33 = 13;
                while (true) {
                    i = i32 + 1;
                    charAt14 = d.charAt(i32);
                    if (charAt14 < 55296) {
                        break;
                    }
                    i31 |= (charAt14 & 8191) << i33;
                    i33 += 13;
                    i32 = i;
                }
                charAt15 = (charAt14 << i33) | i31;
            } else {
                i = 1;
            }
            int i34 = i + 1;
            int charAt16 = d.charAt(i);
            if (charAt16 >= 55296) {
                int i35 = charAt16 & 8191;
                int i36 = 13;
                while (true) {
                    i2 = i34 + 1;
                    charAt13 = d.charAt(i34);
                    if (charAt13 < 55296) {
                        break;
                    }
                    i35 |= (charAt13 & 8191) << i36;
                    i36 += 13;
                    i34 = i2;
                }
                charAt16 = i35 | (charAt13 << i36);
            } else {
                i2 = i34;
            }
            if (charAt16 == 0) {
                iArr = f20163a;
                i7 = 0;
                i6 = 0;
                i8 = 0;
                i5 = 0;
                i4 = 0;
                i3 = 0;
            } else {
                int i37 = i2 + 1;
                int charAt17 = d.charAt(i2);
                if (charAt17 >= 55296) {
                    int i38 = charAt17 & 8191;
                    int i39 = 13;
                    while (true) {
                        i21 = i37 + 1;
                        charAt12 = d.charAt(i37);
                        if (charAt12 < 55296) {
                            break;
                        }
                        i38 |= (charAt12 & 8191) << i39;
                        i39 += 13;
                        i37 = i21;
                    }
                    charAt17 = (charAt12 << i39) | i38;
                } else {
                    i21 = i37;
                }
                int i40 = i21 + 1;
                int charAt18 = d.charAt(i21);
                if (charAt18 >= 55296) {
                    int i41 = charAt18 & 8191;
                    int i42 = 13;
                    while (true) {
                        i22 = i40 + 1;
                        charAt11 = d.charAt(i40);
                        if (charAt11 < 55296) {
                            break;
                        }
                        i41 |= (charAt11 & 8191) << i42;
                        i42 += 13;
                        i40 = i22;
                    }
                    charAt18 = i41 | (charAt11 << i42);
                } else {
                    i22 = i40;
                }
                int i43 = i22 + 1;
                i6 = d.charAt(i22);
                if (i6 >= 55296) {
                    int i44 = i6 & 8191;
                    int i45 = 13;
                    while (true) {
                        i23 = i43 + 1;
                        charAt10 = d.charAt(i43);
                        if (charAt10 < 55296) {
                            break;
                        }
                        i44 |= (charAt10 & 8191) << i45;
                        i45 += 13;
                        i43 = i23;
                    }
                    i6 = (charAt10 << i45) | i44;
                } else {
                    i23 = i43;
                }
                int i46 = i23 + 1;
                i5 = d.charAt(i23);
                if (i5 >= 55296) {
                    int i47 = i5 & 8191;
                    int i48 = 13;
                    while (true) {
                        i24 = i46 + 1;
                        charAt9 = d.charAt(i46);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i47 |= (charAt9 & 8191) << i48;
                        i48 += 13;
                        i46 = i24;
                    }
                    i5 = (charAt9 << i48) | i47;
                } else {
                    i24 = i46;
                }
                int i49 = i24 + 1;
                i4 = d.charAt(i24);
                if (i4 >= 55296) {
                    int i50 = i4 & 8191;
                    int i51 = 13;
                    while (true) {
                        i29 = i49 + 1;
                        charAt8 = d.charAt(i49);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i50 |= (charAt8 & 8191) << i51;
                        i51 += 13;
                        i49 = i29;
                    }
                    i4 = (charAt8 << i51) | i50;
                    i49 = i29;
                }
                int i52 = i49 + 1;
                i7 = d.charAt(i49);
                if (i7 >= 55296) {
                    int i53 = i7 & 8191;
                    int i54 = 13;
                    while (true) {
                        i28 = i52 + 1;
                        charAt7 = d.charAt(i52);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i53 |= (charAt7 & 8191) << i54;
                        i54 += 13;
                        i52 = i28;
                    }
                    i7 = i53 | (charAt7 << i54);
                    i52 = i28;
                }
                int i55 = i52 + 1;
                int charAt19 = d.charAt(i52);
                if (charAt19 >= 55296) {
                    int i56 = charAt19 & 8191;
                    int i57 = 13;
                    int i58 = i55;
                    while (true) {
                        i27 = i58 + 1;
                        charAt6 = d.charAt(i58);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i56 |= (charAt6 & 8191) << i57;
                        i57 += 13;
                        i58 = i27;
                    }
                    charAt19 = i56 | (charAt6 << i57);
                    i25 = i27;
                } else {
                    i25 = i55;
                }
                i2 = i25 + 1;
                i30 = d.charAt(i25);
                if (i30 >= 55296) {
                    int i59 = i30 & 8191;
                    int i60 = 13;
                    int i61 = i2;
                    while (true) {
                        i26 = i61 + 1;
                        charAt5 = d.charAt(i61);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i59 |= (charAt5 & 8191) << i60;
                        i60 += 13;
                        i61 = i26;
                    }
                    i30 = i59 | (charAt5 << i60);
                    i2 = i26;
                }
                iArr = new int[i30 + i7 + charAt19];
                i8 = (charAt17 << 1) + charAt18;
                i3 = charAt17;
            }
            Unsafe unsafe = f20164b;
            Object[] e = fzVar.m17832e();
            Class<?> cls2 = fzVar.mo17693c().getClass();
            int[] iArr2 = new int[i4 * 3];
            Object[] objArr = new Object[i4 << 1];
            int i62 = i30 + i7;
            int i63 = i30;
            int i64 = i62;
            int i65 = 0;
            int i66 = 0;
            while (i2 < length) {
                int i67 = i2 + 1;
                int charAt20 = d.charAt(i2);
                char c = 55296;
                if (charAt20 >= 55296) {
                    int i68 = charAt20 & 8191;
                    int i69 = 13;
                    int i70 = i67;
                    while (true) {
                        i20 = i70 + 1;
                        charAt4 = d.charAt(i70);
                        if (charAt4 < c) {
                            break;
                        }
                        i68 |= (charAt4 & 8191) << i69;
                        i69 += 13;
                        i70 = i20;
                        c = 55296;
                    }
                    charAt20 = i68 | (charAt4 << i69);
                    i9 = i20;
                } else {
                    i9 = i67;
                }
                int i71 = i9 + 1;
                int charAt21 = d.charAt(i9);
                char c2 = 55296;
                if (charAt21 >= 55296) {
                    int i72 = charAt21 & 8191;
                    int i73 = 13;
                    int i74 = i71;
                    while (true) {
                        i19 = i74 + 1;
                        charAt3 = d.charAt(i74);
                        if (charAt3 < c2) {
                            break;
                        }
                        i72 |= (charAt3 & 8191) << i73;
                        i73 += 13;
                        i74 = i19;
                        c2 = 55296;
                    }
                    charAt21 = i72 | (charAt3 << i73);
                    i10 = i19;
                } else {
                    i10 = i71;
                }
                int i75 = charAt21 & 255;
                if ((charAt21 & 1024) != 0) {
                    i65++;
                    iArr[i65] = i66;
                }
                if (i75 >= 51) {
                    i2 = i10 + 1;
                    int charAt22 = d.charAt(i10);
                    char c3 = 55296;
                    if (charAt22 >= 55296) {
                        int i76 = charAt22 & 8191;
                        int i77 = 13;
                        while (true) {
                            i18 = i2 + 1;
                            charAt2 = d.charAt(i2);
                            if (charAt2 < c3) {
                                break;
                            }
                            i76 |= (charAt2 & 8191) << i77;
                            i77 += 13;
                            i2 = i18;
                            c3 = 55296;
                        }
                        charAt22 = i76 | (charAt2 << i77);
                        i2 = i18;
                    }
                    int i78 = i75 - 51;
                    if (i78 == 9 || i78 == 17) {
                        i17 = 1;
                        i8++;
                        objArr[((i66 / 3) << 1) + 1] = e[i8];
                    } else if (i78 == 12 && (charAt15 & 1) == 1) {
                        i8++;
                        objArr[((i66 / 3) << 1) + 1] = e[i8];
                        i17 = 1;
                    } else {
                        i17 = 1;
                    }
                    int i79 = charAt22 << i17;
                    Object obj = e[i79];
                    if (obj instanceof Field) {
                        field2 = (Field) obj;
                        i6 = i6;
                    } else {
                        field2 = m17879a(cls2, (String) obj);
                        e[i79] = field2;
                        i6 = i6;
                    }
                    i12 = (int) unsafe.objectFieldOffset(field2);
                    int i80 = i79 + 1;
                    Object obj2 = e[i80];
                    if (obj2 instanceof Field) {
                        field3 = (Field) obj2;
                    } else {
                        field3 = m17879a(cls2, (String) obj2);
                        e[i80] = field3;
                    }
                    i13 = (int) unsafe.objectFieldOffset(field3);
                    d = d;
                    cls2 = cls2;
                    i14 = 0;
                    i5 = i5;
                    i11 = charAt20;
                } else {
                    int i81 = i8 + 1;
                    Field a = m17879a(cls2, (String) e[i8]);
                    i5 = i5;
                    if (i75 == 9 || i75 == 17) {
                        i6 = i6;
                        objArr[((i66 / 3) << 1) + 1] = a.getType();
                    } else {
                        if (i75 == 27 || i75 == 49) {
                            i6 = i6;
                            i81++;
                            objArr[((i66 / 3) << 1) + 1] = e[i81];
                            i11 = charAt20;
                        } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                            i6 = i6;
                            if ((charAt15 & 1) == 1) {
                                i81++;
                                objArr[((i66 / 3) << 1) + 1] = e[i81];
                                i11 = charAt20;
                            }
                        } else if (i75 == 50) {
                            int i82 = i63 + 1;
                            iArr[i63] = i66;
                            int i83 = (i66 / 3) << 1;
                            int i84 = i81 + 1;
                            objArr[i83] = e[i81];
                            if ((charAt21 & 2048) != 0) {
                                i81 = i84 + 1;
                                objArr[i83 + 1] = e[i84];
                                i6 = i6;
                                i63 = i82;
                                i11 = charAt20;
                            } else {
                                i63 = i82;
                                i81 = i84;
                                i6 = i6;
                                i11 = charAt20;
                            }
                        } else {
                            i6 = i6;
                        }
                        i12 = (int) unsafe.objectFieldOffset(a);
                        if ((charAt15 & 1) == 1 || i75 > 17) {
                            d = d;
                            cls2 = cls2;
                            i8 = i81;
                            i15 = i10;
                            i14 = 0;
                            i13 = 0;
                        } else {
                            i15 = i10 + 1;
                            int charAt23 = d.charAt(i10);
                            if (charAt23 >= 55296) {
                                int i85 = charAt23 & 8191;
                                int i86 = 13;
                                while (true) {
                                    i16 = i15 + 1;
                                    charAt = d.charAt(i15);
                                    if (charAt < 55296) {
                                        break;
                                    }
                                    i85 |= (charAt & 8191) << i86;
                                    i86 += 13;
                                    i15 = i16;
                                }
                                charAt23 = i85 | (charAt << i86);
                                i15 = i16;
                            }
                            int i87 = (i3 << 1) + (charAt23 / 32);
                            Object obj3 = e[i87];
                            d = d;
                            if (obj3 instanceof Field) {
                                field = (Field) obj3;
                                cls2 = cls2;
                                i8 = i81;
                            } else {
                                field = m17879a(cls2, (String) obj3);
                                e[i87] = field;
                                cls2 = cls2;
                                i8 = i81;
                            }
                            i13 = (int) unsafe.objectFieldOffset(field);
                            i14 = charAt23 % 32;
                        }
                        if (i75 >= 18 || i75 > 49) {
                            i2 = i15;
                        } else {
                            i64++;
                            iArr[i64] = i12;
                            i2 = i15;
                        }
                    }
                    i11 = charAt20;
                    i12 = (int) unsafe.objectFieldOffset(a);
                    if ((charAt15 & 1) == 1) {
                    }
                    d = d;
                    cls2 = cls2;
                    i8 = i81;
                    i15 = i10;
                    i14 = 0;
                    i13 = 0;
                    if (i75 >= 18) {
                    }
                    i2 = i15;
                }
                int i88 = i66 + 1;
                iArr2[i66] = i11;
                int i89 = i88 + 1;
                iArr2[i88] = (i75 << 20) | ((charAt21 & 256) != 0 ? 268435456 : 0) | ((charAt21 & 512) != 0 ? 536870912 : 0) | i12;
                i66 = i89 + 1;
                iArr2[i89] = (i14 << 20) | i13;
                i30 = i30;
                length = length;
                z = z;
            }
            return new C3232fp<>(iArr2, objArr, i6, i5, fzVar.mo17693c(), z, false, iArr, i30, i62, ftVar, evVar, gtVar, dsVar, ffVar);
        }
        ((C3260gq) fjVar).mo17695a();
        int i90 = AbstractC3187ed.C3192e.f20119i;
        throw new NoSuchMethodError();
    }

    /* renamed from: a */
    private static Field m17879a(Class<?> cls, String str) {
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

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    public final T mo17827a() {
        return (T) this.f20177o.mo17845a(this.f20169g);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    public final boolean mo17823a(T t, T t2) {
        int length = this.f20165c.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int d = m17855d(i);
                long j = d & 1048575;
                switch ((d & 267386880) >>> 20) {
                    case 0:
                        if (!m17856c(t, t2, i) || Double.doubleToLongBits(C3269gz.m17625e(t, j)) != Double.doubleToLongBits(C3269gz.m17625e(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                    case 1:
                        if (!m17856c(t, t2, i) || Float.floatToIntBits(C3269gz.m17629d(t, j)) != Float.floatToIntBits(C3269gz.m17629d(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                    case 2:
                        if (!m17856c(t, t2, i) || C3269gz.m17639b(t, j) != C3269gz.m17639b(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 3:
                        if (!m17856c(t, t2, i) || C3269gz.m17639b(t, j) != C3269gz.m17639b(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 4:
                        if (!m17856c(t, t2, i) || C3269gz.m17651a(t, j) != C3269gz.m17651a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 5:
                        if (!m17856c(t, t2, i) || C3269gz.m17639b(t, j) != C3269gz.m17639b(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 6:
                        if (!m17856c(t, t2, i) || C3269gz.m17651a(t, j) != C3269gz.m17651a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 7:
                        if (!m17856c(t, t2, i) || C3269gz.m17634c(t, j) != C3269gz.m17634c(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 8:
                        if (!m17856c(t, t2, i) || !C3247gd.m17761a(C3269gz.m17622f(t, j), C3269gz.m17622f(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                    case 9:
                        if (!m17856c(t, t2, i) || !C3247gd.m17761a(C3269gz.m17622f(t, j), C3269gz.m17622f(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                    case 10:
                        if (!m17856c(t, t2, i) || !C3247gd.m17761a(C3269gz.m17622f(t, j), C3269gz.m17622f(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                    case 11:
                        if (!m17856c(t, t2, i) || C3269gz.m17651a(t, j) != C3269gz.m17651a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 12:
                        if (!m17856c(t, t2, i) || C3269gz.m17651a(t, j) != C3269gz.m17651a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 13:
                        if (!m17856c(t, t2, i) || C3269gz.m17651a(t, j) != C3269gz.m17651a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 14:
                        if (!m17856c(t, t2, i) || C3269gz.m17639b(t, j) != C3269gz.m17639b(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 15:
                        if (!m17856c(t, t2, i) || C3269gz.m17651a(t, j) != C3269gz.m17651a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 16:
                        if (!m17856c(t, t2, i) || C3269gz.m17639b(t, j) != C3269gz.m17639b(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 17:
                        if (!m17856c(t, t2, i) || !C3247gd.m17761a(C3269gz.m17622f(t, j), C3269gz.m17622f(t2, j))) {
                            z = false;
                            break;
                        }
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
                        z = C3247gd.m17761a(C3269gz.m17622f(t, j), C3269gz.m17622f(t2, j));
                        break;
                    case 50:
                        z = C3247gd.m17761a(C3269gz.m17622f(t, j), C3269gz.m17622f(t2, j));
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
                    case 66:
                    case 67:
                    case 68:
                        long e = m17853e(i) & 1048575;
                        if (C3269gz.m17651a(t, e) != C3269gz.m17651a(t2, e) || !C3247gd.m17761a(C3269gz.m17622f(t, j), C3269gz.m17622f(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                }
                if (!z) {
                    return false;
                }
                i += 3;
            } else if (!this.f20179q.mo17679b(t).equals(this.f20179q.mo17679b(t2))) {
                return false;
            } else {
                if (this.f20170h) {
                    return this.f20180r.mo18026a(t).equals(this.f20180r.mo18026a(t2));
                }
                return true;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    public final int mo17826a(T t) {
        int length = this.f20165c.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int d = m17855d(i2);
            int i3 = this.f20165c[i2];
            long j = 1048575 & d;
            int i4 = 37;
            switch ((d & 267386880) >>> 20) {
                case 0:
                    i = (i * 53) + C3195ef.m17960a(Double.doubleToLongBits(C3269gz.m17625e(t, j)));
                    break;
                case 1:
                    i = (i * 53) + Float.floatToIntBits(C3269gz.m17629d(t, j));
                    break;
                case 2:
                    i = (i * 53) + C3195ef.m17960a(C3269gz.m17639b(t, j));
                    break;
                case 3:
                    i = (i * 53) + C3195ef.m17960a(C3269gz.m17639b(t, j));
                    break;
                case 4:
                    i = (i * 53) + C3269gz.m17651a(t, j);
                    break;
                case 5:
                    i = (i * 53) + C3195ef.m17960a(C3269gz.m17639b(t, j));
                    break;
                case 6:
                    i = (i * 53) + C3269gz.m17651a(t, j);
                    break;
                case 7:
                    i = (i * 53) + C3195ef.m17955a(C3269gz.m17634c(t, j));
                    break;
                case 8:
                    i = (i * 53) + ((String) C3269gz.m17622f(t, j)).hashCode();
                    break;
                case 9:
                    Object f = C3269gz.m17622f(t, j);
                    if (f != null) {
                        i4 = f.hashCode();
                    }
                    i = (i * 53) + i4;
                    break;
                case 10:
                    i = (i * 53) + C3269gz.m17622f(t, j).hashCode();
                    break;
                case 11:
                    i = (i * 53) + C3269gz.m17651a(t, j);
                    break;
                case 12:
                    i = (i * 53) + C3269gz.m17651a(t, j);
                    break;
                case 13:
                    i = (i * 53) + C3269gz.m17651a(t, j);
                    break;
                case 14:
                    i = (i * 53) + C3195ef.m17960a(C3269gz.m17639b(t, j));
                    break;
                case 15:
                    i = (i * 53) + C3269gz.m17651a(t, j);
                    break;
                case 16:
                    i = (i * 53) + C3195ef.m17960a(C3269gz.m17639b(t, j));
                    break;
                case 17:
                    Object f2 = C3269gz.m17622f(t, j);
                    if (f2 != null) {
                        i4 = f2.hashCode();
                    }
                    i = (i * 53) + i4;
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
                    i = (i * 53) + C3269gz.m17622f(t, j).hashCode();
                    break;
                case 50:
                    i = (i * 53) + C3269gz.m17622f(t, j).hashCode();
                    break;
                case 51:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3195ef.m17960a(Double.doubleToLongBits(m17861b(t, j)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + Float.floatToIntBits(m17857c(t, j));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3195ef.m17960a(m17851e(t, j));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3195ef.m17960a(m17851e(t, j));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + m17854d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3195ef.m17960a(m17851e(t, j));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + m17854d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3195ef.m17955a(m17849f(t, j));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + ((String) C3269gz.m17622f(t, j)).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3269gz.m17622f(t, j).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3269gz.m17622f(t, j).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + m17854d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + m17854d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + m17854d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3195ef.m17960a(m17851e(t, j));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + m17854d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3195ef.m17960a(m17851e(t, j));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m17877a((C3232fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3269gz.m17622f(t, j).hashCode();
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i * 53) + this.f20179q.mo17679b(t).hashCode();
        return this.f20170h ? (hashCode * 53) + this.f20180r.mo18026a(t).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: b */
    public final void mo17820b(T t, T t2) {
        if (t2 != null) {
            for (int i = 0; i < this.f20165c.length; i += 3) {
                int d = m17855d(i);
                long j = 1048575 & d;
                int i2 = this.f20165c[i];
                switch ((d & 267386880) >>> 20) {
                    case 0:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17649a(t, j, C3269gz.m17625e(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17648a((Object) t, j, C3269gz.m17629d(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17646a((Object) t, j, C3269gz.m17639b(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17646a((Object) t, j, C3269gz.m17639b(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17647a((Object) t, j, C3269gz.m17651a(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17646a((Object) t, j, C3269gz.m17639b(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17647a((Object) t, j, C3269gz.m17651a(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17644a(t, j, C3269gz.m17634c(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17645a(t, j, C3269gz.m17622f(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        m17871a(t, t2, i);
                        break;
                    case 10:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17645a(t, j, C3269gz.m17622f(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17647a((Object) t, j, C3269gz.m17651a(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17647a((Object) t, j, C3269gz.m17651a(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17647a((Object) t, j, C3269gz.m17651a(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17646a((Object) t, j, C3269gz.m17639b(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17647a((Object) t, j, C3269gz.m17651a(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (m17878a((C3232fp<T>) t2, i)) {
                            C3269gz.m17646a((Object) t, j, C3269gz.m17639b(t2, j));
                            m17863b((C3232fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        m17871a(t, t2, i);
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
                        this.f20178p.mo17929a(t, t2, j);
                        break;
                    case 50:
                        C3247gd.m17764a(this.f20181s, t, t2, j);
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
                        if (m17877a((C3232fp<T>) t2, i2, i)) {
                            C3269gz.m17645a(t, j, C3269gz.m17622f(t2, j));
                            m17862b((C3232fp<T>) t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        m17859b(t, t2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (m17877a((C3232fp<T>) t2, i2, i)) {
                            C3269gz.m17645a(t, j, C3269gz.m17622f(t2, j));
                            m17862b((C3232fp<T>) t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        m17859b(t, t2, i);
                        break;
                }
            }
            if (!this.f20172j) {
                C3247gd.m17763a(this.f20179q, t, t2);
                if (this.f20170h) {
                    C3247gd.m17765a(this.f20180r, t, t2);
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    private final void m17871a(T t, T t2, int i) {
        long d = m17855d(i) & 1048575;
        if (m17878a((C3232fp<T>) t2, i)) {
            Object f = C3269gz.m17622f(t, d);
            Object f2 = C3269gz.m17622f(t2, d);
            if (f != null && f2 != null) {
                C3269gz.m17645a(t, d, C3195ef.m17957a(f, f2));
                m17863b((C3232fp<T>) t, i);
            } else if (f2 != null) {
                C3269gz.m17645a(t, d, f2);
                m17863b((C3232fp<T>) t, i);
            }
        }
    }

    /* renamed from: b */
    private final void m17859b(T t, T t2, int i) {
        int d = m17855d(i);
        int i2 = this.f20165c[i];
        long j = d & 1048575;
        if (m17877a((C3232fp<T>) t2, i2, i)) {
            Object f = C3269gz.m17622f(t, j);
            Object f2 = C3269gz.m17622f(t2, j);
            if (f != null && f2 != null) {
                C3269gz.m17645a(t, j, C3195ef.m17957a(f, f2));
                m17862b((C3232fp<T>) t, i2, i);
            } else if (f2 != null) {
                C3269gz.m17645a(t, j, f2);
                m17862b((C3232fp<T>) t, i2, i);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: b */
    public final int mo17821b(T t) {
        int i;
        int i2;
        long j;
        int i3 = 267386880;
        int i4 = 1048575;
        int i5 = 1;
        if (this.f20172j) {
            Unsafe unsafe = f20164b;
            int i6 = 0;
            int i7 = 0;
            while (i6 < this.f20165c.length) {
                int d = m17855d(i6);
                int i8 = (d & i3) >>> 20;
                int i9 = this.f20165c[i6];
                long j2 = d & 1048575;
                int i10 = (i8 < zzex.DOUBLE_LIST_PACKED.zza() || i8 > zzex.SINT64_LIST_PACKED.zza()) ? 0 : this.f20165c[i6 + 2] & 1048575;
                switch (i8) {
                    case 0:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16678b(i9, 0.0d);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16677b(i9, 0.0f);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16658d(i9, C3269gz.m17639b(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16654e(i9, C3269gz.m17639b(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16651f(i9, C3269gz.m17651a(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16646g(i9, 0L);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16639i(i9, 0);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16671b(i9, true);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            Object f = C3269gz.m17622f(t, j2);
                            if (f instanceof zzdu) {
                                i7 += zzen.m16661c(i9, (zzdu) f);
                                break;
                            } else {
                                i7 += zzen.m16672b(i9, (String) f);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += C3247gd.m17773a(i9, C3269gz.m17622f(t, j2), m17887a(i6));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16661c(i9, (zzdu) C3269gz.m17622f(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16647g(i9, C3269gz.m17651a(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16634k(i9, C3269gz.m17651a(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16636j(i9, 0);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16642h(i9, 0L);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16643h(i9, C3269gz.m17651a(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16650f(i9, C3269gz.m17639b(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (m17878a((C3232fp<T>) t, i6)) {
                            i7 += zzen.m16662c(i9, (AbstractC3228fl) C3269gz.m17622f(t, j2), m17887a(i6));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        i7 += C3247gd.m17728i(i9, m17872a(t, j2), false);
                        break;
                    case 19:
                        i7 += C3247gd.m17731h(i9, m17872a(t, j2), false);
                        break;
                    case 20:
                        i7 += C3247gd.m17766a(i9, (List<Long>) m17872a(t, j2), false);
                        break;
                    case 21:
                        i7 += C3247gd.m17752b(i9, (List<Long>) m17872a(t, j2), false);
                        break;
                    case 22:
                        i7 += C3247gd.m17740e(i9, m17872a(t, j2), false);
                        break;
                    case 23:
                        i7 += C3247gd.m17728i(i9, m17872a(t, j2), false);
                        break;
                    case 24:
                        i7 += C3247gd.m17731h(i9, m17872a(t, j2), false);
                        break;
                    case 25:
                        i7 += C3247gd.m17725j(i9, m17872a(t, j2), false);
                        break;
                    case 26:
                        i7 += C3247gd.m17772a(i9, m17872a(t, j2));
                        break;
                    case 27:
                        i7 += C3247gd.m17770a(i9, m17872a(t, j2), m17887a(i6));
                        break;
                    case 28:
                        i7 += C3247gd.m17757b(i9, m17872a(t, j2));
                        break;
                    case 29:
                        i7 += C3247gd.m17737f(i9, m17872a(t, j2), false);
                        break;
                    case 30:
                        i7 += C3247gd.m17744d(i9, m17872a(t, j2), false);
                        break;
                    case 31:
                        i7 += C3247gd.m17731h(i9, m17872a(t, j2), false);
                        break;
                    case 32:
                        i7 += C3247gd.m17728i(i9, m17872a(t, j2), false);
                        break;
                    case 33:
                        i7 += C3247gd.m17734g(i9, m17872a(t, j2), false);
                        break;
                    case 34:
                        i7 += C3247gd.m17748c(i9, m17872a(t, j2), false);
                        break;
                    case 35:
                        int i11 = C3247gd.m17727i((List) unsafe.getObject(t, j2));
                        if (i11 <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, i11);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(i11) + i11;
                            break;
                        }
                    case 36:
                        int h = C3247gd.m17730h((List) unsafe.getObject(t, j2));
                        if (h <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, h);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(h) + h;
                            break;
                        }
                    case 37:
                        int a = C3247gd.m17760a((List) unsafe.getObject(t, j2));
                        if (a <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, a);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(a) + a;
                            break;
                        }
                    case 38:
                        int b = C3247gd.m17751b((List) unsafe.getObject(t, j2));
                        if (b <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, b);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(b) + b;
                            break;
                        }
                    case 39:
                        int e = C3247gd.m17739e((List) unsafe.getObject(t, j2));
                        if (e <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, e);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(e) + e;
                            break;
                        }
                    case 40:
                        int i12 = C3247gd.m17727i((List) unsafe.getObject(t, j2));
                        if (i12 <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, i12);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(i12) + i12;
                            break;
                        }
                    case 41:
                        int h2 = C3247gd.m17730h((List) unsafe.getObject(t, j2));
                        if (h2 <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, h2);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(h2) + h2;
                            break;
                        }
                    case 42:
                        int j3 = C3247gd.m17724j((List) unsafe.getObject(t, j2));
                        if (j3 <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, j3);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(j3) + j3;
                            break;
                        }
                    case 43:
                        int f2 = C3247gd.m17736f((List) unsafe.getObject(t, j2));
                        if (f2 <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, f2);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(f2) + f2;
                            break;
                        }
                    case 44:
                        int d2 = C3247gd.m17743d((List) unsafe.getObject(t, j2));
                        if (d2 <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, d2);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(d2) + d2;
                            break;
                        }
                    case 45:
                        int h3 = C3247gd.m17730h((List) unsafe.getObject(t, j2));
                        if (h3 <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, h3);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(h3) + h3;
                            break;
                        }
                    case 46:
                        int i13 = C3247gd.m17727i((List) unsafe.getObject(t, j2));
                        if (i13 <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, i13);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(i13) + i13;
                            break;
                        }
                    case 47:
                        int g = C3247gd.m17733g((List) unsafe.getObject(t, j2));
                        if (g <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, g);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(g) + g;
                            break;
                        }
                    case 48:
                        int c = C3247gd.m17747c((List) unsafe.getObject(t, j2));
                        if (c <= 0) {
                            break;
                        } else {
                            if (this.f20173k) {
                                unsafe.putInt(t, i10, c);
                            }
                            i7 += zzen.m16655e(i9) + zzen.m16648g(c) + c;
                            break;
                        }
                    case 49:
                        i7 += C3247gd.m17756b(i9, (List<AbstractC3228fl>) m17872a(t, j2), m17887a(i6));
                        break;
                    case 50:
                        i7 += this.f20181s.mo17913a(i9, C3269gz.m17622f(t, j2), m17865b(i6));
                        break;
                    case 51:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16678b(i9, 0.0d);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16677b(i9, 0.0f);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16658d(i9, m17851e(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16654e(i9, m17851e(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16651f(i9, m17854d(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16646g(i9, 0L);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16639i(i9, 0);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16671b(i9, true);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            Object f3 = C3269gz.m17622f(t, j2);
                            if (f3 instanceof zzdu) {
                                i7 += zzen.m16661c(i9, (zzdu) f3);
                                break;
                            } else {
                                i7 += zzen.m16672b(i9, (String) f3);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += C3247gd.m17773a(i9, C3269gz.m17622f(t, j2), m17887a(i6));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16661c(i9, (zzdu) C3269gz.m17622f(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16647g(i9, m17854d(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16634k(i9, m17854d(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16636j(i9, 0);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16642h(i9, 0L);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16643h(i9, m17854d(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16650f(i9, m17851e(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (m17877a((C3232fp<T>) t, i9, i6)) {
                            i7 += zzen.m16662c(i9, (AbstractC3228fl) C3269gz.m17622f(t, j2), m17887a(i6));
                            break;
                        } else {
                            break;
                        }
                }
                i6 += 3;
                i3 = 267386880;
            }
            return i7 + m17883a((AbstractC3263gt) this.f20179q, (Object) t);
        }
        Unsafe unsafe2 = f20164b;
        int i14 = 0;
        int i15 = 0;
        int i16 = -1;
        int i17 = 0;
        while (i14 < this.f20165c.length) {
            int d3 = m17855d(i14);
            int[] iArr = this.f20165c;
            int i18 = iArr[i14];
            int i19 = (d3 & 267386880) >>> 20;
            if (i19 <= 17) {
                i2 = iArr[i14 + 2];
                i16 = i2 & i4;
                i = i5 << (i2 >>> 20);
                if (i16 != i16) {
                    i17 = unsafe2.getInt(t, i16);
                } else {
                    i16 = i16;
                }
            } else if (!this.f20173k || i19 < zzex.DOUBLE_LIST_PACKED.zza() || i19 > zzex.SINT64_LIST_PACKED.zza()) {
                i2 = 0;
                i = 0;
            } else {
                i2 = this.f20165c[i14 + 2] & i4;
                i = 0;
            }
            long j4 = d3 & i4;
            switch (i19) {
                case 0:
                    j = 0;
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16678b(i18, 0.0d);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    j = 0;
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16677b(i18, 0.0f);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    j = 0;
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16658d(i18, unsafe2.getLong(t, j4));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    j = 0;
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16654e(i18, unsafe2.getLong(t, j4));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    j = 0;
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16651f(i18, unsafe2.getInt(t, j4));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i17 & i) != 0) {
                        j = 0;
                        i15 += zzen.m16646g(i18, 0L);
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 6:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16639i(i18, 0);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 7:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16671b(i18, true);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 8:
                    if ((i17 & i) != 0) {
                        Object object = unsafe2.getObject(t, j4);
                        if (object instanceof zzdu) {
                            i15 += zzen.m16661c(i18, (zzdu) object);
                            j = 0;
                            break;
                        } else {
                            i15 += zzen.m16672b(i18, (String) object);
                            j = 0;
                            break;
                        }
                    } else {
                        j = 0;
                        break;
                    }
                case 9:
                    if ((i17 & i) != 0) {
                        i15 += C3247gd.m17773a(i18, unsafe2.getObject(t, j4), m17887a(i14));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 10:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16661c(i18, (zzdu) unsafe2.getObject(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 11:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16647g(i18, unsafe2.getInt(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 12:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16634k(i18, unsafe2.getInt(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 13:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16636j(i18, 0);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 14:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16642h(i18, 0L);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 15:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16643h(i18, unsafe2.getInt(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 16:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16650f(i18, unsafe2.getLong(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 17:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m16662c(i18, (AbstractC3228fl) unsafe2.getObject(t, j4), m17887a(i14));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 18:
                    i15 += C3247gd.m17728i(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 19:
                    i15 += C3247gd.m17731h(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 20:
                    i15 += C3247gd.m17766a(i18, (List<Long>) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 21:
                    i15 += C3247gd.m17752b(i18, (List<Long>) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 22:
                    i15 += C3247gd.m17740e(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 23:
                    i15 += C3247gd.m17728i(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 24:
                    i15 += C3247gd.m17731h(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 25:
                    i15 += C3247gd.m17725j(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 26:
                    i15 += C3247gd.m17772a(i18, (List) unsafe2.getObject(t, j4));
                    j = 0;
                    break;
                case 27:
                    i15 += C3247gd.m17770a(i18, (List<?>) unsafe2.getObject(t, j4), m17887a(i14));
                    j = 0;
                    break;
                case 28:
                    i15 += C3247gd.m17757b(i18, (List) unsafe2.getObject(t, j4));
                    j = 0;
                    break;
                case 29:
                    i15 += C3247gd.m17737f(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 30:
                    i15 += C3247gd.m17744d(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 31:
                    i15 += C3247gd.m17731h(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 32:
                    i15 += C3247gd.m17728i(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 33:
                    i15 += C3247gd.m17734g(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 34:
                    i15 += C3247gd.m17748c(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 35:
                    int i20 = C3247gd.m17727i((List) unsafe2.getObject(t, j4));
                    if (i20 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, i20);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(i20) + i20;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 36:
                    int h4 = C3247gd.m17730h((List) unsafe2.getObject(t, j4));
                    if (h4 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, h4);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(h4) + h4;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 37:
                    int a2 = C3247gd.m17760a((List) unsafe2.getObject(t, j4));
                    if (a2 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, a2);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(a2) + a2;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 38:
                    int b2 = C3247gd.m17751b((List) unsafe2.getObject(t, j4));
                    if (b2 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, b2);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(b2) + b2;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 39:
                    int e2 = C3247gd.m17739e((List) unsafe2.getObject(t, j4));
                    if (e2 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, e2);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(e2) + e2;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 40:
                    int i21 = C3247gd.m17727i((List) unsafe2.getObject(t, j4));
                    if (i21 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, i21);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(i21) + i21;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 41:
                    int h5 = C3247gd.m17730h((List) unsafe2.getObject(t, j4));
                    if (h5 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, h5);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(h5) + h5;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 42:
                    int j5 = C3247gd.m17724j((List) unsafe2.getObject(t, j4));
                    if (j5 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, j5);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(j5) + j5;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 43:
                    int f4 = C3247gd.m17736f((List) unsafe2.getObject(t, j4));
                    if (f4 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, f4);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(f4) + f4;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 44:
                    int d4 = C3247gd.m17743d((List) unsafe2.getObject(t, j4));
                    if (d4 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, d4);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(d4) + d4;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 45:
                    int h6 = C3247gd.m17730h((List) unsafe2.getObject(t, j4));
                    if (h6 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, h6);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(h6) + h6;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 46:
                    int i22 = C3247gd.m17727i((List) unsafe2.getObject(t, j4));
                    if (i22 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, i22);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(i22) + i22;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 47:
                    int g2 = C3247gd.m17733g((List) unsafe2.getObject(t, j4));
                    if (g2 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, g2);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(g2) + g2;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 48:
                    int c2 = C3247gd.m17747c((List) unsafe2.getObject(t, j4));
                    if (c2 > 0) {
                        if (this.f20173k) {
                            unsafe2.putInt(t, i2, c2);
                        }
                        i15 += zzen.m16655e(i18) + zzen.m16648g(c2) + c2;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 49:
                    i15 += C3247gd.m17756b(i18, (List) unsafe2.getObject(t, j4), m17887a(i14));
                    j = 0;
                    break;
                case 50:
                    i15 += this.f20181s.mo17913a(i18, unsafe2.getObject(t, j4), m17865b(i14));
                    j = 0;
                    break;
                case 51:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16678b(i18, 0.0d);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 52:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16677b(i18, 0.0f);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 53:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16658d(i18, m17851e(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 54:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16654e(i18, m17851e(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 55:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16651f(i18, m17854d(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 56:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16646g(i18, 0L);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 57:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16639i(i18, 0);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 58:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16671b(i18, true);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 59:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        Object object2 = unsafe2.getObject(t, j4);
                        if (object2 instanceof zzdu) {
                            i15 += zzen.m16661c(i18, (zzdu) object2);
                            j = 0;
                            break;
                        } else {
                            i15 += zzen.m16672b(i18, (String) object2);
                            j = 0;
                            break;
                        }
                    } else {
                        j = 0;
                        break;
                    }
                case 60:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += C3247gd.m17773a(i18, unsafe2.getObject(t, j4), m17887a(i14));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 61:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16661c(i18, (zzdu) unsafe2.getObject(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 62:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16647g(i18, m17854d(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 63:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16634k(i18, m17854d(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 64:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16636j(i18, 0);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 65:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16642h(i18, 0L);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 66:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16643h(i18, m17854d(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 67:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16650f(i18, m17851e(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 68:
                    if (m17877a((C3232fp<T>) t, i18, i14)) {
                        i15 += zzen.m16662c(i18, (AbstractC3228fl) unsafe2.getObject(t, j4), m17887a(i14));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                default:
                    j = 0;
                    break;
            }
            i14 += 3;
            i4 = 1048575;
            i5 = 1;
        }
        int a3 = i15 + m17883a((AbstractC3263gt) this.f20179q, (Object) t);
        if (!this.f20170h) {
            return a3;
        }
        C3179dw<?> a4 = this.f20180r.mo18026a(t);
        int i23 = 0;
        for (int i24 = 0; i24 < a4.f20090a.m17709c(); i24++) {
            Map.Entry<?, Object> b3 = a4.f20090a.m17711b(i24);
            i23 += C3179dw.m18019a((AbstractC3180dx) b3.getKey(), b3.getValue());
        }
        for (Map.Entry<?, Object> entry : a4.f20090a.m17706d()) {
            i23 += C3179dw.m18019a((AbstractC3180dx) entry.getKey(), entry.getValue());
        }
        return a3 + i23;
    }

    /* renamed from: a */
    private static <UT, UB> int m17883a(AbstractC3263gt<UT, UB> gtVar, T t) {
        return gtVar.mo17671f(gtVar.mo17679b(t));
    }

    /* renamed from: a */
    private static List<?> m17872a(Object obj, long j) {
        return (List) C3269gz.m17622f(obj, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0a2b  */
    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo17824a(T r14, com.google.android.gms.internal.measurement.AbstractC3289ho r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3232fp.mo17824a(java.lang.Object, com.google.android.gms.internal.measurement.ho):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x051e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m17860b(T r19, com.google.android.gms.internal.measurement.AbstractC3289ho r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3232fp.m17860b(java.lang.Object, com.google.android.gms.internal.measurement.ho):void");
    }

    /* renamed from: a */
    private final <K, V> void m17881a(AbstractC3289ho hoVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            hoVar.mo17561a(i, this.f20181s.mo17906f(m17865b(i2)), this.f20181s.mo17910b(obj));
        }
    }

    /* renamed from: a */
    private static <UT, UB> void m17882a(AbstractC3263gt<UT, UB> gtVar, T t, AbstractC3289ho hoVar) throws IOException {
        gtVar.mo17681a((AbstractC3263gt<UT, UB>) gtVar.mo17679b(t), hoVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    public final void mo17825a(T t, AbstractC3246gc gcVar, C3172dq dqVar) throws IOException {
        if (dqVar != null) {
            AbstractC3263gt gtVar = this.f20179q;
            AbstractC3175ds<?> dsVar = this.f20180r;
            C3179dw<?> dwVar = null;
            Object obj = null;
            while (true) {
                try {
                    int a = gcVar.mo17817a();
                    int g = m17848g(a);
                    if (g >= 0) {
                        int d = m17855d(g);
                        switch ((267386880 & d) >>> 20) {
                            case 0:
                                C3269gz.m17649a(t, d & 1048575, gcVar.mo17806d());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 1:
                                C3269gz.m17648a((Object) t, d & 1048575, gcVar.mo17804e());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 2:
                                C3269gz.m17646a((Object) t, d & 1048575, gcVar.mo17800g());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 3:
                                C3269gz.m17646a((Object) t, d & 1048575, gcVar.mo17802f());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 4:
                                C3269gz.m17647a((Object) t, d & 1048575, gcVar.mo17798h());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 5:
                                C3269gz.m17646a((Object) t, d & 1048575, gcVar.mo17796i());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 6:
                                C3269gz.m17647a((Object) t, d & 1048575, gcVar.mo17794j());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 7:
                                C3269gz.m17644a(t, d & 1048575, gcVar.mo17792k());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 8:
                                m17874a(t, d, gcVar);
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 9:
                                if (m17878a((C3232fp<T>) t, g)) {
                                    long j = d & 1048575;
                                    C3269gz.m17645a(t, j, C3195ef.m17957a(C3269gz.m17622f(t, j), gcVar.mo17816a(m17887a(g), dqVar)));
                                    break;
                                } else {
                                    C3269gz.m17645a(t, d & 1048575, gcVar.mo17816a(m17887a(g), dqVar));
                                    m17863b((C3232fp<T>) t, g);
                                    break;
                                }
                            case 10:
                                C3269gz.m17645a(t, d & 1048575, gcVar.mo17786n());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 11:
                                C3269gz.m17647a((Object) t, d & 1048575, gcVar.mo17784o());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 12:
                                int p = gcVar.mo17782p();
                                AbstractC3200ek c = m17858c(g);
                                if (c != null && !c.mo17945a(p)) {
                                    obj = C3247gd.m17774a(a, p, obj, gtVar);
                                    break;
                                }
                                C3269gz.m17647a((Object) t, d & 1048575, p);
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 13:
                                C3269gz.m17647a((Object) t, d & 1048575, gcVar.mo17780q());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 14:
                                C3269gz.m17646a((Object) t, d & 1048575, gcVar.mo17778r());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 15:
                                C3269gz.m17647a((Object) t, d & 1048575, gcVar.mo17777s());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 16:
                                C3269gz.m17646a((Object) t, d & 1048575, gcVar.mo17776t());
                                m17863b((C3232fp<T>) t, g);
                                break;
                            case 17:
                                if (m17878a((C3232fp<T>) t, g)) {
                                    long j2 = d & 1048575;
                                    C3269gz.m17645a(t, j2, C3195ef.m17957a(C3269gz.m17622f(t, j2), gcVar.mo17811b(m17887a(g), dqVar)));
                                    break;
                                } else {
                                    C3269gz.m17645a(t, d & 1048575, gcVar.mo17811b(m17887a(g), dqVar));
                                    m17863b((C3232fp<T>) t, g);
                                    break;
                                }
                            case 18:
                                gcVar.mo17815a(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 19:
                                gcVar.mo17810b(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 20:
                                gcVar.mo17805d(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 21:
                                gcVar.mo17807c(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 22:
                                gcVar.mo17803e(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 23:
                                gcVar.mo17801f(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 24:
                                gcVar.mo17799g(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 25:
                                gcVar.mo17797h(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 26:
                                if (m17850f(d)) {
                                    gcVar.mo17793j(this.f20178p.mo17931a(t, d & 1048575));
                                    break;
                                } else {
                                    gcVar.mo17795i(this.f20178p.mo17931a(t, d & 1048575));
                                    break;
                                }
                            case 27:
                                gcVar.mo17814a(this.f20178p.mo17931a(t, d & 1048575), m17887a(g), dqVar);
                                break;
                            case 28:
                                gcVar.mo17791k(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 29:
                                gcVar.mo17789l(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 30:
                                List<Integer> a2 = this.f20178p.mo17931a(t, d & 1048575);
                                gcVar.mo17787m(a2);
                                obj = C3247gd.m17771a(a, a2, m17858c(g), obj, gtVar);
                                break;
                            case 31:
                                gcVar.mo17785n(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 32:
                                gcVar.mo17783o(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 33:
                                gcVar.mo17781p(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 34:
                                gcVar.mo17779q(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 35:
                                gcVar.mo17815a(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 36:
                                gcVar.mo17810b(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 37:
                                gcVar.mo17805d(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 38:
                                gcVar.mo17807c(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 39:
                                gcVar.mo17803e(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 40:
                                gcVar.mo17801f(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 41:
                                gcVar.mo17799g(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 42:
                                gcVar.mo17797h(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 43:
                                gcVar.mo17789l(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 44:
                                List<Integer> a3 = this.f20178p.mo17931a(t, d & 1048575);
                                gcVar.mo17787m(a3);
                                obj = C3247gd.m17771a(a, a3, m17858c(g), obj, gtVar);
                                break;
                            case 45:
                                gcVar.mo17785n(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 46:
                                gcVar.mo17783o(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 47:
                                gcVar.mo17781p(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 48:
                                gcVar.mo17779q(this.f20178p.mo17931a(t, d & 1048575));
                                break;
                            case 49:
                                gcVar.mo17809b(this.f20178p.mo17931a(t, d & 1048575), m17887a(g), dqVar);
                                break;
                            case 50:
                                Object b = m17865b(g);
                                long d2 = m17855d(g) & 1048575;
                                Object f = C3269gz.m17622f(t, d2);
                                if (f == null) {
                                    f = this.f20181s.mo17907e(b);
                                    C3269gz.m17645a(t, d2, f);
                                } else if (this.f20181s.mo17909c(f)) {
                                    Object e = this.f20181s.mo17907e(b);
                                    this.f20181s.mo17911a(e, f);
                                    C3269gz.m17645a(t, d2, e);
                                    f = e;
                                }
                                gcVar.mo17813a(this.f20181s.mo17912a(f), this.f20181s.mo17906f(b), dqVar);
                                break;
                            case 51:
                                C3269gz.m17645a(t, d & 1048575, Double.valueOf(gcVar.mo17806d()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 52:
                                C3269gz.m17645a(t, d & 1048575, Float.valueOf(gcVar.mo17804e()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 53:
                                C3269gz.m17645a(t, d & 1048575, Long.valueOf(gcVar.mo17800g()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 54:
                                C3269gz.m17645a(t, d & 1048575, Long.valueOf(gcVar.mo17802f()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 55:
                                C3269gz.m17645a(t, d & 1048575, Integer.valueOf(gcVar.mo17798h()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 56:
                                C3269gz.m17645a(t, d & 1048575, Long.valueOf(gcVar.mo17796i()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 57:
                                C3269gz.m17645a(t, d & 1048575, Integer.valueOf(gcVar.mo17794j()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 58:
                                C3269gz.m17645a(t, d & 1048575, Boolean.valueOf(gcVar.mo17792k()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 59:
                                m17874a(t, d, gcVar);
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 60:
                                if (m17877a((C3232fp<T>) t, a, g)) {
                                    long j3 = d & 1048575;
                                    C3269gz.m17645a(t, j3, C3195ef.m17957a(C3269gz.m17622f(t, j3), gcVar.mo17816a(m17887a(g), dqVar)));
                                } else {
                                    C3269gz.m17645a(t, d & 1048575, gcVar.mo17816a(m17887a(g), dqVar));
                                    m17863b((C3232fp<T>) t, g);
                                }
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 61:
                                C3269gz.m17645a(t, d & 1048575, gcVar.mo17786n());
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 62:
                                C3269gz.m17645a(t, d & 1048575, Integer.valueOf(gcVar.mo17784o()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 63:
                                int p2 = gcVar.mo17782p();
                                AbstractC3200ek c2 = m17858c(g);
                                if (c2 != null && !c2.mo17945a(p2)) {
                                    obj = C3247gd.m17774a(a, p2, obj, gtVar);
                                    break;
                                }
                                C3269gz.m17645a(t, d & 1048575, Integer.valueOf(p2));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 64:
                                C3269gz.m17645a(t, d & 1048575, Integer.valueOf(gcVar.mo17780q()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 65:
                                C3269gz.m17645a(t, d & 1048575, Long.valueOf(gcVar.mo17778r()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 66:
                                C3269gz.m17645a(t, d & 1048575, Integer.valueOf(gcVar.mo17777s()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 67:
                                C3269gz.m17645a(t, d & 1048575, Long.valueOf(gcVar.mo17776t()));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            case 68:
                                C3269gz.m17645a(t, d & 1048575, gcVar.mo17811b(m17887a(g), dqVar));
                                m17862b((C3232fp<T>) t, a, g);
                                break;
                            default:
                                if (obj == null) {
                                    try {
                                        obj = gtVar.mo17689a();
                                    } catch (zzfn unused) {
                                        gtVar.mo17688a(gcVar);
                                        if (obj == null) {
                                            obj = gtVar.mo17675c(t);
                                        }
                                        if (gtVar.m17690a((AbstractC3263gt) obj, gcVar)) {
                                            break;
                                        } else {
                                            for (int i = this.f20175m; i < this.f20176n; i++) {
                                                obj = m17873a((Object) t, this.f20174l[i], (int) obj, (AbstractC3263gt<UT, int>) gtVar);
                                            }
                                            if (obj != null) {
                                                gtVar.mo17676b((Object) t, (T) obj);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                                if (gtVar.m17690a((AbstractC3263gt) obj, gcVar)) {
                                    break;
                                } else {
                                    for (int i2 = this.f20175m; i2 < this.f20176n; i2++) {
                                        obj = m17873a((Object) t, this.f20174l[i2], (int) obj, (AbstractC3263gt<UT, int>) gtVar);
                                    }
                                    if (obj != null) {
                                        gtVar.mo17676b((Object) t, (T) obj);
                                        return;
                                    }
                                    return;
                                }
                        }
                    } else if (a == Integer.MAX_VALUE) {
                        for (int i3 = this.f20175m; i3 < this.f20176n; i3++) {
                            obj = m17873a((Object) t, this.f20174l[i3], (int) obj, (AbstractC3263gt<UT, int>) gtVar);
                        }
                        if (obj != null) {
                            gtVar.mo17676b((Object) t, (T) obj);
                            return;
                        }
                        return;
                    } else {
                        Object a4 = !this.f20170h ? null : dsVar.mo18032a(dqVar, this.f20169g, a);
                        if (a4 != null) {
                            C3179dw<?> b2 = dwVar == null ? dsVar.mo18024b(t) : dwVar;
                            obj = dsVar.mo18029a(gcVar, a4, dqVar, b2, obj, gtVar);
                            dwVar = b2;
                        } else {
                            gtVar.mo17688a(gcVar);
                            if (obj == null) {
                                obj = gtVar.mo17675c(t);
                            }
                            if (!gtVar.m17690a((AbstractC3263gt) obj, gcVar)) {
                                for (int i4 = this.f20175m; i4 < this.f20176n; i4++) {
                                    obj = m17873a((Object) t, this.f20174l[i4], (int) obj, (AbstractC3263gt<UT, int>) gtVar);
                                }
                                if (obj != null) {
                                    gtVar.mo17676b((Object) t, (T) obj);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                } catch (Throwable th) {
                    for (int i5 = this.f20175m; i5 < this.f20176n; i5++) {
                        obj = m17873a((Object) t, this.f20174l[i5], (int) obj, (AbstractC3263gt<UT, int>) gtVar);
                    }
                    if (obj != null) {
                        gtVar.mo17676b((Object) t, (T) obj);
                    }
                    throw th;
                }
            }
        } else {
            throw new NullPointerException();
        }
    }

    /* renamed from: e */
    private static C3265gv m17852e(Object obj) {
        AbstractC3187ed edVar = (AbstractC3187ed) obj;
        C3265gv gvVar = edVar.zzb;
        if (gvVar != C3265gv.m17670a()) {
            return gvVar;
        }
        C3265gv b = C3265gv.m17664b();
        edVar.zzb = b;
        return b;
    }

    /* renamed from: a */
    private static int m17866a(byte[] bArr, int i, int i2, zzim zzimVar, Class<?> cls, C3149cu cuVar) throws IOException {
        switch (C3231fo.f20162a[zzimVar.ordinal()]) {
            case 1:
                int b = C3146cr.m18105b(bArr, i, cuVar);
                cuVar.f20043c = Boolean.valueOf(cuVar.f20042b != 0);
                return b;
            case 2:
                return C3146cr.m18100e(bArr, i, cuVar);
            case 3:
                cuVar.f20043c = Double.valueOf(C3146cr.m18104c(bArr, i));
                return i + 8;
            case 4:
            case 5:
                cuVar.f20043c = Integer.valueOf(C3146cr.m18109a(bArr, i));
                return i + 4;
            case 6:
            case 7:
                cuVar.f20043c = Long.valueOf(C3146cr.m18106b(bArr, i));
                return i + 8;
            case 8:
                cuVar.f20043c = Float.valueOf(C3146cr.m18102d(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int a = C3146cr.m18108a(bArr, i, cuVar);
                cuVar.f20043c = Integer.valueOf(cuVar.f20041a);
                return a;
            case 12:
            case 13:
                int b2 = C3146cr.m18105b(bArr, i, cuVar);
                cuVar.f20043c = Long.valueOf(cuVar.f20042b);
                return b2;
            case 14:
                return C3146cr.m18110a(C3239fw.m17841a().m17840a((Class) cls), bArr, i, i2, cuVar);
            case 15:
                int a2 = C3146cr.m18108a(bArr, i, cuVar);
                cuVar.f20043c = Integer.valueOf(AbstractC3163dh.m18086e(cuVar.f20041a));
                return a2;
            case 16:
                int b3 = C3146cr.m18105b(bArr, i, cuVar);
                cuVar.f20043c = Long.valueOf(AbstractC3163dh.m18088a(cuVar.f20042b));
                return b3;
            case 17:
                return C3146cr.m18101d(bArr, i, cuVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* renamed from: a */
    private final int m17869a(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, C3149cu cuVar) throws IOException {
        int i8;
        AbstractC3201el elVar = (AbstractC3201el) f20164b.getObject(t, j2);
        if (!elVar.mo17937a()) {
            int size = elVar.size();
            elVar = elVar.mo17831a(size == 0 ? 10 : size << 1);
            f20164b.putObject(t, j2, elVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    C3170do doVar = (C3170do) elVar;
                    int a = C3146cr.m18108a(bArr, i, cuVar);
                    int i9 = cuVar.f20041a + a;
                    while (a < i9) {
                        doVar.m18043a(C3146cr.m18104c(bArr, a));
                        a += 8;
                    }
                    if (a == i9) {
                        return a;
                    }
                    throw zzfo.m16606a();
                } else if (i5 == 1) {
                    C3170do doVar2 = (C3170do) elVar;
                    doVar2.m18043a(C3146cr.m18104c(bArr, i));
                    int i10 = i + 8;
                    while (i10 < i2) {
                        int a2 = C3146cr.m18108a(bArr, i10, cuVar);
                        if (i3 != cuVar.f20041a) {
                            return i10;
                        }
                        doVar2.m18043a(C3146cr.m18104c(bArr, a2));
                        i10 = a2 + 8;
                    }
                    return i10;
                }
                break;
            case 19:
            case 36:
                if (i5 == 2) {
                    C3186ec ecVar = (C3186ec) elVar;
                    int a3 = C3146cr.m18108a(bArr, i, cuVar);
                    int i11 = cuVar.f20041a + a3;
                    while (a3 < i11) {
                        ecVar.m18000a(C3146cr.m18102d(bArr, a3));
                        a3 += 4;
                    }
                    if (a3 == i11) {
                        return a3;
                    }
                    throw zzfo.m16606a();
                } else if (i5 == 5) {
                    C3186ec ecVar2 = (C3186ec) elVar;
                    ecVar2.m18000a(C3146cr.m18102d(bArr, i));
                    int i12 = i + 4;
                    while (i12 < i2) {
                        int a4 = C3146cr.m18108a(bArr, i12, cuVar);
                        if (i3 != cuVar.f20041a) {
                            return i12;
                        }
                        ecVar2.m18000a(C3146cr.m18102d(bArr, a4));
                        i12 = a4 + 4;
                    }
                    return i12;
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    C3217fa faVar = (C3217fa) elVar;
                    int a5 = C3146cr.m18108a(bArr, i, cuVar);
                    int i13 = cuVar.f20041a + a5;
                    while (a5 < i13) {
                        a5 = C3146cr.m18105b(bArr, a5, cuVar);
                        faVar.mo17924a(cuVar.f20042b);
                    }
                    if (a5 == i13) {
                        return a5;
                    }
                    throw zzfo.m16606a();
                } else if (i5 == 0) {
                    C3217fa faVar2 = (C3217fa) elVar;
                    int b = C3146cr.m18105b(bArr, i, cuVar);
                    faVar2.mo17924a(cuVar.f20042b);
                    while (b < i2) {
                        int a6 = C3146cr.m18108a(bArr, b, cuVar);
                        if (i3 != cuVar.f20041a) {
                            return b;
                        }
                        b = C3146cr.m18105b(bArr, a6, cuVar);
                        faVar2.mo17924a(cuVar.f20042b);
                    }
                    return b;
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return C3146cr.m18107a(bArr, i, elVar, cuVar);
                }
                if (i5 == 0) {
                    return C3146cr.m18115a(i3, bArr, i, i2, elVar, cuVar);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    C3217fa faVar3 = (C3217fa) elVar;
                    int a7 = C3146cr.m18108a(bArr, i, cuVar);
                    int i14 = cuVar.f20041a + a7;
                    while (a7 < i14) {
                        faVar3.mo17924a(C3146cr.m18106b(bArr, a7));
                        a7 += 8;
                    }
                    if (a7 == i14) {
                        return a7;
                    }
                    throw zzfo.m16606a();
                } else if (i5 == 1) {
                    C3217fa faVar4 = (C3217fa) elVar;
                    faVar4.mo17924a(C3146cr.m18106b(bArr, i));
                    int i15 = i + 8;
                    while (i15 < i2) {
                        int a8 = C3146cr.m18108a(bArr, i15, cuVar);
                        if (i3 != cuVar.f20041a) {
                            return i15;
                        }
                        faVar4.mo17924a(C3146cr.m18106b(bArr, a8));
                        i15 = a8 + 8;
                    }
                    return i15;
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    C3196eg egVar = (C3196eg) elVar;
                    int a9 = C3146cr.m18108a(bArr, i, cuVar);
                    int i16 = cuVar.f20041a + a9;
                    while (a9 < i16) {
                        egVar.m17949d(C3146cr.m18109a(bArr, a9));
                        a9 += 4;
                    }
                    if (a9 == i16) {
                        return a9;
                    }
                    throw zzfo.m16606a();
                } else if (i5 == 5) {
                    C3196eg egVar2 = (C3196eg) elVar;
                    egVar2.m17949d(C3146cr.m18109a(bArr, i));
                    int i17 = i + 4;
                    while (i17 < i2) {
                        int a10 = C3146cr.m18108a(bArr, i17, cuVar);
                        if (i3 != cuVar.f20041a) {
                            return i17;
                        }
                        egVar2.m17949d(C3146cr.m18109a(bArr, a10));
                        i17 = a10 + 4;
                    }
                    return i17;
                }
                break;
            case 25:
            case 42:
                if (i5 == 2) {
                    C3148ct ctVar = (C3148ct) elVar;
                    int a11 = C3146cr.m18108a(bArr, i, cuVar);
                    int i18 = cuVar.f20041a + a11;
                    while (a11 < i18) {
                        a11 = C3146cr.m18105b(bArr, a11, cuVar);
                        ctVar.m18096a(cuVar.f20042b != 0);
                    }
                    if (a11 == i18) {
                        return a11;
                    }
                    throw zzfo.m16606a();
                } else if (i5 == 0) {
                    C3148ct ctVar2 = (C3148ct) elVar;
                    int b2 = C3146cr.m18105b(bArr, i, cuVar);
                    ctVar2.m18096a(cuVar.f20042b != 0);
                    while (b2 < i2) {
                        int a12 = C3146cr.m18108a(bArr, b2, cuVar);
                        if (i3 != cuVar.f20041a) {
                            return b2;
                        }
                        b2 = C3146cr.m18105b(bArr, a12, cuVar);
                        ctVar2.m18096a(cuVar.f20042b != 0);
                    }
                    return b2;
                }
                break;
            case 26:
                if (i5 == 2) {
                    if ((j & IjkMediaMeta.f34418W) == 0) {
                        int a13 = C3146cr.m18108a(bArr, i, cuVar);
                        int i19 = cuVar.f20041a;
                        if (i19 >= 0) {
                            if (i19 == 0) {
                                elVar.add("");
                            } else {
                                elVar.add(new String(bArr, a13, i19, C3195ef.f20126a));
                                a13 += i19;
                            }
                            while (a13 < i2) {
                                int a14 = C3146cr.m18108a(bArr, a13, cuVar);
                                if (i3 != cuVar.f20041a) {
                                    return a13;
                                }
                                a13 = C3146cr.m18108a(bArr, a14, cuVar);
                                int i20 = cuVar.f20041a;
                                if (i20 < 0) {
                                    throw zzfo.m16605b();
                                } else if (i20 == 0) {
                                    elVar.add("");
                                } else {
                                    elVar.add(new String(bArr, a13, i20, C3195ef.f20126a));
                                    a13 += i20;
                                }
                            }
                            return a13;
                        }
                        throw zzfo.m16605b();
                    }
                    int a15 = C3146cr.m18108a(bArr, i, cuVar);
                    int i21 = cuVar.f20041a;
                    if (i21 >= 0) {
                        if (i21 == 0) {
                            elVar.add("");
                        } else {
                            int i22 = a15 + i21;
                            if (C3277hc.m17595a(bArr, a15, i22)) {
                                elVar.add(new String(bArr, a15, i21, C3195ef.f20126a));
                                a15 = i22;
                            } else {
                                throw zzfo.m16599h();
                            }
                        }
                        while (a15 < i2) {
                            int a16 = C3146cr.m18108a(bArr, a15, cuVar);
                            if (i3 != cuVar.f20041a) {
                                return a15;
                            }
                            a15 = C3146cr.m18108a(bArr, a16, cuVar);
                            int i23 = cuVar.f20041a;
                            if (i23 < 0) {
                                throw zzfo.m16605b();
                            } else if (i23 == 0) {
                                elVar.add("");
                            } else {
                                int i24 = a15 + i23;
                                if (C3277hc.m17595a(bArr, a15, i24)) {
                                    elVar.add(new String(bArr, a15, i23, C3195ef.f20126a));
                                    a15 = i24;
                                } else {
                                    throw zzfo.m16599h();
                                }
                            }
                        }
                        return a15;
                    }
                    throw zzfo.m16605b();
                }
                break;
            case 27:
                if (i5 == 2) {
                    return C3146cr.m18112a(m17887a(i6), i3, bArr, i, i2, elVar, cuVar);
                }
                break;
            case 28:
                if (i5 == 2) {
                    int a17 = C3146cr.m18108a(bArr, i, cuVar);
                    int i25 = cuVar.f20041a;
                    if (i25 < 0) {
                        throw zzfo.m16605b();
                    } else if (i25 <= bArr.length - a17) {
                        if (i25 == 0) {
                            elVar.add(zzdu.zza);
                        } else {
                            elVar.add(zzdu.zza(bArr, a17, i25));
                            a17 += i25;
                        }
                        while (a17 < i2) {
                            int a18 = C3146cr.m18108a(bArr, a17, cuVar);
                            if (i3 != cuVar.f20041a) {
                                return a17;
                            }
                            a17 = C3146cr.m18108a(bArr, a18, cuVar);
                            int i26 = cuVar.f20041a;
                            if (i26 < 0) {
                                throw zzfo.m16605b();
                            } else if (i26 > bArr.length - a17) {
                                throw zzfo.m16606a();
                            } else if (i26 == 0) {
                                elVar.add(zzdu.zza);
                            } else {
                                elVar.add(zzdu.zza(bArr, a17, i26));
                                a17 += i26;
                            }
                        }
                        return a17;
                    } else {
                        throw zzfo.m16606a();
                    }
                }
                break;
            case 30:
            case 44:
                if (i5 == 2) {
                    i8 = C3146cr.m18107a(bArr, i, elVar, cuVar);
                } else if (i5 == 0) {
                    i8 = C3146cr.m18115a(i3, bArr, i, i2, elVar, cuVar);
                }
                AbstractC3187ed edVar = (AbstractC3187ed) t;
                C3265gv gvVar = edVar.zzb;
                if (gvVar == C3265gv.m17670a()) {
                    gvVar = null;
                }
                C3265gv gvVar2 = (C3265gv) C3247gd.m17771a(i4, elVar, m17858c(i6), gvVar, this.f20179q);
                if (gvVar2 != null) {
                    edVar.zzb = gvVar2;
                }
                return i8;
            case 33:
            case 47:
                if (i5 == 2) {
                    C3196eg egVar3 = (C3196eg) elVar;
                    int a19 = C3146cr.m18108a(bArr, i, cuVar);
                    int i27 = cuVar.f20041a + a19;
                    while (a19 < i27) {
                        a19 = C3146cr.m18108a(bArr, a19, cuVar);
                        egVar3.m17949d(AbstractC3163dh.m18086e(cuVar.f20041a));
                    }
                    if (a19 == i27) {
                        return a19;
                    }
                    throw zzfo.m16606a();
                } else if (i5 == 0) {
                    C3196eg egVar4 = (C3196eg) elVar;
                    int a20 = C3146cr.m18108a(bArr, i, cuVar);
                    egVar4.m17949d(AbstractC3163dh.m18086e(cuVar.f20041a));
                    while (a20 < i2) {
                        int a21 = C3146cr.m18108a(bArr, a20, cuVar);
                        if (i3 != cuVar.f20041a) {
                            return a20;
                        }
                        a20 = C3146cr.m18108a(bArr, a21, cuVar);
                        egVar4.m17949d(AbstractC3163dh.m18086e(cuVar.f20041a));
                    }
                    return a20;
                }
                break;
            case 34:
            case 48:
                if (i5 == 2) {
                    C3217fa faVar5 = (C3217fa) elVar;
                    int a22 = C3146cr.m18108a(bArr, i, cuVar);
                    int i28 = cuVar.f20041a + a22;
                    while (a22 < i28) {
                        a22 = C3146cr.m18105b(bArr, a22, cuVar);
                        faVar5.mo17924a(AbstractC3163dh.m18088a(cuVar.f20042b));
                    }
                    if (a22 == i28) {
                        return a22;
                    }
                    throw zzfo.m16606a();
                } else if (i5 == 0) {
                    C3217fa faVar6 = (C3217fa) elVar;
                    int b3 = C3146cr.m18105b(bArr, i, cuVar);
                    faVar6.mo17924a(AbstractC3163dh.m18088a(cuVar.f20042b));
                    while (b3 < i2) {
                        int a23 = C3146cr.m18108a(bArr, b3, cuVar);
                        if (i3 != cuVar.f20041a) {
                            return b3;
                        }
                        b3 = C3146cr.m18105b(bArr, a23, cuVar);
                        faVar6.mo17924a(AbstractC3163dh.m18088a(cuVar.f20042b));
                    }
                    return b3;
                }
                break;
            case 49:
                if (i5 == 3) {
                    AbstractC3245gb a24 = m17887a(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int a25 = C3146cr.m18111a(a24, bArr, i, i2, i29, cuVar);
                    elVar.add(cuVar.f20043c);
                    while (a25 < i2) {
                        int a26 = C3146cr.m18108a(bArr, a25, cuVar);
                        if (i3 != cuVar.f20041a) {
                            return a25;
                        }
                        a25 = C3146cr.m18111a(a24, bArr, a26, i2, i29, cuVar);
                        elVar.add(cuVar.f20043c);
                    }
                    return a25;
                }
                break;
        }
        return i;
    }

    /* renamed from: a */
    private final <K, V> int m17868a(T t, byte[] bArr, int i, int i2, int i3, long j, C3149cu cuVar) throws IOException {
        int i4;
        Unsafe unsafe = f20164b;
        Object b = m17865b(i3);
        Object object = unsafe.getObject(t, j);
        if (this.f20181s.mo17909c(object)) {
            Object e = this.f20181s.mo17907e(b);
            this.f20181s.mo17911a(e, object);
            unsafe.putObject(t, j, e);
            object = e;
        }
        C3220fd<?, ?> f = this.f20181s.mo17906f(b);
        Map<?, ?> a = this.f20181s.mo17912a(object);
        int a2 = C3146cr.m18108a(bArr, i, cuVar);
        int i5 = cuVar.f20041a;
        if (i5 < 0 || i5 > i2 - a2) {
            throw zzfo.m16606a();
        }
        int i6 = i5 + a2;
        Object obj = (K) f.f20157b;
        Object obj2 = (V) f.f20159d;
        while (a2 < i6) {
            int i7 = a2 + 1;
            int i8 = bArr[a2];
            if (i8 < 0) {
                int a3 = C3146cr.m18113a(i8, bArr, i7, cuVar);
                i8 = cuVar.f20041a;
                i4 = a3;
            } else {
                i4 = i7;
            }
            int i9 = i8 & 7;
            switch (i8 >>> 3) {
                case 1:
                    if (i9 != f.f20156a.zzb()) {
                        break;
                    } else {
                        a2 = m17866a(bArr, i4, i2, f.f20156a, (Class<?>) null, cuVar);
                        obj = (K) cuVar.f20043c;
                        continue;
                    }
                case 2:
                    if (i9 != f.f20158c.zzb()) {
                        break;
                    } else {
                        a2 = m17866a(bArr, i4, i2, f.f20158c, f.f20159d.getClass(), cuVar);
                        obj2 = (V) cuVar.f20043c;
                        continue;
                    }
            }
            a2 = C3146cr.m18116a(i8, bArr, i4, i2, cuVar);
        }
        if (a2 == i6) {
            a.put(obj, obj2);
            return i6;
        }
        throw zzfo.m16600g();
    }

    /* renamed from: a */
    private final int m17870a(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, C3149cu cuVar) throws IOException {
        int i9;
        Unsafe unsafe = f20164b;
        long j2 = this.f20165c[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(C3146cr.m18104c(bArr, i)));
                    i9 = i + 8;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(C3146cr.m18102d(bArr, i)));
                    i9 = i + 4;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 53:
            case 54:
                if (i5 == 0) {
                    i9 = C3146cr.m18105b(bArr, i, cuVar);
                    unsafe.putObject(t, j, Long.valueOf(cuVar.f20042b));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 55:
            case 62:
                if (i5 == 0) {
                    i9 = C3146cr.m18108a(bArr, i, cuVar);
                    unsafe.putObject(t, j, Integer.valueOf(cuVar.f20041a));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(C3146cr.m18106b(bArr, i)));
                    i9 = i + 8;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(C3146cr.m18109a(bArr, i)));
                    i9 = i + 4;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 58:
                if (i5 == 0) {
                    i9 = C3146cr.m18105b(bArr, i, cuVar);
                    unsafe.putObject(t, j, Boolean.valueOf(cuVar.f20042b != 0));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 59:
                if (i5 == 2) {
                    int a = C3146cr.m18108a(bArr, i, cuVar);
                    int i10 = cuVar.f20041a;
                    if (i10 == 0) {
                        unsafe.putObject(t, j, "");
                    } else if ((i6 & 536870912) == 0 || C3277hc.m17595a(bArr, a, a + i10)) {
                        unsafe.putObject(t, j, new String(bArr, a, i10, C3195ef.f20126a));
                        a += i10;
                    } else {
                        throw zzfo.m16599h();
                    }
                    unsafe.putInt(t, j2, i4);
                    return a;
                }
                return i;
            case 60:
                if (i5 == 2) {
                    int a2 = C3146cr.m18110a(m17887a(i8), bArr, i, i2, cuVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, cuVar.f20043c);
                    } else {
                        unsafe.putObject(t, j, C3195ef.m17957a(object, cuVar.f20043c));
                    }
                    unsafe.putInt(t, j2, i4);
                    return a2;
                }
                return i;
            case 61:
                if (i5 == 2) {
                    i9 = C3146cr.m18100e(bArr, i, cuVar);
                    unsafe.putObject(t, j, cuVar.f20043c);
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 63:
                if (i5 == 0) {
                    int a3 = C3146cr.m18108a(bArr, i, cuVar);
                    int i11 = cuVar.f20041a;
                    AbstractC3200ek c = m17858c(i8);
                    if (c == null || c.mo17945a(i11)) {
                        unsafe.putObject(t, j, Integer.valueOf(i11));
                        i9 = a3;
                        unsafe.putInt(t, j2, i4);
                        return i9;
                    }
                    m17852e(t).m17669a(i3, Long.valueOf(i11));
                    return a3;
                }
                return i;
            case 66:
                if (i5 == 0) {
                    i9 = C3146cr.m18108a(bArr, i, cuVar);
                    unsafe.putObject(t, j, Integer.valueOf(AbstractC3163dh.m18086e(cuVar.f20041a)));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 67:
                if (i5 == 0) {
                    i9 = C3146cr.m18105b(bArr, i, cuVar);
                    unsafe.putObject(t, j, Long.valueOf(AbstractC3163dh.m18088a(cuVar.f20042b)));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 68:
                if (i5 == 3) {
                    i9 = C3146cr.m18111a(m17887a(i8), bArr, i, i2, (i3 & (-8)) | 4, cuVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, cuVar.f20043c);
                    } else {
                        unsafe.putObject(t, j, C3195ef.m17957a(object2, cuVar.f20043c));
                    }
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            default:
                return i;
        }
    }

    /* renamed from: a */
    private final AbstractC3245gb m17887a(int i) {
        int i2 = (i / 3) << 1;
        AbstractC3245gb gbVar = (AbstractC3245gb) this.f20166d[i2];
        if (gbVar != null) {
            return gbVar;
        }
        AbstractC3245gb<T> a = C3239fw.m17841a().m17840a((Class) ((Class) this.f20166d[i2 + 1]));
        this.f20166d[i2] = a;
        return a;
    }

    /* renamed from: b */
    private final Object m17865b(int i) {
        return this.f20166d[(i / 3) << 1];
    }

    /* renamed from: c */
    private final AbstractC3200ek m17858c(int i) {
        return (AbstractC3200ek) this.f20166d[((i / 3) << 1) + 1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0562, code lost:
        if (r0 == r4) goto L_0x056a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0564, code lost:
        r26.putInt(r11, r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x056a, code lost:
        r0 = null;
        r1 = r8.f20175m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x056f, code lost:
        if (r1 >= r8.f20176n) goto L_0x0580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0571, code lost:
        r0 = (com.google.android.gms.internal.measurement.C3265gv) r8.m17873a((java.lang.Object) r11, r8.f20174l[r1], (int) r0, (com.google.android.gms.internal.measurement.AbstractC3263gt<UT, int>) r8.f20179q);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0580, code lost:
        if (r0 == null) goto L_0x0587;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0582, code lost:
        r8.f20179q.mo17676b((java.lang.Object) r11, (T) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0587, code lost:
        if (r6 != 0) goto L_0x0593;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x058b, code lost:
        if (r2 != r32) goto L_0x058e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0592, code lost:
        throw com.google.android.gms.internal.measurement.zzfo.m16600g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0595, code lost:
        if (r2 > r32) goto L_0x059a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0597, code lost:
        if (r3 != r6) goto L_0x059a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0599, code lost:
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x059e, code lost:
        throw com.google.android.gms.internal.measurement.zzfo.m16600g();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m17867a(T r29, byte[] r30, int r31, int r32, int r33, com.google.android.gms.internal.measurement.C3149cu r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3232fp.m17867a(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.cu):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: a */
    public final void mo17822a(T t, byte[] bArr, int i, int i2, C3149cu cuVar) throws IOException {
        byte b;
        int i3;
        int i4;
        int i5;
        C3232fp<T> fpVar = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i6 = i2;
        C3149cu cuVar2 = cuVar;
        if (fpVar.f20172j) {
            Unsafe unsafe = f20164b;
            int i7 = -1;
            int i8 = i;
            int i9 = -1;
            int i10 = 0;
            while (i8 < i6) {
                int i11 = i8 + 1;
                byte b2 = bArr2[i8];
                if (b2 < 0) {
                    i3 = C3146cr.m18113a(b2, bArr2, i11, cuVar2);
                    b = cuVar2.f20041a;
                } else {
                    b = b2;
                    i3 = i11;
                }
                int i12 = b >>> 3;
                int i13 = b & 7;
                if (i12 > i9) {
                    i4 = fpVar.m17886a(i12, i10 / 3);
                } else {
                    i4 = fpVar.m17848g(i12);
                }
                if (i4 == i7) {
                    i9 = i12;
                    i5 = i3;
                    unsafe = unsafe;
                    i10 = 0;
                } else {
                    int i14 = fpVar.f20165c[i4 + 1];
                    int i15 = (267386880 & i14) >>> 20;
                    long j = 1048575 & i14;
                    if (i15 <= 17) {
                        boolean z = true;
                        switch (i15) {
                            case 0:
                                if (i13 != 1) {
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    i10 = i4;
                                    break;
                                } else {
                                    C3269gz.m17649a(t2, j, C3146cr.m18104c(bArr2, i3));
                                    i8 = i3 + 8;
                                    i9 = i12;
                                    i10 = i4;
                                    i7 = -1;
                                    continue;
                                }
                            case 1:
                                if (i13 != 5) {
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    i10 = i4;
                                    break;
                                } else {
                                    C3269gz.m17648a((Object) t2, j, C3146cr.m18102d(bArr2, i3));
                                    i8 = i3 + 4;
                                    i9 = i12;
                                    i10 = i4;
                                    i7 = -1;
                                    continue;
                                }
                            case 2:
                            case 3:
                                if (i13 != 0) {
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    i10 = i4;
                                    break;
                                } else {
                                    int b3 = C3146cr.m18105b(bArr2, i3, cuVar2);
                                    unsafe.putLong(t, j, cuVar2.f20042b);
                                    i8 = b3;
                                    i9 = i12;
                                    i10 = i4;
                                    i7 = -1;
                                    continue;
                                }
                            case 4:
                            case 11:
                                if (i13 != 0) {
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    i10 = i4;
                                    break;
                                } else {
                                    i8 = C3146cr.m18108a(bArr2, i3, cuVar2);
                                    unsafe.putInt(t2, j, cuVar2.f20041a);
                                    i9 = i12;
                                    i10 = i4;
                                    i7 = -1;
                                    continue;
                                }
                            case 5:
                            case 14:
                                if (i13 != 1) {
                                    i10 = i4;
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    break;
                                } else {
                                    unsafe.putLong(t, j, C3146cr.m18106b(bArr2, i3));
                                    i8 = i3 + 8;
                                    i9 = i12;
                                    i10 = i4;
                                    i7 = -1;
                                    continue;
                                }
                            case 6:
                            case 13:
                                if (i13 != 5) {
                                    i10 = i4;
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    break;
                                } else {
                                    unsafe.putInt(t2, j, C3146cr.m18109a(bArr2, i3));
                                    i8 = i3 + 4;
                                    i10 = i4;
                                    i9 = i12;
                                    i7 = -1;
                                    continue;
                                }
                            case 7:
                                if (i13 != 0) {
                                    i10 = i4;
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    break;
                                } else {
                                    int b4 = C3146cr.m18105b(bArr2, i3, cuVar2);
                                    if (cuVar2.f20042b == 0) {
                                        z = false;
                                    }
                                    C3269gz.m17644a(t2, j, z);
                                    i8 = b4;
                                    i10 = i4;
                                    i9 = i12;
                                    i7 = -1;
                                    continue;
                                }
                            case 8:
                                if (i13 != 2) {
                                    i10 = i4;
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    break;
                                } else {
                                    if ((536870912 & i14) == 0) {
                                        i8 = C3146cr.m18103c(bArr2, i3, cuVar2);
                                    } else {
                                        i8 = C3146cr.m18101d(bArr2, i3, cuVar2);
                                    }
                                    unsafe.putObject(t2, j, cuVar2.f20043c);
                                    i10 = i4;
                                    i9 = i12;
                                    i7 = -1;
                                    continue;
                                }
                            case 9:
                                if (i13 != 2) {
                                    i10 = i4;
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    break;
                                } else {
                                    i8 = C3146cr.m18110a(fpVar.m17887a(i4), bArr2, i3, i6, cuVar2);
                                    Object object = unsafe.getObject(t2, j);
                                    if (object == null) {
                                        unsafe.putObject(t2, j, cuVar2.f20043c);
                                    } else {
                                        unsafe.putObject(t2, j, C3195ef.m17957a(object, cuVar2.f20043c));
                                    }
                                    i10 = i4;
                                    i9 = i12;
                                    i7 = -1;
                                    continue;
                                }
                            case 10:
                                if (i13 != 2) {
                                    i10 = i4;
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    break;
                                } else {
                                    i8 = C3146cr.m18100e(bArr2, i3, cuVar2);
                                    unsafe.putObject(t2, j, cuVar2.f20043c);
                                    i10 = i4;
                                    i9 = i12;
                                    i7 = -1;
                                    continue;
                                }
                            case 12:
                                if (i13 != 0) {
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    i10 = i4;
                                    break;
                                } else {
                                    i8 = C3146cr.m18108a(bArr2, i3, cuVar2);
                                    unsafe.putInt(t2, j, cuVar2.f20041a);
                                    i9 = i12;
                                    i10 = i4;
                                    i7 = -1;
                                    continue;
                                }
                            case 15:
                                if (i13 != 0) {
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    i10 = i4;
                                    break;
                                } else {
                                    i8 = C3146cr.m18108a(bArr2, i3, cuVar2);
                                    unsafe.putInt(t2, j, AbstractC3163dh.m18086e(cuVar2.f20041a));
                                    i9 = i12;
                                    i10 = i4;
                                    i7 = -1;
                                    continue;
                                }
                            case 16:
                                if (i13 != 0) {
                                    i10 = i4;
                                    i9 = i12;
                                    i5 = i3;
                                    unsafe = unsafe;
                                    break;
                                } else {
                                    int b5 = C3146cr.m18105b(bArr2, i3, cuVar2);
                                    unsafe.putLong(t, j, AbstractC3163dh.m18088a(cuVar2.f20042b));
                                    i8 = b5;
                                    i9 = i12;
                                    i10 = i4;
                                    i7 = -1;
                                    continue;
                                }
                            default:
                                i10 = i4;
                                i9 = i12;
                                i5 = i3;
                                unsafe = unsafe;
                                break;
                        }
                    } else if (i15 != 27) {
                        i10 = i4;
                        if (i15 <= 49) {
                            i9 = i12;
                            unsafe = unsafe;
                            i8 = m17869a((C3232fp<T>) t, bArr, i3, i2, b, i12, i13, i10, i14, i15, j, cuVar);
                            if (i8 == i3) {
                                i5 = i8;
                            } else {
                                t2 = t;
                                bArr2 = bArr;
                                cuVar2 = cuVar;
                                unsafe = unsafe;
                                i10 = i10;
                                i9 = i9;
                                i7 = -1;
                                i6 = i2;
                                fpVar = this;
                            }
                        } else {
                            i9 = i12;
                            i5 = i3;
                            unsafe = unsafe;
                            if (i15 != 50) {
                                i8 = m17870a((C3232fp<T>) t, bArr, i5, i2, b, i9, i13, i14, i15, j, i10, cuVar);
                                if (i8 == i5) {
                                    i5 = i8;
                                } else {
                                    t2 = t;
                                    bArr2 = bArr;
                                    cuVar2 = cuVar;
                                    unsafe = unsafe;
                                    i10 = i10;
                                    i9 = i9;
                                    i7 = -1;
                                    i6 = i2;
                                    fpVar = this;
                                }
                            } else if (i13 == 2) {
                                i8 = m17868a((C3232fp<T>) t, bArr, i5, i2, i10, j, cuVar);
                                if (i8 == i5) {
                                    i5 = i8;
                                } else {
                                    t2 = t;
                                    bArr2 = bArr;
                                    cuVar2 = cuVar;
                                    unsafe = unsafe;
                                    i10 = i10;
                                    i9 = i9;
                                    i7 = -1;
                                    i6 = i2;
                                    fpVar = this;
                                }
                            }
                        }
                    } else if (i13 == 2) {
                        AbstractC3201el elVar = (AbstractC3201el) unsafe.getObject(t2, j);
                        if (!elVar.mo17937a()) {
                            int size = elVar.size();
                            elVar = elVar.mo17831a(size == 0 ? 10 : size << 1);
                            unsafe.putObject(t2, j, elVar);
                        }
                        i8 = C3146cr.m18112a(fpVar.m17887a(i4), b, bArr, i3, i2, elVar, cuVar);
                        i9 = i12;
                        i10 = i4;
                        i7 = -1;
                    } else {
                        i10 = i4;
                        i9 = i12;
                        i5 = i3;
                        unsafe = unsafe;
                    }
                }
                i8 = C3146cr.m18114a(b, bArr, i5, i2, m17852e(t), cuVar);
                t2 = t;
                bArr2 = bArr;
                cuVar2 = cuVar;
                i7 = -1;
                i6 = i2;
                fpVar = this;
            }
            if (i8 != i6) {
                throw zzfo.m16600g();
            }
            return;
        }
        m17867a((C3232fp<T>) t, bArr, i, i2, 0, cuVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: c */
    public final void mo17819c(T t) {
        int i;
        int i2 = this.f20175m;
        while (true) {
            i = this.f20176n;
            if (i2 >= i) {
                break;
            }
            long d = m17855d(this.f20174l[i2]) & 1048575;
            Object f = C3269gz.m17622f(t, d);
            if (f != null) {
                C3269gz.m17645a(t, d, this.f20181s.mo17908d(f));
            }
            i2++;
        }
        int length = this.f20174l.length;
        while (i < length) {
            this.f20178p.mo17928b(t, this.f20174l[i]);
            i++;
        }
        this.f20179q.mo17673d(t);
        if (this.f20170h) {
            this.f20180r.mo18023c(t);
        }
    }

    /* renamed from: a */
    private final <UT, UB> UB m17873a(Object obj, int i, UB ub, AbstractC3263gt<UT, UB> gtVar) {
        AbstractC3200ek c;
        int i2 = this.f20165c[i];
        Object f = C3269gz.m17622f(obj, m17855d(i) & 1048575);
        return (f == null || (c = m17858c(i)) == null) ? ub : (UB) m17885a(i, i2, this.f20181s.mo17912a(f), c, (AbstractC3200ek) ub, (AbstractC3263gt<UT, AbstractC3200ek>) gtVar);
    }

    /* renamed from: a */
    private final <K, V, UT, UB> UB m17885a(int i, int i2, Map<K, V> map, AbstractC3200ek ekVar, UB ub, AbstractC3263gt<UT, UB> gtVar) {
        C3220fd<?, ?> f = this.f20181s.mo17906f(m17865b(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!ekVar.mo17945a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = gtVar.mo17689a();
                }
                C3159dd b = zzdu.m16693b(C3221fe.m17918a(f, next.getKey(), next.getValue()));
                try {
                    C3221fe.m17917a(b.m18092b(), f, next.getKey(), next.getValue());
                    gtVar.mo17684a((AbstractC3263gt<UT, UB>) ub, i2, b.m18093a());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0104, code lost:
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14, types: [com.google.android.gms.internal.measurement.gb] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.android.gms.internal.measurement.gb] */
    /* JADX WARN: Unknown variable types count: 1 */
    @Override // com.google.android.gms.internal.measurement.AbstractC3245gb
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo17818d(T r14) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3232fp.mo17818d(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static boolean m17875a(Object obj, int i, AbstractC3245gb gbVar) {
        return gbVar.mo17818d(C3269gz.m17622f(obj, i & 1048575));
    }

    /* renamed from: a */
    private static void m17884a(int i, Object obj, AbstractC3289ho hoVar) throws IOException {
        if (obj instanceof String) {
            hoVar.mo17557a(i, (String) obj);
        } else {
            hoVar.mo17560a(i, (zzdu) obj);
        }
    }

    /* renamed from: a */
    private final void m17874a(Object obj, int i, AbstractC3246gc gcVar) throws IOException {
        if (m17850f(i)) {
            C3269gz.m17645a(obj, i & 1048575, gcVar.mo17788m());
        } else if (this.f20171i) {
            C3269gz.m17645a(obj, i & 1048575, gcVar.mo17790l());
        } else {
            C3269gz.m17645a(obj, i & 1048575, gcVar.mo17786n());
        }
    }

    /* renamed from: d */
    private final int m17855d(int i) {
        return this.f20165c[i + 1];
    }

    /* renamed from: e */
    private final int m17853e(int i) {
        return this.f20165c[i + 2];
    }

    /* renamed from: b */
    private static <T> double m17861b(T t, long j) {
        return ((Double) C3269gz.m17622f(t, j)).doubleValue();
    }

    /* renamed from: c */
    private static <T> float m17857c(T t, long j) {
        return ((Float) C3269gz.m17622f(t, j)).floatValue();
    }

    /* renamed from: d */
    private static <T> int m17854d(T t, long j) {
        return ((Integer) C3269gz.m17622f(t, j)).intValue();
    }

    /* renamed from: e */
    private static <T> long m17851e(T t, long j) {
        return ((Long) C3269gz.m17622f(t, j)).longValue();
    }

    /* renamed from: f */
    private static <T> boolean m17849f(T t, long j) {
        return ((Boolean) C3269gz.m17622f(t, j)).booleanValue();
    }

    /* renamed from: c */
    private final boolean m17856c(T t, T t2, int i) {
        return m17878a((C3232fp<T>) t, i) == m17878a((C3232fp<T>) t2, i);
    }

    /* renamed from: a */
    private final boolean m17876a(T t, int i, int i2, int i3) {
        if (this.f20172j) {
            return m17878a((C3232fp<T>) t, i);
        }
        return (i2 & i3) != 0;
    }

    /* renamed from: a */
    private final boolean m17878a(T t, int i) {
        if (this.f20172j) {
            int d = m17855d(i);
            long j = d & 1048575;
            switch ((d & 267386880) >>> 20) {
                case 0:
                    return C3269gz.m17625e(t, j) != 0.0d;
                case 1:
                    return C3269gz.m17629d(t, j) != 0.0f;
                case 2:
                    return C3269gz.m17639b(t, j) != 0;
                case 3:
                    return C3269gz.m17639b(t, j) != 0;
                case 4:
                    return C3269gz.m17651a(t, j) != 0;
                case 5:
                    return C3269gz.m17639b(t, j) != 0;
                case 6:
                    return C3269gz.m17651a(t, j) != 0;
                case 7:
                    return C3269gz.m17634c(t, j);
                case 8:
                    Object f = C3269gz.m17622f(t, j);
                    if (f instanceof String) {
                        return !((String) f).isEmpty();
                    }
                    if (f instanceof zzdu) {
                        return !zzdu.zza.equals(f);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return C3269gz.m17622f(t, j) != null;
                case 10:
                    return !zzdu.zza.equals(C3269gz.m17622f(t, j));
                case 11:
                    return C3269gz.m17651a(t, j) != 0;
                case 12:
                    return C3269gz.m17651a(t, j) != 0;
                case 13:
                    return C3269gz.m17651a(t, j) != 0;
                case 14:
                    return C3269gz.m17639b(t, j) != 0;
                case 15:
                    return C3269gz.m17651a(t, j) != 0;
                case 16:
                    return C3269gz.m17639b(t, j) != 0;
                case 17:
                    return C3269gz.m17622f(t, j) != null;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            int e = m17853e(i);
            return (C3269gz.m17651a(t, (long) (e & 1048575)) & (1 << (e >>> 20))) != 0;
        }
    }

    /* renamed from: b */
    private final void m17863b(T t, int i) {
        if (!this.f20172j) {
            int e = m17853e(i);
            long j = e & 1048575;
            C3269gz.m17647a((Object) t, j, C3269gz.m17651a(t, j) | (1 << (e >>> 20)));
        }
    }

    /* renamed from: a */
    private final boolean m17877a(T t, int i, int i2) {
        return C3269gz.m17651a(t, (long) (m17853e(i2) & 1048575)) == i;
    }

    /* renamed from: b */
    private final void m17862b(T t, int i, int i2) {
        C3269gz.m17647a((Object) t, m17853e(i2) & 1048575, i);
    }

    /* renamed from: g */
    private final int m17848g(int i) {
        if (i < this.f20167e || i > this.f20168f) {
            return -1;
        }
        return m17864b(i, 0);
    }

    /* renamed from: a */
    private final int m17886a(int i, int i2) {
        if (i < this.f20167e || i > this.f20168f) {
            return -1;
        }
        return m17864b(i, i2);
    }

    /* renamed from: b */
    private final int m17864b(int i, int i2) {
        int length = (this.f20165c.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.f20165c[i4];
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
}

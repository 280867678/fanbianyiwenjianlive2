package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3550ed;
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
public final class C3595fp<T> implements AbstractC3608gb<T> {

    /* renamed from: a */
    private static final int[] f22189a = new int[0];

    /* renamed from: b */
    private static final Unsafe f22190b = C3632gz.m20221c();

    /* renamed from: c */
    private final int[] f22191c;

    /* renamed from: d */
    private final Object[] f22192d;

    /* renamed from: e */
    private final int f22193e;

    /* renamed from: f */
    private final int f22194f;

    /* renamed from: g */
    private final AbstractC3591fl f22195g;

    /* renamed from: h */
    private final boolean f22196h;

    /* renamed from: i */
    private final boolean f22197i;

    /* renamed from: j */
    private final boolean f22198j;

    /* renamed from: k */
    private final boolean f22199k;

    /* renamed from: l */
    private final int[] f22200l;

    /* renamed from: m */
    private final int f22201m;

    /* renamed from: n */
    private final int f22202n;

    /* renamed from: o */
    private final AbstractC3599ft f22203o;

    /* renamed from: p */
    private final AbstractC3574ev f22204p;

    /* renamed from: q */
    private final AbstractC3626gt<?, ?> f22205q;

    /* renamed from: r */
    private final AbstractC3538ds<?> f22206r;

    /* renamed from: s */
    private final AbstractC3585ff f22207s;

    private C3595fp(int[] iArr, Object[] objArr, int i, int i2, AbstractC3591fl flVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, AbstractC3599ft ftVar, AbstractC3574ev evVar, AbstractC3626gt<?, ?> gtVar, AbstractC3538ds<?> dsVar, AbstractC3585ff ffVar) {
        this.f22191c = iArr;
        this.f22192d = objArr;
        this.f22193e = i;
        this.f22194f = i2;
        this.f22197i = flVar instanceof AbstractC3550ed;
        this.f22198j = z;
        this.f22196h = dsVar != null && dsVar.mo20616a(flVar);
        this.f22199k = false;
        this.f22200l = iArr2;
        this.f22201m = i3;
        this.f22202n = i4;
        this.f22203o = ftVar;
        this.f22204p = evVar;
        this.f22205q = gtVar;
        this.f22206r = dsVar;
        this.f22195g = flVar;
        this.f22207s = ffVar;
    }

    /* renamed from: f */
    private static boolean m20435f(int i) {
        return (i & 536870912) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> C3595fp<T> m20465a(Class<T> cls, AbstractC3589fj fjVar, AbstractC3599ft ftVar, AbstractC3574ev evVar, AbstractC3626gt<?, ?> gtVar, AbstractC3538ds<?> dsVar, AbstractC3585ff ffVar) {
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
        if (fjVar instanceof C3605fz) {
            C3605fz fzVar = (C3605fz) fjVar;
            int i30 = 0;
            boolean z = fzVar.mo20280a() == AbstractC3550ed.C3555e.f22145i;
            String d = fzVar.m20418d();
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
                iArr = f22189a;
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
            Unsafe unsafe = f22190b;
            Object[] e = fzVar.m20417e();
            Class<?> cls2 = fzVar.mo20278c().getClass();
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
                        field2 = m20464a(cls2, (String) obj);
                        e[i79] = field2;
                        i6 = i6;
                    }
                    i12 = (int) unsafe.objectFieldOffset(field2);
                    int i80 = i79 + 1;
                    Object obj2 = e[i80];
                    if (obj2 instanceof Field) {
                        field3 = (Field) obj2;
                    } else {
                        field3 = m20464a(cls2, (String) obj2);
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
                    Field a = m20464a(cls2, (String) e[i8]);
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
                                field = m20464a(cls2, (String) obj3);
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
            return new C3595fp<>(iArr2, objArr, i6, i5, fzVar.mo20278c(), z, false, iArr, i30, i62, ftVar, evVar, gtVar, dsVar, ffVar);
        }
        ((C3623gq) fjVar).mo20280a();
        int i90 = AbstractC3550ed.C3555e.f22145i;
        throw new NoSuchMethodError();
    }

    /* renamed from: a */
    private static Field m20464a(Class<?> cls, String str) {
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

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    public final T mo20412a() {
        return (T) this.f22203o.mo20430a(this.f22195g);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    public final boolean mo20408a(T t, T t2) {
        int length = this.f22191c.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i < length) {
                int d = m20440d(i);
                long j = d & 1048575;
                switch ((d & 267386880) >>> 20) {
                    case 0:
                        if (!m20441c(t, t2, i) || Double.doubleToLongBits(C3632gz.m20210e(t, j)) != Double.doubleToLongBits(C3632gz.m20210e(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                    case 1:
                        if (!m20441c(t, t2, i) || Float.floatToIntBits(C3632gz.m20214d(t, j)) != Float.floatToIntBits(C3632gz.m20214d(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                    case 2:
                        if (!m20441c(t, t2, i) || C3632gz.m20224b(t, j) != C3632gz.m20224b(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 3:
                        if (!m20441c(t, t2, i) || C3632gz.m20224b(t, j) != C3632gz.m20224b(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 4:
                        if (!m20441c(t, t2, i) || C3632gz.m20236a(t, j) != C3632gz.m20236a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 5:
                        if (!m20441c(t, t2, i) || C3632gz.m20224b(t, j) != C3632gz.m20224b(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 6:
                        if (!m20441c(t, t2, i) || C3632gz.m20236a(t, j) != C3632gz.m20236a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 7:
                        if (!m20441c(t, t2, i) || C3632gz.m20219c(t, j) != C3632gz.m20219c(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 8:
                        if (!m20441c(t, t2, i) || !C3610gd.m20346a(C3632gz.m20207f(t, j), C3632gz.m20207f(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                    case 9:
                        if (!m20441c(t, t2, i) || !C3610gd.m20346a(C3632gz.m20207f(t, j), C3632gz.m20207f(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                    case 10:
                        if (!m20441c(t, t2, i) || !C3610gd.m20346a(C3632gz.m20207f(t, j), C3632gz.m20207f(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                    case 11:
                        if (!m20441c(t, t2, i) || C3632gz.m20236a(t, j) != C3632gz.m20236a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 12:
                        if (!m20441c(t, t2, i) || C3632gz.m20236a(t, j) != C3632gz.m20236a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 13:
                        if (!m20441c(t, t2, i) || C3632gz.m20236a(t, j) != C3632gz.m20236a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 14:
                        if (!m20441c(t, t2, i) || C3632gz.m20224b(t, j) != C3632gz.m20224b(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 15:
                        if (!m20441c(t, t2, i) || C3632gz.m20236a(t, j) != C3632gz.m20236a(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 16:
                        if (!m20441c(t, t2, i) || C3632gz.m20224b(t, j) != C3632gz.m20224b(t2, j)) {
                            z = false;
                            break;
                        }
                        break;
                    case 17:
                        if (!m20441c(t, t2, i) || !C3610gd.m20346a(C3632gz.m20207f(t, j), C3632gz.m20207f(t2, j))) {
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
                        z = C3610gd.m20346a(C3632gz.m20207f(t, j), C3632gz.m20207f(t2, j));
                        break;
                    case 50:
                        z = C3610gd.m20346a(C3632gz.m20207f(t, j), C3632gz.m20207f(t2, j));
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
                        long e = m20438e(i) & 1048575;
                        if (C3632gz.m20236a(t, e) != C3632gz.m20236a(t2, e) || !C3610gd.m20346a(C3632gz.m20207f(t, j), C3632gz.m20207f(t2, j))) {
                            z = false;
                            break;
                        }
                        break;
                }
                if (!z) {
                    return false;
                }
                i += 3;
            } else if (!this.f22205q.mo20264b(t).equals(this.f22205q.mo20264b(t2))) {
                return false;
            } else {
                if (this.f22196h) {
                    return this.f22206r.mo20611a(t).equals(this.f22206r.mo20611a(t2));
                }
                return true;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    public final int mo20411a(T t) {
        int length = this.f22191c.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int d = m20440d(i2);
            int i3 = this.f22191c[i2];
            long j = 1048575 & d;
            int i4 = 37;
            switch ((d & 267386880) >>> 20) {
                case 0:
                    i = (i * 53) + C3558ef.m20545a(Double.doubleToLongBits(C3632gz.m20210e(t, j)));
                    break;
                case 1:
                    i = (i * 53) + Float.floatToIntBits(C3632gz.m20214d(t, j));
                    break;
                case 2:
                    i = (i * 53) + C3558ef.m20545a(C3632gz.m20224b(t, j));
                    break;
                case 3:
                    i = (i * 53) + C3558ef.m20545a(C3632gz.m20224b(t, j));
                    break;
                case 4:
                    i = (i * 53) + C3632gz.m20236a(t, j);
                    break;
                case 5:
                    i = (i * 53) + C3558ef.m20545a(C3632gz.m20224b(t, j));
                    break;
                case 6:
                    i = (i * 53) + C3632gz.m20236a(t, j);
                    break;
                case 7:
                    i = (i * 53) + C3558ef.m20540a(C3632gz.m20219c(t, j));
                    break;
                case 8:
                    i = (i * 53) + ((String) C3632gz.m20207f(t, j)).hashCode();
                    break;
                case 9:
                    Object f = C3632gz.m20207f(t, j);
                    if (f != null) {
                        i4 = f.hashCode();
                    }
                    i = (i * 53) + i4;
                    break;
                case 10:
                    i = (i * 53) + C3632gz.m20207f(t, j).hashCode();
                    break;
                case 11:
                    i = (i * 53) + C3632gz.m20236a(t, j);
                    break;
                case 12:
                    i = (i * 53) + C3632gz.m20236a(t, j);
                    break;
                case 13:
                    i = (i * 53) + C3632gz.m20236a(t, j);
                    break;
                case 14:
                    i = (i * 53) + C3558ef.m20545a(C3632gz.m20224b(t, j));
                    break;
                case 15:
                    i = (i * 53) + C3632gz.m20236a(t, j);
                    break;
                case 16:
                    i = (i * 53) + C3558ef.m20545a(C3632gz.m20224b(t, j));
                    break;
                case 17:
                    Object f2 = C3632gz.m20207f(t, j);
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
                    i = (i * 53) + C3632gz.m20207f(t, j).hashCode();
                    break;
                case 50:
                    i = (i * 53) + C3632gz.m20207f(t, j).hashCode();
                    break;
                case 51:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3558ef.m20545a(Double.doubleToLongBits(m20446b(t, j)));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + Float.floatToIntBits(m20442c(t, j));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3558ef.m20545a(m20436e(t, j));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3558ef.m20545a(m20436e(t, j));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + m20439d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3558ef.m20545a(m20436e(t, j));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + m20439d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3558ef.m20540a(m20434f(t, j));
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + ((String) C3632gz.m20207f(t, j)).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3632gz.m20207f(t, j).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3632gz.m20207f(t, j).hashCode();
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + m20439d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + m20439d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + m20439d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3558ef.m20545a(m20436e(t, j));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + m20439d(t, j);
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3558ef.m20545a(m20436e(t, j));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m20462a((C3595fp<T>) t, i3, i2)) {
                        i = (i * 53) + C3632gz.m20207f(t, j).hashCode();
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i * 53) + this.f22205q.mo20264b(t).hashCode();
        return this.f22196h ? (hashCode * 53) + this.f22206r.mo20611a(t).hashCode() : hashCode;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: b */
    public final void mo20405b(T t, T t2) {
        if (t2 != null) {
            for (int i = 0; i < this.f22191c.length; i += 3) {
                int d = m20440d(i);
                long j = 1048575 & d;
                int i2 = this.f22191c[i];
                switch ((d & 267386880) >>> 20) {
                    case 0:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20234a(t, j, C3632gz.m20210e(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20233a((Object) t, j, C3632gz.m20214d(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20231a((Object) t, j, C3632gz.m20224b(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20231a((Object) t, j, C3632gz.m20224b(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20232a((Object) t, j, C3632gz.m20236a(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20231a((Object) t, j, C3632gz.m20224b(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20232a((Object) t, j, C3632gz.m20236a(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20229a(t, j, C3632gz.m20219c(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20230a(t, j, C3632gz.m20207f(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        m20456a(t, t2, i);
                        break;
                    case 10:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20230a(t, j, C3632gz.m20207f(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20232a((Object) t, j, C3632gz.m20236a(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20232a((Object) t, j, C3632gz.m20236a(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20232a((Object) t, j, C3632gz.m20236a(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20231a((Object) t, j, C3632gz.m20224b(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20232a((Object) t, j, C3632gz.m20236a(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (m20463a((C3595fp<T>) t2, i)) {
                            C3632gz.m20231a((Object) t, j, C3632gz.m20224b(t2, j));
                            m20448b((C3595fp<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        m20456a(t, t2, i);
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
                        this.f22204p.mo20514a(t, t2, j);
                        break;
                    case 50:
                        C3610gd.m20349a(this.f22207s, t, t2, j);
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
                        if (m20462a((C3595fp<T>) t2, i2, i)) {
                            C3632gz.m20230a(t, j, C3632gz.m20207f(t2, j));
                            m20447b((C3595fp<T>) t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        m20444b(t, t2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (m20462a((C3595fp<T>) t2, i2, i)) {
                            C3632gz.m20230a(t, j, C3632gz.m20207f(t2, j));
                            m20447b((C3595fp<T>) t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        m20444b(t, t2, i);
                        break;
                }
            }
            if (!this.f22198j) {
                C3610gd.m20348a(this.f22205q, t, t2);
                if (this.f22196h) {
                    C3610gd.m20350a(this.f22206r, t, t2);
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    private final void m20456a(T t, T t2, int i) {
        long d = m20440d(i) & 1048575;
        if (m20463a((C3595fp<T>) t2, i)) {
            Object f = C3632gz.m20207f(t, d);
            Object f2 = C3632gz.m20207f(t2, d);
            if (f != null && f2 != null) {
                C3632gz.m20230a(t, d, C3558ef.m20542a(f, f2));
                m20448b((C3595fp<T>) t, i);
            } else if (f2 != null) {
                C3632gz.m20230a(t, d, f2);
                m20448b((C3595fp<T>) t, i);
            }
        }
    }

    /* renamed from: b */
    private final void m20444b(T t, T t2, int i) {
        int d = m20440d(i);
        int i2 = this.f22191c[i];
        long j = d & 1048575;
        if (m20462a((C3595fp<T>) t2, i2, i)) {
            Object f = C3632gz.m20207f(t, j);
            Object f2 = C3632gz.m20207f(t2, j);
            if (f != null && f2 != null) {
                C3632gz.m20230a(t, j, C3558ef.m20542a(f, f2));
                m20447b((C3595fp<T>) t, i2, i);
            } else if (f2 != null) {
                C3632gz.m20230a(t, j, f2);
                m20447b((C3595fp<T>) t, i2, i);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: b */
    public final int mo20406b(T t) {
        int i;
        int i2;
        long j;
        int i3 = 267386880;
        int i4 = 1048575;
        int i5 = 1;
        if (this.f22198j) {
            Unsafe unsafe = f22190b;
            int i6 = 0;
            int i7 = 0;
            while (i6 < this.f22191c.length) {
                int d = m20440d(i6);
                int i8 = (d & i3) >>> 20;
                int i9 = this.f22191c[i6];
                long j2 = d & 1048575;
                int i10 = (i8 < zzex.DOUBLE_LIST_PACKED.zza() || i8 > zzex.SINT64_LIST_PACKED.zza()) ? 0 : this.f22191c[i6 + 2] & 1048575;
                switch (i8) {
                    case 0:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19263b(i9, 0.0d);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19262b(i9, 0.0f);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19243d(i9, C3632gz.m20224b(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19239e(i9, C3632gz.m20224b(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19236f(i9, C3632gz.m20236a(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19231g(i9, 0L);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19224i(i9, 0);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19256b(i9, true);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            Object f = C3632gz.m20207f(t, j2);
                            if (f instanceof zzdu) {
                                i7 += zzen.m19246c(i9, (zzdu) f);
                                break;
                            } else {
                                i7 += zzen.m19257b(i9, (String) f);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 9:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += C3610gd.m20358a(i9, C3632gz.m20207f(t, j2), m20472a(i6));
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19246c(i9, (zzdu) C3632gz.m20207f(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19232g(i9, C3632gz.m20236a(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19219k(i9, C3632gz.m20236a(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19221j(i9, 0);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19227h(i9, 0L);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19228h(i9, C3632gz.m20236a(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19235f(i9, C3632gz.m20224b(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        if (m20463a((C3595fp<T>) t, i6)) {
                            i7 += zzen.m19247c(i9, (AbstractC3591fl) C3632gz.m20207f(t, j2), m20472a(i6));
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        i7 += C3610gd.m20313i(i9, m20457a(t, j2), false);
                        break;
                    case 19:
                        i7 += C3610gd.m20316h(i9, m20457a(t, j2), false);
                        break;
                    case 20:
                        i7 += C3610gd.m20351a(i9, (List<Long>) m20457a(t, j2), false);
                        break;
                    case 21:
                        i7 += C3610gd.m20337b(i9, (List<Long>) m20457a(t, j2), false);
                        break;
                    case 22:
                        i7 += C3610gd.m20325e(i9, m20457a(t, j2), false);
                        break;
                    case 23:
                        i7 += C3610gd.m20313i(i9, m20457a(t, j2), false);
                        break;
                    case 24:
                        i7 += C3610gd.m20316h(i9, m20457a(t, j2), false);
                        break;
                    case 25:
                        i7 += C3610gd.m20310j(i9, m20457a(t, j2), false);
                        break;
                    case 26:
                        i7 += C3610gd.m20357a(i9, m20457a(t, j2));
                        break;
                    case 27:
                        i7 += C3610gd.m20355a(i9, m20457a(t, j2), m20472a(i6));
                        break;
                    case 28:
                        i7 += C3610gd.m20342b(i9, m20457a(t, j2));
                        break;
                    case 29:
                        i7 += C3610gd.m20322f(i9, m20457a(t, j2), false);
                        break;
                    case 30:
                        i7 += C3610gd.m20329d(i9, m20457a(t, j2), false);
                        break;
                    case 31:
                        i7 += C3610gd.m20316h(i9, m20457a(t, j2), false);
                        break;
                    case 32:
                        i7 += C3610gd.m20313i(i9, m20457a(t, j2), false);
                        break;
                    case 33:
                        i7 += C3610gd.m20319g(i9, m20457a(t, j2), false);
                        break;
                    case 34:
                        i7 += C3610gd.m20333c(i9, m20457a(t, j2), false);
                        break;
                    case 35:
                        int i11 = C3610gd.m20312i((List) unsafe.getObject(t, j2));
                        if (i11 <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, i11);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(i11) + i11;
                            break;
                        }
                    case 36:
                        int h = C3610gd.m20315h((List) unsafe.getObject(t, j2));
                        if (h <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, h);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(h) + h;
                            break;
                        }
                    case 37:
                        int a = C3610gd.m20345a((List) unsafe.getObject(t, j2));
                        if (a <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, a);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(a) + a;
                            break;
                        }
                    case 38:
                        int b = C3610gd.m20336b((List) unsafe.getObject(t, j2));
                        if (b <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, b);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(b) + b;
                            break;
                        }
                    case 39:
                        int e = C3610gd.m20324e((List) unsafe.getObject(t, j2));
                        if (e <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, e);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(e) + e;
                            break;
                        }
                    case 40:
                        int i12 = C3610gd.m20312i((List) unsafe.getObject(t, j2));
                        if (i12 <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, i12);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(i12) + i12;
                            break;
                        }
                    case 41:
                        int h2 = C3610gd.m20315h((List) unsafe.getObject(t, j2));
                        if (h2 <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, h2);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(h2) + h2;
                            break;
                        }
                    case 42:
                        int j3 = C3610gd.m20309j((List) unsafe.getObject(t, j2));
                        if (j3 <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, j3);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(j3) + j3;
                            break;
                        }
                    case 43:
                        int f2 = C3610gd.m20321f((List) unsafe.getObject(t, j2));
                        if (f2 <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, f2);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(f2) + f2;
                            break;
                        }
                    case 44:
                        int d2 = C3610gd.m20328d((List) unsafe.getObject(t, j2));
                        if (d2 <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, d2);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(d2) + d2;
                            break;
                        }
                    case 45:
                        int h3 = C3610gd.m20315h((List) unsafe.getObject(t, j2));
                        if (h3 <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, h3);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(h3) + h3;
                            break;
                        }
                    case 46:
                        int i13 = C3610gd.m20312i((List) unsafe.getObject(t, j2));
                        if (i13 <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, i13);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(i13) + i13;
                            break;
                        }
                    case 47:
                        int g = C3610gd.m20318g((List) unsafe.getObject(t, j2));
                        if (g <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, g);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(g) + g;
                            break;
                        }
                    case 48:
                        int c = C3610gd.m20332c((List) unsafe.getObject(t, j2));
                        if (c <= 0) {
                            break;
                        } else {
                            if (this.f22199k) {
                                unsafe.putInt(t, i10, c);
                            }
                            i7 += zzen.m19240e(i9) + zzen.m19233g(c) + c;
                            break;
                        }
                    case 49:
                        i7 += C3610gd.m20341b(i9, (List<AbstractC3591fl>) m20457a(t, j2), m20472a(i6));
                        break;
                    case 50:
                        i7 += this.f22207s.mo20498a(i9, C3632gz.m20207f(t, j2), m20450b(i6));
                        break;
                    case 51:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19263b(i9, 0.0d);
                            break;
                        } else {
                            break;
                        }
                    case 52:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19262b(i9, 0.0f);
                            break;
                        } else {
                            break;
                        }
                    case 53:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19243d(i9, m20436e(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 54:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19239e(i9, m20436e(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 55:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19236f(i9, m20439d(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 56:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19231g(i9, 0L);
                            break;
                        } else {
                            break;
                        }
                    case 57:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19224i(i9, 0);
                            break;
                        } else {
                            break;
                        }
                    case 58:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19256b(i9, true);
                            break;
                        } else {
                            break;
                        }
                    case 59:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            Object f3 = C3632gz.m20207f(t, j2);
                            if (f3 instanceof zzdu) {
                                i7 += zzen.m19246c(i9, (zzdu) f3);
                                break;
                            } else {
                                i7 += zzen.m19257b(i9, (String) f3);
                                break;
                            }
                        } else {
                            break;
                        }
                    case 60:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += C3610gd.m20358a(i9, C3632gz.m20207f(t, j2), m20472a(i6));
                            break;
                        } else {
                            break;
                        }
                    case 61:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19246c(i9, (zzdu) C3632gz.m20207f(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 62:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19232g(i9, m20439d(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 63:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19219k(i9, m20439d(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 64:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19221j(i9, 0);
                            break;
                        } else {
                            break;
                        }
                    case 65:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19227h(i9, 0L);
                            break;
                        } else {
                            break;
                        }
                    case 66:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19228h(i9, m20439d(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 67:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19235f(i9, m20436e(t, j2));
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        if (m20462a((C3595fp<T>) t, i9, i6)) {
                            i7 += zzen.m19247c(i9, (AbstractC3591fl) C3632gz.m20207f(t, j2), m20472a(i6));
                            break;
                        } else {
                            break;
                        }
                }
                i6 += 3;
                i3 = 267386880;
            }
            return i7 + m20468a((AbstractC3626gt) this.f22205q, (Object) t);
        }
        Unsafe unsafe2 = f22190b;
        int i14 = 0;
        int i15 = 0;
        int i16 = -1;
        int i17 = 0;
        while (i14 < this.f22191c.length) {
            int d3 = m20440d(i14);
            int[] iArr = this.f22191c;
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
            } else if (!this.f22199k || i19 < zzex.DOUBLE_LIST_PACKED.zza() || i19 > zzex.SINT64_LIST_PACKED.zza()) {
                i2 = 0;
                i = 0;
            } else {
                i2 = this.f22191c[i14 + 2] & i4;
                i = 0;
            }
            long j4 = d3 & i4;
            switch (i19) {
                case 0:
                    j = 0;
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19263b(i18, 0.0d);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    j = 0;
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19262b(i18, 0.0f);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    j = 0;
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19243d(i18, unsafe2.getLong(t, j4));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    j = 0;
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19239e(i18, unsafe2.getLong(t, j4));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    j = 0;
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19236f(i18, unsafe2.getInt(t, j4));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i17 & i) != 0) {
                        j = 0;
                        i15 += zzen.m19231g(i18, 0L);
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 6:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19224i(i18, 0);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 7:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19256b(i18, true);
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
                            i15 += zzen.m19246c(i18, (zzdu) object);
                            j = 0;
                            break;
                        } else {
                            i15 += zzen.m19257b(i18, (String) object);
                            j = 0;
                            break;
                        }
                    } else {
                        j = 0;
                        break;
                    }
                case 9:
                    if ((i17 & i) != 0) {
                        i15 += C3610gd.m20358a(i18, unsafe2.getObject(t, j4), m20472a(i14));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 10:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19246c(i18, (zzdu) unsafe2.getObject(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 11:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19232g(i18, unsafe2.getInt(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 12:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19219k(i18, unsafe2.getInt(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 13:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19221j(i18, 0);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 14:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19227h(i18, 0L);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 15:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19228h(i18, unsafe2.getInt(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 16:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19235f(i18, unsafe2.getLong(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 17:
                    if ((i17 & i) != 0) {
                        i15 += zzen.m19247c(i18, (AbstractC3591fl) unsafe2.getObject(t, j4), m20472a(i14));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 18:
                    i15 += C3610gd.m20313i(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 19:
                    i15 += C3610gd.m20316h(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 20:
                    i15 += C3610gd.m20351a(i18, (List<Long>) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 21:
                    i15 += C3610gd.m20337b(i18, (List<Long>) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 22:
                    i15 += C3610gd.m20325e(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 23:
                    i15 += C3610gd.m20313i(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 24:
                    i15 += C3610gd.m20316h(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 25:
                    i15 += C3610gd.m20310j(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 26:
                    i15 += C3610gd.m20357a(i18, (List) unsafe2.getObject(t, j4));
                    j = 0;
                    break;
                case 27:
                    i15 += C3610gd.m20355a(i18, (List<?>) unsafe2.getObject(t, j4), m20472a(i14));
                    j = 0;
                    break;
                case 28:
                    i15 += C3610gd.m20342b(i18, (List) unsafe2.getObject(t, j4));
                    j = 0;
                    break;
                case 29:
                    i15 += C3610gd.m20322f(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 30:
                    i15 += C3610gd.m20329d(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 31:
                    i15 += C3610gd.m20316h(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 32:
                    i15 += C3610gd.m20313i(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 33:
                    i15 += C3610gd.m20319g(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 34:
                    i15 += C3610gd.m20333c(i18, (List) unsafe2.getObject(t, j4), false);
                    j = 0;
                    break;
                case 35:
                    int i20 = C3610gd.m20312i((List) unsafe2.getObject(t, j4));
                    if (i20 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, i20);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(i20) + i20;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 36:
                    int h4 = C3610gd.m20315h((List) unsafe2.getObject(t, j4));
                    if (h4 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, h4);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(h4) + h4;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 37:
                    int a2 = C3610gd.m20345a((List) unsafe2.getObject(t, j4));
                    if (a2 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, a2);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(a2) + a2;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 38:
                    int b2 = C3610gd.m20336b((List) unsafe2.getObject(t, j4));
                    if (b2 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, b2);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(b2) + b2;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 39:
                    int e2 = C3610gd.m20324e((List) unsafe2.getObject(t, j4));
                    if (e2 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, e2);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(e2) + e2;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 40:
                    int i21 = C3610gd.m20312i((List) unsafe2.getObject(t, j4));
                    if (i21 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, i21);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(i21) + i21;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 41:
                    int h5 = C3610gd.m20315h((List) unsafe2.getObject(t, j4));
                    if (h5 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, h5);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(h5) + h5;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 42:
                    int j5 = C3610gd.m20309j((List) unsafe2.getObject(t, j4));
                    if (j5 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, j5);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(j5) + j5;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 43:
                    int f4 = C3610gd.m20321f((List) unsafe2.getObject(t, j4));
                    if (f4 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, f4);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(f4) + f4;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 44:
                    int d4 = C3610gd.m20328d((List) unsafe2.getObject(t, j4));
                    if (d4 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, d4);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(d4) + d4;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 45:
                    int h6 = C3610gd.m20315h((List) unsafe2.getObject(t, j4));
                    if (h6 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, h6);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(h6) + h6;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 46:
                    int i22 = C3610gd.m20312i((List) unsafe2.getObject(t, j4));
                    if (i22 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, i22);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(i22) + i22;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 47:
                    int g2 = C3610gd.m20318g((List) unsafe2.getObject(t, j4));
                    if (g2 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, g2);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(g2) + g2;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 48:
                    int c2 = C3610gd.m20332c((List) unsafe2.getObject(t, j4));
                    if (c2 > 0) {
                        if (this.f22199k) {
                            unsafe2.putInt(t, i2, c2);
                        }
                        i15 += zzen.m19240e(i18) + zzen.m19233g(c2) + c2;
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 49:
                    i15 += C3610gd.m20341b(i18, (List) unsafe2.getObject(t, j4), m20472a(i14));
                    j = 0;
                    break;
                case 50:
                    i15 += this.f22207s.mo20498a(i18, unsafe2.getObject(t, j4), m20450b(i14));
                    j = 0;
                    break;
                case 51:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19263b(i18, 0.0d);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 52:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19262b(i18, 0.0f);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 53:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19243d(i18, m20436e(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 54:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19239e(i18, m20436e(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 55:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19236f(i18, m20439d(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 56:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19231g(i18, 0L);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 57:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19224i(i18, 0);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 58:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19256b(i18, true);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 59:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        Object object2 = unsafe2.getObject(t, j4);
                        if (object2 instanceof zzdu) {
                            i15 += zzen.m19246c(i18, (zzdu) object2);
                            j = 0;
                            break;
                        } else {
                            i15 += zzen.m19257b(i18, (String) object2);
                            j = 0;
                            break;
                        }
                    } else {
                        j = 0;
                        break;
                    }
                case 60:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += C3610gd.m20358a(i18, unsafe2.getObject(t, j4), m20472a(i14));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 61:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19246c(i18, (zzdu) unsafe2.getObject(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 62:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19232g(i18, m20439d(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 63:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19219k(i18, m20439d(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 64:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19221j(i18, 0);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 65:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19227h(i18, 0L);
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 66:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19228h(i18, m20439d(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 67:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19235f(i18, m20436e(t, j4));
                        j = 0;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 68:
                    if (m20462a((C3595fp<T>) t, i18, i14)) {
                        i15 += zzen.m19247c(i18, (AbstractC3591fl) unsafe2.getObject(t, j4), m20472a(i14));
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
        int a3 = i15 + m20468a((AbstractC3626gt) this.f22205q, (Object) t);
        if (!this.f22196h) {
            return a3;
        }
        C3542dw<?> a4 = this.f22206r.mo20611a(t);
        int i23 = 0;
        for (int i24 = 0; i24 < a4.f22116a.m20294c(); i24++) {
            Map.Entry<?, Object> b3 = a4.f22116a.m20296b(i24);
            i23 += C3542dw.m20604a((AbstractC3543dx) b3.getKey(), b3.getValue());
        }
        for (Map.Entry<?, Object> entry : a4.f22116a.m20291d()) {
            i23 += C3542dw.m20604a((AbstractC3543dx) entry.getKey(), entry.getValue());
        }
        return a3 + i23;
    }

    /* renamed from: a */
    private static <UT, UB> int m20468a(AbstractC3626gt<UT, UB> gtVar, T t) {
        return gtVar.mo20256f(gtVar.mo20264b(t));
    }

    /* renamed from: a */
    private static List<?> m20457a(Object obj, long j) {
        return (List) C3632gz.m20207f(obj, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0a2b  */
    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo20409a(T r14, com.google.android.gms.internal.measurement.AbstractC3652ho r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3595fp.mo20409a(java.lang.Object, com.google.android.gms.internal.measurement.ho):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x051e  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m20445b(T r19, com.google.android.gms.internal.measurement.AbstractC3652ho r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3595fp.m20445b(java.lang.Object, com.google.android.gms.internal.measurement.ho):void");
    }

    /* renamed from: a */
    private final <K, V> void m20466a(AbstractC3652ho hoVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            hoVar.mo20146a(i, this.f22207s.mo20491f(m20450b(i2)), this.f22207s.mo20495b(obj));
        }
    }

    /* renamed from: a */
    private static <UT, UB> void m20467a(AbstractC3626gt<UT, UB> gtVar, T t, AbstractC3652ho hoVar) throws IOException {
        gtVar.mo20266a((AbstractC3626gt<UT, UB>) gtVar.mo20264b(t), hoVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    public final void mo20410a(T t, AbstractC3609gc gcVar, C3535dq dqVar) throws IOException {
        if (dqVar != null) {
            AbstractC3626gt gtVar = this.f22205q;
            AbstractC3538ds<?> dsVar = this.f22206r;
            C3542dw<?> dwVar = null;
            Object obj = null;
            while (true) {
                try {
                    int a = gcVar.mo20402a();
                    int g = m20433g(a);
                    if (g >= 0) {
                        int d = m20440d(g);
                        switch ((267386880 & d) >>> 20) {
                            case 0:
                                C3632gz.m20234a(t, d & 1048575, gcVar.mo20391d());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 1:
                                C3632gz.m20233a((Object) t, d & 1048575, gcVar.mo20389e());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 2:
                                C3632gz.m20231a((Object) t, d & 1048575, gcVar.mo20385g());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 3:
                                C3632gz.m20231a((Object) t, d & 1048575, gcVar.mo20387f());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 4:
                                C3632gz.m20232a((Object) t, d & 1048575, gcVar.mo20383h());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 5:
                                C3632gz.m20231a((Object) t, d & 1048575, gcVar.mo20381i());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 6:
                                C3632gz.m20232a((Object) t, d & 1048575, gcVar.mo20379j());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 7:
                                C3632gz.m20229a(t, d & 1048575, gcVar.mo20377k());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 8:
                                m20459a(t, d, gcVar);
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 9:
                                if (m20463a((C3595fp<T>) t, g)) {
                                    long j = d & 1048575;
                                    C3632gz.m20230a(t, j, C3558ef.m20542a(C3632gz.m20207f(t, j), gcVar.mo20401a(m20472a(g), dqVar)));
                                    break;
                                } else {
                                    C3632gz.m20230a(t, d & 1048575, gcVar.mo20401a(m20472a(g), dqVar));
                                    m20448b((C3595fp<T>) t, g);
                                    break;
                                }
                            case 10:
                                C3632gz.m20230a(t, d & 1048575, gcVar.mo20371n());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 11:
                                C3632gz.m20232a((Object) t, d & 1048575, gcVar.mo20369o());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 12:
                                int p = gcVar.mo20367p();
                                AbstractC3563ek c = m20443c(g);
                                if (c != null && !c.mo20530a(p)) {
                                    obj = C3610gd.m20359a(a, p, obj, gtVar);
                                    break;
                                }
                                C3632gz.m20232a((Object) t, d & 1048575, p);
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 13:
                                C3632gz.m20232a((Object) t, d & 1048575, gcVar.mo20365q());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 14:
                                C3632gz.m20231a((Object) t, d & 1048575, gcVar.mo20363r());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 15:
                                C3632gz.m20232a((Object) t, d & 1048575, gcVar.mo20362s());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 16:
                                C3632gz.m20231a((Object) t, d & 1048575, gcVar.mo20361t());
                                m20448b((C3595fp<T>) t, g);
                                break;
                            case 17:
                                if (m20463a((C3595fp<T>) t, g)) {
                                    long j2 = d & 1048575;
                                    C3632gz.m20230a(t, j2, C3558ef.m20542a(C3632gz.m20207f(t, j2), gcVar.mo20396b(m20472a(g), dqVar)));
                                    break;
                                } else {
                                    C3632gz.m20230a(t, d & 1048575, gcVar.mo20396b(m20472a(g), dqVar));
                                    m20448b((C3595fp<T>) t, g);
                                    break;
                                }
                            case 18:
                                gcVar.mo20400a(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 19:
                                gcVar.mo20395b(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 20:
                                gcVar.mo20390d(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 21:
                                gcVar.mo20392c(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 22:
                                gcVar.mo20388e(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 23:
                                gcVar.mo20386f(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 24:
                                gcVar.mo20384g(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 25:
                                gcVar.mo20382h(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 26:
                                if (m20435f(d)) {
                                    gcVar.mo20378j(this.f22204p.mo20516a(t, d & 1048575));
                                    break;
                                } else {
                                    gcVar.mo20380i(this.f22204p.mo20516a(t, d & 1048575));
                                    break;
                                }
                            case 27:
                                gcVar.mo20399a(this.f22204p.mo20516a(t, d & 1048575), m20472a(g), dqVar);
                                break;
                            case 28:
                                gcVar.mo20376k(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 29:
                                gcVar.mo20374l(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 30:
                                List<Integer> a2 = this.f22204p.mo20516a(t, d & 1048575);
                                gcVar.mo20372m(a2);
                                obj = C3610gd.m20356a(a, a2, m20443c(g), obj, gtVar);
                                break;
                            case 31:
                                gcVar.mo20370n(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 32:
                                gcVar.mo20368o(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 33:
                                gcVar.mo20366p(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 34:
                                gcVar.mo20364q(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 35:
                                gcVar.mo20400a(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 36:
                                gcVar.mo20395b(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 37:
                                gcVar.mo20390d(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 38:
                                gcVar.mo20392c(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 39:
                                gcVar.mo20388e(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 40:
                                gcVar.mo20386f(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 41:
                                gcVar.mo20384g(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 42:
                                gcVar.mo20382h(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 43:
                                gcVar.mo20374l(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 44:
                                List<Integer> a3 = this.f22204p.mo20516a(t, d & 1048575);
                                gcVar.mo20372m(a3);
                                obj = C3610gd.m20356a(a, a3, m20443c(g), obj, gtVar);
                                break;
                            case 45:
                                gcVar.mo20370n(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 46:
                                gcVar.mo20368o(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 47:
                                gcVar.mo20366p(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 48:
                                gcVar.mo20364q(this.f22204p.mo20516a(t, d & 1048575));
                                break;
                            case 49:
                                gcVar.mo20394b(this.f22204p.mo20516a(t, d & 1048575), m20472a(g), dqVar);
                                break;
                            case 50:
                                Object b = m20450b(g);
                                long d2 = m20440d(g) & 1048575;
                                Object f = C3632gz.m20207f(t, d2);
                                if (f == null) {
                                    f = this.f22207s.mo20492e(b);
                                    C3632gz.m20230a(t, d2, f);
                                } else if (this.f22207s.mo20494c(f)) {
                                    Object e = this.f22207s.mo20492e(b);
                                    this.f22207s.mo20496a(e, f);
                                    C3632gz.m20230a(t, d2, e);
                                    f = e;
                                }
                                gcVar.mo20398a(this.f22207s.mo20497a(f), this.f22207s.mo20491f(b), dqVar);
                                break;
                            case 51:
                                C3632gz.m20230a(t, d & 1048575, Double.valueOf(gcVar.mo20391d()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 52:
                                C3632gz.m20230a(t, d & 1048575, Float.valueOf(gcVar.mo20389e()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 53:
                                C3632gz.m20230a(t, d & 1048575, Long.valueOf(gcVar.mo20385g()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 54:
                                C3632gz.m20230a(t, d & 1048575, Long.valueOf(gcVar.mo20387f()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 55:
                                C3632gz.m20230a(t, d & 1048575, Integer.valueOf(gcVar.mo20383h()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 56:
                                C3632gz.m20230a(t, d & 1048575, Long.valueOf(gcVar.mo20381i()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 57:
                                C3632gz.m20230a(t, d & 1048575, Integer.valueOf(gcVar.mo20379j()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 58:
                                C3632gz.m20230a(t, d & 1048575, Boolean.valueOf(gcVar.mo20377k()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 59:
                                m20459a(t, d, gcVar);
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 60:
                                if (m20462a((C3595fp<T>) t, a, g)) {
                                    long j3 = d & 1048575;
                                    C3632gz.m20230a(t, j3, C3558ef.m20542a(C3632gz.m20207f(t, j3), gcVar.mo20401a(m20472a(g), dqVar)));
                                } else {
                                    C3632gz.m20230a(t, d & 1048575, gcVar.mo20401a(m20472a(g), dqVar));
                                    m20448b((C3595fp<T>) t, g);
                                }
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 61:
                                C3632gz.m20230a(t, d & 1048575, gcVar.mo20371n());
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 62:
                                C3632gz.m20230a(t, d & 1048575, Integer.valueOf(gcVar.mo20369o()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 63:
                                int p2 = gcVar.mo20367p();
                                AbstractC3563ek c2 = m20443c(g);
                                if (c2 != null && !c2.mo20530a(p2)) {
                                    obj = C3610gd.m20359a(a, p2, obj, gtVar);
                                    break;
                                }
                                C3632gz.m20230a(t, d & 1048575, Integer.valueOf(p2));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 64:
                                C3632gz.m20230a(t, d & 1048575, Integer.valueOf(gcVar.mo20365q()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 65:
                                C3632gz.m20230a(t, d & 1048575, Long.valueOf(gcVar.mo20363r()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 66:
                                C3632gz.m20230a(t, d & 1048575, Integer.valueOf(gcVar.mo20362s()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 67:
                                C3632gz.m20230a(t, d & 1048575, Long.valueOf(gcVar.mo20361t()));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            case 68:
                                C3632gz.m20230a(t, d & 1048575, gcVar.mo20396b(m20472a(g), dqVar));
                                m20447b((C3595fp<T>) t, a, g);
                                break;
                            default:
                                if (obj == null) {
                                    try {
                                        obj = gtVar.mo20274a();
                                    } catch (zzfn unused) {
                                        gtVar.mo20273a(gcVar);
                                        if (obj == null) {
                                            obj = gtVar.mo20260c(t);
                                        }
                                        if (gtVar.m20275a((AbstractC3626gt) obj, gcVar)) {
                                            break;
                                        } else {
                                            for (int i = this.f22201m; i < this.f22202n; i++) {
                                                obj = m20458a((Object) t, this.f22200l[i], (int) obj, (AbstractC3626gt<UT, int>) gtVar);
                                            }
                                            if (obj != null) {
                                                gtVar.mo20261b((Object) t, (T) obj);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                                if (gtVar.m20275a((AbstractC3626gt) obj, gcVar)) {
                                    break;
                                } else {
                                    for (int i2 = this.f22201m; i2 < this.f22202n; i2++) {
                                        obj = m20458a((Object) t, this.f22200l[i2], (int) obj, (AbstractC3626gt<UT, int>) gtVar);
                                    }
                                    if (obj != null) {
                                        gtVar.mo20261b((Object) t, (T) obj);
                                        return;
                                    }
                                    return;
                                }
                        }
                    } else if (a == Integer.MAX_VALUE) {
                        for (int i3 = this.f22201m; i3 < this.f22202n; i3++) {
                            obj = m20458a((Object) t, this.f22200l[i3], (int) obj, (AbstractC3626gt<UT, int>) gtVar);
                        }
                        if (obj != null) {
                            gtVar.mo20261b((Object) t, (T) obj);
                            return;
                        }
                        return;
                    } else {
                        Object a4 = !this.f22196h ? null : dsVar.mo20617a(dqVar, this.f22195g, a);
                        if (a4 != null) {
                            C3542dw<?> b2 = dwVar == null ? dsVar.mo20609b(t) : dwVar;
                            obj = dsVar.mo20614a(gcVar, a4, dqVar, b2, obj, gtVar);
                            dwVar = b2;
                        } else {
                            gtVar.mo20273a(gcVar);
                            if (obj == null) {
                                obj = gtVar.mo20260c(t);
                            }
                            if (!gtVar.m20275a((AbstractC3626gt) obj, gcVar)) {
                                for (int i4 = this.f22201m; i4 < this.f22202n; i4++) {
                                    obj = m20458a((Object) t, this.f22200l[i4], (int) obj, (AbstractC3626gt<UT, int>) gtVar);
                                }
                                if (obj != null) {
                                    gtVar.mo20261b((Object) t, (T) obj);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                } catch (Throwable th) {
                    for (int i5 = this.f22201m; i5 < this.f22202n; i5++) {
                        obj = m20458a((Object) t, this.f22200l[i5], (int) obj, (AbstractC3626gt<UT, int>) gtVar);
                    }
                    if (obj != null) {
                        gtVar.mo20261b((Object) t, (T) obj);
                    }
                    throw th;
                }
            }
        } else {
            throw new NullPointerException();
        }
    }

    /* renamed from: e */
    private static C3628gv m20437e(Object obj) {
        AbstractC3550ed edVar = (AbstractC3550ed) obj;
        C3628gv gvVar = edVar.zzb;
        if (gvVar != C3628gv.m20255a()) {
            return gvVar;
        }
        C3628gv b = C3628gv.m20249b();
        edVar.zzb = b;
        return b;
    }

    /* renamed from: a */
    private static int m20451a(byte[] bArr, int i, int i2, zzim zzimVar, Class<?> cls, C3512cu cuVar) throws IOException {
        switch (C3594fo.f22188a[zzimVar.ordinal()]) {
            case 1:
                int b = C3509cr.m20690b(bArr, i, cuVar);
                cuVar.f22069c = Boolean.valueOf(cuVar.f22068b != 0);
                return b;
            case 2:
                return C3509cr.m20685e(bArr, i, cuVar);
            case 3:
                cuVar.f22069c = Double.valueOf(C3509cr.m20689c(bArr, i));
                return i + 8;
            case 4:
            case 5:
                cuVar.f22069c = Integer.valueOf(C3509cr.m20694a(bArr, i));
                return i + 4;
            case 6:
            case 7:
                cuVar.f22069c = Long.valueOf(C3509cr.m20691b(bArr, i));
                return i + 8;
            case 8:
                cuVar.f22069c = Float.valueOf(C3509cr.m20687d(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int a = C3509cr.m20693a(bArr, i, cuVar);
                cuVar.f22069c = Integer.valueOf(cuVar.f22067a);
                return a;
            case 12:
            case 13:
                int b2 = C3509cr.m20690b(bArr, i, cuVar);
                cuVar.f22069c = Long.valueOf(cuVar.f22068b);
                return b2;
            case 14:
                return C3509cr.m20695a(C3602fw.m20426a().m20425a((Class) cls), bArr, i, i2, cuVar);
            case 15:
                int a2 = C3509cr.m20693a(bArr, i, cuVar);
                cuVar.f22069c = Integer.valueOf(AbstractC3526dh.m20671e(cuVar.f22067a));
                return a2;
            case 16:
                int b3 = C3509cr.m20690b(bArr, i, cuVar);
                cuVar.f22069c = Long.valueOf(AbstractC3526dh.m20673a(cuVar.f22068b));
                return b3;
            case 17:
                return C3509cr.m20686d(bArr, i, cuVar);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    /* renamed from: a */
    private final int m20454a(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, C3512cu cuVar) throws IOException {
        int i8;
        AbstractC3564el elVar = (AbstractC3564el) f22190b.getObject(t, j2);
        if (!elVar.mo20522a()) {
            int size = elVar.size();
            elVar = elVar.mo20416a(size == 0 ? 10 : size << 1);
            f22190b.putObject(t, j2, elVar);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    C3533do doVar = (C3533do) elVar;
                    int a = C3509cr.m20693a(bArr, i, cuVar);
                    int i9 = cuVar.f22067a + a;
                    while (a < i9) {
                        doVar.m20628a(C3509cr.m20689c(bArr, a));
                        a += 8;
                    }
                    if (a == i9) {
                        return a;
                    }
                    throw zzfo.m19191a();
                } else if (i5 == 1) {
                    C3533do doVar2 = (C3533do) elVar;
                    doVar2.m20628a(C3509cr.m20689c(bArr, i));
                    int i10 = i + 8;
                    while (i10 < i2) {
                        int a2 = C3509cr.m20693a(bArr, i10, cuVar);
                        if (i3 != cuVar.f22067a) {
                            return i10;
                        }
                        doVar2.m20628a(C3509cr.m20689c(bArr, a2));
                        i10 = a2 + 8;
                    }
                    return i10;
                }
                break;
            case 19:
            case 36:
                if (i5 == 2) {
                    C3549ec ecVar = (C3549ec) elVar;
                    int a3 = C3509cr.m20693a(bArr, i, cuVar);
                    int i11 = cuVar.f22067a + a3;
                    while (a3 < i11) {
                        ecVar.m20585a(C3509cr.m20687d(bArr, a3));
                        a3 += 4;
                    }
                    if (a3 == i11) {
                        return a3;
                    }
                    throw zzfo.m19191a();
                } else if (i5 == 5) {
                    C3549ec ecVar2 = (C3549ec) elVar;
                    ecVar2.m20585a(C3509cr.m20687d(bArr, i));
                    int i12 = i + 4;
                    while (i12 < i2) {
                        int a4 = C3509cr.m20693a(bArr, i12, cuVar);
                        if (i3 != cuVar.f22067a) {
                            return i12;
                        }
                        ecVar2.m20585a(C3509cr.m20687d(bArr, a4));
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
                    C3580fa faVar = (C3580fa) elVar;
                    int a5 = C3509cr.m20693a(bArr, i, cuVar);
                    int i13 = cuVar.f22067a + a5;
                    while (a5 < i13) {
                        a5 = C3509cr.m20690b(bArr, a5, cuVar);
                        faVar.mo20509a(cuVar.f22068b);
                    }
                    if (a5 == i13) {
                        return a5;
                    }
                    throw zzfo.m19191a();
                } else if (i5 == 0) {
                    C3580fa faVar2 = (C3580fa) elVar;
                    int b = C3509cr.m20690b(bArr, i, cuVar);
                    faVar2.mo20509a(cuVar.f22068b);
                    while (b < i2) {
                        int a6 = C3509cr.m20693a(bArr, b, cuVar);
                        if (i3 != cuVar.f22067a) {
                            return b;
                        }
                        b = C3509cr.m20690b(bArr, a6, cuVar);
                        faVar2.mo20509a(cuVar.f22068b);
                    }
                    return b;
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return C3509cr.m20692a(bArr, i, elVar, cuVar);
                }
                if (i5 == 0) {
                    return C3509cr.m20700a(i3, bArr, i, i2, elVar, cuVar);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    C3580fa faVar3 = (C3580fa) elVar;
                    int a7 = C3509cr.m20693a(bArr, i, cuVar);
                    int i14 = cuVar.f22067a + a7;
                    while (a7 < i14) {
                        faVar3.mo20509a(C3509cr.m20691b(bArr, a7));
                        a7 += 8;
                    }
                    if (a7 == i14) {
                        return a7;
                    }
                    throw zzfo.m19191a();
                } else if (i5 == 1) {
                    C3580fa faVar4 = (C3580fa) elVar;
                    faVar4.mo20509a(C3509cr.m20691b(bArr, i));
                    int i15 = i + 8;
                    while (i15 < i2) {
                        int a8 = C3509cr.m20693a(bArr, i15, cuVar);
                        if (i3 != cuVar.f22067a) {
                            return i15;
                        }
                        faVar4.mo20509a(C3509cr.m20691b(bArr, a8));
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
                    C3559eg egVar = (C3559eg) elVar;
                    int a9 = C3509cr.m20693a(bArr, i, cuVar);
                    int i16 = cuVar.f22067a + a9;
                    while (a9 < i16) {
                        egVar.m20534d(C3509cr.m20694a(bArr, a9));
                        a9 += 4;
                    }
                    if (a9 == i16) {
                        return a9;
                    }
                    throw zzfo.m19191a();
                } else if (i5 == 5) {
                    C3559eg egVar2 = (C3559eg) elVar;
                    egVar2.m20534d(C3509cr.m20694a(bArr, i));
                    int i17 = i + 4;
                    while (i17 < i2) {
                        int a10 = C3509cr.m20693a(bArr, i17, cuVar);
                        if (i3 != cuVar.f22067a) {
                            return i17;
                        }
                        egVar2.m20534d(C3509cr.m20694a(bArr, a10));
                        i17 = a10 + 4;
                    }
                    return i17;
                }
                break;
            case 25:
            case 42:
                if (i5 == 2) {
                    C3511ct ctVar = (C3511ct) elVar;
                    int a11 = C3509cr.m20693a(bArr, i, cuVar);
                    int i18 = cuVar.f22067a + a11;
                    while (a11 < i18) {
                        a11 = C3509cr.m20690b(bArr, a11, cuVar);
                        ctVar.m20681a(cuVar.f22068b != 0);
                    }
                    if (a11 == i18) {
                        return a11;
                    }
                    throw zzfo.m19191a();
                } else if (i5 == 0) {
                    C3511ct ctVar2 = (C3511ct) elVar;
                    int b2 = C3509cr.m20690b(bArr, i, cuVar);
                    ctVar2.m20681a(cuVar.f22068b != 0);
                    while (b2 < i2) {
                        int a12 = C3509cr.m20693a(bArr, b2, cuVar);
                        if (i3 != cuVar.f22067a) {
                            return b2;
                        }
                        b2 = C3509cr.m20690b(bArr, a12, cuVar);
                        ctVar2.m20681a(cuVar.f22068b != 0);
                    }
                    return b2;
                }
                break;
            case 26:
                if (i5 == 2) {
                    if ((j & IjkMediaMeta.f37936W) == 0) {
                        int a13 = C3509cr.m20693a(bArr, i, cuVar);
                        int i19 = cuVar.f22067a;
                        if (i19 >= 0) {
                            if (i19 == 0) {
                                elVar.add("");
                            } else {
                                elVar.add(new String(bArr, a13, i19, C3558ef.f22152a));
                                a13 += i19;
                            }
                            while (a13 < i2) {
                                int a14 = C3509cr.m20693a(bArr, a13, cuVar);
                                if (i3 != cuVar.f22067a) {
                                    return a13;
                                }
                                a13 = C3509cr.m20693a(bArr, a14, cuVar);
                                int i20 = cuVar.f22067a;
                                if (i20 < 0) {
                                    throw zzfo.m19190b();
                                } else if (i20 == 0) {
                                    elVar.add("");
                                } else {
                                    elVar.add(new String(bArr, a13, i20, C3558ef.f22152a));
                                    a13 += i20;
                                }
                            }
                            return a13;
                        }
                        throw zzfo.m19190b();
                    }
                    int a15 = C3509cr.m20693a(bArr, i, cuVar);
                    int i21 = cuVar.f22067a;
                    if (i21 >= 0) {
                        if (i21 == 0) {
                            elVar.add("");
                        } else {
                            int i22 = a15 + i21;
                            if (C3640hc.m20180a(bArr, a15, i22)) {
                                elVar.add(new String(bArr, a15, i21, C3558ef.f22152a));
                                a15 = i22;
                            } else {
                                throw zzfo.m19184h();
                            }
                        }
                        while (a15 < i2) {
                            int a16 = C3509cr.m20693a(bArr, a15, cuVar);
                            if (i3 != cuVar.f22067a) {
                                return a15;
                            }
                            a15 = C3509cr.m20693a(bArr, a16, cuVar);
                            int i23 = cuVar.f22067a;
                            if (i23 < 0) {
                                throw zzfo.m19190b();
                            } else if (i23 == 0) {
                                elVar.add("");
                            } else {
                                int i24 = a15 + i23;
                                if (C3640hc.m20180a(bArr, a15, i24)) {
                                    elVar.add(new String(bArr, a15, i23, C3558ef.f22152a));
                                    a15 = i24;
                                } else {
                                    throw zzfo.m19184h();
                                }
                            }
                        }
                        return a15;
                    }
                    throw zzfo.m19190b();
                }
                break;
            case 27:
                if (i5 == 2) {
                    return C3509cr.m20697a(m20472a(i6), i3, bArr, i, i2, elVar, cuVar);
                }
                break;
            case 28:
                if (i5 == 2) {
                    int a17 = C3509cr.m20693a(bArr, i, cuVar);
                    int i25 = cuVar.f22067a;
                    if (i25 < 0) {
                        throw zzfo.m19190b();
                    } else if (i25 <= bArr.length - a17) {
                        if (i25 == 0) {
                            elVar.add(zzdu.zza);
                        } else {
                            elVar.add(zzdu.zza(bArr, a17, i25));
                            a17 += i25;
                        }
                        while (a17 < i2) {
                            int a18 = C3509cr.m20693a(bArr, a17, cuVar);
                            if (i3 != cuVar.f22067a) {
                                return a17;
                            }
                            a17 = C3509cr.m20693a(bArr, a18, cuVar);
                            int i26 = cuVar.f22067a;
                            if (i26 < 0) {
                                throw zzfo.m19190b();
                            } else if (i26 > bArr.length - a17) {
                                throw zzfo.m19191a();
                            } else if (i26 == 0) {
                                elVar.add(zzdu.zza);
                            } else {
                                elVar.add(zzdu.zza(bArr, a17, i26));
                                a17 += i26;
                            }
                        }
                        return a17;
                    } else {
                        throw zzfo.m19191a();
                    }
                }
                break;
            case 30:
            case 44:
                if (i5 == 2) {
                    i8 = C3509cr.m20692a(bArr, i, elVar, cuVar);
                } else if (i5 == 0) {
                    i8 = C3509cr.m20700a(i3, bArr, i, i2, elVar, cuVar);
                }
                AbstractC3550ed edVar = (AbstractC3550ed) t;
                C3628gv gvVar = edVar.zzb;
                if (gvVar == C3628gv.m20255a()) {
                    gvVar = null;
                }
                C3628gv gvVar2 = (C3628gv) C3610gd.m20356a(i4, elVar, m20443c(i6), gvVar, this.f22205q);
                if (gvVar2 != null) {
                    edVar.zzb = gvVar2;
                }
                return i8;
            case 33:
            case 47:
                if (i5 == 2) {
                    C3559eg egVar3 = (C3559eg) elVar;
                    int a19 = C3509cr.m20693a(bArr, i, cuVar);
                    int i27 = cuVar.f22067a + a19;
                    while (a19 < i27) {
                        a19 = C3509cr.m20693a(bArr, a19, cuVar);
                        egVar3.m20534d(AbstractC3526dh.m20671e(cuVar.f22067a));
                    }
                    if (a19 == i27) {
                        return a19;
                    }
                    throw zzfo.m19191a();
                } else if (i5 == 0) {
                    C3559eg egVar4 = (C3559eg) elVar;
                    int a20 = C3509cr.m20693a(bArr, i, cuVar);
                    egVar4.m20534d(AbstractC3526dh.m20671e(cuVar.f22067a));
                    while (a20 < i2) {
                        int a21 = C3509cr.m20693a(bArr, a20, cuVar);
                        if (i3 != cuVar.f22067a) {
                            return a20;
                        }
                        a20 = C3509cr.m20693a(bArr, a21, cuVar);
                        egVar4.m20534d(AbstractC3526dh.m20671e(cuVar.f22067a));
                    }
                    return a20;
                }
                break;
            case 34:
            case 48:
                if (i5 == 2) {
                    C3580fa faVar5 = (C3580fa) elVar;
                    int a22 = C3509cr.m20693a(bArr, i, cuVar);
                    int i28 = cuVar.f22067a + a22;
                    while (a22 < i28) {
                        a22 = C3509cr.m20690b(bArr, a22, cuVar);
                        faVar5.mo20509a(AbstractC3526dh.m20673a(cuVar.f22068b));
                    }
                    if (a22 == i28) {
                        return a22;
                    }
                    throw zzfo.m19191a();
                } else if (i5 == 0) {
                    C3580fa faVar6 = (C3580fa) elVar;
                    int b3 = C3509cr.m20690b(bArr, i, cuVar);
                    faVar6.mo20509a(AbstractC3526dh.m20673a(cuVar.f22068b));
                    while (b3 < i2) {
                        int a23 = C3509cr.m20693a(bArr, b3, cuVar);
                        if (i3 != cuVar.f22067a) {
                            return b3;
                        }
                        b3 = C3509cr.m20690b(bArr, a23, cuVar);
                        faVar6.mo20509a(AbstractC3526dh.m20673a(cuVar.f22068b));
                    }
                    return b3;
                }
                break;
            case 49:
                if (i5 == 3) {
                    AbstractC3608gb a24 = m20472a(i6);
                    int i29 = (i3 & (-8)) | 4;
                    int a25 = C3509cr.m20696a(a24, bArr, i, i2, i29, cuVar);
                    elVar.add(cuVar.f22069c);
                    while (a25 < i2) {
                        int a26 = C3509cr.m20693a(bArr, a25, cuVar);
                        if (i3 != cuVar.f22067a) {
                            return a25;
                        }
                        a25 = C3509cr.m20696a(a24, bArr, a26, i2, i29, cuVar);
                        elVar.add(cuVar.f22069c);
                    }
                    return a25;
                }
                break;
        }
        return i;
    }

    /* renamed from: a */
    private final <K, V> int m20453a(T t, byte[] bArr, int i, int i2, int i3, long j, C3512cu cuVar) throws IOException {
        int i4;
        Unsafe unsafe = f22190b;
        Object b = m20450b(i3);
        Object object = unsafe.getObject(t, j);
        if (this.f22207s.mo20494c(object)) {
            Object e = this.f22207s.mo20492e(b);
            this.f22207s.mo20496a(e, object);
            unsafe.putObject(t, j, e);
            object = e;
        }
        C3583fd<?, ?> f = this.f22207s.mo20491f(b);
        Map<?, ?> a = this.f22207s.mo20497a(object);
        int a2 = C3509cr.m20693a(bArr, i, cuVar);
        int i5 = cuVar.f22067a;
        if (i5 < 0 || i5 > i2 - a2) {
            throw zzfo.m19191a();
        }
        int i6 = i5 + a2;
        Object obj = (K) f.f22183b;
        Object obj2 = (V) f.f22185d;
        while (a2 < i6) {
            int i7 = a2 + 1;
            int i8 = bArr[a2];
            if (i8 < 0) {
                int a3 = C3509cr.m20698a(i8, bArr, i7, cuVar);
                i8 = cuVar.f22067a;
                i4 = a3;
            } else {
                i4 = i7;
            }
            int i9 = i8 & 7;
            switch (i8 >>> 3) {
                case 1:
                    if (i9 != f.f22182a.zzb()) {
                        break;
                    } else {
                        a2 = m20451a(bArr, i4, i2, f.f22182a, (Class<?>) null, cuVar);
                        obj = (K) cuVar.f22069c;
                        continue;
                    }
                case 2:
                    if (i9 != f.f22184c.zzb()) {
                        break;
                    } else {
                        a2 = m20451a(bArr, i4, i2, f.f22184c, f.f22185d.getClass(), cuVar);
                        obj2 = (V) cuVar.f22069c;
                        continue;
                    }
            }
            a2 = C3509cr.m20701a(i8, bArr, i4, i2, cuVar);
        }
        if (a2 == i6) {
            a.put(obj, obj2);
            return i6;
        }
        throw zzfo.m19185g();
    }

    /* renamed from: a */
    private final int m20455a(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, C3512cu cuVar) throws IOException {
        int i9;
        Unsafe unsafe = f22190b;
        long j2 = this.f22191c[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(C3509cr.m20689c(bArr, i)));
                    i9 = i + 8;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(C3509cr.m20687d(bArr, i)));
                    i9 = i + 4;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 53:
            case 54:
                if (i5 == 0) {
                    i9 = C3509cr.m20690b(bArr, i, cuVar);
                    unsafe.putObject(t, j, Long.valueOf(cuVar.f22068b));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 55:
            case 62:
                if (i5 == 0) {
                    i9 = C3509cr.m20693a(bArr, i, cuVar);
                    unsafe.putObject(t, j, Integer.valueOf(cuVar.f22067a));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(C3509cr.m20691b(bArr, i)));
                    i9 = i + 8;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(C3509cr.m20694a(bArr, i)));
                    i9 = i + 4;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 58:
                if (i5 == 0) {
                    i9 = C3509cr.m20690b(bArr, i, cuVar);
                    unsafe.putObject(t, j, Boolean.valueOf(cuVar.f22068b != 0));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 59:
                if (i5 == 2) {
                    int a = C3509cr.m20693a(bArr, i, cuVar);
                    int i10 = cuVar.f22067a;
                    if (i10 == 0) {
                        unsafe.putObject(t, j, "");
                    } else if ((i6 & 536870912) == 0 || C3640hc.m20180a(bArr, a, a + i10)) {
                        unsafe.putObject(t, j, new String(bArr, a, i10, C3558ef.f22152a));
                        a += i10;
                    } else {
                        throw zzfo.m19184h();
                    }
                    unsafe.putInt(t, j2, i4);
                    return a;
                }
                return i;
            case 60:
                if (i5 == 2) {
                    int a2 = C3509cr.m20695a(m20472a(i8), bArr, i, i2, cuVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, cuVar.f22069c);
                    } else {
                        unsafe.putObject(t, j, C3558ef.m20542a(object, cuVar.f22069c));
                    }
                    unsafe.putInt(t, j2, i4);
                    return a2;
                }
                return i;
            case 61:
                if (i5 == 2) {
                    i9 = C3509cr.m20685e(bArr, i, cuVar);
                    unsafe.putObject(t, j, cuVar.f22069c);
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 63:
                if (i5 == 0) {
                    int a3 = C3509cr.m20693a(bArr, i, cuVar);
                    int i11 = cuVar.f22067a;
                    AbstractC3563ek c = m20443c(i8);
                    if (c == null || c.mo20530a(i11)) {
                        unsafe.putObject(t, j, Integer.valueOf(i11));
                        i9 = a3;
                        unsafe.putInt(t, j2, i4);
                        return i9;
                    }
                    m20437e(t).m20254a(i3, Long.valueOf(i11));
                    return a3;
                }
                return i;
            case 66:
                if (i5 == 0) {
                    i9 = C3509cr.m20693a(bArr, i, cuVar);
                    unsafe.putObject(t, j, Integer.valueOf(AbstractC3526dh.m20671e(cuVar.f22067a)));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 67:
                if (i5 == 0) {
                    i9 = C3509cr.m20690b(bArr, i, cuVar);
                    unsafe.putObject(t, j, Long.valueOf(AbstractC3526dh.m20673a(cuVar.f22068b)));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 68:
                if (i5 == 3) {
                    i9 = C3509cr.m20696a(m20472a(i8), bArr, i, i2, (i3 & (-8)) | 4, cuVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, cuVar.f22069c);
                    } else {
                        unsafe.putObject(t, j, C3558ef.m20542a(object2, cuVar.f22069c));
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
    private final AbstractC3608gb m20472a(int i) {
        int i2 = (i / 3) << 1;
        AbstractC3608gb gbVar = (AbstractC3608gb) this.f22192d[i2];
        if (gbVar != null) {
            return gbVar;
        }
        AbstractC3608gb<T> a = C3602fw.m20426a().m20425a((Class) ((Class) this.f22192d[i2 + 1]));
        this.f22192d[i2] = a;
        return a;
    }

    /* renamed from: b */
    private final Object m20450b(int i) {
        return this.f22192d[(i / 3) << 1];
    }

    /* renamed from: c */
    private final AbstractC3563ek m20443c(int i) {
        return (AbstractC3563ek) this.f22192d[((i / 3) << 1) + 1];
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
        r1 = r8.f22201m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x056f, code lost:
        if (r1 >= r8.f22202n) goto L_0x0580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0571, code lost:
        r0 = (com.google.android.gms.internal.measurement.C3628gv) r8.m20458a((java.lang.Object) r11, r8.f22200l[r1], (int) r0, (com.google.android.gms.internal.measurement.AbstractC3626gt<UT, int>) r8.f22205q);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0580, code lost:
        if (r0 == null) goto L_0x0587;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0582, code lost:
        r8.f22205q.mo20261b((java.lang.Object) r11, (T) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0587, code lost:
        if (r6 != 0) goto L_0x0593;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x058b, code lost:
        if (r2 != r32) goto L_0x058e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0592, code lost:
        throw com.google.android.gms.internal.measurement.zzfo.m19185g();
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
        throw com.google.android.gms.internal.measurement.zzfo.m19185g();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m20452a(T r29, byte[] r30, int r31, int r32, int r33, com.google.android.gms.internal.measurement.C3512cu r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3595fp.m20452a(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.cu):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [int] */
    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: a */
    public final void mo20407a(T t, byte[] bArr, int i, int i2, C3512cu cuVar) throws IOException {
        byte b;
        int i3;
        int i4;
        int i5;
        C3595fp<T> fpVar = this;
        T t2 = t;
        byte[] bArr2 = bArr;
        int i6 = i2;
        C3512cu cuVar2 = cuVar;
        if (fpVar.f22198j) {
            Unsafe unsafe = f22190b;
            int i7 = -1;
            int i8 = i;
            int i9 = -1;
            int i10 = 0;
            while (i8 < i6) {
                int i11 = i8 + 1;
                byte b2 = bArr2[i8];
                if (b2 < 0) {
                    i3 = C3509cr.m20698a(b2, bArr2, i11, cuVar2);
                    b = cuVar2.f22067a;
                } else {
                    b = b2;
                    i3 = i11;
                }
                int i12 = b >>> 3;
                int i13 = b & 7;
                if (i12 > i9) {
                    i4 = fpVar.m20471a(i12, i10 / 3);
                } else {
                    i4 = fpVar.m20433g(i12);
                }
                if (i4 == i7) {
                    i9 = i12;
                    i5 = i3;
                    unsafe = unsafe;
                    i10 = 0;
                } else {
                    int i14 = fpVar.f22191c[i4 + 1];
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
                                    C3632gz.m20234a(t2, j, C3509cr.m20689c(bArr2, i3));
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
                                    C3632gz.m20233a((Object) t2, j, C3509cr.m20687d(bArr2, i3));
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
                                    int b3 = C3509cr.m20690b(bArr2, i3, cuVar2);
                                    unsafe.putLong(t, j, cuVar2.f22068b);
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
                                    i8 = C3509cr.m20693a(bArr2, i3, cuVar2);
                                    unsafe.putInt(t2, j, cuVar2.f22067a);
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
                                    unsafe.putLong(t, j, C3509cr.m20691b(bArr2, i3));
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
                                    unsafe.putInt(t2, j, C3509cr.m20694a(bArr2, i3));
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
                                    int b4 = C3509cr.m20690b(bArr2, i3, cuVar2);
                                    if (cuVar2.f22068b == 0) {
                                        z = false;
                                    }
                                    C3632gz.m20229a(t2, j, z);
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
                                        i8 = C3509cr.m20688c(bArr2, i3, cuVar2);
                                    } else {
                                        i8 = C3509cr.m20686d(bArr2, i3, cuVar2);
                                    }
                                    unsafe.putObject(t2, j, cuVar2.f22069c);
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
                                    i8 = C3509cr.m20695a(fpVar.m20472a(i4), bArr2, i3, i6, cuVar2);
                                    Object object = unsafe.getObject(t2, j);
                                    if (object == null) {
                                        unsafe.putObject(t2, j, cuVar2.f22069c);
                                    } else {
                                        unsafe.putObject(t2, j, C3558ef.m20542a(object, cuVar2.f22069c));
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
                                    i8 = C3509cr.m20685e(bArr2, i3, cuVar2);
                                    unsafe.putObject(t2, j, cuVar2.f22069c);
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
                                    i8 = C3509cr.m20693a(bArr2, i3, cuVar2);
                                    unsafe.putInt(t2, j, cuVar2.f22067a);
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
                                    i8 = C3509cr.m20693a(bArr2, i3, cuVar2);
                                    unsafe.putInt(t2, j, AbstractC3526dh.m20671e(cuVar2.f22067a));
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
                                    int b5 = C3509cr.m20690b(bArr2, i3, cuVar2);
                                    unsafe.putLong(t, j, AbstractC3526dh.m20673a(cuVar2.f22068b));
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
                            i8 = m20454a((C3595fp<T>) t, bArr, i3, i2, b, i12, i13, i10, i14, i15, j, cuVar);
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
                                i8 = m20455a((C3595fp<T>) t, bArr, i5, i2, b, i9, i13, i14, i15, j, i10, cuVar);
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
                                i8 = m20453a((C3595fp<T>) t, bArr, i5, i2, i10, j, cuVar);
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
                        AbstractC3564el elVar = (AbstractC3564el) unsafe.getObject(t2, j);
                        if (!elVar.mo20522a()) {
                            int size = elVar.size();
                            elVar = elVar.mo20416a(size == 0 ? 10 : size << 1);
                            unsafe.putObject(t2, j, elVar);
                        }
                        i8 = C3509cr.m20697a(fpVar.m20472a(i4), b, bArr, i3, i2, elVar, cuVar);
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
                i8 = C3509cr.m20699a(b, bArr, i5, i2, m20437e(t), cuVar);
                t2 = t;
                bArr2 = bArr;
                cuVar2 = cuVar;
                i7 = -1;
                i6 = i2;
                fpVar = this;
            }
            if (i8 != i6) {
                throw zzfo.m19185g();
            }
            return;
        }
        m20452a((C3595fp<T>) t, bArr, i, i2, 0, cuVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: c */
    public final void mo20404c(T t) {
        int i;
        int i2 = this.f22201m;
        while (true) {
            i = this.f22202n;
            if (i2 >= i) {
                break;
            }
            long d = m20440d(this.f22200l[i2]) & 1048575;
            Object f = C3632gz.m20207f(t, d);
            if (f != null) {
                C3632gz.m20230a(t, d, this.f22207s.mo20493d(f));
            }
            i2++;
        }
        int length = this.f22200l.length;
        while (i < length) {
            this.f22204p.mo20513b(t, this.f22200l[i]);
            i++;
        }
        this.f22205q.mo20258d(t);
        if (this.f22196h) {
            this.f22206r.mo20608c(t);
        }
    }

    /* renamed from: a */
    private final <UT, UB> UB m20458a(Object obj, int i, UB ub, AbstractC3626gt<UT, UB> gtVar) {
        AbstractC3563ek c;
        int i2 = this.f22191c[i];
        Object f = C3632gz.m20207f(obj, m20440d(i) & 1048575);
        return (f == null || (c = m20443c(i)) == null) ? ub : (UB) m20470a(i, i2, this.f22207s.mo20497a(f), c, (AbstractC3563ek) ub, (AbstractC3626gt<UT, AbstractC3563ek>) gtVar);
    }

    /* renamed from: a */
    private final <K, V, UT, UB> UB m20470a(int i, int i2, Map<K, V> map, AbstractC3563ek ekVar, UB ub, AbstractC3626gt<UT, UB> gtVar) {
        C3583fd<?, ?> f = this.f22207s.mo20491f(m20450b(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!ekVar.mo20530a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = gtVar.mo20274a();
                }
                C3522dd b = zzdu.m19278b(C3584fe.m20503a(f, next.getKey(), next.getValue()));
                try {
                    C3584fe.m20502a(b.m20677b(), f, next.getKey(), next.getValue());
                    gtVar.mo20269a((AbstractC3626gt<UT, UB>) ub, i2, b.m20678a());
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
    @Override // com.google.android.gms.internal.measurement.AbstractC3608gb
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo20403d(T r14) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3595fp.mo20403d(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private static boolean m20460a(Object obj, int i, AbstractC3608gb gbVar) {
        return gbVar.mo20403d(C3632gz.m20207f(obj, i & 1048575));
    }

    /* renamed from: a */
    private static void m20469a(int i, Object obj, AbstractC3652ho hoVar) throws IOException {
        if (obj instanceof String) {
            hoVar.mo20142a(i, (String) obj);
        } else {
            hoVar.mo20145a(i, (zzdu) obj);
        }
    }

    /* renamed from: a */
    private final void m20459a(Object obj, int i, AbstractC3609gc gcVar) throws IOException {
        if (m20435f(i)) {
            C3632gz.m20230a(obj, i & 1048575, gcVar.mo20373m());
        } else if (this.f22197i) {
            C3632gz.m20230a(obj, i & 1048575, gcVar.mo20375l());
        } else {
            C3632gz.m20230a(obj, i & 1048575, gcVar.mo20371n());
        }
    }

    /* renamed from: d */
    private final int m20440d(int i) {
        return this.f22191c[i + 1];
    }

    /* renamed from: e */
    private final int m20438e(int i) {
        return this.f22191c[i + 2];
    }

    /* renamed from: b */
    private static <T> double m20446b(T t, long j) {
        return ((Double) C3632gz.m20207f(t, j)).doubleValue();
    }

    /* renamed from: c */
    private static <T> float m20442c(T t, long j) {
        return ((Float) C3632gz.m20207f(t, j)).floatValue();
    }

    /* renamed from: d */
    private static <T> int m20439d(T t, long j) {
        return ((Integer) C3632gz.m20207f(t, j)).intValue();
    }

    /* renamed from: e */
    private static <T> long m20436e(T t, long j) {
        return ((Long) C3632gz.m20207f(t, j)).longValue();
    }

    /* renamed from: f */
    private static <T> boolean m20434f(T t, long j) {
        return ((Boolean) C3632gz.m20207f(t, j)).booleanValue();
    }

    /* renamed from: c */
    private final boolean m20441c(T t, T t2, int i) {
        return m20463a((C3595fp<T>) t, i) == m20463a((C3595fp<T>) t2, i);
    }

    /* renamed from: a */
    private final boolean m20461a(T t, int i, int i2, int i3) {
        if (this.f22198j) {
            return m20463a((C3595fp<T>) t, i);
        }
        return (i2 & i3) != 0;
    }

    /* renamed from: a */
    private final boolean m20463a(T t, int i) {
        if (this.f22198j) {
            int d = m20440d(i);
            long j = d & 1048575;
            switch ((d & 267386880) >>> 20) {
                case 0:
                    return C3632gz.m20210e(t, j) != 0.0d;
                case 1:
                    return C3632gz.m20214d(t, j) != 0.0f;
                case 2:
                    return C3632gz.m20224b(t, j) != 0;
                case 3:
                    return C3632gz.m20224b(t, j) != 0;
                case 4:
                    return C3632gz.m20236a(t, j) != 0;
                case 5:
                    return C3632gz.m20224b(t, j) != 0;
                case 6:
                    return C3632gz.m20236a(t, j) != 0;
                case 7:
                    return C3632gz.m20219c(t, j);
                case 8:
                    Object f = C3632gz.m20207f(t, j);
                    if (f instanceof String) {
                        return !((String) f).isEmpty();
                    }
                    if (f instanceof zzdu) {
                        return !zzdu.zza.equals(f);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return C3632gz.m20207f(t, j) != null;
                case 10:
                    return !zzdu.zza.equals(C3632gz.m20207f(t, j));
                case 11:
                    return C3632gz.m20236a(t, j) != 0;
                case 12:
                    return C3632gz.m20236a(t, j) != 0;
                case 13:
                    return C3632gz.m20236a(t, j) != 0;
                case 14:
                    return C3632gz.m20224b(t, j) != 0;
                case 15:
                    return C3632gz.m20236a(t, j) != 0;
                case 16:
                    return C3632gz.m20224b(t, j) != 0;
                case 17:
                    return C3632gz.m20207f(t, j) != null;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            int e = m20438e(i);
            return (C3632gz.m20236a(t, (long) (e & 1048575)) & (1 << (e >>> 20))) != 0;
        }
    }

    /* renamed from: b */
    private final void m20448b(T t, int i) {
        if (!this.f22198j) {
            int e = m20438e(i);
            long j = e & 1048575;
            C3632gz.m20232a((Object) t, j, C3632gz.m20236a(t, j) | (1 << (e >>> 20)));
        }
    }

    /* renamed from: a */
    private final boolean m20462a(T t, int i, int i2) {
        return C3632gz.m20236a(t, (long) (m20438e(i2) & 1048575)) == i;
    }

    /* renamed from: b */
    private final void m20447b(T t, int i, int i2) {
        C3632gz.m20232a((Object) t, m20438e(i2) & 1048575, i);
    }

    /* renamed from: g */
    private final int m20433g(int i) {
        if (i < this.f22193e || i > this.f22194f) {
            return -1;
        }
        return m20449b(i, 0);
    }

    /* renamed from: a */
    private final int m20471a(int i, int i2) {
        if (i < this.f22193e || i > this.f22194f) {
            return -1;
        }
        return m20449b(i, i2);
    }

    /* renamed from: b */
    private final int m20449b(int i, int i2) {
        int length = (this.f22191c.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.f22191c[i4];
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

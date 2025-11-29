package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;
import com.lody.virtual.remote.InstalledAppInfo;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzjk<T> implements zzjv<T> {

    /* renamed from: a */
    public static final int[] f20716a = new int[0];

    /* renamed from: b */
    public static final Unsafe f20717b = zzkt.m23207c();

    /* renamed from: c */
    public final int[] f20718c;

    /* renamed from: d */
    public final Object[] f20719d;

    /* renamed from: e */
    public final int f20720e;

    /* renamed from: f */
    public final int f20721f;

    /* renamed from: g */
    public final zzjg f20722g;

    /* renamed from: h */
    public final boolean f20723h;

    /* renamed from: i */
    public final boolean f20724i;

    /* renamed from: j */
    public final boolean f20725j;

    /* renamed from: k */
    public final boolean f20726k;

    /* renamed from: l */
    public final int[] f20727l;

    /* renamed from: m */
    public final int f20728m;

    /* renamed from: n */
    public final int f20729n;

    /* renamed from: o */
    public final zzjo f20730o;

    /* renamed from: p */
    public final zziq f20731p;

    /* renamed from: q */
    public final zzkn<?, ?> f20732q;

    /* renamed from: r */
    public final zzhk<?> f20733r;

    /* renamed from: s */
    public final zziz f20734s;

    public zzjk(int[] iArr, Object[] objArr, int i, int i2, zzjg zzjgVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzjo zzjoVar, zziq zziqVar, zzkn<?, ?> zzknVar, zzhk<?> zzhkVar, zziz zzizVar) {
        this.f20718c = iArr;
        this.f20719d = objArr;
        this.f20720e = i;
        this.f20721f = i2;
        this.f20724i = zzjgVar instanceof zzhv;
        this.f20725j = z;
        this.f20723h = zzhkVar != null && zzhkVar.mo23616a(zzjgVar);
        this.f20726k = false;
        this.f20727l = iArr2;
        this.f20728m = i3;
        this.f20729n = i4;
        this.f20730o = zzjoVar;
        this.f20731p = zziqVar;
        this.f20732q = zzknVar;
        this.f20733r = zzhkVar;
        this.f20722g = zzjgVar;
        this.f20734s = zzizVar;
    }

    /* renamed from: a */
    public static <T> zzjk<T> m23448a(Class<T> cls, zzje zzjeVar, zzjo zzjoVar, zziq zziqVar, zzkn<?, ?> zzknVar, zzhk<?> zzhkVar, zziz zzizVar) {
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
        Class<?> cls2;
        int[] iArr2;
        int i13;
        int i14;
        int i15;
        int i16;
        Field field;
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
        int i27;
        char charAt5;
        int i28;
        char charAt6;
        int i29;
        char charAt7;
        char charAt8;
        char charAt9;
        char charAt10;
        char charAt11;
        char charAt12;
        char charAt13;
        if (zzjeVar instanceof zzjt) {
            zzjt zzjtVar = (zzjt) zzjeVar;
            boolean z = zzjtVar.mo23266b() == zzhv.zze.f20658j;
            String a = zzjtVar.m23406a();
            int length = a.length();
            if (a.charAt(0) >= 55296) {
                int i30 = 1;
                while (true) {
                    i = i30 + 1;
                    if (a.charAt(i30) < 55296) {
                        break;
                    }
                    i30 = i;
                }
            } else {
                i = 1;
            }
            int i31 = i + 1;
            int charAt14 = a.charAt(i);
            if (charAt14 >= 55296) {
                int i32 = charAt14 & 8191;
                int i33 = 13;
                while (true) {
                    i2 = i31 + 1;
                    charAt13 = a.charAt(i31);
                    if (charAt13 < 55296) {
                        break;
                    }
                    i32 |= (charAt13 & 8191) << i33;
                    i33 += 13;
                    i31 = i2;
                }
                charAt14 = i32 | (charAt13 << i33);
            } else {
                i2 = i31;
            }
            if (charAt14 == 0) {
                iArr = f20716a;
                i9 = 0;
                i8 = 0;
                i7 = 0;
                i6 = 0;
                i5 = 0;
                i4 = 0;
                i3 = 0;
            } else {
                int i34 = i2 + 1;
                char charAt15 = a.charAt(i2);
                if (charAt15 >= 55296) {
                    int i35 = charAt15 & 8191;
                    int i36 = 13;
                    while (true) {
                        i21 = i34 + 1;
                        charAt12 = a.charAt(i34);
                        if (charAt12 < 55296) {
                            break;
                        }
                        i35 |= (charAt12 & 8191) << i36;
                        i36 += 13;
                        i34 = i21;
                    }
                    i22 = (charAt12 << i36) | i35;
                } else {
                    i21 = i34;
                    i22 = charAt15;
                }
                int i37 = i21 + 1;
                int charAt16 = a.charAt(i21);
                if (charAt16 >= 55296) {
                    int i38 = charAt16 & 8191;
                    int i39 = 13;
                    while (true) {
                        i23 = i37 + 1;
                        charAt11 = a.charAt(i37);
                        if (charAt11 < 55296) {
                            break;
                        }
                        i38 |= (charAt11 & 8191) << i39;
                        i39 += 13;
                        i37 = i23;
                    }
                    charAt16 = i38 | (charAt11 << i39);
                } else {
                    i23 = i37;
                }
                int i40 = i23 + 1;
                int charAt17 = a.charAt(i23);
                if (charAt17 >= 55296) {
                    int i41 = charAt17 & 8191;
                    int i42 = 13;
                    while (true) {
                        i24 = i40 + 1;
                        charAt10 = a.charAt(i40);
                        if (charAt10 < 55296) {
                            break;
                        }
                        i41 |= (charAt10 & 8191) << i42;
                        i42 += 13;
                        i40 = i24;
                    }
                    charAt17 = (charAt10 << i42) | i41;
                } else {
                    i24 = i40;
                }
                int i43 = i24 + 1;
                i6 = a.charAt(i24);
                if (i6 >= 55296) {
                    int i44 = i6 & 8191;
                    int i45 = 13;
                    while (true) {
                        i25 = i43 + 1;
                        charAt9 = a.charAt(i43);
                        if (charAt9 < 55296) {
                            break;
                        }
                        i44 |= (charAt9 & 8191) << i45;
                        i45 += 13;
                        i43 = i25;
                    }
                    i6 = (charAt9 << i45) | i44;
                } else {
                    i25 = i43;
                }
                int i46 = i25 + 1;
                i5 = a.charAt(i25);
                if (i5 >= 55296) {
                    int i47 = i5 & 8191;
                    int i48 = 13;
                    while (true) {
                        i26 = i46 + 1;
                        charAt8 = a.charAt(i46);
                        if (charAt8 < 55296) {
                            break;
                        }
                        i47 |= (charAt8 & 8191) << i48;
                        i48 += 13;
                        i46 = i26;
                    }
                    i5 = (charAt8 << i48) | i47;
                } else {
                    i26 = i46;
                }
                int i49 = i26 + 1;
                int charAt18 = a.charAt(i26);
                if (charAt18 >= 55296) {
                    int i50 = charAt18 & 8191;
                    int i51 = 13;
                    while (true) {
                        i29 = i49 + 1;
                        charAt7 = a.charAt(i49);
                        if (charAt7 < 55296) {
                            break;
                        }
                        i50 |= (charAt7 & 8191) << i51;
                        i51 += 13;
                        i49 = i29;
                    }
                    charAt18 = (charAt7 << i51) | i50;
                    i49 = i29;
                }
                int i52 = i49 + 1;
                int charAt19 = a.charAt(i49);
                if (charAt19 >= 55296) {
                    int i53 = charAt19 & 8191;
                    int i54 = 13;
                    while (true) {
                        i28 = i52 + 1;
                        charAt6 = a.charAt(i52);
                        if (charAt6 < 55296) {
                            break;
                        }
                        i53 |= (charAt6 & 8191) << i54;
                        i54 += 13;
                        i52 = i28;
                    }
                    charAt19 = i53 | (charAt6 << i54);
                    i52 = i28;
                }
                int i55 = i52 + 1;
                int charAt20 = a.charAt(i52);
                if (charAt20 >= 55296) {
                    int i56 = charAt20 & 8191;
                    int i57 = 13;
                    int i58 = i55;
                    while (true) {
                        i27 = i58 + 1;
                        charAt5 = a.charAt(i58);
                        if (charAt5 < 55296) {
                            break;
                        }
                        i56 |= (charAt5 & 8191) << i57;
                        i57 += 13;
                        i58 = i27;
                    }
                    charAt20 = i56 | (charAt5 << i57);
                    i55 = i27;
                }
                int[] iArr3 = new int[charAt20 + charAt18 + charAt19];
                i8 = (i22 << 1) + charAt16;
                i2 = i55;
                i3 = i22;
                i9 = charAt18;
                i4 = charAt20;
                iArr = iArr3;
                i7 = charAt17;
            }
            Unsafe unsafe = f20717b;
            Object[] c = zzjtVar.m23405c();
            Class<?> cls3 = zzjtVar.mo23264m().getClass();
            int[] iArr4 = new int[i5 * 3];
            Object[] objArr = new Object[i5 << 1];
            int i59 = i4 + i9;
            int i60 = i4;
            int i61 = i59;
            int i62 = 0;
            int i63 = 0;
            while (i2 < length) {
                int i64 = i2 + 1;
                int charAt21 = a.charAt(i2);
                char c2 = 55296;
                if (charAt21 >= 55296) {
                    int i65 = charAt21 & 8191;
                    int i66 = 13;
                    int i67 = i64;
                    while (true) {
                        i20 = i67 + 1;
                        charAt4 = a.charAt(i67);
                        if (charAt4 < c2) {
                            break;
                        }
                        i65 |= (charAt4 & 8191) << i66;
                        i66 += 13;
                        i67 = i20;
                        c2 = 55296;
                    }
                    charAt21 = i65 | (charAt4 << i66);
                    i10 = i20;
                } else {
                    i10 = i64;
                }
                int i68 = i10 + 1;
                int charAt22 = a.charAt(i10);
                length = length;
                char c3 = 55296;
                if (charAt22 >= 55296) {
                    int i69 = charAt22 & 8191;
                    int i70 = 13;
                    int i71 = i68;
                    while (true) {
                        i19 = i71 + 1;
                        charAt3 = a.charAt(i71);
                        if (charAt3 < c3) {
                            break;
                        }
                        i69 |= (charAt3 & 8191) << i70;
                        i70 += 13;
                        i71 = i19;
                        c3 = 55296;
                    }
                    charAt22 = i69 | (charAt3 << i70);
                    i11 = i19;
                } else {
                    i11 = i68;
                }
                i4 = i4;
                int i72 = charAt22 & 255;
                i6 = i6;
                if ((charAt22 & 1024) != 0) {
                    i62++;
                    iArr[i62] = i63;
                }
                i62 = i62;
                if (i72 >= 51) {
                    int i73 = i11 + 1;
                    int charAt23 = a.charAt(i11);
                    char c4 = 55296;
                    if (charAt23 >= 55296) {
                        int i74 = charAt23 & 8191;
                        int i75 = 13;
                        while (true) {
                            i18 = i73 + 1;
                            charAt2 = a.charAt(i73);
                            if (charAt2 < c4) {
                                break;
                            }
                            i74 |= (charAt2 & 8191) << i75;
                            i75 += 13;
                            i73 = i18;
                            c4 = 55296;
                        }
                        charAt23 = i74 | (charAt2 << i75);
                        i73 = i18;
                    }
                    int i76 = i72 - 51;
                    i12 = i73;
                    if (i76 == 9 || i76 == 17) {
                        i17 = 1;
                        i8++;
                        objArr[((i63 / 3) << 1) + 1] = c[i8];
                    } else {
                        if (i76 == 12 && !z) {
                            i8++;
                            objArr[((i63 / 3) << 1) + 1] = c[i8];
                        }
                        i17 = 1;
                    }
                    int i77 = charAt23 << i17;
                    Object obj = c[i77];
                    if (obj instanceof Field) {
                        field2 = (Field) obj;
                    } else {
                        field2 = m23447a(cls3, (String) obj);
                        c[i77] = field2;
                    }
                    iArr2 = iArr4;
                    i13 = (int) unsafe.objectFieldOffset(field2);
                    int i78 = i77 + 1;
                    Object obj2 = c[i78];
                    if (obj2 instanceof Field) {
                        field3 = (Field) obj2;
                    } else {
                        field3 = m23447a(cls3, (String) obj2);
                        c[i78] = field3;
                    }
                    i14 = (int) unsafe.objectFieldOffset(field3);
                    cls2 = cls3;
                    i15 = 0;
                } else {
                    iArr2 = iArr4;
                    int i79 = i8 + 1;
                    Field a2 = m23447a(cls3, (String) c[i8]);
                    if (i72 == 9 || i72 == 17) {
                        objArr[((i63 / 3) << 1) + 1] = a2.getType();
                    } else {
                        if (i72 == 27 || i72 == 49) {
                            i16 = i79 + 1;
                            objArr[((i63 / 3) << 1) + 1] = c[i79];
                        } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                            if (!z) {
                                i16 = i79 + 1;
                                objArr[((i63 / 3) << 1) + 1] = c[i79];
                            }
                        } else if (i72 == 50) {
                            i60++;
                            iArr[i60] = i63;
                            int i80 = (i63 / 3) << 1;
                            i16 = i79 + 1;
                            objArr[i80] = c[i79];
                            if ((charAt22 & 2048) != 0) {
                                i16++;
                                objArr[i80 + 1] = c[i16];
                            }
                        }
                        i13 = (int) unsafe.objectFieldOffset(a2);
                        if ((charAt22 & 4096) == 4096 || i72 > 17) {
                            cls2 = cls3;
                            i14 = 1048575;
                            i12 = i11;
                            i15 = 0;
                        } else {
                            int i81 = i11 + 1;
                            int charAt24 = a.charAt(i11);
                            if (charAt24 >= 55296) {
                                int i82 = charAt24 & 8191;
                                int i83 = 13;
                                while (true) {
                                    i12 = i81 + 1;
                                    charAt = a.charAt(i81);
                                    if (charAt < 55296) {
                                        break;
                                    }
                                    i82 |= (charAt & 8191) << i83;
                                    i83 += 13;
                                    i81 = i12;
                                }
                                charAt24 = i82 | (charAt << i83);
                            } else {
                                i12 = i81;
                            }
                            int i84 = (i3 << 1) + (charAt24 / 32);
                            Object obj3 = c[i84];
                            if (obj3 instanceof Field) {
                                field = (Field) obj3;
                            } else {
                                field = m23447a(cls3, (String) obj3);
                                c[i84] = field;
                            }
                            cls2 = cls3;
                            i14 = (int) unsafe.objectFieldOffset(field);
                            i15 = charAt24 % 32;
                        }
                        if (i72 >= 18 && i72 <= 49) {
                            i61++;
                            iArr[i61] = i13;
                        }
                        i8 = i16;
                    }
                    i16 = i79;
                    i13 = (int) unsafe.objectFieldOffset(a2);
                    if ((charAt22 & 4096) == 4096) {
                    }
                    cls2 = cls3;
                    i14 = 1048575;
                    i12 = i11;
                    i15 = 0;
                    if (i72 >= 18) {
                        i61++;
                        iArr[i61] = i13;
                    }
                    i8 = i16;
                }
                int i85 = i63 + 1;
                iArr2[i63] = charAt21;
                int i86 = i85 + 1;
                a = a;
                iArr2[i85] = ((charAt22 & 512) != 0 ? 536870912 : 0) | ((charAt22 & 256) != 0 ? InstalledAppInfo.FLAG_XPOSED_MODULE : 0) | (i72 << 20) | i13;
                i63 = i86 + 1;
                iArr2[i86] = (i15 << 20) | i14;
                iArr4 = iArr2;
                cls3 = cls2;
                i2 = i12;
            }
            return new zzjk<>(iArr4, objArr, i7, i6, zzjtVar.mo23264m(), z, false, iArr, i4, i59, zzjoVar, zziqVar, zzknVar, zzhkVar, zzizVar);
        }
        ((zzkk) zzjeVar).mo23266b();
        int i87 = zzhv.zze.f20658j;
        throw new NoSuchMethodError();
    }

    /* renamed from: e */
    public static zzkq m23420e(Object obj) {
        zzhv zzhvVar = (zzhv) obj;
        zzkq zzkqVar = zzhvVar.zzb;
        if (zzkqVar != zzkq.m23241a()) {
            return zzkqVar;
        }
        zzkq b = zzkq.m23235b();
        zzhvVar.zzb = b;
        return b;
    }

    /* renamed from: f */
    public static boolean m23418f(int i) {
        return (i & 536870912) != 0;
    }

    /* renamed from: f */
    public static <T> boolean m23417f(T t, long j) {
        return ((Boolean) zzkt.m23193f(t, j)).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: b */
    public final T mo23395b() {
        return (T) this.f20730o.mo23413a(this.f20722g);
    }

    /* renamed from: c */
    public final zzic m23426c(int i) {
        return (zzic) this.f20719d[((i / 3) << 1) + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: d */
    public final int mo23391d(T t) {
        int i;
        long j;
        int i2;
        int b;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b2;
        int i8;
        int i9;
        int i10;
        int i11 = 267386880;
        int i12 = 1048575;
        int i13 = 1;
        if (this.f20725j) {
            Unsafe unsafe = f20717b;
            int i14 = 0;
            int i15 = 0;
            while (i14 < this.f20718c.length) {
                int d = m23423d(i14);
                int i16 = (d & i11) >>> 20;
                int i17 = this.f20718c[i14];
                long j2 = d & 1048575;
                if (i16 >= zzhp.DOUBLE_LIST_PACKED.m23589b() && i16 <= zzhp.SINT64_LIST_PACKED.m23589b()) {
                    int i18 = this.f20718c[i14 + 2];
                }
                switch (i16) {
                    case 0:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23700b(i17, 0.0d);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 1:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23699b(i17, 0.0f);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 2:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23680d(i17, zzkt.m23210b(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 3:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23676e(i17, zzkt.m23210b(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 4:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23673f(i17, zzkt.m23222a(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 5:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23668g(i17, 0L);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 6:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23661i(i17, 0);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 7:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23693b(i17, true);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 8:
                        if (m23446a((zzjk<T>) t, i14)) {
                            Object f = zzkt.m23193f(t, j2);
                            if (f instanceof zzgm) {
                                b2 = zzhf.m23684c(i17, (zzgm) f);
                                break;
                            } else {
                                b2 = zzhf.m23694b(i17, (String) f);
                                break;
                            }
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 9:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzjx.m23346a(i17, zzkt.m23193f(t, j2), m23455a(i14));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 10:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23684c(i17, (zzgm) zzkt.m23193f(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 11:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23669g(i17, zzkt.m23222a(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 12:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23656k(i17, zzkt.m23222a(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 13:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23658j(i17, 0);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 14:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23664h(i17, 0L);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 15:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23665h(i17, zzkt.m23222a(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 16:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23672f(i17, zzkt.m23210b(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 17:
                        if (m23446a((zzjk<T>) t, i14)) {
                            b2 = zzhf.m23683c(i17, (zzjg) zzkt.m23193f(t, j2), m23455a(i14));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 18:
                        b2 = zzjx.m23301i(i17, m23440a(t, j2), false);
                        break;
                    case 19:
                        b2 = zzjx.m23304h(i17, m23440a(t, j2), false);
                        break;
                    case 20:
                        b2 = zzjx.m23339a(i17, (List<Long>) m23440a(t, j2), false);
                        break;
                    case 21:
                        b2 = zzjx.m23325b(i17, (List<Long>) m23440a(t, j2), false);
                        break;
                    case 22:
                        b2 = zzjx.m23313e(i17, m23440a(t, j2), false);
                        break;
                    case 23:
                        b2 = zzjx.m23301i(i17, m23440a(t, j2), false);
                        break;
                    case 24:
                        b2 = zzjx.m23304h(i17, m23440a(t, j2), false);
                        break;
                    case 25:
                        b2 = zzjx.m23298j(i17, m23440a(t, j2), false);
                        break;
                    case 26:
                        b2 = zzjx.m23345a(i17, m23440a(t, j2));
                        break;
                    case 27:
                        b2 = zzjx.m23343a(i17, m23440a(t, j2), m23455a(i14));
                        break;
                    case 28:
                        b2 = zzjx.m23330b(i17, m23440a(t, j2));
                        break;
                    case 29:
                        b2 = zzjx.m23310f(i17, m23440a(t, j2), false);
                        break;
                    case 30:
                        b2 = zzjx.m23317d(i17, m23440a(t, j2), false);
                        break;
                    case 31:
                        b2 = zzjx.m23304h(i17, m23440a(t, j2), false);
                        break;
                    case 32:
                        b2 = zzjx.m23301i(i17, m23440a(t, j2), false);
                        break;
                    case 33:
                        b2 = zzjx.m23307g(i17, m23440a(t, j2), false);
                        break;
                    case 34:
                        b2 = zzjx.m23321c(i17, m23440a(t, j2), false);
                        break;
                    case 35:
                        i9 = zzjx.m23300i((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 36:
                        i9 = zzjx.m23303h((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 37:
                        i9 = zzjx.m23333a((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 38:
                        i9 = zzjx.m23324b((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 39:
                        i9 = zzjx.m23312e((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 40:
                        i9 = zzjx.m23300i((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 41:
                        i9 = zzjx.m23303h((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 42:
                        i9 = zzjx.m23297j((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 43:
                        i9 = zzjx.m23309f((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 44:
                        i9 = zzjx.m23316d((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 45:
                        i9 = zzjx.m23303h((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 46:
                        i9 = zzjx.m23300i((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 47:
                        i9 = zzjx.m23306g((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 48:
                        i9 = zzjx.m23320c((List) unsafe.getObject(t, j2));
                        if (i9 > 0) {
                            i10 = zzhf.m23677e(i17);
                            i8 = zzhf.m23670g(i9);
                            b2 = i10 + i8 + i9;
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 49:
                        b2 = zzjx.m23329b(i17, (List<zzjg>) m23440a(t, j2), m23455a(i14));
                        break;
                    case 50:
                        b2 = this.f20734s.mo23481a(i17, zzkt.m23193f(t, j2), m23433b(i14));
                        break;
                    case 51:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23700b(i17, 0.0d);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 52:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23699b(i17, 0.0f);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 53:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23680d(i17, m23419e(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 54:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23676e(i17, m23419e(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 55:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23673f(i17, m23422d(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 56:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23668g(i17, 0L);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 57:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23661i(i17, 0);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 58:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23693b(i17, true);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 59:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            Object f2 = zzkt.m23193f(t, j2);
                            if (f2 instanceof zzgm) {
                                b2 = zzhf.m23684c(i17, (zzgm) f2);
                                break;
                            } else {
                                b2 = zzhf.m23694b(i17, (String) f2);
                                break;
                            }
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 60:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzjx.m23346a(i17, zzkt.m23193f(t, j2), m23455a(i14));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 61:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23684c(i17, (zzgm) zzkt.m23193f(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 62:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23669g(i17, m23422d(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 63:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23656k(i17, m23422d(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 64:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23658j(i17, 0);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 65:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23664h(i17, 0L);
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 66:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23665h(i17, m23422d(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 67:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23672f(i17, m23419e(t, j2));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    case 68:
                        if (m23445a((zzjk<T>) t, i17, i14)) {
                            b2 = zzhf.m23683c(i17, (zzjg) zzkt.m23193f(t, j2), m23455a(i14));
                            break;
                        } else {
                            continue;
                            i14 += 3;
                            i11 = 267386880;
                        }
                    default:
                        i14 += 3;
                        i11 = 267386880;
                }
                i15 += b2;
                i14 += 3;
                i11 = 267386880;
            }
            return i15 + m23451a((zzkn) this.f20732q, (Object) t);
        }
        Unsafe unsafe2 = f20717b;
        int i19 = 0;
        int i20 = 0;
        int i21 = 1048575;
        int i22 = 0;
        while (i19 < this.f20718c.length) {
            int d2 = m23423d(i19);
            int[] iArr = this.f20718c;
            int i23 = iArr[i19];
            int i24 = (d2 & 267386880) >>> 20;
            if (i24 <= 17) {
                int i25 = iArr[i19 + 2];
                int i26 = i25 & i12;
                i = i13 << (i25 >>> 20);
                if (i26 != i21) {
                    i22 = unsafe2.getInt(t, i26);
                } else {
                    i26 = i21;
                }
                i21 = i26;
            } else {
                i = 0;
            }
            long j3 = d2 & i12;
            switch (i24) {
                case 0:
                    j = 0;
                    if ((i22 & i) != 0) {
                        i20 += zzhf.m23700b(i23, 0.0d);
                        continue;
                        i19 += 3;
                        i12 = 1048575;
                        i13 = 1;
                    }
                    break;
                case 1:
                    j = 0;
                    if ((i22 & i) != 0) {
                        i20 += zzhf.m23699b(i23, 0.0f);
                        break;
                    }
                    break;
                case 2:
                    j = 0;
                    if ((i & i22) != 0) {
                        i2 = zzhf.m23680d(i23, unsafe2.getLong(t, j3));
                        i20 += i2;
                        break;
                    }
                    break;
                case 3:
                    j = 0;
                    if ((i & i22) != 0) {
                        i2 = zzhf.m23676e(i23, unsafe2.getLong(t, j3));
                        i20 += i2;
                        break;
                    }
                    break;
                case 4:
                    j = 0;
                    if ((i & i22) != 0) {
                        i2 = zzhf.m23673f(i23, unsafe2.getInt(t, j3));
                        i20 += i2;
                        break;
                    }
                    break;
                case 5:
                    if ((i22 & i) != 0) {
                        j = 0;
                        i2 = zzhf.m23668g(i23, 0L);
                        i20 += i2;
                        break;
                    } else {
                        j = 0;
                        break;
                    }
                case 6:
                    if ((i22 & i) != 0) {
                        i20 += zzhf.m23661i(i23, 0);
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 7:
                    if ((i22 & i) != 0) {
                        i20 += zzhf.m23693b(i23, true);
                        j = 0;
                        i19 += 3;
                        i12 = 1048575;
                        i13 = 1;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 8:
                    if ((i22 & i) != 0) {
                        Object object = unsafe2.getObject(t, j3);
                        if (object instanceof zzgm) {
                            b = zzhf.m23684c(i23, (zzgm) object);
                        } else {
                            b = zzhf.m23694b(i23, (String) object);
                        }
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 9:
                    if ((i22 & i) != 0) {
                        b = zzjx.m23346a(i23, unsafe2.getObject(t, j3), m23455a(i19));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 10:
                    if ((i22 & i) != 0) {
                        b = zzhf.m23684c(i23, (zzgm) unsafe2.getObject(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 11:
                    if ((i22 & i) != 0) {
                        b = zzhf.m23669g(i23, unsafe2.getInt(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 12:
                    if ((i22 & i) != 0) {
                        b = zzhf.m23656k(i23, unsafe2.getInt(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 13:
                    if ((i22 & i) != 0) {
                        i3 = zzhf.m23658j(i23, 0);
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 14:
                    if ((i22 & i) != 0) {
                        b = zzhf.m23664h(i23, 0L);
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 15:
                    if ((i22 & i) != 0) {
                        b = zzhf.m23665h(i23, unsafe2.getInt(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 16:
                    if ((i22 & i) != 0) {
                        b = zzhf.m23672f(i23, unsafe2.getLong(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 17:
                    if ((i22 & i) != 0) {
                        b = zzhf.m23683c(i23, (zzjg) unsafe2.getObject(t, j3), m23455a(i19));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 18:
                    b = zzjx.m23301i(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += b;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 19:
                    i4 = zzjx.m23304h(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 20:
                    i4 = zzjx.m23339a(i23, (List<Long>) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 21:
                    i4 = zzjx.m23325b(i23, (List<Long>) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 22:
                    i4 = zzjx.m23313e(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 23:
                    i4 = zzjx.m23301i(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 24:
                    i4 = zzjx.m23304h(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 25:
                    i4 = zzjx.m23298j(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 26:
                    b = zzjx.m23345a(i23, (List) unsafe2.getObject(t, j3));
                    i20 += b;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 27:
                    b = zzjx.m23343a(i23, (List<?>) unsafe2.getObject(t, j3), m23455a(i19));
                    i20 += b;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 28:
                    b = zzjx.m23330b(i23, (List) unsafe2.getObject(t, j3));
                    i20 += b;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 29:
                    b = zzjx.m23310f(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += b;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 30:
                    i4 = zzjx.m23317d(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 31:
                    i4 = zzjx.m23304h(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 32:
                    i4 = zzjx.m23301i(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 33:
                    i4 = zzjx.m23307g(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 34:
                    i4 = zzjx.m23321c(i23, (List) unsafe2.getObject(t, j3), false);
                    i20 += i4;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 35:
                    i7 = zzjx.m23300i((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 36:
                    i7 = zzjx.m23303h((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 37:
                    i7 = zzjx.m23333a((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 38:
                    i7 = zzjx.m23324b((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 39:
                    i7 = zzjx.m23312e((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 40:
                    i7 = zzjx.m23300i((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 41:
                    i7 = zzjx.m23303h((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 42:
                    i7 = zzjx.m23297j((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 43:
                    i7 = zzjx.m23309f((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 44:
                    i7 = zzjx.m23316d((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 45:
                    i7 = zzjx.m23303h((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 46:
                    i7 = zzjx.m23300i((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 47:
                    i7 = zzjx.m23306g((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 48:
                    i7 = zzjx.m23320c((List) unsafe2.getObject(t, j3));
                    if (i7 > 0) {
                        i6 = zzhf.m23677e(i23);
                        i5 = zzhf.m23670g(i7);
                        i3 = i6 + i5 + i7;
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 49:
                    b = zzjx.m23329b(i23, (List) unsafe2.getObject(t, j3), m23455a(i19));
                    i20 += b;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 50:
                    b = this.f20734s.mo23481a(i23, unsafe2.getObject(t, j3), m23433b(i19));
                    i20 += b;
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 51:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23700b(i23, 0.0d);
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 52:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        i3 = zzhf.m23699b(i23, 0.0f);
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 53:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23680d(i23, m23419e(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 54:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23676e(i23, m23419e(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 55:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23673f(i23, m23422d(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 56:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23668g(i23, 0L);
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 57:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        i3 = zzhf.m23661i(i23, 0);
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 58:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        i3 = zzhf.m23693b(i23, true);
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 59:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        Object object2 = unsafe2.getObject(t, j3);
                        if (object2 instanceof zzgm) {
                            b = zzhf.m23684c(i23, (zzgm) object2);
                        } else {
                            b = zzhf.m23694b(i23, (String) object2);
                        }
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 60:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzjx.m23346a(i23, unsafe2.getObject(t, j3), m23455a(i19));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 61:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23684c(i23, (zzgm) unsafe2.getObject(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 62:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23669g(i23, m23422d(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 63:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23656k(i23, m23422d(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 64:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        i3 = zzhf.m23658j(i23, 0);
                        i20 += i3;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 65:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23664h(i23, 0L);
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 66:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23665h(i23, m23422d(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 67:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23672f(i23, m23419e(t, j3));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                case 68:
                    if (m23445a((zzjk<T>) t, i23, i19)) {
                        b = zzhf.m23683c(i23, (zzjg) unsafe2.getObject(t, j3), m23455a(i19));
                        i20 += b;
                    }
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
                default:
                    j = 0;
                    i19 += 3;
                    i12 = 1048575;
                    i13 = 1;
            }
            i19 += 3;
            i12 = 1048575;
            i13 = 1;
        }
        int a = i20 + m23451a((zzkn) this.f20732q, (Object) t);
        if (!this.f20723h) {
            return a;
        }
        zzho<?> a2 = this.f20733r.mo23612a(t);
        int i27 = 0;
        for (int i28 = 0; i28 < a2.f20570b.m23280c(); i28++) {
            Map.Entry<?, Object> b3 = a2.f20570b.m23282b(i28);
            i27 += zzho.m23604a((zzhq) b3.getKey(), b3.getValue());
        }
        for (Map.Entry<?, Object> entry : a2.f20570b.m23277d()) {
            i27 += zzho.m23604a((zzhq) entry.getKey(), entry.getValue());
        }
        return a + i27;
    }

    /* renamed from: g */
    public final int m23416g(int i) {
        if (i < this.f20720e || i > this.f20721f) {
            return -1;
        }
        return m23432b(i, 0);
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: b */
    public final void mo23393b(T t, T t2) {
        if (t2 != null) {
            for (int i = 0; i < this.f20718c.length; i += 3) {
                int d = m23423d(i);
                long j = 1048575 & d;
                int i2 = this.f20718c[i];
                switch ((d & 267386880) >>> 20) {
                    case 0:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23220a(t, j, zzkt.m23196e(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23219a((Object) t, j, zzkt.m23200d(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23217a((Object) t, j, zzkt.m23210b(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23217a((Object) t, j, zzkt.m23210b(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 4:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23218a((Object) t, j, zzkt.m23222a(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23217a((Object) t, j, zzkt.m23210b(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23218a((Object) t, j, zzkt.m23222a(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23215a(t, j, zzkt.m23205c(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 8:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23216a(t, j, zzkt.m23193f(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        m23439a(t, t2, i);
                        break;
                    case 10:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23216a(t, j, zzkt.m23193f(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23218a((Object) t, j, zzkt.m23222a(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23218a((Object) t, j, zzkt.m23222a(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23218a((Object) t, j, zzkt.m23222a(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23217a((Object) t, j, zzkt.m23210b(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23218a((Object) t, j, zzkt.m23222a(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        if (m23446a((zzjk<T>) t2, i)) {
                            zzkt.m23217a((Object) t, j, zzkt.m23210b(t2, j));
                            m23431b((zzjk<T>) t, i);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        m23439a(t, t2, i);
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
                        this.f20731p.mo23504a(t, t2, j);
                        break;
                    case 50:
                        zzjx.m23337a(this.f20734s, t, t2, j);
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
                        if (m23445a((zzjk<T>) t2, i2, i)) {
                            zzkt.m23216a(t, j, zzkt.m23193f(t2, j));
                            m23430b((zzjk<T>) t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 60:
                        m23427b(t, t2, i);
                        break;
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                        if (m23445a((zzjk<T>) t2, i2, i)) {
                            zzkt.m23216a(t, j, zzkt.m23193f(t2, j));
                            m23430b((zzjk<T>) t, i2, i);
                            break;
                        } else {
                            break;
                        }
                    case 68:
                        m23427b(t, t2, i);
                        break;
                }
            }
            zzjx.m23336a(this.f20732q, t, t2);
            if (this.f20723h) {
                zzjx.m23338a(this.f20733r, t, t2);
                return;
            }
            return;
        }
        throw new NullPointerException();
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: c */
    public final void mo23392c(T t) {
        int i;
        int i2 = this.f20728m;
        while (true) {
            i = this.f20729n;
            if (i2 >= i) {
                break;
            }
            long d = m23423d(this.f20727l[i2]) & 1048575;
            Object f = zzkt.m23193f(t, d);
            if (f != null) {
                zzkt.m23216a(t, d, this.f20734s.mo23478b(f));
            }
            i2++;
        }
        int length = this.f20727l.length;
        while (i < length) {
            this.f20731p.mo23503b(t, this.f20727l[i]);
            i++;
        }
        this.f20732q.mo23244d(t);
        if (this.f20723h) {
            this.f20733r.mo23609c(t);
        }
    }

    /* renamed from: e */
    public final int m23421e(int i) {
        return this.f20718c[i + 2];
    }

    /* renamed from: e */
    public static <T> long m23419e(T t, long j) {
        return ((Long) zzkt.m23193f(t, j)).longValue();
    }

    /* renamed from: c */
    public static <T> float m23425c(T t, long j) {
        return ((Float) zzkt.m23193f(t, j)).floatValue();
    }

    /* renamed from: c */
    public final boolean m23424c(T t, T t2, int i) {
        return m23446a((zzjk<T>) t, i) == m23446a((zzjk<T>) t2, i);
    }

    /* renamed from: b */
    public final void m23427b(T t, T t2, int i) {
        int d = m23423d(i);
        int i2 = this.f20718c[i];
        long j = d & 1048575;
        if (m23445a((zzjk<T>) t2, i2, i)) {
            Object f = zzkt.m23193f(t, j);
            Object f2 = zzkt.m23193f(t2, j);
            if (f != null && f2 != null) {
                zzkt.m23216a(t, j, zzhx.m23542a(f, f2));
                m23430b((zzjk<T>) t, i2, i);
            } else if (f2 != null) {
                zzkt.m23216a(t, j, f2);
                m23430b((zzjk<T>) t, i2, i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x049f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m23428b(T r18, com.google.android.gms.internal.measurement.zzlk r19) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.m23428b(java.lang.Object, com.google.android.gms.internal.measurement.zzlk):void");
    }

    /* renamed from: a */
    public static Field m23447a(Class<?> cls, String str) {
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
        if (com.google.android.gms.internal.measurement.zzjx.m23334a(com.google.android.gms.internal.measurement.zzkt.m23193f(r10, r6), com.google.android.gms.internal.measurement.zzkt.m23193f(r11, r6)) != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006a, code lost:
        if (com.google.android.gms.internal.measurement.zzjx.m23334a(com.google.android.gms.internal.measurement.zzkt.m23193f(r10, r6), com.google.android.gms.internal.measurement.zzkt.m23193f(r11, r6)) != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007e, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23210b(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23210b(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0090, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23222a(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23222a(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a4, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23210b(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23210b(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b6, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23222a(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23222a(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23222a(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23222a(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23222a(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23222a(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f0, code lost:
        if (com.google.android.gms.internal.measurement.zzjx.m23334a(com.google.android.gms.internal.measurement.zzkt.m23193f(r10, r6), com.google.android.gms.internal.measurement.zzkt.m23193f(r11, r6)) != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0106, code lost:
        if (com.google.android.gms.internal.measurement.zzjx.m23334a(com.google.android.gms.internal.measurement.zzkt.m23193f(r10, r6), com.google.android.gms.internal.measurement.zzkt.m23193f(r11, r6)) != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011c, code lost:
        if (com.google.android.gms.internal.measurement.zzjx.m23334a(com.google.android.gms.internal.measurement.zzkt.m23193f(r10, r6), com.google.android.gms.internal.measurement.zzkt.m23193f(r11, r6)) != false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23205c(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23205c(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0140, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23222a(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23222a(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0154, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23210b(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23210b(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0165, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23222a(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23222a(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0178, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23210b(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23210b(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x018b, code lost:
        if (com.google.android.gms.internal.measurement.zzkt.m23210b(r10, r6) == com.google.android.gms.internal.measurement.zzkt.m23210b(r11, r6)) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a4, code lost:
        if (java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.zzkt.m23200d(r10, r6)) == java.lang.Float.floatToIntBits(com.google.android.gms.internal.measurement.zzkt.m23200d(r11, r6))) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bf, code lost:
        if (java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.zzkt.m23196e(r10, r6)) == java.lang.Double.doubleToLongBits(com.google.android.gms.internal.measurement.zzkt.m23196e(r11, r6))) goto L86;
     */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean mo23397a(T r10, T r11) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.mo23397a(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: a */
    public final int mo23400a(T t) {
        int i;
        int i2;
        int length = this.f20718c.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int d = m23423d(i4);
            int i5 = this.f20718c[i4];
            long j = 1048575 & d;
            int i6 = 37;
            switch ((d & 267386880) >>> 20) {
                case 0:
                    i2 = i3 * 53;
                    i = zzhx.m23545a(Double.doubleToLongBits(zzkt.m23196e(t, j)));
                    i3 = i2 + i;
                    break;
                case 1:
                    i2 = i3 * 53;
                    i = Float.floatToIntBits(zzkt.m23200d(t, j));
                    i3 = i2 + i;
                    break;
                case 2:
                    i2 = i3 * 53;
                    i = zzhx.m23545a(zzkt.m23210b(t, j));
                    i3 = i2 + i;
                    break;
                case 3:
                    i2 = i3 * 53;
                    i = zzhx.m23545a(zzkt.m23210b(t, j));
                    i3 = i2 + i;
                    break;
                case 4:
                    i2 = i3 * 53;
                    i = zzkt.m23222a(t, j);
                    i3 = i2 + i;
                    break;
                case 5:
                    i2 = i3 * 53;
                    i = zzhx.m23545a(zzkt.m23210b(t, j));
                    i3 = i2 + i;
                    break;
                case 6:
                    i2 = i3 * 53;
                    i = zzkt.m23222a(t, j);
                    i3 = i2 + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    i = zzhx.m23540a(zzkt.m23205c(t, j));
                    i3 = i2 + i;
                    break;
                case 8:
                    i2 = i3 * 53;
                    i = ((String) zzkt.m23193f(t, j)).hashCode();
                    i3 = i2 + i;
                    break;
                case 9:
                    Object f = zzkt.m23193f(t, j);
                    if (f != null) {
                        i6 = f.hashCode();
                    }
                    i3 = (i3 * 53) + i6;
                    break;
                case 10:
                    i2 = i3 * 53;
                    i = zzkt.m23193f(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 11:
                    i2 = i3 * 53;
                    i = zzkt.m23222a(t, j);
                    i3 = i2 + i;
                    break;
                case 12:
                    i2 = i3 * 53;
                    i = zzkt.m23222a(t, j);
                    i3 = i2 + i;
                    break;
                case 13:
                    i2 = i3 * 53;
                    i = zzkt.m23222a(t, j);
                    i3 = i2 + i;
                    break;
                case 14:
                    i2 = i3 * 53;
                    i = zzhx.m23545a(zzkt.m23210b(t, j));
                    i3 = i2 + i;
                    break;
                case 15:
                    i2 = i3 * 53;
                    i = zzkt.m23222a(t, j);
                    i3 = i2 + i;
                    break;
                case 16:
                    i2 = i3 * 53;
                    i = zzhx.m23545a(zzkt.m23210b(t, j));
                    i3 = i2 + i;
                    break;
                case 17:
                    Object f2 = zzkt.m23193f(t, j);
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
                    i = zzkt.m23193f(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 50:
                    i2 = i3 * 53;
                    i = zzkt.m23193f(t, j).hashCode();
                    i3 = i2 + i;
                    break;
                case 51:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhx.m23545a(Double.doubleToLongBits(m23429b(t, j)));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = Float.floatToIntBits(m23425c(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhx.m23545a(m23419e(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhx.m23545a(m23419e(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = m23422d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhx.m23545a(m23419e(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = m23422d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhx.m23540a(m23417f(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = ((String) zzkt.m23193f(t, j)).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzkt.m23193f(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzkt.m23193f(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = m23422d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = m23422d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = m23422d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhx.m23545a(m23419e(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = m23422d(t, j);
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzhx.m23545a(m23419e(t, j));
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (m23445a((zzjk<T>) t, i5, i4)) {
                        i2 = i3 * 53;
                        i = zzkt.m23193f(t, j).hashCode();
                        i3 = i2 + i;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int hashCode = (i3 * 53) + this.f20732q.mo23250b(t).hashCode();
        return this.f20723h ? (hashCode * 53) + this.f20733r.mo23612a(t).hashCode() : hashCode;
    }

    /* renamed from: a */
    public final void m23439a(T t, T t2, int i) {
        long d = m23423d(i) & 1048575;
        if (m23446a((zzjk<T>) t2, i)) {
            Object f = zzkt.m23193f(t, d);
            Object f2 = zzkt.m23193f(t2, d);
            if (f != null && f2 != null) {
                zzkt.m23216a(t, d, zzhx.m23542a(f, f2));
                m23431b((zzjk<T>) t, i);
            } else if (f2 != null) {
                zzkt.m23216a(t, d, f2);
                m23431b((zzjk<T>) t, i);
            }
        }
    }

    /* renamed from: a */
    public static <UT, UB> int m23451a(zzkn<UT, UB> zzknVar, T t) {
        return zzknVar.mo23242f(zzknVar.mo23250b(t));
    }

    /* renamed from: a */
    public static List<?> m23440a(Object obj, long j) {
        return (List) zzkt.m23193f(obj, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0a2b  */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo23398a(T r14, com.google.android.gms.internal.measurement.zzlk r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2918
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.mo23398a(java.lang.Object, com.google.android.gms.internal.measurement.zzlk):void");
    }

    /* renamed from: b */
    public final Object m23433b(int i) {
        return this.f20719d[(i / 3) << 1];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.google.android.gms.internal.measurement.zzjv] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.google.android.gms.internal.measurement.zzjv] */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: b */
    public final boolean mo23394b(T t) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            boolean z = true;
            if (i5 >= this.f20728m) {
                return !this.f20723h || this.f20733r.mo23612a(t).m23591f();
            }
            int i6 = this.f20727l[i5];
            int i7 = this.f20718c[i6];
            int d = m23423d(i6);
            int i8 = this.f20718c[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                i = i9 != 1048575 ? f20717b.getInt(t, i9) : i4;
                i2 = i9;
            } else {
                i2 = i3;
                i = i4;
            }
            if (((268435456 & d) != 0) && !m23444a((zzjk<T>) t, i6, i2, i, i10)) {
                return false;
            }
            int i11 = (267386880 & d) >>> 20;
            if (i11 != 9 && i11 != 17) {
                if (i11 != 27) {
                    if (i11 == 60 || i11 == 68) {
                        if (m23445a((zzjk<T>) t, i7, i6) && !m23443a(t, d, m23455a(i6))) {
                            return false;
                        }
                    } else if (i11 != 49) {
                        if (i11 != 50) {
                            continue;
                        } else {
                            Map<?, ?> d2 = this.f20734s.mo23476d(zzkt.m23193f(t, d & 1048575));
                            if (!d2.isEmpty()) {
                                if (this.f20734s.mo23475e(m23433b(i6)).f20709c.m23139b() == zzlh.MESSAGE) {
                                    zzjv<T> zzjvVar = 0;
                                    Iterator<?> it = d2.values().iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        Object next = it.next();
                                        if (zzjvVar == null) {
                                            zzjvVar = zzjr.m23409a().m23408a((Class) next.getClass());
                                        }
                                        boolean b = zzjvVar.mo23394b(next);
                                        zzjvVar = zzjvVar;
                                        if (!b) {
                                            z = false;
                                            break;
                                        }
                                    }
                                }
                            }
                            if (!z) {
                                return false;
                            }
                        }
                    }
                }
                List list = (List) zzkt.m23193f(t, d & 1048575);
                if (!list.isEmpty()) {
                    ?? a = m23455a(i6);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= list.size()) {
                            break;
                        } else if (!a.mo23394b(list.get(i12))) {
                            z = false;
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
                if (!z) {
                    return false;
                }
            } else if (m23444a((zzjk<T>) t, i6, i2, i, i10) && !m23443a(t, d, m23455a(i6))) {
                return false;
            }
            i5++;
            i3 = i2;
            i4 = i;
        }
    }

    /* renamed from: b */
    public static <T> double m23429b(T t, long j) {
        return ((Double) zzkt.m23193f(t, j)).doubleValue();
    }

    /* renamed from: b */
    public final void m23431b(T t, int i) {
        int e = m23421e(i);
        long j = 1048575 & e;
        if (j != 1048575) {
            zzkt.m23218a((Object) t, j, (1 << (e >>> 20)) | zzkt.m23222a(t, j));
        }
    }

    /* renamed from: b */
    public final void m23430b(T t, int i, int i2) {
        zzkt.m23218a((Object) t, m23421e(i2) & 1048575, i);
    }

    /* renamed from: b */
    public final int m23432b(int i, int i2) {
        int length = (this.f20718c.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.f20718c[i4];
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

    /* renamed from: d */
    public final int m23423d(int i) {
        return this.f20718c[i + 1];
    }

    /* renamed from: d */
    public static <T> int m23422d(T t, long j) {
        return ((Integer) zzkt.m23193f(t, j)).intValue();
    }

    /* renamed from: a */
    public final <K, V> void m23449a(zzlk zzlkVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzlkVar.mo23127a(i, this.f20734s.mo23475e(m23433b(i2)), this.f20734s.mo23476d(obj));
        }
    }

    /* renamed from: a */
    public static <UT, UB> void m23450a(zzkn<UT, UB> zzknVar, T t, zzlk zzlkVar) throws IOException {
        zzknVar.mo23252a((zzkn<UT, UB>) zzknVar.mo23250b(t), zzlkVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: a */
    public final void mo23399a(T t, zzjw zzjwVar, zzhi zzhiVar) throws IOException {
        if (zzhiVar != null) {
            zzkn zzknVar = this.f20732q;
            zzhk<?> zzhkVar = this.f20733r;
            zzho<?> zzhoVar = null;
            Object obj = null;
            while (true) {
                try {
                    int b = zzjwVar.mo23385b();
                    int g = m23416g(b);
                    if (g >= 0) {
                        int d = m23423d(g);
                        switch ((267386880 & d) >>> 20) {
                            case 0:
                                zzkt.m23220a(t, d & 1048575, zzjwVar.mo23362n());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 1:
                                zzkt.m23219a((Object) t, d & 1048575, zzjwVar.mo23360o());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 2:
                                zzkt.m23217a((Object) t, d & 1048575, zzjwVar.mo23368k());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 3:
                                zzkt.m23217a((Object) t, d & 1048575, zzjwVar.mo23370j());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 4:
                                zzkt.m23218a((Object) t, d & 1048575, zzjwVar.mo23358p());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 5:
                                zzkt.m23217a((Object) t, d & 1048575, zzjwVar.mo23356q());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 6:
                                zzkt.m23218a((Object) t, d & 1048575, zzjwVar.mo23354r());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 7:
                                zzkt.m23215a(t, d & 1048575, zzjwVar.mo23353s());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 8:
                                m23442a(t, d, zzjwVar);
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 9:
                                if (m23446a((zzjk<T>) t, g)) {
                                    long j = d & 1048575;
                                    zzkt.m23216a(t, j, zzhx.m23542a(zzkt.m23193f(t, j), zzjwVar.mo23389a(m23455a(g), zzhiVar)));
                                    break;
                                } else {
                                    zzkt.m23216a(t, d & 1048575, zzjwVar.mo23389a(m23455a(g), zzhiVar));
                                    m23431b((zzjk<T>) t, g);
                                    break;
                                }
                            case 10:
                                zzkt.m23216a(t, d & 1048575, zzjwVar.mo23351u());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 11:
                                zzkt.m23218a((Object) t, d & 1048575, zzjwVar.mo23350v());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 12:
                                int g2 = zzjwVar.mo23376g();
                                zzic c = m23426c(g);
                                if (c != null && !c.mo23528a(g2)) {
                                    obj = zzjx.m23347a(b, g2, obj, zzknVar);
                                    break;
                                }
                                zzkt.m23218a((Object) t, d & 1048575, g2);
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 13:
                                zzkt.m23218a((Object) t, d & 1048575, zzjwVar.mo23374h());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 14:
                                zzkt.m23217a((Object) t, d & 1048575, zzjwVar.mo23352t());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 15:
                                zzkt.m23218a((Object) t, d & 1048575, zzjwVar.mo23349w());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 16:
                                zzkt.m23217a((Object) t, d & 1048575, zzjwVar.mo23372i());
                                m23431b((zzjk<T>) t, g);
                                break;
                            case 17:
                                if (m23446a((zzjk<T>) t, g)) {
                                    long j2 = d & 1048575;
                                    zzkt.m23216a(t, j2, zzhx.m23542a(zzkt.m23193f(t, j2), zzjwVar.mo23384b(m23455a(g), zzhiVar)));
                                    break;
                                } else {
                                    zzkt.m23216a(t, d & 1048575, zzjwVar.mo23384b(m23455a(g), zzhiVar));
                                    m23431b((zzjk<T>) t, g);
                                    break;
                                }
                            case 18:
                                zzjwVar.mo23365l(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 19:
                                zzjwVar.mo23375g(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 20:
                                zzjwVar.mo23371i(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 21:
                                zzjwVar.mo23377f(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 22:
                                zzjwVar.mo23373h(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 23:
                                zzjwVar.mo23381c(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 24:
                                zzjwVar.mo23383b(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 25:
                                zzjwVar.mo23388a(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 26:
                                if (m23418f(d)) {
                                    zzjwVar.mo23380d(this.f20731p.mo23506a(t, d & 1048575));
                                    break;
                                } else {
                                    zzjwVar.mo23379e(this.f20731p.mo23506a(t, d & 1048575));
                                    break;
                                }
                            case 27:
                                zzjwVar.mo23387a(this.f20731p.mo23506a(t, d & 1048575), m23455a(g), zzhiVar);
                                break;
                            case 28:
                                zzjwVar.mo23359o(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 29:
                                zzjwVar.mo23361n(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 30:
                                List<Integer> a = this.f20731p.mo23506a(t, d & 1048575);
                                zzjwVar.mo23355q(a);
                                obj = zzjx.m23344a(b, a, m23426c(g), obj, zzknVar);
                                break;
                            case 31:
                                zzjwVar.mo23357p(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 32:
                                zzjwVar.mo23367k(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 33:
                                zzjwVar.mo23369j(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 34:
                                zzjwVar.mo23363m(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 35:
                                zzjwVar.mo23365l(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 36:
                                zzjwVar.mo23375g(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 37:
                                zzjwVar.mo23371i(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 38:
                                zzjwVar.mo23377f(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 39:
                                zzjwVar.mo23373h(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 40:
                                zzjwVar.mo23381c(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 41:
                                zzjwVar.mo23383b(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 42:
                                zzjwVar.mo23388a(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 43:
                                zzjwVar.mo23361n(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 44:
                                List<Integer> a2 = this.f20731p.mo23506a(t, d & 1048575);
                                zzjwVar.mo23355q(a2);
                                obj = zzjx.m23344a(b, a2, m23426c(g), obj, zzknVar);
                                break;
                            case 45:
                                zzjwVar.mo23357p(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 46:
                                zzjwVar.mo23367k(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 47:
                                zzjwVar.mo23369j(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 48:
                                zzjwVar.mo23363m(this.f20731p.mo23506a(t, d & 1048575));
                                break;
                            case 49:
                                zzjwVar.mo23382b(this.f20731p.mo23506a(t, d & 1048575), m23455a(g), zzhiVar);
                                break;
                            case 50:
                                Object b2 = m23433b(g);
                                long d2 = m23423d(g) & 1048575;
                                Object f = zzkt.m23193f(t, d2);
                                if (f == null) {
                                    f = this.f20734s.mo23474f(b2);
                                    zzkt.m23216a(t, d2, f);
                                } else if (this.f20734s.mo23477c(f)) {
                                    Object f2 = this.f20734s.mo23474f(b2);
                                    this.f20734s.mo23479a(f2, f);
                                    zzkt.m23216a(t, d2, f2);
                                    f = f2;
                                }
                                zzjwVar.mo23386a(this.f20734s.mo23480a(f), this.f20734s.mo23475e(b2), zzhiVar);
                                break;
                            case 51:
                                zzkt.m23216a(t, d & 1048575, Double.valueOf(zzjwVar.mo23362n()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 52:
                                zzkt.m23216a(t, d & 1048575, Float.valueOf(zzjwVar.mo23360o()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 53:
                                zzkt.m23216a(t, d & 1048575, Long.valueOf(zzjwVar.mo23368k()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 54:
                                zzkt.m23216a(t, d & 1048575, Long.valueOf(zzjwVar.mo23370j()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 55:
                                zzkt.m23216a(t, d & 1048575, Integer.valueOf(zzjwVar.mo23358p()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 56:
                                zzkt.m23216a(t, d & 1048575, Long.valueOf(zzjwVar.mo23356q()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 57:
                                zzkt.m23216a(t, d & 1048575, Integer.valueOf(zzjwVar.mo23354r()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 58:
                                zzkt.m23216a(t, d & 1048575, Boolean.valueOf(zzjwVar.mo23353s()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 59:
                                m23442a(t, d, zzjwVar);
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 60:
                                if (m23445a((zzjk<T>) t, b, g)) {
                                    long j3 = d & 1048575;
                                    zzkt.m23216a(t, j3, zzhx.m23542a(zzkt.m23193f(t, j3), zzjwVar.mo23389a(m23455a(g), zzhiVar)));
                                } else {
                                    zzkt.m23216a(t, d & 1048575, zzjwVar.mo23389a(m23455a(g), zzhiVar));
                                    m23431b((zzjk<T>) t, g);
                                }
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 61:
                                zzkt.m23216a(t, d & 1048575, zzjwVar.mo23351u());
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 62:
                                zzkt.m23216a(t, d & 1048575, Integer.valueOf(zzjwVar.mo23350v()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 63:
                                int g3 = zzjwVar.mo23376g();
                                zzic c2 = m23426c(g);
                                if (c2 != null && !c2.mo23528a(g3)) {
                                    obj = zzjx.m23347a(b, g3, obj, zzknVar);
                                    break;
                                }
                                zzkt.m23216a(t, d & 1048575, Integer.valueOf(g3));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 64:
                                zzkt.m23216a(t, d & 1048575, Integer.valueOf(zzjwVar.mo23374h()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 65:
                                zzkt.m23216a(t, d & 1048575, Long.valueOf(zzjwVar.mo23352t()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 66:
                                zzkt.m23216a(t, d & 1048575, Integer.valueOf(zzjwVar.mo23349w()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 67:
                                zzkt.m23216a(t, d & 1048575, Long.valueOf(zzjwVar.mo23372i()));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            case 68:
                                zzkt.m23216a(t, d & 1048575, zzjwVar.mo23384b(m23455a(g), zzhiVar));
                                m23430b((zzjk<T>) t, b, g);
                                break;
                            default:
                                if (obj == null) {
                                    try {
                                        obj = zzknVar.mo23260a();
                                    } catch (zzif unused) {
                                        zzknVar.mo23259a(zzjwVar);
                                        if (obj == null) {
                                            obj = zzknVar.mo23246c(t);
                                        }
                                        if (zzknVar.m23261a((zzkn) obj, zzjwVar)) {
                                            break;
                                        } else {
                                            for (int i = this.f20728m; i < this.f20729n; i++) {
                                                obj = m23441a((Object) t, this.f20727l[i], (int) obj, (zzkn<UT, int>) zzknVar);
                                            }
                                            if (obj != null) {
                                                zzknVar.mo23247b((Object) t, (T) obj);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                                if (zzknVar.m23261a((zzkn) obj, zzjwVar)) {
                                    break;
                                } else {
                                    for (int i2 = this.f20728m; i2 < this.f20729n; i2++) {
                                        obj = m23441a((Object) t, this.f20727l[i2], (int) obj, (zzkn<UT, int>) zzknVar);
                                    }
                                    if (obj != null) {
                                        zzknVar.mo23247b((Object) t, (T) obj);
                                        return;
                                    }
                                    return;
                                }
                        }
                    } else if (b == Integer.MAX_VALUE) {
                        for (int i3 = this.f20728m; i3 < this.f20729n; i3++) {
                            obj = m23441a((Object) t, this.f20727l[i3], (int) obj, (zzkn<UT, int>) zzknVar);
                        }
                        if (obj != null) {
                            zzknVar.mo23247b((Object) t, (T) obj);
                            return;
                        }
                        return;
                    } else {
                        Object a3 = !this.f20723h ? null : zzhkVar.mo23617a(zzhiVar, this.f20722g, b);
                        if (a3 != null) {
                            if (zzhoVar == null) {
                                zzhoVar = zzhkVar.mo23610b(t);
                            }
                            zzho<?> zzhoVar2 = zzhoVar;
                            obj = zzhkVar.mo23614a(zzjwVar, a3, zzhiVar, zzhoVar2, obj, zzknVar);
                            zzhoVar = zzhoVar2;
                        } else {
                            zzknVar.mo23259a(zzjwVar);
                            if (obj == null) {
                                obj = zzknVar.mo23246c(t);
                            }
                            if (!zzknVar.m23261a((zzkn) obj, zzjwVar)) {
                                for (int i4 = this.f20728m; i4 < this.f20729n; i4++) {
                                    obj = m23441a((Object) t, this.f20727l[i4], (int) obj, (zzkn<UT, int>) zzknVar);
                                }
                                if (obj != null) {
                                    zzknVar.mo23247b((Object) t, (T) obj);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                } catch (Throwable th) {
                    for (int i5 = this.f20728m; i5 < this.f20729n; i5++) {
                        obj = m23441a((Object) t, this.f20727l[i5], (int) obj, (zzkn<UT, int>) zzknVar);
                    }
                    if (obj != null) {
                        zzknVar.mo23247b((Object) t, (T) obj);
                    }
                    throw th;
                }
            }
        } else {
            throw new NullPointerException();
        }
    }

    /* renamed from: a */
    public static int m23434a(byte[] bArr, int i, int i2, zzle zzleVar, Class<?> cls, zzgl zzglVar) throws IOException {
        switch (zzjj.f20715a[zzleVar.ordinal()]) {
            case 1:
                int b = zzgi.m23797b(bArr, i, zzglVar);
                zzglVar.f20513c = Boolean.valueOf(zzglVar.f20512b != 0);
                return b;
            case 2:
                return zzgi.m23792e(bArr, i, zzglVar);
            case 3:
                zzglVar.f20513c = Double.valueOf(zzgi.m23796c(bArr, i));
                return i + 8;
            case 4:
            case 5:
                zzglVar.f20513c = Integer.valueOf(zzgi.m23801a(bArr, i));
                return i + 4;
            case 6:
            case 7:
                zzglVar.f20513c = Long.valueOf(zzgi.m23798b(bArr, i));
                return i + 8;
            case 8:
                zzglVar.f20513c = Float.valueOf(zzgi.m23794d(bArr, i));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int a = zzgi.m23800a(bArr, i, zzglVar);
                zzglVar.f20513c = Integer.valueOf(zzglVar.f20511a);
                return a;
            case 12:
            case 13:
                int b2 = zzgi.m23797b(bArr, i, zzglVar);
                zzglVar.f20513c = Long.valueOf(zzglVar.f20512b);
                return b2;
            case 14:
                return zzgi.m23802a(zzjr.m23409a().m23408a((Class) cls), bArr, i, i2, zzglVar);
            case 15:
                int a2 = zzgi.m23800a(bArr, i, zzglVar);
                zzglVar.f20513c = Integer.valueOf(zzgy.m23761e(zzglVar.f20511a));
                return a2;
            case 16:
                int b3 = zzgi.m23797b(bArr, i, zzglVar);
                zzglVar.f20513c = Long.valueOf(zzgy.m23763a(zzglVar.f20512b));
                return b3;
            case 17:
                return zzgi.m23793d(bArr, i, zzglVar);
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m23437a(T r17, byte[] r18, int r19, int r20, int r21, int r22, int r23, int r24, long r25, int r27, long r28, com.google.android.gms.internal.measurement.zzgl r30) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1128
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.m23437a(java.lang.Object, byte[], int, int, int, int, int, int, long, int, long, com.google.android.gms.internal.measurement.zzgl):int");
    }

    /* renamed from: a */
    public final <K, V> int m23436a(T t, byte[] bArr, int i, int i2, int i3, long j, zzgl zzglVar) throws IOException {
        Unsafe unsafe = f20717b;
        Object b = m23433b(i3);
        Object object = unsafe.getObject(t, j);
        if (this.f20734s.mo23477c(object)) {
            Object f = this.f20734s.mo23474f(b);
            this.f20734s.mo23479a(f, object);
            unsafe.putObject(t, j, f);
            object = f;
        }
        zzix<?, ?> e = this.f20734s.mo23475e(b);
        Map<?, ?> a = this.f20734s.mo23480a(object);
        int a2 = zzgi.m23800a(bArr, i, zzglVar);
        int i4 = zzglVar.f20511a;
        if (i4 < 0 || i4 > i2 - a2) {
            throw zzig.m23525b();
        }
        int i5 = i4 + a2;
        Object obj = (K) e.f20708b;
        Object obj2 = (V) e.f20710d;
        while (a2 < i5) {
            int i6 = a2 + 1;
            int i7 = bArr[a2];
            if (i7 < 0) {
                i6 = zzgi.m23805a(i7, bArr, i6, zzglVar);
                i7 = zzglVar.f20511a;
            }
            int i8 = i6;
            int i9 = i7 >>> 3;
            int i10 = i7 & 7;
            if (i9 != 1) {
                if (i9 == 2 && i10 == e.f20709c.m23138l()) {
                    a2 = m23434a(bArr, i8, i2, e.f20709c, e.f20710d.getClass(), zzglVar);
                    obj2 = (V) zzglVar.f20513c;
                }
                a2 = zzgi.m23808a(i7, bArr, i8, i2, zzglVar);
            } else if (i10 == e.f20707a.m23138l()) {
                a2 = m23434a(bArr, i8, i2, e.f20707a, (Class<?>) null, zzglVar);
                obj = (K) zzglVar.f20513c;
            } else {
                a2 = zzgi.m23808a(i7, bArr, i8, i2, zzglVar);
            }
        }
        if (a2 == i5) {
            a.put(obj, obj2);
            return i5;
        }
        throw zzig.m23519h();
    }

    /* renamed from: a */
    public final int m23438a(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzgl zzglVar) throws IOException {
        int i9;
        Unsafe unsafe = f20717b;
        long j2 = this.f20718c[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Double.valueOf(zzgi.m23796c(bArr, i)));
                    i9 = i + 8;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 52:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Float.valueOf(zzgi.m23794d(bArr, i)));
                    i9 = i + 4;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 53:
            case 54:
                if (i5 == 0) {
                    i9 = zzgi.m23797b(bArr, i, zzglVar);
                    unsafe.putObject(t, j, Long.valueOf(zzglVar.f20512b));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 55:
            case 62:
                if (i5 == 0) {
                    i9 = zzgi.m23800a(bArr, i, zzglVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzglVar.f20511a));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 56:
            case 65:
                if (i5 == 1) {
                    unsafe.putObject(t, j, Long.valueOf(zzgi.m23798b(bArr, i)));
                    i9 = i + 8;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 57:
            case 64:
                if (i5 == 5) {
                    unsafe.putObject(t, j, Integer.valueOf(zzgi.m23801a(bArr, i)));
                    i9 = i + 4;
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 58:
                if (i5 == 0) {
                    i9 = zzgi.m23797b(bArr, i, zzglVar);
                    unsafe.putObject(t, j, Boolean.valueOf(zzglVar.f20512b != 0));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 59:
                if (i5 == 2) {
                    int a = zzgi.m23800a(bArr, i, zzglVar);
                    int i10 = zzglVar.f20511a;
                    if (i10 == 0) {
                        unsafe.putObject(t, j, "");
                    } else if ((i6 & 536870912) == 0 || zzkw.m23166a(bArr, a, a + i10)) {
                        unsafe.putObject(t, j, new String(bArr, a, i10, zzhx.f20664a));
                        a += i10;
                    } else {
                        throw zzig.m23518i();
                    }
                    unsafe.putInt(t, j2, i4);
                    return a;
                }
                return i;
            case 60:
                if (i5 == 2) {
                    int a2 = zzgi.m23802a(m23455a(i8), bArr, i, i2, zzglVar);
                    Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object == null) {
                        unsafe.putObject(t, j, zzglVar.f20513c);
                    } else {
                        unsafe.putObject(t, j, zzhx.m23542a(object, zzglVar.f20513c));
                    }
                    unsafe.putInt(t, j2, i4);
                    return a2;
                }
                return i;
            case 61:
                if (i5 == 2) {
                    i9 = zzgi.m23792e(bArr, i, zzglVar);
                    unsafe.putObject(t, j, zzglVar.f20513c);
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 63:
                if (i5 == 0) {
                    int a3 = zzgi.m23800a(bArr, i, zzglVar);
                    int i11 = zzglVar.f20511a;
                    zzic c = m23426c(i8);
                    if (c == null || c.mo23528a(i11)) {
                        unsafe.putObject(t, j, Integer.valueOf(i11));
                        i9 = a3;
                        unsafe.putInt(t, j2, i4);
                        return i9;
                    }
                    m23420e(t).m23240a(i3, Long.valueOf(i11));
                    return a3;
                }
                return i;
            case 66:
                if (i5 == 0) {
                    i9 = zzgi.m23800a(bArr, i, zzglVar);
                    unsafe.putObject(t, j, Integer.valueOf(zzgy.m23761e(zzglVar.f20511a)));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 67:
                if (i5 == 0) {
                    i9 = zzgi.m23797b(bArr, i, zzglVar);
                    unsafe.putObject(t, j, Long.valueOf(zzgy.m23763a(zzglVar.f20512b)));
                    unsafe.putInt(t, j2, i4);
                    return i9;
                }
                return i;
            case 68:
                if (i5 == 3) {
                    i9 = zzgi.m23803a(m23455a(i8), bArr, i, i2, (i3 & (-8)) | 4, zzglVar);
                    Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                    if (object2 == null) {
                        unsafe.putObject(t, j, zzglVar.f20513c);
                    } else {
                        unsafe.putObject(t, j, zzhx.m23542a(object2, zzglVar.f20513c));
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
    public final zzjv m23455a(int i) {
        int i2 = (i / 3) << 1;
        zzjv zzjvVar = (zzjv) this.f20719d[i2];
        if (zzjvVar != null) {
            return zzjvVar;
        }
        zzjv<T> a = zzjr.m23409a().m23408a((Class) ((Class) this.f20719d[i2 + 1]));
        this.f20719d[i2] = a;
        return a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:147:0x04d7, code lost:
        if (r0 == r4) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x04d9, code lost:
        r26.putInt(r11, r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x04df, code lost:
        r0 = null;
        r1 = r8.f20728m;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x04e4, code lost:
        if (r1 >= r8.f20729n) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x04e6, code lost:
        r0 = (com.google.android.gms.internal.measurement.zzkq) r8.m23441a((java.lang.Object) r11, r8.f20727l[r1], (int) r0, (com.google.android.gms.internal.measurement.zzkn<UT, int>) r8.f20732q);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x04f5, code lost:
        if (r0 == null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x04f7, code lost:
        r8.f20732q.mo23247b((java.lang.Object) r11, (T) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x04fc, code lost:
        if (r6 != 0) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0500, code lost:
        if (r2 != r31) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0507, code lost:
        throw com.google.android.gms.internal.measurement.zzig.m23519h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x050a, code lost:
        if (r2 > r31) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x050c, code lost:
        if (r3 != r6) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x050e, code lost:
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0513, code lost:
        throw com.google.android.gms.internal.measurement.zzig.m23519h();
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m23435a(T r28, byte[] r29, int r30, int r31, int r32, com.google.android.gms.internal.measurement.zzgl r33) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.m23435a(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.zzgl):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0302, code lost:
        if (r0 == r5) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0306, code lost:
        r15 = r31;
        r14 = r32;
        r12 = r33;
        r13 = r35;
        r11 = r36;
        r2 = r20;
        r1 = r25;
        r6 = r27;
        r7 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x034b, code lost:
        if (r0 == r15) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x036e, code lost:
        if (r0 == r15) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0370, code lost:
        r2 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [int] */
    @Override // com.google.android.gms.internal.measurement.zzjv
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo23396a(T r32, byte[] r33, int r34, int r35, com.google.android.gms.internal.measurement.zzgl r36) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1006
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzjk.mo23396a(java.lang.Object, byte[], int, int, com.google.android.gms.internal.measurement.zzgl):void");
    }

    /* renamed from: a */
    public final <UT, UB> UB m23441a(Object obj, int i, UB ub, zzkn<UT, UB> zzknVar) {
        zzic c;
        int i2 = this.f20718c[i];
        Object f = zzkt.m23193f(obj, m23423d(i) & 1048575);
        return (f == null || (c = m23426c(i)) == null) ? ub : (UB) m23453a(i, i2, this.f20734s.mo23480a(f), c, (zzic) ub, (zzkn<UT, zzic>) zzknVar);
    }

    /* renamed from: a */
    public final <K, V, UT, UB> UB m23453a(int i, int i2, Map<K, V> map, zzic zzicVar, UB ub, zzkn<UT, UB> zzknVar) {
        zzix<?, ?> e = this.f20734s.mo23475e(m23433b(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzicVar.mo23528a(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzknVar.mo23260a();
                }
                zzgu c = zzgm.m23779c(zziy.m23492a(e, next.getKey(), next.getValue()));
                try {
                    zziy.m23493a(c.m23775b(), e, next.getKey(), next.getValue());
                    zzknVar.mo23255a((zzkn<UT, UB>) ub, i2, c.m23776a());
                    it.remove();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static boolean m23443a(Object obj, int i, zzjv zzjvVar) {
        return zzjvVar.mo23394b(zzkt.m23193f(obj, i & 1048575));
    }

    /* renamed from: a */
    public static void m23452a(int i, Object obj, zzlk zzlkVar) throws IOException {
        if (obj instanceof String) {
            zzlkVar.mo23124a(i, (String) obj);
        } else {
            zzlkVar.mo23128a(i, (zzgm) obj);
        }
    }

    /* renamed from: a */
    public final void m23442a(Object obj, int i, zzjw zzjwVar) throws IOException {
        if (m23418f(i)) {
            zzkt.m23216a(obj, i & 1048575, zzjwVar.mo23378f());
        } else if (this.f20724i) {
            zzkt.m23216a(obj, i & 1048575, zzjwVar.mo23390a());
        } else {
            zzkt.m23216a(obj, i & 1048575, zzjwVar.mo23351u());
        }
    }

    /* renamed from: a */
    public final boolean m23444a(T t, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return m23446a((zzjk<T>) t, i);
        }
        return (i3 & i4) != 0;
    }

    /* renamed from: a */
    public final boolean m23446a(T t, int i) {
        int e = m23421e(i);
        long j = e & 1048575;
        if (j == 1048575) {
            int d = m23423d(i);
            long j2 = d & 1048575;
            switch ((d & 267386880) >>> 20) {
                case 0:
                    return zzkt.m23196e(t, j2) != 0.0d;
                case 1:
                    return zzkt.m23200d(t, j2) != 0.0f;
                case 2:
                    return zzkt.m23210b(t, j2) != 0;
                case 3:
                    return zzkt.m23210b(t, j2) != 0;
                case 4:
                    return zzkt.m23222a(t, j2) != 0;
                case 5:
                    return zzkt.m23210b(t, j2) != 0;
                case 6:
                    return zzkt.m23222a(t, j2) != 0;
                case 7:
                    return zzkt.m23205c(t, j2);
                case 8:
                    Object f = zzkt.m23193f(t, j2);
                    if (f instanceof String) {
                        return !((String) f).isEmpty();
                    }
                    if (f instanceof zzgm) {
                        return !zzgm.f20515a.equals(f);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return zzkt.m23193f(t, j2) != null;
                case 10:
                    return !zzgm.f20515a.equals(zzkt.m23193f(t, j2));
                case 11:
                    return zzkt.m23222a(t, j2) != 0;
                case 12:
                    return zzkt.m23222a(t, j2) != 0;
                case 13:
                    return zzkt.m23222a(t, j2) != 0;
                case 14:
                    return zzkt.m23210b(t, j2) != 0;
                case 15:
                    return zzkt.m23222a(t, j2) != 0;
                case 16:
                    return zzkt.m23210b(t, j2) != 0;
                case 17:
                    return zzkt.m23193f(t, j2) != null;
                default:
                    throw new IllegalArgumentException();
            }
        } else {
            return (zzkt.m23222a(t, j) & (1 << (e >>> 20))) != 0;
        }
    }

    /* renamed from: a */
    public final boolean m23445a(T t, int i, int i2) {
        return zzkt.m23222a(t, (long) (m23421e(i2) & 1048575)) == i;
    }

    /* renamed from: a */
    public final int m23454a(int i, int i2) {
        if (i < this.f20720e || i > this.f20721f) {
            return -1;
        }
        return m23432b(i, i2);
    }
}

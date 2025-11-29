package com.android.p331dx.rop.type;

import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.rop.type.StdTypeList */
/* loaded from: classes.dex */
public final class StdTypeList extends FixedSizeList implements TypeList {

    /* renamed from: k */
    public static final StdTypeList f10867k;

    /* renamed from: l */
    public static final StdTypeList f10868l;

    /* renamed from: m */
    public static final StdTypeList f10869m;

    /* renamed from: n */
    public static final StdTypeList f10870n;

    /* renamed from: o */
    public static final StdTypeList f10871o;

    /* renamed from: c */
    public static final StdTypeList f10859c = new StdTypeList(0);

    /* renamed from: d */
    public static final StdTypeList f10860d = m33735b(Type.f10903g);

    /* renamed from: e */
    public static final StdTypeList f10861e = m33735b(Type.f10904h);

    /* renamed from: f */
    public static final StdTypeList f10862f = m33735b(Type.f10902f);

    /* renamed from: g */
    public static final StdTypeList f10863g = m33735b(Type.f10901e);

    /* renamed from: h */
    public static final StdTypeList f10864h = m33735b(Type.f10915s);

    /* renamed from: i */
    public static final StdTypeList f10865i = m33735b(Type.f10908l);

    /* renamed from: j */
    public static final StdTypeList f10866j = m33735b(Type.f10918v);

    /* renamed from: p */
    public static final StdTypeList f10872p = m33740a(Type.f10903g, Type.f10915s);

    /* renamed from: q */
    public static final StdTypeList f10873q = m33740a(Type.f10904h, Type.f10915s);

    /* renamed from: r */
    public static final StdTypeList f10874r = m33740a(Type.f10902f, Type.f10915s);

    /* renamed from: s */
    public static final StdTypeList f10875s = m33740a(Type.f10901e, Type.f10915s);

    /* renamed from: t */
    public static final StdTypeList f10876t = m33740a(Type.f10904h, Type.f10903g);

    /* renamed from: u */
    public static final StdTypeList f10877u = m33740a(Type.f10893K, Type.f10903g);

    /* renamed from: v */
    public static final StdTypeList f10878v = m33740a(Type.f10894L, Type.f10903g);

    /* renamed from: w */
    public static final StdTypeList f10879w = m33740a(Type.f10892J, Type.f10903g);

    /* renamed from: x */
    public static final StdTypeList f10880x = m33740a(Type.f10891I, Type.f10903g);

    /* renamed from: y */
    public static final StdTypeList f10881y = m33740a(Type.f10895M, Type.f10903g);

    /* renamed from: z */
    public static final StdTypeList f10882z = m33740a(Type.f10888F, Type.f10903g);

    /* renamed from: A */
    public static final StdTypeList f10847A = m33740a(Type.f10889G, Type.f10903g);

    /* renamed from: B */
    public static final StdTypeList f10848B = m33740a(Type.f10890H, Type.f10903g);

    /* renamed from: C */
    public static final StdTypeList f10849C = m33740a(Type.f10896N, Type.f10903g);

    /* renamed from: D */
    public static final StdTypeList f10850D = m33739a(Type.f10903g, Type.f10893K, Type.f10903g);

    /* renamed from: E */
    public static final StdTypeList f10851E = m33739a(Type.f10904h, Type.f10894L, Type.f10903g);

    /* renamed from: F */
    public static final StdTypeList f10852F = m33739a(Type.f10902f, Type.f10892J, Type.f10903g);

    /* renamed from: G */
    public static final StdTypeList f10853G = m33739a(Type.f10901e, Type.f10891I, Type.f10903g);

    /* renamed from: H */
    public static final StdTypeList f10854H = m33739a(Type.f10915s, Type.f10895M, Type.f10903g);

    /* renamed from: I */
    public static final StdTypeList f10855I = m33739a(Type.f10903g, Type.f10888F, Type.f10903g);

    /* renamed from: J */
    public static final StdTypeList f10856J = m33739a(Type.f10903g, Type.f10889G, Type.f10903g);

    /* renamed from: K */
    public static final StdTypeList f10857K = m33739a(Type.f10903g, Type.f10890H, Type.f10903g);

    /* renamed from: L */
    public static final StdTypeList f10858L = m33739a(Type.f10903g, Type.f10896N, Type.f10903g);

    static {
        Type type = Type.f10903g;
        f10867k = m33740a(type, type);
        Type type2 = Type.f10904h;
        f10868l = m33740a(type2, type2);
        Type type3 = Type.f10902f;
        f10869m = m33740a(type3, type3);
        Type type4 = Type.f10901e;
        f10870n = m33740a(type4, type4);
        Type type5 = Type.f10915s;
        f10871o = m33740a(type5, type5);
    }

    public StdTypeList(int i) {
        super(i);
    }

    /* renamed from: a */
    public static StdTypeList m33740a(Type type, Type type2) {
        StdTypeList stdTypeList = new StdTypeList(2);
        stdTypeList.m33741a(0, type);
        stdTypeList.m33741a(1, type2);
        return stdTypeList;
    }

    /* renamed from: b */
    public static StdTypeList m33735b(Type type) {
        StdTypeList stdTypeList = new StdTypeList(1);
        stdTypeList.m33741a(0, type);
        return stdTypeList;
    }

    /* renamed from: c */
    public StdTypeList m33732c(Type type) {
        int size = size();
        StdTypeList stdTypeList = new StdTypeList(size + 1);
        int i = 0;
        stdTypeList.m33322a(0, (Object) type);
        while (i < size) {
            int i2 = i + 1;
            stdTypeList.m33322a(i2, m33317d(i));
            i = i2;
        }
        return stdTypeList;
    }

    public Type get(int i) {
        return (Type) m33318c(i);
    }

    @Override // com.android.p331dx.rop.type.TypeList
    public Type getType(int i) {
        return get(i);
    }

    /* renamed from: r */
    public int m33731r() {
        int size = size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += get(i2).m33723h();
        }
        return i;
    }

    /* renamed from: b */
    public static String m33734b(TypeList typeList) {
        int size = typeList.size();
        if (size == 0) {
            return "<empty>";
        }
        StringBuilder sb = new StringBuilder(100);
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(typeList.getType(i).mo33264c());
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static StdTypeList m33739a(Type type, Type type2, Type type3) {
        StdTypeList stdTypeList = new StdTypeList(3);
        stdTypeList.m33741a(0, type);
        stdTypeList.m33741a(1, type2);
        stdTypeList.m33741a(2, type3);
        return stdTypeList;
    }

    /* renamed from: a */
    public static StdTypeList m33738a(Type type, Type type2, Type type3, Type type4) {
        StdTypeList stdTypeList = new StdTypeList(4);
        stdTypeList.m33741a(0, type);
        stdTypeList.m33741a(1, type2);
        stdTypeList.m33741a(2, type3);
        stdTypeList.m33741a(3, type4);
        return stdTypeList;
    }

    /* renamed from: b */
    public static boolean m33733b(TypeList typeList, TypeList typeList2) {
        int size = typeList.size();
        if (typeList2.size() != size) {
            return false;
        }
        for (int i = 0; i < size; i++) {
            if (!typeList.getType(i).equals(typeList2.getType(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static int m33737a(TypeList typeList) {
        int size = typeList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i = (i * 31) + typeList.getType(i2).hashCode();
        }
        return i;
    }

    /* renamed from: a */
    public static int m33736a(TypeList typeList, TypeList typeList2) {
        int size = typeList.size();
        int size2 = typeList2.size();
        int min = Math.min(size, size2);
        for (int i = 0; i < min; i++) {
            int a = typeList.getType(i).compareTo(typeList2.getType(i));
            if (a != 0) {
                return a;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    @Override // com.android.p331dx.rop.type.TypeList
    /* renamed from: a */
    public TypeList mo33705a(Type type) {
        int size = size();
        StdTypeList stdTypeList = new StdTypeList(size + 1);
        for (int i = 0; i < size; i++) {
            stdTypeList.m33322a(i, m33318c(i));
        }
        stdTypeList.m33741a(size, type);
        stdTypeList.mo33273j();
        return stdTypeList;
    }

    /* renamed from: a */
    public void m33741a(int i, Type type) {
        m33322a(i, (Object) type);
    }
}

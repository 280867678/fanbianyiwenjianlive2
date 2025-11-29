package tencent.p619t6;

import java.util.Collections;
import java.util.Set;

/* renamed from: tencent.t6.f */
/* loaded from: classes.dex */
public final class WebvttCssStyle {

    /* renamed from: f */
    public int f20476f;

    /* renamed from: h */
    public int f20478h;

    /* renamed from: a */
    public String f20471a = "";

    /* renamed from: b */
    public String f20472b = "";

    /* renamed from: c */
    public Set<String> f20473c = Collections.emptySet();

    /* renamed from: d */
    public String f20474d = "";

    /* renamed from: e */
    public String f20475e = null;

    /* renamed from: g */
    public boolean f20477g = false;

    /* renamed from: i */
    public boolean f20479i = false;

    /* renamed from: j */
    public int f20480j = -1;

    /* renamed from: k */
    public int f20481k = -1;

    /* renamed from: l */
    public int f20482l = -1;

    /* renamed from: m */
    public int f20483m = -1;

    /* renamed from: n */
    public int f20484n = -1;

    /* renamed from: o */
    public int f20485o = -1;

    /* renamed from: p */
    public boolean f20486p = false;

    /* renamed from: b */
    public static int m3407b(int i, String str, String str2, int i2) {
        if (str.isEmpty() || i == -1) {
            return i;
        }
        if (str.equals(str2)) {
            return i + i2;
        }
        return -1;
    }

    /* renamed from: a */
    public int m3408a() {
        int i = this.f20482l;
        if (i == -1 && this.f20483m == -1) {
            return -1;
        }
        int i2 = 0;
        int i3 = i == 1 ? 1 : 0;
        if (this.f20483m == 1) {
            i2 = 2;
        }
        return i3 | i2;
    }
}

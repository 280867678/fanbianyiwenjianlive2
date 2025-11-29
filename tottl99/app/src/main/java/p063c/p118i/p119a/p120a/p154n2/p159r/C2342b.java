package p063c.p118i.p119a.p120a.p154n2.p159r;

import android.text.TextUtils;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.n2.r.b */
/* loaded from: classes.dex */
final class C2342b {

    /* renamed from: a */
    public final int f10037a;

    /* renamed from: b */
    public final int f10038b;

    /* renamed from: c */
    public final int f10039c;

    /* renamed from: d */
    public final int f10040d;

    /* renamed from: e */
    public final int f10041e;

    private C2342b(int i, int i2, int i3, int i4, int i5) {
        this.f10037a = i;
        this.f10038b = i2;
        this.f10039c = i3;
        this.f10040d = i4;
        this.f10041e = i5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static C2342b m11296a(String str) {
        char c;
        C2427f.m11762a(str.startsWith("Format:"));
        String[] split = TextUtils.split(str.substring(7), ",");
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < split.length; i5++) {
            String m11935U0 = C2458p0.m11935U0(split[i5].trim());
            m11935U0.hashCode();
            switch (m11935U0.hashCode()) {
                case 100571:
                    if (m11935U0.equals("end")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3556653:
                    if (m11935U0.equals("text")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 109757538:
                    if (m11935U0.equals("start")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 109780401:
                    if (m11935U0.equals("style")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    i2 = i5;
                    break;
                case 1:
                    i4 = i5;
                    break;
                case 2:
                    i = i5;
                    break;
                case 3:
                    i3 = i5;
                    break;
            }
        }
        if (i == -1 || i2 == -1) {
            return null;
        }
        return new C2342b(i, i2, i3, i4, split.length);
    }
}

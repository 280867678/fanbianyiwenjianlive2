package p063c.p120j.p121a.p122a.p156n2.p161r;

import android.text.TextUtils;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.n2.r.b */
/* loaded from: classes.dex */
final class C2384b {

    /* renamed from: a */
    public final int f10071a;

    /* renamed from: b */
    public final int f10072b;

    /* renamed from: c */
    public final int f10073c;

    /* renamed from: d */
    public final int f10074d;

    /* renamed from: e */
    public final int f10075e;

    private C2384b(int i, int i2, int i3, int i4, int i5) {
        this.f10071a = i;
        this.f10072b = i2;
        this.f10073c = i3;
        this.f10074d = i4;
        this.f10075e = i5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static C2384b m18969a(String str) {
        char c;
        C2469f.m18571a(str.startsWith("Format:"));
        String[] split = TextUtils.split(str.substring(7), ",");
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < split.length; i5++) {
            String m18421U0 = C2500p0.m18421U0(split[i5].trim());
            m18421U0.hashCode();
            switch (m18421U0.hashCode()) {
                case 100571:
                    if (m18421U0.equals("end")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3556653:
                    if (m18421U0.equals("text")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 109757538:
                    if (m18421U0.equals("start")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 109780401:
                    if (m18421U0.equals("style")) {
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
        return new C2384b(i, i2, i3, i4, split.length);
    }
}

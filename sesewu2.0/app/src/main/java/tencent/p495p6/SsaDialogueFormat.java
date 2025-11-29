package tencent.p495p6;

import android.text.TextUtils;
import tencent.p681v6.C5817h0;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.p6.b */
/* loaded from: classes.dex */
public final class SsaDialogueFormat {

    /* renamed from: a */
    public final int f17110a;

    /* renamed from: b */
    public final int f17111b;

    /* renamed from: c */
    public final int f17112c;

    /* renamed from: d */
    public final int f17113d;

    /* renamed from: e */
    public final int f17114e;

    public SsaDialogueFormat(int i, int i2, int i3, int i4, int i5) {
        this.f17110a = i;
        this.f17111b = i2;
        this.f17112c = i3;
        this.f17113d = i4;
        this.f17114e = i5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static SsaDialogueFormat m4946a(String str) {
        char c;
        C5817h0.m2460f(str.startsWith("Format:"));
        String[] split = TextUtils.split(str.substring(7), ",");
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < split.length; i5++) {
            String w0 = AnimatorSetCompat.m2309w0(split[i5].trim());
            w0.hashCode();
            switch (w0.hashCode()) {
                case 100571:
                    if (w0.equals("end")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3556653:
                    if (w0.equals("text")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 109757538:
                    if (w0.equals("start")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 109780401:
                    if (w0.equals("style")) {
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
        if (i == -1 || i2 == -1 || i4 == -1) {
            return null;
        }
        return new SsaDialogueFormat(i, i2, i3, i4, split.length);
    }
}

package com.google.android.exoplayer2.text.ssa;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Ascii;

/* loaded from: classes.dex */
public final class SsaDialogueFormat {

    /* renamed from: a */
    public final int f18246a;

    /* renamed from: b */
    public final int f18247b;

    /* renamed from: c */
    public final int f18248c;

    /* renamed from: d */
    public final int f18249d;

    /* renamed from: e */
    public final int f18250e;

    public SsaDialogueFormat(int i, int i2, int i3, int i4, int i5) {
        this.f18246a = i;
        this.f18247b = i2;
        this.f18248c = i3;
        this.f18249d = i4;
        this.f18250e = i5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Nullable
    /* renamed from: a */
    public static SsaDialogueFormat m26800a(String str) {
        char c;
        Assertions.m25714a(str.startsWith("Format:"));
        String[] split = TextUtils.split(str.substring(7), ",");
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < split.length; i5++) {
            String a = Ascii.m19140a(split[i5].trim());
            switch (a.hashCode()) {
                case 100571:
                    if (a.equals("end")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 3556653:
                    if (a.equals("text")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 109757538:
                    if (a.equals("start")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 109780401:
                    if (a.equals("style")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                i = i5;
            } else if (c == 1) {
                i2 = i5;
            } else if (c == 2) {
                i3 = i5;
            } else if (c == 3) {
                i4 = i5;
            }
        }
        if (i == -1 || i2 == -1 || i4 == -1) {
            return null;
        }
        return new SsaDialogueFormat(i, i2, i3, i4, split.length);
    }
}

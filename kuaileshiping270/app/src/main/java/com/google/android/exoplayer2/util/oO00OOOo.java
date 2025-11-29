package com.google.android.exoplayer2.util;

import android.graphics.Color;
import androidx.annotation.IntRange;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes3.dex */
public class oO00OOOo implements oO0O0O00<oo0ooO> {
    public int OooO00o;

    public oO00OOOo(int i) {
        this.OooO00o = i;
    }

    public final void OooO0O0(oo0ooO oo0ooo, List<Float> list) {
        int i = this.OooO00o * 4;
        if (list.size() > i) {
            int size = (list.size() - i) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i2 = 0;
            while (i < list.size()) {
                if (i % 2 == 0) {
                    dArr[i2] = list.get(i).floatValue();
                } else {
                    dArr2[i2] = list.get(i).floatValue();
                    i2++;
                }
                i++;
            }
            for (int i3 = 0; i3 < oo0ooo.OooO0OO(); i3++) {
                int i4 = oo0ooo.OooO00o()[i3];
                oo0ooo.OooO00o()[i3] = Color.argb(OooO0OO(oo0ooo.OooO0O0()[i3], dArr, dArr2), Color.red(i4), Color.green(i4), Color.blue(i4));
            }
        }
    }

    @IntRange(from = 0, m1100to = IjkMediaMeta.AV_CH_LAYOUT_7POINT1_WIDE_BACK)
    public final int OooO0OO(double d, double[] dArr, double[] dArr2) {
        double d2;
        int i = 1;
        while (true) {
            if (i >= dArr.length) {
                d2 = dArr2[dArr2.length - 1];
                break;
            }
            int i2 = i - 1;
            double d3 = dArr[i2];
            double d4 = dArr[i];
            if (dArr[i] >= d) {
                d2 = oO0oO000.OooOO0(dArr2[i2], dArr2[i], oO0oO000.OooO0O0((d - d3) / (d4 - d3), 0.0d, 1.0d));
                break;
            }
            i++;
        }
        return (int) (d2 * 255.0d);
    }

    /* renamed from: OooO0Oo */
    public oo0ooO OooO00o(oO0O0Oo0 oo0o0oo0, float f) throws IOException {
        ArrayList arrayList = new ArrayList();
        boolean z = oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.BEGIN_ARRAY;
        if (z) {
            oo0o0oo0.OooO0O0();
        }
        while (oo0o0oo0.OooO0oo()) {
            arrayList.add(Float.valueOf((float) oo0o0oo0.OooOO0o()));
        }
        if (z) {
            oo0o0oo0.OooO0Oo();
        }
        if (this.OooO00o == -1) {
            this.OooO00o = arrayList.size() / 4;
        }
        int i = this.OooO00o;
        float[] fArr = new float[i];
        int[] iArr = new int[i];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < this.OooO00o * 4; i4++) {
            int i5 = i4 / 4;
            double floatValue = arrayList.get(i4).floatValue();
            int i6 = i4 % 4;
            if (i6 == 0) {
                if (i5 > 0) {
                    float f2 = (float) floatValue;
                    if (fArr[i5 - 1] >= f2) {
                        fArr[i5] = f2 + 0.01f;
                    }
                }
                fArr[i5] = (float) floatValue;
            } else if (i6 == 1) {
                i2 = (int) (floatValue * 255.0d);
            } else if (i6 == 2) {
                i3 = (int) (floatValue * 255.0d);
            } else if (i6 == 3) {
                iArr[i5] = Color.argb(255, i2, i3, (int) (floatValue * 255.0d));
            }
        }
        oo0ooO oo0ooo = new oo0ooO(fArr, iArr);
        OooO0O0(oo0ooo, arrayList);
        return oo0ooo;
    }
}

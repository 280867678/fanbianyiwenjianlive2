package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class oO00o00 {
    public static oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o("k");

    public static <T> List<C1706oO<T>> OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0, float f, oO0O0O00<T> oo0o0o00, boolean z) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.STRING) {
            o000o0o0.OooO00o("Lottie doesn't support expressions.");
            return arrayList;
        }
        oo0o0oo0.OooO0OO();
        while (oo0o0oo0.OooO0oo()) {
            if (oo0o0oo0.OooOOoo(OooO00o) != 0) {
                oo0o0oo0.OooOo0();
            } else if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.BEGIN_ARRAY) {
                oo0o0oo0.OooO0O0();
                if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.NUMBER) {
                    arrayList.add(oO00o000.OooO0OO(oo0o0oo0, o000o0o0, f, oo0o0o00, false, z));
                } else {
                    while (oo0o0oo0.OooO0oo()) {
                        arrayList.add(oO00o000.OooO0OO(oo0o0oo0, o000o0o0, f, oo0o0o00, true, z));
                    }
                }
                oo0o0oo0.OooO0Oo();
            } else {
                arrayList.add(oO00o000.OooO0OO(oo0o0oo0, o000o0o0, f, oo0o0o00, false, z));
            }
        }
        oo0o0oo0.OooO0o0();
        OooO0O0(arrayList);
        return arrayList;
    }

    public static <T> void OooO0O0(List<? extends C1706oO<T>> list) {
        int i;
        T t;
        int size = list.size();
        int i2 = 0;
        while (true) {
            i = size - 1;
            if (i2 >= i) {
                break;
            }
            C1706oO<T> oOVar = list.get(i2);
            i2++;
            C1706oO<T> oOVar2 = list.get(i2);
            oOVar.OooO0oo = Float.valueOf(oOVar2.OooO0oO);
            if (oOVar.OooO0OO == null && (t = oOVar2.OooO0O0) != null) {
                oOVar.OooO0OO = t;
                if (oOVar instanceof o0oOOo) {
                    ((o0oOOo) oOVar).OooO();
                }
            }
        }
        C1706oO<T> oOVar3 = list.get(i);
        if ((oOVar3.OooO0O0 == null || oOVar3.OooO0OO == null) && list.size() > 1) {
            list.remove(oOVar3);
        }
    }
}

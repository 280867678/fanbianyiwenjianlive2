package com.google.android.exoplayer2.util;

import android.graphics.PointF;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class oO0O000o implements oO0O0O00<o0OO> {
    public static final oO0O000o OooO00o = new oO0O000o();
    public static final oO0O0Oo0.OooO00o OooO0O0 = oO0O0Oo0.OooO00o.OooO00o("c", WebvttCueParser.TAG_VOICE, WebvttCueParser.TAG_ITALIC, "o");

    /* renamed from: OooO0O0 */
    public o0OO OooO00o(oO0O0Oo0 oo0o0oo0, float f) throws IOException {
        if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.BEGIN_ARRAY) {
            oo0o0oo0.OooO0O0();
        }
        oo0o0oo0.OooO0OO();
        List<PointF> list = null;
        List<PointF> list2 = null;
        List<PointF> list3 = null;
        boolean z = false;
        while (oo0o0oo0.OooO0oo()) {
            int OooOOoo = oo0o0oo0.OooOOoo(OooO0O0);
            if (OooOOoo == 0) {
                z = oo0o0oo0.OooOO0();
            } else if (OooOOoo == 1) {
                list = oOOoOOO0.OooO0o(oo0o0oo0, f);
            } else if (OooOOoo == 2) {
                list2 = oOOoOOO0.OooO0o(oo0o0oo0, f);
            } else if (OooOOoo != 3) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                list3 = oOOoOOO0.OooO0o(oo0o0oo0, f);
            }
        }
        oo0o0oo0.OooO0o0();
        if (oo0o0oo0.OooOOo0() == oO0O0Oo0.OooO0O0.END_ARRAY) {
            oo0o0oo0.OooO0Oo();
        }
        if (list == null || list2 == null || list3 == null) {
            throw new IllegalArgumentException("Shape data was missing information.");
        } else if (list.isEmpty()) {
            return new o0OO(new PointF(), false, Collections.emptyList());
        } else {
            int size = list.size();
            PointF pointF = list.get(0);
            ArrayList arrayList = new ArrayList(size);
            for (int i = 1; i < size; i++) {
                PointF pointF2 = list.get(i);
                int i2 = i - 1;
                arrayList.add(new o0OoO00O(oO0oO000.OooO00o(list.get(i2), list3.get(i2)), oO0oO000.OooO00o(pointF2, list2.get(i)), pointF2));
            }
            if (z) {
                PointF pointF3 = list.get(0);
                int i3 = size - 1;
                arrayList.add(new o0OoO00O(oO0oO000.OooO00o(list.get(i3), list3.get(i3)), oO0oO000.OooO00o(pointF3, list2.get(0)), pointF3));
            }
            return new o0OO(pointF, z, arrayList);
        }
    }
}

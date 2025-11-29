package com.google.android.exoplayer2.util;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import com.google.android.exoplayer2.util.ooo0Oo0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes3.dex */
public class oO00o00O {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o("w", "h", IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, "op", "fr", WebvttCueParser.TAG_VOICE, "layers", "assets", "fonts", "chars", "markers");
    public static oO0O0Oo0.OooO00o OooO0O0 = oO0O0Oo0.OooO00o.OooO00o("id", "layers", "w", "h", TtmlNode.TAG_P, WebvttCueParser.TAG_UNDERLINE);
    public static final oO0O0Oo0.OooO00o OooO0OO = oO0O0Oo0.OooO00o.OooO00o("list");
    public static final oO0O0Oo0.OooO00o OooO0Oo = oO0O0Oo0.OooO00o.OooO00o("cm", "tm", "dr");

    public static o000O0O0 OooO00o(oO0O0Oo0 oo0o0oo0) throws IOException {
        ArrayList arrayList;
        HashMap hashMap;
        oO0O0Oo0 oo0o0oo02 = oo0o0oo0;
        float OooO0o0 = oOo00o00.OooO0o0();
        LongSparseArray<ooo0Oo0> longSparseArray = new LongSparseArray<>();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        ArrayList arrayList3 = new ArrayList();
        SparseArrayCompat<o0O00OO> sparseArrayCompat = new SparseArrayCompat<>();
        o000O0O0 o000o0o0 = new o000O0O0();
        oo0o0oo0.OooO0OO();
        int i = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i2 = 0;
        while (oo0o0oo0.OooO0oo()) {
            switch (oo0o0oo02.OooOOoo(OooO00o)) {
                case 0:
                    i = oo0o0oo0.OooOOO0();
                    continue;
                    oo0o0oo02 = oo0o0oo0;
                case 1:
                    i2 = oo0o0oo0.OooOOO0();
                    continue;
                    oo0o0oo02 = oo0o0oo0;
                case 2:
                    f = (float) oo0o0oo0.OooOO0o();
                    continue;
                    oo0o0oo02 = oo0o0oo0;
                case 3:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f2 = ((float) oo0o0oo0.OooOO0o()) - 0.01f;
                    break;
                case 4:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    f3 = (float) oo0o0oo0.OooOO0o();
                    break;
                case 5:
                    String[] split = oo0o0oo0.OooOOOO().split("\\.");
                    if (!oOo00o00.OooOO0(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]), 4, 4, 0)) {
                        o000o0o0.OooO00o("Lottie only supports bodymovin >= 4.4.0");
                    }
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    break;
                case 6:
                    OooO0o0(oo0o0oo02, o000o0o0, arrayList2, longSparseArray);
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    break;
                case 7:
                    OooO0O0(oo0o0oo02, o000o0o0, hashMap2, hashMap3);
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    break;
                case 8:
                    OooO0Oo(oo0o0oo02, hashMap4);
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    break;
                case 9:
                    OooO0OO(oo0o0oo02, o000o0o0, sparseArrayCompat);
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    break;
                case 10:
                    OooO0o(oo0o0oo02, arrayList3);
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    break;
                default:
                    hashMap = hashMap4;
                    arrayList = arrayList3;
                    oo0o0oo0.OooOo00();
                    oo0o0oo0.OooOo0();
                    break;
            }
            hashMap4 = hashMap;
            arrayList3 = arrayList;
            oo0o0oo02 = oo0o0oo0;
        }
        o000o0o0.OooOOoo(new Rect(0, 0, (int) (i * OooO0o0), (int) (i2 * OooO0o0)), f, f2, f3, arrayList2, longSparseArray, hashMap2, hashMap3, sparseArrayCompat, hashMap4, arrayList3);
        return o000o0o0;
    }

    public static void OooO0O0(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0, Map<String, List<ooo0Oo0>> map, Map<String, o000OOo0> map2) throws IOException {
        oo0o0oo0.OooO0O0();
        while (oo0o0oo0.OooO0oo()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            oo0o0oo0.OooO0OO();
            String str = null;
            String str2 = null;
            String str3 = null;
            int i = 0;
            int i2 = 0;
            while (oo0o0oo0.OooO0oo()) {
                int OooOOoo = oo0o0oo0.OooOOoo(OooO0O0);
                if (OooOOoo == 0) {
                    str = oo0o0oo0.OooOOOO();
                } else if (OooOOoo == 1) {
                    oo0o0oo0.OooO0O0();
                    while (oo0o0oo0.OooO0oo()) {
                        ooo0Oo0 OooO0O02 = oO0OOO00.OooO0O0(oo0o0oo0, o000o0o0);
                        longSparseArray.put(OooO0O02.OooO0Oo(), OooO0O02);
                        arrayList.add(OooO0O02);
                    }
                    oo0o0oo0.OooO0Oo();
                } else if (OooOOoo == 2) {
                    i = oo0o0oo0.OooOOO0();
                } else if (OooOOoo == 3) {
                    i2 = oo0o0oo0.OooOOO0();
                } else if (OooOOoo == 4) {
                    str2 = oo0o0oo0.OooOOOO();
                } else if (OooOOoo != 5) {
                    oo0o0oo0.OooOo00();
                    oo0o0oo0.OooOo0();
                } else {
                    str3 = oo0o0oo0.OooOOOO();
                }
            }
            oo0o0oo0.OooO0o0();
            if (str2 != null) {
                o000OOo0 o000ooo0 = new o000OOo0(i, i2, str, str2, str3);
                map2.put(o000ooo0.OooO0Oo(), o000ooo0);
            } else {
                map.put(str, arrayList);
            }
        }
        oo0o0oo0.OooO0Oo();
    }

    public static void OooO0OO(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0, SparseArrayCompat<o0O00OO> sparseArrayCompat) throws IOException {
        oo0o0oo0.OooO0O0();
        while (oo0o0oo0.OooO0oo()) {
            o0O00OO OooO00o2 = oO00OO0O.OooO00o(oo0o0oo0, o000o0o0);
            sparseArrayCompat.put(OooO00o2.hashCode(), OooO00o2);
        }
        oo0o0oo0.OooO0Oo();
    }

    public static void OooO0Oo(oO0O0Oo0 oo0o0oo0, Map<String, o0O00O> map) throws IOException {
        oo0o0oo0.OooO0OO();
        while (oo0o0oo0.OooO0oo()) {
            if (oo0o0oo0.OooOOoo(OooO0OO) != 0) {
                oo0o0oo0.OooOo00();
                oo0o0oo0.OooOo0();
            } else {
                oo0o0oo0.OooO0O0();
                while (oo0o0oo0.OooO0oo()) {
                    o0O00O OooO00o2 = oO00OOO.OooO00o(oo0o0oo0);
                    map.put(OooO00o2.OooO0O0(), OooO00o2);
                }
                oo0o0oo0.OooO0Oo();
            }
        }
        oo0o0oo0.OooO0o0();
    }

    public static void OooO0o(oO0O0Oo0 oo0o0oo0, List<o0O00oO0> list) throws IOException {
        oo0o0oo0.OooO0O0();
        while (oo0o0oo0.OooO0oo()) {
            String str = null;
            oo0o0oo0.OooO0OO();
            float f = 0.0f;
            float f2 = 0.0f;
            while (oo0o0oo0.OooO0oo()) {
                int OooOOoo = oo0o0oo0.OooOOoo(OooO0Oo);
                if (OooOOoo == 0) {
                    str = oo0o0oo0.OooOOOO();
                } else if (OooOOoo == 1) {
                    f = (float) oo0o0oo0.OooOO0o();
                } else if (OooOOoo != 2) {
                    oo0o0oo0.OooOo00();
                    oo0o0oo0.OooOo0();
                } else {
                    f2 = (float) oo0o0oo0.OooOO0o();
                }
            }
            oo0o0oo0.OooO0o0();
            list.add(new o0O00oO0(str, f, f2));
        }
        oo0o0oo0.OooO0Oo();
    }

    public static void OooO0o0(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0, List<ooo0Oo0> list, LongSparseArray<ooo0Oo0> longSparseArray) throws IOException {
        oo0o0oo0.OooO0O0();
        int i = 0;
        while (oo0o0oo0.OooO0oo()) {
            ooo0Oo0 OooO0O02 = oO0OOO00.OooO0O0(oo0o0oo0, o000o0o0);
            if (OooO0O02.OooO0o() == ooo0Oo0.OooO00o.IMAGE) {
                i++;
            }
            list.add(OooO0O02);
            longSparseArray.put(OooO0O02.OooO0Oo(), OooO0O02);
            if (i > 4) {
                oO0OO0O.OooO0OO("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        oo0o0oo0.OooO0Oo();
    }
}

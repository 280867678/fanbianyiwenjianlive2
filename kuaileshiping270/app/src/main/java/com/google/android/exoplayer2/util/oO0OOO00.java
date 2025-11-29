package com.google.android.exoplayer2.util;

import android.graphics.Color;
import android.graphics.Rect;
import androidx.appcompat.widget.SearchView;
import androidx.versionedparcelable.ParcelUtils;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import com.google.android.exoplayer2.util.ooo0Oo0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* loaded from: classes3.dex */
public class oO0OOO00 {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o(SearchView.IME_OPTION_NO_MICROPHONE, "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", TtmlNode.TAG_TT, "masksProperties", "shapes", SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME, "ef", "sr", "st", "w", "h", IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, "op", "tm", "cl", "hd");
    public static final oO0O0Oo0.OooO00o OooO0O0 = oO0O0Oo0.OooO00o.OooO00o("d", ParcelUtils.INNER_BUNDLE_KEY);
    public static final oO0O0Oo0.OooO00o OooO0OO = oO0O0Oo0.OooO00o.OooO00o("ty", SearchView.IME_OPTION_NO_MICROPHONE);

    /* loaded from: classes3.dex */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[ooo0Oo0.OooO0O0.values().length];
            OooO00o = iArr;
            try {
                iArr[ooo0Oo0.OooO0O0.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[ooo0Oo0.OooO0O0.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static ooo0Oo0 OooO00o(o000O0O0 o000o0o0) {
        Rect OooO0O02 = o000o0o0.OooO0O0();
        return new ooo0Oo0(Collections.emptyList(), o000o0o0, "__container", -1L, ooo0Oo0.OooO00o.PRE_COMP, -1L, null, Collections.emptyList(), new o0oOo0O0(), 0, 0, 0, 0.0f, 0.0f, OooO0O02.width(), OooO0O02.height(), null, null, Collections.emptyList(), ooo0Oo0.OooO0O0.NONE, null, false, null, null);
    }

    public static ooo0Oo0 OooO0O0(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        ooo0Oo0.OooO0O0 oooO0O0 = ooo0Oo0.OooO0O0.NONE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        oo0o0oo0.OooO0OO();
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.0f);
        ooo0Oo0.OooO00o oooO00o = null;
        String str = "UNSET";
        long j = 0;
        long j2 = -1;
        ooo0Oo0.OooO0O0 oooO0O02 = oooO0O0;
        String str2 = null;
        o0oOo0O0 o0ooo0o0 = null;
        o0O0o00O o0o0o00o = null;
        o0O0o0 o0o0o0 = null;
        o0O0oo0o o0o0oo0o = null;
        o0OO000 o0oo000 = null;
        oO00O0o oo00o0o = null;
        float f = 0.0f;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        float f2 = 1.0f;
        float f3 = 0.0f;
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        float f4 = 0.0f;
        String str3 = null;
        while (oo0o0oo0.OooO0oo()) {
            switch (oo0o0oo0.OooOOoo(OooO00o)) {
                case 0:
                    str = oo0o0oo0.OooOOOO();
                    break;
                case 1:
                    j = oo0o0oo0.OooOOO0();
                    break;
                case 2:
                    str2 = oo0o0oo0.OooOOOO();
                    break;
                case 3:
                    int OooOOO0 = oo0o0oo0.OooOOO0();
                    if (OooOOO0 >= ooo0Oo0.OooO00o.UNKNOWN.ordinal()) {
                        oooO00o = ooo0Oo0.OooO00o.UNKNOWN;
                        break;
                    } else {
                        oooO00o = ooo0Oo0.OooO00o.values()[OooOOO0];
                        break;
                    }
                case 4:
                    j2 = oo0o0oo0.OooOOO0();
                    break;
                case 5:
                    i = (int) (oo0o0oo0.OooOOO0() * oOo00o00.OooO0o0());
                    break;
                case 6:
                    i2 = (int) (oo0o0oo0.OooOOO0() * oOo00o00.OooO0o0());
                    break;
                case 7:
                    i3 = Color.parseColor(oo0o0oo0.OooOOOO());
                    break;
                case 8:
                    o0ooo0o0 = ooOOOOoo.OooO0oO(oo0o0oo0, o000o0o0);
                    break;
                case 9:
                    int OooOOO02 = oo0o0oo0.OooOOO0();
                    if (OooOOO02 < ooo0Oo0.OooO0O0.values().length) {
                        oooO0O02 = ooo0Oo0.OooO0O0.values()[OooOOO02];
                        int i6 = OooO00o.OooO00o[oooO0O02.ordinal()];
                        if (i6 == 1) {
                            o000o0o0.OooO00o("Unsupported matte type: Luma");
                        } else if (i6 == 2) {
                            o000o0o0.OooO00o("Unsupported matte type: Luma Inverted");
                        }
                        o000o0o0.OooOOo(1);
                        break;
                    } else {
                        o000o0o0.OooO00o("Unsupported matte type: " + OooOOO02);
                        break;
                    }
                case 10:
                    oo0o0oo0.OooO0O0();
                    while (oo0o0oo0.OooO0oo()) {
                        arrayList3.add(oO00o0.OooO00o(oo0o0oo0, o000o0o0));
                    }
                    o000o0o0.OooOOo(arrayList3.size());
                    oo0o0oo0.OooO0Oo();
                    break;
                case 11:
                    oo0o0oo0.OooO0O0();
                    while (oo0o0oo0.OooO0oo()) {
                        oo0oO0 OooO00o2 = oO0O0OoO.OooO00o(oo0o0oo0, o000o0o0);
                        if (OooO00o2 != null) {
                            arrayList4.add(OooO00o2);
                        }
                    }
                    oo0o0oo0.OooO0Oo();
                    break;
                case 12:
                    oo0o0oo0.OooO0OO();
                    while (oo0o0oo0.OooO0oo()) {
                        int OooOOoo = oo0o0oo0.OooOOoo(OooO0O0);
                        if (OooOOoo == 0) {
                            o0o0o00o = oO0OOo0o.OooO0Oo(oo0o0oo0, o000o0o0);
                        } else if (OooOOoo != 1) {
                            oo0o0oo0.OooOo00();
                            oo0o0oo0.OooOo0();
                        } else {
                            oo0o0oo0.OooO0O0();
                            if (oo0o0oo0.OooO0oo()) {
                                o0o0o0 = oO000OOo.OooO00o(oo0o0oo0, o000o0o0);
                            }
                            while (oo0o0oo0.OooO0oo()) {
                                oo0o0oo0.OooOo0();
                            }
                            oo0o0oo0.OooO0Oo();
                        }
                    }
                    oo0o0oo0.OooO0o0();
                    break;
                case 13:
                    oo0o0oo0.OooO0O0();
                    ArrayList arrayList5 = new ArrayList();
                    while (oo0o0oo0.OooO0oo()) {
                        oo0o0oo0.OooO0OO();
                        while (oo0o0oo0.OooO0oo()) {
                            int OooOOoo2 = oo0o0oo0.OooOOoo(OooO0OO);
                            if (OooOOoo2 == 0) {
                                int OooOOO03 = oo0o0oo0.OooOOO0();
                                if (OooOOO03 == 29) {
                                    o0oo000 = oO000Oo0.OooO0O0(oo0o0oo0, o000o0o0);
                                } else if (OooOOO03 == 25) {
                                    oo00o0o = new oOo00OO0().OooO0O0(oo0o0oo0, o000o0o0);
                                }
                            } else if (OooOOoo2 != 1) {
                                oo0o0oo0.OooOo00();
                                oo0o0oo0.OooOo0();
                            } else {
                                arrayList5.add(oo0o0oo0.OooOOOO());
                            }
                        }
                        oo0o0oo0.OooO0o0();
                    }
                    oo0o0oo0.OooO0Oo();
                    o000o0o0.OooO00o("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList5);
                    break;
                case 14:
                    f2 = (float) oo0o0oo0.OooOO0o();
                    break;
                case 15:
                    f3 = (float) oo0o0oo0.OooOO0o();
                    break;
                case 16:
                    i4 = (int) (oo0o0oo0.OooOOO0() * oOo00o00.OooO0o0());
                    break;
                case 17:
                    i5 = (int) (oo0o0oo0.OooOOO0() * oOo00o00.OooO0o0());
                    break;
                case 18:
                    f = (float) oo0o0oo0.OooOO0o();
                    break;
                case 19:
                    f4 = (float) oo0o0oo0.OooOO0o();
                    break;
                case 20:
                    o0o0oo0o = oO0OOo0o.OooO0o(oo0o0oo0, o000o0o0, false);
                    break;
                case 21:
                    str3 = oo0o0oo0.OooOOOO();
                    break;
                case 22:
                    z = oo0o0oo0.OooOO0();
                    break;
                default:
                    oo0o0oo0.OooOo00();
                    oo0o0oo0.OooOo0();
                    break;
            }
        }
        oo0o0oo0.OooO0o0();
        ArrayList arrayList6 = new ArrayList();
        if (f > 0.0f) {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
            arrayList2.add(new C1706oO(o000o0o0, valueOf2, valueOf2, null, 0.0f, Float.valueOf(f)));
        } else {
            arrayList = arrayList3;
            arrayList2 = arrayList6;
        }
        if (f4 <= 0.0f) {
            f4 = o000o0o0.OooO0o();
        }
        arrayList2.add(new C1706oO(o000o0o0, valueOf, valueOf, null, f, Float.valueOf(f4)));
        arrayList2.add(new C1706oO(o000o0o0, valueOf2, valueOf2, null, f4, Float.valueOf(Float.MAX_VALUE)));
        if (str.endsWith(".ai") || "ai".equals(str3)) {
            o000o0o0.OooO00o("Convert your Illustrator layers to shape layers.");
        }
        return new ooo0Oo0(arrayList4, o000o0o0, str, j, oooO00o, j2, str2, arrayList, o0ooo0o0, i, i2, i3, f2, f3, i4, i5, o0o0o00o, o0o0o0, arrayList2, oooO0O02, o0o0oo0o, z, o0oo000, oo00o0o);
    }
}

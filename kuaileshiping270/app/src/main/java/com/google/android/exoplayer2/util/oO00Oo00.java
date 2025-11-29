package com.google.android.exoplayer2.util;

import androidx.appcompat.widget.SearchView;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.text.webvtt.WebvttCueParser;
import com.google.android.exoplayer2.util.o0OOOO00;
import com.google.android.exoplayer2.util.oO0O0Oo0;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class oO00Oo00 {
    public static final oO0O0Oo0.OooO00o OooO00o = oO0O0Oo0.OooO00o.OooO00o(SearchView.IME_OPTION_NO_MICROPHONE, "g", "o", SsManifestParser.StreamIndexParser.KEY_FRAGMENT_START_TIME, "s", "e", "w", "lc", "lj", "ml", "hd", "d");
    public static final oO0O0Oo0.OooO00o OooO0O0 = oO0O0Oo0.OooO00o.OooO00o(TtmlNode.TAG_P, "k");
    public static final oO0O0Oo0.OooO00o OooO0OO = oO0O0Oo0.OooO00o.OooO00o(GoogleApiAvailabilityLight.TRACKING_SOURCE_NOTIFICATION, WebvttCueParser.TAG_VOICE);

    public static o0OO00o0 OooO00o(oO0O0Oo0 oo0o0oo0, o000O0O0 o000o0o0) throws IOException {
        o0O0O0Oo o0o0o0oo;
        ArrayList arrayList = new ArrayList();
        String str = null;
        o0OO0 o0oo0 = null;
        o0O0O0Oo o0o0o0oo2 = null;
        o0O0OOO0 o0o0ooo0 = null;
        o0O0OOO0 o0o0ooo02 = null;
        o0O0oo0o o0o0oo0o = null;
        o0OOOO00.OooO0O0 oooO0O0 = null;
        o0OOOO00.OooO0OO oooO0OO = null;
        float f = 0.0f;
        o0O0oo0o o0o0oo0o2 = null;
        boolean z = false;
        o0O0O0o0 o0o0o0o0 = null;
        while (oo0o0oo0.OooO0oo()) {
            switch (oo0o0oo0.OooOOoo(OooO00o)) {
                case 0:
                    str = oo0o0oo0.OooOOOO();
                    break;
                case 1:
                    int i = -1;
                    oo0o0oo0.OooO0OO();
                    while (oo0o0oo0.OooO0oo()) {
                        int OooOOoo = oo0o0oo0.OooOOoo(OooO0O0);
                        if (OooOOoo != 0) {
                            o0o0o0oo = o0o0o0oo2;
                            if (OooOOoo != 1) {
                                oo0o0oo0.OooOo00();
                                oo0o0oo0.OooOo0();
                            } else {
                                o0o0o0oo2 = oO0OOo0o.OooO0oO(oo0o0oo0, o000o0o0, i);
                            }
                        } else {
                            o0o0o0oo = o0o0o0oo2;
                            i = oo0o0oo0.OooOOO0();
                        }
                        o0o0o0oo2 = o0o0o0oo;
                    }
                    oo0o0oo0.OooO0o0();
                    break;
                case 2:
                    o0o0o0o0 = oO0OOo0o.OooO0oo(oo0o0oo0, o000o0o0);
                    break;
                case 3:
                    o0oo0 = oo0o0oo0.OooOOO0() == 1 ? o0OO0.LINEAR : o0OO0.RADIAL;
                    break;
                case 4:
                    o0o0ooo0 = oO0OOo0o.OooO(oo0o0oo0, o000o0o0);
                    break;
                case 5:
                    o0o0ooo02 = oO0OOo0o.OooO(oo0o0oo0, o000o0o0);
                    break;
                case 6:
                    o0o0oo0o = oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0);
                    break;
                case 7:
                    oooO0O0 = o0OOOO00.OooO0O0.values()[oo0o0oo0.OooOOO0() - 1];
                    break;
                case 8:
                    oooO0OO = o0OOOO00.OooO0OO.values()[oo0o0oo0.OooOOO0() - 1];
                    break;
                case 9:
                    f = (float) oo0o0oo0.OooOO0o();
                    break;
                case 10:
                    z = oo0o0oo0.OooOO0();
                    break;
                case 11:
                    oo0o0oo0.OooO0O0();
                    while (oo0o0oo0.OooO0oo()) {
                        oo0o0oo0.OooO0OO();
                        String str2 = null;
                        o0O0oo0o o0o0oo0o3 = null;
                        while (oo0o0oo0.OooO0oo()) {
                            int OooOOoo2 = oo0o0oo0.OooOOoo(OooO0OO);
                            if (OooOOoo2 != 0) {
                                o0o0oo0o2 = o0o0oo0o2;
                                if (OooOOoo2 != 1) {
                                    oo0o0oo0.OooOo00();
                                    oo0o0oo0.OooOo0();
                                } else {
                                    o0o0oo0o3 = oO0OOo0o.OooO0o0(oo0o0oo0, o000o0o0);
                                }
                            } else {
                                str2 = oo0o0oo0.OooOOOO();
                            }
                        }
                        o0o0oo0o2 = o0o0oo0o2;
                        oo0o0oo0.OooO0o0();
                        if (str2.equals("o")) {
                            o0o0oo0o2 = o0o0oo0o3;
                        } else if (str2.equals("d") || str2.equals("g")) {
                            o000o0o0.OooOo0(true);
                            arrayList.add(o0o0oo0o3);
                        }
                    }
                    o0o0oo0o2 = o0o0oo0o2;
                    oo0o0oo0.OooO0Oo();
                    if (arrayList.size() == 1) {
                        arrayList.add((o0O0oo0o) arrayList.get(0));
                    }
                    break;
                default:
                    oo0o0oo0.OooOo00();
                    oo0o0oo0.OooOo0();
                    break;
            }
        }
        if (o0o0o0o0 == null) {
            o0o0o0o0 = new o0O0O0o0(Collections.singletonList(new C1706oO(100)));
        }
        return new o0OO00o0(str, o0oo0, o0o0o0oo2, o0o0o0o0, o0o0ooo0, o0o0ooo02, o0o0oo0o, oooO0O0, oooO0OO, f, arrayList, o0o0oo0o2, z);
    }
}

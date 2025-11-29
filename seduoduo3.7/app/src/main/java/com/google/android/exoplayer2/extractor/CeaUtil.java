package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;

/* loaded from: classes.dex */
public final class CeaUtil {
    /* renamed from: a */
    public static void m29381a(long j, ParsableByteArray parsableByteArray, TrackOutput[] trackOutputArr) {
        while (true) {
            boolean z = true;
            if (parsableByteArray.m25516a() > 1) {
                int a = m29380a(parsableByteArray);
                int a2 = m29380a(parsableByteArray);
                int d = parsableByteArray.m25504d() + a2;
                if (a2 == -1 || a2 > parsableByteArray.m25516a()) {
                    Log.m25592d("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    d = parsableByteArray.m25502e();
                } else if (a == 4 && a2 >= 8) {
                    int w = parsableByteArray.m25481w();
                    int C = parsableByteArray.m25518C();
                    int j2 = C == 49 ? parsableByteArray.m25494j() : 0;
                    int w2 = parsableByteArray.m25481w();
                    if (C == 47) {
                        parsableByteArray.m25497g(1);
                    }
                    boolean z2 = w == 181 && (C == 49 || C == 47) && w2 == 3;
                    if (C == 49) {
                        if (j2 != 1195456820) {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (z2) {
                        m29379b(j, parsableByteArray, trackOutputArr);
                    }
                }
                parsableByteArray.m25499f(d);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public static void m29379b(long j, ParsableByteArray parsableByteArray, TrackOutput[] trackOutputArr) {
        int w = parsableByteArray.m25481w();
        if ((w & 64) != 0) {
            parsableByteArray.m25497g(1);
            int i = (w & 31) * 3;
            int d = parsableByteArray.m25504d();
            for (TrackOutput trackOutput : trackOutputArr) {
                parsableByteArray.m25499f(d);
                trackOutput.mo27488a(parsableByteArray, i);
                trackOutput.mo27486a(j, 1, i, 0, null);
            }
        }
    }

    /* renamed from: a */
    public static int m29380a(ParsableByteArray parsableByteArray) {
        int i = 0;
        while (parsableByteArray.m25516a() != 0) {
            int w = parsableByteArray.m25481w();
            i += w;
            if (w != 255) {
                return i;
            }
        }
        return -1;
    }
}

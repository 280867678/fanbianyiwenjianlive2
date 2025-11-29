package com.google.android.exoplayer2.extractor;

import java.io.EOFException;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ExtractorUtil {
    /* renamed from: a */
    public static int m29365a(ExtractorInput extractorInput, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int a = extractorInput.mo29325a(bArr, i + i3, i2 - i3);
            if (a == -1) {
                break;
            }
            i3 += a;
        }
        return i3;
    }

    /* renamed from: b */
    public static boolean m29363b(ExtractorInput extractorInput, byte[] bArr, int i, int i2) throws IOException {
        try {
            extractorInput.readFully(bArr, i, i2);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m29366a(ExtractorInput extractorInput, int i) throws IOException {
        try {
            extractorInput.mo29320c(i);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m29364a(ExtractorInput extractorInput, byte[] bArr, int i, int i2, boolean z) throws IOException {
        try {
            return extractorInput.mo29324a(bArr, i, i2, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }
}

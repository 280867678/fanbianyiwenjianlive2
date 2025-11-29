package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.audio.h */
/* loaded from: classes.dex */
public final class DtsUtil {

    /* renamed from: a */
    private static final int f13498a = 2147385345;

    /* renamed from: b */
    private static final int f13499b = 536864768;

    /* renamed from: c */
    private static final int f13500c = -25230976;

    /* renamed from: d */
    private static final int f13501d = -14745368;

    /* renamed from: e */
    private static final byte f13502e = Byte.MAX_VALUE;

    /* renamed from: f */
    private static final byte f13503f = 31;

    /* renamed from: g */
    private static final byte f13504g = -2;

    /* renamed from: h */
    private static final byte f13505h = -1;

    /* renamed from: i */
    private static final int[] f13506i = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: j */
    private static final int[] f13507j = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* renamed from: k */
    private static final int[] f13508k = {64, 112, 128, PsExtractor.f15100f, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* renamed from: a */
    public static boolean m23509a(int i) {
        return i == f13498a || i == f13500c || i == f13499b || i == f13501d;
    }

    /* renamed from: a */
    public static Format m23506a(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        ParsableBitArray c = m23504c(bArr);
        c.m20215b(60);
        int i = f13506i[c.m20212c(6)];
        int i2 = f13507j[c.m20212c(4)];
        int c2 = c.m20212c(5);
        int[] iArr = f13508k;
        int i3 = c2 >= iArr.length ? -1 : (iArr[c2] * 1000) / 2;
        c.m20215b(10);
        return Format.m23780a(str, MimeTypes.f18392D, null, i3, -1, i + (c.m20212c(2) > 0 ? 1 : 0), i2, null, drmInitData, 0, str2);
    }

    /* renamed from: a */
    public static int m23507a(byte[] bArr) {
        int i;
        byte b = bArr[0];
        if (b != 31) {
            switch (b) {
                case -2:
                    i = ((bArr[4] & FileDownloadStatus.f25405l) >> 2) | ((bArr[5] & 1) << 6);
                    break;
                case -1:
                    i = ((bArr[7] & 60) >> 2) | ((bArr[4] & 7) << 4);
                    break;
                default:
                    i = ((bArr[5] & FileDownloadStatus.f25405l) >> 2) | ((bArr[4] & 1) << 6);
                    break;
            }
        } else {
            i = ((bArr[6] & 60) >> 2) | ((bArr[5] & 7) << 4);
        }
        return (i + 1) * 32;
    }

    /* renamed from: a */
    public static int m23508a(ByteBuffer byteBuffer) {
        int i;
        int position = byteBuffer.position();
        byte b = byteBuffer.get(position);
        if (b != 31) {
            switch (b) {
                case -2:
                    i = ((byteBuffer.get(position + 4) & FileDownloadStatus.f25405l) >> 2) | ((byteBuffer.get(position + 5) & 1) << 6);
                    break;
                case -1:
                    i = ((byteBuffer.get(position + 7) & 60) >> 2) | ((byteBuffer.get(position + 4) & 7) << 4);
                    break;
                default:
                    i = ((byteBuffer.get(position + 5) & FileDownloadStatus.f25405l) >> 2) | ((byteBuffer.get(position + 4) & 1) << 6);
                    break;
            }
        } else {
            i = ((byteBuffer.get(position + 6) & 60) >> 2) | ((byteBuffer.get(position + 5) & 7) << 4);
        }
        return (i + 1) * 32;
    }

    /* renamed from: b */
    public static int m23505b(byte[] bArr) {
        int i;
        boolean z = false;
        byte b = bArr[0];
        if (b != 31) {
            switch (b) {
                case -2:
                    i = (((bArr[6] & 240) >> 4) | ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4)) + 1;
                    break;
                case -1:
                    i = (((bArr[9] & 60) >> 2) | ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4)) + 1;
                    z = true;
                    break;
                default:
                    i = (((bArr[7] & 240) >> 4) | ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4)) + 1;
                    break;
            }
        } else {
            i = (((bArr[8] & 60) >> 2) | ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4)) + 1;
            z = true;
        }
        return z ? (i * 16) / 14 : i;
    }

    /* renamed from: c */
    private static ParsableBitArray m23504c(byte[] bArr) {
        if (bArr[0] == Byte.MAX_VALUE) {
            return new ParsableBitArray(bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        if (m23503d(copyOf)) {
            for (int i = 0; i < copyOf.length - 1; i += 2) {
                byte b = copyOf[i];
                int i2 = i + 1;
                copyOf[i] = copyOf[i2];
                copyOf[i2] = b;
            }
        }
        ParsableBitArray pVar = new ParsableBitArray(copyOf);
        if (copyOf[0] == 31) {
            ParsableBitArray pVar2 = new ParsableBitArray(copyOf);
            while (pVar2.m20223a() >= 16) {
                pVar2.m20215b(2);
                pVar.m20221a(pVar2.m20212c(14), 14);
            }
        }
        pVar.m20219a(copyOf);
        return pVar;
    }

    /* renamed from: d */
    private static boolean m23503d(byte[] bArr) {
        return bArr[0] == -2 || bArr[0] == -1;
    }

    private DtsUtil() {
    }
}

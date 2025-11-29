package p067e.p170j.p171a.p172a.p174i0;

import com.alibaba.fastjson.asm.Opcodes;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.slzhibo.library.utils.ConstantUtils;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.audio.AudioManagerAndroid;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.List;
import p067e.p170j.p171a.p172a.p219w0.ParsableBitArray;

/* renamed from: e.j.a.a.i0.q */
/* loaded from: classes.dex */
public final class DtsUtil {

    /* renamed from: a */
    public static final int[] f13544a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: b */
    public static final int[] f13545b = {-1, 8000, 16000, 32000, -1, -1, 11025, 22050, AudioManagerAndroid.DEFAULT_SAMPLING_RATE, -1, -1, 12000, 24000, 48000, -1, -1};

    /* renamed from: c */
    public static final int[] f13546c = {64, 112, 128, Opcodes.CHECKCAST, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 256, MediaStoreUtil.MINI_THUMB_HEIGHT, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, ConstantUtils.BIG_ANIM_GIFT_TYPE, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* renamed from: a */
    public static Format m8595a(byte[] bArr, String str, String str2, DrmInitData drmInitData) {
        ParsableBitArray b = m8594b(bArr);
        b.m6138c(60);
        int i = f13544a[b.m6148a(6)];
        int i2 = f13545b[b.m6148a(4)];
        int a = b.m6148a(5);
        int[] iArr = f13546c;
        int i3 = a >= iArr.length ? -1 : (iArr[a] * 1000) / 2;
        b.m6138c(10);
        return Format.m19261a(str, "audio/vnd.dts", (String) null, i3, -1, i + (b.m6148a(2) > 0 ? 1 : 0), i2, (List<byte[]>) null, drmInitData, 0, str2);
    }

    /* renamed from: a */
    public static boolean m8598a(int i) {
        return i == 2147385345 || i == -25230976 || i == 536864768 || i == -14745368;
    }

    /* renamed from: b */
    public static ParsableBitArray m8594b(byte[] bArr) {
        if (bArr[0] == Byte.MAX_VALUE) {
            return new ParsableBitArray(bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        if (m8593c(copyOf)) {
            for (int i = 0; i < copyOf.length - 1; i += 2) {
                byte b = copyOf[i];
                int i2 = i + 1;
                copyOf[i] = copyOf[i2];
                copyOf[i2] = b;
            }
        }
        ParsableBitArray uVar = new ParsableBitArray(copyOf);
        if (copyOf[0] == 31) {
            ParsableBitArray uVar2 = new ParsableBitArray(copyOf);
            while (uVar2.m6142b() >= 16) {
                uVar2.m6138c(2);
                uVar.m6147a(uVar2.m6148a(14), 14);
            }
        }
        uVar.m6145a(copyOf);
        return uVar;
    }

    /* renamed from: c */
    public static boolean m8593c(byte[] bArr) {
        return bArr[0] == -2 || bArr[0] == -1;
    }

    /* renamed from: d */
    public static int m8592d(byte[] bArr) {
        int i;
        byte b;
        int i2;
        byte b2;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i = (bArr[4] & 7) << 4;
                b2 = bArr[7];
            } else if (b3 != 31) {
                i = (bArr[4] & 1) << 6;
                b = bArr[5];
            } else {
                i = (bArr[5] & 7) << 4;
                b2 = bArr[6];
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (bArr[5] & 1) << 6;
        b = bArr[4];
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    /* renamed from: a */
    public static int m8597a(ByteBuffer byteBuffer) {
        int i;
        byte b;
        int i2;
        byte b2;
        int position = byteBuffer.position();
        byte b3 = byteBuffer.get(position);
        if (b3 != -2) {
            if (b3 == -1) {
                i = (byteBuffer.get(position + 4) & 7) << 4;
                b2 = byteBuffer.get(position + 7);
            } else if (b3 != 31) {
                i = (byteBuffer.get(position + 4) & 1) << 6;
                b = byteBuffer.get(position + 5);
            } else {
                i = (byteBuffer.get(position + 5) & 7) << 4;
                b2 = byteBuffer.get(position + 6);
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (byteBuffer.get(position + 5) & 1) << 6;
        b = byteBuffer.get(position + 4);
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m8596a(byte[] bArr) {
        int i;
        int i2;
        byte b;
        byte b2;
        int i3;
        boolean z = false;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i3 = ((bArr[7] & 3) << 12) | ((bArr[6] & Constants.UNKNOWN) << 4);
                b2 = bArr[9];
            } else if (b3 != 31) {
                i2 = ((bArr[5] & 3) << 12) | ((bArr[6] & Constants.UNKNOWN) << 4);
                b = bArr[7];
            } else {
                i3 = ((bArr[6] & 3) << 12) | ((bArr[7] & Constants.UNKNOWN) << 4);
                b2 = bArr[8];
            }
            i = (((b2 & 60) >> 2) | i3) + 1;
            z = true;
            return !z ? (i * 16) / 14 : i;
        }
        i2 = ((bArr[4] & 3) << 12) | ((bArr[7] & Constants.UNKNOWN) << 4);
        b = bArr[6];
        i = (((b & 240) >> 4) | i2) + 1;
        if (!z) {
        }
    }
}

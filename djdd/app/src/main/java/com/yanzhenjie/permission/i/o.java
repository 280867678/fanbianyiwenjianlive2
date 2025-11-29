package com.yanzhenjie.permission.i;

import android.content.Context;
import android.media.AudioRecord;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: RecordAudioTest.java */
/* loaded from: classes.dex */
class o implements m {

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f6149b = {8000, 11025, 22050, 44100};

    /* renamed from: a  reason: collision with root package name */
    private Context f6150a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Context context) {
        this.f6150a = context;
    }

    private static boolean a(Context context) {
        return context.getPackageManager().hasSystemFeature(m5455("琟귁\ue998ﾍ琑귆\ue998\uffd1琖귎\ue98eﾛ琉귎\ue98eﾚ瑐귂\ue995ﾜ琌귀\ue98cﾗ琑귁\ue999").intern());
    }

    /* renamed from: ًًٌٌٍَُُُُِِّّّّْْْٟٟٖٟٕٕٕ٘ٙٞٛٝٚٔٓٓٛٓ٘ٓٞ  reason: not valid java name and contains not printable characters */
    private static int m5454(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-235971759);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍَُُُِِّّّٟٕٟٜٜٟٕٟٜٙٞٔ٘ٗٙٞٝٓٗٙٞ٘ٞٔٔٔ٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m5455(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29822));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 44463));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59900));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        AudioRecord a2 = a();
        try {
            try {
                if (a2 != null) {
                    a2.startRecording();
                    return true;
                }
                boolean a3 = true ^ a(this.f6150a);
                if (a2 != null) {
                    a2.stop();
                    a2.release();
                }
                return a3;
            } finally {
                if (a2 != null) {
                    a2.stop();
                    a2.release();
                }
            }
        } catch (Throwable unused) {
            boolean a4 = true ^ a(this.f6150a);
            if (a2 != null) {
                a2.stop();
                a2.release();
            }
            return a4;
        }
    }

    private static AudioRecord a() {
        int[] iArr;
        short[] sArr;
        int i2;
        for (int i3 : f6149b) {
            for (short s : new short[]{3, 2}) {
                short[] sArr2 = {16, 12};
                int length = sArr2.length;
                int i4 = 0;
                while (i4 < length) {
                    short s2 = sArr2[i4];
                    int minBufferSize = AudioRecord.getMinBufferSize(i3, s2, s);
                    if (minBufferSize != -2) {
                        i2 = i4;
                        length = length;
                        sArr2 = sArr2;
                        AudioRecord audioRecord = new AudioRecord(1, i3, s2, s, minBufferSize);
                        if (audioRecord.getState() == 1) {
                            return audioRecord;
                        }
                    } else {
                        i2 = i4;
                        length = length;
                        sArr2 = sArr2;
                    }
                    i4 = i2 + 1;
                }
            }
        }
        return null;
    }
}

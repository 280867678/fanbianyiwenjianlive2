package com.duoduo.media;

import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public class NativeAACDecoder implements f {

    /* renamed from: c  reason: collision with root package name */
    private static final String f3976c = "NativeAACDecoder";

    /* renamed from: d  reason: collision with root package name */
    static String[] f3977d = {m2900("Ķ쥤䀙").intern(), m2900("ĺ줱䀛").intern(), m2900("ĺ줱䀘").intern(), m2900("ĺ쥵䁎").intern()};

    /* renamed from: a  reason: collision with root package name */
    private int f3978a = -1;

    /* renamed from: b  reason: collision with root package name */
    private FloatBuffer f3979b;

    static {
        System.loadLibrary(m2900("ĳ쥠䀙ﾐĳ쥠䀈ﾠĶ쥤䀙").intern());
    }

    private native void closeFile(int i2);

    private native int downsampling(int i2, String str);

    private native int getBitrate(int i2);

    private native int getChannelNum(int i2);

    private native int getCurrentPosition(int i2);

    private native int getDuration(int i2);

    private native int getSamplePerFrame(int i2);

    private native int getSamplerate(int i2);

    private native int isReadFinished(int i2);

    private static native int native_get_valid_frame_position(String str);

    private native int openFile(String str);

    private native int seekTo(int i2, int i3);

    /* renamed from: ٌٌٍٍَََِِّْْْٕٕٟٕٟٟٕ٘ٚٗٚٚٙٔٓٞٝ٘ٛٛٛٓٔٗٞٔٞ  reason: not valid java name and contains not printable characters */
    private static int m2899(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 697808983;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٍٍََََُِِّٜٕٜٟٖٜ٘ٙٚٓ٘ٙٓٛٙٗٛٛٛٔٙٚٛٞٛ  reason: not valid java name and contains not printable characters */
    private static String m2900(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 343));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51461));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16506));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.duoduo.media.f
    public int a(String str) {
        this.f3978a = openFile(str);
        return this.f3978a;
    }

    public int b(String str) {
        int i2 = this.f3978a;
        if (i2 != -1) {
            return downsampling(i2, str);
        }
        return 0;
    }

    @Override // com.duoduo.media.f
    public int c() {
        return getSamplerate(this.f3978a);
    }

    @Override // com.duoduo.media.f
    public int d() {
        return getSamplePerFrame(this.f3978a);
    }

    @Override // com.duoduo.media.f
    public int e() {
        int i2 = this.f3978a;
        if (i2 != -1) {
            return getChannelNum(i2);
        }
        return 0;
    }

    @Override // com.duoduo.media.f
    public String[] f() {
        return f3977d;
    }

    @Override // com.duoduo.media.f
    public boolean g() {
        return this.f3978a == -1;
    }

    @Override // com.duoduo.media.f
    public int getCurrentPosition() {
        int i2 = this.f3978a;
        if (i2 != -1) {
            return getCurrentPosition(i2);
        }
        return 0;
    }

    @Override // com.duoduo.media.f
    public int getDuration() {
        int i2 = this.f3978a;
        if (i2 != -1) {
            return getDuration(i2);
        }
        return 0;
    }

    @Override // com.duoduo.media.f
    public int h() {
        return getBitrate(this.f3978a);
    }

    public int i() {
        return this.f3978a;
    }

    public native int readSamples(int i2, FloatBuffer floatBuffer, int i3);

    public native int readSamples(int i2, ShortBuffer shortBuffer, int i3);

    public native int readSamples(int i2, short[] sArr, int i3);

    @Override // com.duoduo.media.f
    public void seekTo(int i2) {
        int i3 = this.f3978a;
        if (i3 != -1) {
            seekTo(i3, i2);
        }
    }

    public static int c(String str) {
        return native_get_valid_frame_position(str);
    }

    @Override // com.duoduo.media.f
    public void a() {
        int i2 = this.f3978a;
        if (i2 != -1) {
            closeFile(i2);
            this.f3978a = -1;
        }
    }

    @Override // com.duoduo.media.f
    public boolean b() {
        return g() || isReadFinished(this.f3978a) == 1 || getCurrentPosition() / 1000 == getDuration();
    }

    @Override // com.duoduo.media.f
    public int a(float[] fArr) {
        FloatBuffer floatBuffer = this.f3979b;
        if (floatBuffer == null || floatBuffer.capacity() != fArr.length) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect((fArr.length * 32) / 8);
            allocateDirect.order(ByteOrder.nativeOrder());
            this.f3979b = allocateDirect.asFloatBuffer();
        }
        if (readSamples(this.f3978a, this.f3979b, fArr.length) == 0) {
            closeFile(this.f3978a);
            return 0;
        }
        this.f3979b.position(0);
        this.f3979b.get(fArr);
        return fArr.length;
    }

    @Override // com.duoduo.media.f
    public int a(short[] sArr) {
        int i2 = this.f3978a;
        if (i2 != -1) {
            return readSamples(i2, sArr, sArr.length);
        }
        return 0;
    }
}

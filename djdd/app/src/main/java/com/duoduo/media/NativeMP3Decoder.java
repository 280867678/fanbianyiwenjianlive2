package com.duoduo.media;

import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public class NativeMP3Decoder implements f {

    /* renamed from: c  reason: collision with root package name */
    private static final String f3980c = "NativeMP3Decoder";

    /* renamed from: a  reason: collision with root package name */
    private int f3981a = -1;

    /* renamed from: b  reason: collision with root package name */
    private FloatBuffer f3982b;

    static {
        System.loadLibrary(m2901("\uf279濤窴ﾐ\uf279濤窥ﾠ\uf270濱竤").intern());
    }

    private native void closeFile(int i2);

    private native int downsampling(int i2, String str);

    private native int getBitrate(int i2);

    private native int getChannelNum(int i2);

    private native int getCurrentPosition(int i2);

    private native int getDuration(int i2);

    private native int getSamplePerFrame(int i2);

    private native int getSamplerate(int i2);

    private native int openFile(String str);

    private native int seekTo(int i2, int i3);

    /* renamed from: ٌٍٍٍََُُُُُِّّّّّّْْٖٕٟٖٟٟٕٟٟٚ٘ٚٛٞٝٗ٘ٙٚٗ  reason: not valid java name and contains not printable characters */
    private static String m2901(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61981));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28545));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31447));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌََُُِِّّْْْْٖٖٖٖٕٟٕٖٜٖٚٚٗٚٛٗٞٔٚٞٙٙٙٓٞ  reason: not valid java name and contains not printable characters */
    private static int m2902(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1267824115;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.duoduo.media.f
    public int a(String str) {
        this.f3981a = openFile(str);
        return this.f3981a;
    }

    @Override // com.duoduo.media.f
    public boolean b() {
        return g() || getCurrentPosition() / 1000 == getDuration();
    }

    @Override // com.duoduo.media.f
    public int c() {
        return getSamplerate(this.f3981a);
    }

    @Override // com.duoduo.media.f
    public int d() {
        return getSamplePerFrame(this.f3981a);
    }

    @Override // com.duoduo.media.f
    public int e() {
        int i2 = this.f3981a;
        if (i2 != -1) {
            return getChannelNum(i2);
        }
        return 0;
    }

    @Override // com.duoduo.media.f
    public String[] f() {
        return new String[]{m2901("\uf270濱竤").intern()};
    }

    @Override // com.duoduo.media.f
    public boolean g() {
        return this.f3981a == -1;
    }

    @Override // com.duoduo.media.f
    public int getCurrentPosition() {
        int i2 = this.f3981a;
        if (i2 != -1) {
            return getCurrentPosition(i2);
        }
        return 0;
    }

    @Override // com.duoduo.media.f
    public int getDuration() {
        int i2 = this.f3981a;
        if (i2 != -1) {
            return getDuration(i2);
        }
        return 0;
    }

    @Override // com.duoduo.media.f
    public int h() {
        return getBitrate(this.f3981a);
    }

    public int i() {
        if (this.f3981a != -1) {
        }
        return 0;
    }

    public int j() {
        return this.f3981a;
    }

    public native int readSamples(int i2, FloatBuffer floatBuffer, int i3);

    public native int readSamples(int i2, ShortBuffer shortBuffer, int i3);

    public native int readSamples(int i2, short[] sArr, int i3);

    @Override // com.duoduo.media.f
    public void seekTo(int i2) {
        int i3 = this.f3981a;
        if (i3 != -1) {
            seekTo(i3, i2);
        }
    }

    @Override // com.duoduo.media.f
    public void a() {
        int i2 = this.f3981a;
        if (i2 != -1) {
            closeFile(i2);
            this.f3981a = -1;
        }
    }

    @Override // com.duoduo.media.f
    public int a(float[] fArr) {
        FloatBuffer floatBuffer = this.f3982b;
        if (floatBuffer == null || floatBuffer.capacity() != fArr.length) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect((fArr.length * 32) / 8);
            allocateDirect.order(ByteOrder.nativeOrder());
            this.f3982b = allocateDirect.asFloatBuffer();
        }
        if (readSamples(this.f3981a, this.f3982b, fArr.length) == 0) {
            closeFile(this.f3981a);
            return 0;
        }
        this.f3982b.position(0);
        this.f3982b.get(fArr);
        return fArr.length;
    }

    @Override // com.duoduo.media.f
    public int a(short[] sArr) {
        int i2 = this.f3981a;
        if (i2 == -1 || sArr == null) {
            return 0;
        }
        int readSamples = readSamples(i2, sArr, sArr.length);
        if (readSamples == 0) {
            a();
        }
        return readSamples;
    }
}

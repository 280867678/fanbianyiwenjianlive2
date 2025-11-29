package com.yanzhenjie.permission.i;

import android.content.Context;
import android.hardware.Camera;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: CameraTest.java */
/* loaded from: classes.dex */
class f implements m {

    /* renamed from: b  reason: collision with root package name */
    private static final Camera.PreviewCallback f6139b = new a();

    /* renamed from: a  reason: collision with root package name */
    private Context f6140a;

    /* compiled from: CameraTest.java */
    /* loaded from: classes.dex */
    static class a implements Camera.PreviewCallback {
        a() {
        }

        /* renamed from: ًًًًٍُُُِْْْٕٜٖٜٕٖٜٖٟٝٓٙٛٝٝٙ٘ٞٝٛٝٛٞٛٓٗٓٞ  reason: not valid java name and contains not printable characters */
        private static int m5434(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1761375591;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٍََُِِِّّْْْْٜٖٖٟٕٖٕٟٖٜٖٓٙ٘ٚٓٛٝٞٓٓٛٛ  reason: not valid java name and contains not printable characters */
        private static String m5435(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 19049));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47042));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 17347));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Context context) {
        this.f6140a = context;
    }

    /* renamed from: ًٌٌٌٍٍٍٍٍَََُِِِّّْْْٟٖٕٖٜٛٓ٘ٝ٘ٝٓ٘ٞٓٞ٘ٙٛ  reason: not valid java name and contains not printable characters */
    private static int m5432(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1898043115);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌَُُِِّّّْْْْْٟٟٕٜٟٖٕٚ٘ٞٚٝٓٔٚٙٙٛٙٞٝٚٝٔ  reason: not valid java name and contains not printable characters */
    private static String m5433(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9186));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53448));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61001));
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
        Camera camera;
        try {
            camera = Camera.open();
        } catch (Throwable unused) {
            camera = null;
        }
        try {
            camera.setParameters(camera.getParameters());
            camera.setPreviewCallback(f6139b);
            camera.startPreview();
            return true;
        } catch (Throwable unused2) {
            try {
                boolean hasSystemFeature = true ^ this.f6140a.getPackageManager().hasSystemFeature(m5433("⎃킦\uee2dﾍ⎍킡\uee2d\uffd1⎊킩\uee3bﾛ⎕킩\uee3bﾚ⏌킫\uee28ﾒ⎇킺\uee28").intern());
                if (camera != null) {
                    camera.stopPreview();
                    camera.setPreviewCallback(null);
                    camera.release();
                }
                return hasSystemFeature;
            } finally {
                if (camera != null) {
                    camera.stopPreview();
                    camera.setPreviewCallback(null);
                    camera.release();
                }
            }
        }
    }
}

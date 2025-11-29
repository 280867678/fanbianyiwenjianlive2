package com.bytedance.sdk.openadsdk.core.video.c;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.AsyncTask;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;

/* compiled from: MediaUtils.java */
/* loaded from: classes.dex */
public class b {

    /* compiled from: MediaUtils.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.c.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0065b {
        /* renamed from: ًًٌٌٍٍٍََُِِّْْٕٕٜٜٕٟٕٜٝٞ٘ٝٙٚٛٝٞٚٙٙٗٞٓٝٞ  reason: not valid java name and contains not printable characters */
        private static int m1603(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1165052696);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٍٍٍٍٍََََِّّْْٕٖٜٕٙٝٞ٘ٝٚٗ٘ٝٛٚٛٙٛٛٞ  reason: not valid java name and contains not printable characters */
        private static String m1604(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45563));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25796));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45032));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(Bitmap bitmap);
    }

    public static void a(long j2, String str, AbstractC0065b bVar) {
        new a(bVar, j2).execute(str);
    }

    /* renamed from: ًًٌٌٌٌٍَََُِِّّّّْْٜٕٜٟٜٙٝٛٔٚٓ٘ٚٚٗٔٚٗٛٔٔ  reason: not valid java name and contains not printable characters */
    private static int m1599(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 818968096;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍٍٍَََُِِّّّْْٖٟٖٖٜٖٜٕٞٛٔٔٙٙٔٗٚٗٔٚٓٙٛٞ  reason: not valid java name and contains not printable characters */
    private static String m1600(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45739));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 59272));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32673));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* compiled from: MediaUtils.java */
    /* loaded from: classes.dex */
    public static class a extends AsyncTask<String, Integer, Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        private AbstractC0065b f2479a;

        /* renamed from: b  reason: collision with root package name */
        private long f2480b;

        public a(AbstractC0065b bVar, long j2) {
            this.f2480b = 0L;
            this.f2479a = bVar;
            this.f2480b = j2;
        }

        /* renamed from: ًًٌٌٍٍٍََِِِِِِِّْٜٜٜٖٟٟٕ٘ٚٗ٘ٞ٘ٔٗ٘ٔٞٗٞٛٛ  reason: not valid java name and contains not printable characters */
        private static String m1601(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38225));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10211));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 17488));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍَََِِّّْْٕٕٖٕٜٝٛٚٔٞٔٚٚٗٚٔٛٝٛٛٙٔٞٔٔٙٛ  reason: not valid java name and contains not printable characters */
        private static int m1602(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1791177902);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(String... strArr) {
            Bitmap bitmap = null;
            try {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                String str = strArr[0];
                if (str.startsWith(m1601("锹➗䐤ﾏ").intern())) {
                    mediaMetadataRetriever.setDataSource(str, new HashMap());
                } else {
                    mediaMetadataRetriever.setDataSource(str);
                }
                bitmap = mediaMetadataRetriever.getFrameAtTime(this.f2480b * 1000, 3);
                mediaMetadataRetriever.release();
                return bitmap;
            } catch (Throwable th) {
                s.c(m1601("锜➆䐴ﾖ锰➶䐤ﾖ锽➐").intern(), m1601("锜➆䐴ﾖ锰➶䐤ﾖ锽➐䑰ﾛ锾➪䐾ﾽ锰➀䐻ﾘ锣➌䐥ﾑ锵⟃䑪\uffdf").intern(), th);
                return bitmap;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            AbstractC0065b bVar = this.f2479a;
            if (bVar != null) {
                bVar.a(bitmap);
            }
        }
    }
}

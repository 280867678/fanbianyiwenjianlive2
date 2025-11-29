package com.duoduo.dynamicdex.data;

import android.content.Context;
import android.view.ViewGroup;
import com.duoduo.mobads.baidu.IAdView;
import com.duoduo.mobads.baidu.IAdViewListener;
import com.duoduo.mobads.baidu.IBaiduNative;
import com.duoduo.mobads.baidu.IBaiduNativeNetworkListener;
import com.duoduo.mobads.baidu.IInterstitialAd;
import com.duoduo.mobads.baidu.ISplashAdListener;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public class DBaiduUtils implements IAdUtils {
    private static final String KEY_SP_FILE_NAME = "key_sp_file_name";
    private Class<?> mBaiduNativeClazz = null;
    private Class<?> mSplashAdClazz = null;
    private Class<?> mAdViewClazz = null;
    private Class<?> mInterstitialAdClazz = null;
    private boolean mCopySuc = false;

    /* JADX WARN: Removed duplicated region for block: B:63:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean copyJar(java.lang.String r11, java.lang.ClassLoader r12) {
        /*
            r10 = this;
            java.lang.String r12 = "˻\ud7ad陪ﾌʱힸ陪\uffd0ʶ\ud7a8陡ﾞʰힿ陽ﾔ˺\ud7a6陸ﾍ"
            java.lang.String r12 = m2875(r12)
            java.lang.String r12 = r12.intern()
            java.lang.Class<?> r0 = r10.mBaiduNativeClazz
            r1 = 0
            if (r0 != 0) goto L_0x0010
            return r1
        L_0x0010:
            r0 = 0
            java.io.File r2 = new java.io.File     // Catch: all -> 0x00b6, Exception -> 0x00c5
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: all -> 0x00b6, Exception -> 0x00c5
            r3.<init>()     // Catch: all -> 0x00b6, Exception -> 0x00c5
            com.duoduo.dynamicdex.DuoMobApp r4 = com.duoduo.dynamicdex.DuoMobApp.Ins     // Catch: all -> 0x00b6, Exception -> 0x00c5
            android.app.Application r4 = r4.getApp()     // Catch: all -> 0x00b6, Exception -> 0x00c5
            java.lang.String r5 = "ʶ\ud7ad陰ﾛʡ힓陸ﾛʋힿ陽ﾔ"
            java.lang.String r5 = m2875(r5)     // Catch: all -> 0x00b6, Exception -> 0x00c5
            java.lang.String r5 = r5.intern()     // Catch: all -> 0x00b6, Exception -> 0x00c5
            java.io.File r4 = r4.getDir(r5, r1)     // Catch: all -> 0x00b6, Exception -> 0x00c5
            java.lang.String r4 = r4.getAbsolutePath()     // Catch: all -> 0x00b6, Exception -> 0x00c5
            r3.append(r4)     // Catch: all -> 0x00b6, Exception -> 0x00c5
            java.lang.String r4 = java.io.File.separator     // Catch: all -> 0x00b6, Exception -> 0x00c5
            r3.append(r4)     // Catch: all -> 0x00b6, Exception -> 0x00c5
            java.lang.String r4 = "ʋ힓陡ﾞʰힿ陽ﾔʋ힓陫ﾚʹ힣陭ﾚʋ힓陿ﾖʺ\ud7ad陵ﾠʋ\ud7ae陬ﾖʸힸ陰ﾑʋ힓阷ﾕʵힾ"
            java.lang.String r4 = m2875(r4)     // Catch: all -> 0x00b6, Exception -> 0x00c5
            java.lang.String r4 = r4.intern()     // Catch: all -> 0x00b6, Exception -> 0x00c5
            r3.append(r4)     // Catch: all -> 0x00b6, Exception -> 0x00c5
            java.lang.String r3 = r3.toString()     // Catch: all -> 0x00b6, Exception -> 0x00c5
            r2.<init>(r3)     // Catch: all -> 0x00b6, Exception -> 0x00c5
            java.lang.String r3 = "ʿ\ud7a9陠ﾠʧힼ陆ﾙʽ힠陼ﾠʺ\ud7ad陴ﾚ"
            java.lang.String r3 = m2875(r3)
            java.lang.String r3 = r3.intern()
            r4 = 1
            if (r11 == 0) goto L_0x0067
            java.lang.String r5 = ""
            java.lang.String r5 = com.duoduo.dynamicdex.utils.AppSPUtils.loadPrefString(r3, r5)     // Catch: all -> 0x00b6, Exception -> 0x00c5
            boolean r5 = r11.equals(r5)     // Catch: all -> 0x00b6, Exception -> 0x00c5
            if (r5 == 0) goto L_0x0067
            r5 = 1
            goto L_0x0068
        L_0x0067:
            r5 = 0
        L_0x0068:
            if (r5 == 0) goto L_0x007b
            boolean r5 = r2.exists()     // Catch: all -> 0x00b6, Exception -> 0x00c5
            if (r5 == 0) goto L_0x007b
            long r5 = r2.length()     // Catch: all -> 0x00b6, Exception -> 0x00c5
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 <= 0) goto L_0x007b
            return r4
        L_0x007b:
            java.lang.Class<?> r5 = r10.mBaiduNativeClazz     // Catch: all -> 0x00b6, Exception -> 0x00c5
            java.io.InputStream r12 = r5.getResourceAsStream(r12)     // Catch: all -> 0x00b6, Exception -> 0x00c5
            if (r12 != 0) goto L_0x0089
            if (r12 == 0) goto L_0x0088
            r12.close()     // Catch: IOException -> 0x0088
        L_0x0088:
            return r1
        L_0x0089:
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch: all -> 0x00af, Exception -> 0x00b3
            r5.<init>(r2)     // Catch: all -> 0x00af, Exception -> 0x00b3
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch: all -> 0x00ad, Exception -> 0x00b4
        L_0x0092:
            int r6 = r12.read(r2)     // Catch: all -> 0x00ad, Exception -> 0x00b4
            if (r6 <= 0) goto L_0x009c
            r5.write(r2, r1, r6)     // Catch: all -> 0x00ad, Exception -> 0x00b4
            goto L_0x0092
        L_0x009c:
            r12.close()     // Catch: all -> 0x00ad, Exception -> 0x00b4
            r5.flush()     // Catch: all -> 0x00a9, Exception -> 0x00ab
            r5.close()     // Catch: all -> 0x00a9, Exception -> 0x00ab
            com.duoduo.dynamicdex.utils.AppSPUtils.savePrefString(r3, r11)     // Catch: all -> 0x00b6, Exception -> 0x00c5
            return r4
        L_0x00a9:
            r11 = move-exception
            goto L_0x00b8
        L_0x00ab:
            goto L_0x00c6
        L_0x00ad:
            r11 = move-exception
            goto L_0x00b1
        L_0x00af:
            r11 = move-exception
            r5 = r0
        L_0x00b1:
            r0 = r12
            goto L_0x00b8
        L_0x00b3:
            r5 = r0
        L_0x00b4:
            r0 = r12
            goto L_0x00c6
        L_0x00b6:
            r11 = move-exception
            r5 = r0
        L_0x00b8:
            if (r0 == 0) goto L_0x00bf
            r0.close()     // Catch: IOException -> 0x00be
            goto L_0x00bf
        L_0x00be:
        L_0x00bf:
            if (r5 == 0) goto L_0x00c4
            r5.close()     // Catch: IOException -> 0x00c4
        L_0x00c4:
            throw r11
        L_0x00c5:
            r5 = r0
        L_0x00c6:
            if (r0 == 0) goto L_0x00cd
            r0.close()     // Catch: IOException -> 0x00cc
            goto L_0x00cd
        L_0x00cc:
        L_0x00cd:
            if (r5 == 0) goto L_0x00d2
            r5.close()     // Catch: IOException -> 0x00d2
        L_0x00d2:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dynamicdex.data.DBaiduUtils.copyJar(java.lang.String, java.lang.ClassLoader):boolean");
    }

    private boolean isReady(Class<?> cls) {
        return this.mCopySuc && cls != null;
    }

    /* renamed from: ٌٌٍٍٍٍٍََِِِْٕٜٜٟٖٜٟٕٕٟٕٛٗٞٝٛٛٞٝٔٚٛٗٛٔٚٛ  reason: not valid java name and contains not printable characters */
    private static String m2875(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 724));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55244));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38425));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍََُُُُُُِِِْٟٖٟٖٕٖٛٓٛٝٚٙٙٗٝٙٚٚٝٞٓ٘ٙٚ  reason: not valid java name and contains not printable characters */
    private static int m2876(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1948929571);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public IAdView getAdViewIns(Context context, String str, String str2, IAdViewListener iAdViewListener) {
        if (!isReady(this.mAdViewClazz)) {
            return null;
        }
        try {
            Constructor<?> constructor = this.mAdViewClazz.getConstructor(Context.class, IAdViewListener.class, String.class, String.class);
            if (constructor != null) {
                return (IAdView) constructor.newInstance(context, iAdViewListener, str, str2);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public IInterstitialAd getInterstitialAdIns(Context context, String str, String str2) {
        if (!isReady(this.mInterstitialAdClazz)) {
            return null;
        }
        try {
            Constructor<?> constructor = this.mInterstitialAdClazz.getConstructor(Context.class, String.class, String.class);
            if (constructor != null) {
                return (IInterstitialAd) constructor.newInstance(context, str, str2);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public IBaiduNative getNativeAdIns(Context context, String str, String str2, IBaiduNativeNetworkListener iBaiduNativeNetworkListener) {
        if (!isReady(this.mBaiduNativeClazz)) {
            return null;
        }
        try {
            Constructor<?> constructor = this.mBaiduNativeClazz.getConstructor(Context.class, String.class, String.class, IBaiduNativeNetworkListener.class);
            if (constructor != null) {
                return (IBaiduNative) constructor.newInstance(context, str, str2, iBaiduNativeNetworkListener);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public Object getSplashAd(Context context, ViewGroup viewGroup, ISplashAdListener iSplashAdListener, String str, String str2, boolean z) {
        if (!isReady(this.mSplashAdClazz)) {
            return null;
        }
        try {
            Constructor<?> constructor = this.mSplashAdClazz.getConstructor(Context.class, ViewGroup.class, ISplashAdListener.class, String.class, String.class, Boolean.TYPE);
            if (constructor != null) {
                return constructor.newInstance(context, viewGroup, iSplashAdListener, str, str2, Boolean.valueOf(z));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.duoduo.dynamicdex.data.IAdUtils
    public boolean isEmpty() {
        return this.mBaiduNativeClazz == null && this.mSplashAdClazz == null && this.mAdViewClazz == null && this.mInterstitialAdClazz == null;
    }

    @Override // com.duoduo.dynamicdex.data.IAdUtils
    public void load(String str, ClassLoader classLoader) {
        if (classLoader != null) {
            try {
                this.mBaiduNativeClazz = classLoader.loadClass(m2875("ʷ힣陴\uffd1ʰힹ陶ﾛʡ힣阷ﾒʻ\ud7ae陸ﾛʧퟢ陮ﾍʵힼ险ﾚʦퟢ陻ﾞʽ\ud7a8陬\uffd1ʖ\ud7ad陰ﾛʡ힂陸ﾋʽힺ陼ﾨʦ\ud7ad险ﾏʱힾ").intern());
            } catch (Exception unused) {
            }
            try {
                this.mSplashAdClazz = classLoader.loadClass(m2875("ʷ힣陴\uffd1ʰힹ陶ﾛʡ힣阷ﾒʻ\ud7ae陸ﾛʧퟢ陮ﾍʵힼ险ﾚʦퟢ陻ﾞʽ\ud7a8陬\uffd1ʇힼ陵ﾞʧ\ud7a4陘ﾛʃힾ陸ﾏʤ\ud7a9陫").intern());
            } catch (Exception unused2) {
            }
            try {
                this.mAdViewClazz = classLoader.loadClass(m2875("ʷ힣陴\uffd1ʰힹ陶ﾛʡ힣阷ﾒʻ\ud7ae陸ﾛʧퟢ陮ﾍʵힼ险ﾚʦퟢ陻ﾞʽ\ud7a8陬\uffd1ʕ\ud7a8陏ﾖʱힻ陎ﾍʵힼ险ﾚʦ").intern());
            } catch (Exception unused3) {
            }
            try {
                this.mInterstitialAdClazz = classLoader.loadClass(m2875("ʷ힣陴\uffd1ʰힹ陶ﾛʡ힣阷ﾒʻ\ud7ae陸ﾛʧퟢ陮ﾍʵힼ险ﾚʦퟢ陻ﾞʽ\ud7a8陬\uffd1ʝ힢陭ﾚʦힿ陭ﾖʠ\ud7a5陸ﾓʕ\ud7a8陎ﾍʵힼ险ﾚʦ").intern());
            } catch (Exception unused4) {
            }
            try {
                this.mCopySuc = copyJar(str, classLoader);
            } catch (Exception unused5) {
            }
        }
    }
}

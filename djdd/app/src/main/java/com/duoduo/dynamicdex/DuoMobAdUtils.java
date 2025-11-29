package com.duoduo.dynamicdex;

import com.duoduo.dynamicdex.DDexLoader;
import com.duoduo.dynamicdex.data.DBaiduUtils;
import com.duoduo.dynamicdex.data.DGdtUtils;
import com.duoduo.dynamicdex.data.DToutiaoUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public enum DuoMobAdUtils {
    Ins;
    
    public static final int ALL_CHANNEL = 3;
    public static final int CHANNEL_BAIDU = 1;
    public static final int CHANNEL_GDT = 2;
    public static final int CHANNEL_TOUTIAO = 4;
    public static final int ERROR_CLASS_NOT_FOUND = -2002;
    public static final int ERROR_FILE_NOT_FOUND = -2001;
    public static final int ERROR_LOAD_CLASS_FAILED = -2006;
    public static final int ERROR_MV_ASSETS_FAILED = -2005;
    public static final int ERROR_MV_BDF_FAILED = -2003;
    public static final int ERROR_ONLINE_NULL = -2004;
    public DBaiduUtils BaiduIns = new DBaiduUtils();
    public DToutiaoUtils ToutiaoIns = new DToutiaoUtils();
    public DGdtUtils GdtIns = new DGdtUtils();
    private String mInnerSdkVer = m2838("悹\udbe5\ue04aﾑ患\udbfc\ue04f").intern();
    private final String VERSION = m2838("惾\udba5\ue011\uffd1惼").intern();

    /* loaded from: classes.dex */
    public class CustomDexLoadListener implements DDexLoader.DexLoadListener {
        private int mChannels;
        private String mJarFile;
        private DuoMobAdPrepareListener mPrepareListener;

        public CustomDexLoadListener(int i2, String str, DuoMobAdPrepareListener duoMobAdPrepareListener) {
            this.mPrepareListener = null;
            this.mChannels = i2;
            this.mJarFile = str;
            this.mPrepareListener = duoMobAdPrepareListener;
        }

        /* renamed from: ًًًًٌَُُِِِّّْٖٖٖٕٖٜٟٟٖٜٜ٘ٞٚٓٝٓٗ٘ٞٗٗ٘ٓٛ٘  reason: not valid java name and contains not printable characters */
        private static int m2839(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-736653532);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍٍَََُّّّْْْٜٟٖٖٖٜٟٟٕٕٔٝٞٙٙ٘ٗٙٙٙٙٙٞ٘ٝٓ  reason: not valid java name and contains not printable characters */
        private static String m2840(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45680));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 37506));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7359));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.duoduo.dynamicdex.DDexLoader.DexLoadListener
        public void loadFailed(int i2) {
            DuoMobAdPrepareListener duoMobAdPrepareListener = this.mPrepareListener;
            if (duoMobAdPrepareListener != null) {
                duoMobAdPrepareListener.loadFailed(i2);
            }
        }

        @Override // com.duoduo.dynamicdex.DDexLoader.DexLoadListener
        public void loaded(ClassLoader classLoader) {
            boolean z;
            if (classLoader == null) {
                this.mPrepareListener.loadFailed(DuoMobAdUtils.ERROR_CLASS_NOT_FOUND);
                return;
            }
            try {
                Class<?> loadClass = classLoader.loadClass(m2840("눓鋭᳒\uffd1눔鋷᳐ﾛ눅鋭\u1c91ﾒ눟鋠᳞ﾛ눃銬\u1cc8ﾍ눑鋲\u1ccfﾚ눂銬\u1cfcﾐ눞鋱\u1ccbﾞ눞鋶\u1ccc").intern());
                Field field = loadClass.getField(m2840("눣鋆᳴ﾠ눦鋇᳭").intern());
                if (field != null) {
                    DuoMobAdUtils.this.mInnerSdkVer = field.get(loadClass).toString();
                }
            } catch (Exception unused) {
            }
            if ((this.mChannels & 1) != 0) {
                DuoMobAdUtils.this.BaiduIns.load(this.mJarFile, classLoader);
                z = (!DuoMobAdUtils.this.BaiduIns.isEmpty()) & true;
            } else {
                z = true;
            }
            if ((this.mChannels & 4) != 0) {
                DuoMobAdUtils.this.ToutiaoIns.load(this.mJarFile, classLoader);
                z &= !DuoMobAdUtils.this.ToutiaoIns.isEmpty();
            }
            if ((this.mChannels & 2) != 0) {
                DuoMobAdUtils.this.GdtIns.load(this.mJarFile, classLoader);
                z &= !DuoMobAdUtils.this.GdtIns.isEmpty();
            }
            if (!z) {
                DuoMobAdPrepareListener duoMobAdPrepareListener = this.mPrepareListener;
                if (duoMobAdPrepareListener != null) {
                    duoMobAdPrepareListener.loadFailed(DuoMobAdUtils.ERROR_LOAD_CLASS_FAILED);
                }
                try {
                    new File(DuoMobApp.Ins.getApp().getDir(m2840("눔鋷᳐ﾠ눚鋣\u1ccd").intern(), 0).getAbsolutePath() + File.separator + this.mJarFile).delete();
                } catch (Exception unused2) {
                }
            } else {
                DuoMobAdPrepareListener duoMobAdPrepareListener2 = this.mPrepareListener;
                if (duoMobAdPrepareListener2 != null) {
                    duoMobAdPrepareListener2.loaded();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public interface DuoMobAdPrepareListener {
        /* renamed from: ًًًًًًٍٍَََُُِِّٖٕٟٜٕٜٟٖٛٔٚٗٝٙٓٝٓٓٝ٘ٗٔٝٝ  reason: not valid java name and contains not printable characters */
        private static int m2841(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1028875800);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌَُِِِْْْْٖٟٜٜٟٟٕٕٖٕ٘ٗٞ٘ٛٙٛٙٓٔ٘٘٘ٔ٘ٔٞٔ  reason: not valid java name and contains not printable characters */
        private static String m2842(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 4556));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48156));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62149));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void loadFailed(int i2);

        void loaded();
    }

    DuoMobAdUtils() {
    }

    private void prepareFromOnline(String str, int i2, String str2, DuoMobAdPrepareListener duoMobAdPrepareListener) {
        if (str != null && str != "") {
            DDexLoader.Ins.load(str, str2, new CustomDexLoadListener(i2, str2, duoMobAdPrepareListener));
        } else if (duoMobAdPrepareListener != null) {
            duoMobAdPrepareListener.loadFailed(ERROR_ONLINE_NULL);
        }
    }

    /* renamed from: ًًًًٌٌٍََُُُُِِْٖٟٜٜٕٞٗٔٓٞٝٙٔٛٞٓٗٛٞٓٗٚٗٚ  reason: not valid java name and contains not printable characters */
    private static int m2837(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-583166312);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍُُُُْْْْْٖٖٖٜٕٕٝٞٓٙٗٓٚٞٔٗ٘٘ٝٙٓٓٗٔٗ  reason: not valid java name and contains not printable characters */
    private static String m2838(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24780));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 56203));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57377));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String getJarVer() {
        return this.mInnerSdkVer;
    }

    public String getVer() {
        return m2838("惾\udba5\ue011\uffd1惼").intern();
    }

    public void prepare(int i2, String str, DuoMobAdPrepareListener duoMobAdPrepareListener) {
        DDexLoader.Ins.loadFmStorage(str, new CustomDexLoadListener(i2, new File(str).getName(), duoMobAdPrepareListener));
    }

    public void prepareFmAssert(String str, String str2, DuoMobAdPrepareListener duoMobAdPrepareListener) {
        prepareFmAssert(3, str, str2, duoMobAdPrepareListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void prepareFmAssert(int r11, java.lang.String r12, java.lang.String r13, com.duoduo.dynamicdex.DuoMobAdUtils.DuoMobAdPrepareListener r14) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.dynamicdex.DuoMobAdUtils.prepareFmAssert(int, java.lang.String, java.lang.String, com.duoduo.dynamicdex.DuoMobAdUtils$DuoMobAdPrepareListener):void");
    }
}

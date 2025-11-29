package com.duoduo.dynamicdex;

import android.os.AsyncTask;
import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import d.g.a.a.a;
import dalvik.system.DexClassLoader;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.net.URL;

/* loaded from: classes.dex */
public enum DDexLoader {
    Ins;
    
    public static final int ERROR_CANT_REJECT = -1001;
    public static final int ERROR_CLASS_NOT_FOUND = -1005;
    public static final int ERROR_DEX_UNKONWN = -1006;
    public static final int ERROR_ILLEGAL_ACCESS = -1004;
    public static final int ERROR_ILLEGAL_ARGUMENT = -1002;
    public static final int ERROR_NO_SUCH_FILED = -1003;
    private static final String TAG = "DDexLoader";

    /* loaded from: classes.dex */
    public interface DexLoadListener {
        /* renamed from: ًًًٌٌٌََََُُِْْٖٜٜٖٛٝٝٔٛ٘ٔٚٓٝٛٝٙٗٞٚٙٓٔٝٝ  reason: not valid java name and contains not printable characters */
        private static int m2833(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1105190429);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٍٍَََُِٟٜٕٜٖٖٓٞٞٚٛٗٞ٘ٔٓٙٔٔٓٚ٘ٛٞٝٗٛٞ  reason: not valid java name and contains not printable characters */
        private static String m2834(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 12397));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 52355));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43328));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void loadFailed(int i2);

        void loaded(ClassLoader classLoader);
    }

    private static Object combineArray(Object obj, Object obj2) {
        Class<?> componentType = obj.getClass().getComponentType();
        int length = Array.getLength(obj);
        int length2 = Array.getLength(obj2) + length;
        Object newInstance = Array.newInstance(componentType, length2);
        for (int i2 = 0; i2 < length2; i2++) {
            if (i2 < length) {
                Array.set(newInstance, i2, Array.get(obj, i2));
            } else {
                Array.set(newInstance, i2, Array.get(obj2, i2 - length));
            }
        }
        return newInstance;
    }

    private void download(String str, String str2, final DexLoadListener dexLoadListener) {
        if (str == null || str2 == null) {
            Log.e(m2830("辺\uf6ff愑ﾇ農\uf6d4愕ﾛ辛\uf6c9").intern(), m2830("辚\uf6d4愃ﾑ辒\uf6d4愕ﾛ迖\uf6de愆ﾍ辑\uf6c9慝ￅ辋\uf6c9愘\uffdf辘\uf6d2愘ﾚ辮\uf6da愀ﾗ连\uf6d5愁ﾓ辒").intern());
            if (dexLoadListener != null) {
                dexLoadListener.loadFailed(-1002);
                return;
            }
            return;
        }
        new AsyncTask<String, String, String>() { // from class: com.duoduo.dynamicdex.DDexLoader.1
            /* renamed from: ٍََََِّٖٟٟٖٟٖٕ٘ٚٓٞ٘٘ٗٗٙٓٛٛٙٛ٘٘٘ٔٓٔٙٓٚٞٙٚ  reason: not valid java name and contains not printable characters */
            private static String m2831(String str3) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str3.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 47912));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 34241));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 40298));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٍٍٍَََُِّّّْْٕٜٜٜٖٙٝ٘ٝٛٝٙٙٝٔٞٛٙ٘٘ٔ٘ٝٙ  reason: not valid java name and contains not printable characters */
            private static int m2832(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-2125551521);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            public String getFilePath(String str3) {
                int lastIndexOf;
                if (str3 == null || (lastIndexOf = str3.lastIndexOf(File.separator)) == -1) {
                    return "";
                }
                return str3.substring(0, lastIndexOf);
            }

            public boolean moveFile(String str3, String str4) {
                if (!(str3 == null || str4 == null)) {
                    File file = new File(str3);
                    if (file.exists() && file.isFile()) {
                        File file2 = new File(getFilePath(str4));
                        if (!file2.exists()) {
                            file2.mkdirs();
                        }
                        return file.renameTo(new File(str4));
                    }
                }
                return false;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public String doInBackground(String... strArr) {
                try {
                    URL url = new URL(strArr[0]);
                    url.openConnection().connect();
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(url.openStream(), a.DEFAULT_SOCKET_BUFFER_SIZE);
                    String str3 = strArr[1] + m2831("묆薵鴇ﾏ").intern();
                    File file = new File(str3);
                    if (file.exists()) {
                        file.delete();
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(str3);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = bufferedInputStream.read(bArr);
                        if (read != -1) {
                            fileOutputStream.write(bArr, 0, read);
                        } else {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            bufferedInputStream.close();
                            moveFile(str3, strArr[1]);
                            return strArr[1];
                        }
                    }
                } catch (Exception e2) {
                    Log.e(m2831("뭭薳鴘ﾐ뭚藻鵊").intern(), e2.getMessage());
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            public void onPostExecute(String str3) {
                if (str3 != null && str3 != "") {
                    DDexLoader.this.loadFmStorage(str3, dexLoadListener);
                }
            }
        }.execute(str, str2);
    }

    private static Object getDexElements(Object obj) throws IllegalArgumentException, NoSuchFieldException, IllegalAccessException {
        return getField(obj, obj.getClass(), m2830("辚\uf6de愌ﾺ辒\uf6de愙ﾚ辐\uf6cf愇").intern());
    }

    private static Object getField(Object obj, Class<?> cls, String str) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    private static Object getPathList(Object obj) throws IllegalArgumentException, NoSuchFieldException, IllegalAccessException, ClassNotFoundException {
        return getField(obj, Class.forName(m2830("辚\uf6da愘ﾉ辗\uf6d0慚ﾌ辇\uf6c8愀ﾚ输\uf695愶ﾞ辍\uf6de愰ﾚ辆\uf6f8愘ﾞ辍\uf6c8愸ﾐ辟\uf6df愑ﾍ").intern()), m2830("辎\uf6da愀ﾗ農\uf6d2愇ﾋ").intern());
    }

    private static void setField(Object obj, Class<?> cls, String str, Object obj2) throws NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
        Field declaredField = cls.getDeclaredField(str);
        declaredField.setAccessible(true);
        declaredField.set(obj, obj2);
    }

    /* renamed from: ًٌٍٍٍٍَََُِِّّْْْْٕٟٟٟٖٖٕٛٞٗ٘ٞٙٓٝٗٛٙٔٚٔٓ  reason: not valid java name and contains not printable characters */
    private static int m2829(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 90870834;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍََُُُِِّّّٖٟٖٜٜٟٟٗ٘٘ٙٓٗٗٝ٘ٞٝٛٙ٘ٝ٘ٛ٘ٓ  reason: not valid java name and contains not printable characters */
    private static String m2830(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36862));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63163));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 24948));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void load(String str, String str2, DexLoadListener dexLoadListener) {
        String str3 = DuoMobApp.Ins.getApp().getDir(m2830("辚\uf6ce愛ﾠ辔\uf6da愆").intern(), 0).getAbsolutePath() + File.separator + str2;
        if (str3 == null || !new File(str3).exists()) {
            download(str, str3, dexLoadListener);
        } else {
            loadFmStorage(str3, dexLoadListener);
        }
    }

    public void loadFmStorage(String str, DexLoadListener dexLoadListener) {
        File file = new File(str);
        File dir = DuoMobApp.Ins.getApp().getDir(m2830("辚\uf6de愌").intern(), 0);
        try {
            ClassLoader classLoader = DuoMobApp.Ins.getApp().getClassLoader();
            DexClassLoader dexClassLoader = new DexClassLoader(file.getAbsolutePath(), dir.getAbsolutePath(), null, classLoader);
            Object combineArray = combineArray(getDexElements(getPathList(dexClassLoader)), getDexElements(getPathList(classLoader)));
            Object pathList = getPathList(classLoader);
            setField(pathList, pathList.getClass(), m2830("辚\uf6de愌ﾺ辒\uf6de愙ﾚ辐\uf6cf愇").intern(), combineArray);
            if (dexLoadListener != null) {
                dexLoadListener.loaded(dexClassLoader);
            }
        } catch (ClassNotFoundException unused) {
            if (dexLoadListener != null) {
                dexLoadListener.loadFailed(ERROR_CLASS_NOT_FOUND);
            }
        } catch (IllegalAccessException unused2) {
            if (dexLoadListener != null) {
                dexLoadListener.loadFailed(ERROR_ILLEGAL_ACCESS);
            }
        } catch (IllegalArgumentException unused3) {
            if (dexLoadListener != null) {
                dexLoadListener.loadFailed(-1002);
            }
        } catch (NoSuchFieldException unused4) {
            if (dexLoadListener != null) {
                dexLoadListener.loadFailed(ERROR_NO_SUCH_FILED);
            }
        } catch (Exception unused5) {
            if (dexLoadListener != null) {
                dexLoadListener.loadFailed(ERROR_DEX_UNKONWN);
            }
        }
    }
}

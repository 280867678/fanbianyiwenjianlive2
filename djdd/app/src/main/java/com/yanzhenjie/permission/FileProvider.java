package com.yanzhenjie.permission;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class FileProvider extends ContentProvider {

    /* renamed from: c  reason: collision with root package name */
    private static final String f6102c = "android.support.FILE_PROVIDER_PATHS";

    /* renamed from: d  reason: collision with root package name */
    private static final String f6103d = "root-path";

    /* renamed from: e  reason: collision with root package name */
    private static final String f6104e = "files-path";

    /* renamed from: f  reason: collision with root package name */
    private static final String f6105f = "cache-path";

    /* renamed from: g  reason: collision with root package name */
    private static final String f6106g = "external-path";

    /* renamed from: h  reason: collision with root package name */
    private static final String f6107h = "external-files-path";

    /* renamed from: i  reason: collision with root package name */
    private static final String f6108i = "external-cache-path";

    /* renamed from: j  reason: collision with root package name */
    private static final String f6109j = "external-media-path";

    /* renamed from: k  reason: collision with root package name */
    private static final String f6110k = "name";
    private static final String l = "path";

    /* renamed from: a  reason: collision with root package name */
    private a f6111a;

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f6101b = {m5360("躘턅혗ﾌ躷턍혟ﾆ躘턏혟ﾒ躢").intern(), m5360("躘턒혗ﾅ躢").intern()};
    private static final File m = new File(m5360("軨").intern());
    private static final HashMap<String, a> n = new HashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًًٌٌٌََُُُُِِِْْْٖٟٕٜٕٖٜٝٛٛٛٓ٘ٗ٘ٗٞٙٚٓٔ  reason: not valid java name and contains not printable characters */
        private static String m5362(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61617));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 25472));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7390));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍََُِّّْْْْْٖٜٖٕٕٜٜٖٚٙٔٚٗٝٗٗٗٛٗٞٓٞٝ  reason: not valid java name and contains not printable characters */
        private static int m5363(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-200595771);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        Uri a(File file);

        File a(Uri uri);
    }

    public static Uri a(Context context, String str, File file) {
        return b(context, str).a(file);
    }

    private static a b(Context context, String str) {
        a aVar;
        synchronized (n) {
            aVar = n.get(str);
            if (aVar == null) {
                try {
                    aVar = c(context, str);
                    n.put(str, aVar);
                } catch (IOException e2) {
                    throw new IllegalArgumentException(m5360("躁턀혗ﾓ躢턅홞ﾋ躨텁혎ﾞ躵턒혛\uffdf躦턏혚ﾍ躨턈혚\uffd1躴턔혎ﾏ躨턓혊\uffd1躁턨혲ﾺ躘턱혬ﾰ躑턨혺ﾺ躕턾혮ﾾ躓턩혭\uffdf躪턄혊ﾞ軪턅혟ﾋ躦").intern(), e2);
                } catch (XmlPullParserException e3) {
                    throw new IllegalArgumentException(m5360("躁턀혗ﾓ躢턅홞ﾋ躨텁혎ﾞ躵턒혛\uffdf躦턏혚ﾍ躨턈혚\uffd1躴턔혎ﾏ躨턓혊\uffd1躁턨혲ﾺ躘턱혬ﾰ躑턨혺ﾺ躕턾혮ﾾ躓턩혭\uffdf躪턄혊ﾞ軪턅혟ﾋ躦").intern(), e3);
                }
            }
        }
        return aVar;
    }

    private static a c(Context context, String str) throws IOException, XmlPullParserException {
        b bVar = new b(str);
        XmlResourceParser loadXmlMetaData = context.getPackageManager().resolveContentProvider(str, e.a.a.c.b.FILTER_TYPE_DUPLICATE_MERGE).loadXmlMetaData(context.getPackageManager(), m5360("躦턏혚ﾍ躨턈혚\uffd1躴턔혎ﾏ躨턓혊\uffd1躁턨혲ﾺ躘턱혬ﾰ躑턨혺ﾺ躕턾혮ﾾ躓턩혭").intern());
        if (loadXmlMetaData != null) {
            while (true) {
                int next = loadXmlMetaData.next();
                if (next == 1) {
                    return bVar;
                }
                if (next == 2) {
                    String name = loadXmlMetaData.getName();
                    File file = null;
                    String attributeValue = loadXmlMetaData.getAttributeValue(null, m5360("躩턀혓ﾚ").intern());
                    String attributeValue2 = loadXmlMetaData.getAttributeValue(null, m5360("躷턀혊ﾗ").intern());
                    if (m5360("躵턎협ﾋ軪턑혟ﾋ躯").intern().equals(name)) {
                        file = m;
                    } else if (m5360("躡턈혒ﾚ躴테혎ﾞ躳턉").intern().equals(name)) {
                        file = context.getFilesDir();
                    } else if (m5360("躤턀혝ﾗ躢테혎ﾞ躳턉").intern().equals(name)) {
                        file = context.getCacheDir();
                    } else if (m5360("躢턙혊ﾚ躵턏혟ﾓ軪턑혟ﾋ躯").intern().equals(name)) {
                        file = Environment.getExternalStorageDirectory();
                    } else if (m5360("躢턙혊ﾚ躵턏혟ﾓ軪턇혗ﾓ躢턒홓ﾏ躦턕혖").intern().equals(name)) {
                        File[] a2 = a(context, (String) null);
                        if (a2.length > 0) {
                            file = a2[0];
                        }
                    } else if (m5360("躢턙혊ﾚ躵턏혟ﾓ軪턂혟ﾜ躯턄홓ﾏ躦턕혖").intern().equals(name)) {
                        File[] a3 = a(context);
                        if (a3.length > 0) {
                            file = a3[0];
                        }
                    } else if (Build.VERSION.SDK_INT >= 21 && m5360("躢턙혊ﾚ躵턏혟ﾓ軪턌혛ﾛ躮턀홓ﾏ躦턕혖").intern().equals(name)) {
                        File[] externalMediaDirs = context.getExternalMediaDirs();
                        if (externalMediaDirs.length > 0) {
                            file = externalMediaDirs[0];
                        }
                    }
                    if (file != null) {
                        bVar.a(attributeValue, a(file, attributeValue2));
                    }
                }
            }
        } else {
            throw new IllegalArgumentException(m5360("躊턈혍ﾌ躮턏혙\uffdf躦턏혚ﾍ躨턈혚\uffd1躴턔혎ﾏ躨턓혊\uffd1躁턨혲ﾺ躘턱혬ﾰ躑턨혺ﾺ躕턾혮ﾾ躓턩혭\uffdf躪턄혊ﾞ軪턅혟ﾋ躦").intern());
        }
    }

    /* renamed from: ًًًًًٌٍٍَُُِِٖٖٕٟٕٜٕٕٟٜٚٙٔٙٝٗٗٚٓٗٞٛٓٛٝٝٓ  reason: not valid java name and contains not printable characters */
    private static String m5360(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36551));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 53601));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54910));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٍٍٍََََُُُُِّٖٕٖٟٕٖٕٖٔٛٛ٘ٛٓٓٗٝٓٔٚٛٔٗ٘ٛٛ  reason: not valid java name and contains not printable characters */
    private static int m5361(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 569015174;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException(m5360("躗턓협ﾉ躮턅혛ﾍ軧턌혋ﾌ躳텁혐ﾐ躳텁혜ﾚ軧턄혆ﾏ躨턓혊ﾚ躣").intern());
        } else if (providerInfo.grantUriPermissions) {
            this.f6111a = b(context, providerInfo.authority);
        } else {
            throw new SecurityException(m5360("躗턓협ﾉ躮턅혛ﾍ軧턌혋ﾌ躳텁혙ﾍ躦턏혊\uffdf躲턓혗\uffdf躷턄혌ﾒ躮턒혍ﾖ躨턏혍").intern());
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return this.f6111a.a(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File a2 = this.f6111a.a(uri);
        int lastIndexOf = a2.getName().lastIndexOf(46);
        if (lastIndexOf >= 0) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(a2.getName().substring(lastIndexOf + 1));
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        return m5360("躦턑혎ﾓ躮턂혟ﾋ躮턎혐\uffd0躨턂혊ﾚ躳테혍ﾋ躵턄혟ﾒ").intern();
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException(m5360("躉턎홞ﾚ躿턕혛ﾍ躩턀혒\uffdf躮턏혍ﾚ躵턕혍").intern());
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        return ParcelFileDescriptor.open(this.f6111a.a(uri), a(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        File a2 = this.f6111a.a(uri);
        if (strArr == null) {
            strArr = f6101b;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i2 = 0;
        for (String str3 : strArr) {
            String intern = m5360("躘턅혗ﾌ躷턍혟ﾆ躘턏혟ﾒ躢").intern();
            if (intern.equals(str3)) {
                strArr3[i2] = intern;
                i2++;
                objArr[i2] = a2.getName();
            } else {
                String intern2 = m5360("躘턒혗ﾅ躢").intern();
                if (intern2.equals(str3)) {
                    strArr3[i2] = intern2;
                    i2++;
                    objArr[i2] = Long.valueOf(a2.length());
                }
            }
        }
        String[] a3 = a(strArr3, i2);
        Object[] a4 = a(objArr, i2);
        MatrixCursor matrixCursor = new MatrixCursor(a3, 1);
        matrixCursor.addRow(a4);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException(m5360("躉턎홞ﾚ躿턕혛ﾍ躩턀혒\uffdf躲턑혚ﾞ躳턄혍").intern());
    }

    private static int a(String str) {
        if (m5360("躵").intern().equals(str)) {
            return 268435456;
        }
        if (m5360("躰").intern().equals(str) || m5360("躰턕").intern().equals(str)) {
            return 738197504;
        }
        if (m5360("躰턀").intern().equals(str)) {
            return 704643072;
        }
        if (m5360("躵턖").intern().equals(str)) {
            return 939524096;
        }
        if (m5360("躵턖혊").intern().equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException(m5360("躎턏혈ﾞ身턈혚\uffdf躪턎혚ﾚ軽텁").intern() + str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b implements a {

        /* renamed from: a  reason: collision with root package name */
        private final String f6112a;

        /* renamed from: b  reason: collision with root package name */
        private final HashMap<String, File> f6113b = new HashMap<>();

        b(String str) {
            this.f6112a = str;
        }

        /* renamed from: ًًٍََََُُْْْٜٟٟٖٖٟٟٖٗٛٔٗٛٔٓٝٙٛٛٔٝٝٙٞٓ٘ٝٝ  reason: not valid java name and contains not printable characters */
        private static int m5364(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 710833803;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٌٌٍٍٍُُِِِّْٟٖٟٕ٘ٚٓٚ٘ٗٝٙ٘ٚٞٞٙٛٚٝٙ٘ٙ  reason: not valid java name and contains not printable characters */
        private static String m5365(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24684));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 16615));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 62136));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        void a(String str, File file) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    this.f6113b.put(str, file.getCanonicalFile());
                } catch (IOException e2) {
                    throw new IllegalArgumentException(m5365("怪䂆\uf2d1ﾓ怉䂃\uf298ﾋ怃䃇\uf2caﾚ怟䂈\uf2d4ﾉ怉䃇\uf2dbﾞ怂䂈\uf2d6ﾖ怏䂆\uf2d4\uffdf怜䂆\uf2ccﾗ恌䂁\uf2d7ﾍ恌").intern() + file, e2);
                }
            } else {
                throw new IllegalArgumentException(m5365("怢䂆\uf2d5ﾚ恌䂊\uf2cdﾌ怘䃇\uf2d6ﾐ怘䃇\uf2daﾚ恌䂂\uf2d5ﾏ怘䂞").intern());
            }
        }

        @Override // com.yanzhenjie.permission.FileProvider.a
        public Uri a(File file) {
            String str;
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry<String, File> entry = null;
                Iterator<Map.Entry<String, File>> it = this.f6113b.entrySet().iterator();
                while (true) {
                    boolean z = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, File> next = it.next();
                    String path = next.getValue().getPath();
                    if (entry != null && path.length() <= entry.getValue().getPath().length()) {
                        z = false;
                    }
                    if (canonicalPath.startsWith(path) && z) {
                        entry = next;
                    }
                }
                if (entry != null) {
                    String path2 = entry.getValue().getPath();
                    String intern = m5365("恃").intern();
                    if (path2.endsWith(intern)) {
                        str = canonicalPath.substring(path2.length());
                    } else {
                        str = canonicalPath.substring(path2.length() + 1);
                    }
                    return new Uri.Builder().scheme(m5365("怏䂈\uf2d6ﾋ怉䂉\uf2cc").intern()).authority(this.f6112a).encodedPath(Uri.encode(entry.getKey()) + '/' + Uri.encode(str, intern)).build();
                }
                throw new IllegalArgumentException(m5365("怪䂆\uf2d1ﾓ怉䂃\uf298ﾋ怃䃇\uf2deﾖ怂䂃\uf298ﾜ怃䂉\uf2deﾖ怋䂒\uf2caﾚ怈䃇\uf2caﾐ怃䂓\uf298ﾋ怄䂆\uf2cc\uffdf怏䂈\uf2d6ﾋ怍䂎\uf2d6ﾌ恌").intern() + canonicalPath);
            } catch (IOException unused) {
                throw new IllegalArgumentException(m5365("怪䂆\uf2d1ﾓ怉䂃\uf298ﾋ怃䃇\uf2caﾚ怟䂈\uf2d4ﾉ怉䃇\uf2dbﾞ怂䂈\uf2d6ﾖ怏䂆\uf2d4\uffdf怜䂆\uf2ccﾗ恌䂁\uf2d7ﾍ恌").intern() + file);
            }
        }

        @Override // com.yanzhenjie.permission.FileProvider.a
        public File a(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int indexOf = encodedPath.indexOf(47, 1);
            String decode = Uri.decode(encodedPath.substring(1, indexOf));
            String decode2 = Uri.decode(encodedPath.substring(indexOf + 1));
            File file = this.f6113b.get(decode);
            if (file != null) {
                File file2 = new File(file, decode2);
                try {
                    File canonicalFile = file2.getCanonicalFile();
                    if (canonicalFile.getPath().startsWith(file.getPath())) {
                        return canonicalFile;
                    }
                    throw new SecurityException(m5365("怾䂂\uf2cbﾐ怀䂑\uf2ddﾛ恌䂗\uf2d9ﾋ怄䃇\uf2d2ﾊ态䂗\uf2ddﾛ恌䂅\uf2ddﾆ怃䂉\uf2dc\uffdf怏䂈\uf2d6ﾙ怅䂀\uf2cdﾍ怉䂃\uf298ﾍ怃䂈\uf2cc").intern());
                } catch (IOException unused) {
                    throw new IllegalArgumentException(m5365("怪䂆\uf2d1ﾓ怉䂃\uf298ﾋ怃䃇\uf2caﾚ怟䂈\uf2d4ﾉ怉䃇\uf2dbﾞ怂䂈\uf2d6ﾖ怏䂆\uf2d4\uffdf怜䂆\uf2ccﾗ恌䂁\uf2d7ﾍ恌").intern() + file2);
                }
            } else {
                throw new IllegalArgumentException(m5365("怹䂉\uf2d9ﾝ怀䂂\uf298ﾋ怃䃇\uf2deﾖ怂䂃\uf298ﾜ怃䂉\uf2deﾖ怋䂒\uf2caﾚ怈䃇\uf2caﾐ怃䂓\uf298ﾙ怃䂕\uf298").intern() + uri);
            }
        }
    }

    private static File a(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    private static String[] a(String[] strArr, int i2) {
        String[] strArr2 = new String[i2];
        System.arraycopy(strArr, 0, strArr2, 0, i2);
        return strArr2;
    }

    private static Object[] a(Object[] objArr, int i2) {
        Object[] objArr2 = new Object[i2];
        System.arraycopy(objArr, 0, objArr2, 0, i2);
        return objArr2;
    }

    private static File[] a(Context context, String str) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalFilesDirs(str) : new File[]{context.getExternalFilesDir(str)};
    }

    public static File[] a(Context context) {
        return Build.VERSION.SDK_INT >= 19 ? context.getExternalCacheDirs() : new File[]{context.getExternalCacheDir()};
    }
}

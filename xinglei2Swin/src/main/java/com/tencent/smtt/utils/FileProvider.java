package com.tencent.smtt.utils;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import com.amazonaws.services.s3.util.Mimetypes;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

public class FileProvider extends ContentProvider {
    private static final String[] a = new String[]{"_display_name", "_size"};
    private static final File b = new File("/");
    private static HashMap<String, a> c = new HashMap();
    private a d;

    interface a {
        Uri a(File file);

        File a(Uri uri);
    }

    static class b implements a {
        private final String a;
        private final HashMap<String, File> b = new HashMap();

        public b(String str) {
            this.a = str;
        }

        public android.net.Uri a(java.io.File r6) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r5 = this;
            r6 = r6.getCanonicalPath();	 Catch:{ IOException -> 0x00b5 }
            r0 = 0;
            r1 = r5.b;
            r1 = r1.entrySet();
            r1 = r1.iterator();
        L_0x000f:
            r2 = r1.hasNext();
            if (r2 == 0) goto L_0x0043;
        L_0x0015:
            r2 = r1.next();
            r2 = (java.util.Map.Entry) r2;
            r3 = r2.getValue();
            r3 = (java.io.File) r3;
            r3 = r3.getPath();
            r4 = r6.startsWith(r3);
            if (r4 == 0) goto L_0x000f;
        L_0x002b:
            if (r0 == 0) goto L_0x0041;
        L_0x002d:
            r3 = r3.length();
            r4 = r0.getValue();
            r4 = (java.io.File) r4;
            r4 = r4.getPath();
            r4 = r4.length();
            if (r3 <= r4) goto L_0x000f;
        L_0x0041:
            r0 = r2;
            goto L_0x000f;
        L_0x0043:
            if (r0 == 0) goto L_0x009e;
        L_0x0045:
            r1 = r0.getValue();
            r1 = (java.io.File) r1;
            r1 = r1.getPath();
            r2 = "/";
            r3 = r1.endsWith(r2);
            r1 = r1.length();
            if (r3 == 0) goto L_0x005c;
        L_0x005b:
            goto L_0x005e;
        L_0x005c:
            r1 = r1 + 1;
        L_0x005e:
            r6 = r6.substring(r1);
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r0 = r0.getKey();
            r0 = (java.lang.String) r0;
            r0 = android.net.Uri.encode(r0);
            r1.append(r0);
            r0 = 47;
            r1.append(r0);
            r6 = android.net.Uri.encode(r6, r2);
            r1.append(r6);
            r6 = r1.toString();
            r0 = new android.net.Uri$Builder;
            r0.<init>();
            r1 = "content";
            r0 = r0.scheme(r1);
            r1 = r5.a;
            r0 = r0.authority(r1);
            r6 = r0.encodedPath(r6);
            r6 = r6.build();
            return r6;
        L_0x009e:
            r0 = new java.lang.IllegalArgumentException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "Failed to find configured root that contains ";
            r1.append(r2);
            r1.append(r6);
            r6 = r1.toString();
            r0.<init>(r6);
            throw r0;
        L_0x00b5:
            r0 = new java.lang.IllegalArgumentException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "Failed to resolve canonical path for ";
            r1.append(r2);
            r1.append(r6);
            r6 = r1.toString();
            r0.<init>(r6);
            goto L_0x00cd;
        L_0x00cc:
            throw r0;
        L_0x00cd:
            goto L_0x00cc;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.FileProvider.b.a(java.io.File):android.net.Uri");
        }

        public java.io.File a(android.net.Uri r5) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r4 = this;
            r0 = r5.getEncodedPath();
            r1 = 1;
            r2 = 47;
            r2 = r0.indexOf(r2, r1);
            r3 = r0.substring(r1, r2);
            r3 = android.net.Uri.decode(r3);
            r2 = r2 + r1;
            r0 = r0.substring(r2);
            r0 = android.net.Uri.decode(r0);
            r1 = r4.b;
            r1 = r1.get(r3);
            r1 = (java.io.File) r1;
            if (r1 == 0) goto L_0x005d;
        L_0x0026:
            r5 = new java.io.File;
            r5.<init>(r1, r0);
            r5 = r5.getCanonicalFile();	 Catch:{ IOException -> 0x0046 }
            r0 = r5.getPath();
            r1 = r1.getPath();
            r0 = r0.startsWith(r1);
            if (r0 == 0) goto L_0x003e;
        L_0x003d:
            return r5;
        L_0x003e:
            r5 = new java.lang.SecurityException;
            r0 = "Resolved path jumped beyond configured root";
            r5.<init>(r0);
            throw r5;
        L_0x0046:
            r0 = new java.lang.IllegalArgumentException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "Failed to resolve canonical path for ";
            r1.append(r2);
            r1.append(r5);
            r5 = r1.toString();
            r0.<init>(r5);
            throw r0;
        L_0x005d:
            r0 = new java.lang.IllegalArgumentException;
            r1 = new java.lang.StringBuilder;
            r1.<init>();
            r2 = "Unable to find configured root for ";
            r1.append(r2);
            r1.append(r5);
            r5 = r1.toString();
            r0.<init>(r5);
            throw r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.utils.FileProvider.b.a(android.net.Uri):java.io.File");
        }

        public void a(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Name must not be empty");
            }
            Object canonicalFile;
            try {
                canonicalFile = file.getCanonicalFile();
                this.b.put(str, canonicalFile);
            } catch (Throwable e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to resolve canonical path for ");
                stringBuilder.append(canonicalFile);
                throw new IllegalArgumentException(stringBuilder.toString(), e);
            }
        }
    }

    private static int a(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if (!"w".equals(str)) {
            if (!"wt".equals(str)) {
                if ("wa".equals(str)) {
                    return 704643072;
                }
                if ("rw".equals(str)) {
                    return 939524096;
                }
                if ("rwt".equals(str)) {
                    return 1006632960;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid mode: ");
                stringBuilder.append(str);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return 738197504;
    }

    static Uri a(Context context, File file) {
        String str = "androidx.core.content.FileProvider";
        if (VERSION.SDK_INT < 24) {
            return null;
        }
        CharSequence charSequence;
        try {
            charSequence = context.getPackageManager().getProviderInfo(new ComponentName(context.getPackageName(), str), 0).authority;
        } catch (Exception e) {
            e.printStackTrace();
            charSequence = "";
        }
        if (TextUtils.isEmpty(charSequence)) {
            return null;
        }
        try {
            Class cls = Class.forName(str);
            if (cls == null) {
                return null;
            }
            Method declaredMethod = cls.getDeclaredMethod("getUriForFile", new Class[]{Context.class, String.class, File.class});
            if (declaredMethod == null) {
                return null;
            }
            Object invoke = declaredMethod.invoke(null, new Object[]{context, charSequence, file});
            return invoke instanceof Uri ? (Uri) invoke : null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Uri a(Context context, String str) {
        Uri uri = null;
        if (!(context == null || context.getApplicationContext() == null)) {
            if (TbsConfig.APP_QQ.equals(context.getApplicationContext().getApplicationInfo().packageName)) {
                try {
                    return (Uri) i.a(Class.forName("com.tencent.mobileqq.utils.kapalaiadapter.FileProvider7Helper"), "getUriForFile", new Class[]{Context.class, File.class}, context, new File(str));
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }
        if (context != null && context.getApplicationInfo().targetSdkVersion >= 24 && VERSION.SDK_INT >= 24) {
            uri = a(context, new File(str));
            if (uri == null && QbSdk.checkContentProviderPrivilage(context)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(context.getApplicationInfo().packageName);
                stringBuilder.append(".provider");
                uri = a(context, stringBuilder.toString(), new File(str));
            }
        }
        if (uri == null) {
            try {
                uri = Uri.fromFile(new File(str));
            } catch (Exception e2) {
                e2.printStackTrace();
                Log.e("FileProvider", "create uri failed,please check again");
            }
        }
        return uri;
    }

    public static Uri a(Context context, String str, File file) {
        return b(context, str).a(file);
    }

    private static File a(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    private static Object[] a(Object[] objArr, int i) {
        Object obj = new Object[i];
        System.arraycopy(objArr, 0, obj, 0, i);
        return obj;
    }

    private static String[] a(String[] strArr, int i) {
        Object obj = new String[i];
        System.arraycopy(strArr, 0, obj, 0, i);
        return obj;
    }

    private static a b(Context context, String str) {
        a aVar;
        synchronized (c) {
            aVar = (a) c.get(str);
            if (aVar == null) {
                try {
                    aVar = c(context, str);
                    c.put(str, aVar);
                } catch (Throwable e) {
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e);
                } catch (Throwable e2) {
                    throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e2);
                }
            }
        }
        return aVar;
    }

    private static a c(Context context, String str) throws IOException, XmlPullParserException {
        a bVar = new b(str);
        ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider(str, 128);
        if (resolveContentProvider != null) {
            XmlResourceParser loadXmlMetaData = resolveContentProvider.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
            if (loadXmlMetaData != null) {
                while (true) {
                    int next = loadXmlMetaData.next();
                    if (next == 1) {
                        return bVar;
                    }
                    if (next == 2) {
                        String name = loadXmlMetaData.getName();
                        File file = null;
                        String attributeValue = loadXmlMetaData.getAttributeValue(null, "name");
                        String attributeValue2 = loadXmlMetaData.getAttributeValue(null, "path");
                        if ("root-path".equals(name)) {
                            file = a(b, attributeValue2);
                        } else if ("files-path".equals(name)) {
                            file = a(context.getFilesDir(), attributeValue2);
                        } else if ("cache-path".equals(name)) {
                            file = a(context.getCacheDir(), attributeValue2);
                        } else if ("external-path".equals(name)) {
                            file = a(Environment.getExternalStorageDirectory(), attributeValue2);
                        }
                        if (file != null) {
                            bVar.a(attributeValue, file);
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
            }
        }
        throw new RuntimeException("Must declare com.tencent.smtt.utils.FileProvider in AndroidManifest above Android 7.0,please view document in x5.tencent.com");
    }

    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        } else if (providerInfo.grantUriPermissions) {
            this.d = b(context, providerInfo.authority);
        } else {
            throw new SecurityException("Provider must grant uri permissions");
        }
    }

    public int delete(Uri uri, String str, String[] strArr) {
        return this.d.a(uri).delete();
    }

    public String getType(Uri uri) {
        File a = this.d.a(uri);
        int lastIndexOf = a.getName().lastIndexOf(46);
        if (lastIndexOf >= 0) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(a.getName().substring(lastIndexOf + 1));
            if (mimeTypeFromExtension != null) {
                return mimeTypeFromExtension;
            }
        }
        return Mimetypes.MIMETYPE_OCTET_STREAM;
    }

    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    public boolean onCreate() {
        return true;
    }

    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        return ParcelFileDescriptor.open(this.d.a(uri), a(str));
    }

    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        File a = this.d.a(uri);
        if (strArr == null) {
            strArr = a;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i = 0;
        for (Object obj : strArr) {
            int i2;
            String str3 = "_display_name";
            if (str3.equals(obj)) {
                strArr3[i] = str3;
                i2 = i + 1;
                objArr[i] = a.getName();
            } else {
                str3 = "_size";
                if (str3.equals(obj)) {
                    strArr3[i] = str3;
                    i2 = i + 1;
                    objArr[i] = Long.valueOf(a.length());
                } else {
                }
            }
            i = i2;
        }
        String[] a2 = a(strArr3, i);
        Object[] a3 = a(objArr, i);
        Cursor matrixCursor = new MatrixCursor(a2, 1);
        matrixCursor.addRow(a3);
        return matrixCursor;
    }

    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }
}

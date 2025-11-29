package cd;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.StrictMode;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.support.p019v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̙̙̙̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C23013 {
    private static final String TAG = "Share";

    /* renamed from: ̗ */
    public static Uri m68703(Context context, String str, File file) {
        Uri uri = null;
        if (context == null) {
            Log.e(CryptoBox.decrypt("BAC5469AC8A1A460"), CryptoBox.decrypt("C6EC87467D057F4F5F3C9F508819F6CDCBC006215D427ED73307267933E53321F3620DCA4F5CA11D"));
            return null;
        } else if (file == null || !file.exists()) {
            Log.e(CryptoBox.decrypt("BAC5469AC8A1A460"), CryptoBox.decrypt("C6EC87467D057F4F21C3EB5CA1F72DC147E66FD203138C342B4A42D64067D9A50D741CE85F5F26B6"));
            return null;
        } else if (ContextCompat.checkSelfPermission(context, CryptoBox.decrypt("F955D6CD6E76262A08A6B83CA55F93495CAF1AB3261AAAE8A0B222126BD9EADCBF95CB40E135444E1E05B47A259BB1D9")) != 0) {
            Log.e(CryptoBox.decrypt("BAC5469AC8A1A460"), CryptoBox.decrypt("C6EC87467D057F4F5A351936A1BE499D6F17C5559E1AB4DC98EAAFE9CD73269F7EF9C5C6F1CC4E4E2EF02AFF771BAF406BE896FC7F26A83E"));
            return null;
        } else {
            if (Build.VERSION.SDK_INT >= 24) {
                if (TextUtils.isEmpty(str)) {
                    str = AbstractC23039.f69749;
                }
                char c = 65535;
                int hashCode = str.hashCode();
                if (hashCode != -661257167) {
                    if (hashCode != 41861) {
                        if (hashCode != 452781974) {
                            if (hashCode == 1911932022 && str.equals("image/*")) {
                                c = 0;
                            }
                        } else if (str.equals("video/*")) {
                            c = 1;
                        }
                    } else if (str.equals(AbstractC23039.f69749)) {
                        c = 3;
                    }
                } else if (str.equals("audio/*")) {
                    c = 2;
                }
                switch (c) {
                    case 0:
                        uri = m68698(context, file);
                        break;
                    case 1:
                        uri = m68700(context, file);
                        break;
                    case 2:
                        uri = m68702(context, file);
                        break;
                    case 3:
                        uri = m68707(context, file);
                        break;
                }
            } else {
                uri = Uri.fromFile(file);
            }
            return uri == null ? m68706(file) : uri;
        }
    }

    /* renamed from: ̗ */
    public static String m68705(Context context, Uri uri) {
        Uri uri2;
        String str = null;
        if (context == null) {
            Log.e(CryptoBox.decrypt("BAC5469AC8A1A460"), CryptoBox.decrypt("F88AF004D42BE2E2A4A6B62EFDFD422A895A1421FE2D595671E7A3C18D19670D86B37AD2A58A0B66C7F39D2B88FE1093"));
            return null;
        } else if (uri == null) {
            Log.e(CryptoBox.decrypt("BAC5469AC8A1A460"), CryptoBox.decrypt("F88AF004D42BE2E2A4A6B62EFDFD422A08F8C81710274C96947ECCEFD71ACE37"));
            return null;
        } else if (Build.VERSION.SDK_INT >= 19) {
            if (DocumentsContract.isDocumentUri(context, uri)) {
                if (m68697(uri)) {
                    String[] split = DocumentsContract.getDocumentId(uri).split(CryptoBox.decrypt("20A8FE156CD69E38"));
                    if (CryptoBox.decrypt("6D3CF1F37F96CC87").equalsIgnoreCase(split[0])) {
                        return Environment.getExternalStorageDirectory() + CryptoBox.decrypt("4FDBC99B24439AE6") + split[1];
                    }
                } else if (m68699(uri)) {
                    return m68704(context, ContentUris.withAppendedId(Uri.parse(CryptoBox.decrypt("1AC4474F806E1B4FC16D4E1F235FC4558B4071AD73785E2C0A7BC05F88FB3EA395A83ADCBA41A41C")), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
                } else {
                    if (m68701(uri)) {
                        String[] split2 = DocumentsContract.getDocumentId(uri).split(CryptoBox.decrypt("20A8FE156CD69E38"));
                        String str2 = split2[0];
                        if (CryptoBox.decrypt("77F3793A232F2854").equals(str2)) {
                            uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        } else if (CryptoBox.decrypt("704661021022A659").equals(str2)) {
                            uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                        } else if (CryptoBox.decrypt("5EAB49D064C70BFA").equals(str2)) {
                            uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        } else {
                            uri2 = MediaStore.Files.getContentUri(CryptoBox.decrypt("3A1669229F6BA3247BDBCACFE88765C2"));
                        }
                        return m68704(context, uri2, CryptoBox.decrypt("E7D6D132E6EED28B"), new String[]{split2[1]});
                    }
                }
            } else if (CryptoBox.decrypt("76F5E69FE8F4D0C8").equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
            return null;
        } else if (CryptoBox.decrypt("BE295176021BD4EF").equalsIgnoreCase(uri.getScheme())) {
            Cursor query = context.getContentResolver().query(uri, new String[]{CryptoBox.decrypt("87CBF9E84BDD9A9D")}, null, null, null);
            if (query == null) {
                return null;
            }
            if (query.moveToFirst()) {
                str = query.getString(query.getColumnIndex(CryptoBox.decrypt("87CBF9E84BDD9A9D")));
            }
            query.close();
            return str;
        } else if (CryptoBox.decrypt("76F5E69FE8F4D0C8").equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        } else {
            return null;
        }
    }

    /* renamed from: ̖̙ */
    private static Uri m68706(File file) {
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                StrictMode.class.getDeclaredMethod(CryptoBox.decrypt("4555CC234AECEFD08A4EE39E77E04EAA7CF5B58931E486C2D592C5E57D164E4D"), new Class[0]).invoke(null, new Object[0]);
            } catch (Exception e) {
                Log.e(CryptoBox.decrypt("BAC5469AC8A1A460"), Log.getStackTraceString(e));
            }
        }
        return Uri.parse(CryptoBox.decrypt("0BB7FC853A506591") + file.getAbsolutePath());
    }

    /* renamed from: ̖ */
    private static Uri m68707(Context context, File file) {
        String decrypt = CryptoBox.decrypt("3A1669229F6BA3247BDBCACFE88765C2");
        Cursor query = context.getContentResolver().query(MediaStore.Files.getContentUri(decrypt), new String[]{CryptoBox.decrypt("F7ABF34B88A7F0CE")}, CryptoBox.decrypt("0E7555EE27CEEBF48EF455937EDEC3FA"), new String[]{file.getAbsolutePath()}, null);
        Uri uri = null;
        if (query != null) {
            if (query.moveToFirst()) {
                uri = MediaStore.Files.getContentUri(decrypt, query.getInt(query.getColumnIndex(CryptoBox.decrypt("F7ABF34B88A7F0CE"))));
            }
            query.close();
        }
        return uri;
    }

    /* renamed from: ̗̙ */
    private static Uri m68698(Context context, File file) {
        String absolutePath = file.getAbsolutePath();
        Cursor query = context.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{CryptoBox.decrypt("F7ABF34B88A7F0CE")}, CryptoBox.decrypt("0E7555EE27CEEBF48EF455937EDEC3FA"), new String[]{absolutePath}, null);
        Uri uri = null;
        if (query != null) {
            if (query.moveToFirst()) {
                int i = query.getInt(query.getColumnIndex(CryptoBox.decrypt("F7ABF34B88A7F0CE")));
                Uri parse = Uri.parse(CryptoBox.decrypt("1AC4474F806E1B4F1C220214BA11F9D40889D5C311620A2C7C297DBC73BF80887CAD3474CF1A78EC"));
                uri = Uri.withAppendedPath(parse, "" + i);
            }
            query.close();
        }
        if (uri != null) {
            return uri;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(CryptoBox.decrypt("87CBF9E84BDD9A9D"), absolutePath);
        return context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    /* renamed from: ̗̗ */
    private static Uri m68700(Context context, File file) {
        String absolutePath = file.getAbsolutePath();
        Cursor query = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{CryptoBox.decrypt("F7ABF34B88A7F0CE")}, CryptoBox.decrypt("0E7555EE27CEEBF48EF455937EDEC3FA"), new String[]{absolutePath}, null);
        Uri uri = null;
        if (query != null) {
            if (query.moveToFirst()) {
                int i = query.getInt(query.getColumnIndex(CryptoBox.decrypt("F7ABF34B88A7F0CE")));
                Uri parse = Uri.parse(CryptoBox.decrypt("1AC4474F806E1B4F1C220214BA11F9D40889D5C311620A2C7F2790D1889A1357B4FA16E8A0E82708"));
                uri = Uri.withAppendedPath(parse, "" + i);
            }
            query.close();
        }
        if (uri != null) {
            return uri;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(CryptoBox.decrypt("87CBF9E84BDD9A9D"), absolutePath);
        return context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    /* renamed from: ̗̖ */
    private static Uri m68702(Context context, File file) {
        String absolutePath = file.getAbsolutePath();
        Cursor query = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{CryptoBox.decrypt("F7ABF34B88A7F0CE")}, CryptoBox.decrypt("0E7555EE27CEEBF48EF455937EDEC3FA"), new String[]{absolutePath}, null);
        Uri uri = null;
        if (query != null) {
            if (query.moveToFirst()) {
                int i = query.getInt(query.getColumnIndex(CryptoBox.decrypt("F7ABF34B88A7F0CE")));
                Uri parse = Uri.parse(CryptoBox.decrypt("1AC4474F806E1B4F1C220214BA11F9D40889D5C311620A2C9A0292797386F0371606169553264D5F"));
                uri = Uri.withAppendedPath(parse, "" + i);
            }
            query.close();
        }
        if (uri != null) {
            return uri;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(CryptoBox.decrypt("87CBF9E84BDD9A9D"), absolutePath);
        return context.getContentResolver().insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    /* renamed from: ̗̙ */
    private static boolean m68697(Uri uri) {
        return CryptoBox.decrypt("DD2C12884240385216F68A69EEB652BC847162A9D1FC22B3E406544665C1C33C7A13DFAE38CBBB19").equals(uri.getAuthority());
    }

    /* renamed from: ̗̗ */
    private static boolean m68699(Uri uri) {
        return CryptoBox.decrypt("DD2C128842403852E10FF0F005DEC3FCAF219861952D8A553B8B6D2940C9C01D1D7CF42F5D8584852C9381A5915F7F02").equals(uri.getAuthority());
    }

    /* renamed from: ̗̖ */
    private static boolean m68701(Uri uri) {
        return CryptoBox.decrypt("DD2C128842403852E10FF0F005DEC3FC56F7EAEAD427212C95F2B5152EBC23FE229BA8D444B471CF").equals(uri.getAuthority());
    }

    /* renamed from: ̗ */
    private static String m68704(Context context, Uri uri, String str, String[] strArr) {
        Throwable th;
        Cursor cursor;
        try {
            cursor = context.getContentResolver().query(uri, new String[]{CryptoBox.decrypt("87CBF9E84BDD9A9D")}, str, strArr, null);
            if (cursor != null) {
                try {
                    if (cursor.moveToFirst()) {
                        String string = cursor.getString(cursor.getColumnIndex(CryptoBox.decrypt("87CBF9E84BDD9A9D")));
                        if (cursor != null) {
                            cursor.close();
                        }
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }
}

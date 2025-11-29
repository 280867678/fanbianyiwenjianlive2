package tencent.p676v1;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.FileUtils;
import android.os.Looper;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.load.ImageHeaderParser;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.json.JSONObject;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.FlacStreamMetadata;
import tencent.p120d5.TrackOutput;
import tencent.p120d5.VorbisUtil;
import tencent.p121d6.RangedUri;
import tencent.p121d6.Representation;
import tencent.p151e4.Sprite;
import tencent.p212g2.AbstractC2092k;
import tencent.p212g2.AbstractC2093l;
import tencent.p212g2.C2090i;
import tencent.p212g2.ImageHeaderParserUtils;
import tencent.p245h4.C2231b;
import tencent.p245h4.CctTransportBackend;
import tencent.p306j3.HttpProxyCacheDebuger;
import tencent.p336k2.ArrayPool;
import tencent.p339k5.PsshAtomUtil;
import tencent.p462o4.RetryStrategy;
import tencent.p463o5.WavHeader;
import tencent.p463o5.WavHeaderReader;
import tencent.p522q2.RecyclableBufferedInputStream;
import tencent.p525q5.Metadata;
import tencent.p557r6.TtmlStyle;
import tencent.p583s1.outline;
import tencent.p650u6.TrackSelection;
import tencent.p650u6.TrackSelectionArray;
import tencent.p679v4.ParserException;
import tencent.p680v5.C5792a;
import tencent.p680v5.Id3Decoder;
import tencent.p681v6.C5817h0;
import tencent.p703vs.C5964j;
import tencent.p709w3.C6047b;
import tencent.p712w6.DataSpec;
import tencent.p740x3.C6325a;
import tencent.p740x3.C6431h0;
import tencent.p740x3.C6469j7;
import tencent.p740x3.C6483l1;
import tencent.p740x3.C6537p0;
import tencent.p769y1.TxtConfig;
import tencent.p772y4.DatabaseIOException;
import tencent.p774y6.C6958m0;
import tencent.p774y6.MimeTypes;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.v1.a */
/* loaded from: classes.dex */
public final class C5708a {

    /* renamed from: a */
    public static boolean f21683a;

    /* renamed from: b */
    public static boolean f21684b;

    /* renamed from: A */
    public static List<byte[]> m2938A(byte[] bArr) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m2936B(((((bArr[11] & 255) << 8) | (bArr[10] & 255)) * 1000000000) / 48000));
        arrayList.add(m2936B(80000000L));
        return arrayList;
    }

    /* renamed from: A0 */
    public static void m2937A0(Sprite... fVarArr) {
        for (Sprite fVar : fVarArr) {
            fVar.start();
        }
    }

    /* renamed from: B */
    public static byte[] m2936B(long j) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j).array();
    }

    /* renamed from: B0 */
    public static void m2935B0(Context context, String str) {
        try {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (Exception unused) {
        }
    }

    /* renamed from: C */
    public static byte[] m2934C(UUID uuid, byte[] bArr) {
        return m2932D(uuid, null, bArr);
    }

    /* renamed from: C0 */
    public static void m2933C0(Sprite... fVarArr) {
        for (Sprite fVar : fVarArr) {
            fVar.stop();
        }
    }

    /* renamed from: D */
    public static byte[] m2932D(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(uuidArr != null ? 16777216 : 0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (!(bArr == null || bArr.length == 0)) {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    /* renamed from: D0 */
    public static String m2931D0(int i) {
        return C6958m0.m615n("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Double.valueOf(Color.alpha(i) / 255.0d));
    }

    /* renamed from: E */
    public static String m2930E() {
        return outline.m3653M(new StringBuilder(m2922L()), File.separator, "fInProgress");
    }

    /* renamed from: E0 */
    public static boolean m2929E0(int i, ParsableByteArray b0Var, boolean z) {
        if (b0Var.m730a() < 7) {
            if (z) {
                return false;
            }
            throw new ParserException(outline.m3609p(29, "too short header: ", b0Var.m730a()));
        } else if (b0Var.m711t() != i) {
            if (z) {
                return false;
            }
            String valueOf = String.valueOf(Integer.toHexString(i));
            throw new ParserException(valueOf.length() != 0 ? "expected header type ".concat(valueOf) : new String("expected header type "));
        } else if (b0Var.m711t() == 118 && b0Var.m711t() == 111 && b0Var.m711t() == 114 && b0Var.m711t() == 98 && b0Var.m711t() == 105 && b0Var.m711t() == 115) {
            return true;
        } else {
            if (z) {
                return false;
            }
            throw new ParserException("expected characters 'vorbis'");
        }
    }

    /* renamed from: F */
    public static byte[] m2928F(String str) {
        byte[] bArr = new byte[str.length() / 2];
        char[] charArray = str.toCharArray();
        for (int i = 0; i < charArray.length; i += 2) {
            StringBuilder sb = new StringBuilder(2);
            sb.append(charArray[i]);
            sb.append(charArray[i + 1]);
            bArr[i / 2] = (byte) Integer.parseInt(sb.toString(), 16);
        }
        return bArr;
    }

    /* renamed from: G */
    public static void m2927G(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: H */
    public static void m2926H(long j, ParsableByteArray b0Var, TrackOutput[] tVarArr) {
        while (true) {
            boolean z = true;
            if (b0Var.m730a() > 1) {
                int s0 = m2870s0(b0Var);
                int s02 = m2870s0(b0Var);
                int i = b0Var.f26284b + s02;
                if (s02 == -1 || s02 > b0Var.m730a()) {
                    Log.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    i = b0Var.f26285c;
                } else if (s0 == 4 && s02 >= 8) {
                    int t = b0Var.m711t();
                    int y = b0Var.m706y();
                    int f = y == 49 ? b0Var.m725f() : 0;
                    int t2 = b0Var.m711t();
                    if (y == 47) {
                        b0Var.m731F(1);
                    }
                    boolean z2 = t == 181 && (y == 49 || y == 47) && t2 == 3;
                    if (y == 49) {
                        if (f != 1195456820) {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (z2) {
                        m2925I(j, b0Var, tVarArr);
                    }
                }
                b0Var.m732E(i);
            } else {
                return;
            }
        }
    }

    /* renamed from: I */
    public static void m2925I(long j, ParsableByteArray b0Var, TrackOutput[] tVarArr) {
        int t = b0Var.m711t();
        if ((t & 64) != 0) {
            b0Var.m731F(1);
            int i = (t & 31) * 3;
            int i2 = b0Var.f26284b;
            for (TrackOutput tVar : tVarArr) {
                b0Var.m732E(i2);
                tVar.m9212a(b0Var, i);
                tVar.mo298c(j, 1, i, 0, null);
            }
        }
    }

    /* renamed from: J */
    public static Bitmap m2924J(int i, int i2, int i3) {
        int[] iArr = new int[i2 * i3];
        for (int i4 = 0; i4 < i2; i4++) {
            for (int i5 = 0; i5 < i3; i5++) {
                iArr[(i4 * i3) + i5] = i;
            }
        }
        return Bitmap.createBitmap(iArr, i2, i3, Bitmap.Config.ARGB_8888);
    }

    /* renamed from: K */
    public static String m2923K(String str) {
        StringBuilder R = outline.m3648R(outline.m3657I(str, outline.m3657I(str, 5)), ".", str, ",.", str);
        R.append(" *");
        return R.toString();
    }

    /* renamed from: L */
    public static String m2922L() {
        return outline.m3653M(new StringBuilder(C6431h0.f24264a.getFilesDir().toString()), File.separator, ".fstreaming");
    }

    /* renamed from: M */
    public static void m2921M(String str, String str2, Object obj) {
        Log.d(m2909Y(str), String.format(str2, obj));
    }

    /* renamed from: N */
    public static void m2920N(String str, String str2, Object... objArr) {
        Log.d(m2909Y(str), String.format(str2, objArr));
    }

    /* renamed from: O */
    public static long m2919O(String str) {
        if (str == null) {
            return 0L;
        }
        long j = 1125899906842597L;
        int length = str.length();
        for (int i = 0; i < length; i++) {
            j = (j * 31) + str.charAt(i);
        }
        return j;
    }

    /* renamed from: P */
    public static void m2918P(String str, String str2, Throwable th) {
        Log.e(m2909Y(str), str2, th);
    }

    /* renamed from: Q */
    public static String m2917Q(Context context, Uri uri, String str, String[] strArr) {
        Throwable th;
        Cursor cursor = null;
        try {
            Cursor query = context.getContentResolver().query(uri, new String[]{"_data"}, str, strArr, null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        String string = query.getString(query.getColumnIndexOrThrow("_data"));
                        query.close();
                        return string;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (query != null) {
                query.close();
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: R */
    public static String m2916R(Context context, Uri uri) {
        IOException e;
        int i = Build.VERSION.SDK_INT;
        File file = null;
        Uri uri2 = null;
        file = null;
        file = null;
        if (i < 29 && DocumentsContract.isDocumentUri(context, uri)) {
            if ("com.android.externalstorage.documents".equals(uri.getAuthority())) {
                String[] split = DocumentsContract.getDocumentId(uri).split(":");
                if ("primary".equalsIgnoreCase(split[0])) {
                    return Environment.getExternalStorageDirectory() + "/" + split[1];
                }
            } else if ("com.android.providers.downloads.documents".equals(uri.getAuthority())) {
                return m2917Q(context, ContentUris.withAppendedId(Uri.parse("content://downloads/public_downloads"), Long.valueOf(DocumentsContract.getDocumentId(uri)).longValue()), null, null);
            } else {
                if ("com.android.providers.media.documents".equals(uri.getAuthority())) {
                    String[] split2 = DocumentsContract.getDocumentId(uri).split(":");
                    String str = split2[0];
                    if ("image".equals(str)) {
                        uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    } else if ("video".equals(str)) {
                        uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    } else if ("audio".equals(str)) {
                        uri2 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    }
                    return m2917Q(context, uri2, "_id=?", new String[]{split2[1]});
                }
            }
        }
        if (i >= 29) {
            if (uri.getScheme().equals("file")) {
                file = new File(uri.getPath());
            } else if (uri.getScheme().equals("content")) {
                ContentResolver contentResolver = context.getContentResolver();
                Cursor query = contentResolver.query(uri, null, null, null, null);
                if (query.moveToFirst()) {
                    String string = query.getString(query.getColumnIndex("_display_name"));
                    try {
                        InputStream openInputStream = contentResolver.openInputStream(uri);
                        String absolutePath = context.getExternalCacheDir().getAbsolutePath();
                        File file2 = new File(absolutePath, Math.round((Math.random() + 1.0d) * 1000.0d) + string);
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        FileUtils.copy(openInputStream, fileOutputStream);
                        try {
                            fileOutputStream.close();
                            openInputStream.close();
                            file = file2;
                        } catch (IOException e2) {
                            e = e2;
                            file = file2;
                            e.printStackTrace();
                            return file.getAbsolutePath();
                        }
                    } catch (IOException e3) {
                        e = e3;
                    }
                }
            }
            return file.getAbsolutePath();
        } else if ("content".equalsIgnoreCase(uri.getScheme())) {
            if ("com.google.android.apps.photos.content".equals(uri.getAuthority())) {
                return uri.getLastPathSegment();
            }
            return m2917Q(context, uri, null, null);
        } else if ("file".equalsIgnoreCase(uri.getScheme())) {
            return uri.getPath();
        } else {
            return null;
        }
    }

    /* renamed from: S */
    public static DataSpec m2915S(int i) {
        return new DataSpec(Uri.parse(C6958m0.m615n("%s:%d", "rtp://0.0.0.0", Integer.valueOf(i))));
    }

    /* renamed from: T */
    public static File m2914T(Context context) {
        String str;
        try {
            str = Environment.getExternalStorageState();
        } catch (NullPointerException unused) {
            str = "";
        }
        File file = null;
        if ("mounted".equals(str) && Build.VERSION.SDK_INT <= 28) {
            File file2 = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
            if (file2.exists() || file2.mkdirs()) {
                file = file2;
            } else {
                HttpProxyCacheDebuger.m7883c("HttpProxyCacheDebuger", "Unable to create external cache directory");
            }
        }
        if (file == null) {
            file = context.getCacheDir();
        }
        if (file == null) {
            StringBuilder T = outline.m3646T("/data/data/");
            T.append(context.getPackageName());
            T.append("/cache/");
            String sb = T.toString();
            HttpProxyCacheDebuger.m7883c("HttpProxyCacheDebuger", "Can't define system cache directory! '" + sb + "%s' will be used.");
            file = new File(sb);
        }
        return new File(file, "video-cache");
    }

    /* renamed from: U */
    public static final View m2913U(ViewGroup viewGroup, int i) {
        C5964j.m2152f(viewGroup, "$this$getItemView");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false);
        C5964j.m2156b(inflate, "LayoutInflater.from(this…layoutResId, this, false)");
        return inflate;
    }

    /* renamed from: V */
    public static String m2912V(String str) {
        int read;
        int i;
        FileInputStream fileInputStream = new FileInputStream(str);
        byte[] bArr = new byte[1024];
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        do {
            read = fileInputStream.read(bArr);
            if (read > 0) {
                messageDigest.update(bArr, 0, read);
            }
        } while (read != -1);
        fileInputStream.close();
        String str2 = "";
        for (byte b : messageDigest.digest()) {
            StringBuilder T = outline.m3646T(str2);
            T.append(Integer.toString((b & 255) + 256, 16).substring(1));
            str2 = T.toString();
        }
        return str2;
    }

    /* renamed from: W */
    public static int m2911W(List<ImageHeaderParser> list, InputStream inputStream, ArrayPool bVar) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return m2910X(list, new C2090i(inputStream, bVar));
    }

    /* renamed from: X */
    public static int m2910X(List<ImageHeaderParser> list, AbstractC2092k kVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int a = kVar.mo8495a(list.get(i));
            if (a != -1) {
                return a;
            }
        }
        return -1;
    }

    /* renamed from: Y */
    public static String m2909Y(String str) {
        return outline.m3662D("TransportRuntime.", str);
    }

    /* renamed from: Z */
    public static ImageHeaderParser.ImageType m2908Z(List<ImageHeaderParser> list, InputStream inputStream, ArrayPool bVar) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new RecyclableBufferedInputStream(inputStream, bVar);
        }
        inputStream.mark(5242880);
        return m2906a0(list, new ImageHeaderParserUtils(inputStream));
    }

    /* renamed from: a */
    public static float[] m2907a(String str, float f, float f2, Paint paint) {
        int i = 2;
        if (str == null || str.length() == 0) {
            return new float[]{0.0f, 0.0f};
        }
        char[] charArray = str.toCharArray();
        float[] fArr = new float[charArray.length + 2];
        int length = charArray.length;
        float f3 = 0.0f;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                fArr[0] = charArray.length;
                fArr[1] = 0.0f;
                break;
            }
            float measureText = paint.measureText(String.valueOf(charArray[i2]));
            if (f3 + f2 + measureText >= f) {
                fArr[0] = i2;
                fArr[1] = 1.0f;
                break;
            }
            i++;
            fArr[i] = measureText;
            f3 += measureText + f2;
            i2++;
        }
        return fArr;
    }

    /* renamed from: a0 */
    public static ImageHeaderParser.ImageType m2906a0(List<ImageHeaderParser> list, AbstractC2093l lVar) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType a = lVar.mo8494a(list.get(i));
            if (a != ImageHeaderParser.ImageType.UNKNOWN) {
                return a;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    /* renamed from: b */
    public static float[] m2905b(String str, float f, float f2, Paint paint) {
        int i = 2;
        if (str == null || str.length() == 0) {
            return new float[]{0.0f, 0.0f};
        }
        char[] charArray = str.toCharArray();
        float[] fArr = new float[charArray.length + 2];
        int length = charArray.length;
        float f3 = 0.0f;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                fArr[0] = charArray.length;
                fArr[1] = 0.0f;
                break;
            }
            float textSize = paint.getTextSize();
            if (f3 + f2 + textSize >= f) {
                fArr[0] = i2;
                fArr[1] = 1.0f;
                break;
            }
            i++;
            fArr[i] = textSize;
            f3 += textSize + f2;
            i2++;
        }
        return fArr;
    }

    /* renamed from: b0 */
    public static int m2904b0(SQLiteDatabase sQLiteDatabase, int i, String str) {
        try {
            if (!C6958m0.m632U(sQLiteDatabase, "ExoPlayerVersions")) {
                return -1;
            }
            Cursor query = sQLiteDatabase.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", new String[]{Integer.toString(i), str}, null, null, null);
            if (query.getCount() == 0) {
                query.close();
                return -1;
            }
            query.moveToNext();
            int i2 = query.getInt(0);
            query.close();
            return i2;
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }

    /* renamed from: c */
    public static long m2903c(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[1024];
        long j = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read < 0) {
                return j;
            }
            outputStream.write(bArr, 0, read);
            j += read;
        }
    }

    /* renamed from: c0 */
    public static boolean m2902c0(TrackSelectionArray kVar, int i) {
        for (int i2 = 0; i2 < kVar.f21189a; i2++) {
            TrackSelection jVar = kVar.f21190b[i2];
            if (jVar != null) {
                for (int i3 = 0; i3 < jVar.length(); i3++) {
                    if (MimeTypes.m569i(jVar.mo3087d(i3).f22205l) == i) {
                        return true;
                    }
                }
                continue;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static String m2901d(Context context) {
        PackageInfo packageInfo;
        String str;
        if (context != null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                C6483l1.m1574a(3, "ContextUtil", "Cannot find package info for package: " + context.getPackageName());
            }
            return (packageInfo == null || (str = packageInfo.packageName) == null) ? "" : str;
        }
        packageInfo = null;
        if (packageInfo == null) {
            return "";
        }
    }

    /* renamed from: d0 */
    public static void m2900d0(String str, String str2) {
        Log.i(m2909Y(str), str2);
    }

    /* renamed from: e */
    public static String m2899e(String str) {
        return str == null ? "" : str.length() <= 255 ? str : str.substring(0, NeuQuant.maxnetpos);
    }

    /* renamed from: e0 */
    public static int m2898e0(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    /* renamed from: f */
    public static JSONObject m2897f(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    /* renamed from: f0 */
    public static Boolean m2896f0(char c) {
        return Boolean.valueOf((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'));
    }

    /* renamed from: g */
    public static void m2895g() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Must be called from a background thread!");
        }
    }

    /* renamed from: g0 */
    public static boolean m2894g0(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: h */
    public static void m2893h(int i, String str, String str2, boolean z) {
        String[] split;
        if (i >= 100) {
            String valueOf = String.valueOf(C6469j7.m1580a().f24363k.f24331j.get());
            long u = m2867u("last_streaming_session_id", Long.MIN_VALUE);
            HashMap hashMap = new HashMap();
            hashMap.put("fl.response.code", String.valueOf(i));
            if (!TextUtils.isEmpty(str) && str.contains("status code")) {
                StringBuilder sb = new StringBuilder();
                for (String str3 : str.split("<!--|-->")) {
                    if (!str3.contains("timestamp")) {
                        String trim = str3.trim();
                        if (trim.length() > 0) {
                            sb.append("<");
                            sb.append(trim);
                            sb.append(">");
                        }
                    }
                }
                str = sb.toString();
            }
            hashMap.put("fl.message", str);
            hashMap.put("fl.current.session", Boolean.toString(z));
            hashMap.put("fl.current.session.id", valueOf);
            if (i != 200) {
                C6537p0.m1545a();
            }
            hashMap.put("fl.report.identifier", str2);
            if (u != Long.MIN_VALUE) {
                hashMap.put("fl.last.session.id", String.valueOf(u));
            }
            C6537p0.m1545a();
        }
    }

    /* renamed from: h0 */
    public static boolean m2892h0(Sprite... fVarArr) {
        for (Sprite fVar : fVarArr) {
            if (fVar.isRunning()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public static void m2891i(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: i0 */
    public static boolean m2890i0(int i, int i2) {
        return i != Integer.MIN_VALUE && i2 != Integer.MIN_VALUE && i <= 512 && i2 <= 384;
    }

    /* renamed from: j */
    public static void m2889j(String str) {
        C6431h0.f24264a.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit().remove(str).apply();
    }

    /* renamed from: j0 */
    public static void m2888j0(String str, String str2) {
        if (TxtConfig.f26217n) {
            Log.e(str, str2 + "");
        }
    }

    /* renamed from: k */
    public static void m2887k(String str, int i) {
        SharedPreferences.Editor edit = C6431h0.f24264a.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putInt(String.format(Locale.US, "com.flurry.sdk.%s", str), i);
        edit.apply();
    }

    /* renamed from: k0 */
    public static void m2886k0(File file) {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException("File " + file + " is not directory!");
            }
        } else if (!file.mkdirs()) {
            throw new IOException(String.format("Directory %s can't be created", file.getAbsolutePath()));
        }
    }

    /* renamed from: l */
    public static void m2885l(String str, long j) {
        SharedPreferences.Editor edit = C6431h0.f24264a.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putLong(String.format(Locale.US, "com.flurry.sdk.%s", str), j);
        edit.apply();
    }

    /* renamed from: l0 */
    public static String m2884l0(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    /* renamed from: m */
    public static void m2883m(String str, String str2) {
        SharedPreferences.Editor edit = C6431h0.f24264a.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
        edit.putString(String.format(Locale.US, "com.flurry.sdk.%s", str), str2);
        edit.apply();
    }

    /* renamed from: m0 */
    public static PsshAtomUtil m2882m0(byte[] bArr) {
        ParsableByteArray b0Var = new ParsableByteArray(bArr);
        if (b0Var.f26285c < 32) {
            return null;
        }
        b0Var.m732E(0);
        if (b0Var.m725f() != b0Var.m730a() + 4 || b0Var.m725f() != 1886614376) {
            return null;
        }
        int f = (b0Var.m725f() >> 24) & NeuQuant.maxnetpos;
        if (f > 1) {
            outline.m3624h0(37, "Unsupported pssh version: ", f, "PsshAtomUtil");
            return null;
        }
        UUID uuid = new UUID(b0Var.m718m(), b0Var.m718m());
        if (f == 1) {
            b0Var.m731F(b0Var.m708w() * 16);
        }
        int w = b0Var.m708w();
        if (w != b0Var.m730a()) {
            return null;
        }
        byte[] bArr2 = new byte[w];
        System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr2, 0, w);
        b0Var.f26284b += w;
        return new PsshAtomUtil(uuid, f, bArr2);
    }

    /* renamed from: n */
    public static boolean m2881n(int i) {
        return Build.VERSION.SDK_INT >= i;
    }

    /* renamed from: n0 */
    public static byte[] m2880n0(byte[] bArr, UUID uuid) {
        PsshAtomUtil m0 = m2882m0(bArr);
        if (m0 == null) {
            return null;
        }
        if (uuid.equals(m0.f12509a)) {
            return m0.f12511c;
        }
        String valueOf = String.valueOf(uuid);
        String valueOf2 = String.valueOf(m0.f12509a);
        StringBuilder R = outline.m3648R(valueOf2.length() + valueOf.length() + 33, "UUID mismatch. Expected: ", valueOf, ", got: ", valueOf2);
        R.append(".");
        Log.w("PsshAtomUtil", R.toString());
        return null;
    }

    /* renamed from: o */
    public static boolean m2879o(String str) {
        Context context = C6431h0.f24264a;
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: o0 */
    public static WavHeader m2878o0(ExtractorInput hVar) {
        byte[] bArr;
        Objects.requireNonNull(hVar);
        ParsableByteArray b0Var = new ParsableByteArray(16);
        if (WavHeaderReader.m6416a(hVar, b0Var).f15495a != 1380533830) {
            return null;
        }
        hVar.mo8335r(b0Var.f26283a, 0, 4);
        b0Var.m732E(0);
        int f = b0Var.m725f();
        if (f != 1463899717) {
            StringBuilder sb = new StringBuilder(36);
            sb.append("Unsupported RIFF format: ");
            sb.append(f);
            Log.e("WavHeaderReader", sb.toString());
            return null;
        }
        WavHeaderReader a = WavHeaderReader.m6416a(hVar, b0Var);
        while (a.f15495a != 1718449184) {
            hVar.mo8334s((int) a.f15496b);
            a = WavHeaderReader.m6416a(hVar, b0Var);
        }
        C5817h0.m2426r(a.f15496b >= 16);
        hVar.mo8335r(b0Var.f26283a, 0, 16);
        b0Var.m732E(0);
        int l = b0Var.m719l();
        int l2 = b0Var.m719l();
        int k = b0Var.m720k();
        int k2 = b0Var.m720k();
        int l3 = b0Var.m719l();
        int l4 = b0Var.m719l();
        int i = ((int) a.f15496b) - 16;
        if (i > 0) {
            byte[] bArr2 = new byte[i];
            hVar.mo8335r(bArr2, 0, i);
            bArr = bArr2;
        } else {
            bArr = C6958m0.f26350f;
        }
        return new WavHeader(l, l2, k, k2, l3, l4, bArr);
    }

    /* renamed from: p */
    public static boolean m2877p(Object... objArr) {
        for (int i = 0; i < 2; i++) {
            if (objArr[i] == null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: p0 */
    public static boolean m2876p0(ExtractorInput hVar, byte[] bArr, int i, int i2, boolean z) {
        try {
            return hVar.mo8337o(bArr, i, i2, z);
        } catch (EOFException e) {
            if (z) {
                return false;
            }
            throw e;
        }
    }

    /* renamed from: q */
    public static boolean m2875q(String... strArr) {
        for (int i = 0; i < 4; i++) {
            if (TextUtils.isEmpty(strArr[i])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: q0 */
    public static Metadata m2874q0(ExtractorInput hVar, boolean z) {
        C5792a aVar;
        if (z) {
            aVar = null;
        } else {
            int i = Id3Decoder.f22314b;
            aVar = C5792a.f22290a;
        }
        ParsableByteArray b0Var = new ParsableByteArray(10);
        Metadata aVar2 = null;
        int i2 = 0;
        while (true) {
            try {
                hVar.mo8335r(b0Var.f26283a, 0, 10);
                b0Var.m732E(0);
                if (b0Var.m709v() != 4801587) {
                    break;
                }
                b0Var.m731F(3);
                int s = b0Var.m712s();
                int i3 = s + 10;
                if (aVar2 == null) {
                    byte[] bArr = new byte[i3];
                    System.arraycopy(b0Var.f26283a, 0, bArr, 0, 10);
                    hVar.mo8335r(bArr, 10, s);
                    aVar2 = new Id3Decoder(aVar).m2555d(bArr, i3);
                } else {
                    hVar.mo8334s(s);
                }
                i2 += i3;
            } catch (EOFException unused) {
            }
        }
        hVar.mo8339j();
        hVar.mo8334s(i2);
        if (aVar2 == null || aVar2.f17734a.length == 0) {
            return null;
        }
        return aVar2;
    }

    /* renamed from: r */
    public static boolean m2873r() {
        File file = new File(m2922L());
        if (!file.exists()) {
            return file.mkdirs();
        }
        return true;
    }

    /* renamed from: r0 */
    public static int m2872r0(ExtractorInput hVar, byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i3 < i2) {
            int h = hVar.mo8340h(bArr, i + i3, i2 - i3);
            if (h == -1) {
                break;
            }
            i3 += h;
        }
        return i3;
    }

    /* renamed from: s */
    public static void m2871s(Spannable spannable, Object obj, int i, int i2, int i3) {
        Object[] spans;
        for (Object obj2 : spannable.getSpans(i, i2, obj.getClass())) {
            if (spannable.getSpanStart(obj2) == i && spannable.getSpanEnd(obj2) == i2 && spannable.getSpanFlags(obj2) == i3) {
                spannable.removeSpan(obj2);
            }
        }
        spannable.setSpan(obj, i, i2, i3);
    }

    /* renamed from: s0 */
    public static int m2870s0(ParsableByteArray b0Var) {
        int i = 0;
        while (b0Var.m730a() != 0) {
            int t = b0Var.m711t();
            i += t;
            if (t != 255) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: t */
    public static int m2869t(String str, int i) {
        return C6431h0.f24264a.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getInt(String.format(Locale.US, "com.flurry.sdk.%s", str), i);
    }

    /* renamed from: t0 */
    public static long m2868t0(ParsableByteArray b0Var, int i, int i2) {
        byte[] bArr;
        b0Var.m732E(i);
        if (b0Var.m730a() < 5) {
            return -9223372036854775807L;
        }
        int f = b0Var.m725f();
        if ((8388608 & f) != 0 || ((2096896 & f) >> 8) != i2) {
            return -9223372036854775807L;
        }
        if (((f & 32) != 0) && b0Var.m711t() >= 7 && b0Var.m730a() >= 7) {
            if ((b0Var.m711t() & 16) == 16) {
                System.arraycopy(b0Var.f26283a, b0Var.f26284b, new byte[6], 0, 6);
                b0Var.f26284b += 6;
                return ((bArr[0] & 255) << 25) | ((bArr[1] & 255) << 17) | ((bArr[2] & 255) << 9) | ((bArr[3] & 255) << 1) | ((bArr[4] & 255) >> 7);
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: u */
    public static long m2867u(String str, long j) {
        return C6431h0.f24264a.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getLong(String.format(Locale.US, "com.flurry.sdk.%s", str), j);
    }

    /* renamed from: u0 */
    public static FlacStreamMetadata.C1489a m2866u0(ParsableByteArray b0Var) {
        b0Var.m731F(1);
        int v = b0Var.m709v();
        long j = b0Var.f26284b + v;
        int i = v / 18;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            long m = b0Var.m718m();
            if (m == -1) {
                jArr = Arrays.copyOf(jArr, i2);
                jArr2 = Arrays.copyOf(jArr2, i2);
                break;
            }
            jArr[i2] = m;
            jArr2[i2] = b0Var.m718m();
            b0Var.m731F(2);
            i2++;
        }
        b0Var.m731F((int) (j - b0Var.f26284b));
        return new FlacStreamMetadata.C1489a(jArr, jArr2);
    }

    /* renamed from: v */
    public static String m2865v() {
        return outline.m3653M(new StringBuilder(m2922L()), File.separator, "fCompleted");
    }

    /* renamed from: v0 */
    public static VorbisUtil m2864v0(ParsableByteArray b0Var, boolean z, boolean z2) {
        if (z) {
            m2929E0(3, b0Var, false);
        }
        String q = b0Var.m714q((int) b0Var.m721j());
        long j = b0Var.m721j();
        String[] strArr = new String[(int) j];
        int length = q.length() + 11 + 4;
        for (int i = 0; i < j; i++) {
            strArr[i] = b0Var.m714q((int) b0Var.m721j());
            length = length + 4 + strArr[i].length();
        }
        if (!z2 || (b0Var.m711t() & 1) != 0) {
            return new VorbisUtil(q, strArr, length + 1);
        }
        throw new ParserException("framing bit expected to be set");
    }

    /* renamed from: w */
    public static String m2863w(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Base64.encodeToString(str.getBytes("UTF-8"), 2);
        } catch (UnsupportedEncodingException e) {
            e.getMessage();
            return "";
        }
    }

    /* renamed from: w0 */
    public static TtmlStyle m2862w0(TtmlStyle fVar, String[] strArr, Map<String, TtmlStyle> map) {
        int i = 0;
        if (fVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                TtmlStyle fVar2 = new TtmlStyle();
                int length = strArr.length;
                while (i < length) {
                    fVar2.m4387a(map.get(strArr[i]));
                    i++;
                }
                return fVar2;
            }
        } else if (strArr != null && strArr.length == 1) {
            fVar.m4387a(map.get(strArr[0]));
            return fVar;
        } else if (strArr != null && strArr.length > 1) {
            int length2 = strArr.length;
            while (i < length2) {
                fVar.m4387a(map.get(strArr[i]));
                i++;
            }
        }
        return fVar;
    }

    /* renamed from: x */
    public static String m2861x(String str, String str2) {
        return C6431h0.f24264a.getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).getString(String.format(Locale.US, "com.flurry.sdk.%s", str), str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [tencent.h4.d$a] */
    /* renamed from: x0 */
    public static <TInput, TResult, TException extends Throwable> TResult m2860x0(int i, TInput tinput, C2231b<TInput, TResult, TException> bVar, RetryStrategy<TInput, TResult> aVar) {
        TResult tresult;
        if (i < 1) {
            return (TResult) bVar.m8350a(tinput);
        }
        do {
            tresult = (TResult) bVar.m8350a(tinput);
            CctTransportBackend.C2232a aVar2 = (CctTransportBackend.C2232a) tinput;
            CctTransportBackend.C2233b bVar2 = (CctTransportBackend.C2233b) tresult;
            URL url = bVar2.f10096b;
            if (url != null) {
                m2921M("CctTransportBackend", "Following redirect to: %s", url);
                tinput = new CctTransportBackend.C2232a(bVar2.f10096b, aVar2.f10093b, aVar2.f10094c);
            } else {
                tinput = null;
            }
            if (tinput == null) {
                break;
            }
            i--;
        } while (i >= 1);
        return tresult;
    }

    /* renamed from: y */
    public static boolean m2859y(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    /* renamed from: y0 */
    public static void m2858y0(String str, String str2) {
        if (C6047b.m1902a()) {
            C6325a l = C6325a.m1623l();
            if (!C6325a.f24088j.get()) {
                C6483l1.m1574a(2, "FlurryAgentImpl", "Invalid call to UserProperties.set. Flurry is not initialized");
            } else {
                l.mo1542e(new C6325a.C6331f(l, str, str2));
            }
        }
    }

    /* renamed from: z */
    public static DataSpec m2857z(Representation iVar, RangedUri hVar, int i) {
        Map emptyMap = Collections.emptyMap();
        Uri f0 = C5817h0.m2459f0(iVar.f7366b, hVar.f7363c);
        long j = hVar.f7361a;
        long j2 = hVar.f7362b;
        String k = iVar.mo9177k();
        C5817h0.m2416w(f0, "The uri must be set.");
        return new DataSpec(f0, 0L, 1, null, emptyMap, j, j2, k, i, null);
    }

    /* renamed from: z0 */
    public static void m2856z0(SQLiteDatabase sQLiteDatabase, int i, String str, int i2) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i));
            contentValues.put("instance_uid", str);
            contentValues.put("version", Integer.valueOf(i2));
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e) {
            throw new DatabaseIOException(e);
        }
    }
}

package com.iceteck.silicompressorr;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.FileProvider;
import android.util.Log;
import com.iceteck.silicompressorr.videocompression.MediaController;
import com.one.cucumber.utils.C10723w;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: com.iceteck.silicompressorr.b */
/* loaded from: classes4.dex */
public class C7668b {

    /* renamed from: a */
    public static String f25507a = null;

    /* renamed from: b */
    static volatile C7668b f25508b = null;

    /* renamed from: c */
    private static final String f25509c = "b";

    /* renamed from: d */
    private static Context f25510d = null;

    /* renamed from: e */
    private static final String f25511e = ".iceteck.silicompressor.provider";

    public C7668b(Context context) {
        f25510d = context;
    }

    /* renamed from: a */
    public static C7668b m44200a(Context context) {
        if (f25508b == null) {
            synchronized (C7668b.class) {
                if (f25508b == null) {
                    f25508b = new C7669a(context).m44187a();
                }
            }
        }
        return f25508b;
    }

    /* renamed from: a */
    public String m44197a(String str, File file) {
        return m44188c(str, file);
    }

    /* renamed from: a */
    public String m44196a(String str, File file, boolean z) {
        String c = m44188c(str, file);
        if (z) {
            Log.d(f25509c, m44191b(str) ? "Source image file deleted" : "Error: Source image file not deleted.");
        }
        return c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static String m44192b(@AbstractC0208af Context context) {
        return context.getPackageName() + f25511e;
    }

    /* renamed from: a */
    public Bitmap m44198a(String str) throws IOException {
        return m44193a(str, false);
    }

    /* renamed from: a */
    public Bitmap m44193a(String str, boolean z) throws IOException {
        File file = new File(m44188c(str, new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Silicompressor/images")));
        Context context = f25510d;
        Bitmap bitmap = MediaStore.Images.Media.getBitmap(f25510d.getContentResolver(), FileProvider.getUriForFile(context, m44192b(context), file));
        if (z) {
            Log.d(f25509c, m44191b(str) ? "Source image file deleted" : "Error: Source image file not deleted.");
        }
        m44191b(file.getAbsolutePath());
        return bitmap;
    }

    /* renamed from: b */
    private static boolean m44191b(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }

    /* renamed from: a */
    public String m44195a(String str, String str2) throws URISyntaxException {
        return m44194a(str, str2, 0, 0, 0);
    }

    /* renamed from: a */
    public String m44194a(String str, String str2, int i, int i2, int i3) throws URISyntaxException {
        if (MediaController.m44182a().m44174a(str, new File(str2), i, i2, i3)) {
            Log.v(f25509c, "Video Conversion Complete");
        } else {
            Log.v(f25509c, "Video conversion in progress");
        }
        return MediaController.f25513a.getPath();
    }

    /* renamed from: a */
    private int m44199a(BitmapFactory.Options options, int i, int i2) {
        int i3;
        int i4 = options.outHeight;
        int i5 = options.outWidth;
        if (i4 > i2 || i5 > i) {
            i3 = Math.round(i4 / i2);
            int round = Math.round(i5 / i);
            if (i3 >= round) {
                i3 = round;
            }
        } else {
            i3 = 1;
        }
        while ((i5 * i4) / (i3 * i3) > i * i2 * 2) {
            i3++;
        }
        return i3;
    }

    /* renamed from: b */
    private String m44190b(String str, File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath() + "/IMG_" + new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + C10723w.f36402a;
    }

    /* renamed from: c */
    private String m44189c(String str) {
        Uri parse = Uri.parse(str);
        Cursor query = f25510d.getContentResolver().query(parse, null, null, null, null);
        if (query == null) {
            return parse.getPath();
        }
        query.moveToFirst();
        int columnIndex = query.getColumnIndex("_data");
        Log.i(f25509c, String.format("%d", Integer.valueOf(columnIndex)));
        String string = query.getString(columnIndex);
        query.close();
        return string;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:2|(2:7|(1:9)(3:10|(1:12)(1:13)|14))|6|15|(2:52|16)|44|19|22|(5:48|23|(1:25)(2:26|(1:28)(2:29|(1:31)))|32|33)|(2:50|34)|39|46|40|43|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0149, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x014a, code lost:
        r0.printStackTrace();
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m44188c(java.lang.String r18, java.io.File r19) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.iceteck.silicompressorr.C7668b.m44188c(java.lang.String, java.io.File):java.lang.String");
    }

    /* renamed from: a */
    public String m44201a(int i) throws IOException {
        Bitmap decodeResource = BitmapFactory.decodeResource(f25510d.getApplicationContext().getResources(), i);
        if (decodeResource == null) {
            return null;
        }
        String format = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.ENGLISH).format(new Date());
        File createTempFile = File.createTempFile("JPEG_" + format + AbstractC17582d.f55805a, C10723w.f36402a, Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES));
        decodeResource.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(createTempFile));
        Context context = f25510d;
        FileProvider.getUriForFile(context, m44192b(context), createTempFile);
        String c = m44188c(createTempFile.getAbsolutePath(), new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Silicompressor/images"));
        if (createTempFile.exists()) {
            m44191b(createTempFile.getAbsolutePath());
        }
        return c;
    }

    /* renamed from: com.iceteck.silicompressorr.b$a */
    /* loaded from: classes4.dex */
    public static class C7669a {

        /* renamed from: a */
        private final Context f25512a;

        C7669a(@AbstractC0208af Context context) {
            if (context != null) {
                this.f25512a = context.getApplicationContext();
                return;
            }
            throw new IllegalArgumentException("Context must not be null.");
        }

        /* renamed from: a */
        public C7668b m44187a() {
            return new C7668b(this.f25512a);
        }
    }
}

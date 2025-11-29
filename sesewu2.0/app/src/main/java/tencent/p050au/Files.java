package tencent.p050au;

import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.umeng.analytics.pro.UContent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* renamed from: tencent.au.e */
/* loaded from: classes.dex */
public final class Files {

    /* renamed from: a */
    public static final Files f5675a = new Files();

    /* renamed from: a */
    public final File m9822a(Context context, Uri uri) {
        String str;
        C5964j.m2153e(context, UContent.f3484Q);
        C5964j.m2153e(uri, "photoUri");
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        if (openInputStream != null) {
            C5964j.m2154d(openInputStream, "context.contentResolver.…m for a file: $photoUri\")");
            File file = new File(context.getCacheDir(), "EasyImage");
            if (!file.exists()) {
                file.mkdirs();
            }
            StringBuilder sb = new StringBuilder();
            StringBuilder T = outline.m3646T("ei_");
            T.append(System.currentTimeMillis());
            sb.append(T.toString());
            sb.append(".");
            if (C5964j.m2157a(uri.getScheme(), "content")) {
                str = MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
            } else {
                str = MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString());
            }
            sb.append(str);
            File file2 = new File(file, sb.toString());
            file2.createNewFile();
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                byte[] bArr = new byte[1024];
                for (int read = openInputStream.read(bArr); read > 0; read = openInputStream.read(bArr)) {
                    fileOutputStream.write(bArr, 0, read);
                }
                fileOutputStream.close();
                openInputStream.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return file2;
        }
        throw new IOException(outline.m3664B("Could not open input stream for a file: ", uri));
    }
}

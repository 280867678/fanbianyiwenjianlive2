package ren.yale.android.cachewebviewlib.p330b;

import android.text.TextUtils;
import com.lzy.okgo.model.HttpHeaders;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStream;
import okio.ByteString;
import okio.GzipSource;
import okio.Okio;

/* renamed from: ren.yale.android.cachewebviewlib.b.f */
/* loaded from: classes2.dex */
public class OKHttpFile {

    /* renamed from: a */
    private static final int f34036a = 0;

    /* renamed from: b */
    private static final int f34037b = 1;

    /* renamed from: a */
    public static InputStream m552a(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String hex = ByteString.encodeUtf8(str.toString()).md5().hex();
        String absolutePath = file.getAbsolutePath();
        File file2 = new File(absolutePath, hex + ".0");
        String absolutePath2 = file.getAbsolutePath();
        StringBuilder sb = new StringBuilder();
        sb.append(hex);
        sb.append(".");
        boolean z = true;
        sb.append(1);
        File file3 = new File(absolutePath2, sb.toString());
        if (file2.exists() && file3.exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(file2), 1024);
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        if (readLine.contains(HttpHeaders.HEAD_KEY_CONTENT_ENCODING) && readLine.contains("gzip")) {
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                return !z ? new FileInputStream(file3) : Okio.m707a(new GzipSource(Okio.m716a(file3))).mo647h();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}

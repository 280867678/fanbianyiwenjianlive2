package ren.yale.android.cachewebviewlib.j;

import android.text.TextUtils;
import com.lzy.okgo.model.HttpHeaders;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.InputStream;
import okio.ByteString;
import okio.k;
import okio.o;

/* compiled from: OKHttpFile.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static final int f10625a = 0;

    /* renamed from: b  reason: collision with root package name */
    private static final int f10626b = 1;

    public static InputStream a(File file, String str) {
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
                return !z ? new FileInputStream(file3) : o.a(new k(o.c(file3))).s();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}

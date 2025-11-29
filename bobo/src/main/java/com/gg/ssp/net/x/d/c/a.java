package com.gg.ssp.net.x.d.c;

import android.net.Uri;
import android.text.TextUtils;
import com.amazonaws.services.s3.util.Mimetypes;
import com.gg.ssp.net.x.a.b.f;
import java.io.File;
import java.io.FileInputStream;
import java.net.HttpURLConnection;

/* compiled from: FileBody */
public class a extends b {
    private File a;
    private String b;

    public a(File file, String str) {
        super(new FileInputStream(file));
        this.a = file;
        this.b = str;
    }

    @Override // com.gg.ssp.net.x.d.c.f, com.gg.ssp.net.x.d.c.b
    public void a(String str) {
        this.b = str;
    }

    @Override // com.gg.ssp.net.x.d.c.f, com.gg.ssp.net.x.d.c.b
    public String a() {
        if (TextUtils.isEmpty(this.b)) {
            this.b = a(this.a);
        }
        return this.b;
    }

    public static String a(File file) {
        String str;
        try {
            str = HttpURLConnection.guessContentTypeFromName(Uri.encode(file.getName(), "-![.:/,?&=]"));
        } catch (Exception e) {
            f.b(e.toString());
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return Mimetypes.MIMETYPE_OCTET_STREAM;
        }
        return str.replaceFirst("\\/jpg$", "/jpeg");
    }
}

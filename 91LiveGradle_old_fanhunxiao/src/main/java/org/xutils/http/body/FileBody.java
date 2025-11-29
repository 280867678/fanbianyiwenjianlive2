package org.xutils.http.body;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;

public class FileBody extends InputStreamBody {
    private String contentType;
    private File file;

    public FileBody(File file2) throws IOException {
        this(file2, null);
    }

    public FileBody(File file2, String str) throws IOException {
        super(new FileInputStream(file2));
        this.file = file2;
        this.contentType = str;
    }

    @Override // org.xutils.http.body.RequestBody, org.xutils.http.body.InputStreamBody
    public void setContentType(String str) {
        this.contentType = str;
    }

    @Override // org.xutils.http.body.RequestBody, org.xutils.http.body.InputStreamBody
    public String getContentType() {
        if (TextUtils.isEmpty(this.contentType)) {
            this.contentType = getFileContentType(this.file);
        }
        return this.contentType;
    }

    public static String getFileContentType(File file2) {
        String guessContentTypeFromName = HttpURLConnection.guessContentTypeFromName(file2.getName());
        if (TextUtils.isEmpty(guessContentTypeFromName)) {
            return "application/octet-stream";
        }
        return guessContentTypeFromName.replaceFirst("\\/jpg$", "/jpeg");
    }
}

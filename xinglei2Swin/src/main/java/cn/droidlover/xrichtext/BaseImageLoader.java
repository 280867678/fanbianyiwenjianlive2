package cn.droidlover.xrichtext;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class BaseImageLoader implements ImageLoader {
    protected static final String ALLOWED_URI_CHARS = "@#&=*+-_.,:!?()/~'%";
    public static final int DEFAULT_BUFFER_SIZE = 32768;
    public static final int DEFAULT_HTTP_CONNECT_TIMEOUT = 5000;
    public static final int DEFAULT_HTTP_READ_TIMEOUT = 20000;
    protected final int connectTimeout;
    protected final Context context;
    protected final int readTimeout;

    public BaseImageLoader(Context context) {
        this(context, 5000, DEFAULT_HTTP_READ_TIMEOUT);
    }

    public BaseImageLoader(Context context, int i, int i2) {
        this.context = context.getApplicationContext();
        this.connectTimeout = i;
        this.readTimeout = i2;
    }

    public Bitmap getBitmap(String str) throws IOException {
        str = createConnection(str);
        try {
            Closeable inputStream = str.getInputStream();
            if (shouldBeProcessed(str)) {
                return BitmapFactory.decodeStream(new BufferedInputStream(inputStream, 32768));
            }
            closeSilently(inputStream);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Image request failed with response code ");
            stringBuilder.append(str.getResponseCode());
            throw new IOException(stringBuilder.toString());
        } catch (IOException e) {
            readAndCloseStream(str.getErrorStream());
            throw e;
        }
    }

    protected HttpURLConnection createConnection(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(Uri.encode(str, ALLOWED_URI_CHARS)).openConnection();
        httpURLConnection.setConnectTimeout(this.connectTimeout);
        httpURLConnection.setReadTimeout(this.readTimeout);
        return httpURLConnection;
    }

    protected boolean shouldBeProcessed(HttpURLConnection httpURLConnection) throws IOException {
        return httpURLConnection.getResponseCode() == 200 ? true : null;
    }

    public static void readAndCloseStream(java.io.InputStream r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = 32768; // 0x8000 float:4.5918E-41 double:1.61895E-319;
        r1 = new byte[r0];
    L_0x0005:
        r2 = 0;
        r2 = r4.read(r1, r2, r0);	 Catch:{ IOException -> 0x0013, all -> 0x000e }
        r3 = -1;
        if (r2 == r3) goto L_0x0013;
    L_0x000d:
        goto L_0x0005;
    L_0x000e:
        r0 = move-exception;
        closeSilently(r4);
        throw r0;
    L_0x0013:
        closeSilently(r4);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.droidlover.xrichtext.BaseImageLoader.readAndCloseStream(java.io.InputStream):void");
    }

    public static void closeSilently(java.io.Closeable r0) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        if (r0 == 0) goto L_0x0005;
    L_0x0002:
        r0.close();	 Catch:{ Exception -> 0x0005 }
    L_0x0005:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.droidlover.xrichtext.BaseImageLoader.closeSilently(java.io.Closeable):void");
    }
}

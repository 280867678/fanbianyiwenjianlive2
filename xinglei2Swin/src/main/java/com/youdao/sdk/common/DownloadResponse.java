package com.youdao.sdk.common;

import com.youdao.sdk.app.other.x;
import com.youdao.sdk.common.util.Streams;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.json.JSONObject;

public class DownloadResponse {
    private final JSONObject headers;
    private byte[] mBytes;
    private final long mContentLength;
    private final Header[] mHeaders;
    private final int mStatusCode;

    public DownloadResponse(HttpResponse httpResponse) {
        this.mBytes = new byte[0];
        Closeable byteArrayOutputStream = new ByteArrayOutputStream();
        Closeable closeable = null;
        try {
            Closeable bufferedInputStream = new BufferedInputStream(httpResponse.getEntity().getContent());
            try {
                Streams.copyContent(bufferedInputStream, byteArrayOutputStream);
                this.mBytes = byteArrayOutputStream.toByteArray();
                Streams.closeStream(bufferedInputStream);
                Streams.closeStream(byteArrayOutputStream);
                if (httpResponse.getStatusLine() != null) {
                    this.mStatusCode = httpResponse.getStatusLine().getStatusCode();
                } else {
                    this.mStatusCode = 0;
                }
                this.mContentLength = (long) this.mBytes.length;
                this.mHeaders = httpResponse.getAllHeaders();
                this.headers = null;
            } catch (Throwable th) {
                httpResponse = th;
                closeable = bufferedInputStream;
                Streams.closeStream(closeable);
                Streams.closeStream(byteArrayOutputStream);
                throw httpResponse;
            }
        } catch (Throwable th2) {
            httpResponse = th2;
            Streams.closeStream(closeable);
            Streams.closeStream(byteArrayOutputStream);
            throw httpResponse;
        }
    }

    public DownloadResponse(JSONObject jSONObject, String str) {
        this.mBytes = new byte[0];
        this.mHeaders = null;
        this.headers = jSONObject;
        try {
            this.mBytes = str.getBytes("UTF-8");
        } catch (JSONObject jSONObject2) {
            jSONObject2.printStackTrace();
        }
        this.mContentLength = (long) this.mBytes.length;
        this.mStatusCode = 200;
    }

    public byte[] getByteArray() {
        return this.mBytes;
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }

    public long getContentLength() {
        return this.mContentLength;
    }

    public Header[] getmHeaders() {
        return this.mHeaders;
    }

    public JSONObject getHeaders() {
        return this.headers;
    }

    public String getFirstHeader(x xVar) {
        Header[] headerArr = this.mHeaders;
        if (headerArr != null) {
            for (Header header : headerArr) {
                if (header.getName().equals(xVar.getKey())) {
                    return header.getValue();
                }
            }
        }
        JSONObject jSONObject = this.headers;
        if (jSONObject != null) {
            try {
                return jSONObject.getString(xVar.getKey());
            } catch (x xVar2) {
                YouDaoLog.w("json error occured", xVar2);
            }
        }
        return null;
    }
}

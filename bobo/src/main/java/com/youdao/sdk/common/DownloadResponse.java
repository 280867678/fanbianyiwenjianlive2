package com.youdao.sdk.common;

import com.youdao.sdk.app.other.x;
import com.youdao.sdk.common.util.Streams;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.json.JSONException;
import org.json.JSONObject;

public class DownloadResponse {
    private final JSONObject headers;
    private byte[] mBytes;
    private final long mContentLength;
    private final Header[] mHeaders;
    private final int mStatusCode;

    public DownloadResponse(HttpResponse httpResponse) {
        Throwable th;
        this.mBytes = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(httpResponse.getEntity().getContent());
            try {
                Streams.copyContent(bufferedInputStream2, byteArrayOutputStream);
                this.mBytes = byteArrayOutputStream.toByteArray();
                Streams.closeStream(bufferedInputStream2);
                Streams.closeStream(byteArrayOutputStream);
                if (httpResponse.getStatusLine() != null) {
                    this.mStatusCode = httpResponse.getStatusLine().getStatusCode();
                } else {
                    this.mStatusCode = 0;
                }
                this.mContentLength = (long) this.mBytes.length;
                this.mHeaders = httpResponse.getAllHeaders();
                this.headers = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = bufferedInputStream2;
                Streams.closeStream(bufferedInputStream);
                Streams.closeStream(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            Streams.closeStream(bufferedInputStream);
            Streams.closeStream(byteArrayOutputStream);
            throw th;
        }
    }

    public DownloadResponse(JSONObject jSONObject, String str) {
        this.mBytes = new byte[0];
        this.mHeaders = null;
        this.headers = jSONObject;
        try {
            this.mBytes = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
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
        if (jSONObject == null) {
            return null;
        }
        try {
            return jSONObject.getString(xVar.getKey());
        } catch (JSONException e) {
            YouDaoLog.w("json error occured", e);
            return null;
        }
    }
}

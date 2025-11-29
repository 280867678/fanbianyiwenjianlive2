package com.tencent.qcloud.core.http;

import com.tencent.qcloud.core.http.HttpLoggingInterceptor;
import com.tencent.qcloud.core.logger.FileLogAdapter;
import com.tencent.qcloud.core.logger.QCloudLogger;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Response;

/* loaded from: classes2.dex */
public class HttpLogger implements HttpLoggingInterceptor.Logger {
    public boolean debuggable;
    public FileLogAdapter fileLogAdapter;
    public List<String> mRequestBufferLogs;
    public String tag;

    public HttpLogger(boolean z, String str) {
        this.debuggable = z;
        this.tag = str;
        this.mRequestBufferLogs = new ArrayList(10);
    }

    private synchronized void flushRequestBufferLogs() {
        synchronized (this.mRequestBufferLogs) {
            if (this.fileLogAdapter != null && this.mRequestBufferLogs.size() > 0) {
                for (String str : this.mRequestBufferLogs) {
                    this.fileLogAdapter.log(4, this.tag, str, null);
                }
                this.mRequestBufferLogs.clear();
            }
        }
    }

    @Override // com.tencent.qcloud.core.http.HttpLoggingInterceptor.Logger
    public void logException(Exception exc, String str) {
        QCloudLogger.m12408i(this.tag, str, new Object[0]);
        if (this.fileLogAdapter == null || exc == null) {
            synchronized (this.mRequestBufferLogs) {
                this.mRequestBufferLogs.clear();
            }
            return;
        }
        flushRequestBufferLogs();
        this.fileLogAdapter.log(4, this.tag, str, exc);
    }

    @Override // com.tencent.qcloud.core.http.HttpLoggingInterceptor.Logger
    public void logRequest(String str) {
        if (this.debuggable) {
            QCloudLogger.m12408i(this.tag, str, new Object[0]);
        }
        this.fileLogAdapter = (FileLogAdapter) QCloudLogger.getAdapter(FileLogAdapter.class);
        if (this.fileLogAdapter != null) {
            synchronized (this.mRequestBufferLogs) {
                this.mRequestBufferLogs.add(str);
            }
        }
    }

    @Override // com.tencent.qcloud.core.http.HttpLoggingInterceptor.Logger
    public void logResponse(Response response, String str) {
        if (this.debuggable) {
            QCloudLogger.m12408i(this.tag, str, new Object[0]);
        }
        if (this.fileLogAdapter == null || response == null || response.isSuccessful()) {
            synchronized (this.mRequestBufferLogs) {
                this.mRequestBufferLogs.clear();
            }
            return;
        }
        flushRequestBufferLogs();
        this.fileLogAdapter.log(4, this.tag, str, null);
    }

    public void setDebug(boolean z) {
        this.debuggable = z;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public HttpLogger(boolean z) {
        this(z, QCloudHttpClient.HTTP_LOG_TAG);
    }
}

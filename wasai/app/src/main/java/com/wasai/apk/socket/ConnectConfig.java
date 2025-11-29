package com.wasai.apk.socket;

import android.content.Context;
import com.tencent.imsdk.BaseConstants;

/* loaded from: classes2.dex */
public class ConnectConfig {
    private long connectionTimeout;

    /* renamed from: ip */
    private String f23241ip;
    private Context mContext;
    private int port;
    private int readBufferSize;

    public Context getContext() {
        return this.mContext;
    }

    String getIp() {
        return this.f23241ip;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getPort() {
        return this.port;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getReadBufferSize() {
        return this.readBufferSize;
    }

    public long getConnectionTimeout() {
        return this.connectionTimeout;
    }

    /* loaded from: classes2.dex */
    public static class Builder {
        private Context mContext;

        /* renamed from: ip */
        private String f23242ip = "";
        private int port = 12580;
        private int readBufferSize = 10240;
        private long connectionTimeout = BaseConstants.DEFAULT_MSG_TIMEOUT;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder(Context context) {
            this.mContext = context;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setConnectionTimeout(long j) {
            this.connectionTimeout = j;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setIp(String str) {
            this.f23242ip = str;
            return this;
        }

        public Builder setContext(Context context) {
            this.mContext = context;
            return this;
        }

        Builder setPort(int i) {
            this.port = i;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Builder setReadBufferSize(int i) {
            this.readBufferSize = i;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public ConnectConfig build() {
            ConnectConfig connectConfig = new ConnectConfig();
            connectConfig.connectionTimeout = this.connectionTimeout;
            connectConfig.f23241ip = this.f23242ip;
            connectConfig.port = this.port;
            connectConfig.mContext = this.mContext;
            connectConfig.readBufferSize = this.readBufferSize;
            return connectConfig;
        }
    }
}

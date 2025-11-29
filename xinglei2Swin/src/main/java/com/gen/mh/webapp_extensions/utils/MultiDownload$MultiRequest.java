package com.gen.mh.webapp_extensions.utils;

import com.gen.mh.webapps.utils.Request;

class MultiDownload$MultiRequest extends Request {
    private long loaded;
    private long requireLength;
    final /* synthetic */ MultiDownload this$0;

    MultiDownload$MultiRequest(MultiDownload multiDownload) {
        this.this$0 = multiDownload;
    }

    public void setRequireLength(long j) {
        this.requireLength = j;
    }

    public long getRequireLength() {
        return this.requireLength;
    }

    public void setLoaded(long j) {
        this.loaded = j;
    }

    public long getLoaded() {
        return this.loaded;
    }
}

package com.gen.mh.webapps.utils;

import com.gen.mh.webapps.listener.UploadListener;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;

class UploadUtils$UploadRequestBody extends RequestBody {
    private int mCurrentLength;
    private RequestBody requestBody;
    final /* synthetic */ UploadUtils this$0;
    private UploadListener uploadListener;

    public void setUploadListener(UploadListener uploadListener) {
        this.uploadListener = uploadListener;
    }

    public UploadUtils$UploadRequestBody(UploadUtils uploadUtils, RequestBody requestBody) {
        this.this$0 = uploadUtils;
        this.requestBody = requestBody;
    }

    public long contentLength() throws IOException {
        return this.requestBody.contentLength();
    }

    public MediaType contentType() {
        return this.requestBody.contentType();
    }

    public void writeTo(BufferedSink bufferedSink) throws IOException {
        final long contentLength = contentLength();
        bufferedSink = Okio.buffer(new ForwardingSink(bufferedSink) {
            public void write(Buffer buffer, long j) throws IOException {
                UploadUtils$UploadRequestBody uploadUtils$UploadRequestBody = UploadUtils$UploadRequestBody.this;
                uploadUtils$UploadRequestBody.mCurrentLength = (int) (((long) uploadUtils$UploadRequestBody.mCurrentLength) + j);
                if (UploadUtils$UploadRequestBody.this.uploadListener != null) {
                    UploadUtils$UploadRequestBody.this.uploadListener.onProgress((long) UploadUtils$UploadRequestBody.this.mCurrentLength, contentLength);
                }
                super.write(buffer, j);
            }
        });
        this.requestBody.writeTo(bufferedSink);
        bufferedSink.flush();
    }
}

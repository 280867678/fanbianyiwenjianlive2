package com.squareup.okhttp;

import com.squareup.okhttp.internal.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import okio.BufferedSink;
import org.apache.commons.cli.HelpFormatter;
import org.jsoup.helper.HttpConnection;

public final class MultipartBuilder {
    public static final MediaType ALTERNATIVE = MediaType.parse("multipart/alternative");
    public static final MediaType DIGEST = MediaType.parse("multipart/digest");
    public static final MediaType FORM = MediaType.parse(HttpConnection.MULTIPART_FORM_DATA);
    public static final MediaType MIXED = MediaType.parse("multipart/mixed");
    public static final MediaType PARALLEL = MediaType.parse("multipart/parallel");
    private final String boundary;
    private final List<RequestBody> partBodies;
    private final List<Headers> partHeaders;
    private MediaType type;

    private static final class MultipartRequestBody extends RequestBody {
        private final String boundary;
        private final MediaType contentType;
        private final List<RequestBody> partBodies;
        private final List<Headers> partHeaders;

        public MultipartRequestBody(MediaType mediaType, String str, List<Headers> list, List<RequestBody> list2) {
            if (mediaType != null) {
                this.boundary = str;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(mediaType);
                stringBuilder.append("; boundary=");
                stringBuilder.append(str);
                this.contentType = MediaType.parse(stringBuilder.toString());
                this.partHeaders = Util.immutableList((List) list);
                this.partBodies = Util.immutableList((List) list2);
                return;
            }
            throw new NullPointerException("type == null");
        }

        public MediaType contentType() {
            return this.contentType;
        }

        public void writeTo(BufferedSink bufferedSink) throws IOException {
            byte[] bytes = this.boundary.getBytes("UTF-8");
            int i = 0;
            boolean z = true;
            while (i < this.partHeaders.size()) {
                Headers headers = (Headers) this.partHeaders.get(i);
                RequestBody requestBody = (RequestBody) this.partBodies.get(i);
                writeBoundary(bufferedSink, bytes, z, false);
                writePart(bufferedSink, headers, requestBody);
                i++;
                z = false;
            }
            writeBoundary(bufferedSink, bytes, false, true);
        }

        private static void writeBoundary(BufferedSink bufferedSink, byte[] bArr, boolean z, boolean z2) throws IOException {
            String str = "\r\n";
            if (!z) {
                bufferedSink.writeUtf8(str);
            }
            z = HelpFormatter.DEFAULT_LONG_OPT_PREFIX;
            bufferedSink.writeUtf8(z);
            bufferedSink.write(bArr);
            if (z2) {
                bufferedSink.writeUtf8(z);
            } else {
                bufferedSink.writeUtf8(str);
            }
        }

        private void writePart(BufferedSink bufferedSink, Headers headers, RequestBody requestBody) throws IOException {
            String str = "\r\n";
            if (headers != null) {
                for (int i = 0; i < headers.size(); i++) {
                    bufferedSink.writeUtf8(headers.name(i)).writeUtf8(": ").writeUtf8(headers.value(i)).writeUtf8(str);
                }
            }
            headers = requestBody.contentType();
            if (headers != null) {
                bufferedSink.writeUtf8("Content-Type: ").writeUtf8(headers.toString()).writeUtf8(str);
            }
            long contentLength = requestBody.contentLength();
            if (contentLength != -1) {
                bufferedSink.writeUtf8("Content-Length: ").writeUtf8(Long.toString(contentLength)).writeUtf8(str);
            }
            bufferedSink.writeUtf8(str);
            requestBody.writeTo(bufferedSink);
        }
    }

    public MultipartBuilder() {
        this(UUID.randomUUID().toString());
    }

    public MultipartBuilder(String str) {
        this.type = MIXED;
        this.partHeaders = new ArrayList();
        this.partBodies = new ArrayList();
        this.boundary = str;
    }

    public MultipartBuilder type(MediaType mediaType) {
        if (mediaType == null) {
            throw new NullPointerException("type == null");
        } else if (mediaType.type().equals("multipart")) {
            this.type = mediaType;
            return this;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("multipart != ");
            stringBuilder.append(mediaType);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
    }

    public MultipartBuilder addPart(RequestBody requestBody) {
        return addPart(null, requestBody);
    }

    public MultipartBuilder addPart(Headers headers, RequestBody requestBody) {
        if (requestBody != null) {
            if (headers != null) {
                if (headers.get("Content-Type") != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
            }
            if (headers != null) {
                if (headers.get("Content-Length") != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Length");
                }
            }
            this.partHeaders.add(headers);
            this.partBodies.add(requestBody);
            return this;
        }
        throw new NullPointerException("body == null");
    }

    public RequestBody build() {
        if (!this.partHeaders.isEmpty()) {
            return new MultipartRequestBody(this.type, this.boundary, this.partHeaders, this.partBodies);
        }
        throw new IllegalStateException("Multipart body must have at least one part.");
    }
}

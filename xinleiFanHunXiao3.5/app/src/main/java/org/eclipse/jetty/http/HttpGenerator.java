package org.eclipse.jetty.http;

import com.seven.movie.commonres.utils.CommonUtils;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.io.InterruptedIOException;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.eclipse.jetty.http.HttpFields;
import org.eclipse.jetty.http.HttpStatus;
import org.eclipse.jetty.p144io.Buffer;
import org.eclipse.jetty.p144io.BufferCache;
import org.eclipse.jetty.p144io.BufferUtil;
import org.eclipse.jetty.p144io.Buffers;
import org.eclipse.jetty.p144io.ByteArrayBuffer;
import org.eclipse.jetty.p144io.EndPoint;
import org.eclipse.jetty.p144io.EofException;
import org.eclipse.jetty.util.StringUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes12.dex */
public class HttpGenerator extends AbstractGenerator {
    private static final int CHUNK_SPACE = 12;
    private static final byte[] CONNECTION_;
    private static final byte[] CONNECTION_CLOSE;
    private static final byte[] CONNECTION_KEEP_ALIVE;
    private static final byte[] CONTENT_LENGTH_0;
    private static final byte[] CRLF;
    private static final byte[] LAST_CHUNK;
    private static byte[] SERVER;
    private static final byte[] TRANSFER_ENCODING_CHUNKED;
    private static final Logger LOG = Log.getLogger(HttpGenerator.class);
    private static final Status[] __status = new Status[TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_OPENINQB];
    protected boolean _bypass = false;
    private boolean _needCRLF = false;
    private boolean _needEOC = false;
    private boolean _bufferChunked = false;

    static {
        int length = HttpVersions.HTTP_1_1_BUFFER.length();
        for (int i = 0; i < __status.length; i++) {
            HttpStatus.Code code = HttpStatus.getCode(i);
            if (code != null) {
                String message = code.getMessage();
                int i2 = length + 5;
                byte[] bArr = new byte[message.length() + i2 + 2];
                HttpVersions.HTTP_1_1_BUFFER.peek(0, bArr, 0, length);
                bArr[length + 0] = HttpTokens.SPACE;
                bArr[length + 1] = (byte) ((i / 100) + 48);
                bArr[length + 2] = (byte) (((i % 100) / 10) + 48);
                bArr[length + 3] = (byte) ((i % 10) + 48);
                bArr[length + 4] = HttpTokens.SPACE;
                for (int i3 = 0; i3 < message.length(); i3++) {
                    bArr[i2 + i3] = (byte) message.charAt(i3);
                }
                bArr[message.length() + i2] = HttpTokens.CARRIAGE_RETURN;
                bArr[length + 6 + message.length()] = 10;
                __status[i] = new Status();
                __status[i]._reason = new ByteArrayBuffer(bArr, i2, (bArr.length - length) - 7, 0);
                __status[i]._schemeCode = new ByteArrayBuffer(bArr, 0, i2, 0);
                __status[i]._responseLine = new ByteArrayBuffer(bArr, 0, bArr.length, 0);
            }
        }
        LAST_CHUNK = new byte[]{TarConstants.LF_NORMAL, HttpTokens.CARRIAGE_RETURN, 10, HttpTokens.CARRIAGE_RETURN, 10};
        CONTENT_LENGTH_0 = StringUtil.getBytes("Content-Length: 0\r\n");
        CONNECTION_KEEP_ALIVE = StringUtil.getBytes("Connection: keep-alive\r\n");
        CONNECTION_CLOSE = StringUtil.getBytes("Connection: close\r\n");
        CONNECTION_ = StringUtil.getBytes("Connection: ");
        CRLF = StringUtil.getBytes("\r\n");
        TRANSFER_ENCODING_CHUNKED = StringUtil.getBytes("Transfer-Encoding: chunked\r\n");
        SERVER = StringUtil.getBytes("Server: Jetty(7.0.x)\r\n");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes12.dex */
    public static class Status {
        Buffer _reason;
        Buffer _responseLine;
        Buffer _schemeCode;

        private Status() {
        }
    }

    public static Buffer getReasonBuffer(int i) {
        Status[] statusArr = __status;
        Status status = i < statusArr.length ? statusArr[i] : null;
        if (status != null) {
            return status._reason;
        }
        return null;
    }

    public static void setServerVersion(String str) {
        SERVER = StringUtil.getBytes("Server: Jetty(" + str + ")\r\n");
    }

    public HttpGenerator(Buffers buffers, EndPoint endPoint) {
        super(buffers, endPoint);
    }

    @Override // org.eclipse.jetty.http.AbstractGenerator, org.eclipse.jetty.http.Generator
    public void reset() {
        EndPoint endPoint;
        Boolean bool = this._persistent;
        if (bool != null && !bool.booleanValue() && (endPoint = this._endp) != null && !endPoint.isOutputShutdown()) {
            try {
                this._endp.shutdownOutput();
            } catch (IOException e) {
                LOG.ignore(e);
            }
        }
        super.reset();
        Buffer buffer = this._buffer;
        if (buffer != null) {
            buffer.clear();
        }
        Buffer buffer2 = this._header;
        if (buffer2 != null) {
            buffer2.clear();
        }
        if (this._content != null) {
            this._content = null;
        }
        this._bypass = false;
        this._needCRLF = false;
        this._needEOC = false;
        this._bufferChunked = false;
        this._method = null;
        this._uri = null;
        this._noContent = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009e  */
    @Override // org.eclipse.jetty.http.Generator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addContent(Buffer buffer, boolean z) throws IOException {
        Buffer buffer2;
        Buffer buffer3;
        if (this._noContent) {
            throw new IllegalStateException("NO CONTENT");
        } else if (this._last || this._state == 4) {
            LOG.warn("Ignoring extra content {}", buffer);
            buffer.clear();
        } else {
            this._last = z;
            Buffer buffer4 = this._content;
            if ((buffer4 != null && buffer4.length() > 0) || this._bufferChunked) {
                if (!this._endp.isOutputShutdown()) {
                    flushBuffer();
                    Buffer buffer5 = this._content;
                    if (buffer5 != null && buffer5.length() > 0) {
                        if (this._bufferChunked) {
                            buffer2 = this._buffers.getBuffer(this._content.length() + 12 + buffer.length());
                            buffer2.put(this._content);
                            buffer2.put(HttpTokens.CRLF);
                            BufferUtil.putHexInt(buffer2, buffer.length());
                            buffer2.put(HttpTokens.CRLF);
                            buffer2.put(buffer);
                        } else {
                            buffer2 = this._buffers.getBuffer(this._content.length() + buffer.length());
                            buffer2.put(this._content);
                            buffer2.put(buffer);
                        }
                        this._content = buffer2;
                        this._contentWritten += buffer2.length();
                        if (!this._head) {
                            buffer2.clear();
                            this._content = null;
                            return;
                        } else if (this._endp != null && (((buffer3 = this._buffer) == null || buffer3.length() == 0) && this._content.length() > 0 && (this._last || (isCommitted() && this._content.length() > 1024)))) {
                            this._bypass = true;
                            return;
                        } else if (!this._bufferChunked) {
                            if (this._buffer == null) {
                                this._buffer = this._buffers.getBuffer();
                            }
                            this._content.skip(this._buffer.put(this._content));
                            if (this._content.length() == 0) {
                                this._content = null;
                                return;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                } else {
                    throw new EofException();
                }
            }
            buffer2 = buffer;
            this._content = buffer2;
            this._contentWritten += buffer2.length();
            if (!this._head) {
            }
        }
    }

    public void sendResponse(Buffer buffer) throws IOException {
        Buffer buffer2;
        if (this._noContent || this._state != 0 || (((buffer2 = this._content) != null && buffer2.length() > 0) || this._bufferChunked || this._head)) {
            throw new IllegalStateException();
        }
        this._last = true;
        this._content = buffer;
        this._bypass = true;
        this._state = 3;
        long length = buffer.length();
        this._contentWritten = length;
        this._contentLength = length;
    }

    @Override // org.eclipse.jetty.http.AbstractGenerator
    public int prepareUncheckedAddContent() throws IOException {
        if (this._noContent || this._last || this._state == 4) {
            return -1;
        }
        Buffer buffer = this._content;
        if ((buffer != null && buffer.length() > 0) || this._bufferChunked) {
            flushBuffer();
            if ((buffer != null && buffer.length() > 0) || this._bufferChunked) {
                throw new IllegalStateException("FULL");
            }
        }
        if (this._buffer == null) {
            this._buffer = this._buffers.getBuffer();
        }
        this._contentWritten -= this._buffer.length();
        if (this._head) {
            return Integer.MAX_VALUE;
        }
        return this._buffer.space() - (this._contentLength == -2 ? 12 : 0);
    }

    @Override // org.eclipse.jetty.http.AbstractGenerator, org.eclipse.jetty.http.Generator
    public boolean isBufferFull() {
        Buffer buffer;
        return super.isBufferFull() || this._bufferChunked || this._bypass || (this._contentLength == -2 && (buffer = this._buffer) != null && buffer.space() < 12);
    }

    public void send1xx(int i) throws IOException {
        if (this._state == 0) {
            if (i < 100 || i > 199) {
                throw new IllegalArgumentException("!1xx");
            }
            Status status = __status[i];
            if (status != null) {
                if (this._header == null) {
                    this._header = this._buffers.getHeader();
                }
                this._header.put(status._responseLine);
                this._header.put(HttpTokens.CRLF);
                while (this._header.length() > 0) {
                    try {
                        int flush = this._endp.flush(this._header);
                        if (flush < 0) {
                            throw new EofException();
                        } else if (flush == 0) {
                            Thread.sleep(100L);
                        }
                    } catch (InterruptedException e) {
                        LOG.debug(e);
                        throw new InterruptedIOException(e.toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException(i + "?");
        }
    }

    @Override // org.eclipse.jetty.http.AbstractGenerator
    public boolean isRequest() {
        return this._method != null;
    }

    @Override // org.eclipse.jetty.http.AbstractGenerator
    public boolean isResponse() {
        return this._method == null;
    }

    @Override // org.eclipse.jetty.http.AbstractGenerator, org.eclipse.jetty.http.Generator
    public void completeHeader(HttpFields httpFields, boolean z) throws IOException {
        boolean z2;
        boolean z3;
        boolean z4;
        HttpFields.Field field;
        HttpFields.Field field2;
        long j;
        if (this._state == 0) {
            if (isResponse() && this._status == 0) {
                throw new EofException();
            } else if (!this._last || z) {
                this._last |= z;
                if (this._header == null) {
                    this._header = this._buffers.getHeader();
                }
                try {
                    int i = 48;
                    StringBuilder sb = null;
                    boolean z5 = false;
                    if (isRequest()) {
                        this._persistent = true;
                        if (this._version == 9) {
                            this._contentLength = 0L;
                            this._header.put(this._method);
                            this._header.put(HttpTokens.SPACE);
                            this._header.put(this._uri.getBytes("UTF-8"));
                            this._header.put(HttpTokens.CRLF);
                            this._state = 3;
                            this._noContent = true;
                            return;
                        }
                        this._header.put(this._method);
                        this._header.put(HttpTokens.SPACE);
                        this._header.put(this._uri.getBytes("UTF-8"));
                        this._header.put(HttpTokens.SPACE);
                        this._header.put(this._version == 10 ? HttpVersions.HTTP_1_0_BUFFER : HttpVersions.HTTP_1_1_BUFFER);
                        this._header.put(HttpTokens.CRLF);
                    } else if (this._version == 9) {
                        this._persistent = false;
                        this._contentLength = -1L;
                        this._state = 2;
                        return;
                    } else {
                        if (this._persistent == null) {
                            this._persistent = Boolean.valueOf(this._version > 10);
                        }
                        Status status = this._status < __status.length ? __status[this._status] : null;
                        if (status == null) {
                            this._header.put(HttpVersions.HTTP_1_1_BUFFER);
                            this._header.put(HttpTokens.SPACE);
                            this._header.put((byte) ((this._status / 100) + 48));
                            this._header.put((byte) (((this._status % 100) / 10) + 48));
                            this._header.put((byte) ((this._status % 10) + 48));
                            this._header.put(HttpTokens.SPACE);
                            if (this._reason == null) {
                                this._header.put((byte) ((this._status / 100) + 48));
                                this._header.put((byte) (((this._status % 100) / 10) + 48));
                                this._header.put((byte) ((this._status % 10) + 48));
                            } else {
                                this._header.put(this._reason);
                            }
                            this._header.put(HttpTokens.CRLF);
                        } else if (this._reason == null) {
                            this._header.put(status._responseLine);
                        } else {
                            this._header.put(status._schemeCode);
                            this._header.put(this._reason);
                            this._header.put(HttpTokens.CRLF);
                        }
                        if (this._status < 200 && this._status >= 100) {
                            this._noContent = true;
                            this._content = null;
                            if (this._buffer != null) {
                                this._buffer.clear();
                            }
                            if (this._status != 101) {
                                this._header.put(HttpTokens.CRLF);
                                this._state = 2;
                                return;
                            }
                        } else if (this._status == 204 || this._status == 304) {
                            this._noContent = true;
                            this._content = null;
                            if (this._buffer != null) {
                                this._buffer.clear();
                            }
                        }
                    }
                    if (this._status >= 200 && this._date != null) {
                        this._header.put(HttpHeaders.DATE_BUFFER);
                        this._header.put(HttpTokens.COLON);
                        this._header.put(HttpTokens.SPACE);
                        this._header.put(this._date);
                        this._header.put(CRLF);
                    }
                    if (httpFields != null) {
                        int size = httpFields.size();
                        HttpFields.Field field3 = null;
                        HttpFields.Field field4 = null;
                        int i2 = 0;
                        z4 = false;
                        z5 = false;
                        z3 = false;
                        z2 = false;
                        while (i2 < size) {
                            HttpFields.Field field5 = httpFields.getField(i2);
                            if (field5 != null) {
                                int nameOrdinal = field5.getNameOrdinal();
                                if (nameOrdinal == 1) {
                                    if (isRequest()) {
                                        field5.putTo(this._header);
                                    }
                                    int valueOrdinal = field5.getValueOrdinal();
                                    if (valueOrdinal != -1) {
                                        if (valueOrdinal != 1) {
                                            if (valueOrdinal != 5) {
                                                if (valueOrdinal != 11) {
                                                    if (sb == null) {
                                                        sb = new StringBuilder();
                                                    } else {
                                                        sb.append(',');
                                                    }
                                                    sb.append(field5.getValue());
                                                } else if (isResponse()) {
                                                    field5.putTo(this._header);
                                                }
                                            } else if (this._version == 10) {
                                                if (isResponse()) {
                                                    this._persistent = true;
                                                }
                                                z5 = true;
                                            }
                                        }
                                        if (isResponse()) {
                                            this._persistent = false;
                                        }
                                        if (!this._persistent.booleanValue() && isResponse() && this._contentLength == -3) {
                                            this._contentLength = -1L;
                                        }
                                        z3 = true;
                                    } else {
                                        String[] split = field5.getValue().split(CommonUtils.COMMA_STR);
                                        for (int i3 = 0; split != null && i3 < split.length; i3++) {
                                            BufferCache.CachedBuffer cachedBuffer = HttpHeaderValues.CACHE.get(split[i3].trim());
                                            if (cachedBuffer != null) {
                                                int ordinal = cachedBuffer.getOrdinal();
                                                if (ordinal == 1) {
                                                    if (isResponse()) {
                                                        this._persistent = false;
                                                    }
                                                    if (!this._persistent.booleanValue() && isResponse() && this._contentLength == -3) {
                                                        this._contentLength = -1L;
                                                    }
                                                    z5 = false;
                                                    z3 = true;
                                                } else if (ordinal != 5) {
                                                    if (sb == null) {
                                                        sb = new StringBuilder();
                                                    } else {
                                                        sb.append(',');
                                                    }
                                                    sb.append(split[i3]);
                                                } else if (this._version == 10) {
                                                    if (isResponse()) {
                                                        this._persistent = true;
                                                    }
                                                    z5 = true;
                                                }
                                            } else {
                                                if (sb == null) {
                                                    sb = new StringBuilder();
                                                } else {
                                                    sb.append(',');
                                                }
                                                sb.append(split[i3]);
                                            }
                                        }
                                    }
                                } else if (nameOrdinal != 5) {
                                    if (nameOrdinal == 12) {
                                        this._contentLength = field5.getLongValue();
                                        if (this._contentLength >= this._contentWritten && (!this._last || this._contentLength == this._contentWritten)) {
                                            field3 = field5;
                                            field5.putTo(this._header);
                                        }
                                        field3 = null;
                                        field5.putTo(this._header);
                                    } else if (nameOrdinal == 16) {
                                        if (BufferUtil.isPrefix(MimeTypes.MULTIPART_BYTERANGES_BUFFER, field5.getValueBuffer())) {
                                            this._contentLength = -4L;
                                        }
                                        field5.putTo(this._header);
                                        z4 = true;
                                    } else if (nameOrdinal != i) {
                                        field5.putTo(this._header);
                                    } else if (getSendServerVersion()) {
                                        field5.putTo(this._header);
                                        z2 = true;
                                    }
                                } else if (this._version == 11) {
                                    field4 = field5;
                                }
                            }
                            i2++;
                            i = 48;
                        }
                        field = field3;
                        field2 = field4;
                    } else {
                        field2 = null;
                        sb = null;
                        field = null;
                        z4 = false;
                        z5 = false;
                        z3 = false;
                        z2 = false;
                    }
                    int i4 = (int) this._contentLength;
                    if (i4 != -3) {
                        if (i4 != -2) {
                            if (i4 == -1) {
                                this._persistent = Boolean.valueOf(isRequest());
                            } else if (i4 == 0 && field == null && isResponse() && this._status >= 200 && this._status != 204 && this._status != 304) {
                                this._header.put(CONTENT_LENGTH_0);
                            }
                        }
                    } else if (this._contentWritten == 0 && isResponse() && (this._status < 200 || this._status == 204 || this._status == 304)) {
                        this._contentLength = 0L;
                    } else if (this._last) {
                        this._contentLength = this._contentWritten;
                        if (field == null && ((isResponse() || this._contentLength > 0 || z4) && !this._noContent)) {
                            this._header.put(HttpHeaders.CONTENT_LENGTH_BUFFER);
                            this._header.put(HttpTokens.COLON);
                            this._header.put(HttpTokens.SPACE);
                            BufferUtil.putDecLong(this._header, this._contentLength);
                            this._header.put(HttpTokens.CRLF);
                        }
                    } else {
                        if (this._persistent.booleanValue() && this._version >= 11) {
                            j = -2;
                            this._contentLength = j;
                            if (isRequest() && this._contentLength == -1) {
                                this._contentLength = 0L;
                                this._noContent = true;
                            }
                        }
                        j = -1;
                        this._contentLength = j;
                        if (isRequest()) {
                            this._contentLength = 0L;
                            this._noContent = true;
                        }
                    }
                    if (this._contentLength == -2) {
                        if (field2 == null || 2 == field2.getValueOrdinal()) {
                            this._header.put(TRANSFER_ENCODING_CHUNKED);
                        } else if (field2.getValue().endsWith("chunked")) {
                            field2.putTo(this._header);
                        } else {
                            throw new IllegalArgumentException("BAD TE");
                        }
                    }
                    if (this._contentLength == -1) {
                        this._persistent = false;
                    }
                    if (isResponse()) {
                        if (!this._persistent.booleanValue() && (z3 || this._version > 10)) {
                            this._header.put(CONNECTION_CLOSE);
                            if (sb != null) {
                                this._header.setPutIndex(this._header.putIndex() - 2);
                                this._header.put((byte) 44);
                                this._header.put(sb.toString().getBytes());
                                this._header.put(CRLF);
                            }
                        } else if (z5) {
                            this._header.put(CONNECTION_KEEP_ALIVE);
                            if (sb != null) {
                                this._header.setPutIndex(this._header.putIndex() - 2);
                                this._header.put((byte) 44);
                                this._header.put(sb.toString().getBytes());
                                this._header.put(CRLF);
                            }
                        } else if (sb != null) {
                            this._header.put(CONNECTION_);
                            this._header.put(sb.toString().getBytes());
                            this._header.put(CRLF);
                        }
                    }
                    if (!z2 && this._status > 199 && getSendServerVersion()) {
                        this._header.put(SERVER);
                    }
                    this._header.put(HttpTokens.CRLF);
                    this._state = 2;
                } catch (ArrayIndexOutOfBoundsException e) {
                    throw new RuntimeException("Header>" + this._header.capacity(), e);
                }
            } else {
                throw new IllegalStateException("last?");
            }
        }
    }

    @Override // org.eclipse.jetty.http.AbstractGenerator, org.eclipse.jetty.http.Generator
    public void complete() throws IOException {
        if (this._state != 4) {
            super.complete();
            if (this._state < 3) {
                this._state = 3;
                if (this._contentLength == -2) {
                    this._needEOC = true;
                }
            }
            flushBuffer();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0123, code lost:
        return r0;
     */
    @Override // org.eclipse.jetty.http.AbstractGenerator, org.eclipse.jetty.http.Generator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int flushBuffer() throws IOException {
        try {
            if (this._state != 0) {
                prepareBuffers();
                if (this._endp == null) {
                    if (this._needCRLF && this._buffer != null) {
                        this._buffer.put(HttpTokens.CRLF);
                    }
                    if (this._needEOC && this._buffer != null && !this._head) {
                        this._buffer.put(LAST_CHUNK);
                    }
                    this._needCRLF = false;
                    this._needEOC = false;
                    return 0;
                }
                int flushMask = flushMask();
                int i = 0;
                int i2 = -1;
                while (true) {
                    switch (flushMask) {
                        case 0:
                            if (this._header != null) {
                                this._header.clear();
                            }
                            this._bypass = false;
                            this._bufferChunked = false;
                            if (this._buffer != null) {
                                this._buffer.clear();
                                if (this._contentLength == -2) {
                                    this._buffer.setPutIndex(12);
                                    this._buffer.setGetIndex(12);
                                    if (!(this._content == null || this._content.length() >= this._buffer.space() || this._state == 3)) {
                                        this._buffer.put(this._content);
                                        this._content.clear();
                                        this._content = null;
                                    }
                                }
                            }
                            if (this._needCRLF || this._needEOC || !(this._content == null || this._content.length() == 0)) {
                                prepareBuffers();
                            } else {
                                if (this._state == 3) {
                                    this._state = 4;
                                }
                                if (this._state == 4 && this._persistent != null && !this._persistent.booleanValue() && this._status != 100 && this._method == null) {
                                    this._endp.shutdownOutput();
                                }
                            }
                            i2 = 0;
                            break;
                        case 1:
                            i2 = this._endp.flush(this._content);
                            break;
                        case 2:
                            i2 = this._endp.flush(this._buffer);
                            break;
                        case 3:
                            i2 = this._endp.flush(this._buffer, this._content, null);
                            break;
                        case 4:
                            i2 = this._endp.flush(this._header);
                            break;
                        case 5:
                            i2 = this._endp.flush(this._header, this._content, null);
                            break;
                        case 6:
                            i2 = this._endp.flush(this._header, this._buffer, null);
                            break;
                        case 7:
                            throw new IllegalStateException();
                    }
                    if (i2 > 0) {
                        i += i2;
                    }
                    int flushMask2 = flushMask();
                    if (i2 > 0 || (flushMask2 != 0 && flushMask == 0)) {
                        flushMask = flushMask2;
                    }
                }
            } else {
                throw new IllegalStateException("State==HEADER");
            }
        } catch (IOException e) {
            LOG.ignore(e);
            if (e instanceof EofException) {
                throw e;
            }
            throw new EofException(e);
        }
    }

    private int flushMask() {
        Buffer buffer;
        Buffer buffer2 = this._header;
        int i = 0;
        int i2 = (buffer2 == null || buffer2.length() <= 0) ? 0 : 4;
        Buffer buffer3 = this._buffer;
        int i3 = i2 | ((buffer3 == null || buffer3.length() <= 0) ? 0 : 2);
        if (this._bypass && (buffer = this._content) != null && buffer.length() > 0) {
            i = 1;
        }
        return i3 | i;
    }

    private void prepareBuffers() {
        Buffer buffer;
        Buffer buffer2;
        Buffer buffer3;
        int length;
        Buffer buffer4;
        Buffer buffer5;
        Buffer buffer6;
        Buffer buffer7;
        if (!this._bufferChunked) {
            if (!this._bypass && (buffer6 = this._content) != null && buffer6.length() > 0 && (buffer7 = this._buffer) != null && buffer7.space() > 0) {
                this._content.skip(this._buffer.put(this._content));
                if (this._content.length() == 0) {
                    this._content = null;
                }
            }
            if (this._contentLength == -2) {
                if (!this._bypass || (!((buffer4 = this._buffer) == null || buffer4.length() == 0) || (buffer5 = this._content) == null)) {
                    Buffer buffer8 = this._buffer;
                    if (buffer8 != null && (length = buffer8.length()) > 0) {
                        this._bufferChunked = true;
                        if (this._buffer.getIndex() == 12) {
                            Buffer buffer9 = this._buffer;
                            buffer9.poke(buffer9.getIndex() - 2, HttpTokens.CRLF, 0, 2);
                            Buffer buffer10 = this._buffer;
                            buffer10.setGetIndex(buffer10.getIndex() - 2);
                            BufferUtil.prependHexInt(this._buffer, length);
                            if (this._needCRLF) {
                                Buffer buffer11 = this._buffer;
                                buffer11.poke(buffer11.getIndex() - 2, HttpTokens.CRLF, 0, 2);
                                Buffer buffer12 = this._buffer;
                                buffer12.setGetIndex(buffer12.getIndex() - 2);
                                this._needCRLF = false;
                            }
                        } else {
                            if (this._header == null) {
                                this._header = this._buffers.getHeader();
                            }
                            if (this._needCRLF) {
                                if (this._header.length() <= 0) {
                                    this._header.put(HttpTokens.CRLF);
                                    this._needCRLF = false;
                                } else {
                                    throw new IllegalStateException("EOC");
                                }
                            }
                            BufferUtil.putHexInt(this._header, length);
                            this._header.put(HttpTokens.CRLF);
                        }
                        if (this._buffer.space() >= 2) {
                            this._buffer.put(HttpTokens.CRLF);
                        } else {
                            this._needCRLF = true;
                        }
                    }
                } else {
                    int length2 = buffer5.length();
                    this._bufferChunked = true;
                    if (this._header == null) {
                        this._header = this._buffers.getHeader();
                    }
                    if (this._needCRLF) {
                        if (this._header.length() <= 0) {
                            this._header.put(HttpTokens.CRLF);
                            this._needCRLF = false;
                        } else {
                            throw new IllegalStateException("EOC");
                        }
                    }
                    BufferUtil.putHexInt(this._header, length2);
                    this._header.put(HttpTokens.CRLF);
                    this._needCRLF = true;
                }
                if (this._needEOC && ((buffer = this._content) == null || buffer.length() == 0)) {
                    if (this._header == null && this._buffer == null) {
                        this._header = this._buffers.getHeader();
                    }
                    if (this._needCRLF) {
                        if (this._buffer == null && (buffer3 = this._header) != null) {
                            int space = buffer3.space();
                            byte[] bArr = HttpTokens.CRLF;
                            if (space >= bArr.length) {
                                this._header.put(bArr);
                                this._needCRLF = false;
                            }
                        }
                        Buffer buffer13 = this._buffer;
                        if (buffer13 != null) {
                            int space2 = buffer13.space();
                            byte[] bArr2 = HttpTokens.CRLF;
                            if (space2 >= bArr2.length) {
                                this._buffer.put(bArr2);
                                this._needCRLF = false;
                            }
                        }
                    }
                    if (!this._needCRLF && this._needEOC) {
                        if (this._buffer == null && (buffer2 = this._header) != null) {
                            int space3 = buffer2.space();
                            byte[] bArr3 = LAST_CHUNK;
                            if (space3 >= bArr3.length) {
                                if (!this._head) {
                                    this._header.put(bArr3);
                                    this._bufferChunked = true;
                                }
                                this._needEOC = false;
                            }
                        }
                        Buffer buffer14 = this._buffer;
                        if (buffer14 != null) {
                            int space4 = buffer14.space();
                            byte[] bArr4 = LAST_CHUNK;
                            if (space4 >= bArr4.length) {
                                if (!this._head) {
                                    this._buffer.put(bArr4);
                                    this._bufferChunked = true;
                                }
                                this._needEOC = false;
                            }
                        }
                    }
                }
            }
        }
        Buffer buffer15 = this._content;
        if (buffer15 != null && buffer15.length() == 0) {
            this._content = null;
        }
    }

    public int getBytesBuffered() {
        Buffer buffer = this._header;
        int i = 0;
        int length = buffer == null ? 0 : buffer.length();
        Buffer buffer2 = this._buffer;
        int length2 = length + (buffer2 == null ? 0 : buffer2.length());
        Buffer buffer3 = this._content;
        if (buffer3 != null) {
            i = buffer3.length();
        }
        return length2 + i;
    }

    public boolean isEmpty() {
        Buffer buffer;
        Buffer buffer2;
        Buffer buffer3 = this._header;
        return (buffer3 == null || buffer3.length() == 0) && ((buffer = this._buffer) == null || buffer.length() == 0) && ((buffer2 = this._content) == null || buffer2.length() == 0);
    }

    public String toString() {
        Object[] objArr = new Object[5];
        objArr[0] = HttpGenerator.class.getSimpleName();
        objArr[1] = Integer.valueOf(this._state);
        Buffer buffer = this._header;
        int i = -1;
        objArr[2] = Integer.valueOf(buffer == null ? -1 : buffer.length());
        Buffer buffer2 = this._buffer;
        objArr[3] = Integer.valueOf(buffer2 == null ? -1 : buffer2.length());
        Buffer buffer3 = this._content;
        if (buffer3 != null) {
            i = buffer3.length();
        }
        objArr[4] = Integer.valueOf(i);
        return String.format("%s{s=%d,h=%d,b=%d,c=%d}", objArr);
    }
}

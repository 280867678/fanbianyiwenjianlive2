package org.bouncycastle.est;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import org.bouncycastle.util.Properties;
import org.bouncycastle.util.Strings;

public class ESTResponse {
    private static final Long ZERO = Long.valueOf(0);
    private String HttpVersion;
    private Long absoluteReadLimit;
    private Long contentLength;
    private final Headers headers;
    private InputStream inputStream;
    private final byte[] lineBuffer;
    private final ESTRequest originalRequest;
    private long read = 0;
    private final Source source;
    private int statusCode;
    private String statusMessage;

    private class PrintingInputStream extends InputStream {
        private final InputStream src;

        private PrintingInputStream(InputStream inputStream) {
            this.src = inputStream;
        }

        public int available() throws IOException {
            return this.src.available();
        }

        public void close() throws IOException {
            this.src.close();
        }

        public int read() throws IOException {
            return this.src.read();
        }
    }

    public ESTResponse(ESTRequest eSTRequest, Source source) throws IOException {
        InputStream inputStream;
        this.originalRequest = eSTRequest;
        this.source = source;
        if (source instanceof LimitedSource) {
            this.absoluteReadLimit = ((LimitedSource) source).getAbsoluteReadLimit();
        }
        Set asKeySet = Properties.asKeySet("org.bouncycastle.debug.est");
        if (!asKeySet.contains("input")) {
            if (!asKeySet.contains("all")) {
                inputStream = source.getInputStream();
                this.inputStream = inputStream;
                this.headers = new Headers();
                this.lineBuffer = new byte[1024];
                process();
            }
        }
        inputStream = new PrintingInputStream(source.getInputStream());
        this.inputStream = inputStream;
        this.headers = new Headers();
        this.lineBuffer = new byte[1024];
        process();
    }

    private void process() throws IOException {
        Long l;
        this.HttpVersion = readStringIncluding(' ');
        this.statusCode = Integer.parseInt(readStringIncluding(' '));
        this.statusMessage = readStringIncluding('\n');
        while (true) {
            String readStringIncluding = readStringIncluding('\n');
            if (readStringIncluding.length() <= 0) {
                break;
            }
            int indexOf = readStringIncluding.indexOf(58);
            if (indexOf > -1) {
                this.headers.add(Strings.toLowerCase(readStringIncluding.substring(0, indexOf).trim()), readStringIncluding.substring(indexOf + 1).trim());
            }
        }
        this.contentLength = getContentLength();
        int i = this.statusCode;
        if (i == 204 || i == 202) {
            l = this.contentLength;
            if (l == null) {
                this.contentLength = Long.valueOf(0);
            } else if (this.statusCode == 204) {
                if (l.longValue() > 0) {
                    throw new IOException("Got HTTP status 204 but Content-length > 0.");
                }
            }
        }
        l = this.contentLength;
        if (l != null) {
            if (l.equals(ZERO)) {
                this.inputStream = new InputStream() {
                    public int read() throws IOException {
                        return -1;
                    }
                };
            }
            StringBuilder stringBuilder;
            if (this.contentLength.longValue() >= 0) {
                if (this.absoluteReadLimit != null) {
                    if (this.contentLength.longValue() >= this.absoluteReadLimit.longValue()) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Content length longer than absolute read limit: ");
                        stringBuilder.append(this.absoluteReadLimit);
                        stringBuilder.append(" Content-Length: ");
                        stringBuilder.append(this.contentLength);
                        throw new IOException(stringBuilder.toString());
                    }
                }
                this.inputStream = wrapWithCounter(this.inputStream, this.absoluteReadLimit);
                if ("base64".equalsIgnoreCase(getHeader("content-transfer-encoding"))) {
                    this.inputStream = new CTEBase64InputStream(this.inputStream, getContentLength());
                    return;
                }
                return;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("Server returned negative content length: ");
            stringBuilder.append(this.absoluteReadLimit);
            throw new IOException(stringBuilder.toString());
        }
        throw new IOException("No Content-length header.");
    }

    public void close() throws IOException {
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            inputStream.close();
        }
        this.source.close();
    }

    public Long getContentLength() {
        String firstValue = this.headers.getFirstValue("Content-Length");
        if (firstValue == null) {
            return null;
        }
        try {
            firstValue = Long.valueOf(Long.parseLong(firstValue));
            return firstValue;
        } catch (RuntimeException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Content Length: '");
            stringBuilder.append(firstValue);
            stringBuilder.append("' invalid. ");
            stringBuilder.append(e.getMessage());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    public String getHeader(String str) {
        return this.headers.getFirstValue(str);
    }

    public Headers getHeaders() {
        return this.headers;
    }

    public String getHttpVersion() {
        return this.HttpVersion;
    }

    public InputStream getInputStream() {
        return this.inputStream;
    }

    public ESTRequest getOriginalRequest() {
        return this.originalRequest;
    }

    public Source getSource() {
        return this.source;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }

    protected String readStringIncluding(char c) throws IOException {
        int i = 0;
        while (true) {
            char read = this.inputStream.read();
            byte[] bArr = this.lineBuffer;
            int i2 = i + 1;
            bArr[i] = (byte) read;
            if (i2 >= bArr.length) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Server sent line > ");
                stringBuilder.append(this.lineBuffer.length);
                throw new IOException(stringBuilder.toString());
            } else if (read == c) {
                break;
            } else if (read <= '￿') {
                break;
            } else {
                i = i2;
            }
        }
        if (read != '￿') {
            return new String(this.lineBuffer, 0, i2).trim();
        }
        throw new EOFException();
    }

    protected InputStream wrapWithCounter(final InputStream inputStream, final Long l) {
        return new InputStream() {
            public void close() throws IOException {
                if (ESTResponse.this.contentLength != null) {
                    if (ESTResponse.this.contentLength.longValue() - 1 > ESTResponse.this.read) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Stream closed before limit fully read, Read: ");
                        stringBuilder.append(ESTResponse.this.read);
                        stringBuilder.append(" ContentLength: ");
                        stringBuilder.append(ESTResponse.this.contentLength);
                        throw new IOException(stringBuilder.toString());
                    }
                }
                if (inputStream.available() <= 0) {
                    inputStream.close();
                    return;
                }
                throw new IOException("Stream closed with extra content in pipe that exceeds content length.");
            }

            public int read() throws IOException {
                int read = inputStream.read();
                if (read > -1) {
                    ESTResponse.this.read = 1 + ESTResponse.this.read;
                    if (l != null) {
                        if (ESTResponse.this.read >= l.longValue()) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Absolute Read Limit exceeded: ");
                            stringBuilder.append(l);
                            throw new IOException(stringBuilder.toString());
                        }
                    }
                }
                return read;
            }
        };
    }
}

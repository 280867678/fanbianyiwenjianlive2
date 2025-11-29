package org.bouncycastle.mime;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.cli.HelpFormatter;
import org.bouncycastle.mime.encoding.Base64InputStream;
import org.bouncycastle.mime.encoding.QuotedPrintableInputStream;

/* loaded from: classes3.dex */
public class BasicMimeParser implements MimeParser {
    private final String boundary;
    private final String defaultContentTransferEncoding;
    private Headers headers;
    private boolean isMultipart;
    private final MimeParserContext parserContext;
    private final InputStream src;

    public BasicMimeParser(InputStream inputStream) throws IOException {
        this(null, new Headers(inputStream, "7bit"), inputStream);
    }

    public BasicMimeParser(Headers headers, InputStream inputStream) {
        this(null, headers, inputStream);
    }

    public BasicMimeParser(MimeParserContext mimeParserContext, InputStream inputStream) throws IOException {
        this(mimeParserContext, new Headers(inputStream, mimeParserContext.getDefaultContentTransferEncoding()), inputStream);
    }

    public BasicMimeParser(MimeParserContext mimeParserContext, Headers headers, InputStream inputStream) {
        String str;
        this.isMultipart = false;
        if (headers.isMultipart()) {
            this.isMultipart = true;
            str = headers.getBoundary();
        } else {
            str = null;
        }
        this.boundary = str;
        this.headers = headers;
        this.parserContext = mimeParserContext;
        this.src = inputStream;
        this.defaultContentTransferEncoding = mimeParserContext != null ? mimeParserContext.getDefaultContentTransferEncoding() : "7bit";
    }

    private InputStream processStream(Headers headers, InputStream inputStream) {
        return headers.getContentTransferEncoding().equals("base64") ? new Base64InputStream(inputStream) : headers.getContentTransferEncoding().equals("quoted-printable") ? new QuotedPrintableInputStream(inputStream) : inputStream;
    }

    public boolean isMultipart() {
        return this.isMultipart;
    }

    @Override // org.bouncycastle.mime.MimeParser
    public void parse(MimeParserListener mimeParserListener) throws IOException {
        MimeContext createContext = mimeParserListener.createContext(this.parserContext, this.headers);
        if (this.isMultipart) {
            MimeMultipartContext mimeMultipartContext = (MimeMultipartContext) createContext;
            String str = HelpFormatter.DEFAULT_LONG_OPT_PREFIX + this.boundary;
            LineReader lineReader = new LineReader(this.src);
            boolean z = false;
            int i = 0;
            while (true) {
                String readLine = lineReader.readLine();
                if (readLine != null && !HelpFormatter.DEFAULT_LONG_OPT_PREFIX.equals(readLine)) {
                    if (z) {
                        BoundaryLimitedInputStream boundaryLimitedInputStream = new BoundaryLimitedInputStream(this.src, this.boundary);
                        Headers headers = new Headers(boundaryLimitedInputStream, this.defaultContentTransferEncoding);
                        i++;
                        InputStream applyContext = mimeMultipartContext.createContext(i).applyContext(headers, boundaryLimitedInputStream);
                        mimeParserListener.object(this.parserContext, headers, processStream(headers, applyContext));
                        if (applyContext.read() >= 0) {
                            throw new IOException("MIME object not fully processed");
                        }
                    } else if (str.equals(readLine)) {
                        BoundaryLimitedInputStream boundaryLimitedInputStream2 = new BoundaryLimitedInputStream(this.src, this.boundary);
                        Headers headers2 = new Headers(boundaryLimitedInputStream2, this.defaultContentTransferEncoding);
                        i++;
                        InputStream applyContext2 = mimeMultipartContext.createContext(i).applyContext(headers2, boundaryLimitedInputStream2);
                        mimeParserListener.object(this.parserContext, headers2, processStream(headers2, applyContext2));
                        if (applyContext2.read() < 0) {
                            z = true;
                        } else {
                            throw new IOException("MIME object not fully processed");
                        }
                    } else {
                        continue;
                    }
                } else {
                    return;
                }
            }
        } else {
            InputStream applyContext3 = createContext.applyContext(this.headers, this.src);
            MimeParserContext mimeParserContext = this.parserContext;
            Headers headers3 = this.headers;
            mimeParserListener.object(mimeParserContext, headers3, processStream(headers3, applyContext3));
        }
    }
}

package org.eclipse.jetty.util;

import com.facebook.stetho.dumpapp.Framer;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.eclipse.jetty.http.HttpTokens;

public class MultiPartOutputStream extends FilterOutputStream {
    public static String MULTIPART_MIXED = "multipart/mixed";
    public static String MULTIPART_X_MIXED_REPLACE = "multipart/x-mixed-replace";
    private static final byte[] __CRLF = new byte[]{HttpTokens.CARRIAGE_RETURN, (byte) 10};
    private static final byte[] __DASHDASH = new byte[]{Framer.STDIN_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX};
    private String boundary;
    private byte[] boundaryBytes;
    private boolean inPart = false;

    public MultiPartOutputStream(OutputStream outputStream) throws IOException {
        super(outputStream);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("jetty");
        stringBuilder.append(System.identityHashCode(this));
        stringBuilder.append(Long.toString(System.currentTimeMillis(), 36));
        this.boundary = stringBuilder.toString();
        this.boundaryBytes = this.boundary.getBytes("ISO-8859-1");
        this.inPart = false;
    }

    public void close() throws IOException {
        if (this.inPart) {
            this.out.write(__CRLF);
        }
        this.out.write(__DASHDASH);
        this.out.write(this.boundaryBytes);
        this.out.write(__DASHDASH);
        this.out.write(__CRLF);
        this.inPart = false;
        super.close();
    }

    public String getBoundary() {
        return this.boundary;
    }

    public OutputStream getOut() {
        return this.out;
    }

    public void startPart(String str) throws IOException {
        if (this.inPart) {
            this.out.write(__CRLF);
        }
        this.inPart = true;
        this.out.write(__DASHDASH);
        this.out.write(this.boundaryBytes);
        this.out.write(__CRLF);
        if (str != null) {
            OutputStream outputStream = this.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Content-Type: ");
            stringBuilder.append(str);
            outputStream.write(stringBuilder.toString().getBytes("ISO-8859-1"));
        }
        this.out.write(__CRLF);
        this.out.write(__CRLF);
    }

    public void startPart(String str, String[] strArr) throws IOException {
        if (this.inPart) {
            this.out.write(__CRLF);
        }
        this.inPart = true;
        this.out.write(__DASHDASH);
        this.out.write(this.boundaryBytes);
        this.out.write(__CRLF);
        String str2 = "ISO-8859-1";
        if (str != null) {
            OutputStream outputStream = this.out;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Content-Type: ");
            stringBuilder.append(str);
            outputStream.write(stringBuilder.toString().getBytes(str2));
        }
        this.out.write(__CRLF);
        str = null;
        while (strArr != null && str < strArr.length) {
            this.out.write(strArr[str].getBytes(str2));
            this.out.write(__CRLF);
            str++;
        }
        this.out.write(__CRLF);
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.out.write(bArr, i, i2);
    }
}

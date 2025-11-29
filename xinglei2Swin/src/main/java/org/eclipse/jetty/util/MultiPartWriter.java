package org.eclipse.jetty.util;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

public class MultiPartWriter extends FilterWriter {
    public static String MULTIPART_MIXED = MultiPartOutputStream.MULTIPART_MIXED;
    public static String MULTIPART_X_MIXED_REPLACE = MultiPartOutputStream.MULTIPART_X_MIXED_REPLACE;
    private static final String __CRLF = "\r\n";
    private static final String __DASHDASH = "--";
    private String boundary;
    private boolean inPart = false;

    public MultiPartWriter(Writer writer) throws IOException {
        super(writer);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("jetty");
        stringBuilder.append(System.identityHashCode(this));
        stringBuilder.append(Long.toString(System.currentTimeMillis(), 36));
        this.boundary = stringBuilder.toString();
        this.inPart = false;
    }

    public void close() throws IOException {
        String str = "\r\n";
        if (this.inPart) {
            this.out.write(str);
        }
        String str2 = "--";
        this.out.write(str2);
        this.out.write(this.boundary);
        this.out.write(str2);
        this.out.write(str);
        this.inPart = false;
        super.close();
    }

    public String getBoundary() {
        return this.boundary;
    }

    public void startPart(String str) throws IOException {
        String str2 = "\r\n";
        if (this.inPart) {
            this.out.write(str2);
        }
        this.out.write("--");
        this.out.write(this.boundary);
        this.out.write(str2);
        this.out.write("Content-Type: ");
        this.out.write(str);
        this.out.write(str2);
        this.out.write(str2);
        this.inPart = true;
    }

    public void endPart() throws IOException {
        if (this.inPart) {
            this.out.write("\r\n");
        }
        this.inPart = false;
    }

    public void startPart(String str, String[] strArr) throws IOException {
        String str2 = "\r\n";
        if (this.inPart) {
            this.out.write(str2);
        }
        this.out.write("--");
        this.out.write(this.boundary);
        this.out.write(str2);
        this.out.write("Content-Type: ");
        this.out.write(str);
        this.out.write(str2);
        str = null;
        while (strArr != null && str < strArr.length) {
            this.out.write(strArr[str]);
            this.out.write(str2);
            str++;
        }
        this.out.write(str2);
        this.inPart = true;
    }
}

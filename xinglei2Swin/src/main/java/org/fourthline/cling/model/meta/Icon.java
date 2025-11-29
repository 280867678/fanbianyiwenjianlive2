package org.fourthline.cling.model.meta;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.logging.Logger;
import org.fourthline.cling.model.Validatable;
import org.fourthline.cling.model.types.BinHexDatatype;
import org.seamless.util.MimeType;
import org.seamless.util.URIUtil;
import org.seamless.util.io.IO;

public class Icon implements Validatable {
    private static final Logger log = Logger.getLogger(StateVariable.class.getName());
    private final byte[] data;
    private final int depth;
    private Device device;
    private final int height;
    private final MimeType mimeType;
    private final URI uri;
    private final int width;

    public Icon(String str, int i, int i2, int i3, URI uri) {
        str = (str == null || str.length() <= 0) ? null : MimeType.valueOf(str);
        this((MimeType) str, i, i2, i3, uri, null);
    }

    public Icon(String str, int i, int i2, int i3, URL url) throws IOException {
        this(str, i, i2, i3, new File(URIUtil.toURI(url)));
    }

    public Icon(String str, int i, int i2, int i3, File file) throws IOException {
        this(str, i, i2, i3, file.getName(), IO.readBytes(file));
    }

    public Icon(String str, int i, int i2, int i3, String str2, InputStream inputStream) throws IOException {
        this(str, i, i2, i3, str2, IO.readBytes(inputStream));
    }

    public Icon(String str, int i, int i2, int i3, String str2, byte[] bArr) {
        str = (str == null || str.length() <= 0) ? null : MimeType.valueOf(str);
        this((MimeType) str, i, i2, i3, URI.create(str2), bArr);
    }

    public Icon(String str, int i, int i2, int i3, String str2, String str3) {
        str3 = (str3 == null || str3.equals("")) ? null : new BinHexDatatype().valueOf(str3);
        this(str, i, i2, i3, str2, (byte[]) str3);
    }

    protected Icon(MimeType mimeType, int i, int i2, int i3, URI uri, byte[] bArr) {
        this.mimeType = mimeType;
        this.width = i;
        this.height = i2;
        this.depth = i3;
        this.uri = uri;
        this.data = bArr;
    }

    public MimeType getMimeType() {
        return this.mimeType;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int getDepth() {
        return this.depth;
    }

    public URI getUri() {
        return this.uri;
    }

    public byte[] getData() {
        return this.data;
    }

    public Device getDevice() {
        return this.device;
    }

    void setDevice(Device device) {
        if (this.device == null) {
            this.device = device;
            return;
        }
        throw new IllegalStateException("Final value has been set already, model is immutable");
    }

    public java.util.List<org.fourthline.cling.model.ValidationError> validate() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = org.fourthline.cling.model.meta.Icon.class;
        r1 = new java.util.ArrayList;
        r1.<init>();
        r2 = r7.getMimeType();
        r3 = "UPnP specification violation of: ";
        if (r2 != 0) goto L_0x003d;
    L_0x000f:
        r2 = log;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r3);
        r5 = r7.getDevice();
        r4.append(r5);
        r4 = r4.toString();
        r2.warning(r4);
        r2 = log;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "Invalid icon, missing mime type: ";
        r4.append(r5);
        r4.append(r7);
        r4 = r4.toString();
        r2.warning(r4);
    L_0x003d:
        r2 = r7.getWidth();
        if (r2 != 0) goto L_0x0071;
    L_0x0043:
        r2 = log;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r3);
        r5 = r7.getDevice();
        r4.append(r5);
        r4 = r4.toString();
        r2.warning(r4);
        r2 = log;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "Invalid icon, missing width: ";
        r4.append(r5);
        r4.append(r7);
        r4 = r4.toString();
        r2.warning(r4);
    L_0x0071:
        r2 = r7.getHeight();
        if (r2 != 0) goto L_0x00a5;
    L_0x0077:
        r2 = log;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r3);
        r5 = r7.getDevice();
        r4.append(r5);
        r4 = r4.toString();
        r2.warning(r4);
        r2 = log;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r5 = "Invalid icon, missing height: ";
        r4.append(r5);
        r4.append(r7);
        r4 = r4.toString();
        r2.warning(r4);
    L_0x00a5:
        r2 = r7.getDepth();
        if (r2 != 0) goto L_0x00d9;
    L_0x00ab:
        r2 = log;
        r4 = new java.lang.StringBuilder;
        r4.<init>();
        r4.append(r3);
        r3 = r7.getDevice();
        r4.append(r3);
        r3 = r4.toString();
        r2.warning(r3);
        r2 = log;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "Invalid icon, missing bitmap depth: ";
        r3.append(r4);
        r3.append(r7);
        r3 = r3.toString();
        r2.warning(r3);
    L_0x00d9:
        r2 = r7.getUri();
        r3 = "uri";
        if (r2 != 0) goto L_0x00ec;
    L_0x00e1:
        r2 = new org.fourthline.cling.model.ValidationError;
        r4 = "URL is required";
        r2.<init>(r0, r3, r4);
        r1.add(r2);
        goto L_0x011b;
    L_0x00ec:
        r2 = r7.getUri();	 Catch:{ MalformedURLException -> 0x00fd, IllegalArgumentException -> 0x011b }
        r2 = r2.toURL();	 Catch:{ MalformedURLException -> 0x00fd, IllegalArgumentException -> 0x011b }
        if (r2 == 0) goto L_0x00f7;	 Catch:{ MalformedURLException -> 0x00fd, IllegalArgumentException -> 0x011b }
    L_0x00f6:
        goto L_0x011b;	 Catch:{ MalformedURLException -> 0x00fd, IllegalArgumentException -> 0x011b }
    L_0x00f7:
        r2 = new java.net.MalformedURLException;	 Catch:{ MalformedURLException -> 0x00fd, IllegalArgumentException -> 0x011b }
        r2.<init>();	 Catch:{ MalformedURLException -> 0x00fd, IllegalArgumentException -> 0x011b }
        throw r2;	 Catch:{ MalformedURLException -> 0x00fd, IllegalArgumentException -> 0x011b }
    L_0x00fd:
        r2 = move-exception;
        r4 = new org.fourthline.cling.model.ValidationError;
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "URL must be valid: ";
        r5.append(r6);
        r2 = r2.getMessage();
        r5.append(r2);
        r2 = r5.toString();
        r4.<init>(r0, r3, r2);
        r1.add(r4);
    L_0x011b:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.model.meta.Icon.validate():java.util.List<org.fourthline.cling.model.ValidationError>");
    }

    public Icon deepCopy() {
        return new Icon(getMimeType(), getWidth(), getHeight(), getDepth(), getUri(), getData());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Icon(");
        stringBuilder.append(getWidth());
        stringBuilder.append("x");
        stringBuilder.append(getHeight());
        stringBuilder.append(", MIME: ");
        stringBuilder.append(getMimeType());
        stringBuilder.append(") ");
        stringBuilder.append(getUri());
        return stringBuilder.toString();
    }
}

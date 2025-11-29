package org.eclipse.jetty.util;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import javax.servlet.MultipartConfigElement;
import javax.servlet.ServletException;
import javax.servlet.http.Part;
import kotlin.text.Typography;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class MultiPartInputStream {
    private static final Logger LOG = Log.getLogger(MultiPartInputStream.class);
    public static final MultipartConfigElement __DEFAULT_MULTIPART_CONFIG = new MultipartConfigElement(System.getProperty("java.io.tmpdir"));
    protected MultipartConfigElement _config;
    protected String _contentType;
    protected File _contextTmpDir;
    protected boolean _deleteOnExit;
    protected InputStream _in;
    protected MultiMap<String> _parts;
    protected File _tmpDir;

    private static class Base64InputStream extends InputStream {
        byte[] _buffer;
        ReadLineInputStream _in;
        String _line;
        int _pos;

        public Base64InputStream(ReadLineInputStream readLineInputStream) {
            this._in = readLineInputStream;
        }

        public int read() throws IOException {
            byte[] bArr = this._buffer;
            if (bArr == null || this._pos >= bArr.length) {
                this._line = this._in.readLine();
                String str = this._line;
                if (str == null) {
                    return -1;
                }
                String str2 = "\r\n";
                if (str.startsWith(HelpFormatter.DEFAULT_LONG_OPT_PREFIX)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(this._line);
                    stringBuilder.append(str2);
                    this._buffer = stringBuilder.toString().getBytes();
                } else if (this._line.length() == 0) {
                    this._buffer = str2.getBytes();
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((this._line.length() * 4) / 3) + 2);
                    B64Code.decode(this._line, byteArrayOutputStream);
                    byteArrayOutputStream.write(13);
                    byteArrayOutputStream.write(10);
                    this._buffer = byteArrayOutputStream.toByteArray();
                }
                this._pos = 0;
            }
            bArr = this._buffer;
            int i = this._pos;
            this._pos = i + 1;
            return bArr[i];
        }
    }

    public class MultiPart implements Part {
        protected ByteArrayOutputStream2 _bout;
        protected String _contentType;
        protected File _file;
        protected String _filename;
        protected MultiMap<String> _headers;
        protected String _name;
        protected OutputStream _out;
        protected long _size = 0;
        protected boolean _temporary = true;

        public MultiPart(String str, String str2) throws IOException {
            this._name = str;
            this._filename = str2;
        }

        protected void setContentType(String str) {
            this._contentType = str;
        }

        protected void open() throws IOException {
            String str = this._filename;
            if (str == null || str.trim().length() <= 0) {
                OutputStream byteArrayOutputStream2 = new ByteArrayOutputStream2();
                this._bout = byteArrayOutputStream2;
                this._out = byteArrayOutputStream2;
                return;
            }
            createFile();
        }

        protected void close() throws IOException {
            this._out.close();
        }

        protected void write(int i) throws IOException {
            if (MultiPartInputStream.this._config.getMaxFileSize() > 0) {
                if (this._size + 1 > MultiPartInputStream.this._config.getMaxFileSize()) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Multipart Mime part ");
                    stringBuilder.append(this._name);
                    stringBuilder.append(" exceeds max filesize");
                    throw new IllegalStateException(stringBuilder.toString());
                }
            }
            if (MultiPartInputStream.this._config.getFileSizeThreshold() > 0 && this._size + 1 > ((long) MultiPartInputStream.this._config.getFileSizeThreshold()) && this._file == null) {
                createFile();
            }
            this._out.write(i);
            this._size++;
        }

        protected void write(byte[] bArr, int i, int i2) throws IOException {
            if (MultiPartInputStream.this._config.getMaxFileSize() > 0) {
                if (this._size + ((long) i2) > MultiPartInputStream.this._config.getMaxFileSize()) {
                    i = new StringBuilder();
                    i.append("Multipart Mime part ");
                    i.append(this._name);
                    i.append(" exceeds max filesize");
                    throw new IllegalStateException(i.toString());
                }
            }
            if (MultiPartInputStream.this._config.getFileSizeThreshold() > 0 && this._size + ((long) i2) > ((long) MultiPartInputStream.this._config.getFileSizeThreshold()) && this._file == null) {
                createFile();
            }
            this._out.write(bArr, i, i2);
            this._size += (long) i2;
        }

        protected void createFile() throws IOException {
            this._file = File.createTempFile("MultiPart", "", MultiPartInputStream.this._tmpDir);
            if (MultiPartInputStream.this._deleteOnExit) {
                this._file.deleteOnExit();
            }
            OutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this._file));
            if (this._size > 0) {
                OutputStream outputStream = this._out;
                if (outputStream != null) {
                    outputStream.flush();
                    this._bout.writeTo(bufferedOutputStream);
                    this._out.close();
                    this._bout = null;
                }
            }
            this._out = bufferedOutputStream;
        }

        protected void setHeaders(MultiMap<String> multiMap) {
            this._headers = multiMap;
        }

        public String getContentType() {
            return this._contentType;
        }

        public String getHeader(String str) {
            return str == null ? null : (String) this._headers.getValue(str.toLowerCase(Locale.ENGLISH), 0);
        }

        public Collection<String> getHeaderNames() {
            return this._headers.keySet();
        }

        public Collection<String> getHeaders(String str) {
            return this._headers.getValues(str);
        }

        public InputStream getInputStream() throws IOException {
            File file = this._file;
            if (file != null) {
                return new BufferedInputStream(new FileInputStream(file));
            }
            return new ByteArrayInputStream(this._bout.getBuf(), 0, this._bout.size());
        }

        public byte[] getBytes() {
            ByteArrayOutputStream byteArrayOutputStream = this._bout;
            return byteArrayOutputStream != null ? byteArrayOutputStream.toByteArray() : null;
        }

        public String getName() {
            return this._name;
        }

        public long getSize() {
            return this._size;
        }

        public void write(String str) throws IOException {
            BufferedOutputStream bufferedOutputStream;
            Throwable th;
            if (this._file == null) {
                this._temporary = false;
                this._file = new File(MultiPartInputStream.this._tmpDir, str);
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this._file));
                    try {
                        this._bout.writeTo(bufferedOutputStream);
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        this._bout = null;
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        this._bout = null;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = null;
                    if (bufferedOutputStream != null) {
                        bufferedOutputStream.close();
                    }
                    this._bout = null;
                    throw th;
                }
            }
            this._temporary = false;
            File file = new File(MultiPartInputStream.this._tmpDir, str);
            if (this._file.renameTo(file) != null) {
                this._file = file;
            }
        }

        public void delete() throws IOException {
            File file = this._file;
            if (file != null && file.exists()) {
                this._file.delete();
            }
        }

        public void cleanUp() throws IOException {
            if (this._temporary) {
                File file = this._file;
                if (file != null && file.exists()) {
                    this._file.delete();
                }
            }
        }

        public File getFile() {
            return this._file;
        }

        public String getContentDispositionFilename() {
            return this._filename;
        }
    }

    public MultiPartInputStream(InputStream inputStream, String str, MultipartConfigElement multipartConfigElement, File file) {
        this._in = new ReadLineInputStream(inputStream);
        this._contentType = str;
        this._config = multipartConfigElement;
        this._contextTmpDir = file;
        if (this._contextTmpDir == null) {
            this._contextTmpDir = new File(System.getProperty("java.io.tmpdir"));
        }
        if (this._config == null) {
            this._config = new MultipartConfigElement(this._contextTmpDir.getAbsolutePath());
        }
    }

    public Collection<Part> getParsedParts() {
        MultiMap multiMap = this._parts;
        if (multiMap == null) {
            return Collections.emptyList();
        }
        Collection<Object> values = multiMap.values();
        Collection arrayList = new ArrayList();
        for (Object list : values) {
            arrayList.addAll(LazyList.getList(list, false));
        }
        return arrayList;
    }

    public void deleteParts() throws MultiException {
        Collection<MultiPart> parsedParts = getParsedParts();
        MultiException multiException = new MultiException();
        for (MultiPart cleanUp : parsedParts) {
            try {
                cleanUp.cleanUp();
            } catch (Throwable e) {
                multiException.add(e);
            }
        }
        this._parts.clear();
        multiException.ifExceptionThrowMulti();
    }

    public Collection<Part> getParts() throws IOException, ServletException {
        parse();
        Collection<Object> values = this._parts.values();
        Collection arrayList = new ArrayList();
        for (Object list : values) {
            arrayList.addAll(LazyList.getList(list, false));
        }
        return arrayList;
    }

    public Part getPart(String str) throws IOException, ServletException {
        parse();
        return (Part) this._parts.getValue(str, 0);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void parse() throws java.io.IOException, javax.servlet.ServletException {
        /*
        r26 = this;
        r1 = r26;
        r0 = r1._parts;
        if (r0 == 0) goto L_0x0007;
    L_0x0006:
        return;
    L_0x0007:
        r0 = new org.eclipse.jetty.util.MultiMap;
        r0.<init>();
        r1._parts = r0;
        r0 = r1._contentType;
        if (r0 == 0) goto L_0x034b;
    L_0x0012:
        r2 = "multipart/form-data";
        r0 = r0.startsWith(r2);
        if (r0 != 0) goto L_0x001c;
    L_0x001a:
        goto L_0x034b;
    L_0x001c:
        r0 = r1._config;
        r0 = r0.getLocation();
        r2 = "";
        if (r0 != 0) goto L_0x002b;
    L_0x0026:
        r0 = r1._contextTmpDir;
        r1._tmpDir = r0;
        goto L_0x005f;
    L_0x002b:
        r0 = r1._config;
        r0 = r0.getLocation();
        r0 = r2.equals(r0);
        if (r0 == 0) goto L_0x003c;
    L_0x0037:
        r0 = r1._contextTmpDir;
        r1._tmpDir = r0;
        goto L_0x005f;
    L_0x003c:
        r0 = new java.io.File;
        r3 = r1._config;
        r3 = r3.getLocation();
        r0.<init>(r3);
        r3 = r0.isAbsolute();
        if (r3 == 0) goto L_0x0050;
    L_0x004d:
        r1._tmpDir = r0;
        goto L_0x005f;
    L_0x0050:
        r0 = new java.io.File;
        r3 = r1._contextTmpDir;
        r4 = r1._config;
        r4 = r4.getLocation();
        r0.<init>(r3, r4);
        r1._tmpDir = r0;
    L_0x005f:
        r0 = r1._tmpDir;
        r0 = r0.exists();
        if (r0 != 0) goto L_0x006c;
    L_0x0067:
        r0 = r1._tmpDir;
        r0.mkdirs();
    L_0x006c:
        r0 = r1._contentType;
        r3 = "boundary=";
        r0 = r0.indexOf(r3);
        r3 = ";";
        r4 = 1;
        if (r0 < 0) goto L_0x009a;
    L_0x0079:
        r5 = r1._contentType;
        r5 = r5.indexOf(r3, r0);
        if (r5 >= 0) goto L_0x0087;
    L_0x0081:
        r5 = r1._contentType;
        r5 = r5.length();
    L_0x0087:
        r6 = r1._contentType;
        r0 = r6.substring(r0, r5);
        r0 = r1.value(r0, r4);
        r0 = r0.trim();
        r0 = org.eclipse.jetty.util.QuotedStringTokenizer.unquote(r0);
        goto L_0x009b;
    L_0x009a:
        r0 = r2;
    L_0x009b:
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "--";
        r5.append(r6);
        r5.append(r0);
        r0 = r5.toString();
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r5.append(r0);
        r5.append(r6);
        r5 = r5.toString();
        r6 = "ISO-8859-1";
        r5 = r5.getBytes(r6);
        r6 = r1._in;
        r6 = (org.eclipse.jetty.util.ReadLineInputStream) r6;
        r6 = r6.readLine();
        if (r6 == 0) goto L_0x0343;
    L_0x00cb:
        r6 = r6.trim();
        r7 = 0;
        r8 = 0;
    L_0x00d1:
        if (r6 == 0) goto L_0x00f5;
    L_0x00d3:
        r9 = r6.equals(r0);
        if (r9 != 0) goto L_0x00f5;
    L_0x00d9:
        if (r8 != 0) goto L_0x00e5;
    L_0x00db:
        r6 = LOG;
        r8 = new java.lang.Object[r7];
        r9 = "Badly formatted multipart request";
        r6.warn(r9, r8);
        r8 = 1;
    L_0x00e5:
        r6 = r1._in;
        r6 = (org.eclipse.jetty.util.ReadLineInputStream) r6;
        r6 = r6.readLine();
        if (r6 != 0) goto L_0x00f0;
    L_0x00ef:
        goto L_0x00d1;
    L_0x00f0:
        r6 = r6.trim();
        goto L_0x00d1;
    L_0x00f5:
        if (r6 == 0) goto L_0x033b;
    L_0x00f7:
        r0 = 0;
        r10 = 0;
    L_0x00fa:
        if (r0 != 0) goto L_0x0330;
    L_0x00fc:
        r6 = new org.eclipse.jetty.util.MultiMap;
        r6.<init>();
        r13 = 0;
        r14 = 0;
        r15 = 0;
    L_0x0104:
        r12 = r1._in;
        r12 = (org.eclipse.jetty.util.ReadLineInputStream) r12;
        r12 = r12.readLine();
        if (r12 != 0) goto L_0x0110;
    L_0x010e:
        goto L_0x0330;
    L_0x0110:
        r17 = r2.equals(r12);
        r8 = ")";
        r9 = "Request exceeds maxRequestSize (";
        if (r17 == 0) goto L_0x02a4;
    L_0x011a:
        if (r13 == 0) goto L_0x029c;
    L_0x011c:
        r12 = new org.eclipse.jetty.util.QuotedStringTokenizer;
        r12.<init>(r13, r3, r7, r4);
        r7 = 0;
        r13 = 0;
        r20 = 0;
    L_0x0125:
        r16 = r12.hasMoreTokens();
        if (r16 == 0) goto L_0x016a;
    L_0x012b:
        r16 = r12.nextToken();
        r4 = r16.trim();
        r22 = r2;
        r2 = java.util.Locale.ENGLISH;
        r2 = r4.toLowerCase(r2);
        r23 = r3;
        r3 = "form-data";
        r3 = r4.startsWith(r3);
        if (r3 == 0) goto L_0x0147;
    L_0x0145:
        r13 = 1;
        goto L_0x0164;
    L_0x0147:
        r3 = "name=";
        r3 = r2.startsWith(r3);
        if (r3 == 0) goto L_0x0156;
    L_0x014f:
        r3 = 1;
        r2 = r1.value(r4, r3);
        r7 = r2;
        goto L_0x0164;
    L_0x0156:
        r3 = "filename=";
        r2 = r2.startsWith(r3);
        if (r2 == 0) goto L_0x0164;
    L_0x015e:
        r2 = r1.filenameValue(r4);
        r20 = r2;
    L_0x0164:
        r2 = r22;
        r3 = r23;
        r4 = 1;
        goto L_0x0125;
    L_0x016a:
        r22 = r2;
        r23 = r3;
        if (r13 != 0) goto L_0x0171;
    L_0x0170:
        goto L_0x0173;
    L_0x0171:
        if (r7 != 0) goto L_0x017a;
    L_0x0173:
        r2 = r22;
        r3 = r23;
        r4 = 1;
        r7 = 0;
        goto L_0x00fa;
    L_0x017a:
        r2 = new org.eclipse.jetty.util.MultiPartInputStream$MultiPart;
        r3 = r20;
        r2.<init>(r7, r3);
        r2.setHeaders(r6);
        r2.setContentType(r14);
        r3 = r1._parts;
        r3.add(r7, r2);
        r2.open();
        r3 = "base64";
        r3 = r3.equalsIgnoreCase(r15);
        if (r3 == 0) goto L_0x01a1;
    L_0x0197:
        r3 = new org.eclipse.jetty.util.MultiPartInputStream$Base64InputStream;
        r4 = r1._in;
        r4 = (org.eclipse.jetty.util.ReadLineInputStream) r4;
        r3.<init>(r4);
        goto L_0x01b3;
    L_0x01a1:
        r3 = "quoted-printable";
        r3 = r3.equalsIgnoreCase(r15);
        if (r3 == 0) goto L_0x01b1;
    L_0x01a9:
        r3 = new org.eclipse.jetty.util.MultiPartInputStream$1;
        r4 = r1._in;
        r3.<init>(r4);
        goto L_0x01b3;
    L_0x01b1:
        r3 = r1._in;
    L_0x01b3:
        r4 = -2;
        r6 = 0;
        r7 = 0;
        r12 = -2;
    L_0x01b7:
        r13 = -1;
        r14 = r7;
        r7 = r6;
        r6 = 0;
    L_0x01bb:
        if (r12 == r4) goto L_0x01bf;
    L_0x01bd:
        r15 = r12;
        goto L_0x01c3;
    L_0x01bf:
        r15 = r3.read();	 Catch:{ all -> 0x0297 }
    L_0x01c3:
        r4 = 10;
        if (r15 == r13) goto L_0x0242;
    L_0x01c7:
        r24 = 1;
        r10 = r10 + r24;
        r12 = r1._config;	 Catch:{ all -> 0x0297 }
        r24 = r12.getMaxRequestSize();	 Catch:{ all -> 0x0297 }
        r18 = 0;
        r12 = (r24 > r18 ? 1 : (r24 == r18 ? 0 : -1));
        if (r12 <= 0) goto L_0x0200;
    L_0x01d7:
        r12 = r1._config;	 Catch:{ all -> 0x0297 }
        r24 = r12.getMaxRequestSize();	 Catch:{ all -> 0x0297 }
        r12 = (r10 > r24 ? 1 : (r10 == r24 ? 0 : -1));
        if (r12 > 0) goto L_0x01e2;
    L_0x01e1:
        goto L_0x0200;
    L_0x01e2:
        r0 = new java.lang.IllegalStateException;	 Catch:{ all -> 0x0297 }
        r3 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0297 }
        r3.<init>();	 Catch:{ all -> 0x0297 }
        r3.append(r9);	 Catch:{ all -> 0x0297 }
        r4 = r1._config;	 Catch:{ all -> 0x0297 }
        r4 = r4.getMaxRequestSize();	 Catch:{ all -> 0x0297 }
        r3.append(r4);	 Catch:{ all -> 0x0297 }
        r3.append(r8);	 Catch:{ all -> 0x0297 }
        r3 = r3.toString();	 Catch:{ all -> 0x0297 }
        r0.<init>(r3);	 Catch:{ all -> 0x0297 }
        throw r0;	 Catch:{ all -> 0x0297 }
    L_0x0200:
        r12 = 13;
        if (r15 == r12) goto L_0x0232;
    L_0x0204:
        if (r15 != r4) goto L_0x0209;
    L_0x0206:
        r12 = 13;
        goto L_0x0232;
    L_0x0209:
        if (r6 < 0) goto L_0x0217;
    L_0x020b:
        r12 = r5.length;	 Catch:{ all -> 0x0297 }
        if (r6 >= r12) goto L_0x0217;
    L_0x020e:
        r12 = r5[r6];	 Catch:{ all -> 0x0297 }
        if (r15 != r12) goto L_0x0217;
    L_0x0212:
        r6 = r6 + 1;
        r4 = -2;
        r12 = -2;
        goto L_0x01bb;
    L_0x0217:
        if (r7 == 0) goto L_0x021e;
    L_0x0219:
        r7 = 13;
        r2.write(r7);	 Catch:{ all -> 0x0297 }
    L_0x021e:
        if (r14 == 0) goto L_0x0223;
    L_0x0220:
        r2.write(r4);	 Catch:{ all -> 0x0297 }
    L_0x0223:
        if (r6 <= 0) goto L_0x0229;
    L_0x0225:
        r4 = 0;
        r2.write(r5, r4, r6);	 Catch:{ all -> 0x0297 }
    L_0x0229:
        r2.write(r15);	 Catch:{ all -> 0x0297 }
        r4 = -2;
        r6 = -1;
        r7 = 0;
        r12 = -2;
        r14 = 0;
        goto L_0x01bb;
    L_0x0232:
        if (r15 != r12) goto L_0x0241;
    L_0x0234:
        r12 = 1;
        r3.mark(r12);	 Catch:{ all -> 0x0297 }
        r12 = r3.read();	 Catch:{ all -> 0x0297 }
        if (r12 == r4) goto L_0x0242;
    L_0x023e:
        r3.reset();	 Catch:{ all -> 0x0297 }
    L_0x0241:
        r12 = -2;
    L_0x0242:
        if (r6 <= 0) goto L_0x024d;
    L_0x0244:
        r13 = r5.length;	 Catch:{ all -> 0x0297 }
        r13 = r13 + -2;
        if (r6 < r13) goto L_0x024a;
    L_0x0249:
        goto L_0x024d;
    L_0x024a:
        r21 = 1;
        goto L_0x0254;
    L_0x024d:
        r13 = r5.length;	 Catch:{ all -> 0x0297 }
        r21 = 1;
        r13 = r13 + -1;
        if (r6 != r13) goto L_0x0267;
    L_0x0254:
        if (r7 == 0) goto L_0x025b;
    L_0x0256:
        r7 = 13;
        r2.write(r7);	 Catch:{ all -> 0x0297 }
    L_0x025b:
        if (r14 == 0) goto L_0x0260;
    L_0x025d:
        r2.write(r4);	 Catch:{ all -> 0x0297 }
    L_0x0260:
        r7 = 0;
        r2.write(r5, r7, r6);	 Catch:{ all -> 0x0297 }
        r6 = -1;
        r7 = 0;
        r14 = 0;
    L_0x0267:
        if (r6 > 0) goto L_0x028e;
    L_0x0269:
        r13 = -1;
        if (r15 != r13) goto L_0x026d;
    L_0x026c:
        goto L_0x028e;
    L_0x026d:
        if (r7 == 0) goto L_0x0274;
    L_0x026f:
        r6 = 13;
        r2.write(r6);	 Catch:{ all -> 0x0297 }
    L_0x0274:
        if (r14 == 0) goto L_0x0279;
    L_0x0276:
        r2.write(r4);	 Catch:{ all -> 0x0297 }
    L_0x0279:
        r6 = 13;
        if (r15 != r6) goto L_0x027f;
    L_0x027d:
        r6 = 1;
        goto L_0x0280;
    L_0x027f:
        r6 = 0;
    L_0x0280:
        if (r15 == r4) goto L_0x0287;
    L_0x0282:
        if (r12 != r4) goto L_0x0285;
    L_0x0284:
        goto L_0x0287;
    L_0x0285:
        r7 = 0;
        goto L_0x0288;
    L_0x0287:
        r7 = 1;
    L_0x0288:
        if (r12 != r4) goto L_0x028b;
    L_0x028a:
        r12 = -2;
    L_0x028b:
        r4 = -2;
        goto L_0x01b7;
    L_0x028e:
        r3 = r5.length;	 Catch:{ all -> 0x0297 }
        if (r6 != r3) goto L_0x0292;
    L_0x0291:
        r0 = 1;
    L_0x0292:
        r2.close();
        goto L_0x0173;
    L_0x0297:
        r0 = move-exception;
        r2.close();
        throw r0;
    L_0x029c:
        r0 = new java.io.IOException;
        r2 = "Missing content-disposition";
        r0.<init>(r2);
        throw r0;
    L_0x02a4:
        r22 = r2;
        r23 = r3;
        r21 = 1;
        r2 = r12.length();
        r2 = (long) r2;
        r10 = r10 + r2;
        r2 = r1._config;
        r2 = r2.getMaxRequestSize();
        r18 = 0;
        r4 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1));
        if (r4 <= 0) goto L_0x02e5;
    L_0x02bc:
        r2 = r1._config;
        r2 = r2.getMaxRequestSize();
        r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1));
        if (r4 > 0) goto L_0x02c7;
    L_0x02c6:
        goto L_0x02e5;
    L_0x02c7:
        r0 = new java.lang.IllegalStateException;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r9);
        r3 = r1._config;
        r3 = r3.getMaxRequestSize();
        r2.append(r3);
        r2.append(r8);
        r2 = r2.toString();
        r0.<init>(r2);
        throw r0;
    L_0x02e5:
        r2 = 58;
        r3 = 0;
        r2 = r12.indexOf(r2, r3);
        if (r2 <= 0) goto L_0x0328;
    L_0x02ee:
        r4 = r12.substring(r3, r2);
        r4 = r4.trim();
        r7 = java.util.Locale.ENGLISH;
        r4 = r4.toLowerCase(r7);
        r2 = r2 + 1;
        r7 = r12.length();
        r2 = r12.substring(r2, r7);
        r2 = r2.trim();
        r6.put(r4, r2);
        r7 = "content-disposition";
        r7 = r4.equalsIgnoreCase(r7);
        if (r7 == 0) goto L_0x0316;
    L_0x0315:
        r13 = r2;
    L_0x0316:
        r7 = "content-type";
        r7 = r4.equalsIgnoreCase(r7);
        if (r7 == 0) goto L_0x031f;
    L_0x031e:
        r14 = r2;
    L_0x031f:
        r7 = "content-transfer-encoding";
        r4 = r4.equals(r7);
        if (r4 == 0) goto L_0x0328;
    L_0x0327:
        r15 = r2;
    L_0x0328:
        r2 = r22;
        r3 = r23;
        r4 = 1;
        r7 = 0;
        goto L_0x0104;
    L_0x0330:
        if (r0 == 0) goto L_0x0333;
    L_0x0332:
        return;
    L_0x0333:
        r0 = new java.io.IOException;
        r2 = "Incomplete parts";
        r0.<init>(r2);
        throw r0;
    L_0x033b:
        r0 = new java.io.IOException;
        r2 = "Missing initial multi part boundary";
        r0.<init>(r2);
        throw r0;
    L_0x0343:
        r0 = new java.io.IOException;
        r2 = "Missing content for multipart request";
        r0.<init>(r2);
        throw r0;
    L_0x034b:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.MultiPartInputStream.parse():void");
    }

    public void setDeleteOnExit(boolean z) {
        this._deleteOnExit = z;
    }

    public boolean isDeleteOnExit() {
        return this._deleteOnExit;
    }

    private String value(String str, boolean z) {
        return QuotedStringTokenizer.unquoteOnly(str.substring(str.indexOf(true) + 1).trim());
    }

    private String filenameValue(String str) {
        str = str.substring(str.indexOf(61) + 1).trim();
        if (!str.matches(".??[a-z,A-Z]\\:\\\\[^\\\\].*")) {
            return QuotedStringTokenizer.unquoteOnly(str, true);
        }
        char charAt = str.charAt(0);
        if (charAt == Typography.quote || charAt == '\'') {
            str = str.substring(1);
        }
        charAt = str.charAt(str.length() - 1);
        if (charAt == Typography.quote || charAt == '\'') {
            str = str.substring(0, str.length() - 1);
        }
        return str;
    }
}

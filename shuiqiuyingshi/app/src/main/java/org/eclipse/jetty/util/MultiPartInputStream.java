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
import java.util.Iterator;
import java.util.Locale;
import javax.servlet.MultipartConfigElement;
import javax.servlet.ServletException;
import javax.servlet.http.Part;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes5.dex */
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

    /* loaded from: classes5.dex */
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
            if (str != null && str.trim().length() > 0) {
                createFile();
                return;
            }
            ByteArrayOutputStream2 byteArrayOutputStream2 = new ByteArrayOutputStream2();
            this._bout = byteArrayOutputStream2;
            this._out = byteArrayOutputStream2;
        }

        protected void close() throws IOException {
            this._out.close();
        }

        protected void write(int i) throws IOException {
            if (MultiPartInputStream.this._config.getMaxFileSize() > 0 && this._size + 1 > MultiPartInputStream.this._config.getMaxFileSize()) {
                throw new IllegalStateException("Multipart Mime part " + this._name + " exceeds max filesize");
            }
            if (MultiPartInputStream.this._config.getFileSizeThreshold() > 0 && this._size + 1 > MultiPartInputStream.this._config.getFileSizeThreshold() && this._file == null) {
                createFile();
            }
            this._out.write(i);
            this._size++;
        }

        protected void write(byte[] bArr, int i, int i2) throws IOException {
            if (MultiPartInputStream.this._config.getMaxFileSize() > 0 && this._size + i2 > MultiPartInputStream.this._config.getMaxFileSize()) {
                throw new IllegalStateException("Multipart Mime part " + this._name + " exceeds max filesize");
            }
            if (MultiPartInputStream.this._config.getFileSizeThreshold() > 0 && this._size + i2 > MultiPartInputStream.this._config.getFileSizeThreshold() && this._file == null) {
                createFile();
            }
            this._out.write(bArr, i, i2);
            this._size += i2;
        }

        protected void createFile() throws IOException {
            OutputStream outputStream;
            this._file = File.createTempFile("MultiPart", "", MultiPartInputStream.this._tmpDir);
            if (MultiPartInputStream.this._deleteOnExit) {
                this._file.deleteOnExit();
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this._file));
            if (this._size > 0 && (outputStream = this._out) != null) {
                outputStream.flush();
                this._bout.writeTo(bufferedOutputStream);
                this._out.close();
                this._bout = null;
            }
            this._out = bufferedOutputStream;
        }

        protected void setHeaders(MultiMap<String> multiMap) {
            this._headers = multiMap;
        }

        @Override // javax.servlet.http.Part
        public String getContentType() {
            return this._contentType;
        }

        @Override // javax.servlet.http.Part
        public String getHeader(String str) {
            if (str == null) {
                return null;
            }
            return (String) this._headers.getValue(str.toLowerCase(Locale.ENGLISH), 0);
        }

        @Override // javax.servlet.http.Part
        public Collection<String> getHeaderNames() {
            return this._headers.keySet();
        }

        @Override // javax.servlet.http.Part
        public Collection<String> getHeaders(String str) {
            return this._headers.getValues(str);
        }

        @Override // javax.servlet.http.Part
        public InputStream getInputStream() throws IOException {
            if (this._file != null) {
                return new BufferedInputStream(new FileInputStream(this._file));
            }
            return new ByteArrayInputStream(this._bout.getBuf(), 0, this._bout.size());
        }

        public byte[] getBytes() {
            ByteArrayOutputStream2 byteArrayOutputStream2 = this._bout;
            if (byteArrayOutputStream2 != null) {
                return byteArrayOutputStream2.toByteArray();
            }
            return null;
        }

        @Override // javax.servlet.http.Part
        public String getName() {
            return this._name;
        }

        @Override // javax.servlet.http.Part
        public long getSize() {
            return this._size;
        }

        @Override // javax.servlet.http.Part
        public void write(String str) throws IOException {
            BufferedOutputStream bufferedOutputStream;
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
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedOutputStream != null) {
                            bufferedOutputStream.close();
                        }
                        this._bout = null;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream = null;
                }
            } else {
                this._temporary = false;
                File file = new File(MultiPartInputStream.this._tmpDir, str);
                if (!this._file.renameTo(file)) {
                    return;
                }
                this._file = file;
            }
        }

        @Override // javax.servlet.http.Part
        public void delete() throws IOException {
            File file = this._file;
            if (file == null || !file.exists()) {
                return;
            }
            this._file.delete();
        }

        public void cleanUp() throws IOException {
            File file;
            if (!this._temporary || (file = this._file) == null || !file.exists()) {
                return;
            }
            this._file.delete();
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
        if (file == null) {
            this._contextTmpDir = new File(System.getProperty("java.io.tmpdir"));
        }
        if (this._config == null) {
            this._config = new MultipartConfigElement(this._contextTmpDir.getAbsolutePath());
        }
    }

    public Collection<Part> getParsedParts() {
        MultiMap<String> multiMap = this._parts;
        if (multiMap == null) {
            return Collections.emptyList();
        }
        Collection<Object> values = multiMap.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            arrayList.addAll(LazyList.getList(obj, false));
        }
        return arrayList;
    }

    public void deleteParts() throws MultiException {
        Collection<Part> parsedParts = getParsedParts();
        MultiException multiException = new MultiException();
        Iterator<Part> it = parsedParts.iterator();
        while (it.hasNext()) {
            try {
                ((MultiPart) it.next()).cleanUp();
            } catch (Exception e) {
                multiException.add(e);
            }
        }
        this._parts.clear();
        multiException.ifExceptionThrowMulti();
    }

    public Collection<Part> getParts() throws IOException, ServletException {
        parse();
        Collection<Object> values = this._parts.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            arrayList.addAll(LazyList.getList(obj, false));
        }
        return arrayList;
    }

    public Part getPart(String str) throws IOException, ServletException {
        parse();
        return (Part) this._parts.getValue(str, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01c3, code lost:
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01d1, code lost:
        if (r25._config.getMaxRequestSize() <= 0) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01db, code lost:
        if (r10 > r25._config.getMaxRequestSize()) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01fb, code lost:
        throw new java.lang.IllegalStateException("Request exceeds maxRequestSize (" + r25._config.getMaxRequestSize() + ")");
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01fc, code lost:
        r12 = 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01fe, code lost:
        if (r15 == 13) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0200, code lost:
        if (r15 != 10) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0205, code lost:
        if (r14 < 0) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0208, code lost:
        if (r14 >= r5.length) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x020c, code lost:
        if (r15 != r5[r14]) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0213, code lost:
        if (r6 == false) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0215, code lost:
        r2.write(13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x021a, code lost:
        if (r7 == false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x021c, code lost:
        r2.write(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x021f, code lost:
        if (r14 <= 0) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0221, code lost:
        r2.write(r5, 0, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0225, code lost:
        r2.write(r15);
        r4 = -2;
        r6 = false;
        r7 = false;
        r12 = -2;
        r14 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x020e, code lost:
        r14 = r14 + 1;
        r4 = -2;
        r12 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0202, code lost:
        r12 = 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x022e, code lost:
        if (r15 != r12) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0230, code lost:
        r3.mark(1);
        r12 = r3.read();
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0238, code lost:
        if (r12 == 10) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x023a, code lost:
        r3.reset();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x023e, code lost:
        if (r14 <= 0) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0243, code lost:
        if (r14 < (r5.length - 2)) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0250, code lost:
        if (r6 == false) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0252, code lost:
        r2.write(13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0257, code lost:
        if (r7 == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0259, code lost:
        r2.write(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x025c, code lost:
        r2.write(r5, 0, r14);
        r6 = false;
        r7 = false;
        r14 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0263, code lost:
        if (r14 > 0) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0266, code lost:
        if (r15 != (-1)) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0269, code lost:
        if (r6 == false) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x026b, code lost:
        r2.write(13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0270, code lost:
        if (r7 == false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0272, code lost:
        r2.write(10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0277, code lost:
        if (r15 != 13) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0279, code lost:
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x027c, code lost:
        if (r15 == 10) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x027e, code lost:
        if (r12 != 10) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0281, code lost:
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0284, code lost:
        if (r12 != 10) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0286, code lost:
        r12 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0287, code lost:
        r4 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0283, code lost:
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x027b, code lost:
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x028b, code lost:
        if (r14 != r5.length) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x028d, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0173, code lost:
        r2 = r20;
        r3 = r22;
        r4 = true;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x024e, code lost:
        if (r14 != (r5.length - 1)) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x023d, code lost:
        r12 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0293, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0294, code lost:
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0297, code lost:
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x01bb, code lost:
        r15 = r3.read();
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x01a5, code lost:
        if ("quoted-printable".equalsIgnoreCase(r15) == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x01a7, code lost:
        r3 = new org.eclipse.jetty.util.MultiPartInputStream.AnonymousClass1(r25, r25._in);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01af, code lost:
        r3 = r25._in;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0173, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x029f, code lost:
        throw new java.io.IOException("Missing content-disposition");
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x011a, code lost:
        if (r13 == null) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x011c, code lost:
        r12 = new org.eclipse.jetty.util.QuotedStringTokenizer(r13, r3, r7, r4);
        r7 = null;
        r13 = null;
        r16 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0129, code lost:
        if (r12.hasMoreTokens() == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x012b, code lost:
        r4 = r12.nextToken().trim();
        r20 = r2;
        r2 = r4.toLowerCase(java.util.Locale.ENGLISH);
        r22 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0143, code lost:
        if (r4.startsWith("form-data") == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0145, code lost:
        r16 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0164, code lost:
        r2 = r20;
        r3 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014e, code lost:
        if (r2.startsWith("name=") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0150, code lost:
        r13 = value(r4, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x015d, code lost:
        if (r2.startsWith("filename=") == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x015f, code lost:
        r7 = filenameValue(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x016a, code lost:
        r20 = r2;
        r22 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x016e, code lost:
        if (r16 != false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0171, code lost:
        if (r13 != null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x017a, code lost:
        r2 = new org.eclipse.jetty.util.MultiPartInputStream.MultiPart(r25, r13, r7);
        r2.setHeaders(r6);
        r2.setContentType(r14);
        r25._parts.add(r13, r2);
        r2.open();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0193, code lost:
        if ("base64".equalsIgnoreCase(r15) == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0195, code lost:
        r3 = new org.eclipse.jetty.util.MultiPartInputStream.Base64InputStream((org.eclipse.jetty.util.ReadLineInputStream) r25._in);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01b1, code lost:
        r4 = -2;
        r6 = false;
        r7 = false;
        r12 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01b5, code lost:
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01b7, code lost:
        if (r12 == r4) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01b9, code lost:
        r15 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01c1, code lost:
        if (r15 == (-1)) goto L185;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void parse() throws IOException, ServletException {
        String str;
        if (this._parts != null) {
            return;
        }
        this._parts = new MultiMap<>();
        String str2 = this._contentType;
        if (str2 == null || !str2.startsWith("multipart/form-data")) {
            return;
        }
        String str3 = "";
        if (this._config.getLocation() == null) {
            this._tmpDir = this._contextTmpDir;
        } else if (str3.equals(this._config.getLocation())) {
            this._tmpDir = this._contextTmpDir;
        } else {
            File file = new File(this._config.getLocation());
            if (file.isAbsolute()) {
                this._tmpDir = file;
            } else {
                this._tmpDir = new File(this._contextTmpDir, this._config.getLocation());
            }
        }
        if (!this._tmpDir.exists()) {
            this._tmpDir.mkdirs();
        }
        int indexOf = this._contentType.indexOf("boundary=");
        String str4 = ";";
        boolean z = true;
        if (indexOf >= 0) {
            int indexOf2 = this._contentType.indexOf(str4, indexOf);
            if (indexOf2 < 0) {
                indexOf2 = this._contentType.length();
            }
            str = QuotedStringTokenizer.unquote(value(this._contentType.substring(indexOf, indexOf2), true).trim());
        } else {
            str = str3;
        }
        String str5 = "--" + str;
        byte[] bytes = (str5 + "--").getBytes("ISO-8859-1");
        String readLine = ((ReadLineInputStream) this._in).readLine();
        if (readLine == null) {
            throw new IOException("Missing content for multipart request");
        }
        String trim = readLine.trim();
        boolean z2 = false;
        boolean z3 = false;
        while (trim != null && !trim.equals(str5)) {
            if (!z3) {
                LOG.warn("Badly formatted multipart request", new Object[0]);
                z3 = true;
            }
            trim = ((ReadLineInputStream) this._in).readLine();
            if (trim != null) {
                trim = trim.trim();
            }
        }
        if (trim == null) {
            throw new IOException("Missing initial multi part boundary");
        }
        boolean z4 = false;
        long j = 0;
        loop1: while (!z4) {
            MultiMap<String> multiMap = new MultiMap<>();
            String str6 = null;
            String str7 = null;
            String str8 = null;
            while (true) {
                String readLine2 = ((ReadLineInputStream) this._in).readLine();
                if (readLine2 == null) {
                    break loop1;
                } else if (str3.equals(readLine2)) {
                    break;
                } else {
                    String str9 = str3;
                    String str10 = str4;
                    j += readLine2.length();
                    if (this._config.getMaxRequestSize() > 0 && j > this._config.getMaxRequestSize()) {
                        throw new IllegalStateException("Request exceeds maxRequestSize (" + this._config.getMaxRequestSize() + ")");
                    }
                    int indexOf3 = readLine2.indexOf(58, 0);
                    if (indexOf3 > 0) {
                        String lowerCase = readLine2.substring(0, indexOf3).trim().toLowerCase(Locale.ENGLISH);
                        String trim2 = readLine2.substring(indexOf3 + 1, readLine2.length()).trim();
                        multiMap.put(lowerCase, trim2);
                        if (lowerCase.equalsIgnoreCase("content-disposition")) {
                            str6 = trim2;
                        }
                        if (lowerCase.equalsIgnoreCase("content-type")) {
                            str7 = trim2;
                        }
                        if (lowerCase.equals("content-transfer-encoding")) {
                            str8 = trim2;
                        }
                    }
                    str3 = str9;
                    str4 = str10;
                    z = true;
                    z2 = false;
                }
            }
        }
        if (!z4) {
            throw new IOException("Incomplete parts");
        }
    }

    public void setDeleteOnExit(boolean z) {
        this._deleteOnExit = z;
    }

    public boolean isDeleteOnExit() {
        return this._deleteOnExit;
    }

    private String value(String str, boolean z) {
        return QuotedStringTokenizer.unquoteOnly(str.substring(str.indexOf(61) + 1).trim());
    }

    private String filenameValue(String str) {
        String trim = str.substring(str.indexOf(61) + 1).trim();
        if (trim.matches(".??[a-z,A-Z]\\:\\\\[^\\\\].*")) {
            char charAt = trim.charAt(0);
            if (charAt == '\"' || charAt == '\'') {
                trim = trim.substring(1);
            }
            char charAt2 = trim.charAt(trim.length() - 1);
            return (charAt2 == '\"' || charAt2 == '\'') ? trim.substring(0, trim.length() - 1) : trim;
        }
        return QuotedStringTokenizer.unquoteOnly(trim, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class Base64InputStream extends InputStream {
        byte[] _buffer;
        ReadLineInputStream _in;
        String _line;
        int _pos;

        public Base64InputStream(ReadLineInputStream readLineInputStream) {
            this._in = readLineInputStream;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            byte[] bArr = this._buffer;
            if (bArr == null || this._pos >= bArr.length) {
                String readLine = this._in.readLine();
                this._line = readLine;
                if (readLine == null) {
                    return -1;
                }
                if (readLine.startsWith("--")) {
                    this._buffer = (this._line + "\r\n").getBytes();
                } else if (this._line.length() == 0) {
                    this._buffer = "\r\n".getBytes();
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((this._line.length() * 4) / 3) + 2);
                    B64Code.decode(this._line, byteArrayOutputStream);
                    byteArrayOutputStream.write(13);
                    byteArrayOutputStream.write(10);
                    this._buffer = byteArrayOutputStream.toByteArray();
                }
                this._pos = 0;
            }
            byte[] bArr2 = this._buffer;
            int i = this._pos;
            this._pos = i + 1;
            return bArr2[i];
        }
    }
}

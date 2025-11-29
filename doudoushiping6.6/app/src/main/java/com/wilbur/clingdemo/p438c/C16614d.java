package com.wilbur.clingdemo.p438c;

import com.alipay.sdk.p084f.AbstractC2772e;
import com.alipay.sdk.p086g.C2773a;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.Vector;

/* renamed from: com.wilbur.clingdemo.c.d */
/* loaded from: classes5.dex */
public class C16614d {

    /* renamed from: a */
    public static final String f52211a = "200 OK";

    /* renamed from: b */
    public static final String f52212b = "206 Partial Content";

    /* renamed from: c */
    public static final String f52213c = "416 Requested Range Not Satisfiable";

    /* renamed from: d */
    public static final String f52214d = "301 Moved Permanently";

    /* renamed from: e */
    public static final String f52215e = "403 Forbidden";

    /* renamed from: f */
    public static final String f52216f = "404 Not Found";

    /* renamed from: g */
    public static final String f52217g = "400 Bad Request";

    /* renamed from: h */
    public static final String f52218h = "500 Internal Server Error";

    /* renamed from: i */
    public static final String f52219i = "501 Not Implemented";

    /* renamed from: j */
    public static final String f52220j = "text/plain";

    /* renamed from: k */
    public static final String f52221k = "text/html";

    /* renamed from: l */
    public static final String f52222l = "application/octet-stream";

    /* renamed from: m */
    public static final String f52223m = "text/xml";

    /* renamed from: r */
    private static Hashtable f52224r = new Hashtable();

    /* renamed from: s */
    private static SimpleDateFormat f52225s = null;

    /* renamed from: t */
    private static final String f52226t = "Copyright (C) 2001,2005-2011 by Jarno Elonen <elonen@iki.fi>\nand Copyright (C) 2010 by Konstantinos Togias <info@ktogias.gr>\n\nRedistribution and use in source and binary forms, with or without\nmodification, are permitted provided that the following conditions\nare met:\n\nRedistributions of source code must retain the above copyright notice,\nthis list of conditions and the following disclaimer. Redistributions in\nbinary form must reproduce the above copyright notice, this list of\nconditions and the following disclaimer in the documentation and/or other\nmaterials provided with the distribution. The name of the author may not\nbe used to endorse or promote products derived from this software without\nspecific prior written permission. \n \nTHIS SOFTWARE IS PROVIDED BY THE AUTHOR ``AS IS'' AND ANY EXPRESS OR\nIMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE IMPLIED WARRANTIES\nOF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE ARE DISCLAIMED.\nIN NO EVENT SHALL THE AUTHOR BE LIABLE FOR ANY DIRECT, INDIRECT,\nINCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT\nNOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE,\nDATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY\nTHEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT\n(INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE\nOF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.";

    /* renamed from: n */
    private int f52227n;

    /* renamed from: o */
    private final ServerSocket f52228o;

    /* renamed from: q */
    private File f52230q = new File("/");

    /* renamed from: p */
    private Thread f52229p = new Thread(new Runnable() { // from class: com.wilbur.clingdemo.c.d.1
        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    new RunnableC16617a(C16614d.this.f52228o.accept());
                } catch (IOException unused) {
                    return;
                }
            }
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:21:0x00e3  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.wilbur.clingdemo.p438c.C16614d.C16618b m22211a(java.lang.String r7, java.lang.String r8, java.util.Properties r9, java.util.Properties r10, java.util.Properties r11) {
        /*
            r6 = this;
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r8)
            java.lang.String r8 = " '"
            r1.append(r8)
            r1.append(r7)
            java.lang.String r8 = "' "
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.println(r8)
            java.util.Enumeration r8 = r9.propertyNames()
        L22:
            boolean r0 = r8.hasMoreElements()
            java.lang.String r1 = "'"
            java.lang.String r2 = "' = '"
            if (r0 == 0) goto L56
            java.lang.Object r0 = r8.nextElement()
            java.lang.String r0 = (java.lang.String) r0
            java.io.PrintStream r3 = java.lang.System.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "  HDR: '"
            r4.append(r5)
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = r9.getProperty(r0)
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = r4.toString()
            r3.println(r0)
            goto L22
        L56:
            java.util.Enumeration r8 = r10.propertyNames()
        L5a:
            boolean r0 = r8.hasMoreElements()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r8.nextElement()
            java.lang.String r0 = (java.lang.String) r0
            java.io.PrintStream r3 = java.lang.System.out
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "  PRM: '"
            r4.append(r5)
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = r10.getProperty(r0)
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = r4.toString()
            r3.println(r0)
            goto L5a
        L8a:
            java.util.Enumeration r8 = r11.propertyNames()
        L8e:
            boolean r10 = r8.hasMoreElements()
            if (r10 == 0) goto Lbe
            java.lang.Object r10 = r8.nextElement()
            java.lang.String r10 = (java.lang.String) r10
            java.io.PrintStream r0 = java.lang.System.out
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "  UPLOADED: '"
            r3.append(r4)
            r3.append(r10)
            r3.append(r2)
            java.lang.String r10 = r11.getProperty(r10)
            r3.append(r10)
            r3.append(r1)
            java.lang.String r10 = r3.toString()
            r0.println(r10)
            goto L8e
        Lbe:
            java.lang.String r8 = "/"
            java.lang.String r10 = ""
            java.lang.String r8 = r7.replaceFirst(r8, r10)
            java.lang.String r8 = java.net.URLDecoder.decode(r8)
            r10 = 0
            boolean r11 = com.wilbur.clingdemo.p438c.C16613c.m22215b(r8)
            if (r11 == 0) goto Le0
            com.wilbur.clingdemo.c.b r8 = com.wilbur.clingdemo.p438c.C16613c.m22218a(r8)
            boolean r11 = r8.m22220e()
            if (r11 == 0) goto Le0
            java.lang.String r8 = r8.m22221d()
            goto Le1
        Le0:
            r8 = r10
        Le1:
            if (r8 == 0) goto Le4
            r7 = r8
        Le4:
            java.io.File r8 = r6.f52230q
            r10 = 0
            com.wilbur.clingdemo.c.d$b r7 = r6.m22210a(r7, r9, r8, r10)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wilbur.clingdemo.p438c.C16614d.m22211a(java.lang.String, java.lang.String, java.util.Properties, java.util.Properties, java.util.Properties):com.wilbur.clingdemo.c.d$b");
    }

    /* renamed from: com.wilbur.clingdemo.c.d$b */
    /* loaded from: classes5.dex */
    public class C16618b {

        /* renamed from: a */
        public String f52236a;

        /* renamed from: b */
        public String f52237b;

        /* renamed from: c */
        public InputStream f52238c;

        /* renamed from: d */
        public Properties f52239d;

        public C16618b() {
            this.f52239d = new Properties();
            this.f52236a = C16614d.f52211a;
        }

        public C16618b(String str, String str2, InputStream inputStream) {
            this.f52239d = new Properties();
            this.f52236a = str;
            this.f52237b = str2;
            this.f52238c = inputStream;
        }

        public C16618b(String str, String str2, String str3) {
            this.f52239d = new Properties();
            this.f52236a = str;
            this.f52237b = str2;
            try {
                this.f52238c = new ByteArrayInputStream(str3.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }

        /* renamed from: a */
        public void m22199a(String str, String str2) {
            this.f52239d.put(str, str2);
        }
    }

    public C16614d(int i) throws Exception {
        this.f52227n = i;
        this.f52228o = new ServerSocket(this.f52227n);
        this.f52229p.setDaemon(true);
        this.f52229p.start();
    }

    /* renamed from: a */
    public void m22214a() {
        try {
            this.f52228o.close();
            this.f52229p.join();
        } catch (IOException | InterruptedException unused) {
        }
    }

    /* renamed from: com.wilbur.clingdemo.c.d$a */
    /* loaded from: classes5.dex */
    private class RunnableC16617a implements Runnable {

        /* renamed from: b */
        private Socket f52235b;

        public RunnableC16617a(Socket socket) {
            this.f52235b = socket;
            Thread thread = new Thread(this);
            thread.setDaemon(true);
            thread.start();
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0063 A[Catch: IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, TRY_ENTER, TryCatch #3 {IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, blocks: (B:3:0x0004, B:6:0x000d, B:9:0x0019, B:11:0x0053, B:17:0x0063, B:19:0x0069, B:21:0x0071, B:23:0x0077, B:26:0x007f, B:28:0x0083, B:30:0x008c, B:33:0x0095, B:39:0x00ab, B:43:0x00b5, B:45:0x00c0, B:48:0x00cd, B:50:0x00e8, B:53:0x00fd, B:55:0x0103, B:57:0x010b, B:60:0x0113, B:61:0x0118, B:63:0x012a, B:64:0x012f, B:65:0x013f, B:67:0x0149, B:69:0x0151, B:70:0x016c, B:71:0x0173, B:73:0x017b, B:74:0x0181, B:75:0x018c), top: B:83:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x008c A[Catch: IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, TryCatch #3 {IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, blocks: (B:3:0x0004, B:6:0x000d, B:9:0x0019, B:11:0x0053, B:17:0x0063, B:19:0x0069, B:21:0x0071, B:23:0x0077, B:26:0x007f, B:28:0x0083, B:30:0x008c, B:33:0x0095, B:39:0x00ab, B:43:0x00b5, B:45:0x00c0, B:48:0x00cd, B:50:0x00e8, B:53:0x00fd, B:55:0x0103, B:57:0x010b, B:60:0x0113, B:61:0x0118, B:63:0x012a, B:64:0x012f, B:65:0x013f, B:67:0x0149, B:69:0x0151, B:70:0x016c, B:71:0x0173, B:73:0x017b, B:74:0x0181, B:75:0x018c), top: B:83:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0095 A[Catch: IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, TryCatch #3 {IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, blocks: (B:3:0x0004, B:6:0x000d, B:9:0x0019, B:11:0x0053, B:17:0x0063, B:19:0x0069, B:21:0x0071, B:23:0x0077, B:26:0x007f, B:28:0x0083, B:30:0x008c, B:33:0x0095, B:39:0x00ab, B:43:0x00b5, B:45:0x00c0, B:48:0x00cd, B:50:0x00e8, B:53:0x00fd, B:55:0x0103, B:57:0x010b, B:60:0x0113, B:61:0x0118, B:63:0x012a, B:64:0x012f, B:65:0x013f, B:67:0x0149, B:69:0x0151, B:70:0x016c, B:71:0x0173, B:73:0x017b, B:74:0x0181, B:75:0x018c), top: B:83:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00c0 A[Catch: IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, TryCatch #3 {IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, blocks: (B:3:0x0004, B:6:0x000d, B:9:0x0019, B:11:0x0053, B:17:0x0063, B:19:0x0069, B:21:0x0071, B:23:0x0077, B:26:0x007f, B:28:0x0083, B:30:0x008c, B:33:0x0095, B:39:0x00ab, B:43:0x00b5, B:45:0x00c0, B:48:0x00cd, B:50:0x00e8, B:53:0x00fd, B:55:0x0103, B:57:0x010b, B:60:0x0113, B:61:0x0118, B:63:0x012a, B:64:0x012f, B:65:0x013f, B:67:0x0149, B:69:0x0151, B:70:0x016c, B:71:0x0173, B:73:0x017b, B:74:0x0181, B:75:0x018c), top: B:83:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00e8 A[Catch: IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, TRY_LEAVE, TryCatch #3 {IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, blocks: (B:3:0x0004, B:6:0x000d, B:9:0x0019, B:11:0x0053, B:17:0x0063, B:19:0x0069, B:21:0x0071, B:23:0x0077, B:26:0x007f, B:28:0x0083, B:30:0x008c, B:33:0x0095, B:39:0x00ab, B:43:0x00b5, B:45:0x00c0, B:48:0x00cd, B:50:0x00e8, B:53:0x00fd, B:55:0x0103, B:57:0x010b, B:60:0x0113, B:61:0x0118, B:63:0x012a, B:64:0x012f, B:65:0x013f, B:67:0x0149, B:69:0x0151, B:70:0x016c, B:71:0x0173, B:73:0x017b, B:74:0x0181, B:75:0x018c), top: B:83:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x017b A[Catch: IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, TryCatch #3 {IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, blocks: (B:3:0x0004, B:6:0x000d, B:9:0x0019, B:11:0x0053, B:17:0x0063, B:19:0x0069, B:21:0x0071, B:23:0x0077, B:26:0x007f, B:28:0x0083, B:30:0x008c, B:33:0x0095, B:39:0x00ab, B:43:0x00b5, B:45:0x00c0, B:48:0x00cd, B:50:0x00e8, B:53:0x00fd, B:55:0x0103, B:57:0x010b, B:60:0x0113, B:61:0x0118, B:63:0x012a, B:64:0x012f, B:65:0x013f, B:67:0x0149, B:69:0x0151, B:70:0x016c, B:71:0x0173, B:73:0x017b, B:74:0x0181, B:75:0x018c), top: B:83:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x0181 A[Catch: IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, TryCatch #3 {IOException -> 0x0193, InterruptedException | Throwable -> 0x01ac, blocks: (B:3:0x0004, B:6:0x000d, B:9:0x0019, B:11:0x0053, B:17:0x0063, B:19:0x0069, B:21:0x0071, B:23:0x0077, B:26:0x007f, B:28:0x0083, B:30:0x008c, B:33:0x0095, B:39:0x00ab, B:43:0x00b5, B:45:0x00c0, B:48:0x00cd, B:50:0x00e8, B:53:0x00fd, B:55:0x0103, B:57:0x010b, B:60:0x0113, B:61:0x0118, B:63:0x012a, B:64:0x012f, B:65:0x013f, B:67:0x0149, B:69:0x0151, B:70:0x016c, B:71:0x0173, B:73:0x017b, B:74:0x0181, B:75:0x018c), top: B:83:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0082 A[SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 429
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wilbur.clingdemo.p438c.C16614d.RunnableC16617a.run():void");
        }

        /* renamed from: a */
        private void m22208a(BufferedReader bufferedReader, Properties properties, Properties properties2, Properties properties3) throws InterruptedException {
            String str;
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    StringTokenizer stringTokenizer = new StringTokenizer(readLine);
                    if (!stringTokenizer.hasMoreTokens()) {
                        m22206a(C16614d.f52217g, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
                    }
                    properties.put("method", stringTokenizer.nextToken());
                    if (!stringTokenizer.hasMoreTokens()) {
                        m22206a(C16614d.f52217g, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                    }
                    String nextToken = stringTokenizer.nextToken();
                    int indexOf = nextToken.indexOf(63);
                    if (indexOf >= 0) {
                        m22204a(nextToken.substring(indexOf + 1), properties2);
                        str = m22207a(nextToken.substring(0, indexOf));
                    } else {
                        str = m22207a(nextToken);
                    }
                    if (stringTokenizer.hasMoreTokens()) {
                        String readLine2 = bufferedReader.readLine();
                        while (readLine2 != null && readLine2.trim().length() > 0) {
                            int indexOf2 = readLine2.indexOf(58);
                            if (indexOf2 >= 0) {
                                properties3.put(readLine2.substring(0, indexOf2).trim().toLowerCase(), readLine2.substring(indexOf2 + 1).trim());
                            }
                            readLine2 = bufferedReader.readLine();
                        }
                    }
                    properties.put("uri", str);
                }
            } catch (IOException e) {
                m22206a(C16614d.f52218h, "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
            }
        }

        /* renamed from: a */
        private void m22203a(String str, byte[] bArr, BufferedReader bufferedReader, Properties properties, Properties properties2) throws InterruptedException {
            String readLine;
            Properties properties3;
            int a;
            int indexOf;
            try {
                int[] a2 = m22200a(bArr, str.getBytes());
                int i = 1;
                for (String readLine2 = bufferedReader.readLine(); readLine2 != null; readLine2 = readLine) {
                    if (readLine2.indexOf(str) == -1) {
                        m22206a(C16614d.f52217g, "BAD REQUEST: Content type is multipart/form-data but next chunk does not start with boundary. Usage: GET /example/file.html");
                    }
                    i++;
                    Properties properties4 = new Properties();
                    readLine = bufferedReader.readLine();
                    while (readLine != null && readLine.trim().length() > 0) {
                        int indexOf2 = readLine.indexOf(58);
                        if (indexOf2 != -1) {
                            properties4.put(readLine.substring(0, indexOf2).trim().toLowerCase(), readLine.substring(indexOf2 + 1).trim());
                        }
                        readLine = bufferedReader.readLine();
                    }
                    if (readLine != null) {
                        String property = properties4.getProperty("content-disposition");
                        if (property == null) {
                            m22206a(C16614d.f52217g, "BAD REQUEST: Content type is multipart/form-data but no content-disposition info found. Usage: GET /example/file.html");
                        }
                        StringTokenizer stringTokenizer = new StringTokenizer(property, "; ");
                        Properties properties5 = new Properties();
                        while (stringTokenizer.hasMoreTokens()) {
                            String nextToken = stringTokenizer.nextToken();
                            int indexOf3 = nextToken.indexOf(61);
                            if (indexOf3 != -1) {
                                properties5.put(nextToken.substring(0, indexOf3).trim().toLowerCase(), nextToken.substring(indexOf3 + 1).trim());
                            }
                        }
                        String property2 = properties5.getProperty("name");
                        String substring = property2.substring(1, property2.length() - 1);
                        String str2 = "";
                        if (properties4.getProperty(AbstractC2772e.f5647d) == null) {
                            while (readLine != null && readLine.indexOf(str) == -1) {
                                readLine = bufferedReader.readLine();
                                if (readLine != null) {
                                    str2 = readLine.indexOf(str) == -1 ? str2 + readLine : str2 + readLine.substring(0, indexOf - 2);
                                }
                            }
                            properties3 = properties;
                        } else {
                            if (i > a2.length) {
                                m22206a(C16614d.f52218h, "Error processing request");
                            }
                            properties2.put(substring, m22201a(bArr, m22202a(bArr, a2[i - 2]), (a2[i - 1] - a) - 4));
                            String property3 = properties5.getProperty(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME);
                            str2 = property3.substring(1, property3.length() - 1);
                            do {
                                readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                            } while (readLine.indexOf(str) == -1);
                            properties3 = properties;
                        }
                        properties3.put(substring, str2);
                    }
                }
            } catch (IOException e) {
                m22206a(C16614d.f52218h, "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
            }
        }

        /* renamed from: a */
        public int[] m22200a(byte[] bArr, byte[] bArr2) {
            Vector vector = new Vector();
            int i = 0;
            int i2 = 0;
            int i3 = -1;
            while (i < bArr.length) {
                if (bArr[i] == bArr2[i2]) {
                    if (i2 == 0) {
                        i3 = i;
                    }
                    i2++;
                    if (i2 == bArr2.length) {
                        vector.addElement(new Integer(i3));
                    } else {
                        i++;
                    }
                } else {
                    i -= i2;
                }
                i2 = 0;
                i3 = -1;
                i++;
            }
            int[] iArr = new int[vector.size()];
            for (int i4 = 0; i4 < iArr.length; i4++) {
                iArr[i4] = ((Integer) vector.elementAt(i4)).intValue();
            }
            return iArr;
        }

        /* renamed from: a */
        private String m22201a(byte[] bArr, int i, int i2) {
            if (i2 <= 0) {
                return "";
            }
            try {
                File createTempFile = File.createTempFile("NanoHTTPD", "", new File(System.getProperty("java.io.tmpdir")));
                FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
                fileOutputStream.write(bArr, i, i2);
                fileOutputStream.close();
                return createTempFile.getAbsolutePath();
            } catch (Exception e) {
                PrintStream printStream = System.err;
                printStream.println("Error: " + e.getMessage());
                return "";
            }
        }

        /* renamed from: a */
        private int m22202a(byte[] bArr, int i) {
            while (i < bArr.length) {
                if (bArr[i] == 13) {
                    i++;
                    if (bArr[i] == 10) {
                        i++;
                        if (bArr[i] == 13) {
                            i++;
                            if (bArr[i] == 10) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                i++;
            }
            return i + 1;
        }

        /* renamed from: a */
        private String m22207a(String str) throws InterruptedException {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                int i = 0;
                while (i < str.length()) {
                    char charAt = str.charAt(i);
                    if (charAt == '%') {
                        stringBuffer.append((char) Integer.parseInt(str.substring(i + 1, i + 3), 16));
                        i += 2;
                    } else if (charAt != '+') {
                        stringBuffer.append(charAt);
                    } else {
                        stringBuffer.append(' ');
                    }
                    i++;
                }
                return stringBuffer.toString();
            } catch (Exception unused) {
                m22206a(C16614d.f52217g, "BAD REQUEST: Bad percent-encoding.");
                return null;
            }
        }

        /* renamed from: a */
        private void m22204a(String str, Properties properties) throws InterruptedException {
            if (str != null) {
                StringTokenizer stringTokenizer = new StringTokenizer(str, C2773a.f5664b);
                while (stringTokenizer.hasMoreTokens()) {
                    String nextToken = stringTokenizer.nextToken();
                    int indexOf = nextToken.indexOf(61);
                    if (indexOf >= 0) {
                        properties.put(m22207a(nextToken.substring(0, indexOf)).trim(), m22207a(nextToken.substring(indexOf + 1)));
                    }
                }
            }
        }

        /* renamed from: a */
        private void m22206a(String str, String str2) throws InterruptedException {
            m22205a(str, "text/plain", (Properties) null, new ByteArrayInputStream(str2.getBytes()));
            throw new InterruptedException();
        }

        /* renamed from: a */
        private void m22205a(String str, String str2, Properties properties, InputStream inputStream) {
            try {
                try {
                    if (str != null) {
                        OutputStream outputStream = this.f52235b.getOutputStream();
                        PrintWriter printWriter = new PrintWriter(outputStream);
                        printWriter.print("HTTP/1.0 " + str + " \r\n");
                        if (str2 != null) {
                            printWriter.print("Content-Type: " + str2 + "\r\n");
                        }
                        if (properties == null || properties.getProperty("Date") == null) {
                            printWriter.print("Date: " + C16614d.f52225s.format(new Date()) + "\r\n");
                        }
                        if (properties != null) {
                            Enumeration keys = properties.keys();
                            while (keys.hasMoreElements()) {
                                String str3 = (String) keys.nextElement();
                                String property = properties.getProperty(str3);
                                printWriter.print(str3 + ": " + property + "\r\n");
                            }
                        }
                        printWriter.print("\r\n");
                        printWriter.flush();
                        if (inputStream != null) {
                            int available = inputStream.available();
                            byte[] bArr = new byte[2048];
                            while (available > 0) {
                                int read = inputStream.read(bArr, 0, available > 2048 ? 2048 : available);
                                if (read <= 0) {
                                    break;
                                }
                                outputStream.write(bArr, 0, read);
                                available -= read;
                            }
                        }
                        outputStream.flush();
                        outputStream.close();
                        if (inputStream != null) {
                            inputStream.close();
                            return;
                        }
                        return;
                    }
                    throw new Error("sendResponse(): Status can't be null.");
                } catch (IOException unused) {
                    this.f52235b.close();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    /* renamed from: a */
    private String m22212a(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, "/ ", true);
        String str2 = "";
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            if (nextToken.equals("/")) {
                str2 = str2 + "/";
            } else if (nextToken.equals(ConstantUtils.PLACEHOLDER_STR_ONE)) {
                str2 = str2 + "%20";
            } else {
                str2 = str2 + URLEncoder.encode(nextToken);
            }
        }
        return str2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:123|74|(1:76)(1:77)|(1:79)|80|(10:86|119|87|88|121|89|91|92|124|(1:109)(2:96|(1:98)(9:99|(1:101)|102|(1:104)(1:105)|106|107|108|115|116)))|90|91|92|124|(1:94)|109) */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x03db, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x03e0, code lost:
        r0.printStackTrace();
        r0 = new com.wilbur.clingdemo.p438c.C16614d.C16618b(r23, com.wilbur.clingdemo.p438c.C16614d.f52215e, r16, "FORBIDDEN: Reading file failed.");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.wilbur.clingdemo.p438c.C16614d.C16618b m22210a(java.lang.String r24, java.util.Properties r25, java.io.File r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 1014
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wilbur.clingdemo.p438c.C16614d.m22210a(java.lang.String, java.util.Properties, java.io.File, boolean):com.wilbur.clingdemo.c.d$b");
    }

    static {
        StringTokenizer stringTokenizer = new StringTokenizer("css\t\ttext/css js\t\t\ttext/javascript htm\t\ttext/html html\t\ttext/html txt\t\ttext/plain asc\t\ttext/plain gif\t\timage/gif jpg\t\timage/jpeg jpeg\t\timage/jpeg png\t\timage/png mp3\t\taudio/mpeg m3u\t\taudio/mpeg-url pdf\t\tapplication/pdf doc\t\tapplication/msword ogg\t\tapplication/x-ogg zip\t\tapplication/octet-stream exe\t\tapplication/octet-stream class\t\tapplication/octet-stream ");
        while (stringTokenizer.hasMoreTokens()) {
            f52224r.put(stringTokenizer.nextToken(), stringTokenizer.nextToken());
        }
        f52225s = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        f52225s.setTimeZone(TimeZone.getTimeZone("GMT"));
    }
}

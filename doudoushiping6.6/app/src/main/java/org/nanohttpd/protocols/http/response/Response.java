package org.nanohttpd.protocols.http.response;

import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.GZIPOutputStream;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;
import org.nanohttpd.protocols.http.NanoHTTPD;
import org.nanohttpd.protocols.http.p591a.C21418a;
import org.nanohttpd.protocols.http.request.Method;

/* loaded from: classes.dex */
public class Response implements Closeable {

    /* renamed from: a */
    private AbstractC21435b f66230a;

    /* renamed from: b */
    private String f66231b;

    /* renamed from: c */
    private InputStream f66232c;

    /* renamed from: d */
    private long f66233d;

    /* renamed from: g */
    private Method f66236g;

    /* renamed from: h */
    private boolean f66237h;

    /* renamed from: i */
    private boolean f66238i;

    /* renamed from: j */
    private List<String> f66239j;

    /* renamed from: e */
    private final Map<String, String> f66234e = new HashMap<String, String>() { // from class: org.nanohttpd.protocols.http.response.Response.1
        public String put(String str, String str2) {
            Response.this.f66235f.put(str == null ? str : str.toLowerCase(), str2);
            return (String) super.put((C214331) str, str2);
        }
    };

    /* renamed from: f */
    private final Map<String, String> f66235f = new HashMap();

    /* renamed from: k */
    private GzipUsage f66240k = GzipUsage.DEFAULT;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum GzipUsage {
        DEFAULT,
        ALWAYS,
        NEVER
    }

    protected Response(AbstractC21435b bVar, String str, InputStream inputStream, long j) {
        this.f66230a = bVar;
        this.f66231b = str;
        boolean z = false;
        if (inputStream == null) {
            this.f66232c = new ByteArrayInputStream(new byte[0]);
            this.f66233d = 0L;
        } else {
            this.f66232c = inputStream;
            this.f66233d = j;
        }
        this.f66237h = this.f66233d < 0 ? true : z;
        this.f66238i = true;
        this.f66239j = new ArrayList(10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f66232c;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    /* renamed from: a */
    public void m1555a(String str) {
        this.f66239j.add(str);
    }

    /* renamed from: a */
    public List<String> m1561a() {
        return this.f66239j;
    }

    /* renamed from: a */
    public void m1554a(String str, String str2) {
        this.f66234e.put(str, str2);
    }

    /* renamed from: a */
    public void m1546a(boolean z) {
        if (z) {
            this.f66234e.put("connection", "close");
        } else {
            this.f66234e.remove("connection");
        }
    }

    /* renamed from: b */
    public boolean m1545b() {
        return "close".equals(m1543b("connection"));
    }

    /* renamed from: c */
    public InputStream m1541c() {
        return this.f66232c;
    }

    /* renamed from: b */
    public String m1543b(String str) {
        return this.f66235f.get(str.toLowerCase());
    }

    /* renamed from: d */
    public String m1537d() {
        return this.f66231b;
    }

    /* renamed from: e */
    public Method m1534e() {
        return this.f66236g;
    }

    /* renamed from: f */
    public AbstractC21435b m1533f() {
        return this.f66230a;
    }

    /* renamed from: b */
    public void m1542b(boolean z) {
        this.f66238i = z;
    }

    /* renamed from: a */
    public void m1559a(OutputStream outputStream) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        try {
            if (this.f66230a != null) {
                PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, new C21418a(this.f66231b).m1610c())), false);
                printWriter.append("HTTP/1.1 ").append((CharSequence) this.f66230a.getDescription()).append(" \r\n");
                if (this.f66231b != null) {
                    m1556a(printWriter, "Content-Type", this.f66231b);
                }
                if (m1543b("date") == null) {
                    m1556a(printWriter, "Date", simpleDateFormat.format(new Date()));
                }
                for (Map.Entry<String, String> entry : this.f66234e.entrySet()) {
                    m1556a(printWriter, entry.getKey(), entry.getValue());
                }
                for (String str : this.f66239j) {
                    m1556a(printWriter, C20552k.f63511ag, str);
                }
                if (m1543b("connection") == null) {
                    m1556a(printWriter, "Connection", this.f66238i ? C20551j.f63430e : "close");
                }
                if (m1543b("content-length") != null) {
                    m1535d(false);
                }
                if (m1532g()) {
                    m1556a(printWriter, "Content-Encoding", "gzip");
                    m1538c(true);
                }
                long j = this.f66232c != null ? this.f66233d : 0L;
                if (this.f66236g != Method.HEAD && this.f66237h) {
                    m1556a(printWriter, C20552k.f63617g, C20551j.f63427b);
                } else if (!m1532g()) {
                    j = m1557a(printWriter, j);
                }
                printWriter.append("\r\n");
                printWriter.flush();
                m1558a(outputStream, j);
                outputStream.flush();
                NanoHTTPD.m1646a(this.f66232c);
                return;
            }
            throw new Error("sendResponse(): Status can't be null.");
        } catch (IOException e) {
            NanoHTTPD.f66165k.log(Level.SEVERE, "Could not send response to the client", (Throwable) e);
        }
    }

    /* renamed from: a */
    protected void m1556a(PrintWriter printWriter, String str, String str2) {
        printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
    }

    /* renamed from: a */
    protected long m1557a(PrintWriter printWriter, long j) {
        String b = m1543b("content-length");
        if (b != null) {
            try {
                return Long.parseLong(b);
            } catch (NumberFormatException unused) {
                Logger logger = NanoHTTPD.f66165k;
                logger.severe("content-length was no number " + b);
                return j;
            }
        } else {
            printWriter.print("Content-Length: " + j + "\r\n");
            return j;
        }
    }

    /* renamed from: a */
    private void m1558a(OutputStream outputStream, long j) throws IOException {
        if (this.f66236g == Method.HEAD || !this.f66237h) {
            m1544b(outputStream, j);
            return;
        }
        C21434a aVar = new C21434a(outputStream);
        m1544b(aVar, -1L);
        aVar.m1531a();
    }

    /* renamed from: b */
    private void m1544b(OutputStream outputStream, long j) throws IOException {
        if (m1532g()) {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
            m1540c(gZIPOutputStream, -1L);
            gZIPOutputStream.finish();
            return;
        }
        m1540c(outputStream, j);
    }

    /* renamed from: c */
    private void m1540c(OutputStream outputStream, long j) throws IOException {
        long j2;
        byte[] bArr = new byte[(int) 16384];
        boolean z = j == -1;
        while (true) {
            if (j > 0 || z) {
                if (z) {
                    j2 = 16384;
                } else {
                    j2 = Math.min(j, 16384L);
                }
                int read = this.f66232c.read(bArr, 0, (int) j2);
                if (read > 0) {
                    try {
                        outputStream.write(bArr, 0, read);
                    } catch (Exception unused) {
                        InputStream inputStream = this.f66232c;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    }
                    if (!z) {
                        j -= read;
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: c */
    public void m1538c(boolean z) {
        this.f66237h = z;
    }

    /* renamed from: a */
    public void m1560a(InputStream inputStream) {
        this.f66232c = inputStream;
    }

    /* renamed from: c */
    public void m1539c(String str) {
        this.f66231b = str;
    }

    /* renamed from: a */
    public void m1553a(Method method) {
        this.f66236g = method;
    }

    /* renamed from: a */
    public void m1551a(AbstractC21435b bVar) {
        this.f66230a = bVar;
    }

    /* renamed from: a */
    public static Response m1550a(AbstractC21435b bVar, String str, InputStream inputStream) {
        return new Response(bVar, str, inputStream, -1L);
    }

    /* renamed from: a */
    public static Response m1547a(AbstractC21435b bVar, String str, byte[] bArr) {
        return m1549a(bVar, str, new ByteArrayInputStream(bArr), bArr.length);
    }

    /* renamed from: a */
    public static Response m1549a(AbstractC21435b bVar, String str, InputStream inputStream, long j) {
        return new Response(bVar, str, inputStream, j);
    }

    /* renamed from: a */
    public static Response m1548a(AbstractC21435b bVar, String str, String str2) {
        byte[] bArr;
        C21418a aVar = new C21418a(str);
        if (str2 == null) {
            return m1549a(bVar, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        try {
            if (!Charset.forName(aVar.m1610c()).newEncoder().canEncode(str2)) {
                aVar = aVar.m1607f();
            }
            bArr = str2.getBytes(aVar.m1610c());
        } catch (UnsupportedEncodingException e) {
            NanoHTTPD.f66165k.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e);
            bArr = new byte[0];
        }
        return m1549a(bVar, aVar.m1613a(), new ByteArrayInputStream(bArr), bArr.length);
    }

    /* renamed from: d */
    public static Response m1536d(String str) {
        return m1548a(Status.OK, "text/html", str);
    }

    /* renamed from: d */
    public Response m1535d(boolean z) {
        this.f66240k = z ? GzipUsage.ALWAYS : GzipUsage.NEVER;
        return this;
    }

    /* renamed from: g */
    public boolean m1532g() {
        return this.f66240k == GzipUsage.DEFAULT ? m1537d() != null && (m1537d().toLowerCase().contains("text/") || m1537d().toLowerCase().contains("/json")) : this.f66240k == GzipUsage.ALWAYS;
    }
}

package org.nanohttpd.protocols.http;

import com.alipay.sdk.p084f.AbstractC2772e;
import com.alipay.sdk.p086g.C2773a;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.regex.Matcher;
import javax.net.ssl.SSLException;
import org.eclipse.jetty.http.C20559q;
import org.nanohttpd.protocols.http.NanoHTTPD;
import org.nanohttpd.protocols.http.p591a.C21418a;
import org.nanohttpd.protocols.http.p591a.C21420c;
import org.nanohttpd.protocols.http.p593c.AbstractC21428d;
import org.nanohttpd.protocols.http.p593c.AbstractC21429e;
import org.nanohttpd.protocols.http.request.Method;
import org.nanohttpd.protocols.http.response.Response;
import org.nanohttpd.protocols.http.response.Status;

/* renamed from: org.nanohttpd.protocols.http.b */
/* loaded from: classes.dex */
public class C21421b implements AbstractC21424c {

    /* renamed from: a */
    public static final String f66197a = "postData";

    /* renamed from: b */
    public static final int f66198b = 8192;

    /* renamed from: c */
    public static final int f66199c = 1024;

    /* renamed from: d */
    private static final int f66200d = 512;

    /* renamed from: e */
    private static final int f66201e = 1024;

    /* renamed from: f */
    private final NanoHTTPD f66202f;

    /* renamed from: g */
    private final AbstractC21429e f66203g;

    /* renamed from: h */
    private final OutputStream f66204h;

    /* renamed from: i */
    private final BufferedInputStream f66205i;

    /* renamed from: j */
    private int f66206j;

    /* renamed from: k */
    private int f66207k;

    /* renamed from: l */
    private String f66208l;

    /* renamed from: m */
    private Method f66209m;

    /* renamed from: n */
    private Map<String, List<String>> f66210n;

    /* renamed from: o */
    private Map<String, String> f66211o;

    /* renamed from: p */
    private C21420c f66212p;

    /* renamed from: q */
    private String f66213q;

    /* renamed from: r */
    private String f66214r;

    /* renamed from: s */
    private String f66215s;

    /* renamed from: t */
    private String f66216t;

    public C21421b(NanoHTTPD nanoHTTPD, AbstractC21429e eVar, InputStream inputStream, OutputStream outputStream) {
        this.f66202f = nanoHTTPD;
        this.f66203g = eVar;
        this.f66205i = new BufferedInputStream(inputStream, 8192);
        this.f66204h = outputStream;
    }

    public C21421b(NanoHTTPD nanoHTTPD, AbstractC21429e eVar, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
        this.f66202f = nanoHTTPD;
        this.f66203g = eVar;
        this.f66205i = new BufferedInputStream(inputStream, 8192);
        this.f66204h = outputStream;
        this.f66214r = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
        this.f66215s = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "localhost" : inetAddress.getHostName().toString();
        this.f66211o = new HashMap();
    }

    /* renamed from: a */
    private void m1599a(BufferedReader bufferedReader, Map<String, String> map, Map<String, List<String>> map2, Map<String, String> map3) throws NanoHTTPD.ResponseException {
        String str;
        try {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                StringTokenizer stringTokenizer = new StringTokenizer(readLine);
                if (stringTokenizer.hasMoreTokens()) {
                    map.put("method", stringTokenizer.nextToken());
                    if (stringTokenizer.hasMoreTokens()) {
                        String nextToken = stringTokenizer.nextToken();
                        int indexOf = nextToken.indexOf(63);
                        if (indexOf >= 0) {
                            m1598a(nextToken.substring(indexOf + 1), map2);
                            str = NanoHTTPD.m1628d(nextToken.substring(0, indexOf));
                        } else {
                            str = NanoHTTPD.m1628d(nextToken);
                        }
                        if (stringTokenizer.hasMoreTokens()) {
                            this.f66216t = stringTokenizer.nextToken();
                        } else {
                            this.f66216t = C20559q.f63754c;
                            NanoHTTPD.f66165k.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
                        }
                        String readLine2 = bufferedReader.readLine();
                        while (readLine2 != null && !readLine2.trim().isEmpty()) {
                            int indexOf2 = readLine2.indexOf(58);
                            if (indexOf2 >= 0) {
                                map3.put(readLine2.substring(0, indexOf2).trim().toLowerCase(Locale.US), readLine2.substring(indexOf2 + 1).trim());
                            }
                            readLine2 = bufferedReader.readLine();
                        }
                        map.put("uri", str);
                        return;
                    }
                    throw new NanoHTTPD.ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                }
                throw new NanoHTTPD.ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
            }
        } catch (IOException e) {
            Status status = Status.INTERNAL_ERROR;
            throw new NanoHTTPD.ResponseException(status, "SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
        }
    }

    /* renamed from: a */
    private void m1595a(C21418a aVar, ByteBuffer byteBuffer, Map<String, List<String>> map, Map<String, String> map2) throws NanoHTTPD.ResponseException {
        String sb;
        try {
            int[] a = m1596a(byteBuffer, aVar.m1609d().getBytes());
            int i = 2;
            if (a.length >= 2) {
                int i2 = 1024;
                byte[] bArr = new byte[1024];
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    int i6 = 1;
                    if (i4 < a.length - 1) {
                        byteBuffer.position(a[i4]);
                        int remaining = byteBuffer.remaining() < i2 ? byteBuffer.remaining() : 1024;
                        byteBuffer.get(bArr, i3, remaining);
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, i3, remaining), Charset.forName(aVar.m1610c())), remaining);
                        String readLine = bufferedReader.readLine();
                        if (readLine == null || !readLine.contains(aVar.m1609d())) {
                            break;
                        }
                        String readLine2 = bufferedReader.readLine();
                        String str = null;
                        int i7 = i5;
                        String str2 = null;
                        String str3 = null;
                        int i8 = 2;
                        while (readLine2 != null && readLine2.trim().length() > 0) {
                            Matcher matcher = NanoHTTPD.f66157c.matcher(readLine2);
                            if (matcher.matches()) {
                                Matcher matcher2 = NanoHTTPD.f66161g.matcher(matcher.group(i));
                                while (matcher2.find()) {
                                    String group = matcher2.group(i6);
                                    if ("name".equalsIgnoreCase(group)) {
                                        sb = matcher2.group(2);
                                    } else {
                                        if (TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME.equalsIgnoreCase(group)) {
                                            String group2 = matcher2.group(2);
                                            if (!group2.isEmpty()) {
                                                if (i7 > 0) {
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append(str);
                                                    i7++;
                                                    sb2.append(String.valueOf(i7));
                                                    sb = sb2.toString();
                                                    str2 = group2;
                                                } else {
                                                    i7++;
                                                }
                                            }
                                            str2 = group2;
                                        }
                                        i6 = 1;
                                    }
                                    str = sb;
                                    i6 = 1;
                                }
                            }
                            Matcher matcher3 = NanoHTTPD.f66159e.matcher(readLine2);
                            if (matcher3.matches()) {
                                str3 = matcher3.group(2).trim();
                            }
                            readLine2 = bufferedReader.readLine();
                            i8++;
                            i = 2;
                            i6 = 1;
                        }
                        int i9 = 0;
                        while (true) {
                            i8--;
                            if (i8 <= 0) {
                                break;
                            }
                            i9 = m1594a(bArr, i9);
                        }
                        if (i9 < remaining - 4) {
                            int i10 = a[i4] + i9;
                            i4++;
                            int i11 = a[i4] - 4;
                            byteBuffer.position(i10);
                            List<String> list = map.get(str);
                            if (list == null) {
                                list = new ArrayList<>();
                                map.put(str, list);
                            }
                            if (str3 == null) {
                                byte[] bArr2 = new byte[i11 - i10];
                                byteBuffer.get(bArr2);
                                list.add(new String(bArr2, aVar.m1610c()));
                            } else {
                                String a2 = m1597a(byteBuffer, i10, i11 - i10, str2);
                                if (!map2.containsKey(str)) {
                                    map2.put(str, a2);
                                } else {
                                    int i12 = 2;
                                    while (true) {
                                        if (!map2.containsKey(str + i12)) {
                                            break;
                                        }
                                        i12++;
                                    }
                                    map2.put(str + i12, a2);
                                }
                                list.add(str2);
                            }
                            i5 = i7;
                            i2 = 1024;
                            i = 2;
                            i3 = 0;
                        } else {
                            throw new NanoHTTPD.ResponseException(Status.INTERNAL_ERROR, "Multipart header size exceeds MAX_HEADER_SIZE.");
                        }
                    } else {
                        return;
                    }
                }
                throw new NanoHTTPD.ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");
            }
            throw new NanoHTTPD.ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");
        } catch (NanoHTTPD.ResponseException e) {
            throw e;
        } catch (Exception e2) {
            throw new NanoHTTPD.ResponseException(Status.INTERNAL_ERROR, e2.toString());
        }
    }

    /* renamed from: a */
    private int m1594a(byte[] bArr, int i) {
        while (bArr[i] != 10) {
            i++;
        }
        return i + 1;
    }

    /* renamed from: a */
    private void m1598a(String str, Map<String, List<String>> map) {
        String str2;
        String str3;
        if (str == null) {
            this.f66213q = "";
            return;
        }
        this.f66213q = str;
        StringTokenizer stringTokenizer = new StringTokenizer(str, C2773a.f5664b);
        while (stringTokenizer.hasMoreTokens()) {
            String nextToken = stringTokenizer.nextToken();
            int indexOf = nextToken.indexOf(61);
            if (indexOf >= 0) {
                str3 = NanoHTTPD.m1628d(nextToken.substring(0, indexOf)).trim();
                str2 = NanoHTTPD.m1628d(nextToken.substring(indexOf + 1));
            } else {
                str3 = NanoHTTPD.m1628d(nextToken).trim();
                str2 = "";
            }
            List<String> list = map.get(str3);
            if (list == null) {
                list = new ArrayList<>();
                map.put(str3, list);
            }
            list.add(str2);
        }
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    /* renamed from: a */
    public void mo1587a() throws IOException {
        byte[] bArr;
        Response response = null;
        try {
            try {
                try {
                    try {
                        try {
                            bArr = new byte[8192];
                            this.f66206j = 0;
                            this.f66207k = 0;
                            this.f66205i.mark(8192);
                        } catch (SocketTimeoutException e) {
                            throw e;
                        }
                    } catch (NanoHTTPD.ResponseException e2) {
                        Response.m1548a(e2.getStatus(), "text/plain", e2.getMessage()).m1559a(this.f66204h);
                        NanoHTTPD.m1646a(this.f66204h);
                    }
                } catch (SocketException e3) {
                    throw e3;
                }
            } catch (SSLException e4) {
                Response.m1548a(Status.INTERNAL_ERROR, "text/plain", "SSL PROTOCOL FAILURE: " + e4.getMessage()).m1559a(this.f66204h);
                NanoHTTPD.m1646a(this.f66204h);
            } catch (IOException e5) {
                Response.m1548a(Status.INTERNAL_ERROR, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e5.getMessage()).m1559a(this.f66204h);
                NanoHTTPD.m1646a(this.f66204h);
            }
            try {
                int read = this.f66205i.read(bArr, 0, 8192);
                if (read != -1) {
                    while (read > 0) {
                        this.f66207k += read;
                        this.f66206j = m1593b(bArr, this.f66207k);
                        if (this.f66206j > 0) {
                            break;
                        }
                        read = this.f66205i.read(bArr, this.f66207k, 8192 - this.f66207k);
                    }
                    if (this.f66206j < this.f66207k) {
                        this.f66205i.reset();
                        this.f66205i.skip(this.f66206j);
                    }
                    this.f66210n = new HashMap();
                    if (this.f66211o == null) {
                        this.f66211o = new HashMap();
                    } else {
                        this.f66211o.clear();
                    }
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.f66207k)));
                    HashMap hashMap = new HashMap();
                    m1599a(bufferedReader, hashMap, this.f66210n, this.f66211o);
                    if (this.f66214r != null) {
                        this.f66211o.put("remote-addr", this.f66214r);
                        this.f66211o.put("http-client-ip", this.f66214r);
                    }
                    this.f66209m = Method.lookup(hashMap.get("method"));
                    if (this.f66209m != null) {
                        this.f66208l = hashMap.get("uri");
                        this.f66212p = new C21420c(this.f66211o);
                        String str = this.f66211o.get("connection");
                        boolean z = C20559q.f63754c.equals(this.f66216t) && (str == null || !str.matches("(?i).*close.*"));
                        response = this.f66202f.mo1635a((AbstractC21424c) this);
                        if (response != null) {
                            String str2 = this.f66211o.get("accept-encoding");
                            this.f66212p.m1601a(response);
                            response.m1553a(this.f66209m);
                            if (str2 == null || !str2.contains("gzip")) {
                                response.m1535d(false);
                            }
                            response.m1542b(z);
                            response.m1559a(this.f66204h);
                            if (!z || response.m1545b()) {
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                            return;
                        }
                        throw new NanoHTTPD.ResponseException(Status.INTERNAL_ERROR, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                    }
                    throw new NanoHTTPD.ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Syntax error. HTTP verb " + hashMap.get("method") + " unhandled.");
                }
                NanoHTTPD.m1646a(this.f66205i);
                NanoHTTPD.m1646a(this.f66204h);
                throw new SocketException("NanoHttpd Shutdown");
            } catch (SSLException e6) {
                throw e6;
            } catch (IOException unused) {
                NanoHTTPD.m1646a(this.f66205i);
                NanoHTTPD.m1646a(this.f66204h);
                throw new SocketException("NanoHttpd Shutdown");
            }
        } finally {
            NanoHTTPD.m1646a((Object) null);
            this.f66203g.mo1570a();
        }
    }

    /* renamed from: b */
    private int m1593b(byte[] bArr, int i) {
        int i2;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i) {
                return 0;
            }
            if (bArr[i3] == 13 && bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                return i3 + 4;
            }
            if (bArr[i3] == 10 && bArr[i4] == 10) {
                return i3 + 2;
            }
            i3 = i4;
        }
    }

    /* renamed from: a */
    private int[] m1596a(ByteBuffer byteBuffer, byte[] bArr) {
        int[] iArr = new int[0];
        if (byteBuffer.remaining() < bArr.length) {
            return iArr;
        }
        byte[] bArr2 = new byte[bArr.length + 4096];
        int remaining = byteBuffer.remaining() < bArr2.length ? byteBuffer.remaining() : bArr2.length;
        byteBuffer.get(bArr2, 0, remaining);
        int length = remaining - bArr.length;
        int[] iArr2 = iArr;
        int i = 0;
        while (true) {
            int[] iArr3 = iArr2;
            int i2 = 0;
            while (i2 < length) {
                int[] iArr4 = iArr3;
                for (int i3 = 0; i3 < bArr.length && bArr2[i2 + i3] == bArr[i3]; i3++) {
                    if (i3 == bArr.length - 1) {
                        int[] iArr5 = new int[iArr4.length + 1];
                        System.arraycopy(iArr4, 0, iArr5, 0, iArr4.length);
                        iArr5[iArr4.length] = i + i2;
                        iArr4 = iArr5;
                    }
                }
                i2++;
                iArr3 = iArr4;
            }
            i += length;
            System.arraycopy(bArr2, bArr2.length - bArr.length, bArr2, 0, bArr.length);
            length = bArr2.length - bArr.length;
            if (byteBuffer.remaining() < length) {
                length = byteBuffer.remaining();
            }
            byteBuffer.get(bArr2, bArr.length, length);
            if (length <= 0) {
                return iArr3;
            }
            iArr2 = iArr3;
        }
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    /* renamed from: b */
    public C21420c mo1585b() {
        return this.f66212p;
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    /* renamed from: c */
    public final Map<String, String> mo1584c() {
        return this.f66211o;
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    /* renamed from: d */
    public final InputStream mo1583d() {
        return this.f66205i;
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    /* renamed from: e */
    public final Method mo1582e() {
        return this.f66209m;
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    @Deprecated
    /* renamed from: f */
    public final Map<String, String> mo1581f() {
        HashMap hashMap = new HashMap();
        for (String str : this.f66210n.keySet()) {
            hashMap.put(str, this.f66210n.get(str).get(0));
        }
        return hashMap;
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    /* renamed from: g */
    public final Map<String, List<String>> mo1580g() {
        return this.f66210n;
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    /* renamed from: h */
    public String mo1579h() {
        return this.f66213q;
    }

    /* renamed from: m */
    private RandomAccessFile m1591m() {
        try {
            return new RandomAccessFile(this.f66203g.mo1569a(null).mo1572b(), "rw");
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    /* renamed from: i */
    public final String mo1578i() {
        return this.f66208l;
    }

    /* renamed from: j */
    public long m1592j() {
        if (this.f66211o.containsKey("content-length")) {
            return Long.parseLong(this.f66211o.get("content-length"));
        }
        int i = this.f66206j;
        int i2 = this.f66207k;
        if (i < i2) {
            return i2 - i;
        }
        return 0L;
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    /* renamed from: a */
    public void mo1586a(Map<String, String> map) throws IOException, NanoHTTPD.ResponseException {
        RandomAccessFile randomAccessFile;
        Throwable th;
        DataOutput dataOutput;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteBuffer byteBuffer;
        try {
            long j = m1592j();
            if (j < 1024) {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                dataOutput = new DataOutputStream(byteArrayOutputStream2);
                byteArrayOutputStream = byteArrayOutputStream2;
                randomAccessFile = null;
            } else {
                randomAccessFile = m1591m();
                byteArrayOutputStream = null;
                dataOutput = randomAccessFile;
            }
            try {
                byte[] bArr = new byte[512];
                while (this.f66207k >= 0 && j > 0) {
                    this.f66207k = this.f66205i.read(bArr, 0, (int) Math.min(j, 512L));
                    j -= this.f66207k;
                    if (this.f66207k > 0) {
                        dataOutput.write(bArr, 0, this.f66207k);
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteBuffer = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                } else {
                    byteBuffer = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                    randomAccessFile.seek(0L);
                }
                if (Method.POST.equals(this.f66209m)) {
                    C21418a aVar = new C21418a(this.f66211o.get(AbstractC2772e.f5647d));
                    if (!aVar.m1608e()) {
                        byte[] bArr2 = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr2);
                        String trim = new String(bArr2, aVar.m1610c()).trim();
                        if ("application/x-www-form-urlencoded".equalsIgnoreCase(aVar.m1611b())) {
                            m1598a(trim, this.f66210n);
                        } else if (trim.length() != 0) {
                            map.put(f66197a, trim);
                        }
                    } else if (aVar.m1609d() != null) {
                        m1595a(aVar, byteBuffer, this.f66210n, map);
                    } else {
                        throw new NanoHTTPD.ResponseException(Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                    }
                } else if (Method.PUT.equals(this.f66209m)) {
                    map.put(C16398a.f51310e, m1597a(byteBuffer, 0, byteBuffer.limit(), (String) null));
                }
                NanoHTTPD.m1646a(randomAccessFile);
            } catch (Throwable th2) {
                th = th2;
                NanoHTTPD.m1646a(randomAccessFile);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile = null;
        }
    }

    /* renamed from: a */
    private String m1597a(ByteBuffer byteBuffer, int i, int i2, String str) {
        Throwable th;
        Exception e;
        AbstractC21428d a;
        ByteBuffer duplicate;
        FileOutputStream fileOutputStream;
        if (i2 <= 0) {
            return "";
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                a = this.f66203g.mo1569a(str);
                duplicate = byteBuffer.duplicate();
                fileOutputStream = new FileOutputStream(a.mo1572b());
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            FileChannel channel = fileOutputStream.getChannel();
            duplicate.position(i).limit(i + i2);
            channel.write(duplicate.slice());
            String b = a.mo1572b();
            NanoHTTPD.m1646a(fileOutputStream);
            return b;
        } catch (Exception e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            throw new Error(e);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            NanoHTTPD.m1646a(fileOutputStream2);
            throw th;
        }
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    /* renamed from: k */
    public String mo1577k() {
        return this.f66214r;
    }

    @Override // org.nanohttpd.protocols.http.AbstractC21424c
    /* renamed from: l */
    public String mo1576l() {
        return this.f66215s;
    }
}

package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.C1080C;
import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLException;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.util.bs */
/* loaded from: classes5.dex */
public abstract class AbstractC1260bs {
    public final String OooO00o;
    public final int OooO0O0;
    public volatile ServerSocket OooO0OO;
    public o00Oo0 OooO0Oo;
    public OooO0O0 OooO0o;
    public Thread OooO0o0;
    public o00oO0o OooO0oO;
    public static final Pattern OooO0oo = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);
    public static final Pattern OooO = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
    public static final Pattern OooOO0 = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");
    public static final Logger OooOO0O = Logger.getLogger(AbstractC1260bs.class.getName());

    /* renamed from: com.google.android.exoplayer2.util.bs$OooO */
    /* loaded from: classes5.dex */
    public static class OooO {
        public final String OooO00o;
        public final String OooO0O0;
        public final String OooO0OO;

        public String OooO00o() {
            return String.format("%s=%s; expires=%s", this.OooO00o, this.OooO0O0, this.OooO0OO);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$OooO0O0 */
    /* loaded from: classes5.dex */
    public interface OooO0O0 {
        void OooO00o();

        void OooO0O0(OooO0OO oooO0OO);

        void OooO0OO(OooO0OO oooO0OO);
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$OooO0OO */
    /* loaded from: classes5.dex */
    public class OooO0OO implements Runnable {
        public final InputStream OooO0Oo;
        public final Socket OooO0o0;

        public OooO0OO(InputStream inputStream, Socket socket) {
            this.OooO0Oo = inputStream;
            this.OooO0o0 = socket;
        }

        public void OooO00o() {
            AbstractC1260bs.OooOOo0(this.OooO0Oo);
            AbstractC1260bs.OooOOo0(this.OooO0o0);
        }

        @Override // java.lang.Runnable
        public void run() {
            OutputStream outputStream = null;
            try {
                try {
                    outputStream = this.OooO0o0.getOutputStream();
                    OooOo oooOo = new OooOo(AbstractC1260bs.this.OooO0oO.create(), this.OooO0Oo, outputStream, this.OooO0o0.getInetAddress());
                    while (!this.OooO0o0.isClosed()) {
                        oooOo.OooO0oO();
                    }
                } catch (Exception e) {
                    if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                        AbstractC1260bs.OooOO0O.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
                    }
                }
            } finally {
                AbstractC1260bs.OooOOo0(outputStream);
                AbstractC1260bs.OooOOo0(this.OooO0Oo);
                AbstractC1260bs.OooOOo0(this.OooO0o0);
                AbstractC1260bs.this.OooO0o.OooO0OO(this);
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$OooO0o */
    /* loaded from: classes5.dex */
    public static class OooO0o {
        public final String OooO00o;
        public final String OooO0O0;
        public final String OooO0OO;
        public final String OooO0Oo;
        public static final Pattern OooO0o0 = Pattern.compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);
        public static final Pattern OooO0o = Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);
        public static final Pattern OooO0oO = Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);

        public OooO0o(String str) {
            this.OooO00o = str;
            if (str != null) {
                this.OooO0O0 = OooO0Oo(str, OooO0o0, "", 1);
                this.OooO0OO = OooO0Oo(str, OooO0o, null, 2);
            } else {
                this.OooO0O0 = "";
                this.OooO0OO = "UTF-8";
            }
            if ("multipart/form-data".equalsIgnoreCase(this.OooO0O0)) {
                this.OooO0Oo = OooO0Oo(str, OooO0oO, null, 2);
            } else {
                this.OooO0Oo = null;
            }
        }

        public String OooO00o() {
            return this.OooO0Oo;
        }

        public String OooO0O0() {
            return this.OooO0O0;
        }

        public String OooO0OO() {
            return this.OooO00o;
        }

        public final String OooO0Oo(String str, Pattern pattern, String str2, int i) {
            Matcher matcher = pattern.matcher(str);
            return matcher.find() ? matcher.group(i) : str2;
        }

        public boolean OooO0o() {
            return "multipart/form-data".equalsIgnoreCase(this.OooO0O0);
        }

        public String OooO0o0() {
            String str = this.OooO0OO;
            return str == null ? C1080C.ASCII_NAME : str;
        }

        public OooO0o OooO0oO() {
            if (this.OooO0OO != null) {
                return this;
            }
            return new OooO0o(this.OooO00o + "; charset=UTF-8");
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$OooOO0 */
    /* loaded from: classes5.dex */
    public class OooOO0 implements Iterable<String> {
        public final HashMap<String, String> OooO0Oo = new HashMap<>();
        public final ArrayList<OooO> OooO0o0 = new ArrayList<>();

        public OooOO0(AbstractC1260bs bsVar, Map<String, String> map) {
            String str = map.get("cookie");
            if (str != null) {
                for (String str2 : str.split(";")) {
                    String[] split = str2.trim().split(FlacStreamMetadata.SEPARATOR);
                    if (split.length == 2) {
                        this.OooO0Oo.put(split[0], split[1]);
                    }
                }
            }
        }

        public void OooO00o(o000oOoO o000oooo) {
            Iterator<OooO> it = this.OooO0o0.iterator();
            while (it.hasNext()) {
                o000oooo.OooO0O0("Set-Cookie", it.next().OooO00o());
            }
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.OooO0Oo.keySet().iterator();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$OooOO0O */
    /* loaded from: classes5.dex */
    public static class OooOO0O implements OooO0O0 {
        public long OooO00o;
        public final List<OooO0OO> OooO0O0 = Collections.synchronizedList(new ArrayList());

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.OooO0O0
        public void OooO00o() {
            Iterator it = new ArrayList(this.OooO0O0).iterator();
            while (it.hasNext()) {
                ((OooO0OO) it.next()).OooO00o();
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.OooO0O0
        public void OooO0O0(OooO0OO oooO0OO) {
            this.OooO00o++;
            Thread thread = new Thread(oooO0OO);
            thread.setDaemon(true);
            thread.setName("NanoHttpd Request Processor (#" + this.OooO00o + ")");
            this.OooO0O0.add(oooO0OO);
            thread.start();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.OooO0O0
        public void OooO0OO(OooO0OO oooO0OO) {
            this.OooO0O0.remove(oooO0OO);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$OooOOO */
    /* loaded from: classes5.dex */
    public static class OooOOO implements o00Ooo {
        public final File OooO00o;
        public final OutputStream OooO0O0;

        public OooOOO(File file) throws IOException {
            this.OooO00o = File.createTempFile("NanoHTTPD-", "", file);
            this.OooO0O0 = new FileOutputStream(this.OooO00o);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.o00Ooo
        public void delete() throws Exception {
            AbstractC1260bs.OooOOo0(this.OooO0O0);
            if (!this.OooO00o.delete()) {
                throw new Exception("could not delete temporary file: " + this.OooO00o.getAbsolutePath());
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.o00Ooo
        public String getName() {
            return this.OooO00o.getAbsolutePath();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$OooOOO0 */
    /* loaded from: classes5.dex */
    public static class OooOOO0 implements o00Oo0 {
        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.o00Oo0
        public ServerSocket create() throws IOException {
            return new ServerSocket();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$OooOOOO */
    /* loaded from: classes5.dex */
    public static class OooOOOO implements oo000o {
        public final File OooO00o;
        public final List<o00Ooo> OooO0O0;

        public OooOOOO() {
            File file = new File(System.getProperty("java.io.tmpdir"));
            this.OooO00o = file;
            if (!file.exists()) {
                this.OooO00o.mkdirs();
            }
            this.OooO0O0 = new ArrayList();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.oo000o
        public o00Ooo OooO00o(String str) throws Exception {
            OooOOO oooOOO = new OooOOO(this.OooO00o);
            this.OooO0O0.add(oooOOO);
            return oooOOO;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.oo000o
        public void clear() {
            for (o00Ooo o00ooo : this.OooO0O0) {
                try {
                    o00ooo.delete();
                } catch (Exception e) {
                    AbstractC1260bs.OooOO0O.log(Level.WARNING, "could not delete file ", (Throwable) e);
                }
            }
            this.OooO0O0.clear();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$OooOo */
    /* loaded from: classes5.dex */
    public class OooOo implements Oooo000 {
        public Map<String, String> OooO;
        public final oo000o OooO00o;
        public final OutputStream OooO0O0;
        public final BufferedInputStream OooO0OO;
        public int OooO0Oo;
        public String OooO0o;
        public int OooO0o0;
        public Oooo0 OooO0oO;
        public Map<String, List<String>> OooO0oo;
        public OooOO0 OooOO0;
        public String OooOO0O;
        public String OooOO0o;
        public String OooOOO0;

        public OooOo(oo000o oo000oVar, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
            this.OooO00o = oo000oVar;
            this.OooO0OO = new BufferedInputStream(inputStream, 8192);
            this.OooO0O0 = outputStream;
            this.OooOO0o = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
            if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
                inetAddress.getHostName().toString();
            }
            this.OooO = new HashMap();
        }

        public long OooO() {
            if (this.OooO.containsKey("content-length")) {
                return Long.parseLong(this.OooO.get("content-length"));
            }
            int i = this.OooO0Oo;
            int i2 = this.OooO0o0;
            if (i < i2) {
                return i2 - i;
            }
            return 0L;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.Oooo000
        @Deprecated
        public final Map<String, String> OooO00o() {
            HashMap hashMap = new HashMap();
            for (String str : this.OooO0oo.keySet()) {
                hashMap.put(str, this.OooO0oo.get(str).get(0));
            }
            return hashMap;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.Oooo000
        public void OooO0O0(Map<String, String> map) throws IOException, o0OoOo0 {
            Throwable th;
            long OooO;
            DataOutput dataOutput;
            RandomAccessFile randomAccessFile;
            ByteArrayOutputStream byteArrayOutputStream;
            ByteBuffer byteBuffer;
            RandomAccessFile randomAccessFile2 = null;
            try {
                OooO = OooO();
                if (OooO < IjkMediaMeta.AV_CH_SIDE_RIGHT) {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    dataOutput = new DataOutputStream(byteArrayOutputStream);
                    randomAccessFile = null;
                } else {
                    randomAccessFile = OooOO0O();
                    byteArrayOutputStream = null;
                    dataOutput = randomAccessFile;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                byte[] bArr = new byte[512];
                while (this.OooO0o0 >= 0 && OooO > 0) {
                    int read = this.OooO0OO.read(bArr, 0, (int) Math.min(OooO, 512L));
                    this.OooO0o0 = read;
                    OooO -= read;
                    if (read > 0) {
                        dataOutput.write(bArr, 0, read);
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteBuffer = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                } else {
                    byteBuffer = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                    randomAccessFile.seek(0L);
                }
                if (Oooo0.POST.equals(this.OooO0oO)) {
                    OooO0o oooO0o = new OooO0o(this.OooO.get("content-type"));
                    if (!oooO0o.OooO0o()) {
                        byte[] bArr2 = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr2);
                        String trim = new String(bArr2, oooO0o.OooO0o0()).trim();
                        if ("application/x-www-form-urlencoded".equalsIgnoreCase(oooO0o.OooO0O0())) {
                            OooO0o(trim, this.OooO0oo);
                        } else if (trim.length() != 0) {
                            map.put("postData", trim);
                        }
                    } else if (oooO0o.OooO00o() != null) {
                        OooO0o0(oooO0o, byteBuffer, this.OooO0oo, map);
                    } else {
                        throw new o0OoOo0(o000oOoO.OooO0o.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                    }
                } else if (Oooo0.PUT.equals(this.OooO0oO)) {
                    map.put(DefaultDataSource.SCHEME_CONTENT, OooOO0o(byteBuffer, 0, byteBuffer.limit(), null));
                }
                AbstractC1260bs.OooOOo0(randomAccessFile);
            } catch (Throwable th3) {
                th = th3;
                randomAccessFile2 = randomAccessFile;
                AbstractC1260bs.OooOOo0(randomAccessFile2);
                throw th;
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.Oooo000
        public String OooO0OO() {
            return this.OooOO0O;
        }

        public final void OooO0Oo(BufferedReader bufferedReader, Map<String, String> map, Map<String, List<String>> map2, Map<String, String> map3) throws o0OoOo0 {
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
                                OooO0o(nextToken.substring(indexOf + 1), map2);
                                str = AbstractC1260bs.OooOO0o(nextToken.substring(0, indexOf));
                            } else {
                                str = AbstractC1260bs.OooOO0o(nextToken);
                            }
                            if (stringTokenizer.hasMoreTokens()) {
                                this.OooOOO0 = stringTokenizer.nextToken();
                            } else {
                                this.OooOOO0 = "HTTP/1.1";
                                AbstractC1260bs.OooOO0O.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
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
                        throw new o0OoOo0(o000oOoO.OooO0o.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                    }
                    throw new o0OoOo0(o000oOoO.OooO0o.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
                }
            } catch (IOException e) {
                o000oOoO.OooO0o oooO0o = o000oOoO.OooO0o.INTERNAL_ERROR;
                throw new o0OoOo0(oooO0o, "SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
            }
        }

        public final void OooO0o(String str, Map<String, List<String>> map) {
            String str2;
            String str3;
            if (str == null) {
                this.OooOO0O = "";
                return;
            }
            this.OooOO0O = str;
            StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
            while (stringTokenizer.hasMoreTokens()) {
                String nextToken = stringTokenizer.nextToken();
                int indexOf = nextToken.indexOf(61);
                if (indexOf >= 0) {
                    str3 = AbstractC1260bs.OooOO0o(nextToken.substring(0, indexOf)).trim();
                    str2 = AbstractC1260bs.OooOO0o(nextToken.substring(indexOf + 1));
                } else {
                    str3 = AbstractC1260bs.OooOO0o(nextToken).trim();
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

        public final void OooO0o0(OooO0o oooO0o, ByteBuffer byteBuffer, Map<String, List<String>> map, Map<String, String> map2) throws o0OoOo0 {
            String sb;
            try {
                int[] OooOO0 = OooOO0(byteBuffer, oooO0o.OooO00o().getBytes());
                int i = 2;
                if (OooOO0.length >= 2) {
                    int i2 = 1024;
                    byte[] bArr = new byte[1024];
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        int i6 = 1;
                        if (i4 < OooOO0.length - 1) {
                            byteBuffer.position(OooOO0[i4]);
                            int remaining = byteBuffer.remaining() < i2 ? byteBuffer.remaining() : 1024;
                            byteBuffer.get(bArr, i3, remaining);
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, i3, remaining), Charset.forName(oooO0o.OooO0o0())), remaining);
                            String readLine = bufferedReader.readLine();
                            if (readLine == null || !readLine.contains(oooO0o.OooO00o())) {
                                break;
                            }
                            String readLine2 = bufferedReader.readLine();
                            String str = null;
                            String str2 = null;
                            String str3 = null;
                            int i7 = 2;
                            while (readLine2 != null && readLine2.trim().length() > 0) {
                                Matcher matcher = AbstractC1260bs.OooO0oo.matcher(readLine2);
                                if (matcher.matches()) {
                                    Matcher matcher2 = AbstractC1260bs.OooOO0.matcher(matcher.group(i));
                                    while (matcher2.find()) {
                                        String group = matcher2.group(i6);
                                        if ("name".equalsIgnoreCase(group)) {
                                            sb = matcher2.group(2);
                                        } else {
                                            if (TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME.equalsIgnoreCase(group)) {
                                                String group2 = matcher2.group(2);
                                                if (!group2.isEmpty()) {
                                                    if (i5 > 0) {
                                                        StringBuilder sb2 = new StringBuilder();
                                                        sb2.append(str);
                                                        i5++;
                                                        sb2.append(String.valueOf(i5));
                                                        sb = sb2.toString();
                                                        str2 = group2;
                                                    } else {
                                                        i5++;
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
                                Matcher matcher3 = AbstractC1260bs.OooO.matcher(readLine2);
                                if (matcher3.matches()) {
                                    str3 = matcher3.group(2).trim();
                                }
                                readLine2 = bufferedReader.readLine();
                                i7++;
                                i = 2;
                                i6 = 1;
                            }
                            int i8 = 0;
                            while (true) {
                                i7--;
                                if (i7 <= 0) {
                                    break;
                                }
                                i8 = OooOOO0(bArr, i8);
                            }
                            if (i8 < remaining - 4) {
                                int i9 = OooOO0[i4] + i8;
                                i4++;
                                int i10 = OooOO0[i4] - 4;
                                byteBuffer.position(i9);
                                List<String> list = map.get(str);
                                if (list == null) {
                                    list = new ArrayList<>();
                                    map.put(str, list);
                                }
                                if (str3 == null) {
                                    byte[] bArr2 = new byte[i10 - i9];
                                    byteBuffer.get(bArr2);
                                    list.add(new String(bArr2, oooO0o.OooO0o0()));
                                } else {
                                    String OooOO0o = OooOO0o(byteBuffer, i9, i10 - i9, str2);
                                    if (!map2.containsKey(str)) {
                                        map2.put(str, OooOO0o);
                                    } else {
                                        int i11 = 2;
                                        while (true) {
                                            if (!map2.containsKey(str + i11)) {
                                                break;
                                            }
                                            i11++;
                                        }
                                        map2.put(str + i11, OooOO0o);
                                    }
                                    list.add(str2);
                                }
                                i2 = 1024;
                                i = 2;
                                i3 = 0;
                            } else {
                                throw new o0OoOo0(o000oOoO.OooO0o.INTERNAL_ERROR, "Multipart header size exceeds MAX_HEADER_SIZE.");
                            }
                        } else {
                            return;
                        }
                    }
                    throw new o0OoOo0(o000oOoO.OooO0o.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");
                }
                throw new o0OoOo0(o000oOoO.OooO0o.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");
            } catch (o0OoOo0 e) {
                throw e;
            } catch (Exception e2) {
                throw new o0OoOo0(o000oOoO.OooO0o.INTERNAL_ERROR, e2.toString());
            }
        }

        public void OooO0oO() throws IOException {
            byte[] bArr;
            boolean z;
            o000oOoO o000oooo = null;
            try {
                try {
                    try {
                        try {
                            try {
                                bArr = new byte[8192];
                                z = false;
                                this.OooO0Oo = 0;
                                this.OooO0o0 = 0;
                                this.OooO0OO.mark(8192);
                            } catch (o0OoOo0 e) {
                                AbstractC1260bs.OooOOOo(e.OooO00o(), "text/plain", e.getMessage()).OooOO0(this.OooO0O0);
                                AbstractC1260bs.OooOOo0(this.OooO0O0);
                            }
                        } catch (SSLException e2) {
                            o000oOoO.OooO0o oooO0o = o000oOoO.OooO0o.INTERNAL_ERROR;
                            AbstractC1260bs.OooOOOo(oooO0o, "text/plain", "SSL PROTOCOL FAILURE: " + e2.getMessage()).OooOO0(this.OooO0O0);
                            AbstractC1260bs.OooOOo0(this.OooO0O0);
                        }
                    } catch (SocketTimeoutException e3) {
                        throw e3;
                    }
                } catch (SocketException e4) {
                    throw e4;
                } catch (IOException e5) {
                    o000oOoO.OooO0o oooO0o2 = o000oOoO.OooO0o.INTERNAL_ERROR;
                    AbstractC1260bs.OooOOOo(oooO0o2, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e5.getMessage()).OooOO0(this.OooO0O0);
                    AbstractC1260bs.OooOOo0(this.OooO0O0);
                }
                try {
                    int read = this.OooO0OO.read(bArr, 0, 8192);
                    if (read != -1) {
                        while (read > 0) {
                            int i = this.OooO0o0 + read;
                            this.OooO0o0 = i;
                            int OooO0oo = OooO0oo(bArr, i);
                            this.OooO0Oo = OooO0oo;
                            if (OooO0oo > 0) {
                                break;
                            }
                            read = this.OooO0OO.read(bArr, this.OooO0o0, 8192 - this.OooO0o0);
                        }
                        if (this.OooO0Oo < this.OooO0o0) {
                            this.OooO0OO.reset();
                            this.OooO0OO.skip(this.OooO0Oo);
                        }
                        this.OooO0oo = new HashMap();
                        if (this.OooO == null) {
                            this.OooO = new HashMap();
                        } else {
                            this.OooO.clear();
                        }
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.OooO0o0)));
                        HashMap hashMap = new HashMap();
                        OooO0Oo(bufferedReader, hashMap, this.OooO0oo, this.OooO);
                        if (this.OooOO0o != null) {
                            this.OooO.put("remote-addr", this.OooOO0o);
                            this.OooO.put("http-client-ip", this.OooOO0o);
                        }
                        Oooo0 OooO00o = Oooo0.OooO00o(hashMap.get("method"));
                        this.OooO0oO = OooO00o;
                        if (OooO00o != null) {
                            this.OooO0o = hashMap.get("uri");
                            this.OooOO0 = new OooOO0(AbstractC1260bs.this, this.OooO);
                            String str = this.OooO.get("connection");
                            boolean z2 = "HTTP/1.1".equals(this.OooOOO0) && (str == null || !str.matches("(?i).*close.*"));
                            o000oooo = AbstractC1260bs.this.OooOOo(this);
                            if (o000oooo != null) {
                                String str2 = this.OooO.get("accept-encoding");
                                this.OooOO0.OooO00o(o000oooo);
                                o000oooo.OooOOoo(this.OooO0oO);
                                if (AbstractC1260bs.this.OooOo(o000oooo) && str2 != null && str2.contains("gzip")) {
                                    z = true;
                                }
                                o000oooo.OooOOo0(z);
                                o000oooo.OooOOo(z2);
                                o000oooo.OooOO0(this.OooO0O0);
                                if (!z2 || o000oooo.OooO0o0()) {
                                    throw new SocketException("NanoHttpd Shutdown");
                                }
                                return;
                            }
                            throw new o0OoOo0(o000oOoO.OooO0o.INTERNAL_ERROR, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                        }
                        o000oOoO.OooO0o oooO0o3 = o000oOoO.OooO0o.BAD_REQUEST;
                        throw new o0OoOo0(oooO0o3, "BAD REQUEST: Syntax error. HTTP verb " + hashMap.get("method") + " unhandled.");
                    }
                    AbstractC1260bs.OooOOo0(this.OooO0OO);
                    AbstractC1260bs.OooOOo0(this.OooO0O0);
                    throw new SocketException("NanoHttpd Shutdown");
                } catch (SSLException e6) {
                    throw e6;
                } catch (IOException unused) {
                    AbstractC1260bs.OooOOo0(this.OooO0OO);
                    AbstractC1260bs.OooOOo0(this.OooO0O0);
                    throw new SocketException("NanoHttpd Shutdown");
                }
            } finally {
                AbstractC1260bs.OooOOo0(null);
                this.OooO00o.clear();
            }
        }

        public final int OooO0oo(byte[] bArr, int i) {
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

        public final int[] OooOO0(ByteBuffer byteBuffer, byte[] bArr) {
            int[] iArr = new int[0];
            if (byteBuffer.remaining() < bArr.length) {
                return iArr;
            }
            int length = bArr.length + 4096;
            byte[] bArr2 = new byte[length];
            int remaining = byteBuffer.remaining() < length ? byteBuffer.remaining() : length;
            byteBuffer.get(bArr2, 0, remaining);
            int length2 = remaining - bArr.length;
            int i = 0;
            do {
                for (int i2 = 0; i2 < length2; i2++) {
                    for (int i3 = 0; i3 < bArr.length && bArr2[i2 + i3] == bArr[i3]; i3++) {
                        if (i3 == bArr.length - 1) {
                            int[] iArr2 = new int[iArr.length + 1];
                            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                            iArr2[iArr.length] = i + i2;
                            iArr = iArr2;
                        }
                    }
                }
                i += length2;
                System.arraycopy(bArr2, length - bArr.length, bArr2, 0, bArr.length);
                length2 = length - bArr.length;
                if (byteBuffer.remaining() < length2) {
                    length2 = byteBuffer.remaining();
                }
                byteBuffer.get(bArr2, bArr.length, length2);
            } while (length2 > 0);
            return iArr;
        }

        public final RandomAccessFile OooOO0O() {
            try {
                return new RandomAccessFile(this.OooO00o.OooO00o(null).getName(), "rw");
            } catch (Exception e) {
                throw new Error(e);
            }
        }

        public final String OooOO0o(ByteBuffer byteBuffer, int i, int i2, String str) {
            Throwable th;
            Exception e;
            o00Ooo OooO00o;
            ByteBuffer duplicate;
            FileOutputStream fileOutputStream;
            if (i2 <= 0) {
                return "";
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    OooO00o = this.OooO00o.OooO00o(str);
                    duplicate = byteBuffer.duplicate();
                    fileOutputStream = new FileOutputStream(OooO00o.getName());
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
                String name = OooO00o.getName();
                AbstractC1260bs.OooOOo0(fileOutputStream);
                return name;
            } catch (Exception e3) {
                e = e3;
                fileOutputStream2 = fileOutputStream;
                throw new Error(e);
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                AbstractC1260bs.OooOOo0(fileOutputStream2);
                throw th;
            }
        }

        public final int OooOOO0(byte[] bArr, int i) {
            while (bArr[i] != 10) {
                i++;
            }
            return i + 1;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.Oooo000
        public final Map<String, String> getHeaders() {
            return this.OooO;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.Oooo000
        public final Oooo0 getMethod() {
            return this.OooO0oO;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.Oooo000
        public final String getUri() {
            return this.OooO0o;
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$OooOo00 */
    /* loaded from: classes5.dex */
    public class OooOo00 implements o00oO0o {
        public OooOo00(AbstractC1260bs bsVar) {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1260bs.o00oO0o
        public oo000o create() {
            return new OooOOOO();
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$Oooo0 */
    /* loaded from: classes5.dex */
    public enum Oooo0 {
        GET,
        PUT,
        POST,
        DELETE,
        HEAD,
        OPTIONS,
        TRACE,
        CONNECT,
        PATCH,
        PROPFIND,
        PROPPATCH,
        MKCOL,
        MOVE,
        COPY,
        LOCK,
        UNLOCK;

        public static Oooo0 OooO00o(String str) {
            if (str == null) {
                return null;
            }
            try {
                return valueOf(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$Oooo000 */
    /* loaded from: classes5.dex */
    public interface Oooo000 {
        @Deprecated
        Map<String, String> OooO00o();

        void OooO0O0(Map<String, String> map) throws IOException, o0OoOo0;

        String OooO0OO();

        Map<String, String> getHeaders();

        Oooo0 getMethod();

        String getUri();
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$o000oOoO */
    /* loaded from: classes5.dex */
    public static class o000oOoO implements Closeable {
        public OooO0OO OooO0Oo;
        public InputStream OooO0o;
        public String OooO0o0;
        public long OooO0oO;
        public Oooo0 OooOO0;
        public boolean OooOO0O;
        public boolean OooOO0o;
        public boolean OooOOO0;
        public final Map<String, String> OooO0oo = new OooO00o();
        public final Map<String, String> OooO = new HashMap();

        /* renamed from: com.google.android.exoplayer2.util.bs$o000oOoO$OooO00o */
        /* loaded from: classes5.dex */
        public class OooO00o extends HashMap<String, String> {
            public OooO00o() {
            }

            /* renamed from: OooO0o */
            public String put(String str, String str2) {
                o000oOoO.this.OooO.put(str == null ? str : str.toLowerCase(), str2);
                return (String) super.put(str, str2);
            }
        }

        /* renamed from: com.google.android.exoplayer2.util.bs$o000oOoO$OooO0O0 */
        /* loaded from: classes5.dex */
        public static class OooO0O0 extends FilterOutputStream {
            public OooO0O0(OutputStream outputStream) {
                super(outputStream);
            }

            public void OooO00o() throws IOException {
                ((FilterOutputStream) this).out.write("0\r\n\r\n".getBytes());
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) throws IOException {
                write(new byte[]{(byte) i}, 0, 1);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr) throws IOException {
                write(bArr, 0, bArr.length);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) throws IOException {
                if (i2 != 0) {
                    ((FilterOutputStream) this).out.write(String.format("%x\r\n", Integer.valueOf(i2)).getBytes());
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                    ((FilterOutputStream) this).out.write("\r\n".getBytes());
                }
            }
        }

        /* renamed from: com.google.android.exoplayer2.util.bs$o000oOoO$OooO0OO */
        /* loaded from: classes5.dex */
        public interface OooO0OO {
            String getDescription();
        }

        /* renamed from: com.google.android.exoplayer2.util.bs$o000oOoO$OooO0o */
        /* loaded from: classes5.dex */
        public enum OooO0o implements OooO0OO {
            SWITCH_PROTOCOL(101, "Switching Protocols"),
            OK(200, "OK"),
            CREATED(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, "Created"),
            ACCEPTED(TbsListener.ErrorCode.APK_PATH_ERROR, "Accepted"),
            NO_CONTENT(TbsListener.ErrorCode.APK_INVALID, "No Content"),
            PARTIAL_CONTENT(TbsListener.ErrorCode.UNZIP_IO_ERROR, "Partial Content"),
            MULTI_STATUS(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, "Multi-Status"),
            REDIRECT(301, "Moved Permanently"),
            FOUND(TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY, "Found"),
            REDIRECT_SEE_OTHER(TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER, "See Other"),
            NOT_MODIFIED(TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE, "Not Modified"),
            TEMPORARY_REDIRECT(307, "Temporary Redirect"),
            BAD_REQUEST(400, "Bad Request"),
            UNAUTHORIZED(TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_INNER, "Unauthorized"),
            FORBIDDEN(TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR, "Forbidden"),
            NOT_FOUND(TbsListener.ErrorCode.INFO_DISABLE_X5, "Not Found"),
            METHOD_NOT_ALLOWED(TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS, "Method Not Allowed"),
            NOT_ACCEPTABLE(TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, "Not Acceptable"),
            REQUEST_TIMEOUT(TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, "Request Timeout"),
            CONFLICT(TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE, "Conflict"),
            GONE(TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE, "Gone"),
            LENGTH_REQUIRED(TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_FINAL_REASON, "Length Required"),
            PRECONDITION_FAILED(TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX, "Precondition Failed"),
            PAYLOAD_TOO_LARGE(TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX, "Payload Too Large"),
            UNSUPPORTED_MEDIA_TYPE(TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT, "Unsupported Media Type"),
            RANGE_NOT_SATISFIABLE(TbsListener.ErrorCode.INFO_USE_BACKUP_FILE_INSTALL_BY_SERVER, "Requested Range Not Satisfiable"),
            EXPECTATION_FAILED(TbsListener.ErrorCode.INFO_TEMP_CORE_EXIST_CONF_ERROR, "Expectation Failed"),
            TOO_MANY_REQUESTS(429, "Too Many Requests"),
            INTERNAL_ERROR(500, "Internal Server Error"),
            NOT_IMPLEMENTED(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_COUNTS, "Not Implemented"),
            SERVICE_UNAVAILABLE(TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_SUCCESS, "Service Unavailable"),
            UNSUPPORTED_HTTP_VERSION(TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS, "HTTP Version Not Supported");
            
            public final int OooO0Oo;
            public final String OooO0o0;

            OooO0o(int i, String str) {
                this.OooO0Oo = i;
                this.OooO0o0 = str;
            }

            @Override // com.google.android.exoplayer2.util.AbstractC1260bs.o000oOoO.OooO0OO
            public String getDescription() {
                return "" + this.OooO0Oo + " " + this.OooO0o0;
            }
        }

        public o000oOoO(OooO0OO oooO0OO, String str, InputStream inputStream, long j) {
            this.OooO0Oo = oooO0OO;
            this.OooO0o0 = str;
            boolean z = false;
            if (inputStream == null) {
                this.OooO0o = new ByteArrayInputStream(new byte[0]);
                this.OooO0oO = 0L;
            } else {
                this.OooO0o = inputStream;
                this.OooO0oO = j;
            }
            this.OooOO0O = this.OooO0oO < 0 ? true : z;
            this.OooOOO0 = true;
        }

        public void OooO0O0(String str, String str2) {
            this.OooO0oo.put(str, str2);
        }

        public String OooO0OO(String str) {
            return this.OooO.get(str.toLowerCase());
        }

        public String OooO0Oo() {
            return this.OooO0o0;
        }

        public boolean OooO0o0() {
            return "close".equals(OooO0OO("connection"));
        }

        public void OooO0oo(PrintWriter printWriter, String str, String str2) {
            printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
        }

        public void OooOO0(OutputStream outputStream) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            try {
                if (this.OooO0Oo != null) {
                    PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, new OooO0o(this.OooO0o0).OooO0o0())), false);
                    printWriter.append("HTTP/1.1 ").append((CharSequence) this.OooO0Oo.getDescription()).append(" \r\n");
                    if (this.OooO0o0 != null) {
                        OooO0oo(printWriter, "Content-Type", this.OooO0o0);
                    }
                    if (OooO0OO("date") == null) {
                        OooO0oo(printWriter, "Date", simpleDateFormat.format(new Date()));
                    }
                    for (Map.Entry<String, String> entry : this.OooO0oo.entrySet()) {
                        OooO0oo(printWriter, entry.getKey(), entry.getValue());
                    }
                    if (OooO0OO("connection") == null) {
                        OooO0oo(printWriter, "Connection", this.OooOOO0 ? "keep-alive" : "close");
                    }
                    if (OooO0OO("content-length") != null) {
                        this.OooOO0o = false;
                    }
                    if (this.OooOO0o) {
                        OooO0oo(printWriter, "Content-Encoding", "gzip");
                        OooOOOo(true);
                    }
                    long j = this.OooO0o != null ? this.OooO0oO : 0L;
                    if (this.OooOO0 != Oooo0.HEAD && this.OooOO0O) {
                        OooO0oo(printWriter, "Transfer-Encoding", "chunked");
                    } else if (!this.OooOO0o) {
                        j = OooOOOO(printWriter, j);
                    }
                    printWriter.append("\r\n");
                    printWriter.flush();
                    OooOOO(outputStream, j);
                    outputStream.flush();
                    AbstractC1260bs.OooOOo0(this.OooO0o);
                    return;
                }
                throw new Error("sendResponse(): Status can't be null.");
            } catch (IOException e) {
                AbstractC1260bs.OooOO0O.log(Level.SEVERE, "Could not send response to the client", (Throwable) e);
            }
        }

        public final void OooOO0o(OutputStream outputStream, long j) throws IOException {
            long j2;
            byte[] bArr = new byte[(int) IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT];
            boolean z = j == -1;
            while (true) {
                if (j > 0 || z) {
                    if (z) {
                        j2 = 16384;
                    } else {
                        j2 = Math.min(j, (long) IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT);
                    }
                    int read = this.OooO0o.read(bArr, 0, (int) j2);
                    if (read > 0) {
                        outputStream.write(bArr, 0, read);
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

        public final void OooOOO(OutputStream outputStream, long j) throws IOException {
            if (this.OooOO0 == Oooo0.HEAD || !this.OooOO0O) {
                OooOOO0(outputStream, j);
                return;
            }
            OooO0O0 oooO0O0 = new OooO0O0(outputStream);
            OooOOO0(oooO0O0, -1L);
            oooO0O0.OooO00o();
        }

        public final void OooOOO0(OutputStream outputStream, long j) throws IOException {
            if (this.OooOO0o) {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                OooOO0o(gZIPOutputStream, -1L);
                gZIPOutputStream.finish();
                return;
            }
            OooOO0o(outputStream, j);
        }

        public long OooOOOO(PrintWriter printWriter, long j) {
            String OooO0OO2 = OooO0OO("content-length");
            if (OooO0OO2 != null) {
                try {
                    j = Long.parseLong(OooO0OO2);
                } catch (NumberFormatException unused) {
                    Logger logger = AbstractC1260bs.OooOO0O;
                    logger.severe("content-length was no number " + OooO0OO2);
                }
            }
            printWriter.print("Content-Length: " + j + "\r\n");
            return j;
        }

        public void OooOOOo(boolean z) {
            this.OooOO0O = z;
        }

        public void OooOOo(boolean z) {
            this.OooOOO0 = z;
        }

        public void OooOOo0(boolean z) {
            this.OooOO0o = z;
        }

        public void OooOOoo(Oooo0 oooo0) {
            this.OooOO0 = oooo0;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            InputStream inputStream = this.OooO0o;
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$o00O0O */
    /* loaded from: classes5.dex */
    public class o00O0O implements Runnable {
        public final int OooO0Oo;
        public boolean OooO0o = false;
        public IOException OooO0o0;

        public o00O0O(int i) {
            this.OooO0Oo = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC1260bs.this.OooO0OO.bind(AbstractC1260bs.this.OooO00o != null ? new InetSocketAddress(AbstractC1260bs.this.OooO00o, AbstractC1260bs.this.OooO0O0) : new InetSocketAddress(AbstractC1260bs.this.OooO0O0));
                this.OooO0o = true;
                do {
                    try {
                        Socket accept = AbstractC1260bs.this.OooO0OO.accept();
                        if (this.OooO0Oo > 0) {
                            accept.setSoTimeout(this.OooO0Oo);
                        }
                        AbstractC1260bs.this.OooO0o.OooO0O0(AbstractC1260bs.this.OooOO0(accept, accept.getInputStream()));
                    } catch (IOException e) {
                        AbstractC1260bs.OooOO0O.log(Level.FINE, "Communication with the client broken", (Throwable) e);
                    }
                } while (!AbstractC1260bs.this.OooO0OO.isClosed());
            } catch (IOException e2) {
                this.OooO0o0 = e2;
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$o00Oo0 */
    /* loaded from: classes5.dex */
    public interface o00Oo0 {
        ServerSocket create() throws IOException;
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$o00Ooo */
    /* loaded from: classes5.dex */
    public interface o00Ooo {
        void delete() throws Exception;

        String getName();
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$o00oO0o */
    /* loaded from: classes5.dex */
    public interface o00oO0o {
        oo000o create();
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$oo000o */
    /* loaded from: classes5.dex */
    public interface oo000o {
        o00Ooo OooO00o(String str) throws Exception;

        void clear();
    }

    public AbstractC1260bs(int i) {
        this(null, i);
    }

    public static String OooOO0o(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e) {
            OooOO0O.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e);
            return null;
        }
    }

    public static o000oOoO OooOOO(o000oOoO.OooO0OO oooO0OO, String str, InputStream inputStream) {
        return new o000oOoO(oooO0OO, str, inputStream, -1L);
    }

    public static o000oOoO OooOOOO(o000oOoO.OooO0OO oooO0OO, String str, InputStream inputStream, long j) {
        return new o000oOoO(oooO0OO, str, inputStream, j);
    }

    public static o000oOoO OooOOOo(o000oOoO.OooO0OO oooO0OO, String str, String str2) {
        byte[] bArr;
        OooO0o oooO0o = new OooO0o(str);
        if (str2 == null) {
            return OooOOOO(oooO0OO, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        try {
            if (!Charset.forName(oooO0o.OooO0o0()).newEncoder().canEncode(str2)) {
                oooO0o = oooO0o.OooO0oO();
            }
            bArr = str2.getBytes(oooO0o.OooO0o0());
        } catch (UnsupportedEncodingException e) {
            OooOO0O.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e);
            bArr = new byte[0];
        }
        return OooOOOO(oooO0OO, oooO0o.OooO0OO(), new ByteArrayInputStream(bArr), bArr.length);
    }

    public static final void OooOOo0(Object obj) {
        if (obj != null) {
            try {
                if (obj instanceof Closeable) {
                    ((Closeable) obj).close();
                } else if (obj instanceof Socket) {
                    ((Socket) obj).close();
                } else if (obj instanceof ServerSocket) {
                    ((ServerSocket) obj).close();
                } else {
                    throw new IllegalArgumentException("Unknown object to close");
                }
            } catch (IOException e) {
                OooOO0O.log(Level.SEVERE, "Could not close", (Throwable) e);
            }
        }
    }

    public OooO0OO OooOO0(Socket socket, InputStream inputStream) {
        return new OooO0OO(inputStream, socket);
    }

    public o00O0O OooOO0O(int i) {
        return new o00O0O(i);
    }

    public o00Oo0 OooOOO0() {
        return this.OooO0Oo;
    }

    public o000oOoO OooOOo(Oooo000 oooo000) {
        HashMap hashMap = new HashMap();
        Oooo0 method = oooo000.getMethod();
        if (Oooo0.PUT.equals(method) || Oooo0.POST.equals(method)) {
            try {
                oooo000.OooO0O0(hashMap);
            } catch (o0OoOo0 e) {
                return OooOOOo(e.OooO00o(), "text/plain", e.getMessage());
            } catch (IOException e2) {
                o000oOoO.OooO0o oooO0o = o000oOoO.OooO0o.INTERNAL_ERROR;
                return OooOOOo(oooO0o, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e2.getMessage());
            }
        }
        Map<String, String> OooO00o2 = oooo000.OooO00o();
        OooO00o2.put("NanoHttpd.QUERY_STRING", oooo000.OooO0OO());
        return OooOOoo(oooo000.getUri(), method, oooo000.getHeaders(), OooO00o2, hashMap);
    }

    @Deprecated
    public o000oOoO OooOOoo(String str, Oooo0 oooo0, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        return OooOOOo(o000oOoO.OooO0o.NOT_FOUND, "text/plain", "Not Found");
    }

    public boolean OooOo(o000oOoO o000oooo) {
        return o000oooo.OooO0Oo() != null && (o000oooo.OooO0Oo().toLowerCase().contains("text/") || o000oooo.OooO0Oo().toLowerCase().contains("/json"));
    }

    public void OooOo0(o00oO0o o00oo0o) {
        this.OooO0oO = o00oo0o;
    }

    public void OooOo00(OooO0O0 oooO0O0) {
        this.OooO0o = oooO0O0;
    }

    public void OooOo0O(int i, boolean z) throws IOException {
        this.OooO0OO = OooOOO0().create();
        this.OooO0OO.setReuseAddress(true);
        o00O0O OooOO0O2 = OooOO0O(i);
        Thread thread = new Thread(OooOO0O2);
        this.OooO0o0 = thread;
        thread.setDaemon(z);
        this.OooO0o0.setName("NanoHttpd Main Listener");
        this.OooO0o0.start();
        while (!OooOO0O2.OooO0o && OooOO0O2.OooO0o0 == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        if (OooOO0O2.OooO0o0 != null) {
            throw OooOO0O2.OooO0o0;
        }
    }

    public void OooOo0o() {
        try {
            OooOOo0(this.OooO0OO);
            this.OooO0o.OooO00o();
            if (this.OooO0o0 != null) {
                this.OooO0o0.join();
            }
        } catch (Exception e) {
            OooOO0O.log(Level.SEVERE, "Could not stop all connections", (Throwable) e);
        }
    }

    /* renamed from: com.google.android.exoplayer2.util.bs$o0OoOo0 */
    /* loaded from: classes5.dex */
    public static final class o0OoOo0 extends Exception {
        public final o000oOoO.OooO0o OooO0Oo;

        public o0OoOo0(o000oOoO.OooO0o oooO0o, String str) {
            super(str);
            this.OooO0Oo = oooO0o;
        }

        public o000oOoO.OooO0o OooO00o() {
            return this.OooO0Oo;
        }

        public o0OoOo0(o000oOoO.OooO0o oooO0o, String str, Exception exc) {
            super(str, exc);
            this.OooO0Oo = oooO0o;
        }
    }

    public AbstractC1260bs(String str, int i) {
        this.OooO0Oo = new OooOOO0();
        this.OooO00o = str;
        this.OooO0O0 = i;
        OooOo0(new OooOo00());
        OooOo00(new OooOO0O());
    }
}

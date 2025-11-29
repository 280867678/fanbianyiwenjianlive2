package d.c.b.a.e;

import a.b.a.w0;
import android.os.SystemClock;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.g.b;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DiskBasedCache.java */
/* loaded from: classes.dex */
public class i implements d.c.b.a.g.b {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, a> f7416a;

    /* renamed from: b  reason: collision with root package name */
    private long f7417b;

    /* renamed from: c  reason: collision with root package name */
    private final File f7418c;

    /* renamed from: d  reason: collision with root package name */
    private final int f7419d;

    public i(File file, int i2) {
        this.f7416a = new LinkedHashMap(16, 0.75f, true);
        this.f7417b = 0L;
        this.f7418c = file;
        this.f7419d = i2;
    }

    private String d(String str) {
        int length = str.length() / 2;
        String valueOf = String.valueOf(str.substring(0, length).hashCode());
        return valueOf + String.valueOf(str.substring(length).hashCode());
    }

    private void e(String str) {
        a remove = this.f7416a.remove(str);
        if (remove != null) {
            this.f7417b -= remove.f7420a;
        }
    }

    @Override // d.c.b.a.g.b
    public synchronized b.a a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        a aVar = this.f7416a.get(str);
        if (aVar == null) {
            return null;
        }
        File c2 = c(str);
        b bVar = new b(new BufferedInputStream(a(c2)), c2.length());
        try {
            a a2 = a.a(bVar);
            if (!TextUtils.equals(str, a2.f7421b)) {
                r.b("%s: key=%s, found=%s", c2.getAbsolutePath(), str, a2.f7421b);
                e(str);
                return null;
            }
            return aVar.a(a(bVar, bVar.z()));
        } finally {
            bVar.close();
        }
    }

    public synchronized void b(String str) {
        boolean delete = c(str).delete();
        e(str);
        if (!delete) {
            r.b("Could not delete cache entry for key=%s, filename=%s", str, d(str));
        }
    }

    public File c(String str) {
        return new File(this.f7418c, d(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskBasedCache.java */
    @w0
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        long f7420a;

        /* renamed from: b  reason: collision with root package name */
        final String f7421b;

        /* renamed from: c  reason: collision with root package name */
        final String f7422c;

        /* renamed from: d  reason: collision with root package name */
        final long f7423d;

        /* renamed from: e  reason: collision with root package name */
        final long f7424e;

        /* renamed from: f  reason: collision with root package name */
        final long f7425f;

        /* renamed from: g  reason: collision with root package name */
        final long f7426g;

        /* renamed from: h  reason: collision with root package name */
        final List<d.c.b.a.e.a> f7427h;

        private a(String str, String str2, long j2, long j3, long j4, long j5, List<d.c.b.a.e.a> list) {
            this.f7421b = str;
            this.f7422c = "".equals(str2) ? null : str2;
            this.f7423d = j2;
            this.f7424e = j3;
            this.f7425f = j4;
            this.f7426g = j5;
            this.f7427h = list;
        }

        private static List<d.c.b.a.e.a> a(b.a aVar) {
            List<d.c.b.a.e.a> list = aVar.f7488i;
            return list != null ? list : d.c.b.a.d.b.b(aVar.f7487h);
        }

        static a a(b bVar) throws Throwable {
            if (i.a((InputStream) bVar) == 538247942) {
                return new a(i.a(bVar), i.a(bVar), i.b((InputStream) bVar), i.b((InputStream) bVar), i.b((InputStream) bVar), i.b((InputStream) bVar), i.b(bVar));
            }
            throw new IOException();
        }

        a(String str, b.a aVar) {
            this(str, aVar.f7482c, aVar.f7483d, aVar.f7484e, aVar.f7485f, aVar.f7486g, a(aVar));
        }

        b.a a(byte[] bArr) {
            b.a aVar = new b.a();
            aVar.f7481b = bArr;
            aVar.f7482c = this.f7422c;
            aVar.f7483d = this.f7423d;
            aVar.f7484e = this.f7424e;
            aVar.f7485f = this.f7425f;
            aVar.f7486g = this.f7426g;
            aVar.f7487h = d.c.b.a.d.b.a(this.f7427h);
            aVar.f7488i = Collections.unmodifiableList(this.f7427h);
            return aVar;
        }

        boolean a(OutputStream outputStream) {
            try {
                i.a(outputStream, 538247942);
                i.a(outputStream, this.f7421b);
                i.a(outputStream, this.f7422c == null ? "" : this.f7422c);
                i.a(outputStream, this.f7423d);
                i.a(outputStream, this.f7424e);
                i.a(outputStream, this.f7425f);
                i.a(outputStream, this.f7426g);
                i.a(this.f7427h, outputStream);
                outputStream.flush();
                return true;
            } catch (Throwable th) {
                r.b("%s", th.toString());
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiskBasedCache.java */
    @w0
    /* loaded from: classes.dex */
    public static class b extends FilterInputStream {

        /* renamed from: a  reason: collision with root package name */
        private final long f7428a;

        /* renamed from: b  reason: collision with root package name */
        private long f7429b;

        b(InputStream inputStream, long j2) {
            super(inputStream);
            this.f7428a = j2;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int read = super.read();
            if (read != -1) {
                this.f7429b++;
            }
            return read;
        }

        long z() {
            return this.f7428a - this.f7429b;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i2, int i3) throws IOException {
            int read = super.read(bArr, i2, i3);
            if (read != -1) {
                this.f7429b += read;
            }
            return read;
        }
    }

    private static int c(InputStream inputStream) throws Throwable {
        int read = inputStream.read();
        if (read != -1) {
            return read;
        }
        throw new EOFException();
    }

    public i(File file) {
        this(file, 5242880);
    }

    private void b() {
        if (this.f7417b >= this.f7419d) {
            if (r.f7469a) {
                r.a("Pruning old cache entries.", new Object[0]);
            }
            long j2 = this.f7417b;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Iterator<Map.Entry<String, a>> it = this.f7416a.entrySet().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                a value = it.next().getValue();
                if (c(value.f7421b).delete()) {
                    this.f7417b -= value.f7420a;
                } else {
                    String str = value.f7421b;
                    r.b("Could not delete cache entry for key=%s, filename=%s", str, d(str));
                }
                it.remove();
                i2++;
                if (((float) this.f7417b) < this.f7419d * 0.9f) {
                    break;
                }
            }
            if (r.f7469a) {
                r.a("pruned %d files, %d bytes, %d ms", Integer.valueOf(i2), Long.valueOf(this.f7417b - j2), Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
            }
        }
    }

    @Override // d.c.b.a.g.b
    public synchronized void a() {
        if (!this.f7418c.exists()) {
            if (!this.f7418c.mkdirs()) {
                r.c("Unable to create cache dir %s", this.f7418c.getAbsolutePath());
            }
            return;
        }
        File[] listFiles = this.f7418c.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                long length = file.length();
                b bVar = new b(new BufferedInputStream(a(file)), length);
                try {
                    a a2 = a.a(bVar);
                    a2.f7420a = length;
                    a(a2.f7421b, a2);
                } catch (Throwable unused) {
                }
                bVar.close();
            }
        }
    }

    @w0
    OutputStream b(File file) throws Throwable {
        return new FileOutputStream(file);
    }

    static long b(InputStream inputStream) throws Throwable {
        return ((c(inputStream) & 255) << 0) | 0 | ((c(inputStream) & 255) << 8) | ((c(inputStream) & 255) << 16) | ((c(inputStream) & 255) << 24) | ((c(inputStream) & 255) << 32) | ((c(inputStream) & 255) << 40) | ((c(inputStream) & 255) << 48) | ((255 & c(inputStream)) << 56);
    }

    static List<d.c.b.a.e.a> b(b bVar) throws Throwable {
        int a2 = a((InputStream) bVar);
        if (a2 >= 0) {
            List<d.c.b.a.e.a> emptyList = a2 == 0 ? Collections.emptyList() : new ArrayList<>();
            for (int i2 = 0; i2 < a2; i2++) {
                emptyList.add(new d.c.b.a.e.a(a(bVar).intern(), a(bVar).intern()));
            }
            return emptyList;
        }
        throw new IOException("readHeaderList size=" + a2);
    }

    @Override // d.c.b.a.g.b
    public synchronized void a(String str, b.a aVar) {
        if (this.f7417b + aVar.f7481b.length <= this.f7419d || aVar.f7481b.length <= this.f7419d * 0.9f) {
            File c2 = c(str);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(b(c2));
            a aVar2 = new a(str, aVar);
            if (aVar2.a(bufferedOutputStream)) {
                bufferedOutputStream.write(aVar.f7481b);
                bufferedOutputStream.close();
                aVar2.f7420a = c2.length();
                a(str, aVar2);
                b();
                return;
            }
            bufferedOutputStream.close();
            r.b("Failed to write header for %s", c2.getAbsolutePath());
            throw new IOException();
        }
    }

    private void a(String str, a aVar) {
        if (!this.f7416a.containsKey(str)) {
            this.f7417b += aVar.f7420a;
        } else {
            this.f7417b += aVar.f7420a - this.f7416a.get(str).f7420a;
        }
        this.f7416a.put(str, aVar);
    }

    @w0
    static byte[] a(b bVar, long j2) throws Throwable {
        long z = bVar.z();
        if (j2 >= 0 && j2 <= z) {
            int i2 = (int) j2;
            if (i2 == j2) {
                byte[] bArr = new byte[i2];
                new DataInputStream(bVar).readFully(bArr);
                return bArr;
            }
        }
        throw new IOException("streamToBytes length=" + j2 + ", maxLength=" + z);
    }

    @w0
    InputStream a(File file) throws Throwable {
        return new FileInputStream(file);
    }

    static void a(OutputStream outputStream, int i2) throws Throwable {
        outputStream.write((i2 >> 0) & ISdkLite.REGION_UNSET);
        outputStream.write((i2 >> 8) & ISdkLite.REGION_UNSET);
        outputStream.write((i2 >> 16) & ISdkLite.REGION_UNSET);
        outputStream.write((i2 >> 24) & ISdkLite.REGION_UNSET);
    }

    static int a(InputStream inputStream) throws Throwable {
        return (c(inputStream) << 24) | (c(inputStream) << 0) | 0 | (c(inputStream) << 8) | (c(inputStream) << 16);
    }

    static void a(OutputStream outputStream, long j2) throws Throwable {
        outputStream.write((byte) (j2 >>> 0));
        outputStream.write((byte) (j2 >>> 8));
        outputStream.write((byte) (j2 >>> 16));
        outputStream.write((byte) (j2 >>> 24));
        outputStream.write((byte) (j2 >>> 32));
        outputStream.write((byte) (j2 >>> 40));
        outputStream.write((byte) (j2 >>> 48));
        outputStream.write((byte) (j2 >>> 56));
    }

    static void a(OutputStream outputStream, String str) throws Throwable {
        byte[] bytes = str.getBytes("UTF-8");
        a(outputStream, bytes.length);
        outputStream.write(bytes, 0, bytes.length);
    }

    static String a(b bVar) throws Throwable {
        return new String(a(bVar, b((InputStream) bVar)), "UTF-8");
    }

    static void a(List<d.c.b.a.e.a> list, OutputStream outputStream) throws Throwable {
        if (list != null) {
            a(outputStream, list.size());
            for (d.c.b.a.e.a aVar : list) {
                a(outputStream, aVar.a());
                a(outputStream, aVar.b());
            }
            return;
        }
        a(outputStream, 0);
    }
}

package e.b.a.b;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: CacheDiskUtils.java */
/* loaded from: classes.dex */
public final class c implements e.b.a.a.a {

    /* renamed from: f  reason: collision with root package name */
    public static final Map<String, c> f7866f = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final String f7867a;

    /* renamed from: b  reason: collision with root package name */
    public final File f7868b;

    /* renamed from: c  reason: collision with root package name */
    public final long f7869c;

    /* renamed from: d  reason: collision with root package name */
    public final int f7870d;

    /* renamed from: e  reason: collision with root package name */
    public C0072c f7871e;

    /* compiled from: CacheDiskUtils.java */
    /* loaded from: classes.dex */
    public static final class b {
        public static byte[] c(byte[] bArr) {
            return e(bArr) ? a(bArr, 14, bArr.length) : bArr;
        }

        public static long d(byte[] bArr) {
            if (e(bArr)) {
                try {
                    return Long.parseLong(new String(a(bArr, 2, 12))) * 1000;
                } catch (NumberFormatException unused) {
                }
            }
            return -1L;
        }

        public static boolean e(byte[] bArr) {
            return bArr != null && bArr.length >= 14 && bArr[0] == 95 && bArr[1] == 36 && bArr[12] == 36 && bArr[13] == 95;
        }

        public static boolean f(byte[] bArr) {
            long d2 = d(bArr);
            return d2 != -1 && System.currentTimeMillis() > d2;
        }

        public static byte[] b(int i2, byte[] bArr) {
            byte[] bytes = a(i2).getBytes();
            byte[] bArr2 = new byte[bytes.length + bArr.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            return bArr2;
        }

        public static String a(int i2) {
            return String.format(Locale.getDefault(), "_$%010d$_", Long.valueOf((System.currentTimeMillis() / 1000) + i2));
        }

        public static byte[] a(byte[] bArr, int i2, int i3) {
            int i4 = i3 - i2;
            if (i4 >= 0) {
                byte[] bArr2 = new byte[i4];
                System.arraycopy(bArr, i2, bArr2, 0, Math.min(bArr.length - i2, i4));
                return bArr2;
            }
            throw new IllegalArgumentException(i2 + " > " + i3);
        }
    }

    /* compiled from: CacheDiskUtils.java */
    /* renamed from: e.b.a.b.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0072c {

        /* renamed from: a  reason: collision with root package name */
        public final AtomicLong f7872a;

        /* renamed from: b  reason: collision with root package name */
        public final AtomicInteger f7873b;

        /* renamed from: c  reason: collision with root package name */
        public final long f7874c;

        /* renamed from: d  reason: collision with root package name */
        public final int f7875d;

        /* renamed from: e  reason: collision with root package name */
        public final Map<File, Long> f7876e;

        /* renamed from: f  reason: collision with root package name */
        public final File f7877f;

        /* renamed from: g  reason: collision with root package name */
        public final Thread f7878g;

        /* compiled from: CacheDiskUtils.java */
        /* renamed from: e.b.a.b.c$c$a */
        /* loaded from: classes.dex */
        public class a implements Runnable {

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ File f7879b;

            /* compiled from: CacheDiskUtils.java */
            /* renamed from: e.b.a.b.c$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class C0073a implements FilenameFilter {
                public C0073a(a aVar) {
                }

                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return str.startsWith("cdu_");
                }
            }

            public a(File file) {
                this.f7879b = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                File[] listFiles = this.f7879b.listFiles(new C0073a(this));
                if (listFiles != null) {
                    int i2 = 0;
                    int i3 = 0;
                    for (File file : listFiles) {
                        i2 = (int) (i2 + file.length());
                        i3++;
                        C0072c.this.f7876e.put(file, Long.valueOf(file.lastModified()));
                    }
                    C0072c.this.f7872a.getAndAdd(i2);
                    C0072c.this.f7873b.getAndAdd(i3);
                }
            }
        }

        /* compiled from: CacheDiskUtils.java */
        /* renamed from: e.b.a.b.c$c$b */
        /* loaded from: classes.dex */
        public class b implements FilenameFilter {
            public b(C0072c cVar) {
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.startsWith("cdu_");
            }
        }

        public C0072c(File file, long j, int i2) {
            this.f7876e = Collections.synchronizedMap(new HashMap());
            this.f7877f = file;
            this.f7874c = j;
            this.f7875d = i2;
            this.f7872a = new AtomicLong();
            this.f7873b = new AtomicInteger();
            this.f7878g = new Thread(new a(file));
            this.f7878g.start();
        }

        public final boolean d(String str) {
            File c2 = c(str);
            if (c2 == null) {
                return true;
            }
            if (!c2.delete()) {
                return false;
            }
            this.f7872a.addAndGet(-c2.length());
            this.f7873b.addAndGet(-1);
            this.f7876e.remove(c2);
            return true;
        }

        public final void c() {
            try {
                this.f7878g.join();
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }

        public final String a(String str) {
            return "cdu_" + str.substring(0, 3) + str.substring(3).hashCode();
        }

        public final File b(String str) {
            c();
            File file = new File(this.f7877f, a(str));
            if (file.exists()) {
                this.f7873b.addAndGet(-1);
                this.f7872a.addAndGet(-file.length());
            }
            return file;
        }

        public final void a(File file) {
            this.f7873b.addAndGet(1);
            this.f7872a.addAndGet(file.length());
            while (true) {
                if (this.f7873b.get() > this.f7875d || this.f7872a.get() > this.f7874c) {
                    this.f7872a.addAndGet(-b());
                    this.f7873b.addAndGet(-1);
                } else {
                    return;
                }
            }
        }

        public final File c(String str) {
            File file = new File(this.f7877f, a(str));
            if (!file.exists()) {
                return null;
            }
            return file;
        }

        public final void b(File file) {
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            file.setLastModified(valueOf.longValue());
            this.f7876e.put(file, valueOf);
        }

        public final boolean a() {
            File[] listFiles = this.f7877f.listFiles(new b(this));
            if (listFiles == null || listFiles.length <= 0) {
                return true;
            }
            boolean z = true;
            for (File file : listFiles) {
                if (!file.delete()) {
                    z = false;
                } else {
                    this.f7872a.addAndGet(-file.length());
                    this.f7873b.addAndGet(-1);
                    this.f7876e.remove(file);
                }
            }
            if (z) {
                this.f7876e.clear();
                this.f7872a.set(0L);
                this.f7873b.set(0);
            }
            return z;
        }

        public final long b() {
            if (this.f7876e.isEmpty()) {
                return 0L;
            }
            Long valueOf = Long.valueOf((long) RecyclerView.FOREVER_NS);
            File file = null;
            Set<Map.Entry<File, Long>> entrySet = this.f7876e.entrySet();
            synchronized (this.f7876e) {
                for (Map.Entry<File, Long> entry : entrySet) {
                    Long value = entry.getValue();
                    if (value.longValue() < valueOf.longValue()) {
                        file = entry.getKey();
                        valueOf = value;
                    }
                }
            }
            if (file == null) {
                return 0L;
            }
            long length = file.length();
            if (!file.delete()) {
                return 0L;
            }
            this.f7876e.remove(file);
            return length;
        }
    }

    public c(String str, File file, long j, int i2) {
        this.f7867a = str;
        this.f7868b = file;
        this.f7869c = j;
        this.f7870d = i2;
    }

    public static c a(String str, long j, int i2) {
        if (d(str)) {
            str = "cacheUtils";
        }
        return a(new File(Utils.c().getCacheDir(), str), j, i2);
    }

    public static c c() {
        return a("", (long) RecyclerView.FOREVER_NS, Integer.MAX_VALUE);
    }

    public static boolean d(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!Character.isWhitespace(str.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public final C0072c b() {
        if (this.f7868b.exists()) {
            if (this.f7871e == null) {
                this.f7871e = new C0072c(this.f7868b, this.f7869c, this.f7870d);
            }
        } else if (this.f7868b.mkdirs()) {
            this.f7871e = new C0072c(this.f7868b, this.f7869c, this.f7870d);
        } else {
            Log.e("CacheDiskUtils", "can't make dirs in " + this.f7868b.getAbsolutePath());
        }
        return this.f7871e;
    }

    public String toString() {
        return this.f7867a + "@" + Integer.toHexString(hashCode());
    }

    public boolean c(@NonNull String str) {
        if (str != null) {
            C0072c b2 = b();
            if (b2 == null) {
                return true;
            }
            if (b2.d("by_" + str)) {
                if (b2.d("st_" + str)) {
                    if (b2.d("jo_" + str)) {
                        if (b2.d("ja_" + str)) {
                            if (b2.d("bi_" + str)) {
                                if (b2.d("dr_" + str)) {
                                    if (b2.d("pa_" + str)) {
                                        if (b2.d("se_" + str)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public static c a(@NonNull File file, long j, int i2) {
        if (file != null) {
            String str = file.getAbsoluteFile() + "_" + j + "_" + i2;
            c cVar = f7866f.get(str);
            if (cVar == null) {
                synchronized (c.class) {
                    cVar = f7866f.get(str);
                    if (cVar == null) {
                        cVar = new c(str, file, j, i2);
                        f7866f.put(str, cVar);
                    }
                }
            }
            return cVar;
        }
        throw new NullPointerException("Argument 'cacheDir' of type File (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public final byte[] b(@NonNull String str) {
        if (str != null) {
            return a(str, (byte[]) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public final void a(String str, byte[] bArr, int i2) {
        C0072c b2;
        if (bArr != null && (b2 = b()) != null) {
            if (i2 >= 0) {
                bArr = b.b(i2, bArr);
            }
            File b3 = b2.b(str);
            a(b3, bArr);
            b2.b(b3);
            b2.a(b3);
        }
    }

    public final byte[] a(@NonNull String str, byte[] bArr) {
        File c2;
        if (str != null) {
            C0072c b2 = b();
            if (b2 == null || (c2 = b2.c(str)) == null) {
                return bArr;
            }
            byte[] a2 = a(c2);
            if (b.f(a2)) {
                b2.d(str);
                return bArr;
            }
            b2.b(c2);
            return b.c(a2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Parcelable parcelable) {
        if (str != null) {
            a(str, parcelable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Parcelable parcelable, int i2) {
        if (str != null) {
            a("pa_" + str, a(parcelable), i2);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public <T> T a(@NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) null);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    public <T> T a(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            byte[] b2 = b("pa_" + str);
            return b2 == null ? t : (T) a(b2, creator);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    public void a(@NonNull String str, Serializable serializable) {
        if (str != null) {
            a(str, serializable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Serializable serializable, int i2) {
        if (str != null) {
            a("se_" + str, a(serializable), i2);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public Object a(@NonNull String str) {
        if (str != null) {
            return a(str, (Object) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public Object a(@NonNull String str, Object obj) {
        if (str != null) {
            byte[] b2 = b("se_" + str);
            return b2 == null ? obj : a(b2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    public boolean a() {
        C0072c b2 = b();
        if (b2 == null) {
            return true;
        }
        return b2.a();
    }

    public static byte[] a(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        parcelable.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    public static <T> T a(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        T createFromParcel = creator.createFromParcel(obtain);
        obtain.recycle();
        return createFromParcel;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0033: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:22:0x0033 */
    public static byte[] a(Serializable serializable) {
        Throwable th;
        Exception e2;
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        try {
            if (serializable == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(serializable);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        objectOutputStream.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    return byteArray;
                } catch (Exception e4) {
                    e2 = e4;
                    e2.printStackTrace();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Exception e6) {
                e2 = e6;
                objectOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (objectOutputStream2 != null) {
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object a(byte[] r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch: all -> 0x001d, Exception -> 0x001f
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: all -> 0x001d, Exception -> 0x001f
            r2.<init>(r3)     // Catch: all -> 0x001d, Exception -> 0x001f
            r1.<init>(r2)     // Catch: all -> 0x001d, Exception -> 0x001f
            java.lang.Object r3 = r1.readObject()     // Catch: Exception -> 0x001b, all -> 0x002f
            r1.close()     // Catch: IOException -> 0x0016
            goto L_0x001a
        L_0x0016:
            r0 = move-exception
            r0.printStackTrace()
        L_0x001a:
            return r3
        L_0x001b:
            r3 = move-exception
            goto L_0x0021
        L_0x001d:
            r3 = move-exception
            goto L_0x0031
        L_0x001f:
            r3 = move-exception
            r1 = r0
        L_0x0021:
            r3.printStackTrace()     // Catch: all -> 0x002f
            if (r1 == 0) goto L_0x002e
            r1.close()     // Catch: IOException -> 0x002a
            goto L_0x002e
        L_0x002a:
            r3 = move-exception
            r3.printStackTrace()
        L_0x002e:
            return r0
        L_0x002f:
            r3 = move-exception
            r0 = r1
        L_0x0031:
            if (r0 == 0) goto L_0x003b
            r0.close()     // Catch: IOException -> 0x0037
            goto L_0x003b
        L_0x0037:
            r0 = move-exception
            r0.printStackTrace()
        L_0x003b:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.b.c.a(byte[]):java.lang.Object");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0029 -> B:19:0x002c). Please submit an issue!!! */
    public static void a(File file, byte[] bArr) {
        FileChannel fileChannel = null;
        try {
            try {
                try {
                    fileChannel = new FileOutputStream(file, false).getChannel();
                    fileChannel.write(ByteBuffer.wrap(bArr));
                    fileChannel.force(true);
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            } catch (IOException e3) {
                e3.printStackTrace();
                if (fileChannel != null) {
                    fileChannel.close();
                }
            }
        } catch (Throwable th) {
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(java.io.File r10) {
        /*
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: all -> 0x0032, IOException -> 0x0037
            java.lang.String r2 = "r"
            r1.<init>(r10, r2)     // Catch: all -> 0x0032, IOException -> 0x0037
            java.nio.channels.FileChannel r10 = r1.getChannel()     // Catch: all -> 0x0032, IOException -> 0x0037
            long r1 = r10.size()     // Catch: IOException -> 0x0030, all -> 0x0047
            int r2 = (int) r1     // Catch: IOException -> 0x0030, all -> 0x0047
            java.nio.channels.FileChannel$MapMode r4 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: IOException -> 0x0030, all -> 0x0047
            r5 = 0
            long r7 = (long) r2     // Catch: IOException -> 0x0030, all -> 0x0047
            r3 = r10
            java.nio.MappedByteBuffer r1 = r3.map(r4, r5, r7)     // Catch: IOException -> 0x0030, all -> 0x0047
            java.nio.MappedByteBuffer r1 = r1.load()     // Catch: IOException -> 0x0030, all -> 0x0047
            byte[] r3 = new byte[r2]     // Catch: IOException -> 0x0030, all -> 0x0047
            r4 = 0
            r1.get(r3, r4, r2)     // Catch: IOException -> 0x0030, all -> 0x0047
            if (r10 == 0) goto L_0x002f
            r10.close()     // Catch: IOException -> 0x002b
            goto L_0x002f
        L_0x002b:
            r10 = move-exception
            r10.printStackTrace()
        L_0x002f:
            return r3
        L_0x0030:
            r1 = move-exception
            goto L_0x0039
        L_0x0032:
            r10 = move-exception
            r9 = r0
            r0 = r10
            r10 = r9
            goto L_0x0048
        L_0x0037:
            r1 = move-exception
            r10 = r0
        L_0x0039:
            r1.printStackTrace()     // Catch: all -> 0x0047
            if (r10 == 0) goto L_0x0046
            r10.close()     // Catch: IOException -> 0x0042
            goto L_0x0046
        L_0x0042:
            r10 = move-exception
            r10.printStackTrace()
        L_0x0046:
            return r0
        L_0x0047:
            r0 = move-exception
        L_0x0048:
            if (r10 == 0) goto L_0x0052
            r10.close()     // Catch: IOException -> 0x004e
            goto L_0x0052
        L_0x004e:
            r10 = move-exception
            r10.printStackTrace()
        L_0x0052:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.b.c.a(java.io.File):byte[]");
    }
}

package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FilenameFilter;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CacheDiskUtils.java */
/* loaded from: classes.dex */
public final class h implements com.blankj.utilcode.constant.a {
    private static final long j = Long.MAX_VALUE;
    private static final int k = Integer.MAX_VALUE;
    private static final String l = "cdu_";
    private static final String m = "by_";
    private static final String n = "st_";
    private static final String o = "jo_";
    private static final String p = "ja_";
    private static final String q = "bi_";
    private static final String r = "dr_";
    private static final String s = "pa_";
    private static final String t = "se_";
    private static final Map<String, h> u = new HashMap();
    private final String e;
    private final File f;
    private final long g;
    private final int h;
    private c i;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CacheDiskUtils.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        static final int f3581a = 14;

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static byte[] c(byte[] bArr) {
            return e(bArr) ? a(bArr, 14, bArr.length) : bArr;
        }

        private static long d(byte[] bArr) {
            if (e(bArr)) {
                try {
                    return Long.parseLong(new String(a(bArr, 2, 12))) * 1000;
                } catch (NumberFormatException unused) {
                }
            }
            return -1L;
        }

        private static boolean e(byte[] bArr) {
            return bArr != null && bArr.length >= 14 && bArr[0] == 95 && bArr[1] == 36 && bArr[12] == 36 && bArr[13] == 95;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean f(byte[] bArr) {
            long d2 = d(bArr);
            return d2 != -1 && System.currentTimeMillis() > d2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static byte[] b(int i, byte[] bArr) {
            byte[] bytes = a(i).getBytes();
            byte[] bArr2 = new byte[bytes.length + bArr.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            return bArr2;
        }

        private static String a(int i) {
            return String.format(Locale.getDefault(), "_$%010d$_", Long.valueOf((System.currentTimeMillis() / 1000) + i));
        }

        private static byte[] a(byte[] bArr, int i, int i2) {
            int i3 = i2 - i;
            if (i3 >= 0) {
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, Math.min(bArr.length - i, i3));
                return bArr2;
            }
            throw new IllegalArgumentException(i + " > " + i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CacheDiskUtils.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicLong f3582a;

        /* renamed from: b  reason: collision with root package name */
        private final AtomicInteger f3583b;

        /* renamed from: c  reason: collision with root package name */
        private final long f3584c;

        /* renamed from: d  reason: collision with root package name */
        private final int f3585d;
        private final Map<File, Long> e;
        private final File f;
        private final Thread g;

        /* compiled from: CacheDiskUtils.java */
        /* loaded from: classes.dex */
        class a implements Runnable {
            final /* synthetic */ File o0;

            /* compiled from: CacheDiskUtils.java */
            /* renamed from: com.blankj.utilcode.util.h$c$a$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0136a implements FilenameFilter {
                C0136a() {
                }

                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return str.startsWith(h.l);
                }
            }

            a(File file) {
                this.o0 = file;
            }

            @Override // java.lang.Runnable
            public void run() {
                File[] listFiles = this.o0.listFiles(new C0136a());
                if (listFiles != null) {
                    int i = 0;
                    int i2 = 0;
                    for (File file : listFiles) {
                        i = (int) (i + file.length());
                        i2++;
                        c.this.e.put(file, Long.valueOf(file.lastModified()));
                    }
                    c.this.f3582a.getAndAdd(i);
                    c.this.f3583b.getAndAdd(i2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CacheDiskUtils.java */
        /* loaded from: classes.dex */
        public class b implements FilenameFilter {
            b() {
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.startsWith(h.l);
            }
        }

        private c(File file, long j, int i) {
            this.e = Collections.synchronizedMap(new HashMap());
            this.f = file;
            this.f3584c = j;
            this.f3585d = i;
            this.f3582a = new AtomicLong();
            this.f3583b = new AtomicInteger();
            this.g = new Thread(new a(file));
            this.g.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d(String str) {
            File c2 = c(str);
            if (c2 == null) {
                return true;
            }
            if (!c2.delete()) {
                return false;
            }
            this.f3582a.addAndGet(-c2.length());
            this.f3583b.addAndGet(-1);
            this.e.remove(c2);
            return true;
        }

        private void e() {
            try {
                this.g.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public long c() {
            e();
            return this.f3582a.get();
        }

        private String a(String str) {
            return h.l + str.substring(0, 3) + str.substring(3).hashCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int b() {
            e();
            return this.f3583b.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(File file) {
            this.f3583b.addAndGet(1);
            this.f3582a.addAndGet(file.length());
            while (true) {
                if (this.f3583b.get() > this.f3585d || this.f3582a.get() > this.f3584c) {
                    this.f3582a.addAndGet(-d());
                    this.f3583b.addAndGet(-1);
                } else {
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public File c(String str) {
            File file = new File(this.f, a(str));
            if (!file.exists()) {
                return null;
            }
            return file;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public File b(String str) {
            e();
            File file = new File(this.f, a(str));
            if (file.exists()) {
                this.f3583b.addAndGet(-1);
                this.f3582a.addAndGet(-file.length());
            }
            return file;
        }

        private long d() {
            if (this.e.isEmpty()) {
                return 0L;
            }
            Long l = Long.MAX_VALUE;
            File file = null;
            Set<Map.Entry<File, Long>> entrySet = this.e.entrySet();
            synchronized (this.e) {
                for (Map.Entry<File, Long> entry : entrySet) {
                    Long value = entry.getValue();
                    if (value.longValue() < l.longValue()) {
                        file = entry.getKey();
                        l = value;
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
            this.e.remove(file);
            return length;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a() {
            File[] listFiles = this.f.listFiles(new b());
            if (listFiles == null || listFiles.length <= 0) {
                return true;
            }
            boolean z = true;
            for (File file : listFiles) {
                if (!file.delete()) {
                    z = false;
                } else {
                    this.f3582a.addAndGet(-file.length());
                    this.f3583b.addAndGet(-1);
                    this.e.remove(file);
                }
            }
            if (z) {
                this.e.clear();
                this.f3582a.set(0L);
                this.f3583b.set(0);
            }
            return z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(File file) {
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            file.setLastModified(valueOf.longValue());
            this.e.put(file, valueOf);
        }
    }

    private h(String str, File file, long j2, int i) {
        this.e = str;
        this.f = file;
        this.g = j2;
        this.h = i;
    }

    public static h a(long j2, int i) {
        return a("", j2, i);
    }

    private byte[] c(@NonNull String str, byte[] bArr) {
        File c2;
        if (str != null) {
            c d2 = d();
            if (d2 == null || (c2 = d2.c(str)) == null) {
                return bArr;
            }
            byte[] i = i1.i(c2);
            if (b.f(i)) {
                d2.d(str);
                return bArr;
            }
            d2.b(c2);
            return b.c(i);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private c d() {
        if (this.f.exists()) {
            if (this.i == null) {
                this.i = new c(this.f, this.g, this.h);
            }
        } else if (this.f.mkdirs()) {
            this.i = new c(this.f, this.g, this.h);
        } else {
            Log.e("CacheDiskUtils", "can't make dirs in " + this.f.getAbsolutePath());
        }
        return this.i;
    }

    public static h e() {
        return a("", Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    public static h i(String str) {
        return a(str, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    private byte[] j(@NonNull String str) {
        if (str != null) {
            return c(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, byte[] bArr) {
        if (str != null) {
            a(str, bArr, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Object f(@NonNull String str) {
        if (str != null) {
            return a(str, (Object) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public String g(@NonNull String str) {
        if (str != null) {
            return a(str, (String) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public boolean h(@NonNull String str) {
        if (str != null) {
            c d2 = d();
            if (d2 == null) {
                return true;
            }
            if (d2.d(m + str)) {
                if (d2.d(n + str)) {
                    if (d2.d(o + str)) {
                        if (d2.d(p + str)) {
                            if (d2.d(q + str)) {
                                if (d2.d(r + str)) {
                                    if (d2.d(s + str)) {
                                        if (d2.d(t + str)) {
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
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public String toString() {
        return this.e + "@" + Integer.toHexString(hashCode());
    }

    public static h a(String str, long j2, int i) {
        if (i1.n(str)) {
            str = "cacheUtils";
        }
        return a(new File(g1.a().getCacheDir(), str), j2, i);
    }

    public JSONObject e(@NonNull String str) {
        if (str != null) {
            return a(str, (JSONObject) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private void b(String str, byte[] bArr, int i) {
        c d2;
        if (bArr != null && (d2 = d()) != null) {
            if (i >= 0) {
                bArr = b.b(i, bArr);
            }
            File b2 = d2.b(str);
            i1.a(b2, bArr);
            d2.b(b2);
            d2.a(b2);
        }
    }

    public static h a(@NonNull File file) {
        if (file != null) {
            return a(file, Long.MAX_VALUE, Integer.MAX_VALUE);
        }
        throw new NullPointerException("Argument 'cacheDir' of type File (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static h a(@NonNull File file, long j2, int i) {
        if (file != null) {
            String str = file.getAbsoluteFile() + "_" + j2 + "_" + i;
            h hVar = u.get(str);
            if (hVar == null) {
                synchronized (h.class) {
                    hVar = u.get(str);
                    if (hVar == null) {
                        hVar = new h(str, file, j2, i);
                        u.put(str, hVar);
                    }
                }
            }
            return hVar;
        }
        throw new NullPointerException("Argument 'cacheDir' of type File (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public JSONArray d(@NonNull String str) {
        if (str != null) {
            return a(str, (JSONArray) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public byte[] b(@NonNull String str) {
        if (str != null) {
            return a(str, (byte[]) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Drawable c(@NonNull String str) {
        if (str != null) {
            return a(str, (Drawable) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, String str2) {
        if (str != null) {
            a(str, str2, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public long c() {
        c d2 = d();
        if (d2 == null) {
            return 0L;
        }
        return d2.c();
    }

    public void b(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            a(str, jSONObject, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, byte[] bArr, int i) {
        if (str != null) {
            b(m + str, bArr, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            a(str, jSONArray, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public byte[] a(@NonNull String str, byte[] bArr) {
        if (str != null) {
            return c(m + str, bArr);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            a(str, bitmap, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, String str2, int i) {
        if (str != null) {
            b(n + str, i1.o(str2), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void b(@NonNull String str, Drawable drawable) {
        if (str != null) {
            a(str, drawable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public String a(@NonNull String str, String str2) {
        if (str != null) {
            byte[] j2 = j(n + str);
            return j2 == null ? str2 : i1.i(j2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public int b() {
        c d2 = d();
        if (d2 == null) {
            return 0;
        }
        return d2.b();
    }

    public void a(@NonNull String str, JSONObject jSONObject, int i) {
        if (str != null) {
            b(o + str, i1.a(jSONObject), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public JSONObject a(@NonNull String str, JSONObject jSONObject) {
        if (str != null) {
            byte[] j2 = j(o + str);
            return j2 == null ? jSONObject : i1.g(j2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, JSONArray jSONArray, int i) {
        if (str != null) {
            b(p + str, i1.a(jSONArray), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public JSONArray a(@NonNull String str, JSONArray jSONArray) {
        if (str != null) {
            byte[] j2 = j(p + str);
            return j2 == null ? jSONArray : i1.f(j2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Bitmap bitmap, int i) {
        if (str != null) {
            b(q + str, i1.a(bitmap), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Bitmap a(@NonNull String str) {
        if (str != null) {
            return a(str, (Bitmap) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Bitmap a(@NonNull String str, Bitmap bitmap) {
        if (str != null) {
            byte[] j2 = j(q + str);
            return j2 == null ? bitmap : i1.c(j2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Drawable drawable, int i) {
        if (str != null) {
            b(r + str, i1.b(drawable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Drawable a(@NonNull String str, Drawable drawable) {
        if (str != null) {
            byte[] j2 = j(r + str);
            return j2 == null ? drawable : i1.d(j2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Parcelable parcelable) {
        if (str != null) {
            a(str, parcelable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Parcelable parcelable, int i) {
        if (str != null) {
            b(s + str, i1.a(parcelable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public <T> T a(@NonNull String str, @NonNull Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) null);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public <T> T a(@NonNull String str, @NonNull Parcelable.Creator<T> creator, T t2) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (creator != null) {
            byte[] j2 = j(s + str);
            return j2 == null ? t2 : (T) i1.a(j2, creator);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public void a(@NonNull String str, Serializable serializable) {
        if (str != null) {
            a(str, serializable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public void a(@NonNull String str, Serializable serializable, int i) {
        if (str != null) {
            b(t + str, i1.a(serializable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public Object a(@NonNull String str, Object obj) {
        if (str != null) {
            byte[] j2 = j(t + str);
            return j2 == null ? obj : i1.h(j2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public boolean a() {
        c d2 = d();
        if (d2 == null) {
            return true;
        }
        return d2.a();
    }
}

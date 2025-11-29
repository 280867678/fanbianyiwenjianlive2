package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.AbstractC0208af;
import android.util.Log;
import com.blankj.utilcode.p116a.AbstractC3544a;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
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
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.blankj.utilcode.util.g */
/* loaded from: classes3.dex */
public final class C3674g implements AbstractC3544a {

    /* renamed from: e */
    private static final long f11030e = Long.MAX_VALUE;

    /* renamed from: f */
    private static final int f11031f = Integer.MAX_VALUE;

    /* renamed from: g */
    private static final String f11032g = "cdu_";

    /* renamed from: h */
    private static final String f11033h = "by_";

    /* renamed from: i */
    private static final String f11034i = "st_";

    /* renamed from: j */
    private static final String f11035j = "jo_";

    /* renamed from: k */
    private static final String f11036k = "ja_";

    /* renamed from: l */
    private static final String f11037l = "bi_";

    /* renamed from: m */
    private static final String f11038m = "dr_";

    /* renamed from: n */
    private static final String f11039n = "pa_";

    /* renamed from: o */
    private static final String f11040o = "se_";

    /* renamed from: p */
    private static final Map<String, C3674g> f11041p = new HashMap();

    /* renamed from: q */
    private final String f11042q;

    /* renamed from: r */
    private final File f11043r;

    /* renamed from: s */
    private final long f11044s;

    /* renamed from: t */
    private final int f11045t;

    /* renamed from: u */
    private C3677b f11046u;

    /* renamed from: a */
    public static C3674g m58591a() {
        return m58581a("", Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static C3674g m58582a(String str) {
        return m58581a(str, Long.MAX_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static C3674g m58590a(long j, int i) {
        return m58581a("", j, i);
    }

    /* renamed from: a */
    public static C3674g m58581a(String str, long j, int i) {
        if (m58527l(str)) {
            str = "cacheUtils";
        }
        return m58585a(new File(Utils.m59791a().getCacheDir(), str), j, i);
    }

    /* renamed from: a */
    public static C3674g m58586a(@AbstractC0208af File file) {
        if (file != null) {
            return m58585a(file, Long.MAX_VALUE, Integer.MAX_VALUE);
        }
        throw new NullPointerException("Argument 'cacheDir' of type File (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static C3674g m58585a(@AbstractC0208af File file, long j, int i) {
        if (file != null) {
            String str = file.getAbsoluteFile() + AbstractC17582d.f55805a + j + AbstractC17582d.f55805a + i;
            C3674g gVar = f11041p.get(str);
            if (gVar == null) {
                synchronized (C3674g.class) {
                    gVar = f11041p.get(str);
                    if (gVar == null) {
                        gVar = new C3674g(str, file, j, i);
                        f11041p.put(str, gVar);
                    }
                }
            }
            return gVar;
        }
        throw new NullPointerException("Argument 'cacheDir' of type File (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    private C3674g(String str, File file, long j, int i) {
        this.f11042q = str;
        this.f11043r = file;
        this.f11044s = j;
        this.f11045t = i;
    }

    /* renamed from: e */
    private C3677b m58537e() {
        if (this.f11043r.exists()) {
            if (this.f11046u == null) {
                this.f11046u = new C3677b(this.f11043r, this.f11044s, this.f11045t);
            }
        } else if (this.f11043r.mkdirs()) {
            this.f11046u = new C3677b(this.f11043r, this.f11044s, this.f11045t);
        } else {
            Log.e("CacheDiskUtils", "can't make dirs in " + this.f11043r.getAbsolutePath());
        }
        return this.f11046u;
    }

    public String toString() {
        return this.f11042q + "@" + Integer.toHexString(hashCode());
    }

    /* renamed from: a */
    public void m58563a(@AbstractC0208af String str, byte[] bArr) {
        if (str != null) {
            m58562a(str, bArr, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58562a(@AbstractC0208af String str, byte[] bArr, int i) {
        if (str != null) {
            m58546b(f11033h + str, bArr, i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    private void m58546b(String str, byte[] bArr, int i) {
        C3677b e;
        if (bArr != null && (e = m58537e()) != null) {
            if (i >= 0) {
                bArr = C3676a.m58522b(i, bArr);
            }
            File a = e.m58511a(str);
            m58584a(a, bArr);
            e.m58506b(a);
            e.m58512a(a);
        }
    }

    /* renamed from: b */
    public byte[] m58553b(@AbstractC0208af String str) {
        if (str != null) {
            return m58547b(str, (byte[]) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public byte[] m58547b(@AbstractC0208af String str, byte[] bArr) {
        if (str != null) {
            return m58542c(f11033h + str, bArr);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: j */
    private byte[] m58529j(@AbstractC0208af String str) {
        if (str != null) {
            return m58542c(str, null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    private byte[] m58542c(@AbstractC0208af String str, byte[] bArr) {
        File b;
        if (str != null) {
            C3677b e = m58537e();
            if (e == null || (b = e.m58505b(str)) == null) {
                return bArr;
            }
            byte[] b2 = m58554b(b);
            if (C3676a.m58520c(b2)) {
                e.m58498d(str);
                return bArr;
            }
            e.m58506b(b);
            return C3676a.m58518e(b2);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58569a(@AbstractC0208af String str, String str2) {
        if (str != null) {
            m58568a(str, str2, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58568a(@AbstractC0208af String str, String str2, int i) {
        if (str != null) {
            m58546b(f11034i + str, m58528k(str2), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public String m58543c(@AbstractC0208af String str) {
        if (str != null) {
            return m58550b(str, (String) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public String m58550b(@AbstractC0208af String str, String str2) {
        if (str != null) {
            byte[] j = m58529j(f11034i + str);
            return j == null ? str2 : m58559a(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58565a(@AbstractC0208af String str, JSONObject jSONObject) {
        if (str != null) {
            m58564a(str, jSONObject, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58564a(@AbstractC0208af String str, JSONObject jSONObject, int i) {
        if (str != null) {
            m58546b(f11035j + str, m58560a(jSONObject), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public JSONObject m58539d(@AbstractC0208af String str) {
        if (str != null) {
            return m58548b(str, (JSONObject) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONObject m58548b(@AbstractC0208af String str, JSONObject jSONObject) {
        if (str != null) {
            byte[] j = m58529j(f11035j + str);
            return j == null ? jSONObject : m58545b(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58567a(@AbstractC0208af String str, JSONArray jSONArray) {
        if (str != null) {
            m58566a(str, jSONArray, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58566a(@AbstractC0208af String str, JSONArray jSONArray, int i) {
        if (str != null) {
            m58546b(f11036k + str, m58561a(jSONArray), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: e */
    public JSONArray m58536e(@AbstractC0208af String str) {
        if (str != null) {
            return m58549b(str, (JSONArray) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public JSONArray m58549b(@AbstractC0208af String str, JSONArray jSONArray) {
        if (str != null) {
            byte[] j = m58529j(f11036k + str);
            return j == null ? jSONArray : m58541c(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58580a(@AbstractC0208af String str, Bitmap bitmap) {
        if (str != null) {
            m58579a(str, bitmap, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58579a(@AbstractC0208af String str, Bitmap bitmap, int i) {
        if (str != null) {
            m58546b(f11037l + str, m58589a(bitmap), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: f */
    public Bitmap m58534f(@AbstractC0208af String str) {
        if (str != null) {
            return m58552b(str, (Bitmap) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Bitmap m58552b(@AbstractC0208af String str, Bitmap bitmap) {
        if (str != null) {
            byte[] j = m58529j(f11037l + str);
            return j == null ? bitmap : m58535e(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58578a(@AbstractC0208af String str, Drawable drawable) {
        if (str != null) {
            m58577a(str, drawable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58577a(@AbstractC0208af String str, Drawable drawable, int i) {
        if (str != null) {
            m58546b(f11038m + str, m58588a(drawable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: g */
    public Drawable m58532g(@AbstractC0208af String str) {
        if (str != null) {
            return m58551b(str, (Drawable) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public Drawable m58551b(@AbstractC0208af String str, Drawable drawable) {
        if (str != null) {
            byte[] j = m58529j(f11038m + str);
            return j == null ? drawable : m58533f(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58574a(@AbstractC0208af String str, Parcelable parcelable) {
        if (str != null) {
            m58573a(str, parcelable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58573a(@AbstractC0208af String str, Parcelable parcelable, int i) {
        if (str != null) {
            m58546b(f11039n + str, m58587a(parcelable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public <T> T m58576a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            return (T) m58575a(str, (Parcelable.Creator<Parcelable.Creator<T>>) creator, (Parcelable.Creator<T>) null);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public <T> T m58575a(@AbstractC0208af String str, @AbstractC0208af Parcelable.Creator<T> creator, T t) {
        if (str == null) {
            throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (creator != null) {
            byte[] j = m58529j(f11039n + str);
            return j == null ? t : (T) m58558a(j, creator);
        } else {
            throw new NullPointerException("Argument 'creator' of type Parcelable.Creator<T> (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public void m58572a(@AbstractC0208af String str, Serializable serializable) {
        if (str != null) {
            m58571a(str, serializable, -1);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public void m58571a(@AbstractC0208af String str, Serializable serializable, int i) {
        if (str != null) {
            m58546b(f11040o + str, m58583a(serializable), i);
            return;
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: h */
    public Object m58531h(@AbstractC0208af String str) {
        if (str != null) {
            return m58570a(str, (Object) null);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public Object m58570a(@AbstractC0208af String str, Object obj) {
        if (str != null) {
            byte[] j = m58529j(f11040o + str);
            return j == null ? obj : m58538d(j);
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public long m58557b() {
        C3677b e = m58537e();
        if (e == null) {
            return 0L;
        }
        return e.m58516a();
    }

    /* renamed from: c */
    public int m58544c() {
        C3677b e = m58537e();
        if (e == null) {
            return 0;
        }
        return e.m58510b();
    }

    /* renamed from: i */
    public boolean m58530i(@AbstractC0208af String str) {
        if (str != null) {
            C3677b e = m58537e();
            if (e == null) {
                return true;
            }
            if (e.m58498d(f11033h + str)) {
                if (e.m58498d(f11034i + str)) {
                    if (e.m58498d(f11035j + str)) {
                        if (e.m58498d(f11036k + str)) {
                            if (e.m58498d(f11037l + str)) {
                                if (e.m58498d(f11038m + str)) {
                                    if (e.m58498d(f11039n + str)) {
                                        if (e.m58498d(f11040o + str)) {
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

    /* renamed from: d */
    public boolean m58540d() {
        C3677b e = m58537e();
        if (e == null) {
            return true;
        }
        return e.m58500d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.g$b */
    /* loaded from: classes3.dex */
    public static final class C3677b {

        /* renamed from: a */
        private final AtomicLong f11048a;

        /* renamed from: b */
        private final AtomicInteger f11049b;

        /* renamed from: c */
        private final long f11050c;

        /* renamed from: d */
        private final int f11051d;

        /* renamed from: e */
        private final Map<File, Long> f11052e;

        /* renamed from: f */
        private final File f11053f;

        /* renamed from: g */
        private final Thread f11054g;

        private C3677b(final File file, long j, int i) {
            this.f11052e = Collections.synchronizedMap(new HashMap());
            this.f11053f = file;
            this.f11050c = j;
            this.f11051d = i;
            this.f11048a = new AtomicLong();
            this.f11049b = new AtomicInteger();
            this.f11054g = new Thread(new Runnable() { // from class: com.blankj.utilcode.util.g.b.1
                @Override // java.lang.Runnable
                public void run() {
                    File[] listFiles = file.listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.g.b.1.1
                        @Override // java.io.FilenameFilter
                        public boolean accept(File file2, String str) {
                            return str.startsWith(C3674g.f11032g);
                        }
                    });
                    if (listFiles != null) {
                        int i2 = 0;
                        int i3 = 0;
                        for (File file2 : listFiles) {
                            i2 = (int) (i2 + file2.length());
                            i3++;
                            C3677b.this.f11052e.put(file2, Long.valueOf(file2.lastModified()));
                        }
                        C3677b.this.f11048a.getAndAdd(i2);
                        C3677b.this.f11049b.getAndAdd(i3);
                    }
                }
            });
            this.f11054g.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public long m58516a() {
            m58504c();
            return this.f11048a.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public int m58510b() {
            m58504c();
            return this.f11049b.get();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public File m58511a(String str) {
            m58504c();
            File file = new File(this.f11053f, m58501c(str));
            if (file.exists()) {
                this.f11049b.addAndGet(-1);
                this.f11048a.addAndGet(-file.length());
            }
            return file;
        }

        /* renamed from: c */
        private void m58504c() {
            try {
                this.f11054g.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public File m58505b(String str) {
            File file = new File(this.f11053f, m58501c(str));
            if (!file.exists()) {
                return null;
            }
            return file;
        }

        /* renamed from: c */
        private String m58501c(String str) {
            return C3674g.f11032g + str.substring(0, 3) + str.substring(3).hashCode();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m58512a(File file) {
            this.f11049b.addAndGet(1);
            this.f11048a.addAndGet(file.length());
            while (true) {
                if (this.f11049b.get() > this.f11051d || this.f11048a.get() > this.f11050c) {
                    this.f11048a.addAndGet(-m58497e());
                    this.f11049b.addAndGet(-1);
                } else {
                    return;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m58506b(File file) {
            Long valueOf = Long.valueOf(System.currentTimeMillis());
            file.setLastModified(valueOf.longValue());
            this.f11052e.put(file, valueOf);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public boolean m58498d(String str) {
            File b = m58505b(str);
            if (b == null) {
                return true;
            }
            if (!b.delete()) {
                return false;
            }
            this.f11048a.addAndGet(-b.length());
            this.f11049b.addAndGet(-1);
            this.f11052e.remove(b);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public boolean m58500d() {
            File[] listFiles = this.f11053f.listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.g.b.2
                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) {
                    return str.startsWith(C3674g.f11032g);
                }
            });
            if (listFiles == null || listFiles.length <= 0) {
                return true;
            }
            boolean z = true;
            for (File file : listFiles) {
                if (!file.delete()) {
                    z = false;
                } else {
                    this.f11048a.addAndGet(-file.length());
                    this.f11049b.addAndGet(-1);
                    this.f11052e.remove(file);
                }
            }
            if (z) {
                this.f11052e.clear();
                this.f11048a.set(0L);
                this.f11049b.set(0);
            }
            return z;
        }

        /* renamed from: e */
        private long m58497e() {
            if (this.f11052e.isEmpty()) {
                return 0L;
            }
            Long l = Long.MAX_VALUE;
            File file = null;
            Set<Map.Entry<File, Long>> entrySet = this.f11052e.entrySet();
            synchronized (this.f11052e) {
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
            this.f11052e.remove(file);
            return length;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.g$a */
    /* loaded from: classes3.dex */
    public static final class C3676a {

        /* renamed from: a */
        static final int f11047a = 14;

        private C3676a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static byte[] m58522b(int i, byte[] bArr) {
            byte[] bytes = m58526a(i).getBytes();
            byte[] bArr2 = new byte[bytes.length + bArr.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            return bArr2;
        }

        /* renamed from: a */
        private static String m58526a(int i) {
            return String.format(Locale.getDefault(), "_$%010d$_", Long.valueOf((System.currentTimeMillis() / 1000) + i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public static boolean m58520c(byte[] bArr) {
            long d = m58519d(bArr);
            return d != -1 && System.currentTimeMillis() > d;
        }

        /* renamed from: d */
        private static long m58519d(byte[] bArr) {
            if (m58517f(bArr)) {
                try {
                    return Long.parseLong(new String(m58523a(bArr, 2, 12))) * 1000;
                } catch (NumberFormatException unused) {
                }
            }
            return -1L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public static byte[] m58518e(byte[] bArr) {
            return m58517f(bArr) ? m58523a(bArr, 14, bArr.length) : bArr;
        }

        /* renamed from: a */
        private static byte[] m58523a(byte[] bArr, int i, int i2) {
            int i3 = i2 - i;
            if (i3 >= 0) {
                byte[] bArr2 = new byte[i3];
                System.arraycopy(bArr, i, bArr2, 0, Math.min(bArr.length - i, i3));
                return bArr2;
            }
            throw new IllegalArgumentException(i + " > " + i2);
        }

        /* renamed from: f */
        private static boolean m58517f(byte[] bArr) {
            return bArr != null && bArr.length >= 14 && bArr[0] == 95 && bArr[1] == 36 && bArr[12] == 36 && bArr[13] == 95;
        }
    }

    /* renamed from: k */
    private static byte[] m58528k(String str) {
        if (str == null) {
            return null;
        }
        return str.getBytes();
    }

    /* renamed from: a */
    private static String m58559a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new String(bArr);
    }

    /* renamed from: a */
    private static byte[] m58560a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString().getBytes();
    }

    /* renamed from: b */
    private static JSONObject m58545b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new JSONObject(new String(bArr));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m58561a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        return jSONArray.toString().getBytes();
    }

    /* renamed from: c */
    private static JSONArray m58541c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new JSONArray(new String(bArr));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    private static byte[] m58587a(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        parcelable.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    /* renamed from: a */
    private static <T> T m58558a(byte[] bArr, Parcelable.Creator<T> creator) {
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
    /* renamed from: a */
    private static byte[] m58583a(Serializable serializable) {
        Throwable th;
        Exception e;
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
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return byteArray;
                } catch (Exception e3) {
                    e = e3;
                    e.printStackTrace();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Exception e5) {
                e = e5;
                objectOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (objectOutputStream2 != null) {
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0033 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.Object m58538d(byte[] r3) {
        /*
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            java.io.ObjectInputStream r1 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L1f
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L1f
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L1f
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1d java.lang.Exception -> L1f
            java.lang.Object r3 = r1.readObject()     // Catch: java.lang.Exception -> L1b java.lang.Throwable -> L2f
            r1.close()     // Catch: java.io.IOException -> L16
            goto L1a
        L16:
            r0 = move-exception
            r0.printStackTrace()
        L1a:
            return r3
        L1b:
            r3 = move-exception
            goto L21
        L1d:
            r3 = move-exception
            goto L31
        L1f:
            r3 = move-exception
            r1 = r0
        L21:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L2f
            if (r1 == 0) goto L2e
            r1.close()     // Catch: java.io.IOException -> L2a
            goto L2e
        L2a:
            r3 = move-exception
            r3.printStackTrace()
        L2e:
            return r0
        L2f:
            r3 = move-exception
            r0 = r1
        L31:
            if (r0 == 0) goto L3b
            r0.close()     // Catch: java.io.IOException -> L37
            goto L3b
        L37:
            r0 = move-exception
            r0.printStackTrace()
        L3b:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.C3674g.m58538d(byte[]):java.lang.Object");
    }

    /* renamed from: a */
    private static byte[] m58589a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: e */
    private static Bitmap m58535e(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    private static byte[] m58588a(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        return m58589a(m58555b(drawable));
    }

    /* renamed from: f */
    private static Drawable m58533f(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return m58556b(m58535e(bArr));
    }

    /* renamed from: b */
    private static Bitmap m58555b(Drawable drawable) {
        Bitmap bitmap;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() != null) {
                return bitmapDrawable.getBitmap();
            }
        }
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            bitmap = Bitmap.createBitmap(1, 1, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        } else {
            bitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        }
        Canvas canvas = new Canvas(bitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmap;
    }

    /* renamed from: b */
    private static Drawable m58556b(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new BitmapDrawable(Utils.m59791a().getResources(), bitmap);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0029 -> B:19:0x002c). Please submit an issue!!! */
    /* renamed from: a */
    private static void m58584a(File file, byte[] bArr) {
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
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                if (fileChannel != null) {
                    fileChannel.close();
                }
            }
        } catch (Throwable th) {
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] m58554b(java.io.File r10) {
        /*
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L37
            java.lang.String r2 = "r"
            r1.<init>(r10, r2)     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L37
            java.nio.channels.FileChannel r10 = r1.getChannel()     // Catch: java.lang.Throwable -> L32 java.io.IOException -> L37
            long r1 = r10.size()     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L47
            int r2 = (int) r1     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L47
            java.nio.channels.FileChannel$MapMode r4 = java.nio.channels.FileChannel.MapMode.READ_ONLY     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L47
            r5 = 0
            long r7 = (long) r2     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L47
            r3 = r10
            java.nio.MappedByteBuffer r1 = r3.map(r4, r5, r7)     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L47
            java.nio.MappedByteBuffer r1 = r1.load()     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L47
            byte[] r3 = new byte[r2]     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L47
            r4 = 0
            r1.get(r3, r4, r2)     // Catch: java.io.IOException -> L30 java.lang.Throwable -> L47
            if (r10 == 0) goto L2f
            r10.close()     // Catch: java.io.IOException -> L2b
            goto L2f
        L2b:
            r10 = move-exception
            r10.printStackTrace()
        L2f:
            return r3
        L30:
            r1 = move-exception
            goto L39
        L32:
            r10 = move-exception
            r9 = r0
            r0 = r10
            r10 = r9
            goto L48
        L37:
            r1 = move-exception
            r10 = r0
        L39:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L47
            if (r10 == 0) goto L46
            r10.close()     // Catch: java.io.IOException -> L42
            goto L46
        L42:
            r10 = move-exception
            r10.printStackTrace()
        L46:
            return r0
        L47:
            r0 = move-exception
        L48:
            if (r10 == 0) goto L52
            r10.close()     // Catch: java.io.IOException -> L4e
            goto L52
        L4e:
            r10 = move-exception
            r10.printStackTrace()
        L52:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.C3674g.m58554b(java.io.File):byte[]");
    }

    /* renamed from: l */
    private static boolean m58527l(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}

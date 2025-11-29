package com.google.android.exoplayer2.upstream.p323n0;

import android.os.ConditionVariable;
import com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import p063c.p118i.p119a.p120a.p123d2.AbstractC1752b;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: com.google.android.exoplayer2.upstream.n0.t */
/* loaded from: classes.dex */
public final class C4573t implements AbstractC4547c {

    /* renamed from: a */
    private static final HashSet<File> f17517a = new HashSet<>();

    /* renamed from: b */
    private final File f17518b;

    /* renamed from: c */
    private final AbstractC4556g f17519c;

    /* renamed from: d */
    private final C4564n f17520d;

    /* renamed from: e */
    private final C4558i f17521e;

    /* renamed from: f */
    private final HashMap<String, ArrayList<AbstractC4547c.AbstractC4549b>> f17522f;

    /* renamed from: g */
    private final Random f17523g;

    /* renamed from: h */
    private final boolean f17524h;

    /* renamed from: i */
    private long f17525i;

    /* renamed from: j */
    private long f17526j;

    /* renamed from: k */
    private boolean f17527k;

    /* renamed from: l */
    private AbstractC4547c.C4548a f17528l;

    /* renamed from: com.google.android.exoplayer2.upstream.n0.t$a */
    /* loaded from: classes.dex */
    class C4574a extends Thread {

        /* renamed from: a */
        final /* synthetic */ ConditionVariable f17529a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4574a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f17529a = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (C4573t.this) {
                this.f17529a.open();
                C4573t.this.m11041t();
                C4573t.this.f17519c.mo11071e();
            }
        }
    }

    @Deprecated
    public C4573t(File file, AbstractC4556g abstractC4556g) {
        this(file, abstractC4556g, (byte[]) null, false);
    }

    public C4573t(File file, AbstractC4556g abstractC4556g, AbstractC1752b abstractC1752b, byte[] bArr, boolean z, boolean z2) {
        this(file, abstractC4556g, new C4564n(abstractC1752b, file, bArr, z, z2), (abstractC1752b == null || z2) ? null : new C4558i(abstractC1752b));
    }

    C4573t(File file, AbstractC4556g abstractC4556g, C4564n c4564n, C4558i c4558i) {
        if (!m11037x(file)) {
            String valueOf = String.valueOf(file);
            StringBuilder sb = new StringBuilder(valueOf.length() + 46);
            sb.append("Another SimpleCache instance uses the folder: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        this.f17518b = file;
        this.f17519c = abstractC4556g;
        this.f17520d = c4564n;
        this.f17521e = c4558i;
        this.f17522f = new HashMap<>();
        this.f17523g = new Random();
        this.f17524h = abstractC4556g.mo11070f();
        this.f17525i = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new C4574a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
        conditionVariable.block();
    }

    @Deprecated
    public C4573t(File file, AbstractC4556g abstractC4556g, byte[] bArr, boolean z) {
        this(file, abstractC4556g, null, bArr, z, true);
    }

    /* renamed from: A */
    private void m11066A(C4575u c4575u, C4561l c4561l) {
        ArrayList<AbstractC4547c.AbstractC4549b> arrayList = this.f17522f.get(c4575u.f17478a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo11073c(this, c4575u, c4561l);
            }
        }
        this.f17519c.mo11073c(this, c4575u, c4561l);
    }

    /* renamed from: B */
    private static long m11065B(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    /* renamed from: C */
    private void m11064C(C4561l c4561l) {
        C4562m m11129g = this.f17520d.m11129g(c4561l.f17478a);
        if (m11129g == null || !m11129g.m11140k(c4561l)) {
            return;
        }
        this.f17526j -= c4561l.f17480c;
        if (this.f17521e != null) {
            String name = c4561l.f17482e.getName();
            try {
                this.f17521e.m11158f(name);
            } catch (IOException unused) {
                String valueOf = String.valueOf(name);
                C2485u.m17296h("SimpleCache", valueOf.length() != 0 ? "Failed to remove file index entry for: ".concat(valueOf) : new String("Failed to remove file index entry for: "));
            }
        }
        this.f17520d.m11119q(m11129g.f17485b);
        m11035z(c4561l);
    }

    /* renamed from: D */
    private void m11063D() {
        ArrayList arrayList = new ArrayList();
        for (C4562m c4562m : this.f17520d.m11128h()) {
            Iterator<C4575u> it = c4562m.m11145f().iterator();
            while (it.hasNext()) {
                C4575u next = it.next();
                if (next.f17482e.length() != next.f17480c) {
                    arrayList.add(next);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m11064C((C4561l) arrayList.get(i));
        }
    }

    /* renamed from: E */
    private C4575u m11062E(String str, C4575u c4575u) {
        if (!this.f17524h) {
            return c4575u;
        }
        String name = ((File) C2445f.m17560e(c4575u.f17482e)).getName();
        long j = c4575u.f17480c;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        C4558i c4558i = this.f17521e;
        if (c4558i != null) {
            try {
                c4558i.m11156h(name, j, currentTimeMillis);
            } catch (IOException unused) {
                C2485u.m17296h("SimpleCache", "Failed to update index with new touch timestamp.");
            }
        } else {
            z = true;
        }
        C4575u m11139l = this.f17520d.m11129g(str).m11139l(c4575u, currentTimeMillis, z);
        m11066A(c4575u, m11139l);
        return m11139l;
    }

    /* renamed from: F */
    private static synchronized void m11061F(File file) {
        synchronized (C4573t.class) {
            f17517a.remove(file.getAbsoluteFile());
        }
    }

    /* renamed from: o */
    private void m11046o(C4575u c4575u) {
        this.f17520d.m11122n(c4575u.f17478a).m11150a(c4575u);
        this.f17526j += c4575u.f17480c;
        m11036y(c4575u);
    }

    /* renamed from: q */
    private static void m11044q(File file) {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String valueOf = String.valueOf(file);
        StringBuilder sb = new StringBuilder(valueOf.length() + 34);
        sb.append("Failed to create cache directory: ");
        sb.append(valueOf);
        String sb2 = sb.toString();
        C2485u.m17301c("SimpleCache", sb2);
        throw new AbstractC4547c.C4548a(sb2);
    }

    /* renamed from: r */
    private static long m11043r(File file) {
        long nextLong = new SecureRandom().nextLong();
        long abs = nextLong == Long.MIN_VALUE ? 0L : Math.abs(nextLong);
        String valueOf = String.valueOf(Long.toString(abs, 16));
        File file2 = new File(file, ".uid".length() != 0 ? valueOf.concat(".uid") : new String(valueOf));
        if (file2.createNewFile()) {
            return abs;
        }
        String valueOf2 = String.valueOf(file2);
        StringBuilder sb = new StringBuilder(valueOf2.length() + 27);
        sb.append("Failed to create UID file: ");
        sb.append(valueOf2);
        throw new IOException(sb.toString());
    }

    /* renamed from: s */
    private C4575u m11042s(String str, long j, long j2) {
        C4575u m11146e;
        C4562m m11129g = this.f17520d.m11129g(str);
        if (m11129g == null) {
            return C4575u.m11031g(str, j, j2);
        }
        while (true) {
            m11146e = m11129g.m11146e(j, j2);
            if (!m11146e.f17481d || m11146e.f17482e.length() == m11146e.f17480c) {
                break;
            }
            m11063D();
        }
        return m11146e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m11041t() {
        AbstractC4547c.C4548a c4548a;
        if (!this.f17518b.exists()) {
            try {
                m11044q(this.f17518b);
            } catch (AbstractC4547c.C4548a e) {
                this.f17528l = e;
                return;
            }
        }
        File[] listFiles = this.f17518b.listFiles();
        if (listFiles == null) {
            String valueOf = String.valueOf(this.f17518b);
            StringBuilder sb = new StringBuilder(valueOf.length() + 38);
            sb.append("Failed to list cache directory files: ");
            sb.append(valueOf);
            String sb2 = sb.toString();
            C2485u.m17301c("SimpleCache", sb2);
            c4548a = new AbstractC4547c.C4548a(sb2);
        } else {
            long m11038w = m11038w(listFiles);
            this.f17525i = m11038w;
            if (m11038w == -1) {
                try {
                    this.f17525i = m11043r(this.f17518b);
                } catch (IOException e2) {
                    String valueOf2 = String.valueOf(this.f17518b);
                    StringBuilder sb3 = new StringBuilder(valueOf2.length() + 28);
                    sb3.append("Failed to create cache UID: ");
                    sb3.append(valueOf2);
                    String sb4 = sb3.toString();
                    C2485u.m17300d("SimpleCache", sb4, e2);
                    c4548a = new AbstractC4547c.C4548a(sb4, e2);
                }
            }
            try {
                this.f17520d.m11121o(this.f17525i);
                C4558i c4558i = this.f17521e;
                if (c4558i != null) {
                    c4558i.m11159e(this.f17525i);
                    Map<String, C4557h> m11162b = this.f17521e.m11162b();
                    m11039v(this.f17518b, true, listFiles, m11162b);
                    this.f17521e.m11157g(m11162b.keySet());
                } else {
                    m11039v(this.f17518b, true, listFiles, null);
                }
                this.f17520d.m11117s();
                try {
                    this.f17520d.m11116t();
                    return;
                } catch (IOException e3) {
                    C2485u.m17300d("SimpleCache", "Storing index file failed", e3);
                    return;
                }
            } catch (IOException e4) {
                String valueOf3 = String.valueOf(this.f17518b);
                StringBuilder sb5 = new StringBuilder(valueOf3.length() + 36);
                sb5.append("Failed to initialize cache indices: ");
                sb5.append(valueOf3);
                String sb6 = sb5.toString();
                C2485u.m17300d("SimpleCache", sb6, e4);
                c4548a = new AbstractC4547c.C4548a(sb6, e4);
            }
        }
        this.f17528l = c4548a;
    }

    /* renamed from: u */
    public static synchronized boolean m11040u(File file) {
        boolean contains;
        synchronized (C4573t.class) {
            contains = f17517a.contains(file.getAbsoluteFile());
        }
        return contains;
    }

    /* renamed from: v */
    private void m11039v(File file, boolean z, File[] fileArr, Map<String, C4557h> map) {
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                m11039v(file2, false, file2.listFiles(), map);
            } else if (!z || (!C4564n.m11120p(name) && !name.endsWith(".uid"))) {
                long j = -1;
                long j2 = -9223372036854775807L;
                C4557h remove = map != null ? map.remove(name) : null;
                if (remove != null) {
                    j = remove.f17472a;
                    j2 = remove.f17473b;
                }
                C4575u m11033e = C4575u.m11033e(file2, j, j2, this.f17520d);
                if (m11033e != null) {
                    m11046o(m11033e);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* renamed from: w */
    private static long m11038w(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return m11065B(name);
                } catch (NumberFormatException unused) {
                    String valueOf = String.valueOf(file);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 20);
                    sb.append("Malformed UID file: ");
                    sb.append(valueOf);
                    C2485u.m17301c("SimpleCache", sb.toString());
                    file.delete();
                }
            }
        }
        return -1L;
    }

    /* renamed from: x */
    private static synchronized boolean m11037x(File file) {
        boolean add;
        synchronized (C4573t.class) {
            add = f17517a.add(file.getAbsoluteFile());
        }
        return add;
    }

    /* renamed from: y */
    private void m11036y(C4575u c4575u) {
        ArrayList<AbstractC4547c.AbstractC4549b> arrayList = this.f17522f.get(c4575u.f17478a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo11072d(this, c4575u);
            }
        }
        this.f17519c.mo11072d(this, c4575u);
    }

    /* renamed from: z */
    private void m11035z(C4561l c4561l) {
        ArrayList<AbstractC4547c.AbstractC4549b> arrayList = this.f17522f.get(c4561l.f17478a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo11074b(this, c4561l);
            }
        }
        this.f17519c.mo11074b(this, c4561l);
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: a */
    public synchronized File mo11060a(String str, long j, long j2) {
        C4562m m11129g;
        File file;
        C2445f.m17559f(!this.f17527k);
        m11045p();
        m11129g = this.f17520d.m11129g(str);
        C2445f.m17560e(m11129g);
        C2445f.m17559f(m11129g.m11143h(j, j2));
        if (!this.f17518b.exists()) {
            m11044q(this.f17518b);
            m11063D();
        }
        this.f17519c.mo11075a(this, str, j, j2);
        file = new File(this.f17518b, Integer.toString(this.f17523g.nextInt(10)));
        if (!file.exists()) {
            m11044q(file);
        }
        return C4575u.m11029i(file, m11129g.f17484a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: b */
    public synchronized AbstractC4569p mo11059b(String str) {
        C2445f.m17559f(!this.f17527k);
        return this.f17520d.m11126j(str);
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: c */
    public synchronized void mo11058c(String str, C4570q c4570q) {
        C2445f.m17559f(!this.f17527k);
        m11045p();
        this.f17520d.m11131e(str, c4570q);
        try {
            this.f17520d.m11116t();
        } catch (IOException e) {
            throw new AbstractC4547c.C4548a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: d */
    public synchronized void mo11057d(C4561l c4561l) {
        C2445f.m17559f(!this.f17527k);
        m11064C(c4561l);
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: e */
    public synchronized C4561l mo11056e(String str, long j, long j2) {
        C2445f.m17559f(!this.f17527k);
        m11045p();
        C4575u m11042s = m11042s(str, j, j2);
        if (m11042s.f17481d) {
            return m11062E(str, m11042s);
        } else if (!this.f17520d.m11122n(str).m11141j(j, m11042s.f17480c)) {
            return null;
        } else {
            return m11042s;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: f */
    public synchronized long mo11055f(String str, long j, long j2) {
        C4562m m11129g;
        C2445f.m17559f(!this.f17527k);
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        m11129g = this.f17520d.m11129g(str);
        return m11129g != null ? m11129g.m11148c(j, j2) : -j2;
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: g */
    public synchronized C4561l mo11054g(String str, long j, long j2) {
        C4561l mo11056e;
        C2445f.m17559f(!this.f17527k);
        m11045p();
        while (true) {
            mo11056e = mo11056e(str, j, j2);
            if (mo11056e == null) {
                wait();
            }
        }
        return mo11056e;
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: h */
    public synchronized Set<String> mo11053h() {
        C2445f.m17559f(!this.f17527k);
        return new HashSet(this.f17520d.m11124l());
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: i */
    public synchronized void mo11052i(File file, long j) {
        boolean z = true;
        C2445f.m17559f(!this.f17527k);
        if (!file.exists()) {
            return;
        }
        if (j == 0) {
            file.delete();
            return;
        }
        C4575u c4575u = (C4575u) C2445f.m17560e(C4575u.m11032f(file, j, this.f17520d));
        C4562m c4562m = (C4562m) C2445f.m17560e(this.f17520d.m11129g(c4575u.f17478a));
        C2445f.m17559f(c4562m.m11143h(c4575u.f17479b, c4575u.f17480c));
        long m11094a = C4568o.m11094a(c4562m.m11147d());
        if (m11094a != -1) {
            if (c4575u.f17479b + c4575u.f17480c > m11094a) {
                z = false;
            }
            C2445f.m17559f(z);
        }
        if (this.f17521e != null) {
            try {
                this.f17521e.m11156h(file.getName(), c4575u.f17480c, c4575u.f17483f);
            } catch (IOException e) {
                throw new AbstractC4547c.C4548a(e);
            }
        }
        m11046o(c4575u);
        try {
            this.f17520d.m11116t();
            notifyAll();
        } catch (IOException e2) {
            throw new AbstractC4547c.C4548a(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: j */
    public synchronized long mo11051j() {
        C2445f.m17559f(!this.f17527k);
        return this.f17526j;
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: k */
    public synchronized void mo11050k(C4561l c4561l) {
        C2445f.m17559f(!this.f17527k);
        C4562m c4562m = (C4562m) C2445f.m17560e(this.f17520d.m11129g(c4561l.f17478a));
        c4562m.m11138m(c4561l.f17479b);
        this.f17520d.m11119q(c4562m.f17485b);
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    /* renamed from: l */
    public synchronized NavigableSet<C4561l> mo11049l(String str) {
        TreeSet treeSet;
        C2445f.m17559f(!this.f17527k);
        C4562m m11129g = this.f17520d.m11129g(str);
        if (m11129g != null && !m11129g.m11144g()) {
            treeSet = new TreeSet((Collection) m11129g.m11145f());
        }
        treeSet = new TreeSet();
        return treeSet;
    }

    /* renamed from: p */
    public synchronized void m11045p() {
        AbstractC4547c.C4548a c4548a = this.f17528l;
        if (c4548a != null) {
            throw c4548a;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p323n0.AbstractC4547c
    public synchronized void release() {
        if (this.f17527k) {
            return;
        }
        this.f17522f.clear();
        m11063D();
        try {
            this.f17520d.m11116t();
            m11061F(this.f17518b);
        } catch (IOException e) {
            C2485u.m17300d("SimpleCache", "Storing index file failed", e);
            m11061F(this.f17518b);
        }
        this.f17527k = true;
    }
}

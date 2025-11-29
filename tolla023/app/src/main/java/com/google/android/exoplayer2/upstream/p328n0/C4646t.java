package com.google.android.exoplayer2.upstream.p328n0;

import android.os.ConditionVariable;
import com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c;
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
import p063c.p120j.p121a.p122a.p125d2.AbstractC1776b;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: com.google.android.exoplayer2.upstream.n0.t */
/* loaded from: classes.dex */
public final class C4646t implements AbstractC4620c {

    /* renamed from: a */
    private static final HashSet<File> f17690a = new HashSet<>();

    /* renamed from: b */
    private final File f17691b;

    /* renamed from: c */
    private final AbstractC4629g f17692c;

    /* renamed from: d */
    private final C4637n f17693d;

    /* renamed from: e */
    private final C4631i f17694e;

    /* renamed from: f */
    private final HashMap<String, ArrayList<AbstractC4620c.AbstractC4622b>> f17695f;

    /* renamed from: g */
    private final Random f17696g;

    /* renamed from: h */
    private final boolean f17697h;

    /* renamed from: i */
    private long f17698i;

    /* renamed from: j */
    private long f17699j;

    /* renamed from: k */
    private boolean f17700k;

    /* renamed from: l */
    private AbstractC4620c.C4621a f17701l;

    /* renamed from: com.google.android.exoplayer2.upstream.n0.t$a */
    /* loaded from: classes.dex */
    class C4647a extends Thread {

        /* renamed from: a */
        final /* synthetic */ ConditionVariable f17702a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4647a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f17702a = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (C4646t.this) {
                this.f17702a.open();
                C4646t.this.m11951t();
                C4646t.this.f17692c.mo11981e();
            }
        }
    }

    @Deprecated
    public C4646t(File file, AbstractC4629g abstractC4629g) {
        this(file, abstractC4629g, (byte[]) null, false);
    }

    public C4646t(File file, AbstractC4629g abstractC4629g, AbstractC1776b abstractC1776b, byte[] bArr, boolean z, boolean z2) {
        this(file, abstractC4629g, new C4637n(abstractC1776b, file, bArr, z, z2), (abstractC1776b == null || z2) ? null : new C4631i(abstractC1776b));
    }

    C4646t(File file, AbstractC4629g abstractC4629g, C4637n c4637n, C4631i c4631i) {
        if (!m11947x(file)) {
            String valueOf = String.valueOf(file);
            StringBuilder sb = new StringBuilder(valueOf.length() + 46);
            sb.append("Another SimpleCache instance uses the folder: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        this.f17691b = file;
        this.f17692c = abstractC4629g;
        this.f17693d = c4637n;
        this.f17694e = c4631i;
        this.f17695f = new HashMap<>();
        this.f17696g = new Random();
        this.f17697h = abstractC4629g.mo11980f();
        this.f17698i = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new C4647a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
        conditionVariable.block();
    }

    @Deprecated
    public C4646t(File file, AbstractC4629g abstractC4629g, byte[] bArr, boolean z) {
        this(file, abstractC4629g, null, bArr, z, true);
    }

    /* renamed from: A */
    private void m11976A(C4648u c4648u, C4634l c4634l) {
        ArrayList<AbstractC4620c.AbstractC4622b> arrayList = this.f17695f.get(c4648u.f17651a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo11983c(this, c4648u, c4634l);
            }
        }
        this.f17692c.mo11983c(this, c4648u, c4634l);
    }

    /* renamed from: B */
    private static long m11975B(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    /* renamed from: C */
    private void m11974C(C4634l c4634l) {
        C4635m m12039g = this.f17693d.m12039g(c4634l.f17651a);
        if (m12039g == null || !m12039g.m12050k(c4634l)) {
            return;
        }
        this.f17699j -= c4634l.f17653c;
        if (this.f17694e != null) {
            String name = c4634l.f17655e.getName();
            try {
                this.f17694e.m12068f(name);
            } catch (IOException unused) {
                String valueOf = String.valueOf(name);
                C2509u.m18303h("SimpleCache", valueOf.length() != 0 ? "Failed to remove file index entry for: ".concat(valueOf) : new String("Failed to remove file index entry for: "));
            }
        }
        this.f17693d.m12029q(m12039g.f17658b);
        m11945z(c4634l);
    }

    /* renamed from: D */
    private void m11973D() {
        ArrayList arrayList = new ArrayList();
        for (C4635m c4635m : this.f17693d.m12038h()) {
            Iterator<C4648u> it = c4635m.m12055f().iterator();
            while (it.hasNext()) {
                C4648u next = it.next();
                if (next.f17655e.length() != next.f17653c) {
                    arrayList.add(next);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m11974C((C4634l) arrayList.get(i));
        }
    }

    /* renamed from: E */
    private C4648u m11972E(String str, C4648u c4648u) {
        if (!this.f17697h) {
            return c4648u;
        }
        String name = ((File) C2469f.m18567e(c4648u.f17655e)).getName();
        long j = c4648u.f17653c;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        C4631i c4631i = this.f17694e;
        if (c4631i != null) {
            try {
                c4631i.m12066h(name, j, currentTimeMillis);
            } catch (IOException unused) {
                C2509u.m18303h("SimpleCache", "Failed to update index with new touch timestamp.");
            }
        } else {
            z = true;
        }
        C4648u m12049l = this.f17693d.m12039g(str).m12049l(c4648u, currentTimeMillis, z);
        m11976A(c4648u, m12049l);
        return m12049l;
    }

    /* renamed from: F */
    private static synchronized void m11971F(File file) {
        synchronized (C4646t.class) {
            f17690a.remove(file.getAbsoluteFile());
        }
    }

    /* renamed from: o */
    private void m11956o(C4648u c4648u) {
        this.f17693d.m12032n(c4648u.f17651a).m12060a(c4648u);
        this.f17699j += c4648u.f17653c;
        m11946y(c4648u);
    }

    /* renamed from: q */
    private static void m11954q(File file) {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String valueOf = String.valueOf(file);
        StringBuilder sb = new StringBuilder(valueOf.length() + 34);
        sb.append("Failed to create cache directory: ");
        sb.append(valueOf);
        String sb2 = sb.toString();
        C2509u.m18308c("SimpleCache", sb2);
        throw new AbstractC4620c.C4621a(sb2);
    }

    /* renamed from: r */
    private static long m11953r(File file) {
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
    private C4648u m11952s(String str, long j, long j2) {
        C4648u m12056e;
        C4635m m12039g = this.f17693d.m12039g(str);
        if (m12039g == null) {
            return C4648u.m11941g(str, j, j2);
        }
        while (true) {
            m12056e = m12039g.m12056e(j, j2);
            if (!m12056e.f17654d || m12056e.f17655e.length() == m12056e.f17653c) {
                break;
            }
            m11973D();
        }
        return m12056e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m11951t() {
        AbstractC4620c.C4621a c4621a;
        if (!this.f17691b.exists()) {
            try {
                m11954q(this.f17691b);
            } catch (AbstractC4620c.C4621a e) {
                this.f17701l = e;
                return;
            }
        }
        File[] listFiles = this.f17691b.listFiles();
        if (listFiles == null) {
            String valueOf = String.valueOf(this.f17691b);
            StringBuilder sb = new StringBuilder(valueOf.length() + 38);
            sb.append("Failed to list cache directory files: ");
            sb.append(valueOf);
            String sb2 = sb.toString();
            C2509u.m18308c("SimpleCache", sb2);
            c4621a = new AbstractC4620c.C4621a(sb2);
        } else {
            long m11948w = m11948w(listFiles);
            this.f17698i = m11948w;
            if (m11948w == -1) {
                try {
                    this.f17698i = m11953r(this.f17691b);
                } catch (IOException e2) {
                    String valueOf2 = String.valueOf(this.f17691b);
                    StringBuilder sb3 = new StringBuilder(valueOf2.length() + 28);
                    sb3.append("Failed to create cache UID: ");
                    sb3.append(valueOf2);
                    String sb4 = sb3.toString();
                    C2509u.m18307d("SimpleCache", sb4, e2);
                    c4621a = new AbstractC4620c.C4621a(sb4, e2);
                }
            }
            try {
                this.f17693d.m12031o(this.f17698i);
                C4631i c4631i = this.f17694e;
                if (c4631i != null) {
                    c4631i.m12069e(this.f17698i);
                    Map<String, C4630h> m12072b = this.f17694e.m12072b();
                    m11949v(this.f17691b, true, listFiles, m12072b);
                    this.f17694e.m12067g(m12072b.keySet());
                } else {
                    m11949v(this.f17691b, true, listFiles, null);
                }
                this.f17693d.m12027s();
                try {
                    this.f17693d.m12026t();
                    return;
                } catch (IOException e3) {
                    C2509u.m18307d("SimpleCache", "Storing index file failed", e3);
                    return;
                }
            } catch (IOException e4) {
                String valueOf3 = String.valueOf(this.f17691b);
                StringBuilder sb5 = new StringBuilder(valueOf3.length() + 36);
                sb5.append("Failed to initialize cache indices: ");
                sb5.append(valueOf3);
                String sb6 = sb5.toString();
                C2509u.m18307d("SimpleCache", sb6, e4);
                c4621a = new AbstractC4620c.C4621a(sb6, e4);
            }
        }
        this.f17701l = c4621a;
    }

    /* renamed from: u */
    public static synchronized boolean m11950u(File file) {
        boolean contains;
        synchronized (C4646t.class) {
            contains = f17690a.contains(file.getAbsoluteFile());
        }
        return contains;
    }

    /* renamed from: v */
    private void m11949v(File file, boolean z, File[] fileArr, Map<String, C4630h> map) {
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
                m11949v(file2, false, file2.listFiles(), map);
            } else if (!z || (!C4637n.m12030p(name) && !name.endsWith(".uid"))) {
                long j = -1;
                long j2 = -9223372036854775807L;
                C4630h remove = map != null ? map.remove(name) : null;
                if (remove != null) {
                    j = remove.f17645a;
                    j2 = remove.f17646b;
                }
                C4648u m11943e = C4648u.m11943e(file2, j, j2, this.f17693d);
                if (m11943e != null) {
                    m11956o(m11943e);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* renamed from: w */
    private static long m11948w(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return m11975B(name);
                } catch (NumberFormatException unused) {
                    String valueOf = String.valueOf(file);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 20);
                    sb.append("Malformed UID file: ");
                    sb.append(valueOf);
                    C2509u.m18308c("SimpleCache", sb.toString());
                    file.delete();
                }
            }
        }
        return -1L;
    }

    /* renamed from: x */
    private static synchronized boolean m11947x(File file) {
        boolean add;
        synchronized (C4646t.class) {
            add = f17690a.add(file.getAbsoluteFile());
        }
        return add;
    }

    /* renamed from: y */
    private void m11946y(C4648u c4648u) {
        ArrayList<AbstractC4620c.AbstractC4622b> arrayList = this.f17695f.get(c4648u.f17651a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo11982d(this, c4648u);
            }
        }
        this.f17692c.mo11982d(this, c4648u);
    }

    /* renamed from: z */
    private void m11945z(C4634l c4634l) {
        ArrayList<AbstractC4620c.AbstractC4622b> arrayList = this.f17695f.get(c4634l.f17651a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo11984b(this, c4634l);
            }
        }
        this.f17692c.mo11984b(this, c4634l);
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: a */
    public synchronized File mo11970a(String str, long j, long j2) {
        C4635m m12039g;
        File file;
        C2469f.m18566f(!this.f17700k);
        m11955p();
        m12039g = this.f17693d.m12039g(str);
        C2469f.m18567e(m12039g);
        C2469f.m18566f(m12039g.m12053h(j, j2));
        if (!this.f17691b.exists()) {
            m11954q(this.f17691b);
            m11973D();
        }
        this.f17692c.mo11985a(this, str, j, j2);
        file = new File(this.f17691b, Integer.toString(this.f17696g.nextInt(10)));
        if (!file.exists()) {
            m11954q(file);
        }
        return C4648u.m11939i(file, m12039g.f17657a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: b */
    public synchronized AbstractC4642p mo11969b(String str) {
        C2469f.m18566f(!this.f17700k);
        return this.f17693d.m12036j(str);
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: c */
    public synchronized void mo11968c(String str, C4643q c4643q) {
        C2469f.m18566f(!this.f17700k);
        m11955p();
        this.f17693d.m12041e(str, c4643q);
        try {
            this.f17693d.m12026t();
        } catch (IOException e) {
            throw new AbstractC4620c.C4621a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: d */
    public synchronized void mo11967d(C4634l c4634l) {
        C2469f.m18566f(!this.f17700k);
        m11974C(c4634l);
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: e */
    public synchronized C4634l mo11966e(String str, long j, long j2) {
        C2469f.m18566f(!this.f17700k);
        m11955p();
        C4648u m11952s = m11952s(str, j, j2);
        if (m11952s.f17654d) {
            return m11972E(str, m11952s);
        } else if (!this.f17693d.m12032n(str).m12051j(j, m11952s.f17653c)) {
            return null;
        } else {
            return m11952s;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: f */
    public synchronized long mo11965f(String str, long j, long j2) {
        C4635m m12039g;
        C2469f.m18566f(!this.f17700k);
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        m12039g = this.f17693d.m12039g(str);
        return m12039g != null ? m12039g.m12058c(j, j2) : -j2;
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: g */
    public synchronized C4634l mo11964g(String str, long j, long j2) {
        C4634l mo11966e;
        C2469f.m18566f(!this.f17700k);
        m11955p();
        while (true) {
            mo11966e = mo11966e(str, j, j2);
            if (mo11966e == null) {
                wait();
            }
        }
        return mo11966e;
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: h */
    public synchronized Set<String> mo11963h() {
        C2469f.m18566f(!this.f17700k);
        return new HashSet(this.f17693d.m12034l());
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: i */
    public synchronized void mo11962i(File file, long j) {
        boolean z = true;
        C2469f.m18566f(!this.f17700k);
        if (!file.exists()) {
            return;
        }
        if (j == 0) {
            file.delete();
            return;
        }
        C4648u c4648u = (C4648u) C2469f.m18567e(C4648u.m11942f(file, j, this.f17693d));
        C4635m c4635m = (C4635m) C2469f.m18567e(this.f17693d.m12039g(c4648u.f17651a));
        C2469f.m18566f(c4635m.m12053h(c4648u.f17652b, c4648u.f17653c));
        long m12004a = C4641o.m12004a(c4635m.m12057d());
        if (m12004a != -1) {
            if (c4648u.f17652b + c4648u.f17653c > m12004a) {
                z = false;
            }
            C2469f.m18566f(z);
        }
        if (this.f17694e != null) {
            try {
                this.f17694e.m12066h(file.getName(), c4648u.f17653c, c4648u.f17656f);
            } catch (IOException e) {
                throw new AbstractC4620c.C4621a(e);
            }
        }
        m11956o(c4648u);
        try {
            this.f17693d.m12026t();
            notifyAll();
        } catch (IOException e2) {
            throw new AbstractC4620c.C4621a(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: j */
    public synchronized long mo11961j() {
        C2469f.m18566f(!this.f17700k);
        return this.f17699j;
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: k */
    public synchronized void mo11960k(C4634l c4634l) {
        C2469f.m18566f(!this.f17700k);
        C4635m c4635m = (C4635m) C2469f.m18567e(this.f17693d.m12039g(c4634l.f17651a));
        c4635m.m12048m(c4634l.f17652b);
        this.f17693d.m12029q(c4635m.f17658b);
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    /* renamed from: l */
    public synchronized NavigableSet<C4634l> mo11959l(String str) {
        TreeSet treeSet;
        C2469f.m18566f(!this.f17700k);
        C4635m m12039g = this.f17693d.m12039g(str);
        if (m12039g != null && !m12039g.m12054g()) {
            treeSet = new TreeSet((Collection) m12039g.m12055f());
        }
        treeSet = new TreeSet();
        return treeSet;
    }

    /* renamed from: p */
    public synchronized void m11955p() {
        AbstractC4620c.C4621a c4621a = this.f17701l;
        if (c4621a != null) {
            throw c4621a;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p328n0.AbstractC4620c
    public synchronized void release() {
        if (this.f17700k) {
            return;
        }
        this.f17695f.clear();
        m11973D();
        try {
            this.f17693d.m12026t();
            m11971F(this.f17691b);
        } catch (IOException e) {
            C2509u.m18307d("SimpleCache", "Storing index file failed", e);
            m11971F(this.f17691b);
        }
        this.f17700k = true;
    }
}

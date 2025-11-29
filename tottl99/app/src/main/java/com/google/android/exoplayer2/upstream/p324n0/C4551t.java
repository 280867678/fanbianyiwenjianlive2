package com.google.android.exoplayer2.upstream.p324n0;

import android.os.ConditionVariable;
import com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c;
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
import p063c.p118i.p119a.p120a.p123d2.AbstractC1734b;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: com.google.android.exoplayer2.upstream.n0.t */
/* loaded from: classes.dex */
public final class C4551t implements AbstractC4525c {

    /* renamed from: a */
    private static final HashSet<File> f17504a = new HashSet<>();

    /* renamed from: b */
    private final File f17505b;

    /* renamed from: c */
    private final AbstractC4534g f17506c;

    /* renamed from: d */
    private final C4542n f17507d;

    /* renamed from: e */
    private final C4536i f17508e;

    /* renamed from: f */
    private final HashMap<String, ArrayList<AbstractC4525c.AbstractC4527b>> f17509f;

    /* renamed from: g */
    private final Random f17510g;

    /* renamed from: h */
    private final boolean f17511h;

    /* renamed from: i */
    private long f17512i;

    /* renamed from: j */
    private long f17513j;

    /* renamed from: k */
    private boolean f17514k;

    /* renamed from: l */
    private AbstractC4525c.C4526a f17515l;

    /* renamed from: com.google.android.exoplayer2.upstream.n0.t$a */
    /* loaded from: classes.dex */
    class C4552a extends Thread {

        /* renamed from: a */
        final /* synthetic */ ConditionVariable f17516a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4552a(String str, ConditionVariable conditionVariable) {
            super(str);
            this.f17516a = conditionVariable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (C4551t.this) {
                this.f17516a.open();
                C4551t.this.m19711t();
                C4551t.this.f17506c.mo15792e();
            }
        }
    }

    @Deprecated
    public C4551t(File file, AbstractC4534g abstractC4534g) {
        this(file, abstractC4534g, (byte[]) null, false);
    }

    public C4551t(File file, AbstractC4534g abstractC4534g, AbstractC1734b abstractC1734b, byte[] bArr, boolean z, boolean z2) {
        this(file, abstractC4534g, new C4542n(abstractC1734b, file, bArr, z, z2), (abstractC1734b == null || z2) ? null : new C4536i(abstractC1734b));
    }

    C4551t(File file, AbstractC4534g abstractC4534g, C4542n c4542n, C4536i c4536i) {
        if (!m19715x(file)) {
            String valueOf = String.valueOf(file);
            StringBuilder sb = new StringBuilder(valueOf.length() + 46);
            sb.append("Another SimpleCache instance uses the folder: ");
            sb.append(valueOf);
            throw new IllegalStateException(sb.toString());
        }
        this.f17505b = file;
        this.f17506c = abstractC4534g;
        this.f17507d = c4542n;
        this.f17508e = c4536i;
        this.f17509f = new HashMap<>();
        this.f17510g = new Random();
        this.f17511h = abstractC4534g.mo15793f();
        this.f17512i = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new C4552a("ExoPlayer:SimpleCacheInit", conditionVariable).start();
        conditionVariable.block();
    }

    @Deprecated
    public C4551t(File file, AbstractC4534g abstractC4534g, byte[] bArr, boolean z) {
        this(file, abstractC4534g, null, bArr, z, true);
    }

    /* renamed from: A */
    private void m19699A(C4553u c4553u, C4539l c4539l) {
        ArrayList<AbstractC4525c.AbstractC4527b> arrayList = this.f17509f.get(c4553u.f17465a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo15785c(this, c4553u, c4539l);
            }
        }
        this.f17506c.mo15785c(this, c4553u, c4539l);
    }

    /* renamed from: B */
    private static long m19700B(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    /* renamed from: C */
    private void m19701C(C4539l c4539l) {
        C4540m mo15823g = this.f17507d.mo15823g(c4539l.f17465a);
        if (mo15823g == null || !mo15823g.mo15816k(c4539l)) {
            return;
        }
        this.f17513j -= c4539l.f17467c;
        if (this.f17508e != null) {
            String name = c4539l.f17469e.getName();
            try {
                this.f17508e.mo15796f(name);
            } catch (IOException unused) {
                String valueOf = String.valueOf(name);
                C2467u.m12054h("SimpleCache", valueOf.length() != 0 ? "Failed to remove file index entry for: ".concat(valueOf) : new String("Failed to remove file index entry for: "));
            }
        }
        this.f17507d.mo15830q(mo15823g.f17472b);
        m19717z(c4539l);
    }

    /* renamed from: D */
    private void m19702D() {
        ArrayList arrayList = new ArrayList();
        for (C4540m c4540m : this.f17507d.mo15824h()) {
            Iterator<C4553u> it = c4540m.mo15810f().iterator();
            while (it.hasNext()) {
                C4553u next = it.next();
                if (next.f17469e.length() != next.f17467c) {
                    arrayList.add(next);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            m19701C((C4539l) arrayList.get(i));
        }
    }

    /* renamed from: E */
    private C4553u m19703E(String str, C4553u c4553u) {
        if (!this.f17511h) {
            return c4553u;
        }
        String name = ((File) C2427f.m11766e(c4553u.f17469e)).getName();
        long j = c4553u.f17467c;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        C4536i c4536i = this.f17508e;
        if (c4536i != null) {
            try {
                c4536i.mo15798h(name, j, currentTimeMillis);
            } catch (IOException unused) {
                C2467u.m12054h("SimpleCache", "Failed to update index with new touch timestamp.");
            }
        } else {
            z = true;
        }
        C4553u mo15817l = this.f17507d.mo15823g(str).mo15817l(c4553u, currentTimeMillis, z);
        m19699A(c4553u, mo15817l);
        return mo15817l;
    }

    /* renamed from: F */
    private static synchronized void m19704F(File file) {
        synchronized (C4551t.class) {
            f17504a.remove(file.getAbsoluteFile());
        }
    }

    /* renamed from: o */
    private void m19707o(C4553u c4553u) {
        this.f17507d.mo15828n(c4553u.f17465a).mo15804a(c4553u);
        this.f17513j += c4553u.f17467c;
        m19716y(c4553u);
    }

    /* renamed from: q */
    private static void m19708q(File file) {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String valueOf = String.valueOf(file);
        StringBuilder sb = new StringBuilder(valueOf.length() + 34);
        sb.append("Failed to create cache directory: ");
        sb.append(valueOf);
        String sb2 = sb.toString();
        C2467u.m12049c("SimpleCache", sb2);
        throw new AbstractC4525c.C4526a(sb2);
    }

    /* renamed from: r */
    private static long m19709r(File file) {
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
    private C4553u m19710s(String str, long j, long j2) {
        C4553u mo15808e;
        C4540m mo15823g = this.f17507d.mo15823g(str);
        if (mo15823g == null) {
            return C4553u.m19733g(str, j, j2);
        }
        while (true) {
            mo15808e = mo15823g.mo15808e(j, j2);
            if (!mo15808e.f17468d || mo15808e.f17469e.length() == mo15808e.f17467c) {
                break;
            }
            m19702D();
        }
        return mo15808e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void m19711t() {
        AbstractC4525c.C4526a c4526a;
        if (!this.f17505b.exists()) {
            try {
                m19708q(this.f17505b);
            } catch (AbstractC4525c.C4526a e) {
                this.f17515l = e;
                return;
            }
        }
        File[] listFiles = this.f17505b.listFiles();
        if (listFiles == null) {
            String valueOf = String.valueOf(this.f17505b);
            StringBuilder sb = new StringBuilder(valueOf.length() + 38);
            sb.append("Failed to list cache directory files: ");
            sb.append(valueOf);
            String sb2 = sb.toString();
            C2467u.m12049c("SimpleCache", sb2);
            c4526a = new AbstractC4525c.C4526a(sb2);
        } else {
            long m19714w = m19714w(listFiles);
            this.f17512i = m19714w;
            if (m19714w == -1) {
                try {
                    this.f17512i = m19709r(this.f17505b);
                } catch (IOException e2) {
                    String valueOf2 = String.valueOf(this.f17505b);
                    StringBuilder sb3 = new StringBuilder(valueOf2.length() + 28);
                    sb3.append("Failed to create cache UID: ");
                    sb3.append(valueOf2);
                    String sb4 = sb3.toString();
                    C2467u.m12050d("SimpleCache", sb4, e2);
                    c4526a = new AbstractC4525c.C4526a(sb4, e2);
                }
            }
            try {
                this.f17507d.mo15829o(this.f17512i);
                C4536i c4536i = this.f17508e;
                if (c4536i != null) {
                    c4536i.mo15795e(this.f17512i);
                    Map<String, C4535h> mo15794b = this.f17508e.mo15794b();
                    m19713v(this.f17505b, true, listFiles, mo15794b);
                    this.f17508e.mo15797g(mo15794b.keySet());
                } else {
                    m19713v(this.f17505b, true, listFiles, null);
                }
                this.f17507d.mo15831s();
                try {
                    this.f17507d.mo15832t();
                    return;
                } catch (IOException e3) {
                    C2467u.m12050d("SimpleCache", "Storing index file failed", e3);
                    return;
                }
            } catch (IOException e4) {
                String valueOf3 = String.valueOf(this.f17505b);
                StringBuilder sb5 = new StringBuilder(valueOf3.length() + 36);
                sb5.append("Failed to initialize cache indices: ");
                sb5.append(valueOf3);
                String sb6 = sb5.toString();
                C2467u.m12050d("SimpleCache", sb6, e4);
                c4526a = new AbstractC4525c.C4526a(sb6, e4);
            }
        }
        this.f17515l = c4526a;
    }

    /* renamed from: u */
    public static synchronized boolean m19712u(File file) {
        boolean contains;
        synchronized (C4551t.class) {
            contains = f17504a.contains(file.getAbsoluteFile());
        }
        return contains;
    }

    /* renamed from: v */
    private void m19713v(File file, boolean z, File[] fileArr, Map<String, C4535h> map) {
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
                m19713v(file2, false, file2.listFiles(), map);
            } else if (!z || (!C4542n.m19618p(name) && !name.endsWith(".uid"))) {
                long j = -1;
                long j2 = -9223372036854775807L;
                C4535h remove = map != null ? map.remove(name) : null;
                if (remove != null) {
                    j = remove.f17459a;
                    j2 = remove.f17460b;
                }
                C4553u m19731e = C4553u.m19731e(file2, j, j2, this.f17507d);
                if (m19731e != null) {
                    m19707o(m19731e);
                } else {
                    file2.delete();
                }
            }
        }
    }

    /* renamed from: w */
    private static long m19714w(File[] fileArr) {
        int length = fileArr.length;
        for (int i = 0; i < length; i++) {
            File file = fileArr[i];
            String name = file.getName();
            if (name.endsWith(".uid")) {
                try {
                    return m19700B(name);
                } catch (NumberFormatException unused) {
                    String valueOf = String.valueOf(file);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 20);
                    sb.append("Malformed UID file: ");
                    sb.append(valueOf);
                    C2467u.m12049c("SimpleCache", sb.toString());
                    file.delete();
                }
            }
        }
        return -1L;
    }

    /* renamed from: x */
    private static synchronized boolean m19715x(File file) {
        boolean add;
        synchronized (C4551t.class) {
            add = f17504a.add(file.getAbsoluteFile());
        }
        return add;
    }

    /* renamed from: y */
    private void m19716y(C4553u c4553u) {
        ArrayList<AbstractC4525c.AbstractC4527b> arrayList = this.f17509f.get(c4553u.f17465a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo15786d(this, c4553u);
            }
        }
        this.f17506c.mo15786d(this, c4553u);
    }

    /* renamed from: z */
    private void m19717z(C4539l c4539l) {
        ArrayList<AbstractC4525c.AbstractC4527b> arrayList = this.f17509f.get(c4539l.f17465a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).mo15784b(this, c4539l);
            }
        }
        this.f17506c.mo15784b(this, c4539l);
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: a */
    public synchronized File mo15771a(String str, long j, long j2) {
        C4540m mo15823g;
        File file;
        C2427f.m11767f(!this.f17514k);
        mo15852p();
        mo15823g = this.f17507d.mo15823g(str);
        C2427f.m11766e(mo15823g);
        C2427f.m11767f(mo15823g.mo15812h(j, j2));
        if (!this.f17505b.exists()) {
            m19708q(this.f17505b);
            m19702D();
        }
        this.f17506c.mo15791a(this, str, j, j2);
        file = new File(this.f17505b, Integer.toString(this.f17510g.nextInt(10)));
        if (!file.exists()) {
            m19708q(file);
        }
        return C4553u.m19735i(file, mo15823g.f17471a, j, System.currentTimeMillis());
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: b */
    public synchronized AbstractC4547p mo15772b(String str) {
        C2427f.m11767f(!this.f17514k);
        return this.f17507d.mo15825j(str);
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: c */
    public synchronized void mo15773c(String str, C4548q c4548q) {
        C2427f.m11767f(!this.f17514k);
        mo15852p();
        this.f17507d.mo15821e(str, c4548q);
        try {
            this.f17507d.mo15832t();
        } catch (IOException e) {
            throw new AbstractC4525c.C4526a(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: d */
    public synchronized void mo15774d(C4539l c4539l) {
        C2427f.m11767f(!this.f17514k);
        m19701C(c4539l);
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: e */
    public synchronized C4539l mo15775e(String str, long j, long j2) {
        C2427f.m11767f(!this.f17514k);
        mo15852p();
        C4553u m19710s = m19710s(str, j, j2);
        if (m19710s.f17468d) {
            return m19703E(str, m19710s);
        } else if (!this.f17507d.mo15828n(str).mo15815j(j, m19710s.f17467c)) {
            return null;
        } else {
            return m19710s;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: f */
    public synchronized long mo15776f(String str, long j, long j2) {
        C4540m mo15823g;
        C2427f.m11767f(!this.f17514k);
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        mo15823g = this.f17507d.mo15823g(str);
        return mo15823g != null ? mo15823g.mo15806c(j, j2) : -j2;
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: g */
    public synchronized C4539l mo15777g(String str, long j, long j2) {
        C4539l mo15775e;
        C2427f.m11767f(!this.f17514k);
        mo15852p();
        while (true) {
            mo15775e = mo15775e(str, j, j2);
            if (mo15775e == null) {
                wait();
            }
        }
        return mo15775e;
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: h */
    public synchronized Set<String> mo15778h() {
        C2427f.m11767f(!this.f17514k);
        return new HashSet(this.f17507d.mo15827l());
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: i */
    public synchronized void mo15779i(File file, long j) {
        boolean z = true;
        C2427f.m11767f(!this.f17514k);
        if (!file.exists()) {
            return;
        }
        if (j == 0) {
            file.delete();
            return;
        }
        C4553u c4553u = (C4553u) C2427f.m11766e(C4553u.m19732f(file, j, this.f17507d));
        C4540m c4540m = (C4540m) C2427f.m11766e(this.f17507d.mo15823g(c4553u.f17465a));
        C2427f.m11767f(c4540m.mo15812h(c4553u.f17466b, c4553u.f17467c));
        long m19669a = C4546o.m19669a(c4540m.mo15807d());
        if (m19669a != -1) {
            if (c4553u.f17466b + c4553u.f17467c > m19669a) {
                z = false;
            }
            C2427f.m11767f(z);
        }
        if (this.f17508e != null) {
            try {
                this.f17508e.mo15798h(file.getName(), c4553u.f17467c, c4553u.f17470f);
            } catch (IOException e) {
                throw new AbstractC4525c.C4526a(e);
            }
        }
        m19707o(c4553u);
        try {
            this.f17507d.mo15832t();
            notifyAll();
        } catch (IOException e2) {
            throw new AbstractC4525c.C4526a(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: j */
    public synchronized long mo15780j() {
        C2427f.m11767f(!this.f17514k);
        return this.f17513j;
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: k */
    public synchronized void mo15781k(C4539l c4539l) {
        C2427f.m11767f(!this.f17514k);
        C4540m c4540m = (C4540m) C2427f.m11766e(this.f17507d.mo15823g(c4539l.f17465a));
        c4540m.mo15818m(c4539l.f17466b);
        this.f17507d.mo15830q(c4540m.f17472b);
        notifyAll();
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    /* renamed from: l */
    public synchronized NavigableSet<C4539l> mo15782l(String str) {
        TreeSet treeSet;
        C2427f.m11767f(!this.f17514k);
        C4540m mo15823g = this.f17507d.mo15823g(str);
        if (mo15823g != null && !mo15823g.mo15811g()) {
            treeSet = new TreeSet((Collection) mo15823g.mo15810f());
        }
        treeSet = new TreeSet();
        return treeSet;
    }

    /* renamed from: p */
    public synchronized void mo15852p() {
        AbstractC4525c.C4526a c4526a = this.f17515l;
        if (c4526a != null) {
            throw c4526a;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.p324n0.AbstractC4525c
    public synchronized void release() {
        if (this.f17514k) {
            return;
        }
        this.f17509f.clear();
        m19702D();
        try {
            this.f17507d.mo15832t();
            m19704F(this.f17505b);
        } catch (IOException e) {
            C2467u.m12050d("SimpleCache", "Storing index file failed", e);
            m19704F(this.f17505b);
        }
        this.f17514k = true;
    }
}

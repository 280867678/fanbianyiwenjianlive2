package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import com.google.android.exoplayer2.offline.AbstractC6328g;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.cache.C6755b;
import com.google.android.exoplayer2.upstream.cache.C6762f;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.exoplayer2.offline.m */
/* loaded from: classes4.dex */
public abstract class AbstractC6336m<M extends AbstractC6328g<M, K>, K> implements AbstractC6326e {

    /* renamed from: a */
    private static final int f19795a = 131072;

    /* renamed from: b */
    private final Uri f19796b;

    /* renamed from: c */
    private final PriorityTaskManager f19797c;

    /* renamed from: d */
    private final Cache f19798d;

    /* renamed from: e */
    private final C6755b f19799e;

    /* renamed from: f */
    private final C6755b f19800f;

    /* renamed from: g */
    private final ArrayList<K> f19801g;

    /* renamed from: j */
    private volatile int f19804j;

    /* renamed from: k */
    private volatile long f19805k;

    /* renamed from: i */
    private volatile int f19803i = -1;

    /* renamed from: h */
    private final AtomicBoolean f19802h = new AtomicBoolean();

    /* renamed from: a */
    protected abstract M mo48953a(AbstractC6782h hVar, Uri uri) throws IOException;

    /* renamed from: a */
    protected abstract List<C6337a> mo48952a(AbstractC6782h hVar, M m, boolean z) throws InterruptedException, IOException;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.exoplayer2.offline.m$a */
    /* loaded from: classes4.dex */
    public static class C6337a implements Comparable<C6337a> {

        /* renamed from: a */
        public final long f19806a;

        /* renamed from: b */
        public final C6785j f19807b;

        public C6337a(long j, C6785j jVar) {
            this.f19806a = j;
            this.f19807b = jVar;
        }

        /* renamed from: a */
        public int compareTo(@AbstractC0208af C6337a aVar) {
            long j = this.f19806a - aVar.f19806a;
            if (j == 0) {
                return 0;
            }
            return j < 0 ? -1 : 1;
        }
    }

    public AbstractC6336m(Uri uri, List<K> list, C6327f fVar) {
        this.f19796b = uri;
        this.f19801g = new ArrayList<>(list);
        this.f19798d = fVar.m49743a();
        this.f19799e = fVar.m49742a(false);
        this.f19800f = fVar.m49742a(true);
        this.f19797c = fVar.m49741b();
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6326e
    /* renamed from: a */
    public final void mo49733a() throws IOException, InterruptedException {
        this.f19797c.m47835a(-1000);
        try {
            List<C6337a> f = m49727f();
            Collections.sort(f);
            byte[] bArr = new byte[131072];
            C6762f.C6763a aVar = new C6762f.C6763a();
            for (int i = 0; i < f.size(); i++) {
                C6762f.m48027a(f.get(i).f19807b, this.f19798d, this.f19799e, bArr, this.f19797c, -1000, aVar, this.f19802h, true);
                this.f19804j++;
                this.f19805k += aVar.f22275b;
            }
        } finally {
            this.f19797c.m47831e(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6326e
    /* renamed from: b */
    public void mo49731b() {
        this.f19802h.set(true);
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6326e
    /* renamed from: c */
    public final long mo49730c() {
        return this.f19805k;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6326e
    /* renamed from: d */
    public final float mo49729d() {
        int i = this.f19803i;
        int i2 = this.f19804j;
        if (i == -1 || i2 == -1) {
            return -1.0f;
        }
        if (i == 0) {
            return 100.0f;
        }
        return (i2 * 100.0f) / i;
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6326e
    /* renamed from: e */
    public final void mo49728e() throws InterruptedException {
        try {
            List<C6337a> a = mo48952a(this.f19800f, mo48953a(this.f19800f, this.f19796b), true);
            for (int i = 0; i < a.size(); i++) {
                m49732a(a.get(i).f19807b.f22351c);
            }
        } catch (IOException unused) {
        } catch (Throwable th) {
            m49732a(this.f19796b);
            throw th;
        }
        m49732a(this.f19796b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    private List<C6337a> m49727f() throws IOException, InterruptedException {
        AbstractC6328g a = mo48953a(this.f19799e, this.f19796b);
        if (!this.f19801g.isEmpty()) {
            a = (AbstractC6328g) a.mo48885a(this.f19801g);
        }
        List<C6337a> a2 = mo48952a(this.f19799e, a, false);
        C6762f.C6763a aVar = new C6762f.C6763a();
        this.f19803i = a2.size();
        this.f19804j = 0;
        this.f19805k = 0L;
        for (int size = a2.size() - 1; size >= 0; size--) {
            C6762f.m48026a(a2.get(size).f19807b, this.f19798d, aVar);
            this.f19805k += aVar.f22274a;
            if (aVar.f22274a == aVar.f22276c) {
                this.f19804j++;
                a2.remove(size);
            }
        }
        return a2;
    }

    /* renamed from: a */
    private void m49732a(Uri uri) {
        C6762f.m48030a(this.f19798d, C6762f.m48031a(uri));
    }
}

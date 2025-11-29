package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.cache.C6755b;
import com.google.android.exoplayer2.upstream.cache.C6762f;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.exoplayer2.offline.k */
/* loaded from: classes4.dex */
public final class C6333k implements AbstractC6326e {

    /* renamed from: a */
    private static final int f19787a = 131072;

    /* renamed from: b */
    private final C6785j f19788b;

    /* renamed from: c */
    private final Cache f19789c;

    /* renamed from: d */
    private final C6755b f19790d;

    /* renamed from: e */
    private final PriorityTaskManager f19791e;

    /* renamed from: f */
    private final C6762f.C6763a f19792f = new C6762f.C6763a();

    /* renamed from: g */
    private final AtomicBoolean f19793g = new AtomicBoolean();

    public C6333k(Uri uri, String str, C6327f fVar) {
        this.f19788b = new C6785j(uri, 0L, -1L, str, 0);
        this.f19789c = fVar.m49743a();
        this.f19790d = fVar.m49742a(false);
        this.f19791e = fVar.m49741b();
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6326e
    /* renamed from: a */
    public void mo49733a() throws InterruptedException, IOException {
        this.f19791e.m47835a(-1000);
        try {
            C6762f.m48027a(this.f19788b, this.f19789c, this.f19790d, new byte[131072], this.f19791e, -1000, this.f19792f, this.f19793g, true);
        } finally {
            this.f19791e.m47831e(-1000);
        }
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6326e
    /* renamed from: b */
    public void mo49731b() {
        this.f19793g.set(true);
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6326e
    /* renamed from: c */
    public long mo49730c() {
        return this.f19792f.m48024a();
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6326e
    /* renamed from: d */
    public float mo49729d() {
        long j = this.f19792f.f22276c;
        if (j == -1) {
            return -1.0f;
        }
        return (((float) this.f19792f.m48024a()) * 100.0f) / ((float) j);
    }

    @Override // com.google.android.exoplayer2.offline.AbstractC6326e
    /* renamed from: e */
    public void mo49728e() {
        C6762f.m48030a(this.f19789c, C6762f.m48029a(this.f19788b));
    }
}

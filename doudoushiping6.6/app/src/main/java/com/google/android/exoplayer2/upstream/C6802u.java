package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.u */
/* loaded from: classes4.dex */
public final class C6802u implements AbstractC6782h {

    /* renamed from: a */
    private final AbstractC6782h f22445a;

    /* renamed from: b */
    private final PriorityTaskManager f22446b;

    /* renamed from: c */
    private final int f22447c;

    public C6802u(AbstractC6782h hVar, PriorityTaskManager priorityTaskManager, int i) {
        this.f22445a = (AbstractC6782h) C6808a.m47828a(hVar);
        this.f22446b = (PriorityTaskManager) C6808a.m47828a(priorityTaskManager);
        this.f22447c = i;
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws IOException {
        this.f22446b.m47832d(this.f22447c);
        return this.f22445a.mo47849a(jVar);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws IOException {
        this.f22446b.m47832d(this.f22447c);
        return this.f22445a.mo47848a(bArr, i, i2);
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    @AbstractC0209ag
    /* renamed from: b */
    public Uri mo47847b() {
        return this.f22445a.mo47847b();
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws IOException {
        this.f22445a.mo47850a();
    }
}

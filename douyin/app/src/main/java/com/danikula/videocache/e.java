package com.danikula.videocache;

import com.danikula.videocache.t.a;
import com.danikula.videocache.t.c;
import com.danikula.videocache.u.b;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Config.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public final File f4330a;

    /* renamed from: b  reason: collision with root package name */
    public final c f4331b;

    /* renamed from: c  reason: collision with root package name */
    public final a f4332c;

    /* renamed from: d  reason: collision with root package name */
    public final com.danikula.videocache.v.c f4333d;
    public final b e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(File file, c cVar, a aVar, com.danikula.videocache.v.c cVar2, b bVar) {
        this.f4330a = file;
        this.f4331b = cVar;
        this.f4332c = aVar;
        this.f4333d = cVar2;
        this.e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File a(String str) {
        return new File(this.f4330a, this.f4331b.a(str));
    }
}

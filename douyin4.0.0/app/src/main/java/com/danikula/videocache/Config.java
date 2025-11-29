package com.danikula.videocache;

import com.danikula.videocache.p171a.DiskUsage;
import com.danikula.videocache.p171a.FileNameGenerator;
import com.danikula.videocache.p172b.HeaderInjector;
import com.danikula.videocache.p173c.SourceInfoStorage;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.danikula.videocache.e */
/* loaded from: classes.dex */
public class Config {

    /* renamed from: a */
    public final File f14679a;

    /* renamed from: b */
    public final FileNameGenerator f14680b;

    /* renamed from: c */
    public final DiskUsage f14681c;

    /* renamed from: d */
    public final SourceInfoStorage f14682d;

    /* renamed from: e */
    public final HeaderInjector f14683e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Config(File file, FileNameGenerator cVar, DiskUsage aVar, SourceInfoStorage cVar2, HeaderInjector bVar) {
        this.f14679a = file;
        this.f14680b = cVar;
        this.f14681c = aVar;
        this.f14682d = cVar2;
        this.f14683e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File m26723a(String str) {
        return new File(this.f14679a, this.f14680b.mo26740a(str));
    }
}

package com.danikula.videocache;

import com.danikula.videocache.p152a.DiskUsage;
import com.danikula.videocache.p152a.FileNameGenerator;
import com.danikula.videocache.p153b.HeaderInjector;
import com.danikula.videocache.p154c.SourceInfoStorage;
import java.io.File;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.danikula.videocache.e */
/* loaded from: classes.dex */
public class Config {

    /* renamed from: a */
    public final File f12741a;

    /* renamed from: b */
    public final FileNameGenerator f12742b;

    /* renamed from: c */
    public final DiskUsage f12743c;

    /* renamed from: d */
    public final SourceInfoStorage f12744d;

    /* renamed from: e */
    public final HeaderInjector f12745e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Config(File file, FileNameGenerator cVar, DiskUsage aVar, SourceInfoStorage cVar2, HeaderInjector bVar) {
        this.f12741a = file;
        this.f12742b = cVar;
        this.f12743c = aVar;
        this.f12744d = cVar2;
        this.f12745e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public File m24040a(String str) {
        return new File(this.f12741a, this.f12742b.mo24057a(str));
    }
}

package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.Executors;
import org.slf4j.c;

/* compiled from: LruDiskUsage.java */
/* renamed from: q4  reason: default package */
/* loaded from: classes.dex */
public abstract class q4 implements l4 {
    static {
        c.a("LruDiskUsage");
    }

    public q4() {
        Executors.newSingleThreadExecutor();
    }

    @Override // defpackage.l4
    public void a(File file) throws IOException {
    }
}

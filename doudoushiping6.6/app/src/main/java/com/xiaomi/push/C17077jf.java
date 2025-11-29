package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.xiaomi.push.jf */
/* loaded from: classes3.dex */
public final class C17077jf {

    /* renamed from: e */
    private static final Set<String> f54413e = Collections.synchronizedSet(new HashSet());

    /* renamed from: a */
    private Context f54414a;

    /* renamed from: b */
    private FileLock f54415b;

    /* renamed from: c */
    private String f54416c;

    /* renamed from: d */
    private RandomAccessFile f54417d;

    private C17077jf(Context context) {
        this.f54414a = context;
    }

    /* renamed from: a */
    public static C17077jf m19636a(Context context, File file) {
        AbstractC16662c.m22015c("Locking: " + file.getAbsolutePath());
        String str = file.getAbsolutePath() + ".LOCK";
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        if (f54413e.add(str)) {
            C17077jf jfVar = new C17077jf(context);
            jfVar.f54416c = str;
            try {
                jfVar.f54417d = new RandomAccessFile(file2, "rw");
                jfVar.f54415b = jfVar.f54417d.getChannel().lock();
                AbstractC16662c.m22015c("Locked: " + str + " :" + jfVar.f54415b);
                return jfVar;
            } finally {
                if (jfVar.f54415b == null) {
                    RandomAccessFile randomAccessFile = jfVar.f54417d;
                    if (randomAccessFile != null) {
                        C17083jk.m19626a(randomAccessFile);
                    }
                    f54413e.remove(jfVar.f54416c);
                }
            }
        } else {
            throw new IOException("abtain lock failure");
        }
    }

    /* renamed from: a */
    public void m19637a() {
        AbstractC16662c.m22015c("unLock: " + this.f54415b);
        FileLock fileLock = this.f54415b;
        if (fileLock != null && fileLock.isValid()) {
            try {
                this.f54415b.release();
            } catch (IOException unused) {
            }
            this.f54415b = null;
        }
        RandomAccessFile randomAccessFile = this.f54417d;
        if (randomAccessFile != null) {
            C17083jk.m19626a(randomAccessFile);
        }
        f54413e.remove(this.f54416c);
    }
}

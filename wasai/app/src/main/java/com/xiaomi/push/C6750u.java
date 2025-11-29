package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.xiaomi.push.u */
/* loaded from: classes2.dex */
public final class C6750u {

    /* renamed from: a */
    private static final Set<String> f26113a = Collections.synchronizedSet(new HashSet());

    /* renamed from: a */
    private Context f26114a;

    /* renamed from: a */
    private RandomAccessFile f26115a;

    /* renamed from: a */
    private String f26116a;

    /* renamed from: a */
    private FileLock f26117a;

    private C6750u(Context context) {
        this.f26114a = context;
    }

    /* renamed from: a */
    public static C6750u m411a(Context context, File file) {
        AbstractC6188c.m3165c("Locking: " + file.getAbsolutePath());
        String str = file.getAbsolutePath() + ".LOCK";
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        if (f26113a.add(str)) {
            C6750u uVar = new C6750u(context);
            uVar.f26116a = str;
            try {
                uVar.f26115a = new RandomAccessFile(file2, "rw");
                uVar.f26117a = uVar.f26115a.getChannel().lock();
                AbstractC6188c.m3165c("Locked: " + str + " :" + uVar.f26117a);
                return uVar;
            } finally {
                if (uVar.f26117a == null) {
                    RandomAccessFile randomAccessFile = uVar.f26115a;
                    if (randomAccessFile != null) {
                        C6754y.m407a(randomAccessFile);
                    }
                    f26113a.remove(uVar.f26116a);
                }
            }
        } else {
            throw new IOException("abtain lock failure");
        }
    }

    /* renamed from: a */
    public void m412a() {
        AbstractC6188c.m3165c("unLock: " + this.f26117a);
        FileLock fileLock = this.f26117a;
        if (fileLock != null && fileLock.isValid()) {
            try {
                this.f26117a.release();
            } catch (IOException unused) {
            }
            this.f26117a = null;
        }
        RandomAccessFile randomAccessFile = this.f26115a;
        if (randomAccessFile != null) {
            C6754y.m407a(randomAccessFile);
        }
        f26113a.remove(this.f26116a);
    }
}

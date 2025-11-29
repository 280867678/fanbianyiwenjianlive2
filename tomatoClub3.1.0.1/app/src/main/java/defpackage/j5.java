package defpackage;

import com.tencent.ijk.media.player.IjkMediaMeta;
import java.io.File;
import java.util.Deque;
import java.util.LinkedList;

/* compiled from: VideoInfo.java */
/* renamed from: j5  reason: default package */
/* loaded from: classes.dex */
public class j5 {
    private String a;
    private File b;
    private Deque<File> c = new LinkedList();
    private long d;

    public j5(File file) {
        this.b = file;
        if (file != null) {
            b(file);
            this.a = file.getName();
        }
    }

    public long a(File file) {
        if (file == null) {
            return 0L;
        }
        this.c.addFirst(file);
        long length = file.length();
        this.d += length;
        return length;
    }

    public void b(File file) {
        File[] listFiles;
        if (!(file == null || !file.exists() || (listFiles = file.listFiles()) == null || listFiles.length == 0)) {
            for (File file2 : new v4().a(listFiles)) {
                if (file2 != null && file2.exists() && file2.isFile()) {
                    if (file2.getPath().toLowerCase().endsWith("ts")) {
                        this.c.addLast(file2);
                    }
                    file2.getPath().toLowerCase().endsWith(IjkMediaMeta.IJKM_KEY_M3U8);
                    file2.getPath().toLowerCase().endsWith("key");
                    this.d += file2.length();
                }
            }
        }
    }

    public String c() {
        return this.a;
    }

    public boolean d() {
        return this.c.size() != 0;
    }

    public long e() {
        Deque<File> deque = this.c;
        if (deque == null || deque.size() == 0) {
            return 0L;
        }
        File last = this.c.getLast();
        long length = last.length();
        this.d -= length;
        this.c.removeLast();
        v4.b(last.getAbsolutePath());
        vw.a("TTT").i("del removeLast :" + last.getAbsolutePath(), new Object[0]);
        return length;
    }

    public long a() {
        return this.d;
    }

    public File b() {
        return this.b;
    }
}

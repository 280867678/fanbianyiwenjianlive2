package com.danikula.videocache.p150c.p151a;

import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.tencent.ijk.media.player.IjkMediaMeta;
import java.io.File;
import java.util.Deque;
import java.util.LinkedList;
import p026c.p027a.C1002b;

/* renamed from: com.danikula.videocache.c.a.q */
/* loaded from: classes2.dex */
public class C4425q {

    /* renamed from: a */
    private String f12932a;

    /* renamed from: b */
    private String f12933b;

    /* renamed from: c */
    private File f12934c;

    /* renamed from: d */
    private File f12935d;

    /* renamed from: e */
    private File f12936e;

    /* renamed from: f */
    private Deque<File> f12937f = new LinkedList();

    /* renamed from: g */
    private long f12938g;

    public C4425q(File file) {
        this.f12934c = file;
        if (file != null) {
            m55844b(file);
            this.f12932a = file.getName();
        }
    }

    /* renamed from: a */
    public long m55848a(File file) {
        if (file == null) {
            return 0L;
        }
        this.f12937f.addFirst(file);
        long length = file.length();
        this.f12938g += length;
        return length;
    }

    /* renamed from: a */
    public long m55850a() {
        Deque<File> deque = this.f12937f;
        if (deque == null || deque.size() == 0) {
            return 0L;
        }
        File last = this.f12937f.getLast();
        long length = last.length();
        this.f12938g -= length;
        this.f12937f.removeLast();
        C4407b.m55908a(last.getAbsolutePath());
        C1002b.m70391a("TTT").mo70352c("del removeLast :" + last.getAbsolutePath(), new Object[0]);
        return length;
    }

    /* renamed from: b */
    public boolean m55845b() {
        return this.f12937f.size() != 0;
    }

    /* renamed from: b */
    public void m55844b(File file) {
        File[] listFiles;
        if (!(file == null || !file.exists() || (listFiles = file.listFiles()) == null || listFiles.length == 0)) {
            for (File file2 : new C4407b().m55907a(listFiles)) {
                if (file2 != null && file2.exists() && file2.isFile()) {
                    if (file2.getPath().toLowerCase().endsWith("ts")) {
                        this.f12937f.addLast(file2);
                    }
                    if (file2.getPath().toLowerCase().endsWith(IjkMediaMeta.IJKM_KEY_M3U8)) {
                        this.f12935d = file2;
                    }
                    if (file2.getPath().toLowerCase().endsWith(TransferTable.f7663g)) {
                        this.f12936e = file2;
                    }
                    this.f12938g += file2.length();
                }
            }
        }
    }

    /* renamed from: c */
    public String m55842c() {
        return this.f12932a;
    }

    /* renamed from: a */
    public void m55847a(String str) {
        this.f12932a = str;
    }

    /* renamed from: d */
    public String m55840d() {
        return this.f12933b;
    }

    /* renamed from: b */
    public void m55843b(String str) {
        this.f12933b = str;
    }

    /* renamed from: e */
    public File m55838e() {
        return this.f12934c;
    }

    /* renamed from: c */
    public void m55841c(File file) {
        this.f12934c = file;
    }

    /* renamed from: f */
    public File m55836f() {
        return this.f12935d;
    }

    /* renamed from: d */
    public void m55839d(File file) {
        this.f12935d = file;
    }

    /* renamed from: g */
    public File m55835g() {
        return this.f12936e;
    }

    /* renamed from: e */
    public void m55837e(File file) {
        this.f12936e = file;
    }

    /* renamed from: h */
    public Deque<File> m55834h() {
        return this.f12937f;
    }

    /* renamed from: a */
    public void m55846a(Deque<File> deque) {
        this.f12937f = deque;
    }

    /* renamed from: i */
    public long m55833i() {
        return this.f12938g;
    }

    /* renamed from: a */
    public void m55849a(long j) {
        this.f12938g = j;
    }
}

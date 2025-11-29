package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.p */
/* loaded from: classes2.dex */
public class FileDownloadQueueSet {

    /* renamed from: a */
    private FileDownloadListener f27596a;

    /* renamed from: b */
    private boolean f27597b;

    /* renamed from: c */
    private List<BaseDownloadTask.AbstractC4766a> f27598c;

    /* renamed from: d */
    private Integer f27599d;

    /* renamed from: e */
    private Boolean f27600e;

    /* renamed from: f */
    private Boolean f27601f;

    /* renamed from: g */
    private Boolean f27602g;

    /* renamed from: h */
    private Integer f27603h;

    /* renamed from: i */
    private Integer f27604i;

    /* renamed from: j */
    private Object f27605j;

    /* renamed from: k */
    private String f27606k;

    /* renamed from: l */
    private BaseDownloadTask[] f27607l;

    public FileDownloadQueueSet(FileDownloadListener lVar) {
        if (lVar != null) {
            this.f27596a = lVar;
            return;
        }
        throw new IllegalArgumentException("create FileDownloadQueueSet must with valid target!");
    }

    /* renamed from: a */
    public FileDownloadQueueSet m13511a(BaseDownloadTask... aVarArr) {
        this.f27597b = false;
        this.f27607l = aVarArr;
        return this;
    }

    /* renamed from: a */
    public FileDownloadQueueSet m13513a(List<BaseDownloadTask> list) {
        this.f27597b = false;
        this.f27607l = new BaseDownloadTask[list.size()];
        list.toArray(this.f27607l);
        return this;
    }

    /* renamed from: b */
    public FileDownloadQueueSet m13506b(BaseDownloadTask... aVarArr) {
        this.f27597b = true;
        this.f27607l = aVarArr;
        return this;
    }

    /* renamed from: b */
    public FileDownloadQueueSet m13508b(List<BaseDownloadTask> list) {
        this.f27597b = true;
        this.f27607l = new BaseDownloadTask[list.size()];
        list.toArray(this.f27607l);
        return this;
    }

    /* renamed from: a */
    public void m13518a() {
        for (BaseDownloadTask aVar : this.f27607l) {
            aVar.mo13891d();
        }
        m13510b();
    }

    /* renamed from: b */
    public void m13510b() {
        BaseDownloadTask[] aVarArr;
        for (BaseDownloadTask aVar : this.f27607l) {
            aVar.mo13911a(this.f27596a);
            Integer num = this.f27599d;
            if (num != null) {
                aVar.mo13890d(num.intValue());
            }
            Boolean bool = this.f27600e;
            if (bool != null) {
                aVar.mo13897b(bool.booleanValue());
            }
            Boolean bool2 = this.f27601f;
            if (bool2 != null) {
                aVar.mo13906a(bool2.booleanValue());
            }
            Integer num2 = this.f27603h;
            if (num2 != null) {
                aVar.mo13901b(num2.intValue());
            }
            Integer num3 = this.f27604i;
            if (num3 != null) {
                aVar.mo13895c(num3.intValue());
            }
            Object obj = this.f27605j;
            if (obj != null) {
                aVar.mo13910a(obj);
            }
            List<BaseDownloadTask.AbstractC4766a> list = this.f27598c;
            if (list != null) {
                for (BaseDownloadTask.AbstractC4766a aVar2 : list) {
                    aVar.mo13900b(aVar2);
                }
            }
            String str = this.f27606k;
            if (str != null) {
                aVar.mo13907a(str, true);
            }
            Boolean bool3 = this.f27602g;
            if (bool3 != null) {
                aVar.mo13892c(bool3.booleanValue());
            }
            aVar.mo13896c().mo13864a();
        }
        FileDownloader.m13383a().m13373a(this.f27596a, this.f27597b);
    }

    /* renamed from: a */
    public FileDownloadQueueSet m13514a(String str) {
        this.f27606k = str;
        return this;
    }

    /* renamed from: a */
    public FileDownloadQueueSet m13517a(int i) {
        this.f27599d = Integer.valueOf(i);
        return this;
    }

    /* renamed from: a */
    public FileDownloadQueueSet m13512a(boolean z) {
        this.f27600e = Boolean.valueOf(z);
        return this;
    }

    /* renamed from: b */
    public FileDownloadQueueSet m13507b(boolean z) {
        this.f27601f = Boolean.valueOf(z);
        return this;
    }

    /* renamed from: b */
    public FileDownloadQueueSet m13509b(int i) {
        this.f27603h = Integer.valueOf(i);
        return this;
    }

    /* renamed from: c */
    public FileDownloadQueueSet m13504c(int i) {
        this.f27604i = Integer.valueOf(i);
        return this;
    }

    /* renamed from: c */
    public FileDownloadQueueSet m13505c() {
        m13509b(-1);
        return this;
    }

    /* renamed from: d */
    public FileDownloadQueueSet m13502d() {
        return m13509b(0);
    }

    /* renamed from: a */
    public FileDownloadQueueSet m13515a(Object obj) {
        this.f27605j = obj;
        return this;
    }

    /* renamed from: a */
    public FileDownloadQueueSet m13516a(BaseDownloadTask.AbstractC4766a aVar) {
        if (this.f27598c == null) {
            this.f27598c = new ArrayList();
        }
        this.f27598c.add(aVar);
        return this;
    }

    /* renamed from: c */
    public FileDownloadQueueSet m13503c(boolean z) {
        this.f27602g = Boolean.valueOf(z);
        return this;
    }
}

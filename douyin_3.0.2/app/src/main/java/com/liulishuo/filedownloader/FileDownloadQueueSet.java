package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.BaseDownloadTask;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.p */
/* loaded from: classes2.dex */
public class FileDownloadQueueSet {

    /* renamed from: a */
    private FileDownloadListener f25412a;

    /* renamed from: b */
    private boolean f25413b;

    /* renamed from: c */
    private List<BaseDownloadTask.AbstractC4377a> f25414c;

    /* renamed from: d */
    private Integer f25415d;

    /* renamed from: e */
    private Boolean f25416e;

    /* renamed from: f */
    private Boolean f25417f;

    /* renamed from: g */
    private Boolean f25418g;

    /* renamed from: h */
    private Integer f25419h;

    /* renamed from: i */
    private Integer f25420i;

    /* renamed from: j */
    private Object f25421j;

    /* renamed from: k */
    private String f25422k;

    /* renamed from: l */
    private BaseDownloadTask[] f25423l;

    public FileDownloadQueueSet(FileDownloadListener lVar) {
        if (lVar != null) {
            this.f25412a = lVar;
            return;
        }
        throw new IllegalArgumentException("create FileDownloadQueueSet must with valid target!");
    }

    /* renamed from: a */
    public FileDownloadQueueSet m11109a(BaseDownloadTask... aVarArr) {
        this.f25413b = false;
        this.f25423l = aVarArr;
        return this;
    }

    /* renamed from: a */
    public FileDownloadQueueSet m11111a(List<BaseDownloadTask> list) {
        this.f25413b = false;
        this.f25423l = new BaseDownloadTask[list.size()];
        list.toArray(this.f25423l);
        return this;
    }

    /* renamed from: b */
    public FileDownloadQueueSet m11104b(BaseDownloadTask... aVarArr) {
        this.f25413b = true;
        this.f25423l = aVarArr;
        return this;
    }

    /* renamed from: b */
    public FileDownloadQueueSet m11106b(List<BaseDownloadTask> list) {
        this.f25413b = true;
        this.f25423l = new BaseDownloadTask[list.size()];
        list.toArray(this.f25423l);
        return this;
    }

    /* renamed from: a */
    public void m11116a() {
        for (BaseDownloadTask aVar : this.f25423l) {
            aVar.mo11489d();
        }
        m11108b();
    }

    /* renamed from: b */
    public void m11108b() {
        BaseDownloadTask[] aVarArr;
        for (BaseDownloadTask aVar : this.f25423l) {
            aVar.mo11509a(this.f25412a);
            Integer num = this.f25415d;
            if (num != null) {
                aVar.mo11488d(num.intValue());
            }
            Boolean bool = this.f25416e;
            if (bool != null) {
                aVar.mo11495b(bool.booleanValue());
            }
            Boolean bool2 = this.f25417f;
            if (bool2 != null) {
                aVar.mo11504a(bool2.booleanValue());
            }
            Integer num2 = this.f25419h;
            if (num2 != null) {
                aVar.mo11499b(num2.intValue());
            }
            Integer num3 = this.f25420i;
            if (num3 != null) {
                aVar.mo11493c(num3.intValue());
            }
            Object obj = this.f25421j;
            if (obj != null) {
                aVar.mo11508a(obj);
            }
            List<BaseDownloadTask.AbstractC4377a> list = this.f25414c;
            if (list != null) {
                for (BaseDownloadTask.AbstractC4377a aVar2 : list) {
                    aVar.mo11498b(aVar2);
                }
            }
            String str = this.f25422k;
            if (str != null) {
                aVar.mo11505a(str, true);
            }
            Boolean bool3 = this.f25418g;
            if (bool3 != null) {
                aVar.mo11490c(bool3.booleanValue());
            }
            aVar.mo11494c().mo11462a();
        }
        FileDownloader.m10981a().m10971a(this.f25412a, this.f25413b);
    }

    /* renamed from: a */
    public FileDownloadQueueSet m11112a(String str) {
        this.f25422k = str;
        return this;
    }

    /* renamed from: a */
    public FileDownloadQueueSet m11115a(int i) {
        this.f25415d = Integer.valueOf(i);
        return this;
    }

    /* renamed from: a */
    public FileDownloadQueueSet m11110a(boolean z) {
        this.f25416e = Boolean.valueOf(z);
        return this;
    }

    /* renamed from: b */
    public FileDownloadQueueSet m11105b(boolean z) {
        this.f25417f = Boolean.valueOf(z);
        return this;
    }

    /* renamed from: b */
    public FileDownloadQueueSet m11107b(int i) {
        this.f25419h = Integer.valueOf(i);
        return this;
    }

    /* renamed from: c */
    public FileDownloadQueueSet m11102c(int i) {
        this.f25420i = Integer.valueOf(i);
        return this;
    }

    /* renamed from: c */
    public FileDownloadQueueSet m11103c() {
        m11107b(-1);
        return this;
    }

    /* renamed from: d */
    public FileDownloadQueueSet m11100d() {
        return m11107b(0);
    }

    /* renamed from: a */
    public FileDownloadQueueSet m11113a(Object obj) {
        this.f25421j = obj;
        return this;
    }

    /* renamed from: a */
    public FileDownloadQueueSet m11114a(BaseDownloadTask.AbstractC4377a aVar) {
        if (this.f25414c == null) {
            this.f25414c = new ArrayList();
        }
        this.f25414c.add(aVar);
        return this;
    }

    /* renamed from: c */
    public FileDownloadQueueSet m11101c(boolean z) {
        this.f25418g = Boolean.valueOf(z);
        return this;
    }
}

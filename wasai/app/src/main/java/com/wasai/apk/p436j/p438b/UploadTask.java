package com.wasai.apk.p436j.p438b;

import com.wasai.apk.p431f.OnCommonListener;

/* renamed from: com.wasai.apk.j.b.c */
/* loaded from: classes2.dex */
public class UploadTask {

    /* renamed from: a */
    public String f23048a;

    /* renamed from: b */
    public String f23049b;

    /* renamed from: c */
    public String f23050c;

    /* renamed from: d */
    public boolean f23051d;

    /* renamed from: e */
    protected boolean f23052e = false;

    /* renamed from: f */
    public String f23053f;

    /* renamed from: g */
    public String f23054g;

    /* renamed from: h */
    OnCommonListener<UploadTask> f23055h;

    /* renamed from: i */
    OnCommonListener<Integer> f23056i;

    /* renamed from: j */
    private int f23057j;

    public UploadTask() {
    }

    public UploadTask(boolean z) {
        this.f23051d = z;
    }

    /* renamed from: a */
    public void m3904a(OnCommonListener<UploadTask> aVar) {
        this.f23055h = aVar;
    }

    /* renamed from: b */
    public final void m3903b(OnCommonListener<Integer> aVar) {
        this.f23056i = aVar;
    }

    /* renamed from: a */
    public final void m3905a(int i) {
        if (this.f23057j != i) {
            this.f23057j = i;
            OnCommonListener<Integer> aVar = this.f23056i;
            if (aVar != null) {
                aVar.mo3663a(Integer.valueOf(i));
            }
        }
    }

    /* renamed from: a */
    public final boolean m3906a() {
        return this.f23052e;
    }
}

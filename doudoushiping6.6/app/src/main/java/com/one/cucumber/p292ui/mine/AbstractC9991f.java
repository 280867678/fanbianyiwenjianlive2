package com.one.cucumber.p292ui.mine;

import android.view.View;
import java.io.File;
import org.xutils.C21620x;
import org.xutils.common.Callback;

/* renamed from: com.one.cucumber.ui.mine.f */
/* loaded from: classes4.dex */
public abstract class AbstractC9991f {

    /* renamed from: a */
    protected C9988c f33607a;

    /* renamed from: a */
    public abstract void mo38511a();

    /* renamed from: a */
    public abstract void mo38510a(long j, long j2);

    /* renamed from: a */
    public abstract void mo38508a(File file);

    /* renamed from: a */
    public abstract void mo38507a(Throwable th, boolean z);

    /* renamed from: a */
    public abstract void mo38506a(Callback.CancelledException cancelledException);

    /* renamed from: b */
    public abstract void mo38505b();

    /* renamed from: c */
    public abstract void mo38504c();

    public AbstractC9991f(View view, C9988c cVar) {
        this.f33607a = cVar;
        C21620x.view().inject(this, view);
    }

    /* renamed from: d */
    public final C9988c m38503d() {
        return this.f33607a;
    }

    /* renamed from: a */
    public void mo38509a(C9988c cVar) {
        this.f33607a = cVar;
    }
}

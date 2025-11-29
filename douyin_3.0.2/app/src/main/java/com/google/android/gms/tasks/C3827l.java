package com.google.android.gms.tasks;

import androidx.annotation.NonNull;

/* renamed from: com.google.android.gms.tasks.l */
/* loaded from: classes.dex */
public class C3827l<TResult> {

    /* renamed from: a */
    private final C3812ai<TResult> f21635a = new C3812ai<>();

    public C3827l() {
    }

    public C3827l(@NonNull AbstractC3803a aVar) {
        aVar.mo15542a(new C3810ag(this));
    }

    /* renamed from: a */
    public void m15564a(TResult tresult) {
        this.f21635a.m15606a((C3812ai<TResult>) tresult);
    }

    /* renamed from: b */
    public boolean m15562b(TResult tresult) {
        return this.f21635a.m15604b((C3812ai<TResult>) tresult);
    }

    /* renamed from: a */
    public void m15565a(@NonNull Exception exc) {
        this.f21635a.m15607a(exc);
    }

    /* renamed from: b */
    public boolean m15563b(@NonNull Exception exc) {
        return this.f21635a.m15605b(exc);
    }

    @NonNull
    /* renamed from: a */
    public AbstractC3826k<TResult> m15567a() {
        return this.f21635a;
    }
}

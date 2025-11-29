package com.google.android.gms.tasks;

import androidx.annotation.NonNull;

/* renamed from: com.google.android.gms.tasks.l */
/* loaded from: classes.dex */
public class C4190l<TResult> {

    /* renamed from: a */
    private final C4175ai<TResult> f23661a = new C4175ai<>();

    public C4190l() {
    }

    public C4190l(@NonNull AbstractC4166a aVar) {
        aVar.mo18127a(new C4173ag(this));
    }

    /* renamed from: a */
    public void m18149a(TResult tresult) {
        this.f23661a.m18191a((C4175ai<TResult>) tresult);
    }

    /* renamed from: b */
    public boolean m18147b(TResult tresult) {
        return this.f23661a.m18189b((C4175ai<TResult>) tresult);
    }

    /* renamed from: a */
    public void m18150a(@NonNull Exception exc) {
        this.f23661a.m18192a(exc);
    }

    /* renamed from: b */
    public boolean m18148b(@NonNull Exception exc) {
        return this.f23661a.m18190b(exc);
    }

    @NonNull
    /* renamed from: a */
    public AbstractC4189k<TResult> m18152a() {
        return this.f23661a;
    }
}

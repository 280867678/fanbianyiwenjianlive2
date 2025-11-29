package com.download.library;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.download.library.o */
/* loaded from: classes.dex */
public final class C4010o {

    /* renamed from: a */
    private ConcurrentHashMap<String, AbstractC4009n> f15082a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.o$b */
    /* loaded from: classes.dex */
    public static class C4012b {

        /* renamed from: a */
        private static final C4010o f15083a = new C4010o();
    }

    private C4010o() {
        this.f15082a = null;
        this.f15082a = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static C4010o m17644d() {
        return C4012b.f15083a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo14314a(String str, AbstractC4009n abstractC4009n) {
        if (str == null || abstractC4009n == null) {
            return;
        }
        this.f15082a.put(str, abstractC4009n);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C4002k mo14315b(String str) {
        AbstractC4009n abstractC4009n = this.f15082a.get(str);
        if (abstractC4009n != null) {
            return abstractC4009n.mo14307a();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean mo14316c(String str) {
        return !TextUtils.isEmpty(str) && this.f15082a.get(str) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo14317e(String str) {
        if (str != null) {
            this.f15082a.remove(str);
        }
    }
}

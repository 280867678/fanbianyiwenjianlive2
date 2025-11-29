package com.download.library;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.download.library.o */
/* loaded from: classes.dex */
public final class C4031o {

    /* renamed from: a */
    private ConcurrentHashMap<String, AbstractC4030n> f15093a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.o$b */
    /* loaded from: classes.dex */
    public static class C4033b {

        /* renamed from: a */
        private static final C4031o f15094a = new C4031o();
    }

    private C4031o() {
        this.f15093a = null;
        this.f15093a = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static C4031o m12768d() {
        return C4033b.f15094a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m12771a(String str, AbstractC4030n abstractC4030n) {
        if (str == null || abstractC4030n == null) {
            return;
        }
        this.f15093a.put(str, abstractC4030n);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C4023k m12770b(String str) {
        AbstractC4030n abstractC4030n = this.f15093a.get(str);
        if (abstractC4030n != null) {
            return abstractC4030n.mo12772a();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m12769c(String str) {
        return !TextUtils.isEmpty(str) && this.f15093a.get(str) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m12767e(String str) {
        if (str != null) {
            this.f15093a.remove(str);
        }
    }
}

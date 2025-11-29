package com.download.library;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.download.library.o */
/* loaded from: classes.dex */
public final class C4104o {

    /* renamed from: a */
    private ConcurrentHashMap<String, AbstractC4103n> f15266a;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.download.library.o$b */
    /* loaded from: classes.dex */
    public static class C4106b {

        /* renamed from: a */
        private static final C4104o f15267a = new C4104o();
    }

    private C4104o() {
        this.f15266a = null;
        this.f15266a = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static C4104o m13679d() {
        return C4106b.f15267a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m13682a(String str, AbstractC4103n abstractC4103n) {
        if (str == null || abstractC4103n == null) {
            return;
        }
        this.f15266a.put(str, abstractC4103n);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public C4096k m13681b(String str) {
        AbstractC4103n abstractC4103n = this.f15266a.get(str);
        if (abstractC4103n != null) {
            return abstractC4103n.mo13683a();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public boolean m13680c(String str) {
        return !TextUtils.isEmpty(str) && this.f15266a.get(str) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m13678e(String str) {
        if (str != null) {
            this.f15266a.remove(str);
        }
    }
}

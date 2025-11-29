package com.androidkun.xtablayout;

import android.os.Build;
import android.view.View;
import com.androidkun.xtablayout.C3171d;

/* renamed from: com.androidkun.xtablayout.g */
/* loaded from: classes2.dex */
class C3186g {

    /* renamed from: a */
    static final C3171d.AbstractC3177d f9579a = new C3171d.AbstractC3177d() { // from class: com.androidkun.xtablayout.g.1
        @Override // com.androidkun.xtablayout.C3171d.AbstractC3177d
        /* renamed from: a */
        public C3171d mo61424a() {
            return new C3171d(Build.VERSION.SDK_INT >= 12 ? new C3183f() : new C3181e());
        }
    };

    /* renamed from: b */
    private static final AbstractC3188a f9580b;

    /* renamed from: com.androidkun.xtablayout.g$a */
    /* loaded from: classes2.dex */
    private interface AbstractC3188a {
        /* renamed from: a */
        void mo61423a(View view);
    }

    C3186g() {
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f9580b = new C3190c();
        } else {
            f9580b = new C3189b();
        }
    }

    /* renamed from: com.androidkun.xtablayout.g$b */
    /* loaded from: classes2.dex */
    private static class C3189b implements AbstractC3188a {
        @Override // com.androidkun.xtablayout.C3186g.AbstractC3188a
        /* renamed from: a */
        public void mo61423a(View view) {
        }

        private C3189b() {
        }
    }

    /* renamed from: com.androidkun.xtablayout.g$c */
    /* loaded from: classes2.dex */
    private static class C3190c implements AbstractC3188a {
        private C3190c() {
        }

        @Override // com.androidkun.xtablayout.C3186g.AbstractC3188a
        /* renamed from: a */
        public void mo61423a(View view) {
            C3191h.m61422a(view);
        }
    }

    /* renamed from: a */
    static void m61425a(View view) {
        f9580b.mo61423a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3171d m61426a() {
        return f9579a.mo61424a();
    }
}

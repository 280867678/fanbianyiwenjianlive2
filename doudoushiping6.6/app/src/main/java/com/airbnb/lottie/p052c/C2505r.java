package com.airbnb.lottie.p052c;

import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.util.SparseArrayCompat;
import android.util.JsonReader;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.airbnb.lottie.C2535f;
import com.airbnb.lottie.p054e.C2523a;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* renamed from: com.airbnb.lottie.c.r */
/* loaded from: classes2.dex */
class C2505r {

    /* renamed from: a */
    private static final float f4772a = 100.0f;

    /* renamed from: b */
    private static final Interpolator f4773b = new LinearInterpolator();

    /* renamed from: c */
    private static SparseArrayCompat<WeakReference<Interpolator>> f4774c;

    C2505r() {
    }

    /* renamed from: a */
    private static SparseArrayCompat<WeakReference<Interpolator>> m67599a() {
        if (f4774c == null) {
            f4774c = new SparseArrayCompat<>();
        }
        return f4774c;
    }

    @AbstractC0209ag
    /* renamed from: a */
    private static WeakReference<Interpolator> m67598a(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (C2505r.class) {
            weakReference = m67599a().get(i);
        }
        return weakReference;
    }

    /* renamed from: a */
    private static void m67597a(int i, WeakReference<Interpolator> weakReference) {
        synchronized (C2505r.class) {
            f4774c.put(i, weakReference);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> C2523a<T> m67595a(JsonReader jsonReader, C2535f fVar, float f, AbstractC2486ak<T> akVar, boolean z) throws IOException {
        if (z) {
            return m67594a(fVar, jsonReader, f, akVar);
        }
        return m67596a(jsonReader, f, akVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x009c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0097 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static <T> com.airbnb.lottie.p054e.C2523a<T> m67594a(com.airbnb.lottie.C2535f r17, android.util.JsonReader r18, float r19, com.airbnb.lottie.p052c.AbstractC2486ak<T> r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.p052c.C2505r.m67594a(com.airbnb.lottie.f, android.util.JsonReader, float, com.airbnb.lottie.c.ak):com.airbnb.lottie.e.a");
    }

    /* renamed from: a */
    private static <T> C2523a<T> m67596a(JsonReader jsonReader, float f, AbstractC2486ak<T> akVar) throws IOException {
        return new C2523a<>(akVar.mo67579b(jsonReader, f));
    }
}

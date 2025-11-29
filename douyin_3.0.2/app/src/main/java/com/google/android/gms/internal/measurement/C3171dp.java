package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3187ed;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dp */
/* loaded from: classes.dex */
final class C3171dp implements AbstractC3289ho {

    /* renamed from: a */
    private final zzen f20075a;

    /* renamed from: a */
    public static C3171dp m18040a(zzen zzenVar) {
        if (zzenVar.f20537a != null) {
            return zzenVar.f20537a;
        }
        return new C3171dp(zzenVar);
    }

    private C3171dp(zzen zzenVar) {
        this.f20075a = (zzen) C3195ef.m17956a(zzenVar, "output");
        this.f20075a.f20537a = this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final int mo17567a() {
        return AbstractC3187ed.C3192e.f20120j;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17563a(int i, int i2) throws IOException {
        this.f20075a.mo16607e(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17562a(int i, long j) throws IOException {
        this.f20075a.mo16627a(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: b */
    public final void mo17550b(int i, long j) throws IOException {
        this.f20075a.mo16611c(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17564a(int i, float f) throws IOException {
        this.f20075a.m16688a(i, f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17565a(int i, double d) throws IOException {
        this.f20075a.m16689a(i, d);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: b */
    public final void mo17551b(int i, int i2) throws IOException {
        this.f20075a.mo16615b(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: c */
    public final void mo17544c(int i, long j) throws IOException {
        this.f20075a.mo16627a(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: c */
    public final void mo17545c(int i, int i2) throws IOException {
        this.f20075a.mo16615b(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: d */
    public final void mo17541d(int i, long j) throws IOException {
        this.f20075a.mo16611c(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: d */
    public final void mo17542d(int i, int i2) throws IOException {
        this.f20075a.mo16607e(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17553a(int i, boolean z) throws IOException {
        this.f20075a.mo16622a(i, z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17557a(int i, String str) throws IOException {
        this.f20075a.mo16623a(i, str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17560a(int i, zzdu zzduVar) throws IOException {
        this.f20075a.mo16624a(i, zzduVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: e */
    public final void mo17539e(int i, int i2) throws IOException {
        this.f20075a.mo16612c(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: f */
    public final void mo17536f(int i, int i2) throws IOException {
        this.f20075a.m16659d(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: e */
    public final void mo17538e(int i, long j) throws IOException {
        this.f20075a.m16676b(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17558a(int i, Object obj, AbstractC3245gb gbVar) throws IOException {
        this.f20075a.mo16625a(i, (AbstractC3228fl) obj, gbVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: b */
    public final void mo17549b(int i, Object obj, AbstractC3245gb gbVar) throws IOException {
        zzen zzenVar = this.f20075a;
        zzenVar.mo16628a(i, 3);
        gbVar.mo17824a((AbstractC3245gb) ((AbstractC3228fl) obj), (AbstractC3289ho) zzenVar.f20537a);
        zzenVar.mo16628a(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17566a(int i) throws IOException {
        this.f20075a.mo16628a(i, 3);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: b */
    public final void mo17552b(int i) throws IOException {
        this.f20075a.mo16628a(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17559a(int i, Object obj) throws IOException {
        if (obj instanceof zzdu) {
            this.f20075a.mo16614b(i, (zzdu) obj);
        } else {
            this.f20075a.mo16626a(i, (AbstractC3228fl) obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17554a(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16652f(list.get(i4).intValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.mo16629a(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.mo16615b(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: b */
    public final void mo17546b(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16640i(list.get(i4).intValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.mo16608d(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.mo16607e(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: c */
    public final void mo17543c(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16656d(list.get(i4).longValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.mo16621a(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.mo16627a(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: d */
    public final void mo17540d(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16653e(list.get(i4).longValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.mo16621a(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.mo16627a(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: e */
    public final void mo17537e(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16645g(list.get(i4).longValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.mo16610c(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.mo16611c(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: f */
    public final void mo17535f(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16679b(list.get(i4).floatValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.m16690a(list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.m16688a(i, list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: g */
    public final void mo17534g(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16680b(list.get(i4).doubleValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.m16691a(list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.m16689a(i, list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: h */
    public final void mo17533h(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16635k(list.get(i4).intValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.mo16629a(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.mo16615b(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: i */
    public final void mo17532i(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16666b(list.get(i4).booleanValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.m16683a(list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.mo16622a(i, list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17556a(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (list instanceof AbstractC3208es) {
            AbstractC3208es esVar = (AbstractC3208es) list;
            while (i2 < list.size()) {
                Object b = esVar.mo17657b(i2);
                if (b instanceof String) {
                    this.f20075a.mo16623a(i, (String) b);
                } else {
                    this.f20075a.mo16624a(i, (zzdu) b);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.mo16623a(i, list.get(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: b */
    public final void mo17548b(int i, List<zzdu> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f20075a.mo16624a(i, list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: j */
    public final void mo17531j(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16648g(list.get(i4).intValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.mo16616b(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.mo16612c(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: k */
    public final void mo17530k(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16637j(list.get(i4).intValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.mo16608d(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.mo16607e(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: l */
    public final void mo17529l(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16641h(list.get(i4).longValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.mo16610c(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.mo16611c(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: m */
    public final void mo17528m(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16644h(list.get(i4).intValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.m16663c(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.m16659d(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: n */
    public final void mo17527n(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20075a.mo16628a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m16649f(list.get(i4).longValue());
            }
            this.f20075a.mo16616b(i3);
            while (i2 < list.size()) {
                this.f20075a.m16670b(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20075a.m16676b(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final void mo17555a(int i, List<?> list, AbstractC3245gb gbVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            mo17558a(i, list.get(i2), gbVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: b */
    public final void mo17547b(int i, List<?> list, AbstractC3245gb gbVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            mo17549b(i, list.get(i2), gbVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3289ho
    /* renamed from: a */
    public final <K, V> void mo17561a(int i, C3220fd<K, V> fdVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f20075a.mo16628a(i, 2);
            this.f20075a.mo16616b(C3221fe.m17918a(fdVar, entry.getKey(), entry.getValue()));
            C3221fe.m17917a(this.f20075a, fdVar, entry.getKey(), entry.getValue());
        }
    }
}

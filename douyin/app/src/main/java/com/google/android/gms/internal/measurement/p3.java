package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d4;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class p3 implements o7 {

    /* renamed from: a  reason: collision with root package name */
    private final zzen f6281a;

    private p3(zzen zzenVar) {
        this.f6281a = (zzen) f4.a(zzenVar, "output");
        this.f6281a.f6395a = this;
    }

    public static p3 a(zzen zzenVar) {
        p3 p3Var = zzenVar.f6395a;
        return p3Var != null ? p3Var : new p3(zzenVar);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void b(int i, long j) throws IOException {
        this.f6281a.a(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void c(int i, int i2) throws IOException {
        this.f6281a.e(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void d(int i, long j) throws IOException {
        this.f6281a.c(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void e(int i, int i2) throws IOException {
        this.f6281a.e(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void f(int i, int i2) throws IOException {
        this.f6281a.c(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void g(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.g(list.get(i4).intValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.b(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.c(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void h(int i) throws IOException {
        this.f6281a.a(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void i(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.g(list.get(i4).longValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.c(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.c(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void j(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.f(list.get(i4).longValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.b(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.b(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void k(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.e(list.get(i4).longValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.a(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.a(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void l(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.h(list.get(i4).intValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.c(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.d(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void m(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.b(list.get(i4).doubleValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.a(list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.a(i, list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void n(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.b(list.get(i4).floatValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.a(list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.a(i, list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final int zza() {
        return d4.e.l;
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void b(int i, int i2) throws IOException {
        this.f6281a.b(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void d(int i, int i2) throws IOException {
        this.f6281a.d(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void e(int i, long j) throws IOException {
        this.f6281a.b(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void f(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.i(list.get(i4).intValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.d(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.e(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void h(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.j(list.get(i4).intValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.d(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.e(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void zza(int i) throws IOException {
        this.f6281a.a(i, 3);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, long j) throws IOException {
        this.f6281a.c(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void b(int i, Object obj, b6 b6Var) throws IOException {
        zzen zzenVar = this.f6281a;
        zzenVar.a(i, 3);
        b6Var.a((b6) ((l5) obj), (o7) zzenVar.f6395a);
        zzenVar.a(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void c(int i, long j) throws IOException {
        this.f6281a.a(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void d(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.d(list.get(i4).longValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.a(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.a(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void e(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.h(list.get(i4).longValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.c(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.c(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, float f) throws IOException {
        this.f6281a.a(i, f);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void c(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.k(list.get(i4).intValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.a(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.b(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, double d2) throws IOException {
        this.f6281a.a(i, d2);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, int i2) throws IOException {
        this.f6281a.b(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void b(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.f(list.get(i4).intValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.a(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.b(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, boolean z) throws IOException {
        this.f6281a.a(i, z);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, String str) throws IOException {
        this.f6281a.a(i, str);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, zzdu zzduVar) throws IOException {
        this.f6281a.a(i, zzduVar);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, Object obj, b6 b6Var) throws IOException {
        this.f6281a.a(i, (l5) obj, b6Var);
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, Object obj) throws IOException {
        if (obj instanceof zzdu) {
            this.f6281a.b(i, (zzdu) obj);
        } else {
            this.f6281a.a(i, (l5) obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void b(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (list instanceof s4) {
            s4 s4Var = (s4) list;
            while (i2 < list.size()) {
                Object h = s4Var.h(i2);
                if (h instanceof String) {
                    this.f6281a.a(i, (String) h);
                } else {
                    this.f6281a.a(i, (zzdu) h);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.a(i, list.get(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f6281a.a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.b(list.get(i4).booleanValue());
            }
            this.f6281a.b(i3);
            while (i2 < list.size()) {
                this.f6281a.a(list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f6281a.a(i, list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, List<zzdu> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f6281a.a(i, list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void b(int i, List<?> list, b6 b6Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            a(i, list.get(i2), b6Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final void a(int i, List<?> list, b6 b6Var) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            b(i, list.get(i2), b6Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.o7
    public final <K, V> void a(int i, d5<K, V> d5Var, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f6281a.a(i, 2);
            this.f6281a.b(e5.a(d5Var, entry.getKey(), entry.getValue()));
            e5.a(this.f6281a, d5Var, entry.getKey(), entry.getValue());
        }
    }
}

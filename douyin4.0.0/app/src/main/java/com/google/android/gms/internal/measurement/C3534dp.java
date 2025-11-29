package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3550ed;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.dp */
/* loaded from: classes.dex */
final class C3534dp implements AbstractC3652ho {

    /* renamed from: a */
    private final zzen f22101a;

    /* renamed from: a */
    public static C3534dp m20625a(zzen zzenVar) {
        if (zzenVar.f22563a != null) {
            return zzenVar.f22563a;
        }
        return new C3534dp(zzenVar);
    }

    private C3534dp(zzen zzenVar) {
        this.f22101a = (zzen) C3558ef.m20541a(zzenVar, "output");
        this.f22101a.f22563a = this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final int mo20152a() {
        return AbstractC3550ed.C3555e.f22146j;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20148a(int i, int i2) throws IOException {
        this.f22101a.mo19192e(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20147a(int i, long j) throws IOException {
        this.f22101a.mo19212a(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: b */
    public final void mo20135b(int i, long j) throws IOException {
        this.f22101a.mo19196c(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20149a(int i, float f) throws IOException {
        this.f22101a.m19273a(i, f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20150a(int i, double d) throws IOException {
        this.f22101a.m19274a(i, d);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: b */
    public final void mo20136b(int i, int i2) throws IOException {
        this.f22101a.mo19200b(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: c */
    public final void mo20129c(int i, long j) throws IOException {
        this.f22101a.mo19212a(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: c */
    public final void mo20130c(int i, int i2) throws IOException {
        this.f22101a.mo19200b(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: d */
    public final void mo20126d(int i, long j) throws IOException {
        this.f22101a.mo19196c(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: d */
    public final void mo20127d(int i, int i2) throws IOException {
        this.f22101a.mo19192e(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20138a(int i, boolean z) throws IOException {
        this.f22101a.mo19207a(i, z);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20142a(int i, String str) throws IOException {
        this.f22101a.mo19208a(i, str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20145a(int i, zzdu zzduVar) throws IOException {
        this.f22101a.mo19209a(i, zzduVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: e */
    public final void mo20124e(int i, int i2) throws IOException {
        this.f22101a.mo19197c(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: f */
    public final void mo20121f(int i, int i2) throws IOException {
        this.f22101a.m19244d(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: e */
    public final void mo20123e(int i, long j) throws IOException {
        this.f22101a.m19261b(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20143a(int i, Object obj, AbstractC3608gb gbVar) throws IOException {
        this.f22101a.mo19210a(i, (AbstractC3591fl) obj, gbVar);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: b */
    public final void mo20134b(int i, Object obj, AbstractC3608gb gbVar) throws IOException {
        zzen zzenVar = this.f22101a;
        zzenVar.mo19213a(i, 3);
        gbVar.mo20409a((AbstractC3608gb) ((AbstractC3591fl) obj), (AbstractC3652ho) zzenVar.f22563a);
        zzenVar.mo19213a(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20151a(int i) throws IOException {
        this.f22101a.mo19213a(i, 3);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: b */
    public final void mo20137b(int i) throws IOException {
        this.f22101a.mo19213a(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20144a(int i, Object obj) throws IOException {
        if (obj instanceof zzdu) {
            this.f22101a.mo19199b(i, (zzdu) obj);
        } else {
            this.f22101a.mo19211a(i, (AbstractC3591fl) obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20139a(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19237f(list.get(i4).intValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.mo19214a(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.mo19200b(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: b */
    public final void mo20131b(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19225i(list.get(i4).intValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.mo19193d(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.mo19192e(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: c */
    public final void mo20128c(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19241d(list.get(i4).longValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.mo19206a(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.mo19212a(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: d */
    public final void mo20125d(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19238e(list.get(i4).longValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.mo19206a(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.mo19212a(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: e */
    public final void mo20122e(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19230g(list.get(i4).longValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.mo19195c(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.mo19196c(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: f */
    public final void mo20120f(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19264b(list.get(i4).floatValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.m19275a(list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.m19273a(i, list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: g */
    public final void mo20119g(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19265b(list.get(i4).doubleValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.m19276a(list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.m19274a(i, list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: h */
    public final void mo20118h(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19220k(list.get(i4).intValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.mo19214a(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.mo19200b(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: i */
    public final void mo20117i(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19251b(list.get(i4).booleanValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.m19268a(list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.mo19207a(i, list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20141a(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (list instanceof AbstractC3571es) {
            AbstractC3571es esVar = (AbstractC3571es) list;
            while (i2 < list.size()) {
                Object b = esVar.mo20242b(i2);
                if (b instanceof String) {
                    this.f22101a.mo19208a(i, (String) b);
                } else {
                    this.f22101a.mo19209a(i, (zzdu) b);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.mo19208a(i, list.get(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: b */
    public final void mo20133b(int i, List<zzdu> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f22101a.mo19209a(i, list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: j */
    public final void mo20116j(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19233g(list.get(i4).intValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.mo19201b(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.mo19197c(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: k */
    public final void mo20115k(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19222j(list.get(i4).intValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.mo19193d(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.mo19192e(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: l */
    public final void mo20114l(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19226h(list.get(i4).longValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.mo19195c(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.mo19196c(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: m */
    public final void mo20113m(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19229h(list.get(i4).intValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.m19248c(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.m19244d(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: n */
    public final void mo20112n(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f22101a.mo19213a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzen.m19234f(list.get(i4).longValue());
            }
            this.f22101a.mo19201b(i3);
            while (i2 < list.size()) {
                this.f22101a.m19255b(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f22101a.m19261b(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final void mo20140a(int i, List<?> list, AbstractC3608gb gbVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            mo20143a(i, list.get(i2), gbVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: b */
    public final void mo20132b(int i, List<?> list, AbstractC3608gb gbVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            mo20134b(i, list.get(i2), gbVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3652ho
    /* renamed from: a */
    public final <K, V> void mo20146a(int i, C3583fd<K, V> fdVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f22101a.mo19213a(i, 2);
            this.f22101a.mo19201b(C3584fe.m20503a(fdVar, entry.getKey(), entry.getValue()));
            C3584fe.m20502a(this.f22101a, fdVar, entry.getKey(), entry.getValue());
        }
    }
}

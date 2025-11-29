package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhh implements zzlk {

    /* renamed from: a */
    public final zzhf f20558a;

    public zzhh(zzhf zzhfVar) {
        zzhx.m23541a(zzhfVar, "output");
        this.f20558a = zzhfVar;
        this.f20558a.f20550c = this;
    }

    /* renamed from: a */
    public static zzhh m23625a(zzhf zzhfVar) {
        zzhh zzhhVar = zzhfVar.f20550c;
        return zzhhVar != null ? zzhhVar : new zzhh(zzhfVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: b */
    public final int mo23119b() {
        return zzhv.zze.f20660l;
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: c */
    public final void mo23111c(int i, int i2) throws IOException {
        this.f20558a.mo23629e(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: d */
    public final void mo23107d(int i, long j) throws IOException {
        this.f20558a.mo23633c(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: e */
    public final void mo23105e(int i, int i2) throws IOException {
        this.f20558a.mo23629e(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: f */
    public final void mo23102f(int i, int i2) throws IOException {
        this.f20558a.mo23634c(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: g */
    public final void mo23100g(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23657k(list.get(i4).intValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.mo23651a(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.mo23637b(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: h */
    public final void mo23099h(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23663h(list.get(i4).longValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.mo23632c(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.mo23633c(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: i */
    public final void mo23098i(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23670g(list.get(i4).intValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.mo23638b(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.mo23634c(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: j */
    public final void mo23097j(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23659j(list.get(i4).intValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.mo23630d(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.mo23629e(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: k */
    public final void mo23096k(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23667g(list.get(i4).longValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.mo23632c(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.mo23633c(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: l */
    public final void mo23095l(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23675e(list.get(i4).longValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.mo23643a(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.mo23649a(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: m */
    public final void mo23094m(int i, List<Double> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23702b(list.get(i4).doubleValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.m23713a(list.get(i2).doubleValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.m23711a(i, list.get(i2).doubleValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: n */
    public final void mo23093n(int i, List<Float> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23701b(list.get(i4).floatValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.m23712a(list.get(i2).floatValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.m23710a(i, list.get(i2).floatValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: b */
    public final void mo23116b(int i, long j) throws IOException {
        this.f20558a.mo23649a(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: d */
    public final void mo23108d(int i, int i2) throws IOException {
        this.f20558a.m23681d(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: e */
    public final void mo23104e(int i, long j) throws IOException {
        this.f20558a.m23698b(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: f */
    public final void mo23101f(int i, List<Boolean> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23688b(list.get(i4).booleanValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.m23705a(list.get(i2).booleanValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.mo23644a(i, list.get(i2).booleanValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23129a(int i, long j) throws IOException {
        this.f20558a.mo23633c(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: b */
    public final void mo23117b(int i, int i2) throws IOException {
        this.f20558a.mo23637b(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: c */
    public final void mo23110c(int i, long j) throws IOException {
        this.f20558a.mo23649a(i, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: d */
    public final void mo23106d(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23671f(list.get(i4).longValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.m23692b(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.m23698b(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: e */
    public final void mo23103e(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23666h(list.get(i4).intValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.m23685c(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.m23681d(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: b */
    public final void mo23115b(int i, Object obj, zzjv zzjvVar) throws IOException {
        this.f20558a.mo23646a(i, (zzjg) obj, zzjvVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23131a(int i, float f) throws IOException {
        this.f20558a.m23710a(i, f);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: b */
    public final void mo23118b(int i) throws IOException {
        this.f20558a.mo23650a(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: c */
    public final void mo23109c(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23662i(list.get(i4).intValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.mo23630d(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.mo23629e(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23132a(int i, double d) throws IOException {
        this.f20558a.m23711a(i, d);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: b */
    public final void mo23112b(int i, List<Long> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23678d(list.get(i4).longValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.mo23643a(list.get(i2).longValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.mo23649a(i, list.get(i2).longValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23130a(int i, int i2) throws IOException {
        this.f20558a.mo23637b(i, i2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23120a(int i, boolean z) throws IOException {
        this.f20558a.mo23644a(i, z);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23124a(int i, String str) throws IOException {
        this.f20558a.mo23645a(i, str);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23128a(int i, zzgm zzgmVar) throws IOException {
        this.f20558a.mo23648a(i, zzgmVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23125a(int i, Object obj, zzjv zzjvVar) throws IOException {
        zzhf zzhfVar = this.f20558a;
        zzhfVar.mo23650a(i, 3);
        zzjvVar.mo23398a((zzjv) ((zzjg) obj), (zzlk) zzhfVar.f20550c);
        zzhfVar.mo23650a(i, 4);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23133a(int i) throws IOException {
        this.f20558a.mo23650a(i, 3);
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: b */
    public final void mo23114b(int i, List<String> list) throws IOException {
        int i2 = 0;
        if (list instanceof zzin) {
            zzin zzinVar = (zzin) list;
            while (i2 < list.size()) {
                Object b = zzinVar.mo23228b(i2);
                if (b instanceof String) {
                    this.f20558a.mo23645a(i, (String) b);
                } else {
                    this.f20558a.mo23648a(i, (zzgm) b);
                }
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.mo23645a(i, list.get(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23126a(int i, Object obj) throws IOException {
        if (obj instanceof zzgm) {
            this.f20558a.mo23636b(i, (zzgm) obj);
        } else {
            this.f20558a.mo23647a(i, (zzjg) obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23121a(int i, List<Integer> list, boolean z) throws IOException {
        int i2 = 0;
        if (z) {
            this.f20558a.mo23650a(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += zzhf.m23674f(list.get(i4).intValue());
            }
            this.f20558a.mo23638b(i3);
            while (i2 < list.size()) {
                this.f20558a.mo23651a(list.get(i2).intValue());
                i2++;
            }
            return;
        }
        while (i2 < list.size()) {
            this.f20558a.mo23637b(i, list.get(i2).intValue());
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: b */
    public final void mo23113b(int i, List<?> list, zzjv zzjvVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            mo23115b(i, list.get(i2), zzjvVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23123a(int i, List<zzgm> list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f20558a.mo23648a(i, list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final void mo23122a(int i, List<?> list, zzjv zzjvVar) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            mo23125a(i, list.get(i2), zzjvVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlk
    /* renamed from: a */
    public final <K, V> void mo23127a(int i, zzix<K, V> zzixVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f20558a.mo23650a(i, 2);
            this.f20558a.mo23638b(zziy.m23492a(zzixVar, entry.getKey(), entry.getValue()));
            zziy.m23493a(this.f20558a, zzixVar, entry.getKey(), entry.getValue());
        }
    }
}

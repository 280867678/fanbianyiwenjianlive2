package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.alipay.sdk.app.c.b;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.g;
import com.google.android.gms.internal.measurement.g8;
import com.google.android.gms.internal.measurement.k5;
import com.google.android.gms.internal.measurement.q3;
import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.internal.measurement.zzfo;
import com.niming.weipa.b.a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class p9 extends h9 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public p9(l9 l9Var) {
        super(l9Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object b(zzbr.c cVar, String str) {
        zzbr.e a2 = a(cVar, str);
        if (a2 == null) {
            return null;
        }
        if (a2.n()) {
            return a2.o();
        }
        if (a2.p()) {
            return Long.valueOf(a2.q());
        }
        if (a2.r()) {
            return Double.valueOf(a2.s());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(zzbr.j.a aVar, Object obj) {
        a0.a(obj);
        aVar.zza().k().l();
        if (obj instanceof String) {
            aVar.b((String) obj);
        } else if (obj instanceof Long) {
            aVar.b(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            aVar.a(((Double) obj).doubleValue());
        } else {
            b().u().a("Ignoring invalid (type) user attribute value", obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final byte[] c(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            b().u().a("Failed to gzip content", e);
            throw e;
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void d() {
        super.d();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void e() {
        super.e();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ Context f() {
        return super.f();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void g() {
        super.g();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ i h() {
        return super.h();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ u3 i() {
        return super.i();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ s9 j() {
        return super.j();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ k4 k() {
        return super.k();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ g l() {
        return super.l();
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ ga m() {
        return super.m();
    }

    @Override // com.google.android.gms.measurement.internal.j9
    public final /* bridge */ /* synthetic */ x9 n() {
        return super.n();
    }

    @Override // com.google.android.gms.measurement.internal.j9
    public final /* bridge */ /* synthetic */ p9 o() {
        return super.o();
    }

    @Override // com.google.android.gms.measurement.internal.j9
    public final /* bridge */ /* synthetic */ d p() {
        return super.p();
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ fa q() {
        return super.q();
    }

    @Override // com.google.android.gms.measurement.internal.j9
    public final /* bridge */ /* synthetic */ v4 r() {
        return super.r();
    }

    @Override // com.google.android.gms.measurement.internal.h9
    protected final boolean v() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public final List<Integer> w() {
        Map<String, String> a2 = o.a(this.f6524b.f());
        if (a2 == null || a2.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int intValue = o.T.a(null).intValue();
        for (Map.Entry<String, String> entry : a2.entrySet()) {
            if (entry.getKey().startsWith("measurement.id.")) {
                try {
                    int parseInt = Integer.parseInt(entry.getValue());
                    if (parseInt != 0) {
                        arrayList.add(Integer.valueOf(parseInt));
                        if (arrayList.size() >= intValue) {
                            b().x().a("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e) {
                    b().x().a("Experiment ID NumberFormatException", e);
                }
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final byte[] b(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr2 = new byte[1024];
            while (true) {
                int read = gZIPInputStream.read(bArr2);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr2, 0, read);
                } else {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (IOException e) {
            b().u().a("Failed to ungzip content", e);
            throw e;
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5
    public final /* bridge */ /* synthetic */ void c() {
        super.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(zzbr.e.a aVar, Object obj) {
        a0.a(obj);
        aVar.zza().k().l();
        if (obj instanceof String) {
            aVar.b((String) obj);
        } else if (obj instanceof Long) {
            aVar.a(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            aVar.a(((Double) obj).doubleValue());
        } else {
            b().u().a("Ignoring invalid (type) event param value", obj);
        }
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ w3 b() {
        return super.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static zzbr.e a(zzbr.c cVar, String str) {
        for (zzbr.e eVar : cVar.zza()) {
            if (eVar.zza().equals(str)) {
                return eVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(zzbr.c.a aVar, String str, Object obj) {
        List<zzbr.e> zza = aVar.zza();
        int i = 0;
        while (true) {
            if (i >= zza.size()) {
                i = -1;
                break;
            } else if (str.equals(zza.get(i).zza())) {
                break;
            } else {
                i++;
            }
        }
        zzbr.e.a a2 = zzbr.e.v().a(str);
        if (obj instanceof Long) {
            a2.a(((Long) obj).longValue());
        } else if (obj instanceof String) {
            a2.b((String) obj);
        } else if (obj instanceof Double) {
            a2.a(((Double) obj).doubleValue());
        }
        if (i >= 0) {
            aVar.a(i, a2);
        } else {
            aVar.a(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String a(zzbr.f fVar) {
        List<zzbr.e> zza;
        if (fVar == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (zzbr.g gVar : fVar.zza()) {
            if (gVar != null) {
                a(sb, 1);
                sb.append("bundle {\n");
                if (gVar.zza()) {
                    a(sb, 1, "protocol_version", Integer.valueOf(gVar.P()));
                }
                a(sb, 1, "platform", gVar.i0());
                if (gVar.p0()) {
                    a(sb, 1, "gmp_version", Long.valueOf(gVar.n()));
                }
                if (gVar.o()) {
                    a(sb, 1, "uploading_gmp_version", Long.valueOf(gVar.p()));
                }
                if (gVar.S()) {
                    a(sb, 1, "dynamite_version", Long.valueOf(gVar.T()));
                }
                if (gVar.J()) {
                    a(sb, 1, "config_version", Long.valueOf(gVar.K()));
                }
                a(sb, 1, "gmp_app_id", gVar.B());
                a(sb, 1, "admob_app_id", gVar.R());
                a(sb, 1, b.D0, gVar.n0());
                a(sb, 1, "app_version", gVar.o0());
                if (gVar.G()) {
                    a(sb, 1, "app_version_major", Integer.valueOf(gVar.H()));
                }
                a(sb, 1, "firebase_instance_id", gVar.F());
                if (gVar.w()) {
                    a(sb, 1, "dev_cert_hash", Long.valueOf(gVar.x()));
                }
                a(sb, 1, "app_store", gVar.m0());
                if (gVar.Y()) {
                    a(sb, 1, "upload_timestamp_millis", Long.valueOf(gVar.Z()));
                }
                if (gVar.a0()) {
                    a(sb, 1, "start_timestamp_millis", Long.valueOf(gVar.b0()));
                }
                if (gVar.c0()) {
                    a(sb, 1, "end_timestamp_millis", Long.valueOf(gVar.d0()));
                }
                if (gVar.e0()) {
                    a(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(gVar.f0()));
                }
                if (gVar.g0()) {
                    a(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(gVar.h0()));
                }
                a(sb, 1, "app_instance_id", gVar.v());
                a(sb, 1, "resettable_device_id", gVar.q());
                a(sb, 1, a.f8376a, gVar.I());
                a(sb, 1, "ds_id", gVar.N());
                if (gVar.r()) {
                    a(sb, 1, "limited_ad_tracking", Boolean.valueOf(gVar.s()));
                }
                a(sb, 1, "os_version", gVar.j0());
                a(sb, 1, "device_model", gVar.t());
                a(sb, 1, "user_default_language", gVar.u());
                if (gVar.k0()) {
                    a(sb, 1, "time_zone_offset_minutes", Integer.valueOf(gVar.l0()));
                }
                if (gVar.y()) {
                    a(sb, 1, "bundle_sequential_index", Integer.valueOf(gVar.z()));
                }
                if (gVar.C()) {
                    a(sb, 1, "service_upload", Boolean.valueOf(gVar.D()));
                }
                a(sb, 1, "health_monitor", gVar.A());
                if (gVar.L() && gVar.M() != 0) {
                    a(sb, 1, "android_id", Long.valueOf(gVar.M()));
                }
                if (gVar.O()) {
                    a(sb, 1, IjkMediaPlayer.f.l, Integer.valueOf(gVar.Q()));
                }
                List<zzbr.j> W = gVar.W();
                if (W != null) {
                    for (zzbr.j jVar : W) {
                        if (jVar != null) {
                            a(sb, 2);
                            sb.append("user_property {\n");
                            a(sb, 2, "set_timestamp_millis", jVar.zza() ? Long.valueOf(jVar.n()) : null);
                            a(sb, 2, "name", i().c(jVar.o()));
                            a(sb, 2, "string_value", jVar.q());
                            a(sb, 2, "int_value", jVar.r() ? Long.valueOf(jVar.s()) : null);
                            a(sb, 2, "double_value", jVar.v() ? Double.valueOf(jVar.w()) : null);
                            a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzbr.a> E = gVar.E();
                String n0 = gVar.n0();
                if (E != null) {
                    for (zzbr.a aVar : E) {
                        if (aVar != null) {
                            a(sb, 2);
                            sb.append("audience_membership {\n");
                            if (aVar.zza()) {
                                a(sb, 2, "audience_id", Integer.valueOf(aVar.n()));
                            }
                            if (aVar.r()) {
                                a(sb, 2, "new_audience", Boolean.valueOf(aVar.s()));
                            }
                            a(sb, 2, "current_data", aVar.o(), n0);
                            a(sb, 2, "previous_data", aVar.q(), n0);
                            a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzbr.c> U = gVar.U();
                if (U != null) {
                    for (zzbr.c cVar : U) {
                        if (cVar != null) {
                            a(sb, 2);
                            sb.append("event {\n");
                            a(sb, 2, "name", i().a(cVar.o()));
                            if (cVar.p()) {
                                a(sb, 2, "timestamp_millis", Long.valueOf(cVar.q()));
                            }
                            if (cVar.r()) {
                                a(sb, 2, "previous_timestamp_millis", Long.valueOf(cVar.s()));
                            }
                            if (cVar.v()) {
                                a(sb, 2, "count", Integer.valueOf(cVar.w()));
                            }
                            if (!(cVar.n() == 0 || (zza = cVar.zza()) == null)) {
                                for (zzbr.e eVar : zza) {
                                    if (eVar != null) {
                                        a(sb, 3);
                                        sb.append("param {\n");
                                        a(sb, 3, "name", i().b(eVar.zza()));
                                        a(sb, 3, "string_value", eVar.o());
                                        a(sb, 3, "int_value", eVar.p() ? Long.valueOf(eVar.q()) : null);
                                        a(sb, 3, "double_value", eVar.r() ? Double.valueOf(eVar.s()) : null);
                                        a(sb, 3);
                                        sb.append("}\n");
                                    }
                                }
                            }
                            a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                a(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String a(zzbj.b bVar) {
        if (bVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (bVar.zza()) {
            a(sb, 0, "filter_id", Integer.valueOf(bVar.n()));
        }
        a(sb, 0, "event_name", i().a(bVar.o()));
        String a2 = a(bVar.v(), bVar.w(), bVar.y());
        if (!a2.isEmpty()) {
            a(sb, 0, "filter_type", a2);
        }
        a(sb, 1, "event_count_filter", bVar.s());
        sb.append("  filters {\n");
        for (zzbj.c cVar : bVar.p()) {
            a(sb, 2, cVar);
        }
        a(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String a(zzbj.d dVar) {
        if (dVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (dVar.zza()) {
            a(sb, 0, "filter_id", Integer.valueOf(dVar.n()));
        }
        a(sb, 0, "property_name", i().c(dVar.o()));
        String a2 = a(dVar.q(), dVar.r(), dVar.v());
        if (!a2.isEmpty()) {
            a(sb, 0, "filter_type", a2);
        }
        a(sb, 1, dVar.p());
        sb.append("}\n");
        return sb.toString();
    }

    private static String a(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    private static void a(StringBuilder sb, int i, String str, zzbr.h hVar, String str2) {
        if (hVar != null) {
            a(sb, 3);
            sb.append(str);
            sb.append(" {\n");
            if (hVar.p() != 0) {
                a(sb, 4);
                sb.append("results: ");
                int i2 = 0;
                for (Long l : hVar.o()) {
                    i2++;
                    if (i2 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l);
                }
                sb.append('\n');
            }
            if (hVar.n() != 0) {
                a(sb, 4);
                sb.append("status: ");
                int i3 = 0;
                for (Long l2 : hVar.zza()) {
                    i3++;
                    if (i3 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l2);
                }
                sb.append('\n');
            }
            if (hVar.r() != 0) {
                a(sb, 4);
                sb.append("dynamic_filter_timestamps: {");
                int i4 = 0;
                for (zzbr.b bVar : hVar.q()) {
                    i4++;
                    if (i4 != 0) {
                        sb.append(", ");
                    }
                    sb.append(bVar.zza() ? Integer.valueOf(bVar.n()) : null);
                    sb.append(":");
                    sb.append(bVar.o() ? Long.valueOf(bVar.p()) : null);
                }
                sb.append("}\n");
            }
            if (hVar.v() != 0) {
                a(sb, 4);
                sb.append("sequence_filter_timestamps: {");
                int i5 = 0;
                for (zzbr.i iVar : hVar.s()) {
                    i5++;
                    if (i5 != 0) {
                        sb.append(", ");
                    }
                    sb.append(iVar.zza() ? Integer.valueOf(iVar.n()) : null);
                    sb.append(": [");
                    int i6 = 0;
                    for (Long l3 : iVar.o()) {
                        long longValue = l3.longValue();
                        i6++;
                        if (i6 != 0) {
                            sb.append(", ");
                        }
                        sb.append(longValue);
                    }
                    sb.append("]");
                }
                sb.append("}\n");
            }
            a(sb, 3);
            sb.append("}\n");
        }
    }

    private final void a(StringBuilder sb, int i, String str, zzbj.zzd zzdVar) {
        if (zzdVar != null) {
            a(sb, i);
            sb.append(str);
            sb.append(" {\n");
            if (zzdVar.zza()) {
                a(sb, i, "comparison_type", zzdVar.n().name());
            }
            if (zzdVar.o()) {
                a(sb, i, "match_as_float", Boolean.valueOf(zzdVar.p()));
            }
            a(sb, i, "comparison_value", zzdVar.r());
            a(sb, i, "min_comparison_value", zzdVar.v());
            a(sb, i, "max_comparison_value", zzdVar.x());
            a(sb, i);
            sb.append("}\n");
        }
    }

    private final void a(StringBuilder sb, int i, zzbj.c cVar) {
        if (cVar != null) {
            a(sb, i);
            sb.append("filter {\n");
            if (cVar.q()) {
                a(sb, i, "complement", Boolean.valueOf(cVar.r()));
            }
            a(sb, i, "param_name", i().b(cVar.s()));
            int i2 = i + 1;
            zzbj.zzf n = cVar.n();
            if (n != null) {
                a(sb, i2);
                sb.append("string_filter");
                sb.append(" {\n");
                if (n.zza()) {
                    a(sb, i2, "match_type", n.n().name());
                }
                a(sb, i2, "expression", n.p());
                if (n.q()) {
                    a(sb, i2, "case_sensitive", Boolean.valueOf(n.r()));
                }
                if (n.v() > 0) {
                    a(sb, i2 + 1);
                    sb.append("expression_list {\n");
                    for (String str : n.s()) {
                        a(sb, i2 + 2);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                a(sb, i2);
                sb.append("}\n");
            }
            a(sb, i2, "number_filter", cVar.p());
            a(sb, i);
            sb.append("}\n");
        }
    }

    private static void a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    private static void a(StringBuilder sb, int i, String str, Object obj) {
        if (obj != null) {
            a(sb, i + 1);
            sb.append(str);
            sb.append(": ");
            sb.append(obj);
            sb.append('\n');
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final <T extends Parcelable> T a(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(bArr, 0, bArr.length);
            obtain.setDataPosition(0);
            return creator.createFromParcel(obtain);
        } catch (SafeParcelReader.ParseException unused) {
            b().u().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final boolean a(zzan zzanVar, zzm zzmVar) {
        a0.a(zzanVar);
        a0.a(zzmVar);
        if (g8.a() && m().a(o.U0)) {
            return !TextUtils.isEmpty(zzmVar.p0) || !TextUtils.isEmpty(zzmVar.F0);
        }
        if (!TextUtils.isEmpty(zzmVar.p0) || !TextUtils.isEmpty(zzmVar.F0)) {
            return true;
        }
        q();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(List<Long> list, int i) {
        if (i >= (list.size() << 6)) {
            return false;
        }
        return ((1 << (i % 64)) & list.get(i / 64).longValue()) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Long> a(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i << 6) + i2;
                if (i3 < bitSet.length()) {
                    if (bitSet.get(i3)) {
                        j |= 1 << i2;
                    }
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List<Long> a(List<Long> list, List<Integer> list2) {
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                b().x().a("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    b().x().a("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        size = arrayList.size() - 1;
        while (size >= 0 && ((Long) arrayList.get(size)).longValue() == 0) {
            size--;
        }
        return arrayList.subList(0, size);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(l().b() - j) > j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final long a(byte[] bArr) {
        a0.a(bArr);
        j().g();
        MessageDigest z = s9.z();
        if (z != null) {
            return s9.a(z.digest(bArr));
        }
        b().u().a("Failed to get MD5");
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <Builder extends k5> Builder a(Builder builder, byte[] bArr) throws zzfo {
        q3 b2 = q3.b();
        if (b2 != null) {
            return (Builder) builder.a(bArr, b2);
        }
        return (Builder) builder.a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(zzbr.g.a aVar, String str) {
        if (aVar == null) {
            return -1;
        }
        for (int i = 0; i < aVar.n(); i++) {
            if (str.equals(aVar.d(i).o())) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.measurement.internal.x5, com.google.android.gms.measurement.internal.z5
    public final /* bridge */ /* synthetic */ y4 a() {
        return super.a();
    }
}

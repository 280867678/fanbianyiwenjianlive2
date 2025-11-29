package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.alipay.sdk.app.p114a.C1654b;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.internal.measurement.AbstractC3590fk;
import com.google.android.gms.internal.measurement.C3535dq;
import com.google.android.gms.internal.measurement.C3671ig;
import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.internal.measurement.zzfo;
import com.niming.weipa.p292a.AbstractC5211a;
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
/* renamed from: com.google.android.gms.measurement.internal.jp */
/* loaded from: classes.dex */
public final class C4108jp extends AbstractC4099jh {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C4108jp(C4103jl jlVar) {
        super(jlVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4099jh
    /* renamed from: a */
    protected final boolean mo18446a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18532a(zzbr.C3829j.C3830a aVar, Object obj) {
        C3156aa.m21635a(obj);
        aVar.m19300a().m19296b().m19293c();
        if (obj instanceof String) {
            aVar.m19294b((String) obj);
        } else if (obj instanceof Long) {
            aVar.m19295b(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            aVar.m19299a(((Double) obj).doubleValue());
        } else {
            mo18276C_().m19035I_().m19013a("Ignoring invalid (type) user attribute value", obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18535a(zzbr.C3819e.C3820a aVar, Object obj) {
        C3156aa.m21635a(obj);
        aVar.m19629a().m19625b().m19623c();
        if (obj instanceof String) {
            aVar.m19624b((String) obj);
        } else if (obj instanceof Long) {
            aVar.m19627a(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            aVar.m19628a(((Double) obj).doubleValue());
        } else {
            mo18276C_().m19035I_().m19013a("Ignoring invalid (type) event param value", obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static zzbr.C3819e m18536a(zzbr.C3815c cVar, String str) {
        for (zzbr.C3819e eVar : cVar.m19704a()) {
            if (eVar.m19652a().equals(str)) {
                return eVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Object m18517b(zzbr.C3815c cVar, String str) {
        zzbr.C3819e a = m18536a(cVar, str);
        if (a == null) {
            return null;
        }
        if (a.m19644b()) {
            return a.m19640c();
        }
        if (a.m19638d()) {
            return Long.valueOf(a.m19637e());
        }
        if (a.m19636f()) {
            return Double.valueOf(a.m19635g());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m18537a(zzbr.C3815c.C3816a aVar, String str, Object obj) {
        List<zzbr.C3819e> a = aVar.m19675a();
        int i = 0;
        while (true) {
            if (i >= a.size()) {
                i = -1;
                break;
            } else if (str.equals(a.get(i).m19652a())) {
                break;
            } else {
                i++;
            }
        }
        zzbr.C3819e.C3820a a2 = zzbr.C3819e.m19634h().m19626a(str);
        if (obj instanceof Long) {
            a2.m19627a(((Long) obj).longValue());
        } else if (obj instanceof String) {
            a2.m19624b((String) obj);
        } else if (obj instanceof Double) {
            a2.m19628a(((Double) obj).doubleValue());
        }
        if (i >= 0) {
            aVar.m19673a(i, a2);
        } else {
            aVar.m19670a(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final String m18534a(zzbr.C3821f fVar) {
        List<zzbr.C3819e> a;
        if (fVar == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (zzbr.C3823g gVar : fVar.m19622a()) {
            if (gVar != null) {
                m18529a(sb, 1);
                sb.append("bundle {\n");
                if (gVar.m19588a()) {
                    m18525a(sb, 1, "protocol_version", Integer.valueOf(gVar.m19550b()));
                }
                m18525a(sb, 1, "platform", gVar.m19458q());
                if (gVar.m19449z()) {
                    m18525a(sb, 1, "gmp_version", Long.valueOf(gVar.m19614A()));
                }
                if (gVar.m19613B()) {
                    m18525a(sb, 1, "uploading_gmp_version", Long.valueOf(gVar.m19612C()));
                }
                if (gVar.m19561ac()) {
                    m18525a(sb, 1, "dynamite_version", Long.valueOf(gVar.m19560ad()));
                }
                if (gVar.m19594U()) {
                    m18525a(sb, 1, "config_version", Long.valueOf(gVar.m19593V()));
                }
                m18525a(sb, 1, "gmp_app_id", gVar.m19602M());
                m18525a(sb, 1, "admob_app_id", gVar.m19562ab());
                m18525a(sb, 1, C1654b.f11264at, gVar.m19451x());
                m18525a(sb, 1, "app_version", gVar.m19450y());
                if (gVar.m19597R()) {
                    m18525a(sb, 1, "app_version_major", Integer.valueOf(gVar.m19596S()));
                }
                m18525a(sb, 1, "firebase_instance_id", gVar.m19598Q());
                if (gVar.m19607H()) {
                    m18525a(sb, 1, "dev_cert_hash", Long.valueOf(gVar.m19606I()));
                }
                m18525a(sb, 1, "app_store", gVar.m19452w());
                if (gVar.m19503g()) {
                    m18525a(sb, 1, "upload_timestamp_millis", Long.valueOf(gVar.m19496h()));
                }
                if (gVar.m19490i()) {
                    m18525a(sb, 1, "start_timestamp_millis", Long.valueOf(gVar.m19484j()));
                }
                if (gVar.m19478k()) {
                    m18525a(sb, 1, "end_timestamp_millis", Long.valueOf(gVar.m19473l()));
                }
                if (gVar.m19468m()) {
                    m18525a(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(gVar.m19465n()));
                }
                if (gVar.m19462o()) {
                    m18525a(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(gVar.m19459p()));
                }
                m18525a(sb, 1, "app_instance_id", gVar.m19608G());
                m18525a(sb, 1, "resettable_device_id", gVar.m19611D());
                m18525a(sb, 1, AbstractC5211a.f29083a, gVar.m19595T());
                m18525a(sb, 1, "ds_id", gVar.m19590Y());
                if (gVar.m19610E()) {
                    m18525a(sb, 1, "limited_ad_tracking", Boolean.valueOf(gVar.m19609F()));
                }
                m18525a(sb, 1, "os_version", gVar.m19457r());
                m18525a(sb, 1, "device_model", gVar.m19456s());
                m18525a(sb, 1, "user_default_language", gVar.m19455t());
                if (gVar.m19454u()) {
                    m18525a(sb, 1, "time_zone_offset_minutes", Integer.valueOf(gVar.m19453v()));
                }
                if (gVar.m19605J()) {
                    m18525a(sb, 1, "bundle_sequential_index", Integer.valueOf(gVar.m19604K()));
                }
                if (gVar.m19601N()) {
                    m18525a(sb, 1, "service_upload", Boolean.valueOf(gVar.m19600O()));
                }
                m18525a(sb, 1, "health_monitor", gVar.m19603L());
                if (gVar.m19592W() && gVar.m19591X() != 0) {
                    m18525a(sb, 1, "android_id", Long.valueOf(gVar.m19591X()));
                }
                if (gVar.m19589Z()) {
                    m18525a(sb, 1, IjkMediaPlayer.AbstractC7649e.f37798m, Integer.valueOf(gVar.m19563aa()));
                }
                List<zzbr.C3829j> e = gVar.m19519e();
                if (e != null) {
                    for (zzbr.C3829j jVar : e) {
                        if (jVar != null) {
                            m18529a(sb, 2);
                            sb.append("user_property {\n");
                            m18525a(sb, 2, "set_timestamp_millis", jVar.m19327a() ? Long.valueOf(jVar.m19319b()) : null);
                            m18525a(sb, 2, "name", mo18273F_().m19037c(jVar.m19313c()));
                            m18525a(sb, 2, "string_value", jVar.m19310e());
                            m18525a(sb, 2, "int_value", jVar.m19309f() ? Long.valueOf(jVar.m19308g()) : null);
                            m18525a(sb, 2, "double_value", jVar.m19307h() ? Double.valueOf(jVar.m19306i()) : null);
                            m18529a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzbr.C3811a> P = gVar.m19599P();
                String x = gVar.m19451x();
                if (P != null) {
                    for (zzbr.C3811a aVar : P) {
                        if (aVar != null) {
                            m18529a(sb, 2);
                            sb.append("audience_membership {\n");
                            if (aVar.m19739a()) {
                                m18525a(sb, 2, "audience_id", Integer.valueOf(aVar.m19730b()));
                            }
                            if (aVar.m19726f()) {
                                m18525a(sb, 2, "new_audience", Boolean.valueOf(aVar.m19725g()));
                            }
                            m18526a(sb, 2, "current_data", aVar.m19729c(), x);
                            m18526a(sb, 2, "previous_data", aVar.m19727e(), x);
                            m18529a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzbr.C3815c> c = gVar.m19538c();
                if (c != null) {
                    for (zzbr.C3815c cVar : c) {
                        if (cVar != null) {
                            m18529a(sb, 2);
                            sb.append("event {\n");
                            m18525a(sb, 2, "name", mo18273F_().m19041a(cVar.m19685c()));
                            if (cVar.m19684d()) {
                                m18525a(sb, 2, "timestamp_millis", Long.valueOf(cVar.m19683e()));
                            }
                            if (cVar.m19682f()) {
                                m18525a(sb, 2, "previous_timestamp_millis", Long.valueOf(cVar.m19681g()));
                            }
                            if (cVar.m19680h()) {
                                m18525a(sb, 2, "count", Integer.valueOf(cVar.m19679i()));
                            }
                            if (!(cVar.m19689b() == 0 || (a = cVar.m19704a()) == null)) {
                                for (zzbr.C3819e eVar : a) {
                                    if (eVar != null) {
                                        m18529a(sb, 3);
                                        sb.append("param {\n");
                                        m18525a(sb, 3, "name", mo18273F_().m19039b(eVar.m19652a()));
                                        m18525a(sb, 3, "string_value", eVar.m19640c());
                                        m18525a(sb, 3, "int_value", eVar.m19638d() ? Long.valueOf(eVar.m19637e()) : null);
                                        m18525a(sb, 3, "double_value", eVar.m19636f() ? Double.valueOf(eVar.m19635g()) : null);
                                        m18529a(sb, 3);
                                        sb.append("}\n");
                                    }
                                }
                            }
                            m18529a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                m18529a(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final String m18539a(zzbj.C3803b bVar) {
        if (bVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (bVar.m19809a()) {
            m18525a(sb, 0, "filter_id", Integer.valueOf(bVar.m19803b()));
        }
        m18525a(sb, 0, "event_name", mo18273F_().m19041a(bVar.m19802c()));
        String a = m18521a(bVar.m19797h(), bVar.m19796i(), bVar.m19794k());
        if (!a.isEmpty()) {
            m18525a(sb, 0, "filter_type", a);
        }
        m18527a(sb, 1, "event_count_filter", bVar.m19798g());
        sb.append("  filters {\n");
        for (zzbj.C3805c cVar : bVar.m19801d()) {
            m18528a(sb, 2, cVar);
        }
        m18529a(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final String m18538a(zzbj.C3807d dVar) {
        if (dVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (dVar.m19774a()) {
            m18525a(sb, 0, "filter_id", Integer.valueOf(dVar.m19771b()));
        }
        m18525a(sb, 0, "property_name", mo18273F_().m19037c(dVar.m19770c()));
        String a = m18521a(dVar.m19768e(), dVar.m19767f(), dVar.m19765h());
        if (!a.isEmpty()) {
            m18525a(sb, 0, "filter_type", a);
        }
        m18528a(sb, 1, dVar.m19769d());
        sb.append("}\n");
        return sb.toString();
    }

    /* renamed from: a */
    private static String m18521a(boolean z, boolean z2, boolean z3) {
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

    /* renamed from: a */
    private static void m18526a(StringBuilder sb, int i, String str, zzbr.C3825h hVar, String str2) {
        if (hVar != null) {
            m18529a(sb, 3);
            sb.append(str);
            sb.append(" {\n");
            if (hVar.m19371d() != 0) {
                m18529a(sb, 4);
                sb.append("results: ");
                int i2 = 0;
                for (Long l : hVar.m19374c()) {
                    i2++;
                    if (i2 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l);
                }
                sb.append('\n');
            }
            if (hVar.m19380b() != 0) {
                m18529a(sb, 4);
                sb.append("status: ");
                int i3 = 0;
                for (Long l2 : hVar.m19386a()) {
                    i3++;
                    if (i3 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l2);
                }
                sb.append('\n');
            }
            if (hVar.m19365f() != 0) {
                m18529a(sb, 4);
                sb.append("dynamic_filter_timestamps: {");
                int i4 = 0;
                for (zzbr.C3813b bVar : hVar.m19367e()) {
                    i4++;
                    if (i4 != 0) {
                        sb.append(", ");
                    }
                    sb.append(bVar.m19716a() ? Integer.valueOf(bVar.m19711b()) : null);
                    sb.append(":");
                    sb.append(bVar.m19710c() ? Long.valueOf(bVar.m19709d()) : null);
                }
                sb.append("}\n");
            }
            if (hVar.m19363h() != 0) {
                m18529a(sb, 4);
                sb.append("sequence_filter_timestamps: {");
                int i5 = 0;
                for (zzbr.C3827i iVar : hVar.m19364g()) {
                    i5++;
                    if (i5 != 0) {
                        sb.append(", ");
                    }
                    sb.append(iVar.m19347a() ? Integer.valueOf(iVar.m19339b()) : null);
                    sb.append(": [");
                    int i6 = 0;
                    for (Long l3 : iVar.m19337c()) {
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
            m18529a(sb, 3);
            sb.append("}\n");
        }
    }

    /* renamed from: a */
    private final void m18527a(StringBuilder sb, int i, String str, zzbj.zzd zzdVar) {
        if (zzdVar != null) {
            m18529a(sb, i);
            sb.append(str);
            sb.append(" {\n");
            if (zzdVar.m19761a()) {
                m18525a(sb, i, "comparison_type", zzdVar.m19760b().name());
            }
            if (zzdVar.m19759c()) {
                m18525a(sb, i, "match_as_float", Boolean.valueOf(zzdVar.m19758d()));
            }
            m18525a(sb, i, "comparison_value", zzdVar.m19756f());
            m18525a(sb, i, "min_comparison_value", zzdVar.m19754h());
            m18525a(sb, i, "max_comparison_value", zzdVar.m19752j());
            m18529a(sb, i);
            sb.append("}\n");
        }
    }

    /* renamed from: a */
    private final void m18528a(StringBuilder sb, int i, zzbj.C3805c cVar) {
        if (cVar != null) {
            m18529a(sb, i);
            sb.append("filter {\n");
            if (cVar.m19780e()) {
                m18525a(sb, i, "complement", Boolean.valueOf(cVar.m19779f()));
            }
            m18525a(sb, i, "param_name", mo18273F_().m19039b(cVar.m19778g()));
            int i2 = i + 1;
            zzbj.zzf b = cVar.m19783b();
            if (b != null) {
                m18529a(sb, i2);
                sb.append("string_filter");
                sb.append(" {\n");
                if (b.m19749a()) {
                    m18525a(sb, i2, "match_type", b.m19748b().name());
                }
                m18525a(sb, i2, "expression", b.m19746d());
                if (b.m19745e()) {
                    m18525a(sb, i2, "case_sensitive", Boolean.valueOf(b.m19744f()));
                }
                if (b.m19742h() > 0) {
                    m18529a(sb, i2 + 1);
                    sb.append("expression_list {\n");
                    for (String str : b.m19743g()) {
                        m18529a(sb, i2 + 2);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                m18529a(sb, i2);
                sb.append("}\n");
            }
            m18527a(sb, i2, "number_filter", cVar.m19781d());
            m18529a(sb, i);
            sb.append("}\n");
        }
    }

    /* renamed from: a */
    private static void m18529a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    /* renamed from: a */
    private static void m18525a(StringBuilder sb, int i, String str, Object obj) {
        if (obj != null) {
            m18529a(sb, i + 1);
            sb.append(str);
            sb.append(": ");
            sb.append(obj);
            sb.append('\n');
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final <T extends Parcelable> T m18519a(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(bArr, 0, bArr.length);
            obtain.setDataPosition(0);
            return creator.createFromParcel(obtain);
        } catch (SafeParcelReader.ParseException unused) {
            mo18276C_().m19035I_().m19014a("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final boolean m18531a(zzan zzanVar, zzm zzmVar) {
        C3156aa.m21635a(zzanVar);
        C3156aa.m21635a(zzmVar);
        if (C3671ig.m20066b() && mo18278A_().m18419a(C4132o.f23461aP)) {
            return !TextUtils.isEmpty(zzmVar.f23547b) || !TextUtils.isEmpty(zzmVar.f23563r);
        }
        if (!TextUtils.isEmpty(zzmVar.f23547b) || !TextUtils.isEmpty(zzmVar.f23563r)) {
            return true;
        }
        mo18247z_();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m18530a(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m18523a(List<Long> list, int i) {
        if (i >= (list.size() << 6)) {
            return false;
        }
        return ((1 << (i % 64)) & list.get(i / 64).longValue()) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static List<Long> m18524a(BitSet bitSet) {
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
    /* renamed from: a */
    public final List<Long> m18522a(List<Long> list, List<Integer> list2) {
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                mo18276C_().m19021e().m19013a("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    mo18276C_().m19021e().m19012a("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        int i = size;
        while (size2 >= 0 && ((Long) arrayList.get(size2)).longValue() == 0) {
            size2--;
            i = size2;
        }
        return arrayList.subList(0, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m18541a(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(mo18249l().mo21031a() - j) > j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final long m18520a(byte[] bArr) {
        C3156aa.m21635a(bArr);
        mo18274E_().mo18251j();
        MessageDigest e = C4111js.m18455e();
        if (e != null) {
            return C4111js.m18471a(e.digest(bArr));
        }
        mo18276C_().m19035I_().m19014a("Failed to get MD5");
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final byte[] m18516b(byte[] bArr) throws IOException {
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
            mo18276C_().m19035I_().m19013a("Failed to ungzip content", e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final byte[] m18515c(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            mo18276C_().m19035I_().m19013a("Failed to gzip content", e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public final List<Integer> m18518b() {
        Map<String, String> a = C4132o.m18355a(this.f23320a.mo18272G_());
        if (a == null || a.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int intValue = C4132o.f23434P.m19067a(null).intValue();
        for (Map.Entry<String, String> entry : a.entrySet()) {
            if (entry.getKey().startsWith("measurement.id.")) {
                try {
                    int parseInt = Integer.parseInt(entry.getValue());
                    if (parseInt != 0) {
                        arrayList.add(Integer.valueOf(parseInt));
                        if (arrayList.size() >= intValue) {
                            mo18276C_().m19021e().m19013a("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e) {
                    mo18276C_().m19021e().m19013a("Experiment ID NumberFormatException", e);
                }
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <Builder extends AbstractC3590fk> Builder m18540a(Builder builder, byte[] bArr) throws zzfo {
        C3535dq b = C3535dq.m20622b();
        if (b != null) {
            return (Builder) builder.mo20486a(bArr, b);
        }
        return (Builder) builder.mo20487a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m18533a(zzbr.C3823g.C3824a aVar, String str) {
        if (aVar == null) {
            return -1;
        }
        for (int i = 0; i < aVar.m19420e(); i++) {
            if (str.equals(aVar.m19424d(i).m19313c())) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: y_ */
    public final /* bridge */ /* synthetic */ C4108jp mo18511y_() {
        return super.mo18511y_();
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C4116jx mo18514d() {
        return super.mo18514d();
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: x_ */
    public final /* bridge */ /* synthetic */ C3929d mo18512x_() {
        return super.mo18512x_();
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: w_ */
    public final /* bridge */ /* synthetic */ C3978ev mo18513w_() {
        return super.mo18513w_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo18254g() {
        super.mo18254g();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo18253h() {
        super.mo18253h();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo18252i() {
        super.mo18252i();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo18251j() {
        super.mo18251j();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C4064i mo18250k() {
        return super.mo18250k();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC3319f mo18249l() {
        return super.mo18249l();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ Context mo18272G_() {
        return super.mo18272G_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3950du mo18273F_() {
        return super.mo18273F_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C4111js mo18274E_() {
        return super.mo18274E_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3981ey mo18275D_() {
        return super.mo18275D_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3952dw mo18276C_() {
        return super.mo18276C_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3967ek mo18277B_() {
        return super.mo18277B_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C4126kg mo18278A_() {
        return super.mo18278A_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C4125kf mo18247z_() {
        return super.mo18247z_();
    }
}

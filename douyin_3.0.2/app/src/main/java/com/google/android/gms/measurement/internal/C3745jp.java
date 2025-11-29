package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.alipay.sdk.app.p107a.C1442b;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.internal.measurement.AbstractC3227fk;
import com.google.android.gms.internal.measurement.C3172dq;
import com.google.android.gms.internal.measurement.C3308ig;
import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzbr;
import com.google.android.gms.internal.measurement.zzfo;
import com.niming.weipa.p268a.AbstractC4806a;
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
public final class C3745jp extends AbstractC3736jh {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3745jp(C3740jl jlVar) {
        super(jlVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3736jh
    /* renamed from: a */
    protected final boolean mo15861a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m15947a(zzbr.C3466j.C3467a aVar, Object obj) {
        C2793aa.m19050a(obj);
        aVar.m16715a().m16711b().m16708c();
        if (obj instanceof String) {
            aVar.m16709b((String) obj);
        } else if (obj instanceof Long) {
            aVar.m16710b(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            aVar.m16714a(((Double) obj).doubleValue());
        } else {
            mo15690D_().m16450J_().m16428a("Ignoring invalid (type) user attribute value", obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m15950a(zzbr.C3456e.C3457a aVar, Object obj) {
        C2793aa.m19050a(obj);
        aVar.m17044a().m17040b().m17038c();
        if (obj instanceof String) {
            aVar.m17039b((String) obj);
        } else if (obj instanceof Long) {
            aVar.m17042a(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            aVar.m17043a(((Double) obj).doubleValue());
        } else {
            mo15690D_().m16450J_().m16428a("Ignoring invalid (type) event param value", obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static zzbr.C3456e m15951a(zzbr.C3452c cVar, String str) {
        for (zzbr.C3456e eVar : cVar.m17119a()) {
            if (eVar.m17067a().equals(str)) {
                return eVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static Object m15932b(zzbr.C3452c cVar, String str) {
        zzbr.C3456e a = m15951a(cVar, str);
        if (a == null) {
            return null;
        }
        if (a.m17059b()) {
            return a.m17055c();
        }
        if (a.m17053d()) {
            return Long.valueOf(a.m17052e());
        }
        if (a.m17051f()) {
            return Double.valueOf(a.m17050g());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m15952a(zzbr.C3452c.C3453a aVar, String str, Object obj) {
        List<zzbr.C3456e> a = aVar.m17090a();
        int i = 0;
        while (true) {
            if (i >= a.size()) {
                i = -1;
                break;
            } else if (str.equals(a.get(i).m17067a())) {
                break;
            } else {
                i++;
            }
        }
        zzbr.C3456e.C3457a a2 = zzbr.C3456e.m17049h().m17041a(str);
        if (obj instanceof Long) {
            a2.m17042a(((Long) obj).longValue());
        } else if (obj instanceof String) {
            a2.m17039b((String) obj);
        } else if (obj instanceof Double) {
            a2.m17043a(((Double) obj).doubleValue());
        }
        if (i >= 0) {
            aVar.m17088a(i, a2);
        } else {
            aVar.m17085a(a2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final String m15949a(zzbr.C3458f fVar) {
        List<zzbr.C3456e> a;
        if (fVar == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (zzbr.C3460g gVar : fVar.m17037a()) {
            if (gVar != null) {
                m15944a(sb, 1);
                sb.append("bundle {\n");
                if (gVar.m17003a()) {
                    m15940a(sb, 1, "protocol_version", Integer.valueOf(gVar.m16965b()));
                }
                m15940a(sb, 1, "platform", gVar.m16873q());
                if (gVar.m16864z()) {
                    m15940a(sb, 1, "gmp_version", Long.valueOf(gVar.m17029A()));
                }
                if (gVar.m17028B()) {
                    m15940a(sb, 1, "uploading_gmp_version", Long.valueOf(gVar.m17027C()));
                }
                if (gVar.m16976ac()) {
                    m15940a(sb, 1, "dynamite_version", Long.valueOf(gVar.m16975ad()));
                }
                if (gVar.m17009U()) {
                    m15940a(sb, 1, "config_version", Long.valueOf(gVar.m17008V()));
                }
                m15940a(sb, 1, "gmp_app_id", gVar.m17017M());
                m15940a(sb, 1, "admob_app_id", gVar.m16977ab());
                m15940a(sb, 1, C1442b.f9734at, gVar.m16866x());
                m15940a(sb, 1, "app_version", gVar.m16865y());
                if (gVar.m17012R()) {
                    m15940a(sb, 1, "app_version_major", Integer.valueOf(gVar.m17011S()));
                }
                m15940a(sb, 1, "firebase_instance_id", gVar.m17013Q());
                if (gVar.m17022H()) {
                    m15940a(sb, 1, "dev_cert_hash", Long.valueOf(gVar.m17021I()));
                }
                m15940a(sb, 1, "app_store", gVar.m16867w());
                if (gVar.m16918g()) {
                    m15940a(sb, 1, "upload_timestamp_millis", Long.valueOf(gVar.m16911h()));
                }
                if (gVar.m16905i()) {
                    m15940a(sb, 1, "start_timestamp_millis", Long.valueOf(gVar.m16899j()));
                }
                if (gVar.m16893k()) {
                    m15940a(sb, 1, "end_timestamp_millis", Long.valueOf(gVar.m16888l()));
                }
                if (gVar.m16883m()) {
                    m15940a(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(gVar.m16880n()));
                }
                if (gVar.m16877o()) {
                    m15940a(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(gVar.m16874p()));
                }
                m15940a(sb, 1, "app_instance_id", gVar.m17023G());
                m15940a(sb, 1, "resettable_device_id", gVar.m17026D());
                m15940a(sb, 1, AbstractC4806a.f26845a, gVar.m17010T());
                m15940a(sb, 1, "ds_id", gVar.m17005Y());
                if (gVar.m17025E()) {
                    m15940a(sb, 1, "limited_ad_tracking", Boolean.valueOf(gVar.m17024F()));
                }
                m15940a(sb, 1, "os_version", gVar.m16872r());
                m15940a(sb, 1, "device_model", gVar.m16871s());
                m15940a(sb, 1, "user_default_language", gVar.m16870t());
                if (gVar.m16869u()) {
                    m15940a(sb, 1, "time_zone_offset_minutes", Integer.valueOf(gVar.m16868v()));
                }
                if (gVar.m17020J()) {
                    m15940a(sb, 1, "bundle_sequential_index", Integer.valueOf(gVar.m17019K()));
                }
                if (gVar.m17016N()) {
                    m15940a(sb, 1, "service_upload", Boolean.valueOf(gVar.m17015O()));
                }
                m15940a(sb, 1, "health_monitor", gVar.m17018L());
                if (gVar.m17007W() && gVar.m17006X() != 0) {
                    m15940a(sb, 1, "android_id", Long.valueOf(gVar.m17006X()));
                }
                if (gVar.m17004Z()) {
                    m15940a(sb, 1, IjkMediaPlayer.AbstractC6581e.f34280m, Integer.valueOf(gVar.m16978aa()));
                }
                List<zzbr.C3466j> e = gVar.m16934e();
                if (e != null) {
                    for (zzbr.C3466j jVar : e) {
                        if (jVar != null) {
                            m15944a(sb, 2);
                            sb.append("user_property {\n");
                            m15940a(sb, 2, "set_timestamp_millis", jVar.m16742a() ? Long.valueOf(jVar.m16734b()) : null);
                            m15940a(sb, 2, "name", mo15687G_().m16452c(jVar.m16728c()));
                            m15940a(sb, 2, "string_value", jVar.m16725e());
                            m15940a(sb, 2, "int_value", jVar.m16724f() ? Long.valueOf(jVar.m16723g()) : null);
                            m15940a(sb, 2, "double_value", jVar.m16722h() ? Double.valueOf(jVar.m16721i()) : null);
                            m15944a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzbr.C3448a> P = gVar.m17014P();
                String x = gVar.m16866x();
                if (P != null) {
                    for (zzbr.C3448a aVar : P) {
                        if (aVar != null) {
                            m15944a(sb, 2);
                            sb.append("audience_membership {\n");
                            if (aVar.m17154a()) {
                                m15940a(sb, 2, "audience_id", Integer.valueOf(aVar.m17145b()));
                            }
                            if (aVar.m17141f()) {
                                m15940a(sb, 2, "new_audience", Boolean.valueOf(aVar.m17140g()));
                            }
                            m15941a(sb, 2, "current_data", aVar.m17144c(), x);
                            m15941a(sb, 2, "previous_data", aVar.m17142e(), x);
                            m15944a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzbr.C3452c> c = gVar.m16953c();
                if (c != null) {
                    for (zzbr.C3452c cVar : c) {
                        if (cVar != null) {
                            m15944a(sb, 2);
                            sb.append("event {\n");
                            m15940a(sb, 2, "name", mo15687G_().m16456a(cVar.m17100c()));
                            if (cVar.m17099d()) {
                                m15940a(sb, 2, "timestamp_millis", Long.valueOf(cVar.m17098e()));
                            }
                            if (cVar.m17097f()) {
                                m15940a(sb, 2, "previous_timestamp_millis", Long.valueOf(cVar.m17096g()));
                            }
                            if (cVar.m17095h()) {
                                m15940a(sb, 2, "count", Integer.valueOf(cVar.m17094i()));
                            }
                            if (!(cVar.m17104b() == 0 || (a = cVar.m17119a()) == null)) {
                                for (zzbr.C3456e eVar : a) {
                                    if (eVar != null) {
                                        m15944a(sb, 3);
                                        sb.append("param {\n");
                                        m15940a(sb, 3, "name", mo15687G_().m16454b(eVar.m17067a()));
                                        m15940a(sb, 3, "string_value", eVar.m17055c());
                                        m15940a(sb, 3, "int_value", eVar.m17053d() ? Long.valueOf(eVar.m17052e()) : null);
                                        m15940a(sb, 3, "double_value", eVar.m17051f() ? Double.valueOf(eVar.m17050g()) : null);
                                        m15944a(sb, 3);
                                        sb.append("}\n");
                                    }
                                }
                            }
                            m15944a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                m15944a(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final String m15954a(zzbj.C3440b bVar) {
        if (bVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (bVar.m17224a()) {
            m15940a(sb, 0, "filter_id", Integer.valueOf(bVar.m17218b()));
        }
        m15940a(sb, 0, "event_name", mo15687G_().m16456a(bVar.m17217c()));
        String a = m15936a(bVar.m17212h(), bVar.m17211i(), bVar.m17209k());
        if (!a.isEmpty()) {
            m15940a(sb, 0, "filter_type", a);
        }
        m15942a(sb, 1, "event_count_filter", bVar.m17213g());
        sb.append("  filters {\n");
        for (zzbj.C3442c cVar : bVar.m17216d()) {
            m15943a(sb, 2, cVar);
        }
        m15944a(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final String m15953a(zzbj.C3444d dVar) {
        if (dVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (dVar.m17189a()) {
            m15940a(sb, 0, "filter_id", Integer.valueOf(dVar.m17186b()));
        }
        m15940a(sb, 0, "property_name", mo15687G_().m16452c(dVar.m17185c()));
        String a = m15936a(dVar.m17183e(), dVar.m17182f(), dVar.m17180h());
        if (!a.isEmpty()) {
            m15940a(sb, 0, "filter_type", a);
        }
        m15943a(sb, 1, dVar.m17184d());
        sb.append("}\n");
        return sb.toString();
    }

    /* renamed from: a */
    private static String m15936a(boolean z, boolean z2, boolean z3) {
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
    private static void m15941a(StringBuilder sb, int i, String str, zzbr.C3462h hVar, String str2) {
        if (hVar != null) {
            m15944a(sb, 3);
            sb.append(str);
            sb.append(" {\n");
            if (hVar.m16786d() != 0) {
                m15944a(sb, 4);
                sb.append("results: ");
                int i2 = 0;
                for (Long l : hVar.m16789c()) {
                    i2++;
                    if (i2 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l);
                }
                sb.append('\n');
            }
            if (hVar.m16795b() != 0) {
                m15944a(sb, 4);
                sb.append("status: ");
                int i3 = 0;
                for (Long l2 : hVar.m16801a()) {
                    i3++;
                    if (i3 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l2);
                }
                sb.append('\n');
            }
            if (hVar.m16780f() != 0) {
                m15944a(sb, 4);
                sb.append("dynamic_filter_timestamps: {");
                int i4 = 0;
                for (zzbr.C3450b bVar : hVar.m16782e()) {
                    i4++;
                    if (i4 != 0) {
                        sb.append(", ");
                    }
                    sb.append(bVar.m17131a() ? Integer.valueOf(bVar.m17126b()) : null);
                    sb.append(":");
                    sb.append(bVar.m17125c() ? Long.valueOf(bVar.m17124d()) : null);
                }
                sb.append("}\n");
            }
            if (hVar.m16778h() != 0) {
                m15944a(sb, 4);
                sb.append("sequence_filter_timestamps: {");
                int i5 = 0;
                for (zzbr.C3464i iVar : hVar.m16779g()) {
                    i5++;
                    if (i5 != 0) {
                        sb.append(", ");
                    }
                    sb.append(iVar.m16762a() ? Integer.valueOf(iVar.m16754b()) : null);
                    sb.append(": [");
                    int i6 = 0;
                    for (Long l3 : iVar.m16752c()) {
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
            m15944a(sb, 3);
            sb.append("}\n");
        }
    }

    /* renamed from: a */
    private final void m15942a(StringBuilder sb, int i, String str, zzbj.zzd zzdVar) {
        if (zzdVar != null) {
            m15944a(sb, i);
            sb.append(str);
            sb.append(" {\n");
            if (zzdVar.m17176a()) {
                m15940a(sb, i, "comparison_type", zzdVar.m17175b().name());
            }
            if (zzdVar.m17174c()) {
                m15940a(sb, i, "match_as_float", Boolean.valueOf(zzdVar.m17173d()));
            }
            m15940a(sb, i, "comparison_value", zzdVar.m17171f());
            m15940a(sb, i, "min_comparison_value", zzdVar.m17169h());
            m15940a(sb, i, "max_comparison_value", zzdVar.m17167j());
            m15944a(sb, i);
            sb.append("}\n");
        }
    }

    /* renamed from: a */
    private final void m15943a(StringBuilder sb, int i, zzbj.C3442c cVar) {
        if (cVar != null) {
            m15944a(sb, i);
            sb.append("filter {\n");
            if (cVar.m17195e()) {
                m15940a(sb, i, "complement", Boolean.valueOf(cVar.m17194f()));
            }
            m15940a(sb, i, "param_name", mo15687G_().m16454b(cVar.m17193g()));
            int i2 = i + 1;
            zzbj.zzf b = cVar.m17198b();
            if (b != null) {
                m15944a(sb, i2);
                sb.append("string_filter");
                sb.append(" {\n");
                if (b.m17164a()) {
                    m15940a(sb, i2, "match_type", b.m17163b().name());
                }
                m15940a(sb, i2, "expression", b.m17161d());
                if (b.m17160e()) {
                    m15940a(sb, i2, "case_sensitive", Boolean.valueOf(b.m17159f()));
                }
                if (b.m17157h() > 0) {
                    m15944a(sb, i2 + 1);
                    sb.append("expression_list {\n");
                    for (String str : b.m17158g()) {
                        m15944a(sb, i2 + 2);
                        sb.append(str);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                m15944a(sb, i2);
                sb.append("}\n");
            }
            m15942a(sb, i2, "number_filter", cVar.m17196d());
            m15944a(sb, i);
            sb.append("}\n");
        }
    }

    /* renamed from: a */
    private static void m15944a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    /* renamed from: a */
    private static void m15940a(StringBuilder sb, int i, String str, Object obj) {
        if (obj != null) {
            m15944a(sb, i + 1);
            sb.append(str);
            sb.append(": ");
            sb.append(obj);
            sb.append('\n');
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final <T extends Parcelable> T m15934a(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(bArr, 0, bArr.length);
            obtain.setDataPosition(0);
            return creator.createFromParcel(obtain);
        } catch (SafeParcelReader.ParseException unused) {
            mo15690D_().m16450J_().m16429a("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final boolean m15946a(zzan zzanVar, zzm zzmVar) {
        C2793aa.m19050a(zzanVar);
        C2793aa.m19050a(zzmVar);
        if (C3308ig.m17481b() && mo15692B_().m15834a(C3769o.f21435aP)) {
            return !TextUtils.isEmpty(zzmVar.f21521b) || !TextUtils.isEmpty(zzmVar.f21537r);
        }
        if (!TextUtils.isEmpty(zzmVar.f21521b) || !TextUtils.isEmpty(zzmVar.f21537r)) {
            return true;
        }
        mo15693A_();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15945a(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15938a(List<Long> list, int i) {
        if (i >= (list.size() << 6)) {
            return false;
        }
        return ((1 << (i % 64)) & list.get(i / 64).longValue()) != 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static List<Long> m15939a(BitSet bitSet) {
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
    public final List<Long> m15937a(List<Long> list, List<Integer> list2) {
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                mo15690D_().m16436e().m16428a("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    mo15690D_().m16436e().m16427a("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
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
    public final boolean m15956a(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(mo15663l().mo18446a() - j) > j2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final long m15935a(byte[] bArr) {
        C2793aa.m19050a(bArr);
        mo15688F_().mo15665j();
        MessageDigest e = C3748js.m15870e();
        if (e != null) {
            return C3748js.m15886a(e.digest(bArr));
        }
        mo15690D_().m16450J_().m16429a("Failed to get MD5");
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final byte[] m15931b(byte[] bArr) throws IOException {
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
            mo15690D_().m16450J_().m16428a("Failed to ungzip content", e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final byte[] m15930c(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            mo15690D_().m16450J_().m16428a("Failed to gzip content", e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    /* renamed from: b */
    public final List<Integer> m15933b() {
        Map<String, String> a = C3769o.m15770a(this.f21294a.mo15686H_());
        if (a == null || a.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int intValue = C3769o.f21408P.m16482a(null).intValue();
        for (Map.Entry<String, String> entry : a.entrySet()) {
            if (entry.getKey().startsWith("measurement.id.")) {
                try {
                    int parseInt = Integer.parseInt(entry.getValue());
                    if (parseInt != 0) {
                        arrayList.add(Integer.valueOf(parseInt));
                        if (arrayList.size() >= intValue) {
                            mo15690D_().m16436e().m16428a("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e) {
                    mo15690D_().m16436e().m16428a("Experiment ID NumberFormatException", e);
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
    public static <Builder extends AbstractC3227fk> Builder m15955a(Builder builder, byte[] bArr) throws zzfo {
        C3172dq b = C3172dq.m18037b();
        if (b != null) {
            return (Builder) builder.mo17901a(bArr, b);
        }
        return (Builder) builder.mo17902a(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m15948a(zzbr.C3460g.C3461a aVar, String str) {
        if (aVar == null) {
            return -1;
        }
        for (int i = 0; i < aVar.m16835e(); i++) {
            if (str.equals(aVar.m16839d(i).m16728c())) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C3745jp mo15926z_() {
        return super.mo15926z_();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C3753jx mo15929d() {
        return super.mo15929d();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: y_ */
    public final /* bridge */ /* synthetic */ C3566d mo15927y_() {
        return super.mo15927y_();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: x_ */
    public final /* bridge */ /* synthetic */ C3615ev mo15928x_() {
        return super.mo15928x_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo15666i() {
        super.mo15666i();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo15665j() {
        super.mo15665j();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C3701i mo15664k() {
        return super.mo15664k();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC2956f mo15663l() {
        return super.mo15663l();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final /* bridge */ /* synthetic */ Context mo15686H_() {
        return super.mo15686H_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ C3587du mo15687G_() {
        return super.mo15687G_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3748js mo15688F_() {
        return super.mo15688F_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C3618ey mo15689E_() {
        return super.mo15689E_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3589dw mo15690D_() {
        return super.mo15690D_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3604ek mo15691C_() {
        return super.mo15691C_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3763kg mo15692B_() {
        return super.mo15692B_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C3762kf mo15693A_() {
        return super.mo15693A_();
    }
}

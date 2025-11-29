package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.zzbv;
import com.google.android.gms.internal.measurement.zzcd;
import com.google.android.gms.internal.measurement.zzhi;
import com.google.android.gms.internal.measurement.zzig;
import com.google.android.gms.internal.measurement.zzjf;
import com.google.android.gms.internal.measurement.zzmh;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkt extends zzkm {
    public zzkt(zzkp zzkpVar) {
        super(zzkpVar);
    }

    /* renamed from: a */
    public final void m22055a(zzcd.zzk.zza zzaVar, Object obj) {
        Preconditions.m24858a(obj);
        zzaVar.m23968b().m23965l().m23964m();
        if (obj instanceof String) {
            zzaVar.m23966b((String) obj);
        } else if (obj instanceof Long) {
            zzaVar.m23967b(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzaVar.m23970a(((Double) obj).doubleValue());
        } else {
            mo22086h().m22576s().m22566a("Ignoring invalid (type) user attribute value", obj);
        }
    }

    /* renamed from: b */
    public final Object m22037b(zzcd.zzc zzcVar, String str) {
        zzcd.zze a = m22059a(zzcVar, str);
        if (a == null) {
            return null;
        }
        if (a.m24331p()) {
            return a.m24330q();
        }
        if (a.m24329r()) {
            return Long.valueOf(a.m24328s());
        }
        if (a.m24325v()) {
            return Double.valueOf(a.m24324w());
        }
        if (!zzmh.m22998a() || !m22337l().m21929a(zzat.f21121Ba) || a.m24322y() <= 0) {
            return null;
        }
        List<zzcd.zze> x = a.m24323x();
        ArrayList arrayList = new ArrayList();
        for (zzcd.zze zzeVar : x) {
            if (zzeVar != null) {
                Bundle bundle = new Bundle();
                for (zzcd.zze zzeVar2 : zzeVar.m24323x()) {
                    if (zzeVar2.m24331p()) {
                        bundle.putString(zzeVar2.m24332o(), zzeVar2.m24330q());
                    } else if (zzeVar2.m24329r()) {
                        bundle.putLong(zzeVar2.m24332o(), zzeVar2.m24328s());
                    } else if (zzeVar2.m24325v()) {
                        bundle.putDouble(zzeVar2.m24332o(), zzeVar2.m24324w());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* renamed from: c */
    public final byte[] m22035c(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            mo22086h().m22576s().m22566a("Failed to gzip content", e);
            throw e;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzkm
    /* renamed from: u */
    public final boolean mo21953u() {
        return false;
    }

    @Nullable
    /* renamed from: v */
    public final List<Integer> m22034v() {
        Map<String, String> a = zzat.m22687a(this.f21903b.mo22088f());
        if (a == null || a.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int intValue = zzat.f21150Q.m22624a(null).intValue();
        for (Map.Entry<String, String> entry : a.entrySet()) {
            if (entry.getKey().startsWith("measurement.id.")) {
                try {
                    int parseInt = Integer.parseInt(entry.getValue());
                    if (parseInt != 0) {
                        arrayList.add(Integer.valueOf(parseInt));
                        if (arrayList.size() >= intValue) {
                            mo22086h().m22573v().m22566a("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                            break;
                        }
                        continue;
                    } else {
                        continue;
                    }
                } catch (NumberFormatException e) {
                    mo22086h().m22573v().m22566a("Experiment ID NumberFormatException", e);
                }
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m22058a(zzcd.zze.zza zzaVar, Object obj) {
        Preconditions.m24858a(obj);
        zzaVar.m24317b().m24315l().m24314m().m24312o();
        if (obj instanceof String) {
            zzaVar.m24316b((String) obj);
        } else if (obj instanceof Long) {
            zzaVar.m24320a(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            zzaVar.m24321a(((Double) obj).doubleValue());
        } else if (!zzmh.m22998a() || !m22337l().m21929a(zzat.f21121Ba) || !(obj instanceof Bundle[])) {
            mo22086h().m22576s().m22566a("Ignoring invalid (type) event param value", obj);
        } else {
            zzaVar.m24318a(m22038a((Bundle[]) obj));
        }
    }

    /* renamed from: a */
    public static zzcd.zze m22059a(zzcd.zzc zzcVar, String str) {
        for (zzcd.zze zzeVar : zzcVar.m24395b()) {
            if (zzeVar.m24332o().equals(str)) {
                return zzeVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final zzcd.zzc m22053a(zzak zzakVar) {
        zzcd.zzc.zza b = zzcd.zzc.m24382w().m24370b(zzakVar.f21091e);
        Iterator<String> it = zzakVar.f21092f.iterator();
        while (it.hasNext()) {
            String next = it.next();
            zzcd.zze.zza a = zzcd.zze.m24356A().mo23810a(next);
            m22058a(a, zzakVar.f21092f.m22741a(next));
            b.m24375a(a);
        }
        return (zzcd.zzc) b.mo23467z();
    }

    /* renamed from: b */
    public final byte[] m22036b(byte[] bArr) throws IOException {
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
            mo22086h().m22576s().m22566a("Failed to ungzip content", e);
            throw e;
        }
    }

    /* renamed from: a */
    public final void m22060a(zzcd.zzc.zza zzaVar, String str, Object obj) {
        List<zzcd.zze> b = zzaVar.m24372b();
        int i = 0;
        while (true) {
            if (i >= b.size()) {
                i = -1;
                break;
            } else if (str.equals(b.get(i).m24332o())) {
                break;
            } else {
                i++;
            }
        }
        zzcd.zze.zza a = zzcd.zze.m24356A().mo23810a(str);
        if (obj instanceof Long) {
            a.m24320a(((Long) obj).longValue());
        } else if (obj instanceof String) {
            a.m24316b((String) obj);
        } else if (obj instanceof Double) {
            a.m24321a(((Double) obj).doubleValue());
        } else if (zzmh.m22998a() && m22337l().m21929a(zzat.f21121Ba) && (obj instanceof Bundle[])) {
            a.m24318a(m22038a((Bundle[]) obj));
        }
        if (i >= 0) {
            zzaVar.m24378a(i, a);
        } else {
            zzaVar.m24375a(a);
        }
    }

    /* renamed from: a */
    public final String m22057a(zzcd.zzf zzfVar) {
        if (zzfVar == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (zzcd.zzg zzgVar : zzfVar.m24309b()) {
            if (zzgVar != null) {
                m22050a(sb, 1);
                sb.append("bundle {\n");
                if (zzgVar.m24248b()) {
                    m22046a(sb, 1, "protocol_version", Integer.valueOf(zzgVar.m24279Q()));
                }
                m22046a(sb, 1, "platform", zzgVar.m24302Aa());
                if (zzgVar.m24288Ha()) {
                    m22046a(sb, 1, "gmp_version", Long.valueOf(zzgVar.m24154o()));
                }
                if (zzgVar.m24150p()) {
                    m22046a(sb, 1, "uploading_gmp_version", Long.valueOf(zzgVar.m24146q()));
                }
                if (zzgVar.m24276T()) {
                    m22046a(sb, 1, "dynamite_version", Long.valueOf(zzgVar.m24275U()));
                }
                if (zzgVar.m24285K()) {
                    m22046a(sb, 1, "config_version", Long.valueOf(zzgVar.m24284L()));
                }
                m22046a(sb, 1, "gmp_app_id", zzgVar.m24299C());
                m22046a(sb, 1, "admob_app_id", zzgVar.m24277S());
                m22046a(sb, 1, "app_id", zzgVar.m24301B());
                m22046a(sb, 1, "app_version", zzgVar.m24126z());
                if (zzgVar.m24289H()) {
                    m22046a(sb, 1, "app_version_major", Integer.valueOf(zzgVar.m24287I()));
                }
                m22046a(sb, 1, "firebase_instance_id", zzgVar.m24291G());
                if (zzgVar.m24134v()) {
                    m22046a(sb, 1, "dev_cert_hash", Long.valueOf(zzgVar.m24132w()));
                }
                m22046a(sb, 1, "app_store", zzgVar.m24290Ga());
                if (zzgVar.m24143qa()) {
                    m22046a(sb, 1, "upload_timestamp_millis", Long.valueOf(zzgVar.m24141ra()));
                }
                if (zzgVar.m24139sa()) {
                    m22046a(sb, 1, "start_timestamp_millis", Long.valueOf(zzgVar.m24137ta()));
                }
                if (zzgVar.m24135ua()) {
                    m22046a(sb, 1, "end_timestamp_millis", Long.valueOf(zzgVar.m24133va()));
                }
                if (zzgVar.m24131wa()) {
                    m22046a(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(zzgVar.m24129xa()));
                }
                if (zzgVar.m24127ya()) {
                    m22046a(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(zzgVar.m24125za()));
                }
                m22046a(sb, 1, "app_instance_id", zzgVar.m24136u());
                m22046a(sb, 1, "resettable_device_id", zzgVar.m24142r());
                m22046a(sb, 1, "device_id", zzgVar.m24286J());
                m22046a(sb, 1, "ds_id", zzgVar.m24281O());
                if (zzgVar.m24140s()) {
                    m22046a(sb, 1, "limited_ad_tracking", Boolean.valueOf(zzgVar.m24138t()));
                }
                m22046a(sb, 1, "os_version", zzgVar.m24300Ba());
                m22046a(sb, 1, "device_model", zzgVar.m24298Ca());
                m22046a(sb, 1, "user_default_language", zzgVar.m24296Da());
                if (zzgVar.m24294Ea()) {
                    m22046a(sb, 1, "time_zone_offset_minutes", Integer.valueOf(zzgVar.m24292Fa()));
                }
                if (zzgVar.m24130x()) {
                    m22046a(sb, 1, "bundle_sequential_index", Integer.valueOf(zzgVar.m24128y()));
                }
                if (zzgVar.m24297D()) {
                    m22046a(sb, 1, "service_upload", Boolean.valueOf(zzgVar.m24295E()));
                }
                m22046a(sb, 1, "health_monitor", zzgVar.m24303A());
                if (!m22337l().m21929a(zzat.f21135Ia) && zzgVar.m24283M() && zzgVar.m24282N() != 0) {
                    m22046a(sb, 1, "android_id", Long.valueOf(zzgVar.m24282N()));
                }
                if (zzgVar.m24280P()) {
                    m22046a(sb, 1, IjkMediaPlayer.OnNativeInvokeListener.ARG_RETRY_COUNTER, Integer.valueOf(zzgVar.m24278R()));
                }
                if (zzgVar.m24273W()) {
                    m22046a(sb, 1, "consent_signals", zzgVar.m24272X());
                }
                List<zzcd.zzk> oa = zzgVar.m24151oa();
                if (oa != null) {
                    for (zzcd.zzk zzkVar : oa) {
                        if (zzkVar != null) {
                            m22050a(sb, 2);
                            sb.append("user_property {\n");
                            Double d = null;
                            m22046a(sb, 2, "set_timestamp_millis", zzkVar.m23988b() ? Long.valueOf(zzkVar.m23981o()) : null);
                            m22046a(sb, 2, VUserManagerService.TAG_NAME, m22340e().m22592c(zzkVar.m23980p()));
                            m22046a(sb, 2, "string_value", zzkVar.m23978r());
                            m22046a(sb, 2, "int_value", zzkVar.m23977s() ? Long.valueOf(zzkVar.m23976t()) : null);
                            if (zzkVar.m23975u()) {
                                d = Double.valueOf(zzkVar.m23974v());
                            }
                            m22046a(sb, 2, "double_value", d);
                            m22050a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzcd.zza> F = zzgVar.m24293F();
                String B = zzgVar.m24301B();
                if (F != null) {
                    for (zzcd.zza zzaVar : F) {
                        if (zzaVar != null) {
                            m22050a(sb, 2);
                            sb.append("audience_membership {\n");
                            if (zzaVar.m24436b()) {
                                m22046a(sb, 2, "audience_id", Integer.valueOf(zzaVar.m24432o()));
                            }
                            if (zzaVar.m24428s()) {
                                m22046a(sb, 2, "new_audience", Boolean.valueOf(zzaVar.m24427t()));
                            }
                            m22047a(sb, 2, "current_data", zzaVar.m24431p(), B);
                            if (zzaVar.m24430q()) {
                                m22047a(sb, 2, "previous_data", zzaVar.m24429r(), B);
                            }
                            m22050a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<zzcd.zzc> ea = zzgVar.m24208ea();
                if (ea != null) {
                    for (zzcd.zzc zzcVar : ea) {
                        if (zzcVar != null) {
                            m22050a(sb, 2);
                            sb.append("event {\n");
                            m22046a(sb, 2, VUserManagerService.TAG_NAME, m22340e().m22596a(zzcVar.m24389p()));
                            if (zzcVar.m24388q()) {
                                m22046a(sb, 2, "timestamp_millis", Long.valueOf(zzcVar.m24387r()));
                            }
                            if (zzcVar.m24386s()) {
                                m22046a(sb, 2, "previous_timestamp_millis", Long.valueOf(zzcVar.m24385t()));
                            }
                            if (zzcVar.m24384u()) {
                                m22046a(sb, 2, "count", Integer.valueOf(zzcVar.m24383v()));
                            }
                            if (zzcVar.m24390o() != 0) {
                                m22045a(sb, 2, zzcVar.m24395b());
                            }
                            m22050a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                m22050a(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    /* renamed from: a */
    public final String m22062a(zzbv.zzb zzbVar) {
        if (zzbVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (zzbVar.m24545b()) {
            m22046a(sb, 0, "filter_id", Integer.valueOf(zzbVar.m24543o()));
        }
        m22046a(sb, 0, "event_name", m22340e().m22596a(zzbVar.m24542p()));
        String a = m22041a(zzbVar.m24537u(), zzbVar.m24536v(), zzbVar.m24534x());
        if (!a.isEmpty()) {
            m22046a(sb, 0, "filter_type", a);
        }
        if (zzbVar.m24539s()) {
            m22048a(sb, 1, "event_count_filter", zzbVar.m24538t());
        }
        if (zzbVar.m24540r() > 0) {
            sb.append("  filters {\n");
            for (zzbv.zzc zzcVar : zzbVar.m24541q()) {
                m22049a(sb, 2, zzcVar);
            }
        }
        m22050a(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    /* renamed from: a */
    public final String m22061a(zzbv.zze zzeVar) {
        if (zzeVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (zzeVar.m24500b()) {
            m22046a(sb, 0, "filter_id", Integer.valueOf(zzeVar.m24499o()));
        }
        m22046a(sb, 0, "property_name", m22340e().m22592c(zzeVar.m24498p()));
        String a = m22041a(zzeVar.m24496r(), zzeVar.m24495s(), zzeVar.m24493u());
        if (!a.isEmpty()) {
            m22046a(sb, 0, "filter_type", a);
        }
        m22049a(sb, 1, zzeVar.m24497q());
        sb.append("}\n");
        return sb.toString();
    }

    /* renamed from: a */
    public static String m22041a(boolean z, boolean z2, boolean z3) {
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
    public final void m22045a(StringBuilder sb, int i, List<zzcd.zze> list) {
        if (list != null) {
            int i2 = i + 1;
            for (zzcd.zze zzeVar : list) {
                if (zzeVar != null) {
                    m22050a(sb, i2);
                    sb.append("param {\n");
                    Double d = null;
                    if (!zzmh.m22998a() || !m22337l().m21929a(zzat.f21218za)) {
                        m22046a(sb, i2, VUserManagerService.TAG_NAME, m22340e().m22593b(zzeVar.m24332o()));
                        m22046a(sb, i2, "string_value", zzeVar.m24330q());
                        m22046a(sb, i2, "int_value", zzeVar.m24329r() ? Long.valueOf(zzeVar.m24328s()) : null);
                        if (zzeVar.m24325v()) {
                            d = Double.valueOf(zzeVar.m24324w());
                        }
                        m22046a(sb, i2, "double_value", d);
                    } else {
                        m22046a(sb, i2, VUserManagerService.TAG_NAME, zzeVar.m24339b() ? m22340e().m22593b(zzeVar.m24332o()) : null);
                        m22046a(sb, i2, "string_value", zzeVar.m24331p() ? zzeVar.m24330q() : null);
                        m22046a(sb, i2, "int_value", zzeVar.m24329r() ? Long.valueOf(zzeVar.m24328s()) : null);
                        if (zzeVar.m24325v()) {
                            d = Double.valueOf(zzeVar.m24324w());
                        }
                        m22046a(sb, i2, "double_value", d);
                        if (zzeVar.m24322y() > 0) {
                            m22045a(sb, i2, zzeVar.m24323x());
                        }
                    }
                    m22050a(sb, i2);
                    sb.append("}\n");
                }
            }
        }
    }

    /* renamed from: a */
    public static void m22047a(StringBuilder sb, int i, String str, zzcd.zzi zziVar, String str2) {
        if (zziVar != null) {
            m22050a(sb, 3);
            sb.append(str);
            sb.append(" {\n");
            if (zziVar.m24027q() != 0) {
                m22050a(sb, 4);
                sb.append("results: ");
                int i2 = 0;
                for (Long l : zziVar.m24028p()) {
                    i2++;
                    if (i2 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l);
                }
                sb.append('\n');
            }
            if (zziVar.m24029o() != 0) {
                m22050a(sb, 4);
                sb.append("status: ");
                int i3 = 0;
                for (Long l2 : zziVar.m24042b()) {
                    i3++;
                    if (i3 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l2);
                }
                sb.append('\n');
            }
            if (zziVar.m24025s() != 0) {
                m22050a(sb, 4);
                sb.append("dynamic_filter_timestamps: {");
                int i4 = 0;
                for (zzcd.zzb zzbVar : zziVar.m24026r()) {
                    i4++;
                    if (i4 != 0) {
                        sb.append(", ");
                    }
                    sb.append(zzbVar.m24417b() ? Integer.valueOf(zzbVar.m24415o()) : null);
                    sb.append(":");
                    sb.append(zzbVar.m24414p() ? Long.valueOf(zzbVar.m24413q()) : null);
                }
                sb.append("}\n");
            }
            if (zziVar.m24023u() != 0) {
                m22050a(sb, 4);
                sb.append("sequence_filter_timestamps: {");
                int i5 = 0;
                for (zzcd.zzj zzjVar : zziVar.m24024t()) {
                    i5++;
                    if (i5 != 0) {
                        sb.append(", ");
                    }
                    sb.append(zzjVar.m24007b() ? Integer.valueOf(zzjVar.m24004o()) : null);
                    sb.append(": [");
                    int i6 = 0;
                    for (Long l3 : zzjVar.m24003p()) {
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
            m22050a(sb, 3);
            sb.append("}\n");
        }
    }

    /* renamed from: a */
    public static void m22048a(StringBuilder sb, int i, String str, zzbv.zzd zzdVar) {
        if (zzdVar != null) {
            m22050a(sb, i);
            sb.append(str);
            sb.append(" {\n");
            if (zzdVar.m24516b()) {
                m22046a(sb, i, "comparison_type", zzdVar.m24515o().name());
            }
            if (zzdVar.m24514p()) {
                m22046a(sb, i, "match_as_float", Boolean.valueOf(zzdVar.m24513q()));
            }
            if (zzdVar.m24512r()) {
                m22046a(sb, i, "comparison_value", zzdVar.m24511s());
            }
            if (zzdVar.m24510t()) {
                m22046a(sb, i, "min_comparison_value", zzdVar.m24509u());
            }
            if (zzdVar.m24508v()) {
                m22046a(sb, i, "max_comparison_value", zzdVar.m24507w());
            }
            m22050a(sb, i);
            sb.append("}\n");
        }
    }

    /* renamed from: a */
    public final void m22049a(StringBuilder sb, int i, zzbv.zzc zzcVar) {
        if (zzcVar != null) {
            m22050a(sb, i);
            sb.append("filter {\n");
            if (zzcVar.m24522r()) {
                m22046a(sb, i, "complement", Boolean.valueOf(zzcVar.m24521s()));
            }
            if (zzcVar.m24520t()) {
                m22046a(sb, i, "param_name", m22340e().m22593b(zzcVar.m24519u()));
            }
            if (zzcVar.m24526b()) {
                int i2 = i + 1;
                zzbv.zzf o = zzcVar.m24525o();
                if (o != null) {
                    m22050a(sb, i2);
                    sb.append("string_filter");
                    sb.append(" {\n");
                    if (o.m24490b()) {
                        m22046a(sb, i2, "match_type", o.m24489o().name());
                    }
                    if (o.m24488p()) {
                        m22046a(sb, i2, "expression", o.m24487q());
                    }
                    if (o.m24486r()) {
                        m22046a(sb, i2, "case_sensitive", Boolean.valueOf(o.m24485s()));
                    }
                    if (o.m24483u() > 0) {
                        m22050a(sb, i2 + 1);
                        sb.append("expression_list {\n");
                        for (String str : o.m24484t()) {
                            m22050a(sb, i2 + 2);
                            sb.append(str);
                            sb.append("\n");
                        }
                        sb.append("}\n");
                    }
                    m22050a(sb, i2);
                    sb.append("}\n");
                }
            }
            if (zzcVar.m24524p()) {
                m22048a(sb, i + 1, "number_filter", zzcVar.m24523q());
            }
            m22050a(sb, i);
            sb.append("}\n");
        }
    }

    /* renamed from: a */
    public static void m22050a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    /* renamed from: a */
    public static void m22046a(StringBuilder sb, int i, String str, Object obj) {
        if (obj != null) {
            m22050a(sb, i + 1);
            sb.append(str);
            sb.append(": ");
            sb.append(obj);
            sb.append('\n');
        }
    }

    /* renamed from: a */
    public final <T extends Parcelable> T m22039a(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(bArr, 0, bArr.length);
            obtain.setDataPosition(0);
            return creator.createFromParcel(obtain);
        } catch (SafeParcelReader.ParseException unused) {
            mo22086h().m22576s().m22567a("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }

    @WorkerThread
    /* renamed from: a */
    public static boolean m22052a(zzar zzarVar, zzn zznVar) {
        Preconditions.m24858a(zzarVar);
        Preconditions.m24858a(zznVar);
        return !TextUtils.isEmpty(zznVar.f21969b) || !TextUtils.isEmpty(zznVar.f21985r);
    }

    /* renamed from: a */
    public static boolean m22051a(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* renamed from: a */
    public static boolean m22043a(List<Long> list, int i) {
        if (i >= (list.size() << 6)) {
            return false;
        }
        return ((1 << (i % 64)) & list.get(i / 64).longValue()) != 0;
    }

    /* renamed from: a */
    public static List<Long> m22044a(BitSet bitSet) {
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

    /* renamed from: a */
    public final List<Long> m22042a(List<Long> list, List<Integer> list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                mo22086h().m22573v().m22566a("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    mo22086h().m22573v().m22565a("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(intValue, Long.valueOf(((Long) arrayList.get(intValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            size = size2;
            i = size;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    /* renamed from: a */
    public final boolean m22063a(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(mo22132a().mo24756b() - j) > j2;
    }

    @WorkerThread
    /* renamed from: a */
    public final long m22040a(byte[] bArr) {
        Preconditions.m24858a(bArr);
        m22339j().mo22342c();
        MessageDigest u = zzkx.m21960u();
        if (u != null) {
            return zzkx.m21985a(u.digest(bArr));
        }
        mo22086h().m22576s().m22567a("Failed to get MD5");
        return 0L;
    }

    /* renamed from: a */
    public static <Builder extends zzjf> Builder m22054a(Builder builder, byte[] bArr) throws zzig {
        zzhi b = zzhi.m23622b();
        if (b != null) {
            return (Builder) builder.mo23468a(bArr, b);
        }
        return (Builder) builder.mo23469a(bArr);
    }

    /* renamed from: a */
    public static int m22056a(zzcd.zzg.zza zzaVar, String str) {
        if (zzaVar == null) {
            return -1;
        }
        for (int i = 0; i < zzaVar.m24070o(); i++) {
            if (str.equals(zzaVar.m24100d(i).m23980p())) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public static List<zzcd.zze> m22038a(Bundle[] bundleArr) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : bundleArr) {
            if (bundle != null) {
                zzcd.zze.zza A = zzcd.zze.m24356A();
                for (String str : bundle.keySet()) {
                    zzcd.zze.zza a = zzcd.zze.m24356A().mo23810a(str);
                    Object obj = bundle.get(str);
                    if (obj instanceof Long) {
                        a.m24320a(((Long) obj).longValue());
                    } else if (obj instanceof String) {
                        a.m24316b((String) obj);
                    } else if (obj instanceof Double) {
                        a.m24321a(((Double) obj).doubleValue());
                    }
                    A.m24319a(a);
                }
                if (A.m24313n() > 0) {
                    arrayList.add((zzcd.zze) A.mo23467z());
                }
            }
        }
        return arrayList;
    }
}

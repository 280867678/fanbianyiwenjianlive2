package tencent.p558r7;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.zip.GZIPOutputStream;
import tencent.p217g7.C2141b;
import tencent.p279i7.C2384c;
import tencent.p465o7.AbstractC3823k6;
import tencent.p465o7.AbstractC3884o7;
import tencent.p465o7.AbstractC3990v8;
import tencent.p465o7.C3671a4;
import tencent.p465o7.C3681b;
import tencent.p465o7.C3685b3;
import tencent.p465o7.C3686b4;
import tencent.p465o7.C3731e4;
import tencent.p465o7.C3745f3;
import tencent.p465o7.C3746f4;
import tencent.p465o7.C3764g7;
import tencent.p465o7.C3821k4;
import tencent.p465o7.C3825k8;
import tencent.p465o7.C3829kc;
import tencent.p465o7.C3836l4;
import tencent.p465o7.C3851m4;
import tencent.p465o7.C3914q7;
import tencent.p465o7.C3926r4;
import tencent.p465o7.C3956t4;
import tencent.p465o7.C3971u4;
import tencent.p465o7.C3984v2;
import tencent.p465o7.C3986v4;
import tencent.p465o7.C4015x3;
import tencent.p465o7.C4042z2;
import tencent.p465o7.C4043z3;
import tencent.p465o7.C4052zc;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.ja */
/* loaded from: classes.dex */
public final class C4883ja extends AbstractC5026v9 {
    public C4883ja(C4859ha haVar) {
        super(haVar);
    }

    /* renamed from: B */
    public static AbstractC3990v8 m4147B(AbstractC3990v8 v8Var, byte[] bArr) {
        C3764g7 g7Var = C3764g7.f15667c;
        if (g7Var == null) {
            synchronized (C3764g7.class) {
                g7Var = C3764g7.f15667c;
                if (g7Var == null) {
                    g7Var = AbstractC3884o7.m5816b(C3764g7.class);
                    C3764g7.f15667c = g7Var;
                }
            }
        }
        if (g7Var != null) {
            AbstractC3823k6 k6Var = (AbstractC3823k6) v8Var;
            Objects.requireNonNull(k6Var);
            C3914q7 q7Var = (C3914q7) k6Var;
            q7Var.m5790h(bArr, 0, bArr.length, g7Var);
            return q7Var;
        }
        AbstractC3823k6 k6Var2 = (AbstractC3823k6) v8Var;
        Objects.requireNonNull(k6Var2);
        C3914q7 q7Var2 = (C3914q7) k6Var2;
        q7Var2.m5790h(bArr, 0, bArr.length, C3764g7.m6183a());
        return q7Var2;
    }

    /* renamed from: F */
    public static List m4143F(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    /* renamed from: J */
    public static boolean m4139J(List list, int i) {
        if (i >= ((C3825k8) list).f15750c * 64) {
            return false;
        }
        return ((1 << (i % 64)) & ((Long) ((C3825k8) list).get(i / 64)).longValue()) != 0;
    }

    /* renamed from: L */
    public static boolean m4137L(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    /* renamed from: N */
    public static final void m4135N(C3671a4 a4Var, String str, Object obj) {
        List u = a4Var.m6402u();
        int i = 0;
        while (true) {
            if (i >= u.size()) {
                i = -1;
                break;
            } else if (str.equals(((C3746f4) u.get(i)).m6205y())) {
                break;
            } else {
                i++;
            }
        }
        C3731e4 w = C3746f4.m6207w();
        w.m6279m(str);
        if (obj instanceof Long) {
            w.m6280l(((Long) obj).longValue());
        }
        if (i >= 0) {
            if (a4Var.f16030c) {
                a4Var.m5787k();
                a4Var.f16030c = false;
            }
            C3686b4.m6384B((C3686b4) a4Var.f16029b, i, (C3746f4) w.m5789i());
            return;
        }
        a4Var.m6408o(w);
    }

    /* renamed from: l */
    public static final boolean m4134l(C5016v vVar, C4991sa saVar) {
        Objects.requireNonNull(vVar, "null reference");
        return !TextUtils.isEmpty(saVar.f19404b) || !TextUtils.isEmpty(saVar.f19419q);
    }

    /* renamed from: m */
    public static final C3746f4 m4133m(C3686b4 b4Var, String str) {
        for (C3746f4 f4Var : b4Var.m6385A()) {
            if (f4Var.m6205y().equals(str)) {
                return f4Var;
            }
        }
        return null;
    }

    /* renamed from: n */
    public static final Object m4132n(C3686b4 b4Var, String str) {
        C3746f4 m = m4133m(b4Var, str);
        if (m == null) {
            return null;
        }
        if (m.m6212P()) {
            return m.m6204z();
        }
        if (m.m6214N()) {
            return Long.valueOf(m.m6208v());
        }
        if (m.m6216L()) {
            return Double.valueOf(m.m6211s());
        }
        if (m.m6209u() <= 0) {
            return null;
        }
        List<C3746f4> A = m.m6227A();
        ArrayList arrayList = new ArrayList();
        for (C3746f4 f4Var : A) {
            if (f4Var != null) {
                Bundle bundle = new Bundle();
                for (C3746f4 f4Var2 : f4Var.m6227A()) {
                    if (f4Var2.m6212P()) {
                        bundle.putString(f4Var2.m6205y(), f4Var2.m6204z());
                    } else if (f4Var2.m6214N()) {
                        bundle.putLong(f4Var2.m6205y(), f4Var2.m6208v());
                    } else if (f4Var2.m6216L()) {
                        bundle.putDouble(f4Var2.m6205y(), f4Var2.m6211s());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    /* renamed from: q */
    public static final void m4129q(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    /* renamed from: r */
    public static final String m4128r(boolean z, boolean z2, boolean z3) {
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

    /* renamed from: s */
    public static final void m4127s(StringBuilder sb, int i, String str, C3926r4 r4Var) {
        if (r4Var != null) {
            m4129q(sb, 3);
            sb.append(str);
            sb.append(" {\n");
            if (r4Var.m5749t() != 0) {
                m4129q(sb, 4);
                sb.append("results: ");
                int i2 = 0;
                for (Long l : r4Var.m5761C()) {
                    i2++;
                    if (i2 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l);
                }
                sb.append('\n');
            }
            if (r4Var.m5747v() != 0) {
                m4129q(sb, 4);
                sb.append("status: ");
                int i3 = 0;
                for (Long l2 : r4Var.m5759E()) {
                    i3++;
                    if (i3 != 0) {
                        sb.append(", ");
                    }
                    sb.append(l2);
                }
                sb.append('\n');
            }
            if (r4Var.m5750s() != 0) {
                m4129q(sb, 4);
                sb.append("dynamic_filter_timestamps: {");
                int i4 = 0;
                for (C4043z3 z3Var : r4Var.m5762B()) {
                    i4++;
                    if (i4 != 0) {
                        sb.append(", ");
                    }
                    sb.append(z3Var.m5489z() ? Integer.valueOf(z3Var.m5496s()) : null);
                    sb.append(":");
                    sb.append(z3Var.m5490y() ? Long.valueOf(z3Var.m5495t()) : null);
                }
                sb.append("}\n");
            }
            if (r4Var.m5748u() != 0) {
                m4129q(sb, 4);
                sb.append("sequence_filter_timestamps: {");
                int i5 = 0;
                for (C3956t4 t4Var : r4Var.m5760D()) {
                    i5++;
                    if (i5 != 0) {
                        sb.append(", ");
                    }
                    sb.append(t4Var.m5696A() ? Integer.valueOf(t4Var.m5694t()) : null);
                    sb.append(": [");
                    int i6 = 0;
                    for (Long l3 : t4Var.m5690x()) {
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
            m4129q(sb, 3);
            sb.append("}\n");
        }
    }

    /* renamed from: t */
    public static final void m4126t(StringBuilder sb, int i, String str, Object obj) {
        if (obj != null) {
            m4129q(sb, i + 1);
            sb.append(str);
            sb.append(": ");
            sb.append(obj);
            sb.append('\n');
        }
    }

    /* renamed from: u */
    public static final void m4125u(StringBuilder sb, int i, String str, C4042z2 z2Var) {
        if (z2Var != null) {
            m4129q(sb, i);
            sb.append(str);
            sb.append(" {\n");
            if (z2Var.m5498y()) {
                int D = z2Var.m5505D();
                m4126t(sb, i, "comparison_type", D != 1 ? D != 2 ? D != 3 ? D != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
            }
            if (z2Var.m5508A()) {
                m4126t(sb, i, "match_as_float", Boolean.valueOf(z2Var.m5499x()));
            }
            if (z2Var.m5497z()) {
                m4126t(sb, i, "comparison_value", z2Var.m5502u());
            }
            if (z2Var.m5506C()) {
                m4126t(sb, i, "min_comparison_value", z2Var.m5500w());
            }
            if (z2Var.m5507B()) {
                m4126t(sb, i, "max_comparison_value", z2Var.m5501v());
            }
            m4129q(sb, i);
            sb.append("}\n");
        }
    }

    /* renamed from: v */
    public static int m4124v(C3836l4 l4Var, String str) {
        for (int i = 0; i < ((C3851m4) l4Var.f16029b).m5878s1(); i++) {
            if (str.equals(((C3851m4) l4Var.f16029b).m5956H1(i).m5624x())) {
                return i;
            }
        }
        return -1;
    }

    /* renamed from: A */
    public final C3686b4 m4148A(C4956q qVar) {
        C3671a4 w = C3686b4.m6368w();
        long j = qVar.f19307e;
        if (w.f16030c) {
            w.m5787k();
            w.f16030c = false;
        }
        C3686b4.m6377I((C3686b4) w.f16029b, j);
        for (String str : qVar.f19308f.f19427a.keySet()) {
            C3731e4 w2 = C3746f4.m6207w();
            w2.m6279m(str);
            Object z = qVar.f19308f.m3937z(str);
            Objects.requireNonNull(z, "null reference");
            m4141H(w2, z);
            w.m6408o(w2);
        }
        return (C3686b4) w.m5789i();
    }

    /* renamed from: C */
    public final String m4146C(C3821k4 k4Var) {
        StringBuilder T = outline.m3646T("\nbatch {\n");
        for (C3851m4 m4Var : k4Var.m6090v()) {
            if (m4Var != null) {
                m4129q(T, 1);
                T.append("bundle {\n");
                if (m4Var.m5903g1()) {
                    m4126t(T, 1, "protocol_version", Integer.valueOf(m4Var.m5885p1()));
                }
                C4052zc.m5444b();
                if (this.f18755a.f18955g.m4241v(null, C4924n3.f19131F0) && m4Var.m5897j1()) {
                    m4126t(T, 1, "session_stitching_token", m4Var.m5970D());
                }
                m4126t(T, 1, "platform", m4Var.m5976B());
                if (m4Var.m5911c1()) {
                    m4126t(T, 1, "gmp_version", Long.valueOf(m4Var.m5860y1()));
                }
                if (m4Var.m5889n1()) {
                    m4126t(T, 1, "uploading_gmp_version", Long.valueOf(m4Var.m5968D1()));
                }
                if (m4Var.m5915a1()) {
                    m4126t(T, 1, "dynamite_version", Long.valueOf(m4Var.m5866w1()));
                }
                if (m4Var.m5921X0()) {
                    m4126t(T, 1, "config_version", Long.valueOf(m4Var.m5872u1()));
                }
                m4126t(T, 1, "gmp_app_id", m4Var.m5862y());
                m4126t(T, 1, "admob_app_id", m4Var.m5953I1());
                m4126t(T, 1, "app_id", m4Var.m5950J1());
                m4126t(T, 1, "app_version", m4Var.m5877t());
                if (m4Var.m5925V0()) {
                    m4126t(T, 1, "app_version_major", Integer.valueOf(m4Var.m5934R()));
                }
                m4126t(T, 1, "firebase_instance_id", m4Var.m5865x());
                if (m4Var.m5917Z0()) {
                    m4126t(T, 1, "dev_cert_hash", Long.valueOf(m4Var.m5869v1()));
                }
                m4126t(T, 1, "app_store", m4Var.m5880s());
                if (m4Var.m5891m1()) {
                    m4126t(T, 1, "upload_timestamp_millis", Long.valueOf(m4Var.m5971C1()));
                }
                if (m4Var.m5895k1()) {
                    m4126t(T, 1, "start_timestamp_millis", Long.valueOf(m4Var.m5974B1()));
                }
                if (m4Var.m5913b1()) {
                    m4126t(T, 1, "end_timestamp_millis", Long.valueOf(m4Var.m5863x1()));
                }
                if (m4Var.m5905f1()) {
                    m4126t(T, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(m4Var.m5977A1()));
                }
                if (m4Var.m5907e1()) {
                    m4126t(T, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(m4Var.m5857z1()));
                }
                m4126t(T, 1, "app_instance_id", m4Var.m5947K1());
                m4126t(T, 1, "resettable_device_id", m4Var.m5973C());
                m4126t(T, 1, "ds_id", m4Var.m5868w());
                if (m4Var.m5909d1()) {
                    m4126t(T, 1, "limited_ad_tracking", Boolean.valueOf(m4Var.m5884q0()));
                }
                m4126t(T, 1, UMCommonContent.f4386x, m4Var.m5979A());
                m4126t(T, 1, "device_model", m4Var.m5871v());
                m4126t(T, 1, "user_default_language", m4Var.m5967E());
                if (m4Var.m5893l1()) {
                    m4126t(T, 1, "time_zone_offset_minutes", Integer.valueOf(m4Var.m5881r1()));
                }
                if (m4Var.m5923W0()) {
                    m4126t(T, 1, "bundle_sequential_index", Integer.valueOf(m4Var.m5933R0()));
                }
                if (m4Var.m5899i1()) {
                    m4126t(T, 1, "service_upload", Boolean.valueOf(m4Var.m5882r0()));
                }
                m4126t(T, 1, "health_monitor", m4Var.m5859z());
                if (!this.f18755a.f18955g.m4241v(null, C4924n3.f19173h0) && m4Var.m5927U0() && m4Var.m5875t1() != 0) {
                    m4126t(T, 1, "android_id", Long.valueOf(m4Var.m5875t1()));
                }
                if (m4Var.m5901h1()) {
                    m4126t(T, 1, IjkMediaPlayer.OnNativeInvokeListener.ARG_RETRY_COUNTER, Integer.valueOf(m4Var.m5883q1()));
                }
                if (m4Var.m5919Y0()) {
                    m4126t(T, 1, "consent_signals", m4Var.m5874u());
                }
                List<C3986v4> H = m4Var.m5958H();
                if (H != null) {
                    for (C3986v4 v4Var : H) {
                        if (v4Var != null) {
                            m4129q(T, 2);
                            T.append("user_property {\n");
                            m4126t(T, 2, "set_timestamp_millis", v4Var.m5631J() ? Long.valueOf(v4Var.m5627u()) : null);
                            m4126t(T, 2, "name", this.f18755a.f18961m.m3921f(v4Var.m5624x()));
                            m4126t(T, 2, "string_value", v4Var.m5623y());
                            m4126t(T, 2, "int_value", v4Var.m5632I() ? Long.valueOf(v4Var.m5628t()) : null);
                            m4126t(T, 2, "double_value", v4Var.m5633H() ? Double.valueOf(v4Var.m5629s()) : null);
                            m4129q(T, 2);
                            T.append("}\n");
                        }
                    }
                }
                List<C4015x3> F = m4Var.m5964F();
                if (F != null) {
                    for (C4015x3 x3Var : F) {
                        if (x3Var != null) {
                            m4129q(T, 2);
                            T.append("audience_membership {\n");
                            if (x3Var.m5580C()) {
                                m4126t(T, 2, "audience_id", Integer.valueOf(x3Var.m5577s()));
                            }
                            if (x3Var.m5579D()) {
                                m4126t(T, 2, "new_audience", Boolean.valueOf(x3Var.m5581B()));
                            }
                            m4127s(T, 2, "current_data", x3Var.m5574v());
                            if (x3Var.m5578E()) {
                                m4127s(T, 2, "previous_data", x3Var.m5573w());
                            }
                            m4129q(T, 2);
                            T.append("}\n");
                        }
                    }
                }
                List<C3686b4> G = m4Var.m5961G();
                if (G != null) {
                    for (C3686b4 b4Var : G) {
                        if (b4Var != null) {
                            m4129q(T, 2);
                            T.append("event {\n");
                            m4126t(T, 2, "name", this.f18755a.f18961m.m3923d(b4Var.m6365z()));
                            if (b4Var.m6374L()) {
                                m4126t(T, 2, "timestamp_millis", Long.valueOf(b4Var.m6369v()));
                            }
                            if (b4Var.m6375K()) {
                                m4126t(T, 2, "previous_timestamp_millis", Long.valueOf(b4Var.m6370u()));
                            }
                            if (b4Var.m6376J()) {
                                m4126t(T, 2, "count", Integer.valueOf(b4Var.m6372s()));
                            }
                            if (b4Var.m6371t() != 0) {
                                m4131o(T, 2, b4Var.m6385A());
                            }
                            m4129q(T, 2);
                            T.append("}\n");
                        }
                    }
                }
                m4129q(T, 1);
                T.append("}\n");
            }
        }
        T.append("}\n");
        return T.toString();
    }

    /* renamed from: D */
    public final String m4145D(C3685b3 b3Var) {
        StringBuilder T = outline.m3646T("\nproperty_filter {\n");
        if (b3Var.m6395B()) {
            m4126t(T, 0, "filter_id", Integer.valueOf(b3Var.m6393s()));
        }
        m4126t(T, 0, "property_name", this.f18755a.f18961m.m3921f(b3Var.m6389w()));
        String r = m4128r(b3Var.m6387y(), b3Var.m6386z(), b3Var.m6396A());
        if (!r.isEmpty()) {
            m4126t(T, 0, "filter_type", r);
        }
        m4130p(T, 1, b3Var.m6392t());
        T.append("}\n");
        return T.toString();
    }

    /* renamed from: E */
    public final List m4144E(List list, List list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() < 0) {
                this.f18755a.mo4174d().f19581i.m3908b("Ignoring negative bit index to be cleared", num);
            } else {
                int intValue = num.intValue() / 64;
                if (intValue >= arrayList.size()) {
                    this.f18755a.mo4174d().f19581i.m3907c("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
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

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0055, code lost:
        r4 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
        if ((r3 instanceof android.os.Parcelable[]) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
        r3 = (android.os.Parcelable[]) r3;
        r5 = r3.length;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
        if (r7 >= r5) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
        r8 = r3[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
        if ((r8 instanceof android.os.Bundle) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
        r4.add(m4142G((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
        if ((r3 instanceof java.util.ArrayList) == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007b, code lost:
        r3 = (java.util.ArrayList) r3;
        r5 = r3.size();
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0082, code lost:
        if (r7 >= r5) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
        r8 = r3.get(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008a, code lost:
        if ((r8 instanceof android.os.Bundle) == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
        r4.add(m4142G((android.os.Bundle) r8, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009a, code lost:
        if ((r3 instanceof android.os.Bundle) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009c, code lost:
        r4.add(m4142G((android.os.Bundle) r3, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a5, code lost:
        r0.put(r2, r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x004f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x000d A[SYNTHETIC] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map m4142G(android.os.Bundle r11, boolean r12) {
        /*
            r10 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Set r1 = r11.keySet()
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Laa
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r11.get(r2)
            tencent.o7.kc r4 = tencent.p465o7.C3829kc.f15772b
            tencent.o7.lc r4 = r4.mo5443c()
            r4.mo5853c()
            tencent.r7.i5 r4 = r10.f18755a
            tencent.r7.g r4 = r4.f18955g
            r5 = 0
            tencent.r7.m3 r6 = tencent.p558r7.C4924n3.f19179k0
            boolean r4 = r4.m4241v(r5, r6)
            if (r4 == 0) goto L40
            boolean r4 = r3 instanceof android.os.Parcelable[]
            if (r4 != 0) goto L53
            boolean r4 = r3 instanceof java.util.ArrayList
            if (r4 != 0) goto L53
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto L4d
            goto L53
        L40:
            boolean r4 = r3 instanceof android.os.Bundle[]
            if (r4 != 0) goto L53
            boolean r4 = r3 instanceof java.util.ArrayList
            if (r4 != 0) goto L53
            boolean r4 = r3 instanceof android.os.Bundle
            if (r4 == 0) goto L4d
            goto L53
        L4d:
            if (r3 == 0) goto Ld
            r0.put(r2, r3)
            goto Ld
        L53:
            if (r12 == 0) goto Ld
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            boolean r5 = r3 instanceof android.os.Parcelable[]
            r6 = 0
            if (r5 == 0) goto L77
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            int r5 = r3.length
            r7 = r6
        L63:
            if (r7 >= r5) goto La5
            r8 = r3[r7]
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L74
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.Map r8 = r10.m4142G(r8, r6)
            r4.add(r8)
        L74:
            int r7 = r7 + 1
            goto L63
        L77:
            boolean r5 = r3 instanceof java.util.ArrayList
            if (r5 == 0) goto L98
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r5 = r3.size()
            r7 = r6
        L82:
            if (r7 >= r5) goto La5
            java.lang.Object r8 = r3.get(r7)
            boolean r9 = r8 instanceof android.os.Bundle
            if (r9 == 0) goto L95
            android.os.Bundle r8 = (android.os.Bundle) r8
            java.util.Map r8 = r10.m4142G(r8, r6)
            r4.add(r8)
        L95:
            int r7 = r7 + 1
            goto L82
        L98:
            boolean r5 = r3 instanceof android.os.Bundle
            if (r5 == 0) goto La5
            android.os.Bundle r3 = (android.os.Bundle) r3
            java.util.Map r3 = r10.m4142G(r3, r6)
            r4.add(r3)
        La5:
            r0.put(r2, r4)
            goto Ld
        Laa:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4883ja.m4142G(android.os.Bundle, boolean):java.util.Map");
    }

    /* renamed from: H */
    public final void m4141H(C3731e4 e4Var, Object obj) {
        Bundle[] bundleArr;
        if (e4Var.f16030c) {
            e4Var.m5787k();
            e4Var.f16030c = false;
        }
        C3746f4.m6224D((C3746f4) e4Var.f16029b);
        if (e4Var.f16030c) {
            e4Var.m5787k();
            e4Var.f16030c = false;
        }
        C3746f4.m6222F((C3746f4) e4Var.f16029b);
        if (e4Var.f16030c) {
            e4Var.m5787k();
            e4Var.f16030c = false;
        }
        C3746f4.m6220H((C3746f4) e4Var.f16029b);
        if (e4Var.f16030c) {
            e4Var.m5787k();
            e4Var.f16030c = false;
        }
        C3746f4.m6217K((C3746f4) e4Var.f16029b);
        if (obj instanceof String) {
            e4Var.m6278n((String) obj);
        } else if (obj instanceof Long) {
            e4Var.m6280l(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (e4Var.f16030c) {
                e4Var.m5787k();
                e4Var.f16030c = false;
            }
            C3746f4.m6221G((C3746f4) e4Var.f16029b, doubleValue);
        } else if (obj instanceof Bundle[]) {
            ArrayList arrayList = new ArrayList();
            for (Bundle bundle : (Bundle[]) obj) {
                if (bundle != null) {
                    C3731e4 w = C3746f4.m6207w();
                    for (String str : bundle.keySet()) {
                        C3731e4 w2 = C3746f4.m6207w();
                        w2.m6279m(str);
                        Object obj2 = bundle.get(str);
                        if (obj2 instanceof Long) {
                            w2.m6280l(((Long) obj2).longValue());
                        } else if (obj2 instanceof String) {
                            w2.m6278n((String) obj2);
                        } else if (obj2 instanceof Double) {
                            double doubleValue2 = ((Double) obj2).doubleValue();
                            if (w2.f16030c) {
                                w2.m5787k();
                                w2.f16030c = false;
                            }
                            C3746f4.m6221G((C3746f4) w2.f16029b, doubleValue2);
                        }
                        if (w.f16030c) {
                            w.m5787k();
                            w.f16030c = false;
                        }
                        C3746f4.m6219I((C3746f4) w.f16029b, (C3746f4) w2.m5789i());
                    }
                    if (((C3746f4) w.f16029b).m6209u() > 0) {
                        arrayList.add((C3746f4) w.m5789i());
                    }
                }
            }
            if (e4Var.f16030c) {
                e4Var.m5787k();
                e4Var.f16030c = false;
            }
            C3746f4.m6218J((C3746f4) e4Var.f16029b, arrayList);
        } else {
            this.f18755a.mo4174d().f19578f.m3908b("Ignoring invalid (type) event param value", obj);
        }
    }

    /* renamed from: I */
    public final void m4140I(C3971u4 u4Var, Object obj) {
        Objects.requireNonNull(obj, "null reference");
        if (u4Var.f16030c) {
            u4Var.m5787k();
            u4Var.f16030c = false;
        }
        C3986v4.m5638C((C3986v4) u4Var.f16029b);
        if (u4Var.f16030c) {
            u4Var.m5787k();
            u4Var.f16030c = false;
        }
        C3986v4.m5636E((C3986v4) u4Var.f16029b);
        if (u4Var.f16030c) {
            u4Var.m5787k();
            u4Var.f16030c = false;
        }
        C3986v4.m5634G((C3986v4) u4Var.f16029b);
        if (obj instanceof String) {
            String str = (String) obj;
            if (u4Var.f16030c) {
                u4Var.m5787k();
                u4Var.f16030c = false;
            }
            C3986v4.m5639B((C3986v4) u4Var.f16029b, str);
        } else if (obj instanceof Long) {
            u4Var.m5673l(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (u4Var.f16030c) {
                u4Var.m5787k();
                u4Var.f16030c = false;
            }
            C3986v4.m5635F((C3986v4) u4Var.f16029b, doubleValue);
        } else {
            this.f18755a.mo4174d().f19578f.m3908b("Ignoring invalid (type) user attribute value", obj);
        }
    }

    /* renamed from: K */
    public final boolean m4138K(long j, long j2) {
        if (j == 0 || j2 <= 0) {
            return true;
        }
        Objects.requireNonNull((C2384c) this.f18755a.f18962n);
        return Math.abs(System.currentTimeMillis() - j) > j2;
    }

    /* renamed from: M */
    public final byte[] m4136M(byte[] bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            this.f18755a.mo4174d().f19578f.m3908b("Failed to gzip content", e);
            throw e;
        }
    }

    @Override // tencent.p558r7.AbstractC5026v9
    /* renamed from: k */
    public final boolean mo3914k() {
        return false;
    }

    /* renamed from: o */
    public final void m4131o(StringBuilder sb, int i, List list) {
        if (list != null) {
            int i2 = i + 1;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C3746f4 f4Var = (C3746f4) it.next();
                if (f4Var != null) {
                    m4129q(sb, i2);
                    sb.append("param {\n");
                    Double d = null;
                    m4126t(sb, i2, "name", f4Var.m6213O() ? this.f18755a.f18961m.m3922e(f4Var.m6205y()) : null);
                    m4126t(sb, i2, "string_value", f4Var.m6212P() ? f4Var.m6204z() : null);
                    m4126t(sb, i2, "int_value", f4Var.m6214N() ? Long.valueOf(f4Var.m6208v()) : null);
                    if (f4Var.m6216L()) {
                        d = Double.valueOf(f4Var.m6211s());
                    }
                    m4126t(sb, i2, "double_value", d);
                    if (f4Var.m6209u() > 0) {
                        m4131o(sb, i2, f4Var.m6227A());
                    }
                    m4129q(sb, i2);
                    sb.append("}\n");
                }
            }
        }
    }

    /* renamed from: p */
    public final void m4130p(StringBuilder sb, int i, C3984v2 v2Var) {
        String str;
        if (v2Var != null) {
            m4129q(sb, i);
            sb.append("filter {\n");
            if (v2Var.m5642z()) {
                m4126t(sb, i, "complement", Boolean.valueOf(v2Var.m5643y()));
            }
            if (v2Var.m5651B()) {
                m4126t(sb, i, "param_name", this.f18755a.f18961m.m3922e(v2Var.m5645w()));
            }
            if (v2Var.m5650C()) {
                int i2 = i + 1;
                C3745f3 v = v2Var.m5646v();
                if (v != null) {
                    m4129q(sb, i2);
                    sb.append("string_filter {\n");
                    if (v.m6237A()) {
                        switch (v.m6236B()) {
                            case 1:
                                str = "UNKNOWN_MATCH_TYPE";
                                break;
                            case 2:
                                str = "REGEXP";
                                break;
                            case 3:
                                str = "BEGINS_WITH";
                                break;
                            case 4:
                                str = "ENDS_WITH";
                                break;
                            case 5:
                                str = "PARTIAL";
                                break;
                            case 6:
                                str = "EXACT";
                                break;
                            default:
                                str = "IN_LIST";
                                break;
                        }
                        m4126t(sb, i2, "match_type", str);
                    }
                    if (v.m6228z()) {
                        m4126t(sb, i2, "expression", v.m6232v());
                    }
                    if (v.m6229y()) {
                        m4126t(sb, i2, "case_sensitive", Boolean.valueOf(v.m6230x()));
                    }
                    if (v.m6235s() > 0) {
                        m4129q(sb, i2 + 1);
                        sb.append("expression_list {\n");
                        for (String str2 : v.m6231w()) {
                            m4129q(sb, i2 + 2);
                            sb.append(str2);
                            sb.append("\n");
                        }
                        sb.append("}\n");
                    }
                    m4129q(sb, i2);
                    sb.append("}\n");
                }
            }
            if (v2Var.m5652A()) {
                m4125u(sb, i + 1, "number_filter", v2Var.m5647u());
            }
            m4129q(sb, i);
            sb.append("}\n");
        }
    }

    /* renamed from: w */
    public final long m4123w(byte[] bArr) {
        this.f18755a.m4178A().mo4266h();
        MessageDigest s = C4943oa.m3989s();
        if (s != null) {
            return C4943oa.m3998n0(s.digest(bArr));
        }
        this.f18755a.mo4174d().f19578f.m3909a("Failed to get MD5");
        return 0L;
    }

    /* renamed from: x */
    public final Bundle m4122x(Map map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                C3829kc.f15772b.mo5443c().mo5853c();
                if (this.f18755a.f18955g.m4241v(null, C4924n3.f19179k0)) {
                    ArrayList arrayList = (ArrayList) obj;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    for (int i = 0; i < size; i++) {
                        arrayList2.add(m4122x((Map) arrayList.get(i), false));
                    }
                    bundle.putParcelableArray(str, (Parcelable[]) arrayList2.toArray(new Parcelable[0]));
                } else {
                    ArrayList arrayList3 = (ArrayList) obj;
                    ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
                    int size2 = arrayList3.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        arrayList4.add(m4122x((Map) arrayList3.get(i2), false));
                    }
                    bundle.putParcelableArrayList(str, arrayList4);
                }
            }
        }
        return bundle;
    }

    /* renamed from: y */
    public final Parcelable m4121y(byte[] bArr, Parcelable.Creator creator) {
        if (bArr == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            obtain.unmarshall(bArr, 0, bArr.length);
            obtain.setDataPosition(0);
            return (Parcelable) creator.createFromParcel(obtain);
        } catch (C2141b unused) {
            this.f18755a.mo4174d().f19578f.m3909a("Failed to load parcelable from buffer");
            return null;
        } finally {
            obtain.recycle();
        }
    }

    /* renamed from: z */
    public final C5016v m4120z(C3681b bVar) {
        Object obj;
        Bundle x = m4122x(bVar.f15518c, true);
        String obj2 = (!x.containsKey("_o") || (obj = x.get("_o")) == null) ? "app" : obj.toString();
        String b = C4831f6.m4257b(bVar.f15516a);
        if (b == null) {
            b = bVar.f15516a;
        }
        return new C5016v(b, new C4992t(x), obj2, bVar.f15517b);
    }
}

package tencent.p558r7;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import tencent.p090c7.C1257d;
import tencent.p090c7.C1259f;
import tencent.p279i7.C2384c;
import tencent.p310j7.C2601b;
import tencent.p465o7.AbstractC3698c1;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.oa */
/* loaded from: classes.dex */
public final class C4943oa extends AbstractC4807d6 {

    /* renamed from: g */
    public static final String[] f19275g = {"firebase_", "google_", "ga_"};

    /* renamed from: h */
    public static final String[] f19276h = {"_err"};

    /* renamed from: c */
    public SecureRandom f19277c;

    /* renamed from: e */
    public int f19279e;

    /* renamed from: f */
    public Integer f19280f = null;

    /* renamed from: d */
    public final AtomicLong f19278d = new AtomicLong(0);

    public C4943oa(C4866i5 i5Var) {
        super(i5Var);
    }

    /* renamed from: V */
    public static boolean m4017V(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    /* renamed from: W */
    public static boolean m4016W(String str) {
        C5817h0.m2436n(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    /* renamed from: X */
    public static boolean m4015X(Context context) {
        ActivityInfo receiverInfo;
        Objects.requireNonNull(context, "null reference");
        try {
            PackageManager packageManager = context.getPackageManager();
            if (!(packageManager == null || (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) == null)) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    /* renamed from: Y */
    public static boolean m4014Y(Context context) {
        Objects.requireNonNull(context, "null reference");
        return m4006g0(context, "com.google.android.gms.measurement.AppMeasurementJobService");
    }

    /* renamed from: Z */
    public static boolean m4013Z(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.equals(str2);
    }

    /* renamed from: c0 */
    public static final boolean m4010c0(Bundle bundle, int i) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    /* renamed from: f0 */
    public static boolean m4007f0(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (m4013Z(str, str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g0 */
    public static boolean m4006g0(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (!(packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) == null)) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    /* renamed from: n0 */
    public static long m3998n0(byte[] bArr) {
        Objects.requireNonNull(bArr, "null reference");
        int length = bArr.length;
        int i = 0;
        if (length > 0) {
            long j = 0;
            for (int i2 = length - 1; i2 >= 0 && i2 >= bArr.length - 8; i2--) {
                j += (bArr[i2] & 255) << i;
                i += 8;
            }
            return j;
        }
        throw new IllegalStateException();
    }

    /* renamed from: s */
    public static MessageDigest m3989s() {
        MessageDigest messageDigest;
        for (int i = 0; i < 2; i++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    /* renamed from: u */
    public static ArrayList m3985u(List list) {
        if (list == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4788c cVar = (C4788c) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("app_id", cVar.f18736a);
            bundle.putString("origin", cVar.f18737b);
            bundle.putLong("creation_timestamp", cVar.f18739d);
            bundle.putString("name", cVar.f18738c.f19040b);
            Object w = cVar.f18738c.m4117w();
            Objects.requireNonNull(w, "null reference");
            C5817h0.m2510I0(bundle, w);
            bundle.putBoolean("active", cVar.f18740e);
            String str = cVar.f18741f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            C5016v vVar = cVar.f18742g;
            if (vVar != null) {
                bundle.putString("timed_out_event_name", vVar.f19472a);
                C4992t tVar = vVar.f19473b;
                if (tVar != null) {
                    bundle.putBundle("timed_out_event_params", tVar.m3940w());
                }
            }
            bundle.putLong("trigger_timeout", cVar.f18743h);
            C5016v vVar2 = cVar.f18744i;
            if (vVar2 != null) {
                bundle.putString("triggered_event_name", vVar2.f19472a);
                C4992t tVar2 = vVar2.f19473b;
                if (tVar2 != null) {
                    bundle.putBundle("triggered_event_params", tVar2.m3940w());
                }
            }
            bundle.putLong("triggered_timestamp", cVar.f18738c.f19041c);
            bundle.putLong("time_to_live", cVar.f18745j);
            C5016v vVar3 = cVar.f18746k;
            if (vVar3 != null) {
                bundle.putString("expired_event_name", vVar3.f19472a);
                C4992t tVar3 = vVar3.f19473b;
                if (tVar3 != null) {
                    bundle.putBundle("expired_event_params", tVar3.m3940w());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* renamed from: x */
    public static void m3982x(C4988s7 s7Var, Bundle bundle, boolean z) {
        if (!(bundle == null || s7Var == null)) {
            if (!bundle.containsKey("_sc") || z) {
                String str = s7Var.f19390a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = s7Var.f19391b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", s7Var.f19392c);
                return;
            }
            z = false;
        }
        if (bundle != null && s7Var == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    /* renamed from: A */
    public final void m4038A(AbstractC4931na naVar, String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        m4010c0(bundle, i);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        naVar.mo4044a(str, "_err", bundle);
    }

    /* renamed from: B */
    public final void m4037B(Bundle bundle, String str, Object obj) {
        if (bundle != null) {
            if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof String) {
                bundle.putString(str, String.valueOf(obj));
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (obj instanceof Bundle[]) {
                bundle.putParcelableArray(str, (Bundle[]) obj);
            } else if (str != null) {
                this.f18755a.mo4174d().f19583k.m3907c("Not putting event parameter. Invalid value type. name, type", this.f18755a.f18961m.m3922e(str), obj != null ? obj.getClass().getSimpleName() : null);
            }
        }
    }

    /* renamed from: C */
    public final void m4036C(AbstractC3698c1 c1Var, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            c1Var.mo5653a(bundle);
        } catch (RemoteException e) {
            this.f18755a.mo4174d().f19581i.m3908b("Error returning boolean value to wrapper", e);
        }
    }

    /* renamed from: D */
    public final void m4035D(AbstractC3698c1 c1Var, ArrayList arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            c1Var.mo5653a(bundle);
        } catch (RemoteException e) {
            this.f18755a.mo4174d().f19581i.m3908b("Error returning bundle list to wrapper", e);
        }
    }

    /* renamed from: E */
    public final void m4034E(AbstractC3698c1 c1Var, Bundle bundle) {
        try {
            c1Var.mo5653a(bundle);
        } catch (RemoteException e) {
            this.f18755a.mo4174d().f19581i.m3908b("Error returning bundle value to wrapper", e);
        }
    }

    /* renamed from: F */
    public final void m4033F(AbstractC3698c1 c1Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            c1Var.mo5653a(bundle);
        } catch (RemoteException e) {
            this.f18755a.mo4174d().f19581i.m3908b("Error returning byte array to wrapper", e);
        }
    }

    /* renamed from: G */
    public final void m4032G(AbstractC3698c1 c1Var, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            c1Var.mo5653a(bundle);
        } catch (RemoteException e) {
            this.f18755a.mo4174d().f19581i.m3908b("Error returning int value to wrapper", e);
        }
    }

    /* renamed from: H */
    public final void m4031H(AbstractC3698c1 c1Var, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            c1Var.mo5653a(bundle);
        } catch (RemoteException e) {
            this.f18755a.mo4174d().f19581i.m3908b("Error returning long value to wrapper", e);
        }
    }

    /* renamed from: I */
    public final void m4030I(AbstractC3698c1 c1Var, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            c1Var.mo5653a(bundle);
        } catch (RemoteException e) {
            this.f18755a.mo4174d().f19581i.m3908b("Error returning string value to wrapper", e);
        }
    }

    /* renamed from: J */
    public final void m4029J(String str, String str2, String str3, Bundle bundle, List list, boolean z) {
        int i;
        String str4;
        int i2;
        if (bundle != null) {
            C4836g gVar = this.f18755a.f18955g;
            Iterator it = new TreeSet(bundle.keySet()).iterator();
            int i3 = 0;
            while (it.hasNext()) {
                String str5 = (String) it.next();
                if (list == null || !list.contains(str5)) {
                    i = !z ? m4001k0(str5) : 0;
                    if (i == 0) {
                        i = m4002j0(str5);
                    }
                } else {
                    i = 0;
                }
                if (i != 0) {
                    m3983w(bundle, i, str5, i == 3 ? str5 : null);
                    bundle.remove(str5);
                } else {
                    if (m4019T(bundle.get(str5))) {
                        this.f18755a.mo4174d().f19583k.m3906d("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str5);
                        i2 = 22;
                        str4 = str5;
                    } else {
                        str4 = str5;
                        i2 = m4025N(str, str2, str5, bundle.get(str5), bundle, list, z, false);
                    }
                    if (i2 != 0 && !"_ev".equals(str4)) {
                        m3983w(bundle, i2, str4, bundle.get(str4));
                        bundle.remove(str4);
                    } else if (m4016W(str4) && !m4007f0(str4, C4843g6.f18862d) && (i3 = i3 + 1) > 0) {
                        this.f18755a.mo4174d().f19580h.m3907c("Item cannot contain custom parameters", this.f18755a.f18961m.m3923d(str2), this.f18755a.f18961m.m3925b(bundle));
                        m4010c0(bundle, 23);
                        bundle.remove(str4);
                    }
                }
            }
        }
    }

    /* renamed from: K */
    public final boolean m4028K(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            Objects.requireNonNull(str, "null reference");
            if (str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            if (this.f18755a.m4170h()) {
                this.f18755a.mo4174d().f19580h.m3908b("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", C5068z3.m3890t(str));
            }
            return false;
        } else if (!TextUtils.isEmpty(str2)) {
            Objects.requireNonNull(str2, "null reference");
            if (str2.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$")) {
                return true;
            }
            this.f18755a.mo4174d().f19580h.m3908b("Invalid admob_app_id. Analytics disabled.", C5068z3.m3890t(str2));
            return false;
        } else {
            if (this.f18755a.m4170h()) {
                this.f18755a.mo4174d().f19580h.m3909a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
    }

    /* renamed from: L */
    public final boolean m4027L(String str, int i, String str2) {
        if (str2 == null) {
            this.f18755a.mo4174d().f19580h.m3908b("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        } else {
            this.f18755a.mo4174d().f19580h.m3906d("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
            return false;
        }
    }

    /* renamed from: M */
    public final boolean m4026M(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.f18755a.mo4174d().f19580h.m3908b("Name is required and can't be null. Type", str);
            return false;
        }
        String[] strArr3 = f19275g;
        for (int i = 0; i < 3; i++) {
            if (str2.startsWith(strArr3[i])) {
                this.f18755a.mo4174d().f19580h.m3907c("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !m4007f0(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && m4007f0(str2, strArr2)) {
            return true;
        }
        this.f18755a.mo4174d().f19580h.m3907c("Name is reserved. Type, name", str, str2);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m4025N(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.Object r18, android.os.Bundle r19, java.util.List r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4943oa.m4025N(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    /* renamed from: O */
    public final boolean m4024O(String str, String str2, int i, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String obj2 = obj.toString();
            if (obj2.codePointCount(0, obj2.length()) > i) {
                this.f18755a.mo4174d().f19583k.m3906d("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(obj2.length()));
                return false;
            }
        }
        return true;
    }

    /* renamed from: P */
    public final boolean m4023P(String str, String str2) {
        if (str2 == null) {
            this.f18755a.mo4174d().f19580h.m3908b("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            this.f18755a.mo4174d().f19580h.m3908b("Name is required and can't be empty. Type", str);
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt)) {
                if (codePointAt == 95) {
                    codePointAt = 95;
                } else {
                    this.f18755a.mo4174d().f19580h.m3907c("Name must start with a letter or _ (underscore). Type, name", str, str2);
                    return false;
                }
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                    charCount += Character.charCount(codePointAt2);
                } else {
                    this.f18755a.mo4174d().f19580h.m3907c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: Q */
    public final boolean m4022Q(String str, String str2) {
        if (str2 == null) {
            this.f18755a.mo4174d().f19580h.m3908b("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            this.f18755a.mo4174d().f19580h.m3908b("Name is required and can't be empty. Type", str);
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt)) {
                this.f18755a.mo4174d().f19580h.m3907c("Name must start with a letter. Type, name", str, str2);
                return false;
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                    charCount += Character.charCount(codePointAt2);
                } else {
                    this.f18755a.mo4174d().f19580h.m3907c("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: R */
    public final boolean m4021R(String str) {
        mo4266h();
        if (C2601b.m7801a(this.f18755a.f18949a).f11596a.checkCallingOrSelfPermission(str) == 0) {
            return true;
        }
        this.f18755a.mo4174d().f19585m.m3908b("Permission not granted", str);
        return false;
    }

    /* renamed from: S */
    public final boolean m4020S(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String j = this.f18755a.f18955g.m4253j("debug.firebase.analytics.app", "");
        C4776b bVar = this.f18755a.f18954f;
        return j.equals(str);
    }

    /* renamed from: T */
    public final boolean m4019T(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    /* renamed from: U */
    public final boolean m4018U(Context context, String str) {
        Signature[] signatureArr;
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfo = C2601b.m7801a(context).f11596a.getPackageManager().getPackageInfo(str, 64);
            if (packageInfo == null || (signatureArr = packageInfo.signatures) == null || signatureArr.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            this.f18755a.mo4174d().f19578f.m3908b("Package name not found", e);
            return true;
        } catch (CertificateException e2) {
            this.f18755a.mo4174d().f19578f.m3908b("Error obtaining certificate", e2);
            return true;
        }
    }

    /* renamed from: a0 */
    public final boolean m4012a0(String str, String str2, String str3, String str4) {
        boolean isEmpty = TextUtils.isEmpty(str);
        boolean isEmpty2 = TextUtils.isEmpty(str2);
        if (!isEmpty && !isEmpty2) {
            Objects.requireNonNull(str, "null reference");
            return !str.equals(str2);
        } else if (isEmpty && isEmpty2) {
            return (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) ? !TextUtils.isEmpty(str4) : !str3.equals(str4);
        } else {
            if (isEmpty) {
                return TextUtils.isEmpty(str3) || !str3.equals(str4);
            }
            if (TextUtils.isEmpty(str4)) {
                return false;
            }
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
    }

    /* renamed from: b0 */
    public final byte[] m4011b0(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        } finally {
            obtain.recycle();
        }
    }

    /* renamed from: d0 */
    public final int m4009d0(String str) {
        if ("_ldl".equals(str)) {
            C4836g gVar = this.f18755a.f18955g;
            return 2048;
        } else if ("_id".equals(str)) {
            C4836g gVar2 = this.f18755a.f18955g;
            return 256;
        } else if ("_lgclid".equals(str)) {
            C4836g gVar3 = this.f18755a.f18955g;
            return 100;
        } else {
            C4836g gVar4 = this.f18755a.f18955g;
            return 36;
        }
    }

    /* renamed from: e0 */
    public final Object m4008e0(int i, Object obj, boolean z, boolean z2) {
        Parcelable[] parcelableArr;
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        } else if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        } else {
            if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
                return m3991r(obj.toString(), i, z);
            }
            if (!z2 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if (parcelable instanceof Bundle) {
                    Bundle r0 = m3990r0((Bundle) parcelable);
                    if (!r0.isEmpty()) {
                        arrayList.add(r0);
                    }
                }
            }
            return arrayList.toArray(new Bundle[arrayList.size()]);
        }
    }

    /* renamed from: h0 */
    public final int m4005h0(String str, Object obj) {
        boolean z;
        if ("_ldl".equals(str)) {
            z = m4024O("user property referrer", str, m4009d0(str), obj);
        } else {
            z = m4024O("user property", str, m4009d0(str), obj);
        }
        return z ? 0 : 7;
    }

    @Override // tencent.p558r7.AbstractC4807d6
    /* renamed from: i */
    public final void mo4004i() {
        mo4266h();
        SecureRandom secureRandom = new SecureRandom();
        long nextLong = secureRandom.nextLong();
        if (nextLong == 0) {
            nextLong = secureRandom.nextLong();
            if (nextLong == 0) {
                this.f18755a.mo4174d().f19581i.m3909a("Utils falling back to Random for random id");
            }
        }
        this.f19278d.set(nextLong);
    }

    /* renamed from: i0 */
    public final int m4003i0(String str) {
        if (!m4023P("event", str)) {
            return 2;
        }
        if (!m4026M("event", C4831f6.f18838a, C4831f6.f18839b, str)) {
            return 13;
        }
        C4836g gVar = this.f18755a.f18955g;
        return !m4027L("event", 40, str) ? 2 : 0;
    }

    @Override // tencent.p558r7.AbstractC4807d6
    /* renamed from: j */
    public final boolean mo3896j() {
        return true;
    }

    /* renamed from: j0 */
    public final int m4002j0(String str) {
        if (!m4023P("event param", str)) {
            return 3;
        }
        if (!m4026M("event param", null, null, str)) {
            return 14;
        }
        C4836g gVar = this.f18755a.f18955g;
        return !m4027L("event param", 40, str) ? 3 : 0;
    }

    /* renamed from: k0 */
    public final int m4001k0(String str) {
        if (!m4022Q("event param", str)) {
            return 3;
        }
        if (!m4026M("event param", null, null, str)) {
            return 14;
        }
        C4836g gVar = this.f18755a.f18955g;
        return !m4027L("event param", 40, str) ? 3 : 0;
    }

    /* renamed from: l0 */
    public final int m4000l0(String str) {
        if (!m4023P("user property", str)) {
            return 6;
        }
        if (!m4026M("user property", C4855h6.f18887a, null, str)) {
            return 15;
        }
        C4836g gVar = this.f18755a.f18955g;
        return !m4027L("user property", 24, str) ? 6 : 0;
    }

    @EnsuresNonNull({"this.apkVersion"})
    /* renamed from: m0 */
    public final int m3999m0() {
        if (this.f19280f == null) {
            C1257d dVar = C1257d.f6603b;
            Context context = this.f18755a.f18949a;
            Objects.requireNonNull(dVar);
            boolean z = C1259f.f6604a;
            int i = 0;
            try {
                i = context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("GooglePlayServicesUtil", "Google Play services is missing.");
            }
            this.f19280f = Integer.valueOf(i / IjkMediaCodecInfo.RANK_MAX);
        }
        return this.f19280f.intValue();
    }

    /* renamed from: o */
    public final Object m3997o(String str, Object obj) {
        int i = 256;
        if ("_ev".equals(str)) {
            C4836g gVar = this.f18755a.f18955g;
            return m4008e0(256, obj, true, true);
        }
        if (m4017V(str)) {
            C4836g gVar2 = this.f18755a.f18955g;
        } else {
            C4836g gVar3 = this.f18755a.f18955g;
            i = 100;
        }
        return m4008e0(i, obj, false, true);
    }

    /* renamed from: o0 */
    public final long m3996o0() {
        long andIncrement;
        long j;
        if (this.f19278d.get() == 0) {
            synchronized (this.f19278d) {
                long nanoTime = System.nanoTime();
                Objects.requireNonNull((C2384c) this.f18755a.f18962n);
                long nextLong = new Random(nanoTime ^ System.currentTimeMillis()).nextLong();
                int i = this.f19279e + 1;
                this.f19279e = i;
                j = nextLong + i;
            }
            return j;
        }
        synchronized (this.f19278d) {
            this.f19278d.compareAndSet(-1L, 1L);
            andIncrement = this.f19278d.getAndIncrement();
        }
        return andIncrement;
    }

    /* renamed from: p */
    public final Object m3995p(String str, Object obj) {
        if ("_ldl".equals(str)) {
            return m4008e0(m4009d0(str), obj, true, false);
        }
        return m4008e0(m4009d0(str), obj, false, false);
    }

    /* renamed from: p0 */
    public final long m3994p0(long j, long j2) {
        return ((j2 * 60000) + j) / 86400000;
    }

    /* renamed from: q */
    public final String m3993q() {
        byte[] bArr = new byte[16];
        m3987t().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* renamed from: q0 */
    public final Bundle m3992q0(Uri uri, boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    str7 = uri.getQueryParameter("utm_campaign");
                    str6 = uri.getQueryParameter("utm_source");
                    str5 = uri.getQueryParameter("utm_medium");
                    str4 = uri.getQueryParameter("gclid");
                    if (z) {
                        str3 = uri.getQueryParameter("utm_id");
                        str2 = uri.getQueryParameter("dclid");
                    } else {
                        str3 = null;
                        str2 = null;
                    }
                    str = z2 ? uri.getQueryParameter("srsltid") : null;
                } else {
                    str7 = null;
                    str6 = null;
                    str5 = null;
                    str4 = null;
                    str3 = null;
                    str2 = null;
                    str = null;
                }
                if (TextUtils.isEmpty(str7) && TextUtils.isEmpty(str6) && TextUtils.isEmpty(str5) && TextUtils.isEmpty(str4) && ((!z || (TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2))) && (!z2 || TextUtils.isEmpty(str)))) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(str7)) {
                    bundle.putString("campaign", str7);
                }
                if (!TextUtils.isEmpty(str6)) {
                    bundle.putString("source", str6);
                }
                if (!TextUtils.isEmpty(str5)) {
                    bundle.putString("medium", str5);
                }
                if (!TextUtils.isEmpty(str4)) {
                    bundle.putString("gclid", str4);
                }
                String queryParameter = uri.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter)) {
                    bundle.putString("term", queryParameter);
                }
                String queryParameter2 = uri.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("content", queryParameter2);
                }
                String queryParameter3 = uri.getQueryParameter("aclid");
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("aclid", queryParameter3);
                }
                String queryParameter4 = uri.getQueryParameter("cp1");
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("cp1", queryParameter4);
                }
                String queryParameter5 = uri.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString("anid", queryParameter5);
                }
                if (z) {
                    if (!TextUtils.isEmpty(str3)) {
                        bundle.putString("campaign_id", str3);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        bundle.putString("dclid", str2);
                    }
                    String queryParameter6 = uri.getQueryParameter("utm_source_platform");
                    if (!TextUtils.isEmpty(queryParameter6)) {
                        bundle.putString("source_platform", queryParameter6);
                    }
                    String queryParameter7 = uri.getQueryParameter("utm_creative_format");
                    if (!TextUtils.isEmpty(queryParameter7)) {
                        bundle.putString("creative_format", queryParameter7);
                    }
                    String queryParameter8 = uri.getQueryParameter("utm_marketing_tactic");
                    if (!TextUtils.isEmpty(queryParameter8)) {
                        bundle.putString("marketing_tactic", queryParameter8);
                    }
                }
                if (z2 && !TextUtils.isEmpty(str)) {
                    bundle.putString("srsltid", str);
                }
                return bundle;
            } catch (UnsupportedOperationException e) {
                this.f18755a.mo4174d().f19581i.m3908b("Install referrer url isn't a hierarchical URI", e);
            }
        }
        return null;
    }

    /* renamed from: r */
    public final String m3991r(String str, int i, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i) {
            return str;
        }
        if (z) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i))).concat("...");
        }
        return null;
    }

    /* renamed from: r0 */
    public final Bundle m3990r0(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object o = m3997o(str, bundle.get(str));
                if (o == null) {
                    this.f18755a.mo4174d().f19583k.m3908b("Param value can't be null", this.f18755a.f18961m.m3922e(str));
                } else {
                    m4037B(bundle2, str, o);
                }
            }
        }
        return bundle2;
    }

    /* renamed from: s0 */
    public final Bundle m3988s0(String str, String str2, Bundle bundle, List list, boolean z) {
        int i;
        List list2 = list;
        boolean f0 = m4007f0(str2, C4831f6.f18841d);
        Bundle bundle2 = new Bundle(bundle);
        int m = this.f18755a.f18955g.m4250m();
        Iterator it = new TreeSet(bundle.keySet()).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (list2 == null || !list2.contains(str3)) {
                i = !z ? m4001k0(str3) : 0;
                if (i == 0) {
                    i = m4002j0(str3);
                }
            } else {
                i = 0;
            }
            if (i != 0) {
                m3983w(bundle2, i, str3, i == 3 ? str3 : null);
                bundle2.remove(str3);
            } else {
                int N = m4025N(str, str2, str3, bundle.get(str3), bundle2, list, z, f0);
                if (N == 17) {
                    m3983w(bundle2, 17, str3, Boolean.FALSE);
                } else if (N != 0 && !"_ev".equals(str3)) {
                    m3983w(bundle2, N, N == 21 ? str2 : str3, bundle.get(str3));
                    bundle2.remove(str3);
                }
                if (m4016W(str3)) {
                    int i3 = i2 + 1;
                    if (i3 > m) {
                        this.f18755a.mo4174d().f19580h.m3907c(outline.m3645U("Event can't contain more than ", m, " params").toString(), this.f18755a.f18961m.m3923d(str2), this.f18755a.f18961m.m3925b(bundle));
                        m4010c0(bundle2, 5);
                        bundle2.remove(str3);
                    }
                    i2 = i3;
                }
            }
            list2 = list;
        }
        return bundle2;
    }

    @EnsuresNonNull({"this.secureRandom"})
    /* renamed from: t */
    public final SecureRandom m3987t() {
        mo4266h();
        if (this.f19277c == null) {
            this.f19277c = new SecureRandom();
        }
        return this.f19277c;
    }

    /* renamed from: t0 */
    public final C5016v m3986t0(String str, String str2, Bundle bundle, String str3, long j, boolean z, boolean z2) {
        Bundle bundle2;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (m4003i0(str2) == 0) {
            if (bundle != null) {
                bundle2 = new Bundle(bundle);
            } else {
                bundle2 = new Bundle();
            }
            Bundle bundle3 = bundle2;
            bundle3.putString("_o", str3);
            Bundle s0 = m3988s0(str, str2, bundle3, Collections.singletonList("_o"), true);
            if (z) {
                s0 = m3990r0(s0);
            }
            Objects.requireNonNull(s0, "null reference");
            return new C5016v(str2, new C4992t(s0), str3, j);
        }
        this.f18755a.mo4174d().f19578f.m3908b("Invalid conditional property event name", this.f18755a.f18961m.m3921f(str2));
        throw new IllegalArgumentException();
    }

    /* renamed from: v */
    public final void m3984v(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            this.f18755a.mo4174d().f19581i.m3908b("Params already contained engagement", Long.valueOf(j2));
        } else {
            j2 = 0;
        }
        bundle.putLong("_et", j + j2);
    }

    /* renamed from: w */
    public final void m3983w(Bundle bundle, int i, String str, Object obj) {
        if (m4010c0(bundle, i)) {
            C4836g gVar = this.f18755a.f18955g;
            bundle.putString("_ev", m3991r(str, 40, true));
            if (obj == null) {
                return;
            }
            if ((obj instanceof String) || (obj instanceof CharSequence)) {
                bundle.putLong("_el", obj.toString().length());
            }
        }
    }

    /* renamed from: y */
    public final void m3981y(Bundle bundle, Bundle bundle2) {
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                if (!bundle.containsKey(str)) {
                    this.f18755a.m4178A().m4037B(bundle, str, bundle2.get(str));
                }
            }
        }
    }

    /* renamed from: z */
    public final void m3980z(C4768a4 a4Var, int i) {
        Iterator it = new TreeSet(a4Var.f18643d.keySet()).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (m4016W(str) && (i2 = i2 + 1) > i) {
                this.f18755a.mo4174d().f19580h.m3907c(outline.m3645U("Event can't contain more than ", i, " params").toString(), this.f18755a.f18961m.m3923d(a4Var.f18640a), this.f18755a.f18961m.m3925b(a4Var.f18643d));
                m4010c0(a4Var.f18643d, 5);
                a4Var.f18643d.remove(str);
            }
        }
    }
}

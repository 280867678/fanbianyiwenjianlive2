package com.google.android.gms.measurement.internal;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzmh;
import com.google.android.gms.internal.measurement.zznq;
import com.google.android.gms.internal.measurement.zzw;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.io.ByteArrayInputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkx extends zzgx {

    /* renamed from: c */
    public static final String[] f21951c = {"firebase_", "google_", "ga_"};

    /* renamed from: d */
    public static final String[] f21952d = {"_err"};

    /* renamed from: e */
    public SecureRandom f21953e;

    /* renamed from: g */
    public int f21955g;

    /* renamed from: h */
    public Integer f21956h = null;

    /* renamed from: f */
    public final AtomicLong f21954f = new AtomicLong(0);

    public zzkx(zzgb zzgbVar) {
        super(zzgbVar);
    }

    /* renamed from: a */
    public static boolean m22005a(String str) {
        Preconditions.m24851b(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    /* renamed from: d */
    public static boolean m21971d(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    /* renamed from: f */
    public static boolean m21969f(String str) {
        for (String str2 : f21952d) {
            if (str2.equals(str)) {
                return false;
            }
        }
        return true;
    }

    @VisibleForTesting
    /* renamed from: i */
    public static boolean m21966i(String str) {
        Preconditions.m24858a(str);
        return str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    /* renamed from: u */
    public static MessageDigest m21960u() {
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

    /* renamed from: b */
    public final boolean m21978b(String str, String str2) {
        if (str2 == null) {
            mo22086h().m22574u().m22566a("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            mo22086h().m22574u().m22566a("Name is required and can't be empty. Type", str);
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (Character.isLetter(codePointAt) || codePointAt == 95) {
                int length = str2.length();
                int charCount = Character.charCount(codePointAt);
                while (charCount < length) {
                    int codePointAt2 = str2.codePointAt(charCount);
                    if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                        charCount += Character.charCount(codePointAt2);
                    } else {
                        mo22086h().m22574u().m22565a("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                        return false;
                    }
                }
                return true;
            }
            mo22086h().m22574u().m22565a("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
    }

    /* renamed from: c */
    public final Object m21973c(String str, Object obj) {
        if ("_ldl".equals(str)) {
            return m22031a(m21965j(str), obj, true, false);
        }
        return m22031a(m21965j(str), obj, false, false);
    }

    /* renamed from: e */
    public final boolean m21970e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m22337l().m21902t().equals(str);
    }

    /* renamed from: g */
    public final int m21968g(String str) {
        if (!m21999a("event param", str)) {
            return 3;
        }
        if (!m21989a("event param", (String[]) null, str)) {
            return 14;
        }
        return !m22003a("event param", 40, str) ? 3 : 0;
    }

    /* renamed from: h */
    public final int m21967h(String str) {
        if (!m21978b("event param", str)) {
            return 3;
        }
        if (!m21989a("event param", (String[]) null, str)) {
            return 14;
        }
        return !m22003a("event param", 40, str) ? 3 : 0;
    }

    /* renamed from: j */
    public final int m21965j(String str) {
        if ("_ldl".equals(str)) {
            return 2048;
        }
        if ("_id".equals(str)) {
            return 256;
        }
        return (!m22337l().m21929a(zzat.f21186ja) || !"_lgclid".equals(str)) ? 36 : 100;
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    @WorkerThread
    /* renamed from: m */
    public final void mo21964m() {
        mo22342c();
        SecureRandom secureRandom = new SecureRandom();
        long nextLong = secureRandom.nextLong();
        if (nextLong == 0) {
            nextLong = secureRandom.nextLong();
            if (nextLong == 0) {
                mo22086h().m22573v().m22567a("Utils falling back to Random for random id");
            }
        }
        this.f21954f.set(nextLong);
    }

    @Override // com.google.android.gms.measurement.internal.zzgx
    /* renamed from: q */
    public final boolean mo21963q() {
        return true;
    }

    /* renamed from: s */
    public final long m21962s() {
        long andIncrement;
        long j;
        if (this.f21954f.get() == 0) {
            synchronized (this.f21954f) {
                long nextLong = new Random(System.nanoTime() ^ mo22132a().mo24756b()).nextLong();
                int i = this.f21955g + 1;
                this.f21955g = i;
                j = nextLong + i;
            }
            return j;
        }
        synchronized (this.f21954f) {
            this.f21954f.compareAndSet(-1L, 1L);
            andIncrement = this.f21954f.getAndIncrement();
        }
        return andIncrement;
    }

    @WorkerThread
    /* renamed from: t */
    public final SecureRandom m21961t() {
        mo22342c();
        if (this.f21953e == null) {
            this.f21953e = new SecureRandom();
        }
        return this.f21953e;
    }

    /* renamed from: v */
    public final int m21959v() {
        if (this.f21956h == null) {
            this.f21956h = Integer.valueOf(GoogleApiAvailabilityLight.m24985a().m24984a(mo22088f()) / 1000);
        }
        return this.f21956h.intValue();
    }

    /* renamed from: w */
    public final boolean m21958w() {
        try {
            mo22088f().getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public final Bundle m22024a(@NonNull Uri uri) {
        String str;
        String str2;
        String str3;
        String str4;
        if (uri == null) {
            return null;
        }
        try {
            if (uri.isHierarchical()) {
                str4 = uri.getQueryParameter("utm_campaign");
                str3 = uri.getQueryParameter("utm_source");
                str2 = uri.getQueryParameter("utm_medium");
                str = uri.getQueryParameter("gclid");
            } else {
                str4 = null;
                str3 = null;
                str2 = null;
                str = null;
            }
            if (TextUtils.isEmpty(str4) && TextUtils.isEmpty(str3) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
                return null;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("campaign", str4);
            }
            if (!TextUtils.isEmpty(str3)) {
                bundle.putString("source", str3);
            }
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString("medium", str2);
            }
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("gclid", str);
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
            return bundle;
        } catch (UnsupportedOperationException e) {
            mo22086h().m22573v().m22566a("Install referrer url isn't a hierarchical URI", e);
            return null;
        }
    }

    @WorkerThread
    /* renamed from: c */
    public final boolean m21974c(String str) {
        mo22342c();
        if (Wrappers.m24714a(mo22088f()).m24718a(str) == 0) {
            return true;
        }
        mo22086h().m22569z().m22566a("Permission not granted", str);
        return false;
    }

    /* renamed from: c */
    public static boolean m21972c(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.equals(str2);
    }

    @VisibleForTesting
    /* renamed from: c */
    public final boolean m21975c(Context context, String str) {
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo b = Wrappers.m24714a(context).m24715b(str, 64);
            if (b == null || b.signatures == null || b.signatures.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(b.signatures[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            mo22086h().m22576s().m22566a("Package name not found", e);
            return true;
        } catch (CertificateException e2) {
            mo22086h().m22576s().m22566a("Error obtaining certificate", e2);
            return true;
        }
    }

    /* renamed from: b */
    public final int m21980b(String str) {
        if (!m21978b("user property", str)) {
            return 6;
        }
        if (!m21989a("user property", zzha.f21614a, str)) {
            return 15;
        }
        return !m22003a("user property", 24, str) ? 6 : 0;
    }

    /* renamed from: b */
    public final boolean m21977b(String str, String str2, int i, Object obj) {
        int i2;
        if (obj instanceof Parcelable[]) {
            i2 = ((Parcelable[]) obj).length;
        } else {
            if (obj instanceof ArrayList) {
                i2 = ((ArrayList) obj).size();
            }
            return true;
        }
        if (i2 > i) {
            mo22086h().m22571x().m22564a("Parameter array is too long; discarded. Value kind, name, array length", str, str2, Integer.valueOf(i2));
            return false;
        }
        return true;
    }

    /* renamed from: b */
    public static Bundle[] m21981b(Object obj) {
        if (obj instanceof Bundle) {
            return new Bundle[]{(Bundle) obj};
        }
        if (obj instanceof Parcelable[]) {
            Parcelable[] parcelableArr = (Parcelable[]) obj;
            return (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
        } else if (!(obj instanceof ArrayList)) {
            return null;
        } else {
            ArrayList arrayList = (ArrayList) obj;
            return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
        }
    }

    /* renamed from: b */
    public static boolean m21982b(Bundle bundle, int i) {
        if (bundle == null || bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    /* renamed from: a */
    public static boolean m22025a(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    /* renamed from: b */
    public final int m21979b(String str, Object obj) {
        boolean z;
        if ("_ldl".equals(str)) {
            z = m21998a("user property referrer", str, m21965j(str), obj);
        } else {
            z = m21998a("user property", str, m21965j(str), obj);
        }
        return z ? 0 : 7;
    }

    /* renamed from: a */
    public final boolean m21999a(String str, String str2) {
        if (str2 == null) {
            mo22086h().m22574u().m22566a("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            mo22086h().m22574u().m22566a("Name is required and can't be empty. Type", str);
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt)) {
                mo22086h().m22574u().m22565a("Name must start with a letter. Type, name", str, str2);
                return false;
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                    charCount += Character.charCount(codePointAt2);
                } else {
                    mo22086h().m22574u().m22565a("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: b */
    public static boolean m21984b(Context context, String str) {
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

    /* renamed from: b */
    public static Bundle m21983b(Bundle bundle) {
        if (bundle == null) {
            return new Bundle();
        }
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle2.keySet()) {
            Object obj = bundle2.get(str);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        if (parcelableArr[i] instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelableArr[i]);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        return bundle2;
    }

    /* renamed from: a */
    public final boolean m21988a(String str, String[] strArr, String[] strArr2, String str2) {
        boolean z;
        if (str2 == null) {
            mo22086h().m22574u().m22566a("Name is required and can't be null. Type", str);
            return false;
        }
        Preconditions.m24858a(str2);
        String[] strArr3 = f21951c;
        int length = strArr3.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            } else if (str2.startsWith(strArr3[i])) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z) {
            mo22086h().m22574u().m22565a("Name starts with reserved prefix. Type, name", str, str2);
            return false;
        } else if (strArr == null || !m21990a(str2, strArr) || (strArr2 != null && m21990a(str2, strArr2))) {
            return true;
        } else {
            mo22086h().m22574u().m22565a("Name is reserved. Type, name", str, str2);
            return false;
        }
    }

    /* renamed from: b */
    public static ArrayList<Bundle> m21976b(List<zzw> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (zzw zzwVar : list) {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", zzwVar.f22021a);
            bundle.putString("origin", zzwVar.f22022b);
            bundle.putLong("creation_timestamp", zzwVar.f22024d);
            bundle.putString(VUserManagerService.TAG_NAME, zzwVar.f22023c.f21944b);
            zzgz.m22330a(bundle, zzwVar.f22023c.m22033b());
            bundle.putBoolean("active", zzwVar.f22025e);
            String str = zzwVar.f22026f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            zzar zzarVar = zzwVar.f22027g;
            if (zzarVar != null) {
                bundle.putString("timed_out_event_name", zzarVar.f21113a);
                zzam zzamVar = zzwVar.f22027g.f21114b;
                if (zzamVar != null) {
                    bundle.putBundle("timed_out_event_params", zzamVar.m22736l());
                }
            }
            bundle.putLong("trigger_timeout", zzwVar.f22028h);
            zzar zzarVar2 = zzwVar.f22029i;
            if (zzarVar2 != null) {
                bundle.putString("triggered_event_name", zzarVar2.f21113a);
                zzam zzamVar2 = zzwVar.f22029i.f21114b;
                if (zzamVar2 != null) {
                    bundle.putBundle("triggered_event_params", zzamVar2.m22736l());
                }
            }
            bundle.putLong("triggered_timestamp", zzwVar.f22023c.f21945c);
            bundle.putLong("time_to_live", zzwVar.f22030j);
            zzar zzarVar3 = zzwVar.f22031k;
            if (zzarVar3 != null) {
                bundle.putString("expired_event_name", zzarVar3.f21113a);
                zzam zzamVar3 = zzwVar.f22031k.f21114b;
                if (zzamVar3 != null) {
                    bundle.putBundle("expired_event_params", zzamVar3.m22736l());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* renamed from: a */
    public final boolean m21989a(String str, String[] strArr, String str2) {
        return m21988a(str, strArr, (String[]) null, str2);
    }

    /* renamed from: a */
    public final boolean m22003a(String str, int i, String str2) {
        if (str2 == null) {
            mo22086h().m22574u().m22566a("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        } else {
            mo22086h().m22574u().m22564a("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
            return false;
        }
    }

    /* renamed from: a */
    public final int m21991a(String str, boolean z) {
        if (!m21978b("event", str)) {
            return 2;
        }
        if (z) {
            if (!m21988a("event", zzgy.f21608a, zzgy.f21609b, str)) {
                return 13;
            }
        } else if (!m21989a("event", zzgy.f21608a, str)) {
            return 13;
        }
        return !m22003a("event", 40, str) ? 2 : 0;
    }

    /* renamed from: a */
    public static boolean m22006a(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    /* renamed from: a */
    public final boolean m21998a(String str, String str2, int i, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String valueOf = String.valueOf(obj);
            if (valueOf.codePointCount(0, valueOf.length()) > i) {
                mo22086h().m22571x().m22564a("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(valueOf.length()));
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m22022a(Bundle bundle, int i) {
        int i2 = 0;
        if (bundle.size() <= i) {
            return false;
        }
        for (String str : new TreeSet(bundle.keySet())) {
            i2++;
            if (i2 > i) {
                bundle.remove(str);
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m21994a(String str, String str2, String str3, Bundle bundle, @Nullable List<String> list, boolean z) {
        int i;
        String str4;
        int i2;
        String str5;
        if (bundle != null) {
            boolean a = m22337l().m21929a(zzat.f21125Da);
            int m = a ? 0 : m22337l().m21909m();
            int i3 = 0;
            for (String str6 : new TreeSet(bundle.keySet())) {
                if (list == null || !list.contains(str6)) {
                    i = z ? m21968g(str6) : 0;
                    if (i == 0) {
                        i = m21967h(str6);
                    }
                } else {
                    i = 0;
                }
                if (i != 0) {
                    m22021a(bundle, i, str6, str6, i == 3 ? str6 : null);
                    bundle.remove(str6);
                } else {
                    if (m22006a(bundle.get(str6))) {
                        mo22086h().m22571x().m22564a("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str6);
                        i2 = 22;
                        str4 = str6;
                    } else {
                        str4 = str6;
                        i2 = m21993a(str, str2, str6, bundle.get(str6), bundle, list, z, false);
                    }
                    if (i2 != 0 && !"_ev".equals(str4)) {
                        m22021a(bundle, i2, str4, str4, bundle.get(str4));
                        bundle.remove(str4);
                    } else if (m22005a(str4) && (!a || !m21990a(str4, zzhb.f21619d))) {
                        int i4 = i3 + 1;
                        if (i4 > m) {
                            if (a) {
                                str5 = "Item cannot contain custom parameters";
                            } else {
                                StringBuilder sb = new StringBuilder(63);
                                sb.append("Child bundles can't contain more than ");
                                sb.append(m);
                                sb.append(" custom params");
                                str5 = sb.toString();
                            }
                            mo22086h().m22574u().m22565a(str5, m22340e().m22596a(str2), m22340e().m22598a(bundle));
                            m21982b(bundle, a ? 23 : 5);
                            bundle.remove(str4);
                        }
                        i3 = i4;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public final boolean m21995a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            if (m21966i(str)) {
                return true;
            }
            if (this.f21601a.m22370x()) {
                mo22086h().m22574u().m22566a("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", zzex.m22581a(str));
            }
            return false;
        } else if (zznq.m22943a() && m22337l().m21929a(zzat.f21190la) && !TextUtils.isEmpty(str3)) {
            return true;
        } else {
            if (TextUtils.isEmpty(str2)) {
                if (this.f21601a.m22370x()) {
                    mo22086h().m22574u().m22567a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
                }
                return false;
            } else if (m21966i(str2)) {
                return true;
            } else {
                mo22086h().m22574u().m22566a("Invalid admob_app_id. Analytics disabled.", zzex.m22581a(str2));
                return false;
            }
        }
    }

    /* renamed from: a */
    public static boolean m21992a(String str, String str2, String str3, String str4) {
        boolean isEmpty = TextUtils.isEmpty(str);
        boolean isEmpty2 = TextUtils.isEmpty(str2);
        if (!isEmpty && !isEmpty2) {
            return !str.equals(str2);
        }
        if (isEmpty && isEmpty2) {
            return (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) ? !TextUtils.isEmpty(str4) : !str3.equals(str4);
        }
        if (isEmpty || !isEmpty2) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    /* renamed from: a */
    public final Object m22031a(int i, Object obj, boolean z, boolean z2) {
        Parcelable[] parcelableArr;
        Bundle a;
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
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        } else if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        } else {
            if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
                return m22001a(String.valueOf(obj), i, z);
            }
            if (!zzmh.m22998a() || !m22337l().m21929a(zzat.f21123Ca) || !m22337l().m21929a(zzat.f21121Ba) || !z2 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : (Parcelable[]) obj) {
                if ((parcelable instanceof Bundle) && (a = m22023a((Bundle) parcelable)) != null && !a.isEmpty()) {
                    arrayList.add(a);
                }
            }
            return arrayList.toArray(new Bundle[arrayList.size()]);
        }
    }

    /* renamed from: a */
    public static String m22001a(String str, int i, boolean z) {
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b1  */
    @androidx.annotation.WorkerThread
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m21993a(java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.Object r21, android.os.Bundle r22, @androidx.annotation.Nullable java.util.List<java.lang.String> r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzkx.m21993a(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    /* renamed from: a */
    public final Object m22000a(String str, Object obj) {
        int i = 256;
        if ("_ev".equals(str)) {
            return m22031a(256, obj, true, true);
        }
        if (!m21971d(str)) {
            i = 100;
        }
        return m22031a(i, obj, false, true);
    }

    /* renamed from: a */
    public final Bundle m21996a(String str, String str2, Bundle bundle, @Nullable List<String> list, boolean z, boolean z2) {
        Set<String> set;
        int i;
        int i2;
        Bundle bundle2;
        String str3;
        int i3;
        boolean z3 = zzmh.m22998a() && m22337l().m21929a(zzat.f21125Da);
        boolean a = z3 ? m21990a(str2, zzgy.f21611d) : z2;
        if (bundle == null) {
            return null;
        }
        Bundle bundle3 = new Bundle(bundle);
        int m = m22337l().m21909m();
        if (m22337l().m21916e(str, zzat.f21170ba)) {
            set = new TreeSet<>(bundle.keySet());
        } else {
            set = bundle.keySet();
        }
        int i4 = 0;
        for (String str4 : set) {
            if (list == null || !list.contains(str4)) {
                i = z ? m21968g(str4) : 0;
                if (i == 0) {
                    i = m21967h(str4);
                }
            } else {
                i = 0;
            }
            if (i != 0) {
                m22021a(bundle3, i, str4, str4, i == 3 ? str4 : null);
                bundle3.remove(str4);
                i2 = m;
                bundle2 = bundle3;
            } else {
                i2 = m;
                Bundle bundle4 = bundle3;
                int a2 = m21993a(str, str2, str4, bundle.get(str4), bundle3, list, z, a);
                if (!z3 || a2 != 17) {
                    str3 = str4;
                    bundle2 = bundle4;
                    if (a2 != 0 && !"_ev".equals(str3)) {
                        m22021a(bundle2, a2, a2 == 21 ? str2 : str3, str3, bundle.get(str3));
                        bundle2.remove(str3);
                    }
                } else {
                    str3 = str4;
                    bundle2 = bundle4;
                    m22021a(bundle2, a2, str3, str3, (Object) false);
                }
                if (m22005a(str3)) {
                    int i5 = i4 + 1;
                    i3 = i2;
                    if (i5 > i3) {
                        StringBuilder sb = new StringBuilder(48);
                        sb.append("Event can't contain more than ");
                        sb.append(i3);
                        sb.append(" params");
                        mo22086h().m22574u().m22565a(sb.toString(), m22340e().m22596a(str2), m22340e().m22598a(bundle));
                        m21982b(bundle2, 5);
                        bundle2.remove(str3);
                        i4 = i5;
                        m = i3;
                        bundle3 = bundle2;
                    } else {
                        i4 = i5;
                    }
                } else {
                    i3 = i2;
                }
                m = i3;
                bundle3 = bundle2;
            }
            bundle3 = bundle2;
            m = i2;
        }
        return bundle3;
    }

    /* renamed from: a */
    public final void m22008a(zzfb zzfbVar, int i) {
        int i2 = 0;
        for (String str : new TreeSet(zzfbVar.f21408d.keySet())) {
            if (m22005a(str) && (i2 = i2 + 1) > i) {
                StringBuilder sb = new StringBuilder(48);
                sb.append("Event can't contain more than ");
                sb.append(i);
                sb.append(" params");
                mo22086h().m22574u().m22565a(sb.toString(), m22340e().m22596a(zzfbVar.f21405a), m22340e().m22598a(zzfbVar.f21408d));
                m21982b(zzfbVar.f21408d, 5);
                zzfbVar.f21408d.remove(str);
            }
        }
    }

    /* renamed from: a */
    public final void m22019a(Bundle bundle, Bundle bundle2) {
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                if (!bundle.containsKey(str)) {
                    m22339j().m22018a(bundle, str, bundle2.get(str));
                }
            }
        }
    }

    /* renamed from: a */
    public static void m22021a(Bundle bundle, int i, String str, String str2, Object obj) {
        if (m21982b(bundle, i)) {
            bundle.putString("_ev", m22001a(str, 40, true));
            if (obj != null) {
                Preconditions.m24858a(bundle);
                if (obj == null) {
                    return;
                }
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    /* renamed from: a */
    public final void m22018a(Bundle bundle, String str, Object obj) {
        if (bundle != null) {
            if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof String) {
                bundle.putString(str, String.valueOf(obj));
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (zzmh.m22998a() && m22337l().m21929a(zzat.f21123Ca) && m22337l().m21929a(zzat.f21121Ba) && (obj instanceof Bundle[])) {
                bundle.putParcelableArray(str, (Bundle[]) obj);
            } else if (str != null) {
                mo22086h().m22571x().m22565a("Not putting event parameter. Invalid value type. name, type", m22340e().m22593b(str), obj != null ? obj.getClass().getSimpleName() : null);
            }
        }
    }

    /* renamed from: a */
    public final void m22030a(int i, String str, String str2, int i2) {
        m22002a((String) null, i, str, str2, i2);
    }

    /* renamed from: a */
    public final void m22002a(String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        m21982b(bundle, i);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        this.f21601a.m22374t().m22294a("auto", "_err", bundle);
    }

    @VisibleForTesting
    /* renamed from: a */
    public static long m21985a(byte[] bArr) {
        Preconditions.m24858a(bArr);
        int i = 0;
        Preconditions.m24850b(bArr.length > 0);
        long j = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j += (bArr[length] & 255) << i;
            i += 8;
        }
        return j;
    }

    /* renamed from: a */
    public static boolean m22026a(Context context, boolean z) {
        Preconditions.m24858a(context);
        if (Build.VERSION.SDK_INT >= 24) {
            return m21984b(context, "com.google.android.gms.measurement.AppMeasurementJobService");
        }
        return m21984b(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    /* renamed from: a */
    public static boolean m22007a(Boolean bool, Boolean bool2) {
        if (bool == null && bool2 == null) {
            return true;
        }
        if (bool == null) {
            return false;
        }
        return bool.equals(bool2);
    }

    /* renamed from: a */
    public static boolean m21986a(@Nullable List<String> list, @Nullable List<String> list2) {
        if (list == null && list2 == null) {
            return true;
        }
        if (list == null) {
            return false;
        }
        return list.equals(list2);
    }

    /* renamed from: a */
    public final Bundle m22023a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object a = m22000a(str, bundle.get(str));
                if (a == null) {
                    mo22086h().m22571x().m22566a("Param value can't be null", m22340e().m22593b(str));
                } else {
                    m22018a(bundle2, str, a);
                }
            }
        }
        return bundle2;
    }

    /* renamed from: a */
    public final zzar m21997a(String str, String str2, Bundle bundle, String str3, long j, boolean z, boolean z2, boolean z3) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (m21991a(str2, z3) == 0) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            bundle2.putString("_o", str3);
            return new zzar(str2, new zzam(m22023a(m21996a(str, str2, bundle2, CollectionUtils.m24761a("_o"), false, false))), str3, j);
        }
        mo22086h().m22576s().m22566a("Invalid conditional property event name", m22340e().m22592c(str2));
        throw new IllegalArgumentException();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0069 -> B:16:0x0076). Please submit an issue!!! */
    @WorkerThread
    /* renamed from: a */
    public final long m22027a(Context context, String str) {
        mo22342c();
        Preconditions.m24858a(context);
        Preconditions.m24851b(str);
        PackageManager packageManager = context.getPackageManager();
        MessageDigest u = m21960u();
        long j = -1;
        j = 0;
        if (u == null) {
            mo22086h().m22576s().m22567a("Could not get MD5 instance");
        } else if (packageManager != null) {
            try {
            } catch (PackageManager.NameNotFoundException e) {
                mo22086h().m22576s().m22566a("Package name not found", e);
            }
            if (!m21975c(context, str)) {
                PackageInfo b = Wrappers.m24714a(context).m24715b(mo22088f().getPackageName(), 64);
                if (b.signatures == null || b.signatures.length <= 0) {
                    mo22086h().m22573v().m22567a("Could not get signatures");
                } else {
                    j = m21985a(u.digest(b.signatures[0].toByteArray()));
                }
            }
        }
        return j;
    }

    /* renamed from: a */
    public static byte[] m22017a(Parcelable parcelable) {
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

    /* renamed from: a */
    public static boolean m21990a(String str, String[] strArr) {
        Preconditions.m24858a(strArr);
        for (String str2 : strArr) {
            if (m21972c(str, str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final int m22032a(int i) {
        return GoogleApiAvailabilityLight.m24985a().m24983a(mo22088f(), GooglePlayServicesUtilLight.f19885a);
    }

    /* renamed from: a */
    public static long m22029a(long j, long j2) {
        return (j + (j2 * 60000)) / 86400000;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22020a(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            mo22086h().m22573v().m22566a("Params already contained engagement", Long.valueOf(j2));
        }
        bundle.putLong("_et", j + j2);
    }

    /* renamed from: a */
    public final void m22013a(zzw zzwVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            zzwVar.mo22864a(bundle);
        } catch (RemoteException e) {
            this.f21601a.mo22086h().m22573v().m22566a("Error returning string value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m22015a(zzw zzwVar, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            zzwVar.mo22864a(bundle);
        } catch (RemoteException e) {
            this.f21601a.mo22086h().m22573v().m22566a("Error returning long value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m22016a(zzw zzwVar, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            zzwVar.mo22864a(bundle);
        } catch (RemoteException e) {
            this.f21601a.mo22086h().m22573v().m22566a("Error returning int value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m22010a(zzw zzwVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            zzwVar.mo22864a(bundle);
        } catch (RemoteException e) {
            this.f21601a.mo22086h().m22573v().m22566a("Error returning byte array to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m22011a(zzw zzwVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            zzwVar.mo22864a(bundle);
        } catch (RemoteException e) {
            this.f21601a.mo22086h().m22573v().m22566a("Error returning boolean value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m22014a(zzw zzwVar, Bundle bundle) {
        try {
            zzwVar.mo22864a(bundle);
        } catch (RemoteException e) {
            this.f21601a.mo22086h().m22573v().m22566a("Error returning bundle value to wrapper", e);
        }
    }

    /* renamed from: a */
    public static Bundle m21987a(List<zzkw> list) {
        Bundle bundle = new Bundle();
        if (list == null) {
            return bundle;
        }
        for (zzkw zzkwVar : list) {
            String str = zzkwVar.f21948f;
            if (str != null) {
                bundle.putString(zzkwVar.f21944b, str);
            } else {
                Long l = zzkwVar.f21946d;
                if (l != null) {
                    bundle.putLong(zzkwVar.f21944b, l.longValue());
                } else {
                    Double d = zzkwVar.f21950h;
                    if (d != null) {
                        bundle.putDouble(zzkwVar.f21944b, d.doubleValue());
                    }
                }
            }
        }
        return bundle;
    }

    /* renamed from: a */
    public final void m22012a(zzw zzwVar, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            zzwVar.mo22864a(bundle);
        } catch (RemoteException e) {
            this.f21601a.mo22086h().m22573v().m22566a("Error returning bundle list to wrapper", e);
        }
    }

    /* renamed from: a */
    public final URL m22028a(long j, @NonNull String str, @NonNull String str2, long j2) {
        try {
            Preconditions.m24851b(str2);
            Preconditions.m24851b(str);
            String format = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", Long.valueOf(j), Integer.valueOf(m21959v())), str2, str, Long.valueOf(j2));
            if (str.equals(m22337l().m21901u())) {
                format = format.concat("&ddl_test=1");
            }
            return new URL(format);
        } catch (IllegalArgumentException | MalformedURLException e) {
            mo22086h().m22576s().m22566a("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    @SuppressLint({"ApplySharedPref"})
    /* renamed from: a */
    public final boolean m22004a(String str, double d) {
        try {
            SharedPreferences.Editor edit = mo22088f().getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            edit.putString("deeplink", str);
            edit.putLong("timestamp", Double.doubleToRawLongBits(d));
            return edit.commit();
        } catch (Exception e) {
            mo22086h().m22576s().m22566a("Failed to persist Deferred Deep Link. exception", e);
            return false;
        }
    }

    /* renamed from: a */
    public static long m22009a(zzam zzamVar) {
        long j = 0;
        if (zzamVar == null) {
            return 0L;
        }
        Iterator<String> it = zzamVar.iterator();
        while (it.hasNext()) {
            Object a = zzamVar.m22741a(it.next());
            if (a instanceof Parcelable[]) {
                j += ((Parcelable[]) a).length;
            }
        }
        return j;
    }
}

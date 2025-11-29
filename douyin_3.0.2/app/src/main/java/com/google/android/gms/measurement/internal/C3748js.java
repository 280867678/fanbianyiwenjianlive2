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
import androidx.core.app.NotificationCompat;
import com.alipay.sdk.app.p107a.C1442b;
import com.google.android.gms.common.C2772e;
import com.google.android.gms.common.C2777g;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.p190e.C2775c;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.C2958h;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3408lz;
import com.google.android.gms.measurement.p199a.C3476a;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import java.io.ByteArrayInputStream;
import java.math.BigInteger;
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
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import javax.security.auth.x500.X500Principal;
import kotlinx.coroutines.Debug;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.js */
/* loaded from: classes.dex */
public final class C3748js extends AbstractC3643fw {

    /* renamed from: a */
    private static final String[] f21333a = {"firebase_", "google_", "ga_"};

    /* renamed from: b */
    private SecureRandom f21334b;

    /* renamed from: d */
    private int f21336d;

    /* renamed from: e */
    private Integer f21337e = null;

    /* renamed from: c */
    private final AtomicLong f21335c = new AtomicLong(0);

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3748js(C3622fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3643fw
    /* renamed from: a */
    protected final boolean mo15925a() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3643fw
    @WorkerThread
    /* renamed from: b */
    protected final void mo15885b() {
        mo15665j();
        SecureRandom secureRandom = new SecureRandom();
        long nextLong = secureRandom.nextLong();
        if (nextLong == 0) {
            nextLong = secureRandom.nextLong();
            if (nextLong == 0) {
                mo15690D_().m16436e().m16429a("Utils falling back to Random for random id");
            }
        }
        this.f21335c.set(nextLong);
    }

    /* renamed from: c */
    public final long m15878c() {
        long andIncrement;
        long j;
        if (this.f21335c.get() == 0) {
            synchronized (this.f21335c) {
                long nextLong = new Random(System.nanoTime() ^ mo15663l().mo18446a()).nextLong();
                int i = this.f21336d + 1;
                this.f21336d = i;
                j = nextLong + i;
            }
            return j;
        }
        synchronized (this.f21335c) {
            this.f21335c.compareAndSet(-1L, 1L);
            andIncrement = this.f21335c.getAndIncrement();
        }
        return andIncrement;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final SecureRandom m15873d() {
        mo15665j();
        if (this.f21334b == null) {
            this.f21334b = new SecureRandom();
        }
        return this.f21334b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15900a(String str) {
        C2793aa.m19048a(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Bundle m15916a(@NonNull Uri uri) {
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
                bundle.putString(FirebaseAnalytics.C4012b.f22896J, str4);
            }
            if (!TextUtils.isEmpty(str3)) {
                bundle.putString(FirebaseAnalytics.C4012b.f22897K, str3);
            }
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString(FirebaseAnalytics.C4012b.f22898L, str2);
            }
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("gclid", str);
            }
            String queryParameter = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString(FirebaseAnalytics.C4012b.f22899M, queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString(FirebaseAnalytics.C4012b.f22900N, queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter(FirebaseAnalytics.C4012b.f22901O);
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString(FirebaseAnalytics.C4012b.f22901O, queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter(FirebaseAnalytics.C4012b.f22902P);
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString(FirebaseAnalytics.C4012b.f22902P, queryParameter4);
            }
            String queryParameter5 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("anid", queryParameter5);
            }
            return bundle;
        } catch (UnsupportedOperationException e) {
            mo15690D_().m16436e().m16428a("Install referrer url isn't a hierarchical URI", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15917a(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m15894a(String str, String str2) {
        if (str2 == null) {
            mo15690D_().m16437d().m16428a("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            mo15690D_().m16437d().m16428a("Name is required and can't be empty. Type", str);
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt)) {
                mo15690D_().m16437d().m16427a("Name must start with a letter. Type, name", str, str2);
                return false;
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                    charCount += Character.charCount(codePointAt2);
                } else {
                    mo15690D_().m16437d().m16427a("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final boolean m15880b(String str, String str2) {
        if (str2 == null) {
            mo15690D_().m16437d().m16428a("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            mo15690D_().m16437d().m16428a("Name is required and can't be empty. Type", str);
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
                        mo15690D_().m16437d().m16427a("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                        return false;
                    }
                }
                return true;
            }
            mo15690D_().m16437d().m16427a("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m15889a(String str, String[] strArr, String str2) {
        boolean z;
        boolean z2;
        if (str2 == null) {
            mo15690D_().m16437d().m16428a("Name is required and can't be null. Type", str);
            return false;
        }
        C2793aa.m19050a(str2);
        String[] strArr2 = f21333a;
        int length = strArr2.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            } else if (str2.startsWith(strArr2[i])) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z) {
            mo15690D_().m16437d().m16427a("Name starts with reserved prefix. Type, name", str, str2);
            return false;
        }
        if (strArr != null) {
            C2793aa.m19050a(strArr);
            int length2 = strArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    z2 = false;
                    break;
                } else if (m15871d(str2, strArr[i2])) {
                    z2 = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (z2) {
                mo15690D_().m16437d().m16427a("Name is reserved. Type, name", str, str2);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m15898a(String str, int i, String str2) {
        if (str2 == null) {
            mo15690D_().m16437d().m16428a("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        } else {
            mo15690D_().m16437d().m16426a("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m15882b(String str) {
        if (!m15880b(NotificationCompat.f2834ag, str)) {
            return 2;
        }
        if (!m15889a(NotificationCompat.f2834ag, C3649gb.f21041c, str)) {
            return 13;
        }
        return !m15898a(NotificationCompat.f2834ag, 40, str) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final int m15876c(String str) {
        if (!m15880b("user property", str)) {
            return 6;
        }
        if (!m15889a("user property", C3651gd.f21043b, str)) {
            return 15;
        }
        return !m15898a("user property", 24, str) ? 6 : 0;
    }

    /* renamed from: a */
    private final boolean m15893a(String str, String str2, int i, Object obj, boolean z) {
        Parcelable[] parcelableArr;
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            String valueOf = String.valueOf(obj);
            if (valueOf.codePointCount(0, valueOf.length()) <= i) {
                return true;
            }
            mo15690D_().m16434u().m16426a("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(valueOf.length()));
            return false;
        } else if ((obj instanceof Bundle) && z) {
            return true;
        } else {
            if ((obj instanceof Parcelable[]) && z) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        mo15690D_().m16434u().m16427a("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str2);
                        return false;
                    }
                }
                return true;
            } else if (!(obj instanceof ArrayList) || !z) {
                return false;
            } else {
                ArrayList arrayList = (ArrayList) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    if (!(obj2 instanceof Bundle)) {
                        mo15690D_().m16434u().m16427a("All ArrayList elements must be of type Bundle. Value type, name", obj2.getClass(), str2);
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final boolean m15874c(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (m15866g(str)) {
                return true;
            }
            if (this.f21034x.m16317n()) {
                mo15690D_().m16437d().m16428a("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", C3589dw.m16443a(str));
            }
            return false;
        } else if (TextUtils.isEmpty(str2)) {
            if (this.f21034x.m16317n()) {
                mo15690D_().m16437d().m16429a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        } else if (m15866g(str2)) {
            return true;
        } else {
            mo15690D_().m16437d().m16428a("Invalid admob_app_id. Analytics disabled.", C3589dw.m16443a(str2));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15890a(String str, String str2, String str3, String str4) {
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

    @VisibleForTesting
    /* renamed from: g */
    private static boolean m15866g(String str) {
        C2793aa.m19050a(str);
        return str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    /* renamed from: a */
    private static Object m15923a(int i, Object obj, boolean z) {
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
                return m15896a(String.valueOf(obj), i, z);
            }
            return null;
        }
    }

    /* renamed from: a */
    public static String m15896a(String str, int i, boolean z) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Object m15895a(String str, Object obj) {
        int i = 256;
        if ("_ev".equals(str)) {
            return m15923a(256, obj, true);
        }
        if (!m15869e(str)) {
            i = 100;
        }
        return m15923a(i, obj, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Bundle[] m15901a(Object obj) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e9  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle m15891a(java.lang.String r18, java.lang.String r19, android.os.Bundle r20, @androidx.annotation.Nullable java.util.List<java.lang.String> r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C3748js.m15891a(java.lang.String, java.lang.String, android.os.Bundle, java.util.List, boolean, boolean):android.os.Bundle");
    }

    /* renamed from: a */
    private static boolean m15914a(Bundle bundle, int i) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    /* renamed from: a */
    private static void m15912a(Bundle bundle, Object obj) {
        C2793aa.m19050a(bundle);
        if (obj == null) {
            return;
        }
        if ((obj instanceof String) || (obj instanceof CharSequence)) {
            bundle.putLong("_el", String.valueOf(obj).length());
        }
    }

    /* renamed from: h */
    private static int m15865h(String str) {
        if ("_ldl".equals(str)) {
            return 2048;
        }
        return FileDownloadModel.f25357c.equals(str) ? 256 : 36;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m15881b(String str, Object obj) {
        boolean z;
        if ("_ldl".equals(str)) {
            z = m15893a("user property referrer", str, m15865h(str), obj, false);
        } else {
            z = m15893a("user property", str, m15865h(str), obj, false);
        }
        return z ? 0 : 7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final Object m15875c(String str, Object obj) {
        if ("_ldl".equals(str)) {
            return m15923a(m15865h(str), obj, true);
        }
        return m15923a(m15865h(str), obj, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m15911a(Bundle bundle, String str, Object obj) {
        if (bundle != null) {
            if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof String) {
                bundle.putString(str, String.valueOf(obj));
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (str != null) {
                mo15690D_().m16434u().m16427a("Not putting event parameter. Invalid value type. name, type", mo15687G_().m16454b(str), obj != null ? obj.getClass().getSimpleName() : null);
            }
        }
    }

    /* renamed from: a */
    public final void m15922a(int i, String str, String str2, int i2) {
        m15897a((String) null, i, str, str2, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m15897a(String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        m15914a(bundle, i);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        this.f21034x.mo15693A_();
        this.f21034x.m16321h().m16178a(Debug.f31904c, "_err", bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static MessageDigest m15870e() {
        MessageDigest instance;
        for (int i = 0; i < 2; i++) {
            try {
                instance = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (instance != null) {
                return instance;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* renamed from: a */
    public static long m15886a(byte[] bArr) {
        C2793aa.m19050a(bArr);
        int i = 0;
        C2793aa.m19046a(bArr.length > 0);
        long j = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j += (bArr[length] & 255) << i;
            i += 8;
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15918a(Context context, boolean z) {
        C2793aa.m19050a(context);
        if (Build.VERSION.SDK_INT >= 24) {
            return m15884b(context, "com.google.android.gms.measurement.AppMeasurementJobService");
        }
        return m15884b(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    /* renamed from: b */
    private static boolean m15884b(Context context, String str) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final boolean m15872d(String str) {
        mo15665j();
        if (C2775c.m19172a(mo15686H_()).m19178a(str) == 0) {
            return true;
        }
        mo15690D_().m16432w().m16428a("Permission not granted", str);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static boolean m15869e(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static boolean m15871d(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.equals(str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15902a(Boolean bool, Boolean bool2) {
        if (bool == null && bool2 == null) {
            return true;
        }
        if (bool == null) {
            return false;
        }
        return bool.equals(bool2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m15887a(@Nullable List<String> list, @Nullable List<String> list2) {
        if (list == null && list2 == null) {
            return true;
        }
        if (list == null) {
            return false;
        }
        return list.equals(list2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public final boolean m15867f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String w = mo15692B_().m15803w();
        mo15693A_();
        return w.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Bundle m15915a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object a = m15895a(str, bundle.get(str));
                if (a == null) {
                    mo15690D_().m16434u().m16428a("Param value can't be null", mo15687G_().m16454b(str));
                } else {
                    m15911a(bundle2, str, a);
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final zzan m15892a(String str, String str2, Bundle bundle, String str3, long j, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (m15882b(str2) == 0) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            bundle2.putString("_o", str3);
            return new zzan(str2, new zzam(m15915a(m15891a(str, str2, bundle2, C2958h.m18459a("_o"), false, false))), str3, j);
        }
        mo15690D_().m16450J_().m16428a("Invalid conditional property event name", mo15687G_().m16452c(str2));
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final long m15919a(Context context, String str) {
        mo15665j();
        C2793aa.m19050a(context);
        C2793aa.m19048a(str);
        PackageManager packageManager = context.getPackageManager();
        MessageDigest e = m15870e();
        long j = -1;
        if (e == null) {
            mo15690D_().m16450J_().m16429a("Could not get MD5 instance");
            return -1L;
        }
        if (packageManager != null) {
            try {
                if (!m15877c(context, str)) {
                    PackageInfo b = C2775c.m19172a(context).m19173b(mo15686H_().getPackageName(), 64);
                    if (b.signatures == null || b.signatures.length <= 0) {
                        mo15690D_().m16436e().m16429a("Could not get signatures");
                    } else {
                        j = m15886a(e.digest(b.signatures[0].toByteArray()));
                    }
                } else {
                    j = 0;
                }
                return j;
            } catch (PackageManager.NameNotFoundException e2) {
                mo15690D_().m16450J_().m16428a("Package name not found", e2);
            }
        }
        return 0L;
    }

    @VisibleForTesting
    /* renamed from: c */
    private final boolean m15877c(Context context, String str) {
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo b = C2775c.m19172a(context).m19173b(str, 64);
            if (b == null || b.signatures == null || b.signatures.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(b.signatures[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            mo15690D_().m16450J_().m16428a("Package name not found", e);
            return true;
        } catch (CertificateException e2) {
            mo15690D_().m16450J_().m16428a("Error obtaining certificate", e2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m15910a(Parcelable parcelable) {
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

    /* renamed from: b */
    public static Bundle m15883b(Bundle bundle) {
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

    /* renamed from: f */
    public final int m15868f() {
        if (this.f21337e == null) {
            this.f21337e = Integer.valueOf(C2772e.m19193b().m19184e(mo15686H_()) / 1000);
        }
        return this.f21337e.intValue();
    }

    /* renamed from: a */
    public final int m15924a(int i) {
        return C2772e.m19193b().mo19190b(mo15686H_(), C2777g.f19336e);
    }

    /* renamed from: a */
    public static long m15921a(long j, long j2) {
        return (j + (j2 * 60000)) / 86400000;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: u */
    public final String m15864u() {
        byte[] bArr = new byte[16];
        m15873d().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m15913a(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            mo15690D_().m16436e().m16428a("Params already contained engagement", Long.valueOf(j2));
        }
        bundle.putLong("_et", j + j2);
    }

    /* renamed from: a */
    public final void m15906a(AbstractC3408lz lzVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            lzVar.mo17309a(bundle);
        } catch (RemoteException e) {
            this.f21034x.mo15690D_().m16436e().m16428a("Error returning string value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m15908a(AbstractC3408lz lzVar, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            lzVar.mo17309a(bundle);
        } catch (RemoteException e) {
            this.f21034x.mo15690D_().m16436e().m16428a("Error returning long value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m15909a(AbstractC3408lz lzVar, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            lzVar.mo17309a(bundle);
        } catch (RemoteException e) {
            this.f21034x.mo15690D_().m16436e().m16428a("Error returning int value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m15903a(AbstractC3408lz lzVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            lzVar.mo17309a(bundle);
        } catch (RemoteException e) {
            this.f21034x.mo15690D_().m16436e().m16428a("Error returning byte array to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m15904a(AbstractC3408lz lzVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            lzVar.mo17309a(bundle);
        } catch (RemoteException e) {
            this.f21034x.mo15690D_().m16436e().m16428a("Error returning boolean value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m15907a(AbstractC3408lz lzVar, Bundle bundle) {
        try {
            lzVar.mo17309a(bundle);
        } catch (RemoteException e) {
            this.f21034x.mo15690D_().m16436e().m16428a("Error returning bundle value to wrapper", e);
        }
    }

    /* renamed from: a */
    public static Bundle m15888a(List<zzkj> list) {
        Bundle bundle = new Bundle();
        if (list == null) {
            return bundle;
        }
        for (zzkj zzkjVar : list) {
            if (zzkjVar.f21515d != null) {
                bundle.putString(zzkjVar.f21512a, zzkjVar.f21515d);
            } else if (zzkjVar.f21514c != null) {
                bundle.putLong(zzkjVar.f21512a, zzkjVar.f21514c.longValue());
            } else if (zzkjVar.f21517f != null) {
                bundle.putDouble(zzkjVar.f21512a, zzkjVar.f21517f.doubleValue());
            }
        }
        return bundle;
    }

    /* renamed from: a */
    public final void m15905a(AbstractC3408lz lzVar, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            lzVar.mo17309a(bundle);
        } catch (RemoteException e) {
            this.f21034x.mo15690D_().m16436e().m16428a("Error returning bundle list to wrapper", e);
        }
    }

    /* renamed from: b */
    public static ArrayList<Bundle> m15879b(List<zzv> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (zzv zzvVar : list) {
            Bundle bundle = new Bundle();
            bundle.putString(C1442b.f9734at, zzvVar.f21542a);
            bundle.putString("origin", zzvVar.f21543b);
            bundle.putLong(C3476a.C3477a.f20635m, zzvVar.f21545d);
            bundle.putString("name", zzvVar.f21544c.f21512a);
            C3645fy.m16215a(bundle, zzvVar.f21544c.m15654a());
            bundle.putBoolean(C3476a.C3477a.f20636n, zzvVar.f21546e);
            if (zzvVar.f21547f != null) {
                bundle.putString(C3476a.C3477a.f20626d, zzvVar.f21547f);
            }
            if (zzvVar.f21548g != null) {
                bundle.putString(C3476a.C3477a.f20628f, zzvVar.f21548g.f21508a);
                if (zzvVar.f21548g.f21509b != null) {
                    bundle.putBundle(C3476a.C3477a.f20629g, zzvVar.f21548g.f21509b.m15658b());
                }
            }
            bundle.putLong(C3476a.C3477a.f20627e, zzvVar.f21549h);
            if (zzvVar.f21550i != null) {
                bundle.putString(C3476a.C3477a.f20630h, zzvVar.f21550i.f21508a);
                if (zzvVar.f21550i.f21509b != null) {
                    bundle.putBundle(C3476a.C3477a.f20631i, zzvVar.f21550i.f21509b.m15658b());
                }
            }
            bundle.putLong(C3476a.C3477a.f20637o, zzvVar.f21544c.f21513b);
            bundle.putLong(C3476a.C3477a.f20632j, zzvVar.f21551j);
            if (zzvVar.f21552k != null) {
                bundle.putString(C3476a.C3477a.f20633k, zzvVar.f21552k.f21508a);
                if (zzvVar.f21552k.f21509b != null) {
                    bundle.putBundle(C3476a.C3477a.f20634l, zzvVar.f21552k.f21509b.m15658b());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* renamed from: a */
    public final URL m15920a(long j, @NonNull String str, @NonNull String str2, long j2) {
        try {
            C2793aa.m19048a(str2);
            C2793aa.m19048a(str);
            String format = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", Long.valueOf(j), Integer.valueOf(m15868f())), str2, str, Long.valueOf(j2));
            if (str.equals(mo15692B_().m15802x())) {
                format = format.concat("&ddl_test=1");
            }
            return new URL(format);
        } catch (IllegalArgumentException | MalformedURLException e) {
            mo15690D_().m16450J_().m16428a("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ApplySharedPref"})
    /* renamed from: a */
    public final boolean m15899a(String str, double d) {
        try {
            SharedPreferences.Editor edit = mo15686H_().getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            edit.putString("deeplink", str);
            edit.putLong("timestamp", Double.doubleToRawLongBits(d));
            return edit.commit();
        } catch (Exception e) {
            mo15690D_().m16450J_().m16428a("Failed to persist Deferred Deep Link. exception", e);
            return false;
        }
    }

    /* renamed from: v */
    public final boolean m15863v() {
        try {
            mo15686H_().getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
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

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
import com.alipay.sdk.app.p114a.C1654b;
import com.google.android.gms.common.C3135e;
import com.google.android.gms.common.C3140g;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.p210e.C3138c;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.C3321h;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.AbstractC3771lz;
import com.google.android.gms.measurement.p219a.C3839a;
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
import kotlinx.coroutines.C7025as;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.js */
/* loaded from: classes.dex */
public final class C4111js extends AbstractC4006fw {

    /* renamed from: a */
    private static final String[] f23359a = {"firebase_", "google_", "ga_"};

    /* renamed from: b */
    private SecureRandom f23360b;

    /* renamed from: d */
    private int f23362d;

    /* renamed from: e */
    private Integer f23363e = null;

    /* renamed from: c */
    private final AtomicLong f23361c = new AtomicLong(0);

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4111js(C3985fb fbVar) {
        super(fbVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4006fw
    /* renamed from: a */
    protected final boolean mo18510a() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4006fw
    @WorkerThread
    /* renamed from: b */
    protected final void mo18470b() {
        mo18251j();
        SecureRandom secureRandom = new SecureRandom();
        long nextLong = secureRandom.nextLong();
        if (nextLong == 0) {
            nextLong = secureRandom.nextLong();
            if (nextLong == 0) {
                mo18276C_().m19021e().m19014a("Utils falling back to Random for random id");
            }
        }
        this.f23361c.set(nextLong);
    }

    /* renamed from: c */
    public final long m18463c() {
        long andIncrement;
        long j;
        if (this.f23361c.get() == 0) {
            synchronized (this.f23361c) {
                long nextLong = new Random(System.nanoTime() ^ mo18249l().mo21031a()).nextLong();
                int i = this.f23362d + 1;
                this.f23362d = i;
                j = nextLong + i;
            }
            return j;
        }
        synchronized (this.f23361c) {
            this.f23361c.compareAndSet(-1L, 1L);
            andIncrement = this.f23361c.getAndIncrement();
        }
        return andIncrement;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: d */
    public final SecureRandom m18458d() {
        mo18251j();
        if (this.f23360b == null) {
            this.f23360b = new SecureRandom();
        }
        return this.f23360b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m18485a(String str) {
        C3156aa.m21633a(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Bundle m18501a(@NonNull Uri uri) {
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
                bundle.putString(FirebaseAnalytics.C4375b.f24922J, str4);
            }
            if (!TextUtils.isEmpty(str3)) {
                bundle.putString(FirebaseAnalytics.C4375b.f24923K, str3);
            }
            if (!TextUtils.isEmpty(str2)) {
                bundle.putString(FirebaseAnalytics.C4375b.f24924L, str2);
            }
            if (!TextUtils.isEmpty(str)) {
                bundle.putString("gclid", str);
            }
            String queryParameter = uri.getQueryParameter("utm_term");
            if (!TextUtils.isEmpty(queryParameter)) {
                bundle.putString(FirebaseAnalytics.C4375b.f24925M, queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("utm_content");
            if (!TextUtils.isEmpty(queryParameter2)) {
                bundle.putString(FirebaseAnalytics.C4375b.f24926N, queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter(FirebaseAnalytics.C4375b.f24927O);
            if (!TextUtils.isEmpty(queryParameter3)) {
                bundle.putString(FirebaseAnalytics.C4375b.f24927O, queryParameter3);
            }
            String queryParameter4 = uri.getQueryParameter(FirebaseAnalytics.C4375b.f24928P);
            if (!TextUtils.isEmpty(queryParameter4)) {
                bundle.putString(FirebaseAnalytics.C4375b.f24928P, queryParameter4);
            }
            String queryParameter5 = uri.getQueryParameter("anid");
            if (!TextUtils.isEmpty(queryParameter5)) {
                bundle.putString("anid", queryParameter5);
            }
            return bundle;
        } catch (UnsupportedOperationException e) {
            mo18276C_().m19021e().m19013a("Install referrer url isn't a hierarchical URI", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m18502a(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        return "android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m18479a(String str, String str2) {
        if (str2 == null) {
            mo18276C_().m19022d().m19013a("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            mo18276C_().m19022d().m19013a("Name is required and can't be empty. Type", str);
            return false;
        } else {
            int codePointAt = str2.codePointAt(0);
            if (!Character.isLetter(codePointAt)) {
                mo18276C_().m19022d().m19012a("Name must start with a letter. Type, name", str, str2);
                return false;
            }
            int length = str2.length();
            int charCount = Character.charCount(codePointAt);
            while (charCount < length) {
                int codePointAt2 = str2.codePointAt(charCount);
                if (codePointAt2 == 95 || Character.isLetterOrDigit(codePointAt2)) {
                    charCount += Character.charCount(codePointAt2);
                } else {
                    mo18276C_().m19022d().m19012a("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final boolean m18465b(String str, String str2) {
        if (str2 == null) {
            mo18276C_().m19022d().m19013a("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.length() == 0) {
            mo18276C_().m19022d().m19013a("Name is required and can't be empty. Type", str);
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
                        mo18276C_().m19022d().m19012a("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                        return false;
                    }
                }
                return true;
            }
            mo18276C_().m19022d().m19012a("Name must start with a letter or _ (underscore). Type, name", str, str2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m18474a(String str, String[] strArr, String str2) {
        boolean z;
        boolean z2;
        if (str2 == null) {
            mo18276C_().m19022d().m19013a("Name is required and can't be null. Type", str);
            return false;
        }
        C3156aa.m21635a(str2);
        String[] strArr2 = f23359a;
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
            mo18276C_().m19022d().m19012a("Name starts with reserved prefix. Type, name", str, str2);
            return false;
        }
        if (strArr != null) {
            C3156aa.m21635a(strArr);
            int length2 = strArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    z2 = false;
                    break;
                } else if (m18456d(str2, strArr[i2])) {
                    z2 = true;
                    break;
                } else {
                    i2++;
                }
            }
            if (z2) {
                mo18276C_().m19022d().m19012a("Name is reserved. Type, name", str, str2);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m18483a(String str, int i, String str2) {
        if (str2 == null) {
            mo18276C_().m19022d().m19013a("Name is required and can't be null. Type", str);
            return false;
        } else if (str2.codePointCount(0, str2.length()) <= i) {
            return true;
        } else {
            mo18276C_().m19022d().m19011a("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i), str2);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m18467b(String str) {
        if (!m18465b(NotificationCompat.f4165ai, str)) {
            return 2;
        }
        if (!m18474a(NotificationCompat.f4165ai, C4012gb.f23067c, str)) {
            return 13;
        }
        return !m18483a(NotificationCompat.f4165ai, 40, str) ? 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final int m18461c(String str) {
        if (!m18465b("user property", str)) {
            return 6;
        }
        if (!m18474a("user property", C4014gd.f23069b, str)) {
            return 15;
        }
        return !m18483a("user property", 24, str) ? 6 : 0;
    }

    /* renamed from: a */
    private final boolean m18478a(String str, String str2, int i, Object obj, boolean z) {
        Parcelable[] parcelableArr;
        if (obj == null || (obj instanceof Long) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Boolean) || (obj instanceof Double)) {
            return true;
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            String valueOf = String.valueOf(obj);
            if (valueOf.codePointCount(0, valueOf.length()) <= i) {
                return true;
            }
            mo18276C_().m19019u().m19011a("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(valueOf.length()));
            return false;
        } else if ((obj instanceof Bundle) && z) {
            return true;
        } else {
            if ((obj instanceof Parcelable[]) && z) {
                for (Parcelable parcelable : (Parcelable[]) obj) {
                    if (!(parcelable instanceof Bundle)) {
                        mo18276C_().m19019u().m19012a("All Parcelable[] elements must be of type Bundle. Value type, name", parcelable.getClass(), str2);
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
                        mo18276C_().m19019u().m19012a("All ArrayList elements must be of type Bundle. Value type, name", obj2.getClass(), str2);
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final boolean m18459c(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (m18451g(str)) {
                return true;
            }
            if (this.f23060x.m18902n()) {
                mo18276C_().m19022d().m19013a("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", C3952dw.m19028a(str));
            }
            return false;
        } else if (TextUtils.isEmpty(str2)) {
            if (this.f23060x.m18902n()) {
                mo18276C_().m19022d().m19014a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        } else if (m18451g(str2)) {
            return true;
        } else {
            mo18276C_().m19022d().m19013a("Invalid admob_app_id. Analytics disabled.", C3952dw.m19028a(str2));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m18475a(String str, String str2, String str3, String str4) {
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
    private static boolean m18451g(String str) {
        C3156aa.m21635a(str);
        return str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    /* renamed from: a */
    private static Object m18508a(int i, Object obj, boolean z) {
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
                return m18481a(String.valueOf(obj), i, z);
            }
            return null;
        }
    }

    /* renamed from: a */
    public static String m18481a(String str, int i, boolean z) {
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
    public final Object m18480a(String str, Object obj) {
        int i = 256;
        if ("_ev".equals(str)) {
            return m18508a(256, obj, true);
        }
        if (!m18454e(str)) {
            i = 100;
        }
        return m18508a(i, obj, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Bundle[] m18486a(Object obj) {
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
    public final android.os.Bundle m18476a(java.lang.String r18, java.lang.String r19, android.os.Bundle r20, @androidx.annotation.Nullable java.util.List<java.lang.String> r21, boolean r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C4111js.m18476a(java.lang.String, java.lang.String, android.os.Bundle, java.util.List, boolean, boolean):android.os.Bundle");
    }

    /* renamed from: a */
    private static boolean m18499a(Bundle bundle, int i) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i);
        return true;
    }

    /* renamed from: a */
    private static void m18497a(Bundle bundle, Object obj) {
        C3156aa.m21635a(bundle);
        if (obj == null) {
            return;
        }
        if ((obj instanceof String) || (obj instanceof CharSequence)) {
            bundle.putLong("_el", String.valueOf(obj).length());
        }
    }

    /* renamed from: h */
    private static int m18450h(String str) {
        if ("_ldl".equals(str)) {
            return 2048;
        }
        return FileDownloadModel.f27541c.equals(str) ? 256 : 36;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final int m18466b(String str, Object obj) {
        boolean z;
        if ("_ldl".equals(str)) {
            z = m18478a("user property referrer", str, m18450h(str), obj, false);
        } else {
            z = m18478a("user property", str, m18450h(str), obj, false);
        }
        return z ? 0 : 7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public final Object m18460c(String str, Object obj) {
        if ("_ldl".equals(str)) {
            return m18508a(m18450h(str), obj, true);
        }
        return m18508a(m18450h(str), obj, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18496a(Bundle bundle, String str, Object obj) {
        if (bundle != null) {
            if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof String) {
                bundle.putString(str, String.valueOf(obj));
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (str != null) {
                mo18276C_().m19019u().m19012a("Not putting event parameter. Invalid value type. name, type", mo18273F_().m19039b(str), obj != null ? obj.getClass().getSimpleName() : null);
            }
        }
    }

    /* renamed from: a */
    public final void m18507a(int i, String str, String str2, int i2) {
        m18482a((String) null, i, str, str2, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m18482a(String str, int i, String str2, String str3, int i2) {
        Bundle bundle = new Bundle();
        m18499a(bundle, i);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i == 6 || i == 7 || i == 2) {
            bundle.putLong("_el", i2);
        }
        this.f23060x.mo18247z_();
        this.f23060x.m18906h().m18763a(C7025as.f35422c, "_err", bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static MessageDigest m18455e() {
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
    public static long m18471a(byte[] bArr) {
        C3156aa.m21635a(bArr);
        int i = 0;
        C3156aa.m21631a(bArr.length > 0);
        long j = 0;
        for (int length = bArr.length - 1; length >= 0 && length >= bArr.length - 8; length--) {
            j += (bArr[length] & 255) << i;
            i += 8;
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m18503a(Context context, boolean z) {
        C3156aa.m21635a(context);
        if (Build.VERSION.SDK_INT >= 24) {
            return m18469b(context, "com.google.android.gms.measurement.AppMeasurementJobService");
        }
        return m18469b(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    /* renamed from: b */
    private static boolean m18469b(Context context, String str) {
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
    public final boolean m18457d(String str) {
        mo18251j();
        if (C3138c.m21757a(mo18272G_()).m21763a(str) == 0) {
            return true;
        }
        mo18276C_().m19017w().m19013a("Permission not granted", str);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static boolean m18454e(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static boolean m18456d(String str, String str2) {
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
    public static boolean m18487a(Boolean bool, Boolean bool2) {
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
    public static boolean m18472a(@Nullable List<String> list, @Nullable List<String> list2) {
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
    public final boolean m18452f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String w = mo18278A_().m18388w();
        mo18247z_();
        return w.equals(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final Bundle m18500a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object a = m18480a(str, bundle.get(str));
                if (a == null) {
                    mo18276C_().m19019u().m19013a("Param value can't be null", mo18273F_().m19039b(str));
                } else {
                    m18496a(bundle2, str, a);
                }
            }
        }
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final zzan m18477a(String str, String str2, Bundle bundle, String str3, long j, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (m18467b(str2) == 0) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            bundle2.putString("_o", str3);
            return new zzan(str2, new zzam(m18500a(m18476a(str, str2, bundle2, C3321h.m21044a("_o"), false, false))), str3, j);
        }
        mo18276C_().m19035I_().m19013a("Invalid conditional property event name", mo18273F_().m19037c(str2));
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final long m18504a(Context context, String str) {
        mo18251j();
        C3156aa.m21635a(context);
        C3156aa.m21633a(str);
        PackageManager packageManager = context.getPackageManager();
        MessageDigest e = m18455e();
        long j = -1;
        if (e == null) {
            mo18276C_().m19035I_().m19014a("Could not get MD5 instance");
            return -1L;
        }
        if (packageManager != null) {
            try {
                if (!m18462c(context, str)) {
                    PackageInfo b = C3138c.m21757a(context).m21758b(mo18272G_().getPackageName(), 64);
                    if (b.signatures == null || b.signatures.length <= 0) {
                        mo18276C_().m19021e().m19014a("Could not get signatures");
                    } else {
                        j = m18471a(e.digest(b.signatures[0].toByteArray()));
                    }
                } else {
                    j = 0;
                }
                return j;
            } catch (PackageManager.NameNotFoundException e2) {
                mo18276C_().m19035I_().m19013a("Package name not found", e2);
            }
        }
        return 0L;
    }

    @VisibleForTesting
    /* renamed from: c */
    private final boolean m18462c(Context context, String str) {
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo b = C3138c.m21757a(context).m21758b(str, 64);
            if (b == null || b.signatures == null || b.signatures.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(b.signatures[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e) {
            mo18276C_().m19035I_().m19013a("Package name not found", e);
            return true;
        } catch (CertificateException e2) {
            mo18276C_().m19035I_().m19013a("Error obtaining certificate", e2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m18495a(Parcelable parcelable) {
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
    public static Bundle m18468b(Bundle bundle) {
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
    public final int m18453f() {
        if (this.f23363e == null) {
            this.f23363e = Integer.valueOf(C3135e.m21778b().m21769e(mo18272G_()) / 1000);
        }
        return this.f23363e.intValue();
    }

    /* renamed from: a */
    public final int m18509a(int i) {
        return C3135e.m21778b().mo21775b(mo18272G_(), C3140g.f21362e);
    }

    /* renamed from: a */
    public static long m18506a(long j, long j2) {
        return (j + (j2 * 60000)) / 86400000;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: u */
    public final String m18449u() {
        byte[] bArr = new byte[16];
        m18458d().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    /* renamed from: a */
    public final void m18498a(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            mo18276C_().m19021e().m19013a("Params already contained engagement", Long.valueOf(j2));
        }
        bundle.putLong("_et", j + j2);
    }

    /* renamed from: a */
    public final void m18491a(AbstractC3771lz lzVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            lzVar.mo19894a(bundle);
        } catch (RemoteException e) {
            this.f23060x.mo18276C_().m19021e().m19013a("Error returning string value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m18493a(AbstractC3771lz lzVar, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            lzVar.mo19894a(bundle);
        } catch (RemoteException e) {
            this.f23060x.mo18276C_().m19021e().m19013a("Error returning long value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m18494a(AbstractC3771lz lzVar, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i);
        try {
            lzVar.mo19894a(bundle);
        } catch (RemoteException e) {
            this.f23060x.mo18276C_().m19021e().m19013a("Error returning int value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m18488a(AbstractC3771lz lzVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            lzVar.mo19894a(bundle);
        } catch (RemoteException e) {
            this.f23060x.mo18276C_().m19021e().m19013a("Error returning byte array to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m18489a(AbstractC3771lz lzVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            lzVar.mo19894a(bundle);
        } catch (RemoteException e) {
            this.f23060x.mo18276C_().m19021e().m19013a("Error returning boolean value to wrapper", e);
        }
    }

    /* renamed from: a */
    public final void m18492a(AbstractC3771lz lzVar, Bundle bundle) {
        try {
            lzVar.mo19894a(bundle);
        } catch (RemoteException e) {
            this.f23060x.mo18276C_().m19021e().m19013a("Error returning bundle value to wrapper", e);
        }
    }

    /* renamed from: a */
    public static Bundle m18473a(List<zzkj> list) {
        Bundle bundle = new Bundle();
        if (list == null) {
            return bundle;
        }
        for (zzkj zzkjVar : list) {
            if (zzkjVar.f23541d != null) {
                bundle.putString(zzkjVar.f23538a, zzkjVar.f23541d);
            } else if (zzkjVar.f23540c != null) {
                bundle.putLong(zzkjVar.f23538a, zzkjVar.f23540c.longValue());
            } else if (zzkjVar.f23543f != null) {
                bundle.putDouble(zzkjVar.f23538a, zzkjVar.f23543f.doubleValue());
            }
        }
        return bundle;
    }

    /* renamed from: a */
    public final void m18490a(AbstractC3771lz lzVar, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            lzVar.mo19894a(bundle);
        } catch (RemoteException e) {
            this.f23060x.mo18276C_().m19021e().m19013a("Error returning bundle list to wrapper", e);
        }
    }

    /* renamed from: b */
    public static ArrayList<Bundle> m18464b(List<zzv> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (zzv zzvVar : list) {
            Bundle bundle = new Bundle();
            bundle.putString(C1654b.f11264at, zzvVar.f23568a);
            bundle.putString("origin", zzvVar.f23569b);
            bundle.putLong(C3839a.C3840a.f22661m, zzvVar.f23571d);
            bundle.putString("name", zzvVar.f23570c.f23538a);
            C4008fy.m18800a(bundle, zzvVar.f23570c.m18239a());
            bundle.putBoolean(C3839a.C3840a.f22662n, zzvVar.f23572e);
            if (zzvVar.f23573f != null) {
                bundle.putString(C3839a.C3840a.f22652d, zzvVar.f23573f);
            }
            if (zzvVar.f23574g != null) {
                bundle.putString(C3839a.C3840a.f22654f, zzvVar.f23574g.f23534a);
                if (zzvVar.f23574g.f23535b != null) {
                    bundle.putBundle(C3839a.C3840a.f22655g, zzvVar.f23574g.f23535b.m18243b());
                }
            }
            bundle.putLong(C3839a.C3840a.f22653e, zzvVar.f23575h);
            if (zzvVar.f23576i != null) {
                bundle.putString(C3839a.C3840a.f22656h, zzvVar.f23576i.f23534a);
                if (zzvVar.f23576i.f23535b != null) {
                    bundle.putBundle(C3839a.C3840a.f22657i, zzvVar.f23576i.f23535b.m18243b());
                }
            }
            bundle.putLong(C3839a.C3840a.f22663o, zzvVar.f23570c.f23539b);
            bundle.putLong(C3839a.C3840a.f22658j, zzvVar.f23577j);
            if (zzvVar.f23578k != null) {
                bundle.putString(C3839a.C3840a.f22659k, zzvVar.f23578k.f23534a);
                if (zzvVar.f23578k.f23535b != null) {
                    bundle.putBundle(C3839a.C3840a.f22660l, zzvVar.f23578k.f23535b.m18243b());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    /* renamed from: a */
    public final URL m18505a(long j, @NonNull String str, @NonNull String str2, long j2) {
        try {
            C3156aa.m21633a(str2);
            C3156aa.m21633a(str);
            String format = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", Long.valueOf(j), Integer.valueOf(m18453f())), str2, str, Long.valueOf(j2));
            if (str.equals(mo18278A_().m18387x())) {
                format = format.concat("&ddl_test=1");
            }
            return new URL(format);
        } catch (IllegalArgumentException | MalformedURLException e) {
            mo18276C_().m19035I_().m19013a("Failed to create BOW URL for Deferred Deep Link. exception", e.getMessage());
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"ApplySharedPref"})
    /* renamed from: a */
    public final boolean m18484a(String str, double d) {
        try {
            SharedPreferences.Editor edit = mo18272G_().getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
            edit.putString("deeplink", str);
            edit.putLong("timestamp", Double.doubleToRawLongBits(d));
            return edit.commit();
        } catch (Exception e) {
            mo18276C_().m19035I_().m19013a("Failed to persist Deferred Deep Link. exception", e);
            return false;
        }
    }

    /* renamed from: v */
    public final boolean m18448v() {
        try {
            mo18272G_().getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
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

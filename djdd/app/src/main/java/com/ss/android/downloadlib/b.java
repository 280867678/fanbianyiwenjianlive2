package com.ss.android.downloadlib;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.x0;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.ali.auth.third.core.model.Constants;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.f.e;
import com.ss.android.downloadlib.f.h;
import com.ss.android.downloadlib.f.i;
import com.ss.android.socialbase.appdownloader.DownloadHandlerService;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.downloader.f.c;
import com.stub.StubApp;
import d.k.a.a.a.d.a;
import d.k.a.a.a.d.d;
import d.k.a.a.a.d.e;
import d.k.a.b.b.a.b;
import d.k.a.b.b.a.c;
import d.k.a.d.a.d.d0;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AdDownloadCompletedEventHandlerImpl.java */
/* loaded from: classes.dex */
public class b implements d.k.a.b.b.b {

    /* renamed from: c  reason: collision with root package name */
    private static String f5575c = "b";

    /* renamed from: d  reason: collision with root package name */
    private static b f5576d;

    /* renamed from: a  reason: collision with root package name */
    private volatile boolean f5577a = false;

    /* renamed from: b  reason: collision with root package name */
    private Set<String> f5578b = new CopyOnWriteArraySet();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AdDownloadCompletedEventHandlerImpl.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f5619a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d.k.a.b.b.c.a f5620b;

        a(String str, d.k.a.b.b.c.a aVar) {
            this.f5619a = str;
            this.f5620b = aVar;
        }

        /* renamed from: ٌٍٍَََُِِِْْْٖٖٖٖٟٟٟٜٖٟٖٝٚٓٙ٘ٗٝٝ٘ٗٔٞٗٛٗ٘  reason: not valid java name and contains not printable characters */
        private static String m4736(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8620));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10205));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 4136));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍٍَِِِّّْْْْٜٜٕٖٟٟٜٟٕٜٚٔٞٚٚٝٙٙٝٙ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m4737(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1506452790);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            r.a().getSharedPreferences(m4736("⇟➭ၷﾞ⇈➂၌ﾐ⇛➳၄ﾐ⇍➹ၷﾚ⇚➸၆ﾋ").intern(), 0).edit().putString(this.f5619a, this.f5620b.m().toString()).apply();
        }
    }

    /* compiled from: AdDownloadCompletedEventHandlerImpl.java */
    /* renamed from: com.ss.android.downloadlib.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0127b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f5622a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f5623b;

        RunnableC0127b(String str, long j2) {
            this.f5622a = str;
            this.f5623b = j2;
        }

        /* renamed from: ًٌَََُُِِِّّّّّّْْٖٖٜٜٜٕٜٙ٘ٔٚٝٛٛٛٞٚٗٝٙ٘ٙ  reason: not valid java name and contains not printable characters */
        private static int m4738(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 234503364;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍَُِِْْٖٖٕٟٕٟٟٟٖٚ٘ٛٚٔٔٛٓٞٗٗٔٝٝٓٓٞٔٙٚٓ  reason: not valid java name and contains not printable characters */
        private static String m4739(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28045));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 7049));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59833));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            String a2 = com.ss.android.downloadlib.f.a.a(this.f5622a);
            if (!TextUtils.isEmpty(a2)) {
                r.a().getSharedPreferences(m4739("淾\u1bf9\ue9e6ﾋ淹ᯭ\ue9d6ﾈ淣ᯥ\ue9d6ﾞ淩ᯬ\ue9cbﾠ淠ᯭ\ue98c").intern(), 0).edit().putString(String.valueOf(this.f5623b), a2).apply();
            }
        }
    }

    /* compiled from: AdDownloadCompletedEventHandlerImpl.java */
    /* loaded from: classes.dex */
    private class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final int f5625a;

        public c(int i2) {
            this.f5625a = i2;
        }

        /* renamed from: ًٌٌٍٍَُُُِِِّْْْٜٜٕٖٟٕٖٟٗٓٔٔ٘ٓٞٝٝ٘ٚ٘ٗٝٔٞ  reason: not valid java name and contains not printable characters */
        private static int m4740(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1576607051;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍَُُُُِِّْْْْْٖٕٖٟٙٙٗٝٛٔٛٗٞٔٔٗٚٗٝ٘ٓٚ  reason: not valid java name and contains not printable characters */
        private static String m4741(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 7113));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47841));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18119));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.ss.android.downloadlib.f.g.c(b.f5575c, m4741("ᮊ몉䚢ﾜᮢ몠䚣ﾺᮿ몄䚩ﾋᮛ몔䚩ﾑᮨ몃䚫ﾚᯩ몒䚳ﾞᮻ몕").intern(), null);
                SharedPreferences sharedPreferences = r.a().getSharedPreferences(m4741("ᮺ몑䚘ﾞᮭ몾䚣ﾐᮾ몏䚫ﾐᮨ명䚘ﾚᮿ몄䚩ﾋ").intern(), 0);
                Map<String, ?> all = sharedPreferences.getAll();
                if (all != null && !all.isEmpty()) {
                    com.ss.android.downloadlib.f.g.c(b.f5575c, m4741("ᮊ몉䚢ﾜᮢ몠䚣ﾺᮿ몄䚩ﾋᮛ몔䚩ﾑᮨ몃䚫ﾚᯩ몌䚦ﾏᯩ몏䚨ﾋᯩ몄䚪ﾏᮽ몘").intern(), null);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String str = (String) entry.getValue();
                        String str2 = b.f5575c;
                        com.ss.android.downloadlib.f.g.c(str2, m4741("ᮊ몉䚢ﾜᮢ몠䚣ﾺᮿ몄䚩ﾋᮛ몔䚩ﾑᮨ몃䚫ﾚᯩ몗䚦ﾓᮼ몄䛽").intern() + str, null);
                        if (TextUtils.isEmpty(str)) {
                            String str3 = b.f5575c;
                            com.ss.android.downloadlib.f.g.c(str3, m4741("ᮊ몉䚢ﾜᮢ몠䚣ﾺᮿ몄䚩ﾋᮛ몔䚩ﾑᮨ몃䚫ﾚᯩ몌䚦ﾏᯩ몓䚢ﾋᮼ몓䚩").intern() + str, null);
                            return;
                        }
                        com.ss.android.downloadlib.f.g.c(b.f5575c, m4741("ᮊ몉䚢ﾜᮢ몠䚣ﾺᮿ몄䚩ﾋᮛ몔䚩ﾑᮨ몃䚫ﾚᯩ몌䚦ﾏᯩ몏䚢ﾇᮽ").intern(), null);
                        d.k.a.b.b.c.a b2 = d.k.a.b.b.c.a.b(new JSONObject(str));
                        if (b2 == null) {
                            edit.remove(entry.getKey());
                            com.ss.android.downloadlib.f.g.c(b.f5575c, m4741("ᮊ몉䚢ﾜᮢ몠䚣ﾺᮿ몄䚩ﾋᮛ몔䚩ﾑᮨ몃䚫ﾚᯩ몌䚦ﾏᯩ몌䚨ﾛᮬ몍䛧ￂ\u1bf4뫁䚩ﾊᮥ몍").intern(), null);
                        } else {
                            com.ss.android.downloadlib.f.g.c(b.f5575c, m4741("ᮊ몉䚢ﾜᮢ몠䚣ﾺᮿ몄䚩ﾋᮛ몔䚩ﾑᮨ몃䚫ﾚᯩ몌䚦ﾏᯩ몕䚵ﾆᮚ몄䚩ﾛᮈ몏䚣ﾭᮬ몇䚵ﾚᮺ몉䚆ﾛᮌ몗䚢ﾑᮽ").intern(), null);
                            b.this.a(b2, edit, entry.getKey(), this.f5625a);
                        }
                    }
                    edit.apply();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                String str4 = b.f5575c;
                com.ss.android.downloadlib.f.g.c(str4, m4741("ᮊ몉䚢ﾜᮢ몠䚣ﾺᮿ몄䚩ﾋᮛ몔䚩ﾑᮨ몃䚫ﾚᯩ몄䚿ﾜᮬ몑䚳ﾖᮦ몏䛽").intern() + e2.getMessage(), null);
            }
            com.ss.android.downloadlib.f.g.c(b.f5575c, m4741("ᮊ몉䚢ﾜᮢ몠䚣ﾺᮿ몄䚩ﾋᮛ몔䚩ﾑᮨ몃䚫ﾚᯩ몄䚩ﾛ").intern(), null);
        }
    }

    /* compiled from: AdDownloadCompletedEventHandlerImpl.java */
    /* loaded from: classes.dex */
    private class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final String f5627a;

        /* renamed from: b  reason: collision with root package name */
        private final String f5628b;

        /* renamed from: c  reason: collision with root package name */
        private final SharedPreferences f5629c;

        public d(String str, String str2, SharedPreferences sharedPreferences) {
            this.f5627a = str;
            this.f5628b = str2;
            this.f5629c = sharedPreferences;
        }

        /* renamed from: ًًًًٌٌٌٍٍََِِّّْْْْْٖٖٖٛٗٝٔٚٔٛٞٝٓٗٓٓٗٝٙٓ  reason: not valid java name and contains not printable characters */
        private static int m4742(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1763994938);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍِِّّْْْْٜٖٜٟٕٕٟٙ٘ٓٗٓ٘ٝٚٔٞٗٚٛٛٝٙٓٓٚ  reason: not valid java name and contains not printable characters */
        private static String m4743(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64319));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53152));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 12504));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            d.k.a.b.b.c.a aVar;
            String string;
            String intern = m4743("ﬓ쾀サﾯﭞ쿃コﾞﭘ쿅ゖﾞﭒ쿅モ").intern();
            String intern2 = m4743("ﭬ쿅ザﾛﭾ쿎ゼﾳﭖ쿓ガﾚﭑ쿡ゼﾺשּ쿅ザﾋﭭ쿕ザﾑﭞ쿂ゴﾚײַ쿍シﾛﭚ쿌ヸﾘﭚ쿔よﾞﭜ쿋スﾘﭚ쿮スﾒﭚ쾚ヸ").intern();
            try {
                String str = b.f5575c;
                com.ss.android.downloadlib.f.g.c(str, m4743("ﭬ쿅ザﾛﭾ쿎ゼﾳﭖ쿓ガﾚﭑ쿡ゼﾺשּ쿅ザﾋﭭ쿕ザﾑﭞ쿂ゴﾚײַ쿓ガﾞכֿ쿔ヸﾞﭛ쿩ゼￅ").intern() + this.f5627a, null);
                b.this.f5577a = true;
                try {
                    string = this.f5629c.getString(this.f5627a, "");
                    String str2 = b.f5575c;
                    com.ss.android.downloadlib.f.g.c(str2, m4743("ﭬ쿅ザﾛﭾ쿎ゼﾳﭖ쿓ガﾚﭑ쿡ゼﾺשּ쿅ザﾋﭭ쿕ザﾑﭞ쿂ゴﾚײַ쿖スﾓתּ쿅モ").intern() + string + m4743("ﬓ쾀スﾛﭶ쿄モ").intern() + this.f5627a, null);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    String str3 = b.f5575c;
                    com.ss.android.downloadlib.f.g.c(str3, m4743("ﭬ쿅ザﾛﭾ쿎ゼﾳﭖ쿓ガﾚﭑ쿡ゼﾺשּ쿅ザﾋﭭ쿕ザﾑﭞ쿂ゴﾚײַ쿅゠ﾜﭚ쿐ガﾖﭐ쿎モ").intern() + e2.getMessage(), null);
                    aVar = null;
                }
                if (TextUtils.isEmpty(string)) {
                    com.ss.android.downloadlib.f.g.c(b.f5575c, m4743("ﭬ쿅ザﾛﭾ쿎ゼﾳﭖ쿓ガﾚﭑ쿡ゼﾺשּ쿅ザﾋﭭ쿕ザﾑﭞ쿂ゴﾚײַ쿖スﾓתּ쿅ヸﾖבֿ쾀ソﾒﭏ쿔ァ").intern(), null);
                    return;
                }
                aVar = d.k.a.b.b.c.a.b(new JSONObject(string));
                com.ss.android.downloadlib.f.g.c(b.f5575c, m4743("ﭬ쿅ザﾛﭾ쿎ゼﾳﭖ쿓ガﾚﭑ쿡ゼﾺשּ쿅ザﾋﭭ쿕ザﾑﭞ쿂ゴﾚײַ쿎ソﾇוֹ").intern(), null);
                if (aVar == null) {
                    com.ss.android.downloadlib.f.g.c(b.f5575c, m4743("ﭬ쿅ザﾛﭾ쿎ゼﾳﭖ쿓ガﾚﭑ쿡ゼﾺשּ쿅ザﾋﭭ쿕ザﾑﭞ쿂ゴﾚײַ쿍シﾛﭚ쿌ヸￂﬂ쾀ザﾊﭓ쿌").intern(), null);
                    return;
                }
                String str4 = b.f5575c;
                com.ss.android.downloadlib.f.g.c(str4, intern2 + aVar.d() + intern + this.f5628b, null);
                if (TextUtils.isEmpty(aVar.d()) && !TextUtils.isEmpty(this.f5628b)) {
                    aVar.a(this.f5628b);
                }
                if (aVar.c() == 1) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - aVar.e() < 259200000) {
                        b.this.b(aVar);
                        aVar.a(2);
                        aVar.c(currentTimeMillis);
                        this.f5629c.edit().putString(String.valueOf(this.f5627a), aVar.m().toString()).apply();
                        b.this.a(aVar, this.f5629c);
                    } else {
                        this.f5629c.edit().remove(String.valueOf(this.f5627a)).apply();
                    }
                }
                String str5 = b.f5575c;
                com.ss.android.downloadlib.f.g.c(str5, intern2 + aVar.d() + intern + this.f5628b, null);
                b.this.f5577a = false;
                com.ss.android.downloadlib.f.g.c(b.f5575c, m4743("ﭬ쿅ザﾛﭾ쿎ゼﾳﭖ쿓ガﾚﭑ쿡ゼﾺשּ쿅ザﾋﭭ쿕ザﾑﭞ쿂ゴﾚײַ쿅ザﾛײַ").intern(), null);
            } finally {
                b.this.f5577a = false;
            }
        }
    }

    /* compiled from: AdDeepLinkManager.java */
    /* loaded from: classes.dex */
    public class f {

        /* renamed from: c  reason: collision with root package name */
        private static f f5631c;

        /* renamed from: a  reason: collision with root package name */
        private Map<String, d.k.a.a.a.d.b> f5632a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private Map<String, com.ss.android.downloadlib.b$h.a> f5633b;

        private f() {
        }

        public static f a() {
            if (f5631c == null) {
                synchronized (f.class) {
                    if (f5631c == null) {
                        f5631c = new f();
                    }
                }
            }
            return f5631c;
        }

        private boolean b(String str) {
            return this.f5632a.containsKey(str);
        }

        private d.k.a.a.a.d.b c(String str) {
            d.k.a.a.a.d.b bVar = this.f5632a.get(str);
            if (bVar != null) {
                this.f5632a.remove(str);
            }
            return bVar;
        }

        /* renamed from: ًٌََُُِّّّْْْٖٕٕٟٕٟٗٔٞٛٝٔ٘٘ٗٙٗٝٗٔٚٞٓٔٝٓٛ  reason: not valid java name and contains not printable characters */
        private static String m4744(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 40115));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24195));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 39669));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍٍََُُِّْٟٕٖٜٖٔٝٓٞٙٔٔٔٛٚٗٝٚٛٗٛٙٚٝٛ٘  reason: not valid java name and contains not printable characters */
        private static int m4745(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-883970840);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        private void b(d.k.a.a.a.d.b bVar) {
            a(bVar, m4744("鳗廦骐ﾏ鳟廪骛ﾔ鳬廬骅ﾚ鳝廜骆ﾊ鳐廠骐ﾌ鳀").intern());
        }

        private void c(d.k.a.a.a.d.b bVar) {
            a(bVar, m4744("鳗廦骐ﾏ鳟廪骛ﾔ鳬廬骅ﾚ鳝廜骓ﾞ鳚廯").intern());
        }

        public void a(String str, d.k.a.a.a.d.b bVar) {
            if (bVar == null || TextUtils.isEmpty(bVar.b())) {
                this.f5632a.remove(str);
            } else {
                this.f5632a.put(str, bVar);
            }
        }

        public void a(Context context, String str) {
            d.k.a.a.a.d.b c2;
            if (b(str) && (c2 = c(str)) != null) {
                try {
                    a(c2);
                    h.b(context, c2.b(), str);
                } catch (g.c e2) {
                    int a2 = e2.a();
                    if (a2 == 1 || a2 == 2) {
                        b(c2);
                        r.c().a(context, new c.b().a(c2.d()).b(c2.e()).a(new d.k.a.a.a.d.b(c2.b(), c2.a(), c2.c())).a(c2.f()).a(), null, null, e2.c());
                        return;
                    }
                    c(c2);
                }
            }
        }

        private void a(d.k.a.a.a.d.b bVar) {
            a(bVar, m4744("鳗廦骐ﾏ鳟廪骛ﾔ鳬延骇ﾓ鳬廢骅ﾏ").intern());
        }

        public void a(String str, long j2) {
            try {
                if (this.f5632a != null && this.f5632a.size() > 0 && !b(str)) {
                    for (Map.Entry<String, d.k.a.a.a.d.b> entry : this.f5632a.entrySet()) {
                        String key = entry.getKey();
                        d.k.a.a.a.d.b value = entry.getValue();
                        if (value != null && j2 == value.d()) {
                            if (!TextUtils.equals(str, key)) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(str, key);
                                a(value, m4744("鳗廦骐ﾏ鳟廪骛ﾔ鳬廬骅ﾚ鳝廜骓ﾞ鳚廯骪ﾙ鳜廱骪ﾏ鳒廠骞ﾞ鳔廦骛ﾞ鳞廦骪ﾑ鳜廜骘ﾞ鳇廠骝").intern(), jSONObject);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        private void a(d.k.a.a.a.d.b bVar, String str) {
            if (bVar != null) {
                d.k.a.b.b.c.a a2 = com.ss.android.downloadlib.f.d.a(bVar.d());
                q.a(m4744("鳖廮骗ﾚ鳗廦骑ﾠ鳒廧").intern(), str, true, bVar.d(), bVar.f(), bVar.e(), a2 != null ? a2.h() : null, 2, false);
            }
        }

        private void a(d.k.a.a.a.d.b bVar, String str, JSONObject jSONObject) {
            if (bVar != null) {
                q.a(m4744("鳖廮骗ﾚ鳗廦骑ﾠ鳒廧").intern(), str, true, bVar.d(), bVar.f(), bVar.e(), jSONObject, 2, false);
            }
        }

        public void a(long j2, long j3, String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str3)) {
                if (this.f5633b == null) {
                    this.f5633b = new HashMap();
                }
                this.f5633b.put(str3, new com.ss.android.downloadlib.b$h.a(0L, j2, j3, str3, str2, str, ""));
            }
        }

        public void a(String str) {
            if (this.f5633b != null && !TextUtils.isEmpty(str) && this.f5633b.containsKey(str)) {
                com.ss.android.downloadlib.b$h.a remove = this.f5633b.remove(str);
                remove.a();
                com.ss.android.downloadlib.b$e.a.a().a(remove);
                a(remove);
                this.f5633b.remove(str);
            }
        }

        private void a(com.ss.android.downloadlib.b$h.a aVar) {
            long j2 = aVar.f5592b;
            if (j2 > 0) {
                d.k.a.b.b.c.a a2 = com.ss.android.downloadlib.f.d.a(j2);
                JSONObject h2 = a2 != null ? a2.h() : new JSONObject();
                try {
                    h2.putOpt(m4744("鳀廠骐ﾑ鳖").intern(), 4);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                q.a(r.m(), m4744("鳚廭骆ﾋ鳒廯骙ﾠ鳕廪骛ﾖ鳀廫").intern(), true, aVar.f5592b, aVar.f5596f, aVar.f5593c, h2, 2, false);
            }
        }
    }

    /* compiled from: AdDelayTaskSpHelper.java */
    /* loaded from: classes.dex */
    class i {
        i() {
        }

        /* renamed from: ًٌٌٍٍٍٍَََُِّْْٜٕٜٟٜٜٖٟٙٗٓٝٛٚٝٔٔٝٙٗ٘ٚٛٚٞ  reason: not valid java name and contains not printable characters */
        private static String m4754(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6555));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35554));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61662));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٌٍَُُِّّٜٖٖٕٜٜ٘ٛٞ٘ٛٛٞٝ٘ٝٙٞٝٔٔٗٗٛٓٝٚٛٝٗ  reason: not valid java name and contains not printable characters */
        private static int m4755(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1571099585;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        Map<String, g.a> a(String str, String str2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                String string = r.a().getSharedPreferences(str, 0).getString(str2, "");
                if (!TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        JSONObject optJSONObject = jSONObject.optJSONObject(next);
                        if (optJSONObject != null) {
                            linkedHashMap.put(next, g.a.a(optJSONObject));
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return linkedHashMap;
        }
    }

    /* compiled from: CommonDownloadHandler.java */
    /* loaded from: classes.dex */
    public class m implements o, i.a {
        private static final String q = "b$m";

        /* renamed from: b  reason: collision with root package name */
        private p f5670b;

        /* renamed from: c  reason: collision with root package name */
        private WeakReference<Context> f5671c;

        /* renamed from: e  reason: collision with root package name */
        private e f5673e;

        /* renamed from: f  reason: collision with root package name */
        private com.ss.android.socialbase.downloader.f.c f5674f;

        /* renamed from: g  reason: collision with root package name */
        private AsyncTaskC0130b f5675g;

        /* renamed from: i  reason: collision with root package name */
        private boolean f5677i;

        /* renamed from: j  reason: collision with root package name */
        private long f5678j;
        private boolean p;

        /* renamed from: a  reason: collision with root package name */
        private final com.ss.android.downloadlib.f.i f5669a = new com.ss.android.downloadlib.f.i(Looper.getMainLooper(), this);

        /* renamed from: d  reason: collision with root package name */
        private Map<Integer, d.k.a.a.a.c.e> f5672d = new ConcurrentHashMap();

        /* renamed from: h  reason: collision with root package name */
        private d0 f5676h = new p.e(this.f5669a);

        /* renamed from: k  reason: collision with root package name */
        private Map<Long, d.k.a.a.a.c.d> f5679k = new ConcurrentHashMap();
        private long l = -1;
        private d.k.a.a.a.c.d m = null;
        private d.k.a.a.a.c.c n = null;
        private d.k.a.a.a.c.b o = null;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: CommonDownloadHandler.java */
        /* renamed from: com.ss.android.downloadlib.b$m$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class AsyncTaskC0130b extends AsyncTask<String, Void, com.ss.android.socialbase.downloader.f.c> {
            private AsyncTaskC0130b() {
            }

            /* renamed from: ًًًًٌٍٍٍٍَِِّّْْٜٖٕٜٖٜٕٜٕٙٛٔٔٙٔٞٝٗٓ٘ٞٙٔٚ  reason: not valid java name and contains not printable characters */
            private static String m4770(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 42361));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 20293));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 46540));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍٍٍََُُُّّّْْْٖٖٕٖٜٟٓٞٝٔ٘ٔٓ٘ٛٛ٘ٔٔٝٓٙ  reason: not valid java name and contains not printable characters */
            private static int m4771(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1728426220);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public com.ss.android.socialbase.downloader.f.c doInBackground(String... strArr) {
                if (strArr == null) {
                    return null;
                }
                if (strArr.length >= 1 && TextUtils.isEmpty(strArr[0])) {
                    return null;
                }
                String str = strArr[0];
                if (m.this.m == null || TextUtils.isEmpty(m.this.m.j())) {
                    return com.ss.android.socialbase.appdownloader.d.m().a(r.a(), str);
                }
                return com.ss.android.socialbase.downloader.downloader.f.a(r.a()).a(str, m.this.m.j());
            }

            /* synthetic */ AsyncTaskC0130b(m mVar, a aVar) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void onPostExecute(com.ss.android.socialbase.downloader.f.c cVar) {
                super.onPostExecute(cVar);
                if (!isCancelled() && m.this.m != null) {
                    try {
                        boolean a2 = h.a(m.this.m.p(), m.this.m.l(), m.this.m.m()).a();
                        if (cVar == null || cVar.q0() == 0 || (!a2 && com.ss.android.socialbase.downloader.downloader.f.a(r.a()).a(cVar))) {
                            if (m.this.f5674f != null) {
                                com.ss.android.socialbase.downloader.downloader.f.a(r.a()).k(m.this.f5674f.q0());
                            }
                            if (a2) {
                                if (m.this.f5674f == null) {
                                    m.this.f5674f = new c.b(m.this.m.a()).a();
                                    m.this.f5674f.a(-3);
                                }
                                m.this.f5670b.a(r.a(), m.this.f5674f, m.this.o(), m.this.f5672d);
                            } else {
                                if (!m.this.f5672d.isEmpty()) {
                                    for (d.k.a.a.a.c.e eVar : m.this.f5672d.values()) {
                                        eVar.a();
                                    }
                                }
                                m.this.f5674f = null;
                            }
                        } else {
                            com.ss.android.socialbase.downloader.downloader.f.a(r.a()).k(cVar.q0());
                            if (m.this.f5674f == null || !(m.this.f5674f.A0() == -4 || m.this.f5674f.A0() == -1)) {
                                m.this.f5674f = cVar;
                                com.ss.android.socialbase.downloader.downloader.f.a(r.a()).a(m.this.f5674f.q0(), m.this.f5676h);
                            } else {
                                m.this.f5674f = null;
                            }
                            m.this.f5670b.a(r.a(), cVar, m.this.o(), m.this.f5672d);
                        }
                        m.this.f5670b.a(m.this.o());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void h() {
            m();
        }

        private p i() {
            if (this.f5670b == null) {
                this.f5670b = new p();
            }
            return this.f5670b;
        }

        private Context j() {
            WeakReference<Context> weakReference = this.f5671c;
            if (weakReference == null || weakReference.get() == null) {
                return r.a();
            }
            return this.f5671c.get();
        }

        @g0
        private d.k.a.a.a.c.c k() {
            d.k.a.a.a.c.c cVar = this.n;
            return cVar == null ? new d.k.a.a.a.c.f() : cVar;
        }

        @g0
        private d.k.a.a.a.c.b l() {
            d.k.a.a.a.c.b bVar = this.o;
            return bVar == null ? new d.k.a.b.b.a.a() : bVar;
        }

        private void m() {
            for (d.k.a.a.a.c.e eVar : this.f5672d.values()) {
                eVar.a(this.m, l());
            }
            com.ss.android.downloadlib.i.a().a(this.m, l(), k());
            int a2 = this.f5670b.a(r.a(), this.f5676h);
            String str = q;
            com.ss.android.downloadlib.f.g.a(str, m4766("솾鶴䱁ﾖ솲兀䱉ﾈ솲﨤䱉ﾞ솸﨟䱏ﾋ솴暴䱃ﾈ솘﨧䱑ﾑ솰﨧䱇ﾛ솹墨䰆ﾖ솸全").intern() + a2, null);
            if (a2 != 0) {
                if (this.f5674f == null) {
                    if (q.b(this.m)) {
                        this.f5670b.a((String) null, k().z());
                    } else {
                        this.f5670b.c(k().z());
                    }
                }
                this.f5670b.c(this.f5674f);
                if (k().y()) {
                    b.a().a(new d.k.a.b.b.c.a(this.m, k().z(), a2));
                }
            } else {
                com.ss.android.socialbase.downloader.f.c a3 = new c.b(this.m.a()).a();
                a3.a(-1);
                a(a3);
                this.f5670b.i();
            }
            if (this.f5670b.b(c())) {
                r.c().a(j(), this.m, l(), k());
                String str2 = q;
                com.ss.android.downloadlib.f.g.a(str2, m4766("솾鶴䱁ﾖ솲兀䱉ﾈ솲﨤䱉ﾞ솸﨟䱏ﾋ솴暴䱃ﾈ솘﨧䱑ﾑ솰﨧䱇ﾛ솹墨䰆ﾐ솲度䱒ﾚ솱廓䱊ﾖ솿﨣䰆ﾖ솸全").intern() + a2, null);
            }
        }

        private void n() {
            AsyncTaskC0130b bVar = this.f5675g;
            if (!(bVar == null || bVar.getStatus() == AsyncTask.Status.FINISHED)) {
                this.f5675g.cancel(true);
            }
            this.f5675g = new AsyncTaskC0130b(this, null);
            com.ss.android.downloadlib.f.b.a(this.f5675g, this.m.a(), this.m.p());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public e o() {
            if (this.f5673e == null) {
                this.f5673e = new e();
            }
            return this.f5673e;
        }

        private void p() {
            this.f5673e = null;
            this.f5674f = null;
            this.f5679k.clear();
        }

        /* renamed from: ٌٌٌٌٍٍٍَََُُِِِّْْٜٜٕٕٕٟٜٖٖٙ٘ٗٓٚٚٓٗٗٓٚٔٛ  reason: not valid java name and contains not printable characters */
        private static String m4766(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 49628));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 64072));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 19494));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٍََُِِِّّّّْْٖٕٜٕٜٚٞٚ٘ٚٚٚٚٞٓٚٚٔٗٝٞٞٗٙٞٓ  reason: not valid java name and contains not printable characters */
        private static int m4767(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-867127505);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CommonDownloadHandler.java */
        /* loaded from: classes.dex */
        public class a implements d.k.a.a.a.a.l {
            a() {
            }

            /* renamed from: ًًًٌٍٍََُُُّْٟٜٕٖٕٜ٘ٙٝٔٗ٘ٔٝٗ٘ٚٔٚٙٚٝٔٔٝٞ٘  reason: not valid java name and contains not printable characters */
            private static String m4768(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 59982));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 45862));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 41667));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٍٍِِّّّْْْْْٖٕٕٜٟٕٖٕ٘ٙٞٓٔٓٔٛ٘ٞٓٞ٘٘ٗٓٓ  reason: not valid java name and contains not printable characters */
            private static int m4769(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1755535185);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.k.a.a.a.a.l
            public void a() {
                com.ss.android.downloadlib.f.g.a(m.q, m4768("\uea3e덃ꊱﾙ\uea21더ꊮﾽ\uea3b덒ꊷﾐ\uea20덥ꊯﾖ\uea2d덍ꊔﾖ\uea3a덎ꊍﾚ\uea39덢ꊬﾈ\uea20덊ꊬﾞ\uea2a덃ꊱ\uffdf\uea3d덒ꊢﾍ\uea3a댆ꊧﾐ\uea39덈ꊯﾐ\uea2f덂").intern(), null);
                m.this.h();
            }

            @Override // d.k.a.a.a.a.l
            public void a(String str) {
                com.ss.android.downloadlib.f.g.a(m.q, m4768("\uea3e덃ꊱﾙ\uea21더ꊮﾽ\uea3b덒ꊷﾐ\uea20덥ꊯﾖ\uea2d덍ꊔﾖ\uea3a덎ꊍﾚ\uea39덢ꊬﾈ\uea20덊ꊬﾞ\uea2a덃ꊱ\uffdf\uea21덈ꊇﾚ\uea20덏ꊦﾛ").intern(), null);
            }
        }

        private void e(boolean z) {
            com.ss.android.downloadlib.f.g.a(q, m4766("솬鶴䱔ﾙ솳墨䱋ﾶ솨鶴䱋ﾼ솰﨡䱅ﾔ솋﨡䱒ﾗ솒鶴䱑ﾻ솳憎䱈ﾓ솳﨩䱂ﾚ솮").intern(), null);
            if (this.f5670b.b(this.f5674f)) {
                com.ss.android.downloadlib.f.g.a(q, m4766("솬鶴䱔ﾙ솳墨䱋ﾶ솨鶴䱋ﾼ솰﨡䱅ﾔ솋﨡䱒ﾗ솒鶴䱑ﾻ솳憎䱈ﾓ솳﨩䱂ﾚ솮難䱤ﾊ솨屮䱉ﾑ솟﨤䱏ﾜ솷").intern(), null);
                f(z);
                return;
            }
            com.ss.android.downloadlib.f.g.a(q, m4766("솬鶴䱔ﾙ솳墨䱋ﾶ솨鶴䱋ﾼ솰﨡䱅ﾔ솋﨡䱒ﾗ솒鶴䱑ﾻ솳憎䱈ﾓ솳﨩䱂ﾚ솮難䱉ﾑ솕屮䱃ﾒ솟﨤䱏ﾜ솷").intern(), null);
            r.c().a(j(), this.m, l(), k());
        }

        private boolean g() {
            return r.h() != null && r.h().optInt(m4766("솭悔䱏ﾜ솷益䱇ﾏ솬益䱃ﾑ솽飯䱊ﾚ솃層䱑ﾖ솨飼䱎").intern(), 0) == 0 && l.a(this.m) && l.a(this.f5674f);
        }

        public boolean c() {
            return this.f5674f != null;
        }

        @Override // com.ss.android.downloadlib.b.o
        public long d() {
            return this.f5678j;
        }

        private void c(boolean z) {
            if (z) {
                this.f5670b.a(1L);
            }
            e(z);
        }

        private void d(boolean z) {
            f(z);
            this.f5670b.b();
        }

        private void f(boolean z) {
            com.ss.android.downloadlib.f.g.a(q, m4766("솬鶴䱔ﾙ솳墨䱋ﾽ솩屮䱒ﾐ솲廓䱊ﾖ솿﨣䱱ﾖ솨蘒䱨ﾚ솫兀䱉ﾈ솲﨤䱉ﾞ솸鶴䱔").intern(), null);
            com.ss.android.socialbase.downloader.f.c cVar = this.f5674f;
            if (cVar == null || (cVar.A0() != -3 && !com.ss.android.socialbase.downloader.downloader.f.a(r.a()).d(this.f5674f.q0()))) {
                if (z) {
                    this.f5670b.a(2L);
                }
                com.ss.android.downloadlib.f.g.a(q, m4766("솬鶴䱔ﾙ솳墨䱋ﾽ솩屮䱒ﾐ솲廓䱊ﾖ솿﨣䱱ﾖ솨蘒䱨ﾚ솫兀䱉ﾈ솲﨤䱉ﾞ솸鶴䱔\uffdf솲﨧䱒\uffdf솯屮䱇ﾍ솨").intern(), null);
                this.f5670b.a(new a());
                return;
            }
            String str = q;
            com.ss.android.downloadlib.f.g.a(str, m4766("솬鶴䱔ﾙ솳墨䱋ﾽ솩屮䱒ﾐ솲廓䱊ﾖ솿﨣䱱ﾖ솨蘒䱨ﾚ솫兀䱉ﾈ솲﨤䱉ﾞ솸鶴䱔\uffdf솿﨧䱈ﾋ솵都䱓ﾚ쇼館䱉ﾈ솲﨤䱉ﾞ솸賓䰆ﾌ솨﨩䱒ﾊ솯全").intern() + this.f5674f.A0(), null);
            this.f5670b.c(this.f5674f);
            com.ss.android.socialbase.appdownloader.d.m().a(r.a(), this.f5674f.q0(), this.f5674f.A0());
            if (!(this.f5674f.q0() == 0 || this.f5676h == null)) {
                com.ss.android.socialbase.downloader.downloader.f.a(j()).a(this.f5674f.q0(), this.f5676h);
            }
            if (this.f5674f.A0() == -3) {
                this.f5670b.c();
            }
        }

        /* renamed from: b */
        public m a(int i2, d.k.a.a.a.c.e eVar) {
            if (eVar != null) {
                this.f5672d.put(Integer.valueOf(i2), eVar);
            }
            return this;
        }

        /* renamed from: b */
        public m a(d.k.a.a.a.c.d dVar) {
            if (dVar != null) {
                this.f5679k.put(Long.valueOf(dVar.b()), dVar);
                this.m = dVar;
                if (q.a(dVar)) {
                    ((d.k.a.b.b.a.c) dVar).a(3L);
                }
                i().a(this.m);
            }
            return this;
        }

        /* renamed from: a */
        public m b(Context context) {
            if (context != null) {
                this.f5671c = new WeakReference<>(context);
            }
            return this;
        }

        @Override // com.ss.android.downloadlib.b.o
        public void a() {
            this.f5677i = true;
            n();
        }

        public void e() {
            Map<Integer, d.k.a.a.a.c.e> map = this.f5672d;
            if (!(map == null || map.size() == 0)) {
                for (d.k.a.a.a.c.e eVar : this.f5672d.values()) {
                    eVar.a();
                }
                com.ss.android.socialbase.downloader.f.c cVar = this.f5674f;
                if (cVar != null) {
                    cVar.a(-4);
                }
            }
        }

        /* renamed from: b */
        public m a(d.k.a.a.a.c.b bVar) {
            this.o = bVar;
            i().a(l());
            return this;
        }

        @Override // com.ss.android.downloadlib.b.o
        public boolean a(int i2) {
            if (i2 == 0) {
                this.f5672d.clear();
            } else {
                this.f5672d.remove(Integer.valueOf(i2));
            }
            boolean z = false;
            if (this.f5672d.isEmpty()) {
                this.f5677i = false;
                this.f5678j = System.currentTimeMillis();
                if (this.f5674f != null) {
                    com.ss.android.socialbase.downloader.downloader.f.a(r.a()).k(this.f5674f.q0());
                }
                AsyncTaskC0130b bVar = this.f5675g;
                z = true;
                if (!(bVar == null || bVar.getStatus() == AsyncTask.Status.FINISHED)) {
                    this.f5675g.cancel(true);
                }
                this.f5670b.a(this.f5674f);
                String str = q;
                StringBuilder sb = new StringBuilder();
                sb.append(m4766("솳都䱳ﾑ솾﨡䱈ﾛ쇼墨䱃ﾒ솳慨䱃ﾼ솽﨤䱊ﾝ솽飼䱍ﾌ솝都䱂ﾲ솹層䱕ﾞ솻鶴䱕ￓ쇼館䱉ﾈ솲﨤䱉ﾞ솸精䱔ﾓ쇦").intern());
                com.ss.android.socialbase.downloader.f.c cVar = this.f5674f;
                sb.append(cVar == null ? "" : cVar.t0());
                com.ss.android.downloadlib.f.g.a(str, sb.toString(), null);
                this.f5669a.removeCallbacksAndMessages(null);
                p();
            }
            return z;
        }

        /* renamed from: b */
        public m a(d.k.a.a.a.c.c cVar) {
            this.n = cVar;
            this.p = k().v() == 0;
            i().a(k());
            return this;
        }

        @Override // com.ss.android.downloadlib.b.o
        public boolean b() {
            return this.f5677i;
        }

        private boolean b(int i2) {
            Long l = 0L;
            if (!g()) {
                return false;
            }
            int i3 = -1;
            String a2 = this.m.u().a();
            if (i2 == 1) {
                l = 1L;
                this.f5670b.a(l.longValue());
                i3 = 5;
            } else if (i2 == 2) {
                l = 2L;
                i3 = 4;
                this.f5670b.a(l.longValue());
            }
            boolean g2 = h.g(r.a(), a2);
            if (g2) {
                Message obtain = Message.obtain();
                obtain.what = i3;
                obtain.obj = Long.valueOf(this.m.b());
                this.f5669a.sendMessageDelayed(obtain, l.b().a());
                l.b().a(i3, this.m, this.n);
            } else {
                l b2 = l.b();
                d.k.a.a.a.c.d dVar = this.m;
                d.k.a.a.a.c.c cVar = this.n;
                b2.a(false, dVar, cVar == null ? "" : cVar.A(), l.longValue());
            }
            return g2;
        }

        @Override // com.ss.android.downloadlib.b.o
        public void a(boolean z) {
            if (this.f5674f == null) {
                return;
            }
            if (z) {
                d.g b2 = com.ss.android.socialbase.appdownloader.d.m().b();
                if (b2 != null) {
                    b2.a(this.f5674f);
                }
                com.ss.android.socialbase.downloader.notification.b.a().e(this.f5674f.q0());
                com.ss.android.socialbase.downloader.downloader.f.a(com.ss.android.socialbase.downloader.downloader.b.y()).b(this.f5674f.q0());
                com.ss.android.socialbase.downloader.downloader.f.a(r.a()).i(this.f5674f.q0());
                return;
            }
            Intent intent = new Intent(r.a(), DownloadHandlerService.class);
            intent.setAction(m4766("솽都䱂ﾍ솳﨡䱂\uffd1솯層䰈ﾖ솲屮䱃ﾑ솨辶䱇ﾜ솨﨡䱉ﾑ쇲兀䱩ﾨ솒宅䱩ﾾ솘益䱢ﾺ손嗀䱲ﾺ").intern());
            intent.putExtra(m4766("솹侮䱒ﾍ솽益䱅ﾓ솵飼䱍ﾠ솸﨧䱑ﾑ솰﨧䱇ﾛ솃﨡䱂ﾌ").intern(), this.f5674f.q0());
            r.a().startService(intent);
        }

        private void b(boolean z) {
            if (this.f5670b.a(this.p) != 1) {
                d(z);
                return;
            }
            if (z) {
                this.f5670b.a(1L);
            }
            r.c().a(j(), this.m, l(), k());
        }

        @Override // com.ss.android.downloadlib.b.o
        public void a(long j2, int i2) {
            String str = q;
            StringBuilder sb = new StringBuilder();
            String intern = m4766("솴﨩䱈ﾛ솰鶴䱢ﾐ솫都䱊ﾐ솽館䰆ﾖ솸全").intern();
            sb.append(intern);
            sb.append(j2);
            sb.append(m4766("쇰﨩䱅ﾋ솵﨧䱈ﾫ솥器䱃ￅ").intern());
            sb.append(i2);
            com.ss.android.downloadlib.f.g.a(str, sb.toString(), null);
            if (!this.f5670b.a(j(), i2, this.p)) {
                d.k.a.a.a.c.d dVar = this.f5679k.get(Long.valueOf(j2));
                if (dVar != null) {
                    this.m = dVar;
                    this.l = j2;
                    i().a(this.m);
                }
                boolean b2 = b(i2);
                String str2 = q;
                com.ss.android.downloadlib.f.g.a(str2, m4766("솴﨩䱈ﾛ솰鶴䱢ﾐ솫都䱊ﾐ솽館䰆ﾒ솕層䱨ﾐ솮逸䱇ﾓ솏飼䱃ﾑ솹全").intern() + this.p + m4766("쇰逸䱥ﾊ솮墨䱃ﾑ솨度䱂ￅ").intern() + this.l + m4766("쇰﨡䱈ﾋ솹墨䱅ﾚ솬屮䱷ﾊ솵飼䱍ﾾ솬器䰜").intern() + b2, null);
                if (i2 != 1) {
                    if (i2 == 2 && !b2) {
                        String str3 = q;
                        com.ss.android.downloadlib.f.g.a(str3, intern + j2 + m4766("쇰屮䱔ﾆ소鶴䱔ﾙ솳墨䱋ﾽ솩屮䱒ﾐ솲廓䱊ﾖ솿﨣䰜").intern(), null);
                        b(true);
                    }
                } else if (!b2) {
                    String str4 = q;
                    com.ss.android.downloadlib.f.g.a(str4, intern + j2 + m4766("쇰屮䱔ﾆ소鶴䱔ﾙ솳墨䱋ﾶ솨鶴䱋ﾼ솰﨡䱅ﾔ쇦").intern(), null);
                    c(true);
                }
            }
        }

        @Override // com.ss.android.downloadlib.f.i.a
        public void a(Message message) {
            if (message != null && this.f5677i && !this.f5672d.isEmpty()) {
                int i2 = message.what;
                if (i2 != 3) {
                    String str = "";
                    if (i2 == 4) {
                        com.ss.android.downloadlib.f.g.a(q, m4766("솴﨩䱈ﾛ솰鶴䱫ﾌ솻難䱷ﾪ솕廓䱭ﾠ솝礼䱶ﾠ솞精䱲ﾫ솓暴䱹ﾼ손度䱥ﾴ쇼層䱒ﾞ솮屮").intern(), null);
                        if (r.j() == null || !r.j().a()) {
                            com.ss.android.downloadlib.f.g.a(q, m4766("솴﨩䱈ﾛ솰鶴䱫ﾌ솻難䱷ﾪ솕廓䱭ﾠ솝礼䱶ﾠ솞精䱲ﾫ솓暴䱹ﾼ손度䱥ﾴ쇼都䱃ﾇ솨").intern(), null);
                            d.k.a.a.a.c.c cVar = this.n;
                            if (cVar != null) {
                                str = cVar.A();
                            }
                            l.b().a(false, this.m, str, 2L);
                            b(false);
                        }
                    } else if (i2 == 5) {
                        String str2 = q;
                        String intern = m4766("솴﨩䱈ﾛ솰鶴䱫ﾌ솻難䱷ﾪ솕廓䱭ﾠ솝礼䱶ﾠ솕靖䱣ﾲ솃廓䱪ﾶ솟糖䰆ﾑ솹侮䱒").intern();
                        com.ss.android.downloadlib.f.g.a(str2, intern, null);
                        if (r.j() == null || !r.j().a()) {
                            com.ss.android.downloadlib.f.g.a(q, intern, null);
                            d.k.a.a.a.c.c cVar2 = this.n;
                            if (cVar2 != null) {
                                str = cVar2.A();
                            }
                            l.b().a(false, this.m, str, 1L);
                            c(false);
                        }
                    }
                } else {
                    this.f5674f = (com.ss.android.socialbase.downloader.f.c) message.obj;
                    this.f5670b.a(r.a(), message, o(), this.f5672d);
                }
            }
        }

        private void a(com.ss.android.socialbase.downloader.f.c cVar) {
            Message obtain = Message.obtain();
            obtain.what = 3;
            obtain.obj = cVar;
            this.f5669a.sendMessage(obtain);
        }
    }

    /* compiled from: DownloadConstants.java */
    /* loaded from: classes.dex */
    public class n {

        /* renamed from: a  reason: collision with root package name */
        public static String f5682a = "quick_app_check_internal";

        /* renamed from: ًًًٌٍََُُُِِّْْٖٜٟٖٕٟٕٖٝٞٓٙٓٞٚٙٛٔٛٚٙٝٗٝٗ  reason: not valid java name and contains not printable characters */
        private static String m4772(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44690));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 7746));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 11162));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍٍٍٍُِّّّّْْٟٟٕٕٕٕٜٖٗٛٛٓٓٙٓٝٞٝٔٚٙٝ  reason: not valid java name and contains not printable characters */
        private static int m4773(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1439146111);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* compiled from: DownloadHandler.java */
    /* loaded from: classes.dex */
    public interface o {
        /* renamed from: ًًٌٌٌٍٍٍٍٍٍَُُِِِّّْٜٟٕٗٝٔٚٝٔٝ٘ٞ٘ٓٝٓٗٙٓٗ  reason: not valid java name and contains not printable characters */
        private static int m4774(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1452379901);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٌٌٍٍَُُّّّْْْٟٜٖٟٕٙٓٛ٘ٗٚٚٔٝٓٔ٘ٝٞٙٞٚ  reason: not valid java name and contains not printable characters */
        private static String m4775(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 30083));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 1868));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29399));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        o a(int i2, d.k.a.a.a.c.e eVar);

        o a(d.k.a.a.a.c.b bVar);

        o a(d.k.a.a.a.c.c cVar);

        o a(d.k.a.a.a.c.d dVar);

        void a();

        void a(long j2, int i2);

        void a(boolean z);

        boolean a(int i2);

        o b(Context context);

        boolean b();

        long d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadHelper.java */
    /* loaded from: classes.dex */
    public class p implements i.a {

        /* renamed from: a  reason: collision with root package name */
        private d.k.a.a.a.c.d f5683a;

        /* renamed from: b  reason: collision with root package name */
        private d.k.a.a.a.c.c f5684b;

        /* renamed from: c  reason: collision with root package name */
        private d.k.a.a.a.c.b f5685c;

        /* renamed from: d  reason: collision with root package name */
        private d.k.a.a.a.d.b f5686d;

        /* renamed from: e  reason: collision with root package name */
        private int f5687e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f5688f = false;

        /* renamed from: g  reason: collision with root package name */
        private final com.ss.android.downloadlib.f.i f5689g = new com.ss.android.downloadlib.f.i(Looper.getMainLooper(), this);

        /* renamed from: h  reason: collision with root package name */
        private f f5690h;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DownloadHelper.java */
        /* loaded from: classes.dex */
        public class a implements d.k.a.a.a.a.l {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d.k.a.a.a.a.l f5691a;

            a(d.k.a.a.a.a.l lVar) {
                this.f5691a = lVar;
            }

            /* renamed from: ٌٌٌٍََُُُِِِّّْْْْٖٜٖٙٞٚٓٓٗٓٝ٘ٓٔٛٝٚٛٗٛٝٗ  reason: not valid java name and contains not printable characters */
            private static String m4778(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 14490));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 47334));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 34201));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًًًًٌٍٍُِِِِِّّْٕٟٖٟٕٞ٘ٛٔٗٝٓٞٗ٘ٗٞٓٓٞٚٞ  reason: not valid java name and contains not printable characters */
            private static int m4779(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1913841919);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.k.a.a.a.a.l
            public void a() {
                this.f5691a.a();
            }

            @Override // d.k.a.a.a.a.l
            public void a(String str) {
                r.d().a(r.a(), m4778("堲\ue514ﰘ钝知췎\udec1꽗忙⺶窕琈嬒\udfa5톗깲皑㞛").intern(), null, 1);
                p.this.k();
                this.f5691a.a(str);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DownloadHelper.java */
        /* loaded from: classes.dex */
        public class d implements com.ss.android.socialbase.downloader.downloader.i {
            d() {
            }

            /* renamed from: ًًٌٌٍٍُِّّّّْْْْٖٟٜٜٟٖٟٜٔٞٔٓٞٛٗٓٙٔ٘ٗٛٞٝ٘  reason: not valid java name and contains not printable characters */
            private static String m4784(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 45321));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 23097));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 24079));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٍٍٍٍٍَََِِّْٖٖٟٖٕٖٖٜٟٟٚٞ٘٘ٔ٘ٓٛٗٓٛٓٔٞ  reason: not valid java name and contains not printable characters */
            private static int m4785(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 150475388;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.ss.android.socialbase.downloader.downloader.i
            public int a(long j2) {
                return 1;
            }
        }

        /* compiled from: DownloadHelper.java */
        /* loaded from: classes.dex */
        static class e extends d.k.a.d.a.d.i {

            /* renamed from: b  reason: collision with root package name */
            private com.ss.android.downloadlib.f.i f5698b;

            e(com.ss.android.downloadlib.f.i iVar) {
                this.f5698b = iVar;
            }

            private void j(com.ss.android.socialbase.downloader.f.c cVar) {
                Message obtain = Message.obtain();
                obtain.what = 3;
                obtain.obj = cVar;
                this.f5698b.sendMessage(obtain);
            }

            /* renamed from: ًًًًٌٌٍٍٍََُُِّْْٕٕٕٟٕ٘ٙٞٝٛٞٗٙٙٚٔٓٓٙ٘ٗٗٔ  reason: not valid java name and contains not printable characters */
            private static String m4786(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 18573));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 42324));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 32036));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٍَُُُُِِِّّّّٕٟٕٖٕٜٕٕٟٖٟ٘ٔٚٛٙٙٔٝٔٙٛٔٔٓ  reason: not valid java name and contains not printable characters */
            private static int m4787(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1913842661);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
            public void a(com.ss.android.socialbase.downloader.f.c cVar) {
                j(cVar);
            }

            @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
            public void b(com.ss.android.socialbase.downloader.f.c cVar) {
                j(cVar);
            }

            @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
            public void c(com.ss.android.socialbase.downloader.f.c cVar) {
                j(cVar);
            }

            @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
            public void e(com.ss.android.socialbase.downloader.f.c cVar) {
                j(cVar);
            }

            @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
            public void g(com.ss.android.socialbase.downloader.f.c cVar) {
                j(cVar);
            }

            @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
            public void h(com.ss.android.socialbase.downloader.f.c cVar) {
                j(cVar);
            }

            @Override // d.k.a.d.a.d.i, d.k.a.d.a.d.d0
            public void a(com.ss.android.socialbase.downloader.f.c cVar, com.ss.android.socialbase.downloader.d.a aVar) {
                j(cVar);
            }
        }

        /* compiled from: DownloadHelper.java */
        /* loaded from: classes.dex */
        public interface f {
            /* renamed from: ًًًٌٌٍٍََََُُُِّّّّْْٕٖٟٖٕٜٜٙٞٓٗٙ٘ٞٙٔٝٚٗ  reason: not valid java name and contains not printable characters */
            private static int m4788(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-257405835);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌٌٌٍٍََّّّْْْْْٟٟٜٕٜٖٜٖٗ٘ٙٗٓ٘ٙٞٞٓٗٚٗ  reason: not valid java name and contains not printable characters */
            private static String m4789(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 25860));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 48262));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 41443));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            void a(com.ss.android.socialbase.downloader.f.c cVar);
        }

        p() {
        }

        private boolean n() {
            return o() && p();
        }

        private boolean o() {
            d.k.a.a.a.c.d dVar = this.f5683a;
            return dVar != null && !TextUtils.isEmpty(dVar.d()) && !TextUtils.isEmpty(this.f5683a.a());
        }

        private boolean p() {
            d.k.a.a.a.c.b bVar = this.f5685c;
            return bVar != null && bVar.d();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void q() {
            if (TextUtils.equals(this.f5683a.a(), g.b().a().f5651a)) {
                a(g.b().a().f5652b);
                a(g.b().a().f5653c);
            }
            g.b().a().a();
        }

        /* renamed from: ًٌٍٍَََُُِِِّّْٜٕٖٜٟٖٕٜٜٔٝٔٗٔٚٝٗٔٞٓٞٞٝٔٞ  reason: not valid java name and contains not printable characters */
        private static String m4776(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14987));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 6781));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64059));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌُُُِّْٟٖٖٜٖٟٜٖٖٖٗٙٓٞٛٞٔٙٔٗٗ٘ٛٗٓٛٞٞٚٔ  reason: not valid java name and contains not printable characters */
        private static int m4777(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 932036576;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void d() {
            d.k.a.a.a.c.c cVar = this.f5684b;
            if (cVar != null && cVar.x()) {
                String f2 = this.f5684b.f();
                String n = this.f5684b.n();
                if (TextUtils.isEmpty(f2)) {
                    f2 = this.f5684b.a();
                }
                if (TextUtils.isEmpty(n)) {
                    n = m4776("㫨ᨑ禍ﾜ㫠ᨢ碑ﾞ㫾ᨎ艹").intern();
                }
                q.a(f2, n, this.f5684b.u(), this.f5684b.z(), this.f5683a);
            }
        }

        void e() {
            d.k.a.a.a.c.c cVar = this.f5684b;
            if (cVar != null && cVar.x()) {
                String g2 = this.f5684b.g();
                String o = this.f5684b.o();
                if (TextUtils.isEmpty(g2)) {
                    g2 = this.f5684b.a();
                }
                if (TextUtils.isEmpty(o)) {
                    o = m4776("㫨ᨑ禍ﾜ㫠ᨢ縉ﾐ㫥ᨉ禍ﾑ㫾ᨘ").intern();
                }
                q.a(g2, o, this.f5684b.u(), this.f5684b.z(), this.f5683a);
            }
        }

        void f() {
            d.k.a.a.a.c.c cVar = this.f5684b;
            if (cVar != null && cVar.x()) {
                String h2 = this.f5684b.h();
                String p = this.f5684b.p();
                if (TextUtils.isEmpty(h2)) {
                    h2 = this.f5684b.a();
                }
                if (TextUtils.isEmpty(p)) {
                    p = m4776("㫨ᨑ禍ﾜ㫠ᨢ禍ﾑ㫸ᨉ署ﾓ㫧").intern();
                }
                q.a(h2, p, this.f5684b.u(), this.f5684b.z(), this.f5683a);
            }
        }

        void g() {
            if (this.f5689g != null) {
                Message obtain = Message.obtain();
                obtain.what = 1;
                this.f5689g.sendMessageDelayed(obtain, 1200L);
            }
        }

        void h() {
            d.k.a.a.a.c.c cVar = this.f5684b;
            if (cVar != null && cVar.x()) {
                String i2 = this.f5684b.i();
                String q = this.f5684b.q();
                if (TextUtils.isEmpty(i2)) {
                    i2 = this.f5684b.a();
                }
                if (TextUtils.isEmpty(q)) {
                    q = m4776("㫨ᨑ禍ﾜ㫠ᨢ穀ﾏ㫮ᨓ").intern();
                }
                q.a(i2, q, this.f5684b.u(), this.f5684b.z(), this.f5683a);
            }
        }

        void i() {
            d.k.a.a.a.c.c cVar = this.f5684b;
            if (cVar != null && cVar.x()) {
                String c2 = this.f5684b.c();
                String t = this.f5684b.t();
                if (TextUtils.isEmpty(c2)) {
                    c2 = m4776("㫮ᨐ繁ﾚ㫯ᨘ著ﾠ㫪ᨙ").intern();
                }
                if (TextUtils.isEmpty(t)) {
                    t = m4776("㫯ᨒ社ﾑ㫧ᨒ署ﾛ㫔ᨛ署ﾖ㫧ᨘ著").intern();
                }
                q.a(c2, t, this.f5684b.u(), this.f5684b.z(), this.f5683a);
            }
        }

        void j() {
            d.k.a.a.a.c.c cVar = this.f5684b;
            if (cVar != null && cVar.x()) {
                String j2 = this.f5684b.j();
                String r = this.f5684b.r();
                if (TextUtils.isEmpty(j2)) {
                    j2 = this.f5684b.a();
                }
                if (TextUtils.isEmpty(r)) {
                    r = m4776("㫤ᨍ艹ﾑ").intern();
                }
                q.a(j2, r, this.f5684b.u(), this.f5684b.z(), this.f5683a);
            }
        }

        void k() {
            d.k.a.a.a.c.c cVar = this.f5684b;
            if (cVar != null && cVar.x()) {
                String k2 = this.f5684b.k();
                String s = this.f5684b.s();
                if (TextUtils.isEmpty(k2)) {
                    k2 = this.f5684b.a();
                }
                if (TextUtils.isEmpty(s)) {
                    s = m4776("㫸ᨉ穀ﾍ㫪ᨚ艹ﾠ㫯ᨘ突ﾆ").intern();
                }
                q.a(k2, s, this.f5684b.u(), this.f5684b.z(), this.f5683a);
            }
        }

        void l() {
            d.k.a.a.a.c.c cVar = this.f5684b;
            if (cVar != null && cVar.x()) {
                q.a(this.f5683a, this.f5684b);
            }
        }

        public void m() {
            try {
                if (!(this.f5683a == null || this.f5684b == null)) {
                    q.a(this.f5684b.a(), m4776("㫯ᨘ艹ﾏ㫧ᨔ突ﾔ㫔ᨈ爫ﾓ㫔ᨉ爫ﾊ㫮").intern(), this.f5683a.n(), this.f5683a.b(), this.f5683a.o(), this.f5683a.c(), 1, this.f5684b.z());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        void a(@g0 d.k.a.a.a.c.d dVar) {
            this.f5683a = dVar;
            this.f5686d = dVar.q();
        }

        void b() {
            if (q.b(this.f5687e) && this.f5686d != null) {
                d.k.a.a.a.d.b bVar = new d.k.a.a.a.d.b();
                bVar.a(this.f5683a.b());
                bVar.b(this.f5683a.c());
                bVar.b(this.f5686d.b());
                bVar.d(this.f5683a.o());
                f.a().a(this.f5683a.p(), bVar);
                m();
            }
        }

        void c() {
            if (q.a(this.f5683a) && !h.a(this.f5683a)) {
                g.b().a(this.f5683a.p(), this.f5683a.b());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DownloadHelper.java */
        /* renamed from: com.ss.android.downloadlib.b$p$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0131b implements e.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ d.k.a.a.a.a.l f5693a;

            C0131b(d.k.a.a.a.a.l lVar) {
                this.f5693a = lVar;
            }

            /* renamed from: ًٌٌٌٌٍٍَُِّْْٟٕٜٜٜٜٟٓٚٝٓٛٛٗٔٚٝٚٙٞٙٓٞٚٚٓٓ  reason: not valid java name and contains not printable characters */
            private static int m4780(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1743811441;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٌٌٍٍَََِِِِّْْٕٟٜٕٟٟٛٞٙ٘٘ٝٝٚٝ٘ٝٔٔٙٛ  reason: not valid java name and contains not printable characters */
            private static String m4781(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 42701));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 44132));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 40152));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.ss.android.downloadlib.f.e.a
            public void a() {
                p.this.q();
                d.k.a.a.a.a.l lVar = this.f5693a;
                if (lVar != null) {
                    lVar.a();
                }
            }

            @Override // com.ss.android.downloadlib.f.e.a
            public void a(String str) {
                p.this.q();
                d.k.a.a.a.a.l lVar = this.f5693a;
                if (lVar != null) {
                    lVar.a(str);
                }
            }
        }

        void a(@g0 d.k.a.a.a.c.c cVar) {
            this.f5684b = cVar;
        }

        void c(boolean z) {
            if (this.f5690h == null) {
                this.f5690h = new c(z);
            }
        }

        void a(@g0 d.k.a.a.a.c.b bVar) {
            this.f5685c = bVar;
            this.f5687e = bVar.a();
        }

        void c(com.ss.android.socialbase.downloader.f.c cVar) {
            if (this.f5683a != null && cVar != null && cVar.q0() != 0) {
                int A0 = cVar.A0();
                switch (A0) {
                    case -4:
                    case -1:
                        if (q.b(this.f5683a)) {
                            a((String) null, this.f5684b.z());
                        } else {
                            c(this.f5684b.z());
                        }
                        d.k.a.a.a.c.c cVar2 = this.f5684b;
                        if (cVar2 != null && cVar2.y()) {
                            b.a().a(new d.k.a.b.b.c.a(this.f5683a, this.f5684b.z(), cVar.q0()));
                            break;
                        }
                        break;
                    case -3:
                        if (!h.a(this.f5683a)) {
                            f();
                            g();
                            break;
                        } else {
                            h();
                            break;
                        }
                    case -2:
                        e();
                        break;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 7:
                    case 8:
                        d();
                        break;
                }
                if (A0 == -1 || A0 == -4) {
                    a(2L);
                } else if (q.a(this.f5683a)) {
                    a(2L);
                }
            }
        }

        void a(com.ss.android.socialbase.downloader.f.c cVar) {
            this.f5688f = false;
            f fVar = this.f5690h;
            if (fVar != null) {
                fVar.a(cVar);
                this.f5690h = null;
            }
        }

        private boolean d(com.ss.android.socialbase.downloader.f.c cVar) {
            d.k.a.a.a.c.d dVar;
            return f(cVar) && (dVar = this.f5683a) != null && !h.a(dVar);
        }

        private boolean e(com.ss.android.socialbase.downloader.f.c cVar) {
            return f(cVar) && q.a(this.f5687e);
        }

        private boolean f(com.ss.android.socialbase.downloader.f.c cVar) {
            return cVar != null && cVar.A0() == -3;
        }

        boolean b(boolean z) {
            d.k.a.a.a.c.b bVar;
            return !z && (bVar = this.f5685c) != null && bVar.b() == 1;
        }

        boolean a(Context context, int i2, boolean z) {
            return (q.a(this.f5687e) && a(context, i2)) || (!z && q.c(this.f5687e) && a(context));
        }

        private void b(d.k.a.a.a.a.l lVar) {
            String intern = m4776("㫪ᨓ著ﾍ㫤ᨔ著\uffd1㫻ᨘ爫ﾒ㫢ᨎ煮ﾖ㫤ᨓ凞ﾨ㫙ᨴ\ufa6fﾺ㫔ᨸ謹ﾫ㫎ᨯ冀ﾾ㫇ᨢ難ﾫ㫄ᨯ喙ﾸ㫎").intern();
            if (!com.ss.android.downloadlib.f.e.b(intern)) {
                g.b().a().a(this.f5683a.a(), this.f5684b, this.f5685c);
                com.ss.android.downloadlib.f.e.a(new String[]{intern}, new C0131b(lVar));
            } else if (lVar != null) {
                lVar.a();
            }
        }

        private boolean a(Context context, int i2) {
            if (context == null) {
                return false;
            }
            d.k.a.a.a.d.b bVar = this.f5686d;
            String b2 = bVar == null ? "" : bVar.b();
            try {
                if (!a(i2) || TextUtils.isEmpty(this.f5683a.p())) {
                    h.a(context, b2, this.f5683a);
                } else {
                    h.e(context, this.f5683a.p());
                }
            } catch (g.c e2) {
                int a2 = e2.a();
                if (a2 != 0) {
                    if (a2 == 1) {
                        j();
                        r.c().a(context, this.f5683a, this.f5685c, this.f5684b, e2.c());
                        return true;
                    } else if (a2 == 2) {
                        h();
                        r.c().a(context, this.f5683a, this.f5685c, this.f5684b, e2.c());
                        return true;
                    } else if (a2 == 3) {
                        a(2L);
                        a(true, e2.b(), this.f5683a.c(), e2.c());
                        r.c().a(context, this.f5683a, this.f5685c, this.f5684b, e2.c());
                        f.a().a(this.f5683a.b(), this.f5683a.c(), this.f5683a.o(), this.f5683a.d(), this.f5683a.p());
                        return true;
                    } else if (a2 == 4) {
                        a(false, e2.b(), this.f5683a.c(), e2.c());
                    }
                }
            }
            return false;
        }

        boolean b(com.ss.android.socialbase.downloader.f.c cVar) {
            return d(cVar) || e(cVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DownloadHelper.java */
        /* loaded from: classes.dex */
        public class c implements f {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ boolean f5695a;

            c(boolean z) {
                this.f5695a = z;
            }

            /* renamed from: ًًًًٌٌٌَََُِّّٜٕٜٟٖٖٟٕٗٝٚٙٛٚٓٞٓٓٓٓٚٗ٘ٝ٘ٔ  reason: not valid java name and contains not printable characters */
            private static int m4782(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 775822429;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٍَََُُِّْْٟٟٖٟٜٕٕٟٜٙٚٓٗٛٔٔٓ٘ٔٞٞٞٗٚ٘٘ٝ٘٘  reason: not valid java name and contains not printable characters */
            private static String m4783(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 58277));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 5352));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 10007));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.ss.android.downloadlib.b.p.f
            public void a(com.ss.android.socialbase.downloader.f.c cVar) {
                if (p.this.f5684b != null && p.this.f5684b.x() && r.b() != null) {
                    JSONObject jSONObject = new JSONObject();
                    a(cVar, jSONObject);
                    String e2 = p.this.f5684b.e();
                    String m = p.this.f5684b.m();
                    d.a aVar = new d.a();
                    if (TextUtils.isEmpty(e2)) {
                        e2 = p.this.f5684b.a();
                    }
                    d.a b2 = aVar.b(e2);
                    if (TextUtils.isEmpty(m)) {
                        m = m4783("\ue3c6ᒄ❾ﾜ\ue3ceᒷ❤ﾋ\ue3c4ᒚ❣").intern();
                    }
                    d.k.a.a.a.d.d a2 = b2.c(m).b(p.this.f5683a.n()).a(p.this.f5683a.b()).d(p.this.f5683a.o()).b(p.this.f5683a.c()).a(jSONObject).a(1).a(p.this.f5684b != null ? p.this.f5684b.u() : null).a(this.f5695a).a();
                    if (this.f5695a) {
                        r.b().a(a2);
                    } else {
                        r.b().b(a2);
                    }
                }
            }

            private void a(com.ss.android.socialbase.downloader.f.c cVar, JSONObject jSONObject) {
                try {
                    JSONObject s = p.this.f5683a.s();
                    if (s != null) {
                        h.a(s, jSONObject);
                    }
                    String intern = m4783("\ue3ccᒛ❈ﾊ\ue3d6ᒁ❹ﾘ\ue3faᒆ❲ﾈ").intern();
                    if (cVar == null || !p.this.f5683a.n()) {
                        jSONObject.put(intern, 2);
                        return;
                    }
                    jSONObject.put(m4783("\ue3d1ᒇ❣ﾞ\ue3c9ᒷ❵ﾆ\ue3d1ᒍ❤").intern(), cVar.s());
                    jSONObject.put(m4783("\ue3c6ᒀ❢ﾑ\ue3ceᒷ❴ﾐ\ue3d0ᒆ❣").intern(), cVar.K());
                    jSONObject.put(m4783("\ue3c1ᒇ❠ﾑ\ue3c9ᒇ❶ﾛ\ue3faᒝ❥ﾓ").intern(), cVar.t0());
                    jSONObject.put(m4783("\ue3c4ᒘ❧ﾠ\ue3cbᒉ❺ﾚ").intern(), cVar.s0());
                    jSONObject.put(m4783("\ue3cbᒍ❣ﾈ\ue3caᒚ❼ﾠ\ue3d4ᒝ❶ﾓ\ue3ccᒜ❮").intern(), cVar.u());
                    jSONObject.put(intern, 1);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        private boolean a(Context context) {
            d.k.a.a.a.d.b bVar;
            if (!(context == null || (bVar = this.f5686d) == null)) {
                String b2 = bVar.b();
                if (TextUtils.isEmpty(b2)) {
                    return false;
                }
                try {
                    h.c(context, b2, this.f5683a.p());
                } catch (g.c e2) {
                    int a2 = e2.a();
                    if (a2 != 0 && a2 == 1) {
                        j();
                        r.c().a(context, this.f5683a, this.f5685c, this.f5684b, e2.c());
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean a(int i2) {
            if (h.a(this.f5683a)) {
                return false;
            }
            return (this.f5685c.b() == 2 && i2 == 2) || this.f5685c.b() == 3;
        }

        boolean a() {
            return h.a(this.f5683a) && !q.a(this.f5687e);
        }

        public int a(boolean z) {
            return (!a() || !z) ? 0 : 1;
        }

        void a(@g0 d.k.a.a.a.a.l lVar) {
            d.k.a.a.a.c.d dVar = this.f5683a;
            if (dVar == null || TextUtils.isEmpty(dVar.j()) || !this.f5683a.j().startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                b(new a(lVar));
            } else {
                lVar.a();
            }
        }

        void a(Context context, Message message, d.k.a.a.a.d.e eVar, Map<Integer, d.k.a.a.a.c.e> map) {
            f fVar;
            if (!(message == null || map == null || map.isEmpty() || message.what != 3)) {
                com.ss.android.socialbase.downloader.f.c cVar = (com.ss.android.socialbase.downloader.f.c) message.obj;
                eVar.a(cVar);
                int a2 = com.ss.android.socialbase.appdownloader.c.a(cVar.A0());
                int i2 = 0;
                if (cVar.s() > 0) {
                    i2 = (int) ((cVar.q() * 100) / cVar.s());
                    if (a2 == 1 && (fVar = this.f5690h) != null) {
                        fVar.a(cVar);
                        this.f5690h = null;
                    }
                }
                for (d.k.a.a.a.c.e eVar2 : map.values()) {
                    if (a2 == 1) {
                        eVar2.a(eVar, i2);
                    } else if (a2 == 2) {
                        eVar2.b(eVar, i2);
                    } else if (a2 != 3) {
                        continue;
                    } else if (cVar == null) {
                        return;
                    } else {
                        if (cVar.A0() == -4) {
                            eVar2.a();
                        } else if (cVar.A0() == -1) {
                            eVar2.a(eVar);
                        } else if (cVar.A0() == -3) {
                            if (h.a(this.f5683a)) {
                                eVar2.b(eVar);
                            } else {
                                d.k.a.a.a.c.b bVar = this.f5685c;
                                if (bVar != null && bVar.c()) {
                                    com.ss.android.downloadlib.b$e.a.a().a(cVar.q0(), this.f5683a.b(), this.f5683a.c(), this.f5683a.p(), this.f5683a.d(), this.f5683a.o(), cVar.x0());
                                }
                                eVar2.c(eVar);
                            }
                        }
                    }
                }
            }
        }

        void a(d.k.a.a.a.d.e eVar) {
            if (this.f5683a.n() && q.a(this.f5683a)) {
                if (!this.f5688f) {
                    q.a(r.m(), m4776("㫭ᨔ練ﾚ㫔ᨎ祐ﾞ㫿ᨈ煮").intern(), true, this.f5683a.b(), this.f5683a.o(), (eVar == null || !h.b(eVar.f9670e)) ? 2L : 1L, 2, this.f5684b.z());
                    this.f5688f = true;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put(m4776("㫮ᨅ祐ﾠ㫽\u1a1c練ﾊ㫮").intern(), Long.valueOf(this.f5683a.c()));
                contentValues.put(m4776("㫭ᨒ爫ﾜ㫮ᨢ祈ﾏ㫯\u1a1c祐ﾚ").intern(), (Integer) 1);
                b.a();
                b.a(String.valueOf(this.f5683a.b()), contentValues);
            }
        }

        void a(long j2) {
            d.k.a.a.a.c.c cVar = this.f5684b;
            if (cVar != null && cVar.w()) {
                String l = this.f5684b.l();
                if (TextUtils.isEmpty(l)) {
                    l = m4776("㫨ᨑ禍ﾜ㫠").intern();
                }
                q.a(l, j2, this.f5683a, this.f5684b);
            }
        }

        void a(String str, boolean z) {
            d.k.a.a.a.c.c cVar = this.f5684b;
            if (cVar != null && cVar.x()) {
                if (TextUtils.isEmpty(str)) {
                    str = this.f5684b.e();
                }
                String m = this.f5684b.m();
                JSONObject jSONObject = new JSONObject();
                if (r.b() != null) {
                    d.a aVar = new d.a();
                    if (TextUtils.isEmpty(str)) {
                        str = this.f5684b.a();
                    }
                    d.a b2 = aVar.b(str);
                    if (TextUtils.isEmpty(m)) {
                        m = m4776("㫨ᨑ禍ﾜ㫠ᨢ煮ﾋ㫪ᨏ祐").intern();
                    }
                    d.k.a.a.a.d.d a2 = b2.c(m).b(this.f5683a.n()).a(this.f5683a.b()).d(this.f5683a.o()).b(this.f5683a.c()).a(jSONObject).a(1).a(this.f5684b.u()).a(z).a();
                    if (z) {
                        r.b().a(a2);
                    } else {
                        r.b().b(a2);
                    }
                }
            }
        }

        void a(boolean z, long j2, long j3, String str) {
            JSONObject jSONObject;
            d.k.a.a.a.c.c cVar = this.f5684b;
            if (cVar != null && cVar.x()) {
                try {
                    if (this.f5683a.s() == null) {
                        jSONObject = new JSONObject();
                    } else {
                        jSONObject = new JSONObject(this.f5683a.s().toString());
                    }
                } catch (JSONException unused) {
                    jSONObject = new JSONObject();
                }
                if (!TextUtils.isEmpty(str)) {
                    try {
                        jSONObject.put(m4776("㫪ᨍ碑ﾠ㫻\u1a1c縉ﾔ㫪ᨚ艹").intern(), str);
                        jSONObject.put(m4776("㫸ᨉ署ﾋ㫾ᨎ").intern(), j2);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
                q.a(this.f5684b.a(), z ? m4776("㫨ᨑ禍ﾜ㫠ᨢ穀ﾏ㫮ᨓ賓ﾒ㫪ᨏ祖ﾚ㫿ᨢ煮ﾊ㫨᨞艹ﾌ㫸").intern() : m4776("㫨ᨑ禍ﾜ㫠ᨢ穀ﾏ㫮ᨓ賓ﾒ㫪ᨏ祖ﾚ㫿ᨢ艹ﾞ㫢ᨑ艹ﾛ").intern(), true, this.f5683a.b(), this.f5683a.o(), j3, jSONObject, 1, this.f5684b.z());
            }
        }

        int a(Context context, d0 d0Var) {
            boolean z = false;
            if (context == null) {
                return 0;
            }
            Map<String, String> f2 = this.f5683a.f();
            ArrayList arrayList = new ArrayList();
            if (f2 != null) {
                for (Map.Entry<String, String> entry : f2.entrySet()) {
                    if (entry != null) {
                        arrayList.add(new com.ss.android.socialbase.downloader.f.e(entry.getKey(), entry.getValue()));
                    }
                }
            }
            String valueOf = String.valueOf(this.f5683a.b());
            long c2 = this.f5683a.c();
            String o = this.f5683a.o();
            d.k.a.a.a.c.b bVar = this.f5685c;
            com.ss.android.socialbase.appdownloader.g g2 = new com.ss.android.socialbase.appdownloader.g(context, this.f5683a.a()).a(this.f5683a.d()).d(com.ss.android.downloadlib.f.c.a(valueOf, c2, 0, o, bVar != null && bVar.c(), this.f5683a.s(), null, null)).e(this.f5683a.e()).a(arrayList).a(this.f5683a.h()).c(this.f5683a.i()).c(this.f5683a.j()).a(d0Var).e(m4776("㫪ᨍ碑ﾓ㫢᨞署ﾋ㫢ᨒ突\uffd0㫽ᨓ著\uffd1㫪ᨓ著ﾍ㫤ᨔ著\uffd1㫻\u1a1c縉ﾔ㫪ᨚ艹ￒ㫪ᨏ縉ﾗ㫢ᨋ艹").intern()).k(this.f5683a.k()).a(this.f5683a.w()).b(this.f5683a.v()).f(this.f5683a.p()).a(1000).b(100).h(true).i(true).g(r.h().optInt(m4776("㫥ᨘ艹ﾛ㫔ᨏ艹ﾋ㫹ᨄ賓ﾛ㫮ᨑ署ﾆ").intern(), 0) == 1);
            if (r.h().optInt(m4776("㫥ᨘ艹ﾛ㫔ᨏ艹ﾊ㫸ᨘ賓ﾍ㫾ᨓ突ﾞ㫩ᨑ艹").intern(), 0) == 1) {
                z = true;
            }
            int a2 = q.a(this.f5683a.g(), n(), this.f5683a.s(), g2.j(z).a(new d()));
            l();
            return a2;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        void a(android.content.Context r6, com.ss.android.socialbase.downloader.f.c r7, d.k.a.a.a.d.e r8, java.util.Map<java.lang.Integer, d.k.a.a.a.c.e> r9) {
            /*
                r5 = this;
                boolean r6 = r9.isEmpty()
                if (r6 == 0) goto L_0x0007
                return
            L_0x0007:
                if (r7 == 0) goto L_0x007f
                if (r8 != 0) goto L_0x000d
                goto L_0x007f
            L_0x000d:
                r6 = 0
                long r0 = r7.s()     // Catch: Exception -> 0x0027
                r2 = 0
                int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r4 <= 0) goto L_0x002b
                long r0 = r7.q()     // Catch: Exception -> 0x0027
                r2 = 100
                long r0 = r0 * r2
                long r2 = r7.s()     // Catch: Exception -> 0x0027
                long r0 = r0 / r2
                int r1 = (int) r0
                goto L_0x002c
            L_0x0027:
                r0 = move-exception
                r0.printStackTrace()
            L_0x002b:
                r1 = 0
            L_0x002c:
                if (r1 >= 0) goto L_0x002f
                goto L_0x0030
            L_0x002f:
                r6 = r1
            L_0x0030:
                r8.a(r7)
                java.util.Collection r9 = r9.values()
                java.util.Iterator r9 = r9.iterator()
            L_0x003b:
                boolean r0 = r9.hasNext()
                if (r0 == 0) goto L_0x007e
                java.lang.Object r0 = r9.next()
                d.k.a.a.a.c.e r0 = (d.k.a.a.a.c.e) r0
                int r1 = r7.A0()
                switch(r1) {
                    case -4: goto L_0x006b;
                    case -3: goto L_0x005b;
                    case -2: goto L_0x0057;
                    case -1: goto L_0x0053;
                    case 0: goto L_0x004e;
                    case 1: goto L_0x004f;
                    case 2: goto L_0x004f;
                    case 3: goto L_0x004f;
                    case 4: goto L_0x004f;
                    case 5: goto L_0x004f;
                    case 6: goto L_0x004e;
                    case 7: goto L_0x004f;
                    case 8: goto L_0x004f;
                    default: goto L_0x004e;
                }
            L_0x004e:
                goto L_0x003b
            L_0x004f:
                r0.a(r8, r6)
                goto L_0x003b
            L_0x0053:
                r0.a(r8)
                goto L_0x003b
            L_0x0057:
                r0.b(r8, r6)
                goto L_0x003b
            L_0x005b:
                d.k.a.a.a.c.d r1 = r5.f5683a
                boolean r1 = com.ss.android.downloadlib.f.h.a(r1)
                if (r1 == 0) goto L_0x0067
                r0.b(r8)
                goto L_0x003b
            L_0x0067:
                r0.c(r8)
                goto L_0x003b
            L_0x006b:
                d.k.a.a.a.c.d r1 = r5.f5683a
                boolean r1 = com.ss.android.downloadlib.f.h.a(r1)
                if (r1 == 0) goto L_0x007a
                r1 = -3
                r8.f9667b = r1
                r0.b(r8)
                goto L_0x003b
            L_0x007a:
                r0.a()
                goto L_0x003b
            L_0x007e:
                return
            L_0x007f:
                java.util.Collection r6 = r9.values()
                java.util.Iterator r6 = r6.iterator()
            L_0x0087:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto L_0x0097
                java.lang.Object r7 = r6.next()
                d.k.a.a.a.c.e r7 = (d.k.a.a.a.c.e) r7
                r7.a()
                goto L_0x0087
            L_0x0097:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.b.p.a(android.content.Context, com.ss.android.socialbase.downloader.f.c, d.k.a.a.a.d.e, java.util.Map):void");
        }

        @Override // com.ss.android.downloadlib.f.i.a
        public void a(Message message) {
            d.k.a.a.a.c.c cVar;
            d.k.a.a.a.a.a j2;
            if (message.what == 1 && (cVar = this.f5684b) != null && cVar.x() && (j2 = r.j()) != null && j2.a()) {
                b.a().a(this.f5684b, this.f5683a);
            }
        }
    }

    /* compiled from: DownloadInsideHelper.java */
    /* loaded from: classes.dex */
    public class q {
        static boolean a(int i2) {
            return i2 == 0 || i2 == 1;
        }

        static boolean a(d.k.a.a.a.c.d dVar) {
            return dVar.n() && (dVar instanceof d.k.a.b.b.a.c) && dVar.t() == 1;
        }

        static boolean b(int i2) {
            return i2 == 2 || i2 == 1;
        }

        static boolean b(d.k.a.a.a.c.d dVar) {
            return dVar != null && dVar.t() == 2;
        }

        static boolean c(int i2) {
            return i2 == 2;
        }

        /* renamed from: ًًٌَُِّّّْٜٜٖٟٟٕٖٟٟٕٜ٘ٓٚٔٚ٘ٞٗٛٛٗٚٙٛٞٝٛٔٛ  reason: not valid java name and contains not printable characters */
        private static int m4790(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 236681354;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍٍَُِِّّّٕٟٜٜٖٜٖٖٕٕٙٓٛٚٛٗٓٓٞٓٙٓٞٙٙٙ  reason: not valid java name and contains not printable characters */
        private static String m4791(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 55388));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 29979));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43024));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x00ad  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        static void a(java.lang.String r4, long r5, @a.b.a.g0 d.k.a.a.a.c.d r7, @a.b.a.g0 d.k.a.a.a.c.c r8) {
            /*
                r0 = 0
                org.json.JSONObject r1 = r7.s()     // Catch: JSONException -> 0x0035
                java.lang.String r2 = "\ud83f畷\ua879ﾜ\ud837畄ꡤﾆ\ud82c畾"
                java.lang.String r2 = m4791(r2)
                java.lang.String r2 = r2.intern()
                if (r1 != 0) goto L_0x0020
                org.json.JSONObject r1 = new org.json.JSONObject     // Catch: JSONException -> 0x0035
                r1.<init>()     // Catch: JSONException -> 0x0035
                java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: JSONException -> 0x001e
                r1.putOpt(r2, r5)     // Catch: JSONException -> 0x001e
                goto L_0x003a
            L_0x001e:
                r5 = move-exception
                goto L_0x0037
            L_0x0020:
                org.json.JSONObject r1 = new org.json.JSONObject     // Catch: JSONException -> 0x0035
                org.json.JSONObject r3 = r7.s()     // Catch: JSONException -> 0x0035
                java.lang.String r3 = r3.toString()     // Catch: JSONException -> 0x0035
                r1.<init>(r3)     // Catch: JSONException -> 0x0035
                java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: JSONException -> 0x001e
                r1.putOpt(r2, r5)     // Catch: JSONException -> 0x001e
                goto L_0x003a
            L_0x0035:
                r5 = move-exception
                r1 = r0
            L_0x0037:
                r5.printStackTrace()
            L_0x003a:
                java.lang.String r5 = r8.d()
                boolean r5 = android.text.TextUtils.isEmpty(r5)
                if (r5 != 0) goto L_0x0049
                java.lang.String r5 = r8.d()
                goto L_0x004d
            L_0x0049:
                java.lang.String r5 = r8.b()
            L_0x004d:
                d.k.a.a.a.d.d$a r6 = new d.k.a.a.a.d.d$a
                r6.<init>()
                d.k.a.a.a.d.d$a r5 = r6.b(r5)
                d.k.a.a.a.d.d$a r4 = r5.c(r4)
                boolean r5 = r7.n()
                d.k.a.a.a.d.d$a r4 = r4.b(r5)
                long r5 = r7.b()
                d.k.a.a.a.d.d$a r4 = r4.a(r5)
                java.lang.String r5 = r7.o()
                d.k.a.a.a.d.d$a r4 = r4.d(r5)
                long r5 = r7.c()
                d.k.a.a.a.d.d$a r4 = r4.b(r5)
                d.k.a.a.a.d.d$a r4 = r4.a(r1)
                java.lang.Object r5 = r8.u()
                d.k.a.a.a.d.d$a r4 = r4.a(r5)
                java.util.List r5 = r7.r()
                d.k.a.a.a.d.d$a r4 = r4.a(r5)
                r5 = 1
                d.k.a.a.a.d.d$a r4 = r4.a(r5)
                boolean r5 = r8.z()
                d.k.a.a.a.d.d$a r4 = r4.a(r5)
                d.k.a.a.a.d.d r4 = r4.a()
                boolean r5 = r8.z()
                if (r5 == 0) goto L_0x00ad
                d.k.a.a.a.a.d r5 = com.ss.android.downloadlib.b.r.b()
                r5.a(r4)
                goto L_0x00b4
            L_0x00ad:
                d.k.a.a.a.a.d r5 = com.ss.android.downloadlib.b.r.b()
                r5.b(r4)
            L_0x00b4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.b.q.a(java.lang.String, long, d.k.a.a.a.c.d, d.k.a.a.a.c.c):void");
        }

        static void a(String str, String str2, Object obj, boolean z, d.k.a.a.a.c.d dVar) {
            if (r.b() != null) {
                d.k.a.a.a.d.d a2 = new d.a().b(str).c(str2).b(dVar.n()).a(dVar.b()).d(dVar.o()).b(dVar.c()).a(dVar.s()).a(1).a(obj).a(z).a();
                if (z) {
                    r.b().a(a2);
                } else {
                    r.b().b(a2);
                }
            }
        }

        public static void a(String str, String str2, boolean z, long j2, String str3, long j3, int i2, boolean z2) {
            if (r.b() != null) {
                d.k.a.a.a.d.d a2 = new d.a().b(str).c(str2).b(z).a(j2).d(str3).b(j3).a(i2).a(z2).a();
                if (z2) {
                    r.b().a(a2);
                } else {
                    r.b().b(a2);
                }
            }
        }

        public static void a(String str, String str2, boolean z, long j2, String str3, long j3, JSONObject jSONObject, int i2, boolean z2) {
            if (r.b() != null) {
                d.k.a.a.a.d.d a2 = new d.a().b(str).c(str2).b(z).a(j2).d(str3).b(j3).a(jSONObject).a(i2).a(z2).a();
                if (z2) {
                    r.b().a(a2);
                } else {
                    r.b().b(a2);
                }
            }
        }

        static void a(d.k.a.a.a.c.d dVar, d.k.a.a.a.c.c cVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(m4791("\ud829畩\ua87c").intern(), dVar.a()).putOpt(m4791("\ud83d畿ꡏﾖ\ud838").intern(), Long.valueOf(dVar.b())).putOpt(m4791("\ud839畣ꡤﾠ\ud82a畺\ua87cﾊ\ud839").intern(), Long.valueOf(dVar.c()));
                JSONObject s = dVar.s();
                if (s != null) {
                    Iterator<String> keys = s.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        jSONObject.put(next, s.get(next));
                    }
                }
                a(m4791("\ud82b畺ꡠﾠ\ud82f畯ꡱﾋ").intern(), m4791("\ud83d畫ꡠﾠ\ud838畴ꡧﾑ\ud830畴ꡱﾛ").intern(), (cVar == null || cVar.v() != 0) ? m4791("\ud83e畩\ua87fﾈ\ud82f畾ꡢ").intern() : cVar.b(), jSONObject, false);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public static void a(String str, String str2, String str3, JSONObject jSONObject, boolean z) {
            if (r.b() != null) {
                d.k.a.a.a.d.d a2 = new d.a().a(str).b(str2).c(str3).b(0L).a(jSONObject).a(z).a();
                if (z) {
                    r.b().a(a2);
                } else {
                    r.b().b(a2);
                }
            }
        }

        private static void a(Context context, JSONObject jSONObject) {
            if (!(context == null || jSONObject == null)) {
                try {
                    String optString = jSONObject.optString(m4791("\ud830畺ꡲﾚ\ud830").intern());
                    JSONObject optJSONObject = jSONObject.optJSONObject(m4791("\ud839畣ꡤﾠ\ud836畨\ua87fﾑ").intern());
                    if (!TextUtils.isEmpty(optString)) {
                        a(m4791("\ud82b畺ꡠﾠ\ud82f畯ꡱﾋ").intern(), m4791("\ud83d畫ꡠﾠ\ud838畴ꡧﾑ\ud830畴ꡱﾛ").intern(), optString, optJSONObject, false);
                    }
                } catch (Exception unused) {
                }
            }
        }

        public static int a(boolean z, boolean z2, JSONObject jSONObject, com.ss.android.socialbase.appdownloader.g gVar) {
            if (gVar == null || TextUtils.isEmpty(gVar.p()) || gVar.o() == null) {
                return 0;
            }
            a(gVar.o(), jSONObject);
            int a2 = com.ss.android.socialbase.appdownloader.d.m().a(gVar);
            if (z) {
                r.d().a(gVar.o(), z2 ? m4791("薮⨛\uf1db뇴圡託ﯿ꣗\ud87eᜊ\ude94\uffdd䦐ዾ\udf1b葞걚").intern() : m4791("薮⨛\uf1db뇴圡").intern(), null, 0);
            }
            return a2;
        }

        public static long a(com.ss.android.socialbase.downloader.f.c cVar) {
            if (cVar == null) {
                return 0L;
            }
            try {
                String I0 = cVar.I0();
                if (!TextUtils.isEmpty(I0)) {
                    return h.a(new JSONObject(I0), m4791("\ud839畣ꡤﾍ\ud83d").intern());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return 0L;
        }
    }

    private b() {
    }

    private void a(JSONObject jSONObject, com.ss.android.socialbase.downloader.f.c cVar, boolean z) {
    }

    /* renamed from: ًٍٍَََُُُِِّّّّْٕٕٟٖٜٜٖٙٛٗٝ٘ٝٗٔٞٚ٘ٝٞٝٛٗٔ  reason: not valid java name and contains not printable characters */
    private static int m4712(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2047517275;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍٍََُُُِِِِّّْْْٕٟٖٟٕٕٕٜٗٙٝٞٙٗ٘ٔٞٛٝ  reason: not valid java name and contains not printable characters */
    private static String m4713(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 65355));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35228));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 51649));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* compiled from: AdDelayTaskManager.java */
    /* loaded from: classes.dex */
    public class g implements i.a {

        /* renamed from: i  reason: collision with root package name */
        private static final String f5634i = "b$g";

        /* renamed from: j  reason: collision with root package name */
        private static g f5635j;

        /* renamed from: d  reason: collision with root package name */
        private Map<String, a> f5639d;

        /* renamed from: f  reason: collision with root package name */
        private Map<String, String> f5641f;

        /* renamed from: g  reason: collision with root package name */
        private long f5642g;

        /* renamed from: h  reason: collision with root package name */
        private C0128b f5643h;

        /* renamed from: b  reason: collision with root package name */
        private com.ss.android.downloadlib.f.i f5637b = new com.ss.android.downloadlib.f.i(Looper.getMainLooper(), this);

        /* renamed from: e  reason: collision with root package name */
        private boolean f5640e = false;

        /* renamed from: a  reason: collision with root package name */
        private i f5636a = new i();

        /* renamed from: c  reason: collision with root package name */
        private p f5638c = new p();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: AdDelayTaskManager.java */
        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            d.k.a.b.b.a.c f5644a;

            /* renamed from: b  reason: collision with root package name */
            boolean f5645b;

            /* renamed from: c  reason: collision with root package name */
            boolean f5646c;

            /* renamed from: d  reason: collision with root package name */
            boolean f5647d;

            /* renamed from: e  reason: collision with root package name */
            int f5648e;

            /* renamed from: f  reason: collision with root package name */
            boolean f5649f;

            /* renamed from: g  reason: collision with root package name */
            boolean f5650g;

            public static a a(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                a aVar = new a();
                try {
                    boolean z = false;
                    aVar.f5645b = jSONObject.optInt(m4748("䑹ዐ㖤ﾐ䑾\u12d7㖎ﾑ䑥\u12c6㖣ﾐ䑧ው㖋ﾐ䑱\u12c7").intern()) == 1;
                    aVar.f5646c = jSONObject.optInt(m4748("䑹ዐ㖦ﾛ䑴ዷ㖈ﾻ䑿ዔ㖉ﾓ䑿ዂ㖃ﾲ䑱ው㖆ﾘ䑵").intern()) == 1;
                    aVar.f5647d = jSONObject.optInt(m4748("䑹ዐ㖢ﾑ䑱\u12c1㖋ﾚ䑝ዖ㖋ﾋ䑹ዓ㖋ﾚ䑔ዌ㖐ﾑ䑼ዌ㖆ﾛ").intern()) == 1;
                    aVar.f5648e = jSONObject.optInt(m4748("䑽ዧ㖈ﾈ䑾ዏ㖈ﾞ䑴ዠ㖏ﾊ䑾ወ㖤ﾐ䑥ው㖓").intern(), 1);
                    aVar.f5649f = jSONObject.optInt(m4748("䑹ዐ㖢ﾑ䑱\u12c1㖋ﾚ䑒ዂ㖄ﾔ䑔ዊ㖆ﾓ䑿ዄ").intern()) == 1;
                    if (jSONObject.optInt(m4748("䑹ዐ㖦ﾓ䑼ዌ㖐ﾻ䑵\u12c6㖗ﾳ䑹ው㖌").intern()) == 1) {
                        z = true;
                    }
                    aVar.f5650g = z;
                    aVar.f5644a = d.k.a.b.b.a.c.a(jSONObject.optJSONObject(m4748("䑴ዌ㖐ﾑ䑼ዌ㖆ﾛ䑝ዌ㖃ﾚ䑼").intern()));
                    return aVar;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return null;
                }
            }

            /* renamed from: ًًًًٌٌٌََُُِِِِٟٕٟٜٕٖٜٖٟٖٚٗٔٔٗٗٞٛٓٔٗٝٔ٘ٓ  reason: not valid java name and contains not printable characters */
            private static String m4748(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 17424));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 4771));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 13799));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: َُُُِِِِّّْْٜٖٕٖٕٞٚٛٗٛٓ٘ٓٗٞٙٗٚٝٔٞٛٔٝ٘ٗ٘ٗ  reason: not valid java name and contains not printable characters */
            private static int m4749(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1739662902);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }
        }

        /* compiled from: OpenAppException.java */
        /* loaded from: classes.dex */
        public class c extends Exception {

            /* renamed from: a  reason: collision with root package name */
            private final int f5654a;

            /* renamed from: b  reason: collision with root package name */
            private final int f5655b;

            /* renamed from: c  reason: collision with root package name */
            private final String f5656c;

            public c(int i2) {
                this(i2, 0);
            }

            /* renamed from: ًًًٌٌٍٍٍَُُِِّّْْْٕٟٟٟٕٕٟٟ٘٘ٛٚ٘ٝٔٔٗٗٓ٘ٚٙ  reason: not valid java name and contains not printable characters */
            private static String m4752(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 43243));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 10432));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 25896));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍَََُِّْْْٟٜٜٕٟٖٞٔٝٛٓٚٙٛٔٔٓٔٚٙٞٓٓٔ٘ٔ  reason: not valid java name and contains not printable characters */
            private static int m4753(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1830865048;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            public int a() {
                return this.f5654a;
            }

            public int b() {
                return this.f5655b;
            }

            public String c() {
                return this.f5656c;
            }

            public c(int i2, int i3) {
                this(i2, i3, null);
            }

            public c(int i2, int i3, String str) {
                this.f5654a = i2;
                this.f5655b = i3;
                this.f5656c = str;
            }
        }

        private g() {
            this.f5639d = new HashMap();
            this.f5639d = this.f5636a.a(m4747("梕앖既ﾛ梃않旜ﾆ梹앉旍ﾚ梔앇旉ﾖ梉안既ﾖ梈앀旒").intern(), m4747("梍앃旄ﾠ梑앇旔ﾋ梏안旚ﾠ梑앏旛ﾖ梹앂旒ﾈ梈않旒ﾞ梂앹旑ﾖ梕앒").intern());
        }

        public static g b() {
            if (f5635j == null) {
                synchronized (g.class) {
                    if (f5635j == null) {
                        f5635j = new g();
                    }
                }
            }
            return f5635j;
        }

        private Map<String, String> c() {
            if (this.f5641f == null) {
                this.f5641f = new ConcurrentHashMap();
            }
            return this.f5641f;
        }

        /* renamed from: ًًََََُُِِِِّٜٖٕٜٖٕٜٖٕٔٗٚٙٓٙ٘ٞٛٗٞٙ٘ٙٝٞٞٚ  reason: not valid java name and contains not printable characters */
        private static int m4746(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 75993214;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ُُُِّّّْٖٜٜٟٖٖٜٟٟٛٞٓٓٔ٘ٝٝٗٓٙٚٛ٘ٔ٘ٝٞٓٔٝٗٗ  reason: not valid java name and contains not printable characters */
        private static String m4747(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26854));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50470));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 26045));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(String str, long j2) {
            String str2 = f5634i;
            com.ss.android.downloadlib.f.g.a(str2, m4747("梇앂旙ﾯ梇악旖ﾞ梁앃旳ﾞ梋앃斝ﾏ梇악旖ﾞ梁앃旳ﾞ梋앃文").intern() + str + m4747("棊앇旙ﾶ梂씜").intern() + j2, null);
            if (!TextUtils.isEmpty(str)) {
                c().put(str, String.valueOf(j2));
            } else {
                c().remove(str);
            }
        }

        /* compiled from: AdDelayTaskManager.java */
        /* renamed from: com.ss.android.downloadlib.b$g$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0128b {

            /* renamed from: a  reason: collision with root package name */
            public String f5651a;

            /* renamed from: b  reason: collision with root package name */
            public d.k.a.a.a.c.c f5652b;

            /* renamed from: c  reason: collision with root package name */
            public d.k.a.a.a.c.b f5653c;

            /* renamed from: ًًٌٌٍٍٍٍَََُُّّّْْْْٜٟٕٖٞٙٔٞٙٗٙٛٛٝٞٝٞٞٝٚ  reason: not valid java name and contains not printable characters */
            private static int m4750(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1031904669);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٍٍَُُِّّّْْٟٜٟٚٙٗٛٔٚٞٝٝٗٝٙٙ٘٘ٛٓٔٚٓٛٝٗٞٛ  reason: not valid java name and contains not printable characters */
            private static String m4751(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 27972));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 61024));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 60392));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            public void a(String str, d.k.a.a.a.c.c cVar, d.k.a.a.a.c.b bVar) {
                this.f5651a = str;
                this.f5652b = cVar;
                this.f5653c = bVar;
            }

            public void a() {
                this.f5651a = null;
                this.f5652b = null;
                this.f5653c = null;
            }
        }

        public void a(String str) {
            String str2 = f5634i;
            com.ss.android.downloadlib.f.g.a(str2, m4747("梒암旄ﾬ梃안旙ﾭ梃악旒ﾒ梋앃旓ﾛ梧앂旸ﾉ梃안旉\uffdf梖앇旞ﾔ梇앁旘ﾱ梇앋旘ￅ").intern() + str, null);
            if (c().containsKey(str)) {
                b.a().a(c().remove(str), str);
            }
        }

        public void a(long j2, long j3, long j4, String str, String str2, String str3, String str4) {
            String str5 = f5634i;
            StringBuilder sb = new StringBuilder();
            sb.append(m4747("梒암旄ﾬ梃안旙ﾻ梃않旜ﾆ梯안旎ﾋ梇않旑ﾲ梕앁斝ﾌ梒앇族ﾋ棆앖旜ﾜ梍앇旚ﾚ梨앇旐ﾚ棜").intern());
            sb.append(str);
            String intern = m4747("棊앇旙ﾶ梂씜").intern();
            sb.append(intern);
            sb.append(j3);
            com.ss.android.downloadlib.f.g.a(str5, sb.toString(), null);
            if (r.n()) {
                String str6 = f5634i;
                com.ss.android.downloadlib.f.g.a(str6, m4747("梒암旄ﾬ梃안旙ﾻ梃않旜ﾆ梯안旎ﾋ梇않旑ﾲ梕앁斝ﾑ梃앞旉\uffdf梖앇旞ﾔ梇앁旘ﾱ梇앋旘ￅ").intern() + str + intern + j3, null);
                com.ss.android.downloadlib.b$h.a aVar = new com.ss.android.downloadlib.b$h.a(j2, j3, j4, str, str2, str3, str4);
                long currentTimeMillis = System.currentTimeMillis() - this.f5642g;
                long p = r.p();
                if (currentTimeMillis < r.q()) {
                    long q = r.q() - currentTimeMillis;
                    p += q;
                    this.f5642g = System.currentTimeMillis() + q;
                } else {
                    this.f5642g = System.currentTimeMillis();
                }
                com.ss.android.downloadlib.f.i iVar = this.f5637b;
                iVar.sendMessageDelayed(iVar.obtainMessage(200, aVar), p);
            }
        }

        private void a(com.ss.android.downloadlib.b$h.a aVar) {
            String str = f5634i;
            StringBuilder sb = new StringBuilder();
            sb.append(m4747("梎앇旓ﾛ梊앃旮ﾋ梇암旉ﾶ梈압旉ﾞ梊않旰ﾌ梁씆旎ﾋ梇암旉\uffdf梇앖旍ﾱ梇앋旘ￅ").intern());
            sb.append(aVar == null ? "" : aVar.f5595e);
            com.ss.android.downloadlib.f.g.a(str, sb.toString(), null);
            if (r.j() == null) {
                com.ss.android.downloadlib.f.g.a(f5634i, m4747("梎앇旓ﾛ梊앃旮ﾋ梇암旉ﾶ梈압旉ﾞ梊않旰ﾌ梁씆旚ﾚ梒앧旍ﾏ梵앒旜ﾋ梓압旾ﾗ梇안旚ﾚ梪앏旎ﾋ梃안旘ﾍ棆안旈ﾓ梊씆族ﾚ梒앓族ﾑ").intern(), null);
            } else if (r.j().a() && !r.o()) {
                com.ss.android.downloadlib.f.g.a(f5634i, m4747("梎앇旓ﾛ梊앃旮ﾋ梇암旉ﾶ梈압旉ﾞ梊않旰ﾌ梁씆旔ﾌ梧앖旍ﾶ梈앤旜ﾜ梍앁族ﾐ梓안旙\uffdf棇앏旎ﾷ梇안旙ﾓ梃앢旘ﾓ梇앟旴ﾑ梕앒旜ﾓ梊앱旕ﾚ梈앤旚\uffdf梔앃旉ﾊ梔안").intern(), null);
            } else if (aVar == null) {
                com.ss.android.downloadlib.f.g.a(f5634i, m4747("梎앇旓ﾛ梊앃旮ﾋ梇암旉ﾶ梈압旉ﾞ梊않旰ﾌ梁씆旜ﾏ梖앯旓ﾙ梉씆斀ￂ棆안旈ﾓ梊씆族ﾚ梒앓族ﾑ").intern(), null);
            } else if (h.b(r.a(), aVar.f5594d)) {
                a(aVar, m4747("梏안旎ﾋ梇않旑ﾚ梂").intern(), aVar.f5593c);
                String str2 = f5634i;
                com.ss.android.downloadlib.f.g.a(str2, m4747("梎앇旓ﾛ梊앃旮ﾋ梇암旉ﾶ梈압旉ﾞ梊않旰ﾌ梁씆旔ﾌ梯안旎ﾋ梇않旑ﾚ梂앧旍ﾏ棆앋旭ﾞ梅앍旜ﾘ梃앨旜ﾒ梃씜").intern() + aVar.f5594d, null);
            } else if (!h.a(aVar.f5597g)) {
                a(aVar, m4747("梀앏旑ﾚ梹않旒ﾌ梒").intern(), aVar.f5593c);
                String str3 = f5634i;
                com.ss.android.downloadlib.f.g.a(str3, m4747("梎앇旓ﾛ梊앃旮ﾋ梇암旉ﾶ梈압旉ﾞ梊않旰ﾌ梁씆旛ﾖ梊앃既ﾓ梉압旉\uffdf梋앶旜ﾜ梍앇旚ﾚ梨앇旐ﾚ棜").intern() + aVar.f5594d, null);
            } else if (com.ss.android.downloadlib.b$e.a.a().a(aVar.f5594d)) {
                a(aVar, m4747("梅앉旓ﾙ梊앏旞ﾋ梹앑旔ﾋ梎앹旟ﾞ梅앍既ﾛ梏앇旑ﾐ梁").intern(), aVar.f5593c);
                String str4 = f5634i;
                com.ss.android.downloadlib.f.g.a(str4, m4747("梎앇旓ﾛ梊앃旮ﾋ梇암旉ﾶ梈압旉ﾞ梊않旰ﾌ梁씆旞ﾐ梈앀旑ﾖ梅앒既ﾈ梏앒旕ﾠ梄앇旞ﾔ梹앂旔ﾞ梊앉旚\uffdf梋앶旜ﾜ梍앇旚ﾚ梨앇旐ﾚ棜").intern() + aVar.f5594d, null);
            } else {
                String str5 = f5634i;
                com.ss.android.downloadlib.f.g.a(str5, m4747("梎앇旓ﾛ梊앃旮ﾋ梇암旉ﾶ梈압旉ﾞ梊않旰ﾌ梁씆旎ﾋ梇암旉ﾠ梏안旎ﾋ梇않旑\uffdf棆앋旭ﾞ梅앍旜ﾘ梃앨旜ﾒ梃씜").intern() + aVar.f5594d, null);
                a(aVar, m4747("梕앒旜ﾍ梒앹旔ﾑ梕앒旜ﾓ梊").intern(), r.p());
                com.ss.android.socialbase.appdownloader.d.a(r.a(), (int) aVar.f5591a);
            }
        }

        private void a(com.ss.android.downloadlib.b$h.a aVar, String str, long j2) {
            d.k.a.b.b.c.a a2 = com.ss.android.downloadlib.f.d.a(aVar.f5592b);
            q.a(m4747("梂앃旑ﾞ梟앹旔ﾑ梕앒旜ﾓ梊").intern(), str, true, aVar.f5592b, aVar.f5596f, j2, a2 != null ? a2.h() : null, 2, false);
        }

        public C0128b a() {
            if (this.f5643h == null) {
                this.f5643h = new C0128b();
            }
            return this.f5643h;
        }

        @Override // com.ss.android.downloadlib.f.i.a
        public void a(Message message) {
            int i2 = message.what;
            if (i2 == 200) {
                a((com.ss.android.downloadlib.b$h.a) message.obj);
            } else if (i2 == 201) {
                com.ss.android.downloadlib.i.a().b((String) message.obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(d.k.a.b.b.c.a aVar) {
        if (aVar != null) {
            a(aVar.h(), com.ss.android.socialbase.downloader.downloader.f.a(r.a()).g((int) aVar.k()), false);
            q.a(r.m(), m4713("Ｏ觳즶ﾑＧ觳즠ﾛ４觺즨ﾑＢ觯즩").intern(), aVar.g(), aVar.a(), aVar.f(), aVar.b(), aVar.h(), 2, aVar.l());
        }
    }

    /* compiled from: GlobalInfo.java */
    /* loaded from: classes.dex */
    public class r {

        /* renamed from: a  reason: collision with root package name */
        private static Context f5699a;

        /* renamed from: b  reason: collision with root package name */
        private static d.k.a.a.a.a.d f5700b;

        /* renamed from: c  reason: collision with root package name */
        private static d.k.a.a.a.a.b f5701c;

        /* renamed from: d  reason: collision with root package name */
        private static d.k.a.a.a.a.i f5702d;

        /* renamed from: e  reason: collision with root package name */
        private static d.k.a.a.a.a.e f5703e;

        /* renamed from: f  reason: collision with root package name */
        private static d.k.a.a.a.a.f f5704f;

        /* renamed from: g  reason: collision with root package name */
        private static d.k.a.a.a.a.g f5705g;

        /* renamed from: h  reason: collision with root package name */
        private static d.k.a.a.a.d.a f5706h;

        /* renamed from: i  reason: collision with root package name */
        private static d.k.a.a.a.a.a f5707i;

        /* renamed from: j  reason: collision with root package name */
        private static d.k.a.a.a.a.c f5708j;

        /* renamed from: k  reason: collision with root package name */
        private static d.k.a.a.a.a.j f5709k;
        private static d.k.a.a.a.a.h l;
        private static String m;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GlobalInfo.java */
        /* loaded from: classes.dex */
        public static class a implements d.k.a.a.a.a.b {
            a() {
            }

            /* renamed from: ًًٌٌَُُِِِِّّْْْْٕٟٕٖٕٟٜٛٝٚٛٓٞٚٛ٘ٓٛٗٔ٘ٛٗ  reason: not valid java name and contains not printable characters */
            private static int m4794(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1522344122;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍٍَََُُُُِّّّٕٟٜٟٟٓٛ٘ٛ٘ٞٗ٘ٝٓٓٞٚٝ٘ٗ٘  reason: not valid java name and contains not printable characters */
            private static String m4795(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 14141));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 43646));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 13238));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.k.a.a.a.a.b
            public void a(@h0 Context context, @g0 d.k.a.a.a.c.d dVar, @h0 d.k.a.a.a.c.b bVar, @h0 d.k.a.a.a.c.c cVar) {
            }

            @Override // d.k.a.a.a.a.b
            public void a(@h0 Context context, @g0 d.k.a.a.a.c.d dVar, @h0 d.k.a.a.a.c.b bVar, @h0 d.k.a.a.a.c.c cVar, String str) {
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: GlobalInfo.java */
        /* renamed from: com.ss.android.downloadlib.b$r$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0132b implements d.k.a.a.a.a.g {
            C0132b() {
            }

            /* renamed from: ٌٍٍٍٍََََُُِّْٖٖٕٖٜٟٜٖٟٖ٘٘ٔٓٞٔٝٗ٘ٚٞٙٚٗٛٔ  reason: not valid java name and contains not printable characters */
            private static String m4796(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 63552));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 43101));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 17291));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٍَِِّْْْٜٜٕٕٜٕٝٚٙٛٙ٘٘ٝٓ٘ٓٙٗٛٚٙٝٓٗ٘ٔ  reason: not valid java name and contains not printable characters */
            private static int m4797(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1540016394);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // d.k.a.a.a.a.g
            public JSONObject a() {
                return new JSONObject();
            }
        }

        public static void a(Context context) {
            if (context == null || StubApp.getOrigApplicationContext(context.getApplicationContext()) == null) {
                throw new IllegalArgumentException(m4792("\ude2c⤮\uedd2ﾋ\ude0a⤹\uedc8\uffdf\ude06⤲\ued9cﾑ\ude1a⤭\uedd0").intern());
            }
            f5699a = StubApp.getOrigApplicationContext(context.getApplicationContext());
        }

        public static d.k.a.a.a.a.d b() {
            return f5700b;
        }

        @g0
        public static d.k.a.a.a.a.b c() {
            if (f5701c == null) {
                f5701c = new a();
            }
            return f5701c;
        }

        @g0
        public static d.k.a.a.a.a.i d() {
            if (f5702d == null) {
                f5702d = new com.ss.android.downloadlib.c.a();
            }
            return f5702d;
        }

        public static d.k.a.a.a.a.e e() {
            return f5703e;
        }

        @g0
        public static d.k.a.a.a.a.f f() {
            if (f5704f == null) {
                f5704f = new com.ss.android.downloadlib.c.b();
            }
            return f5704f;
        }

        public static d.k.a.a.a.a.j g() {
            return f5709k;
        }

        @g0
        public static JSONObject h() {
            if (f5705g == null) {
                f5705g = new C0132b();
            }
            return f5705g.a();
        }

        @g0
        public static d.k.a.a.a.d.a i() {
            if (f5706h == null) {
                f5706h = new a.C0283a().a();
            }
            return f5706h;
        }

        public static d.k.a.a.a.a.a j() {
            return f5707i;
        }

        public static String k() {
            return m4792("\ude5e⥯\ued85\uffd1\ude5a⥯\ued8d").intern();
        }

        public static d.k.a.a.a.a.c l() {
            return f5708j;
        }

        public static String m() {
            if (TextUtils.isEmpty(m)) {
                String optString = h().optString(m4792("\ude0b⤮\uedcbﾑ\ude03⤮\uedddﾛ\ude30⤢\uedd3ﾒ\ude1f⤭\uedd9ﾋ\ude0a⤥\uede3ﾚ\ude19⤤\uedd2ﾋ\ude30⤵\uedddﾘ").intern());
                if (TextUtils.isEmpty(optString)) {
                    optString = m4792("\ude0a⤬\ueddeﾚ\ude0b⤤\uedd8ﾠ\ude0e⤥").intern();
                }
                m = optString;
            }
            return m;
        }

        public static boolean n() {
            return h().optInt(m4792("\ude06⤲\uede3ﾚ\ude01⤠\ueddeﾓ\ude0a⤞\uedcfﾋ\ude0e⤳\uedc8ﾠ\ude06⤯\uedcfﾋ\ude0e⤭\uedd0ﾠ\ude0e⤦\uedddﾖ\ude01").intern()) == 1 || o();
        }

        public static boolean o() {
            return h().optInt(m4792("\ude06⤲\uede3ﾚ\ude01⤠\ueddeﾓ\ude0a⤞\uedcfﾋ\ude0e⤳\uedc8ﾠ\ude06⤯\uedcfﾋ\ude0e⤭\uedd0ﾠ\ude0e⤦\uedddﾖ\ude01").intern()) == 2;
        }

        public static long p() {
            long optLong = h().optLong(m4792("\ude1c⤵\uedddﾍ\ude1b⤞\uedd5ﾑ\ude1c⤵\uedddﾓ\ude03⤞\uedd5ﾑ\ude1b⤤\uedceﾉ\ude0e⤭").intern());
            if (optLong == 0) {
                return 300000L;
            }
            return optLong;
        }

        public static long q() {
            long optLong = h().optLong(m4792("\ude01⤤\uedc4ﾋ\ude30⤨\uedd2ﾌ\ude1b⤠\uedd0ﾓ\ude30⤬\uedd5ﾑ\ude30⤨\uedd2ﾋ\ude0a⤳\uedcaﾞ\ude03").intern());
            return optLong == 0 ? Constants.mBusyControlThreshold : optLong;
        }

        public static d.k.a.a.a.a.h r() {
            return l;
        }

        /* renamed from: ًًٌٌٍٍَََُِِِِّْْٖٜٖٟٜٚٓٝٔٝٗٗٛٞٛٗٔٝٚٝٞ٘ٛ  reason: not valid java name and contains not printable characters */
        private static String m4792(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56943));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10561));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60860));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٍََُِِِّّْٟٟٕٙٛٓٓٝٞ٘ٔٝٓٞٞٓٔٗٓٚٗ٘ٓ٘  reason: not valid java name and contains not printable characters */
        private static int m4793(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1669192335);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public static Context a() {
            Context context = f5699a;
            if (context != null) {
                return context;
            }
            throw new IllegalArgumentException(m4792("\ude2c⤮\uedd2ﾋ\ude0a⤹\uedc8\uffdf\ude06⤲\ued9cﾑ\ude1a⤭\uedd0").intern());
        }

        public static void a(@g0 d.k.a.a.a.a.d dVar) {
            f5700b = dVar;
        }

        public static void a(@g0 d.k.a.a.a.a.i iVar) {
            f5702d = iVar;
        }

        public static void a(@g0 d.k.a.a.a.a.e eVar) {
            f5703e = eVar;
        }

        public static void a(@g0 d.k.a.a.a.a.f fVar) {
            f5704f = fVar;
        }

        public static void a(@g0 d.k.a.a.a.a.g gVar) {
            f5705g = gVar;
            try {
                a(gVar.a());
                if (gVar.a().optInt(m4792("\ude07⤮\uedd3ﾔ").intern(), 0) == 1) {
                    com.ss.android.downloadlib.f.a.a();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public static void a(@g0 d.k.a.a.a.d.a aVar) {
            f5706h = aVar;
        }

        @g0
        public static void a(@g0 d.k.a.a.a.a.a aVar) {
            f5707i = aVar;
        }

        public static void a(String str) {
            com.ss.android.socialbase.appdownloader.d.m().a(str);
        }

        private static void a(JSONObject jSONObject) {
            if (jSONObject != null) {
                String intern = m4792("\ude0b⤮\uedcbﾑ\ude03⤮\uedddﾛ\ude30⤯\uedd3ﾋ\ude06⤧\uedd5ﾜ\ude0e⤵\uedd5ﾐ\ude01⤞\ueddfﾐ\ude01⤧\uedd5ﾘ").intern();
                if (jSONObject.has(intern)) {
                    String obj = jSONObject.opt(intern).toString();
                    if (!TextUtils.isEmpty(obj)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(obj);
                            com.ss.android.socialbase.appdownloader.d.m().a(jSONObject2.optLong(m4792("\ude02⤨\uedd2ﾠ\ude1d⤤\uedcfﾊ\ude02⤤\uede3ﾙ\ude0e⤨\uedd0ﾚ\ude0b⤞\uedd5ﾑ\ude1b⤤\uedceﾉ\ude0e⤭\uede3ﾋ\ude06⤬\uedd9").intern()));
                            com.ss.android.socialbase.appdownloader.d.m().b(jSONObject2.optLong(m4792("\ude02⤨\uedd2ﾠ\ude1d⤤\uedcfﾊ\ude02⤤\uede3ﾊ\ude01⤨\uedd2ﾌ\ude1b⤠\uedd0ﾓ\ude30⤨\uedd2ﾋ\ude0a⤳\uedcaﾞ\ude03⤞\uedc8ﾖ\ude02⤤").intern()));
                            com.ss.android.socialbase.appdownloader.d.m().a(jSONObject2.optInt(m4792("\ude02⤠\uedc4ﾠ\ude1d⤤\uedcfﾊ\ude02⤤\uede3ﾙ\ude0e⤨\uedd0ﾚ\ude0b⤞\uedd2ﾐ\ude1b⤨\ueddaﾖ\ude0c⤠\uedc8ﾖ\ude00⤯\uede3ﾌ\ude07⤮\uedcbﾠ\ude0c⤮\uedc9ﾑ\ude1b").intern()));
                            com.ss.android.socialbase.appdownloader.d.m().b(jSONObject2.optInt(m4792("\ude02⤠\uedc4ﾠ\ude1d⤤\uedcfﾊ\ude02⤤\uede3ﾊ\ude01⤨\uedd2ﾌ\ude1b⤠\uedd0ﾓ\ude30⤯\uedd3ﾋ\ude06⤧\uedd5ﾜ\ude0e⤵\uedd5ﾐ\ude01⤞\uedcfﾗ\ude00⤶\uede3ﾜ\ude00⤴\uedd2ﾋ").intern()));
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    /* compiled from: AdDownloadSecurityManager.java */
    /* loaded from: classes.dex */
    public class j {

        /* renamed from: b  reason: collision with root package name */
        private static volatile j f5657b;

        /* renamed from: a  reason: collision with root package name */
        private Handler f5658a = null;

        /* compiled from: AdDownloadSecurityManager.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ com.ss.android.socialbase.downloader.f.c f5659a;

            a(com.ss.android.socialbase.downloader.f.c cVar) {
                this.f5659a = cVar;
            }

            /* renamed from: ًًٌٍٍَََُُِِِِْْٕٖٟٜٕٖٟٖٙٗٗٛٚٛٚٝٔٓٔ٘ٙٔٝٔ  reason: not valid java name and contains not printable characters */
            private static int m4758(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-79567536);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٍٍٍٍٍَََُُْٖٜٟٖٕٖٟٟ٘ٛٓٙٓٝٚٛٗٚٛٗٗٝٞٛ  reason: not valid java name and contains not printable characters */
            private static String m4759(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 29342));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 39720));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 8314));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                m a2;
                r.d().a(r.a(), m4759("㲕ᑕ祋狚趒ჟ놷琪趟").intern(), null, 0);
                com.ss.android.socialbase.downloader.f.c cVar = this.f5659a;
                if (cVar != null && !TextUtils.isEmpty(cVar.t0()) && (a2 = com.ss.android.downloadlib.i.a().a(this.f5659a.t0())) != null) {
                    a2.e();
                }
            }
        }

        public static j b() {
            if (f5657b == null) {
                synchronized (j.class) {
                    if (f5657b == null) {
                        f5657b = new j();
                    }
                }
            }
            return f5657b;
        }

        /* renamed from: ًٌٍٍٍٍََُِِّْْٟٕٖٟٜٕٟٖٖٕٕٓٓٙٝٞٚٚٚٗٚٗ٘٘ٔ٘  reason: not valid java name and contains not printable characters */
        private static String m4756(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62664));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 55415));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24607));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍََُِّْٟٖٕٖٟٜٕٟٜٜٖٟٔ٘ٗٚٙٝٓٙ٘ٞٛٝٔٙٚٗٞ  reason: not valid java name and contains not printable characters */
        private static int m4757(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-525094955);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(Context context, com.ss.android.socialbase.downloader.f.c cVar) {
            if (a()) {
                try {
                    File file = new File(cVar.u0(), cVar.r0());
                    if (file.isFile() && file.exists()) {
                        file.delete();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (this.f5658a == null) {
                    this.f5658a = new Handler(Looper.getMainLooper());
                }
                com.ss.android.socialbase.downloader.downloader.f.a(context).i(cVar.q0());
                this.f5658a.post(new a(cVar));
            }
        }

        /* compiled from: DownloadOptimizationManager.java */
        /* loaded from: classes.dex */
        public class c {

            /* renamed from: c  reason: collision with root package name */
            private static volatile c f5661c;

            /* renamed from: a  reason: collision with root package name */
            private long f5662a = 0;

            /* renamed from: b  reason: collision with root package name */
            private HashMap<String, Integer> f5663b = new HashMap<>();

            public static c a() {
                if (f5661c == null) {
                    synchronized (c.class) {
                        if (f5661c == null) {
                            f5661c = new c();
                        }
                    }
                }
                return f5661c;
            }

            @x0
            public static void b(com.ss.android.socialbase.downloader.f.c cVar) {
                if (r.h().optInt(m4762("撀樀Ѽﾚ撐樀яﾙ撍樉ѵﾠ撅樃Ѥﾚ撖樺ѹﾑ撗樑ѱﾓ撈").intern(), 0) != 0 && cVar != null) {
                    try {
                        String str = cVar.u0() + File.separator + cVar.r0();
                        if (!TextUtils.isEmpty(str)) {
                            File file = new File(str);
                            if (file.isFile() && file.exists()) {
                                file.delete();
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }

            /* renamed from: ٌٌٌٌٌٍٍٍٍَََُِّّّْٕٟٜٟٜٖٜٗٝ٘ٙٗٛٗٓٝٛٗٞٙٞٞ  reason: not valid java name and contains not printable characters */
            private static String m4762(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 25828));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 27237));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 1040));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ٌٌٍٍٍٍََُُُُِِِْْٟٟٖٕٞ٘ٓٔٚٝٗٙٔٗٗٞٓ٘ٓٔٙٗٓ  reason: not valid java name and contains not printable characters */
            private static int m4763(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1628673778;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            public void a(com.ss.android.socialbase.downloader.f.c cVar) {
                if (cVar != null && System.currentTimeMillis() - this.f5662a >= 600000) {
                    this.f5662a = System.currentTimeMillis();
                    com.ss.android.downloadlib.f.b.a(new AsyncTaskC0129b(), cVar);
                }
            }

            @x0
            public static void a(d.k.a.b.b.c.a aVar, Context context) {
                com.ss.android.socialbase.downloader.f.c g2;
                if (context != null && aVar != null && aVar.a() > 0 && (g2 = com.ss.android.socialbase.downloader.downloader.f.a(context).g((int) aVar.k())) != null) {
                    b(g2);
                }
            }
        }

        /* compiled from: ClearStorageSpaceTask.java */
        /* renamed from: com.ss.android.downloadlib.b$j$b  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class AsyncTaskC0129b extends AsyncTask<com.ss.android.socialbase.downloader.f.c, Void, String> {
            private void b() {
                com.ss.android.socialbase.downloader.f.c cVar;
                List<com.ss.android.socialbase.downloader.f.c> a2 = com.ss.android.socialbase.downloader.downloader.f.a(r.a()).a(m4760("虋걙背ﾓ虃걊胝ﾋ虃걆胒\uffd0虜걇胘\uffd1虋걇胘ﾍ虅걀胘\uffd1虚걈胟ﾔ虋걎胙ￒ虋걛胟ﾗ虃걟胙").intern());
                if (!(a2 == null || a2.isEmpty())) {
                    for (int i2 = 0; i2 < a2.size(); i2++) {
                        if (a2.get(i2) != null) {
                            String str = cVar.u0() + File.separator + cVar.r0();
                            File file = new File(str);
                            if (file.exists()) {
                                boolean z = true;
                                if (System.currentTimeMillis() - file.lastModified() < t.T_MS_WEEK && !h.c(r.a(), str)) {
                                    z = false;
                                }
                                if (z) {
                                    a(file);
                                }
                            }
                        }
                    }
                }
            }

            /* renamed from: ًًٌٌٍٍٍٍَُُُِِِّّٟٕٜٜٟٜٕٕٝٓٗ٘ٞٞٚٔٔٙٛٚٚ٘ٓ  reason: not valid java name and contains not printable characters */
            private static String m4760(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 34346));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 44073));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 32956));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٌٌٌُُِّّْْْْٖٜٜٜٟٖٜٟٜٛٓٙ٘ٔٝٝٛٝٞ٘ٙٚ٘ٞ٘  reason: not valid java name and contains not printable characters */
            private static int m4761(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1768805524);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public String doInBackground(com.ss.android.socialbase.downloader.f.c... cVarArr) {
                if (cVarArr != null && cVarArr.length >= 1) {
                    File externalStorageDirectory = Environment.getExternalStorageDirectory();
                    com.ss.android.socialbase.downloader.f.c cVar = cVarArr[0];
                    a();
                    b();
                    long j2 = 0;
                    try {
                        j2 = d.k.a.d.a.i.d.b(externalStorageDirectory.toString());
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    if (j2 > cVar.s()) {
                        com.ss.android.socialbase.downloader.downloader.f.a(r.a()).e(cVar.q0());
                    }
                }
                return null;
            }

            private void a() {
                List<com.ss.android.socialbase.downloader.f.c> a2 = com.ss.android.socialbase.appdownloader.d.m().a(r.a());
                if (a2 != null && a2.size() > 0) {
                    for (int i2 = 0; i2 < a2.size(); i2++) {
                        com.ss.android.socialbase.downloader.f.c cVar = a2.get(i2);
                        File file = new File(cVar.v0(), cVar.w0());
                        long lastModified = file.lastModified();
                        if (file.isFile() && file.exists() && System.currentTimeMillis() - lastModified >= t.T_MS_WEEK) {
                            a(file);
                            com.ss.android.socialbase.downloader.downloader.f.a(r.a()).b(cVar.q0());
                            com.ss.android.socialbase.downloader.downloader.f.a(r.a()).i(cVar.q0());
                        }
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private void a(java.io.File r4) {
                /*
                    r3 = this;
                    r0 = 0
                    java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: all -> 0x001d, Exception -> 0x0020
                    r1.<init>(r4)     // Catch: all -> 0x001d, Exception -> 0x0020
                    java.lang.String r0 = "蘛"
                    java.lang.String r0 = m4760(r0)     // Catch: Exception -> 0x001b, all -> 0x0035
                    java.lang.String r0 = r0.intern()     // Catch: Exception -> 0x001b, all -> 0x0035
                    byte[] r0 = r0.getBytes()     // Catch: Exception -> 0x001b, all -> 0x0035
                    r1.write(r0)     // Catch: Exception -> 0x001b, all -> 0x0035
                    r1.close()     // Catch: Exception -> 0x001b, all -> 0x0035
                    goto L_0x0031
                L_0x001b:
                    r0 = move-exception
                    goto L_0x0024
                L_0x001d:
                    r4 = move-exception
                    r1 = r0
                    goto L_0x0036
                L_0x0020:
                    r1 = move-exception
                    r2 = r1
                    r1 = r0
                    r0 = r2
                L_0x0024:
                    r0.printStackTrace()     // Catch: all -> 0x0035
                    if (r1 == 0) goto L_0x0031
                    r1.close()     // Catch: Exception -> 0x002d
                    goto L_0x0031
                L_0x002d:
                    r0 = move-exception
                    r0.printStackTrace()
                L_0x0031:
                    r4.delete()
                    return
                L_0x0035:
                    r4 = move-exception
                L_0x0036:
                    if (r1 == 0) goto L_0x0040
                    r1.close()     // Catch: Exception -> 0x003c
                    goto L_0x0040
                L_0x003c:
                    r0 = move-exception
                    r0.printStackTrace()
                L_0x0040:
                    throw r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.b.j.AsyncTaskC0129b.a(java.io.File):void");
            }
        }

        public boolean a() {
            return r.h().optInt(m4756("\uf4ae\ud818恭ﾝ\uf4a1\ud813恀ﾖ\uf4a6\ud801恾ﾓ\uf4a1\ud813恫ﾚ\uf497\ud813恰ﾈ\uf4a6\ud81b恰ﾞ\uf4ac\ud828恹ﾖ\uf4a4\ud812恀ﾖ\uf4a6\ud804恫ﾞ\uf4a4\ud81b").intern(), 0) == 1;
        }
    }

    public static synchronized b a() {
        b bVar;
        synchronized (b.class) {
            if (f5576d == null) {
                f5576d = new b();
            }
            bVar = f5576d;
        }
        return bVar;
    }

    private int b(String str, String str2) {
        if (r.h().optInt(m4713("Ｈ觴즤ﾜ＠觃즩ﾖＡ觽즢ﾔ").intern(), 0) == 0) {
            return 0;
        }
        String string = r.a().getSharedPreferences(m4713("Ｘ觬즞ﾋ＿觸즮ﾈＥ觰즮ﾞＯ觹즳ﾠＦ觸짴").intern(), 0).getString(str, null);
        String b2 = com.ss.android.downloadlib.f.a.b(str2);
        return (TextUtils.isEmpty(string) || TextUtils.isEmpty(b2) || string.equals(b2)) ? 0 : 1;
    }

    public void a(d.k.a.b.b.c.a aVar) {
        if (aVar != null && aVar.a() > 0) {
            e.c().a(new a(String.valueOf(aVar.a()), aVar));
        }
    }

    public static void a(com.ss.android.socialbase.downloader.f.c cVar, long j2) {
        try {
            ContentValues contentValues = new ContentValues();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(m4713("Ｏ觳즶ﾑＧ觳즠ﾛ４觩즳ﾓ").intern(), cVar.t0());
            jSONObject.put(m4713("Ｊ觬즱ﾠＥ觽즬ﾚ").intern(), cVar.s0());
            jSONObject.put(m4713("Ｈ觩즳ﾠＩ觥즵ﾚＸ").intern(), cVar.q());
            jSONObject.put(m4713("＿觳즵ﾞＧ觃즣ﾆ＿觹즲").intern(), cVar.s());
            jSONObject.put(m4713("Ｈ觴즴ﾑ＠觃즢ﾐ＾觲즵").intern(), cVar.K());
            jSONObject.put(m4713("Ｅ觹즵ﾈＤ觮즪ﾠＺ觩즠ﾓＢ觨즸").intern(), cVar.u());
            jSONObject.put(m4713("Ｏ觳즶ﾑＧ觳즠ﾛ４觨즨ﾒＮ").intern(), cVar.W());
            jSONObject.put(m4713("Ｂ觯즞ﾊＸ觵즯ﾘ４觲즤ﾈ").intern(), 1);
            contentValues.put(m4713("Ｎ觤즵ﾍＪ").intern(), jSONObject.toString());
            a(String.valueOf(j2), contentValues);
        } catch (Exception unused) {
        }
    }

    /* compiled from: AdQuickAppManager.java */
    /* loaded from: classes.dex */
    public class l implements i.a {

        /* renamed from: d  reason: collision with root package name */
        private static String f5664d = "b$l";

        /* renamed from: e  reason: collision with root package name */
        private static volatile l f5665e;

        /* renamed from: a  reason: collision with root package name */
        private Map<Long, Pair<d.k.a.a.a.c.d, d.k.a.a.a.c.c>> f5666a;

        /* renamed from: b  reason: collision with root package name */
        private com.ss.android.downloadlib.f.i f5667b = new com.ss.android.downloadlib.f.i(Looper.getMainLooper(), this);

        /* renamed from: c  reason: collision with root package name */
        private ConcurrentHashMap<Long, Runnable> f5668c;

        public l() {
            this.f5666a = null;
            this.f5668c = null;
            this.f5666a = new ConcurrentHashMap();
            this.f5668c = new ConcurrentHashMap<>();
        }

        public static l b() {
            if (f5665e == null) {
                synchronized (l.class) {
                    if (f5665e == null) {
                        f5665e = new l();
                    }
                }
            }
            return f5665e;
        }

        /* renamed from: ًًٍٍََُُّّْْْٖٜٜٖٜٜٖٖٕٟٓٞٔٛٓٗ٘ٛٓٛٙٝٚٛٛ٘ٙ  reason: not valid java name and contains not printable characters */
        private static int m4764(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1558726728;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٍَُُُِِّْٜٜٖٟٖٖٜٕٚٞٚٞٗٝٛٓٗٚٞٛٗٗٙٛٞ  reason: not valid java name and contains not printable characters */
        private static String m4765(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27579));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57187));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7914));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // com.ss.android.downloadlib.f.i.a
        public void a(Message message) {
            Map<Long, Pair<d.k.a.a.a.c.d, d.k.a.a.a.c.c>> map;
            boolean a2 = r.j() != null ? r.j().a() : false;
            String str = f5664d;
            com.ss.android.downloadlib.f.g.a(str, m4765("毓\udf02Ẅﾛ毗\udf06ầﾌ毜\udf43ẃﾌ毺\udf13ẚﾶ毕\udf21ẋﾜ毐\udf04ẘﾐ毎\udf0dẎￅ").intern() + a2, null);
            if (message != null && (map = this.f5666a) != null && !map.isEmpty()) {
                String str2 = f5664d;
                com.ss.android.downloadlib.f.g.a(str2, m4765("毓\udf02Ẅﾛ毗\udf06ầﾌ毜\udf43ẇﾌ毜\udf4dẝﾗ毚\udf17Ố").intern() + message.what, null);
                long j2 = 0;
                Object obj = message.obj;
                if (obj != null && (obj instanceof Long)) {
                    j2 = ((Long) obj).longValue();
                }
                Pair<d.k.a.a.a.c.d, d.k.a.a.a.c.c> pair = this.f5666a.get(Long.valueOf(j2));
                if (pair != null) {
                    d.k.a.a.a.c.d dVar = (d.k.a.a.a.c.d) pair.first;
                    d.k.a.a.a.c.c cVar = (d.k.a.a.a.c.c) pair.second;
                    String A = cVar == null ? "" : cVar.A();
                    if (dVar != null) {
                        this.f5666a.remove(Long.valueOf(j2));
                        int i2 = message.what;
                        if (i2 != 4) {
                            if (i2 != 5) {
                                if (i2 == 7) {
                                    Runnable runnable = this.f5668c.get(Long.valueOf(j2));
                                    this.f5668c.remove(Long.valueOf(j2));
                                    if (a2) {
                                        a(true, dVar, A, 1L);
                                        a(dVar, cVar, 1L);
                                        return;
                                    }
                                    if (runnable != null) {
                                        com.ss.android.downloadlib.f.g.a(f5664d, m4765("毓\udf02Ẅﾛ毗\udf06ầﾌ毜\udf43ẚﾐ毈\udf17Ịﾜ毎\udf11ẘﾚ毕\udf17Ẹﾊ毕\udf0dẋﾝ毗\udf06").intern(), null);
                                        this.f5667b.post(runnable);
                                    }
                                    a(false, dVar, A, 1L);
                                }
                            } else if (a2) {
                                a(true, dVar, A, 1L);
                            }
                        } else if (a2) {
                            a(true, dVar, A, 2L);
                        }
                    }
                }
            }
        }

        public void a(int i2, d.k.a.a.a.c.d dVar, d.k.a.a.a.c.c cVar) {
            String str = f5664d;
            com.ss.android.downloadlib.f.g.a(str, m4765("毈\udf06Ẅﾛ毪\udf16ẃﾜ毐\udf22ẚﾏ毶\udf10ẍ\uffdf毖\udf10ẍﾨ毓\udf02ẞￅ").intern() + i2, null);
            if (this.f5667b != null) {
                Message obtain = Message.obtain();
                obtain.what = i2;
                obtain.obj = Long.valueOf(dVar.b());
                this.f5666a.put(Long.valueOf(dVar.b()), new Pair<>(dVar, cVar));
                this.f5667b.sendMessageDelayed(obtain, a());
            }
        }

        public long a() {
            return r.h().optLong(n.f5682a, 1200L);
        }

        public void a(boolean z, d.k.a.a.a.c.d dVar, String str, long j2) {
            if (dVar != null && dVar.u() != null) {
                JSONObject jSONObject = null;
                try {
                    if (dVar.s() == null) {
                        jSONObject = new JSONObject();
                    } else {
                        jSONObject = new JSONObject(dVar.s().toString());
                    }
                    jSONObject.putOpt(m4765("毘\udf0fẃﾜ毐\udf3cẞﾆ毋\udf06").intern(), Long.valueOf(j2));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                q.a(TextUtils.isEmpty(str) ? m4765("毞\udf0eẈﾚ毟\udf06Ẏﾠ毚\udf07").intern() : str, z ? m4765("毊\udf16ẃﾜ毐\udf02ẚﾏ毤\udf10ẟﾜ毘\udf06ẙﾌ").intern() : m4765("毊\udf16ẃﾜ毐\udf02ẚﾏ毤\udf05ẋﾖ毗").intern(), dVar.n(), dVar.b(), dVar.o(), dVar.c(), jSONObject, 2, false);
            }
        }

        private void a(d.k.a.a.a.c.d dVar, d.k.a.a.a.c.c cVar, long j2) {
            if (cVar != null && cVar.w()) {
                String l = cVar.l();
                if (TextUtils.isEmpty(l)) {
                    l = m4765("毘\udf0fẃﾜ毐").intern();
                }
                q.a(l, j2, dVar, cVar);
            }
        }

        public static boolean a(d.k.a.a.a.c.d dVar) {
            return (dVar == null || dVar.u() == null || TextUtils.isEmpty(dVar.u().a())) ? false : true;
        }

        public static boolean a(com.ss.android.socialbase.downloader.f.c cVar) {
            return cVar == null || cVar.A0() == 0 || cVar.A0() == -4;
        }
    }

    public static void a(String str, ContentValues contentValues) {
        if (!TextUtils.isEmpty(str) && contentValues != null) {
            try {
                SharedPreferences sharedPreferences = r.a().getSharedPreferences(m4713("Ｘ觬즞ﾞＯ觃즥ﾐ＼觲즭ﾐＪ觸즞ﾚ］觹즯ﾋ").intern(), 0);
                String string = sharedPreferences.getString(str, "");
                if (!TextUtils.isEmpty(string)) {
                    d.k.a.b.b.c.a b2 = d.k.a.b.b.c.a.b(new JSONObject(string));
                    if (b2.g()) {
                        a(b2, contentValues);
                        sharedPreferences.edit().putString(str, b2.m().toString()).apply();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private static void a(d.k.a.b.b.c.a aVar, ContentValues contentValues) throws JSONException {
        if (aVar != null && contentValues != null) {
            Long asLong = contentValues.getAsLong(m4713("Ｎ觤즵ﾠ］觽즭ﾊＮ").intern());
            if (!(asLong == null || asLong.longValue() == 0)) {
                aVar.b(asLong.longValue());
            }
            Long asLong2 = contentValues.getAsLong(m4713("Ｊ觸즞ﾖＯ").intern());
            if (!(asLong2 == null || asLong2.longValue() == 0)) {
                aVar.a(asLong2.longValue());
            }
            String asString = contentValues.getAsString(m4713("Ｇ觳즦ﾠＮ觤즵ﾍＪ").intern());
            if (!TextUtils.isEmpty(asString)) {
                aVar.b(asString);
            }
            String asString2 = contentValues.getAsString(m4713("［觽즢ﾔＪ觻즤ﾠＥ觽즬ﾚ").intern());
            if (!TextUtils.isEmpty(asString2)) {
                aVar.a(asString2);
            }
            Integer asInteger = contentValues.getAsInteger(m4713("Ｍ觳즳ﾜＮ觃즴ﾏＯ觽즵ﾚ").intern());
            boolean z = true;
            if (asInteger == null || asInteger.intValue() != 1) {
                z = false;
            }
            String asString3 = contentValues.getAsString(m4713("Ｎ觤즵ﾍＪ").intern());
            if (TextUtils.isEmpty(asString3)) {
                return;
            }
            if (z) {
                aVar.a(new JSONObject(asString3));
                return;
            }
            JSONObject jSONObject = new JSONObject(asString3);
            h.a(aVar.h(), jSONObject);
            aVar.a(jSONObject);
        }
    }

    public void a(long j2, String str) {
        if (j2 > 0) {
            String valueOf = String.valueOf(j2);
            SharedPreferences sharedPreferences = r.a().getSharedPreferences(m4713("Ｘ觬즞ﾞＯ觃즥ﾐ＼觲즭ﾐＪ觸즞ﾚ］觹즯ﾋ").intern(), 0);
            if (!TextUtils.isEmpty(sharedPreferences.getString(valueOf, ""))) {
                e.c().a(new d(valueOf, str, sharedPreferences));
            }
        }
    }

    public void a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !this.f5578b.contains(str2)) {
            SharedPreferences sharedPreferences = r.a().getSharedPreferences(m4713("Ｘ觬즞ﾞＯ觃즥ﾐ＼觲즭ﾐＪ觸즞ﾚ］觹즯ﾋ").intern(), 0);
            String string = sharedPreferences.getString(str, "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    d.k.a.b.b.c.a b2 = d.k.a.b.b.c.a.b(new JSONObject(string));
                    if (b2 != null && TextUtils.equals(b2.d(), str2)) {
                        b2.b(3L);
                        q.a(r.m(), m4713("Ｂ觲즲ﾋＪ觰즭ﾠＭ觵즯ﾖＸ觴").intern(), b2.g(), b2.a(), b2.f(), b2.b(), a(b2, b(str, str2), 3), 2, b2.l());
                        sharedPreferences.edit().remove(str).apply();
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void a(long j2, int i2, String str, long j3, com.ss.android.socialbase.downloader.f.c cVar) {
        Exception e2;
        d.k.a.b.b.c.a b2;
        try {
            String string = r.a().getSharedPreferences(m4713("Ｘ觬즞ﾞＯ觃즥ﾐ＼觲즭ﾐＪ觸즞ﾚ］觹즯ﾋ").intern(), 0).getString(String.valueOf(j2), "");
            if (!TextUtils.isEmpty(string) && (b2 = d.k.a.b.b.c.a.b(new JSONObject(string))) != null) {
                JSONObject a2 = d.k.a.b.b.c.a.a(b2);
                a2.putOpt(m4713("Ｏ觳즶ﾑＧ觳즠ﾛ４觨즨ﾒＮ").intern(), Long.valueOf(j3));
                a2.putOpt(m4713("Ｍ觽즨ﾓ４觯즵ﾞ＿觩즲").intern(), Integer.valueOf(i2));
                if (!TextUtils.isEmpty(str)) {
                    a2.putOpt(m4713("Ｍ觽즨ﾓ４觱즲ﾘ").intern(), str);
                }
                try {
                    a(a2, cVar, true);
                    q.a(r.m(), m4713("Ｏ觳즶ﾑＧ觳즠ﾛ４觺즠ﾖＧ觹즥").intern(), b2.g(), j2, b2.f(), b2.b(), a2, 2, b2.l());
                } catch (Exception e3) {
                    e2 = e3;
                    e2.printStackTrace();
                }
            }
        } catch (Exception e4) {
            e2 = e4;
        }
    }

    public void a(long j2) {
        d.k.a.b.b.c.a b2;
        try {
            String string = r.a().getSharedPreferences(m4713("Ｘ觬즞ﾞＯ觃즥ﾐ＼觲즭ﾐＪ觸즞ﾚ］觹즯ﾋ").intern(), 0).getString(String.valueOf(j2), "");
            if (!TextUtils.isEmpty(string) && (b2 = d.k.a.b.b.c.a.b(new JSONObject(string))) != null) {
                b(b2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(String str, long j2) {
        if (r.h().optInt(m4713("Ｈ觴즤ﾜ＠觃즩ﾖＡ觽즢ﾔ").intern(), 0) != 0 && !TextUtils.isEmpty(str) && j2 > 0) {
            e.c().a(new RunnableC0127b(str, j2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @x0
    public void a(d.k.a.b.b.c.a aVar, SharedPreferences sharedPreferences) {
        String str;
        d.k.a.b.b.c.a aVar2;
        Throwable th;
        com.ss.android.downloadlib.f.g.a(f5575c, m4713("＿觮즸ﾳＢ觯즵ﾚＥ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴즄ﾉＮ觲즵\uffdfＸ觨즠ﾍ＿").intern(), null);
        if (aVar == null || aVar.a() <= 0 || sharedPreferences == null) {
            if (aVar == null) {
                str = m4713("Ｆ觳즥ﾚＧ覼즨ﾌｫ觲즴ﾓＧ").intern();
            } else {
                str = m4713("Ｂ觸짻").intern() + aVar.a();
            }
            com.ss.android.downloadlib.f.g.a(f5575c, m4713("＿觮즸ﾳＢ觯즵ﾚＥ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴즄ﾉＮ觲즵\uffdf］觽즭ﾊＮ覦짡").intern() + str + m4713("ｧ觮즤ﾋ＾觮즯\uffdf").intern(), null);
            return;
        }
        String valueOf = String.valueOf(aVar.a());
        if (TextUtils.isEmpty(aVar.d())) {
            sharedPreferences.edit().remove(valueOf).apply();
            com.ss.android.downloadlib.f.g.a(f5575c, m4713("＿觮즸ﾳＢ觯즵ﾚＥ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴즄ﾉＮ觲즵\uffdfＪ觸즈ﾛｱ覼").intern() + valueOf + m4713("ｧ觬즠ﾜ＠觽즦ﾚ％觽즬ﾚｫ觵즲\uffdfＮ觱즱ﾋＲ覼").intern(), null);
            return;
        }
        this.f5578b.add(aVar.d());
        int i2 = 15;
        try {
            com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾳＢ觯즵ﾚＥ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴즄ﾉＮ觲즵\uffdfＸ觨즠ﾍ＿覼즢ﾗＮ觿즪ￅｫ").intern(), null);
            SystemClock.sleep(20000L);
            aVar2 = aVar;
            while (true) {
                if (i2 <= 0) {
                    break;
                }
                try {
                    aVar2 = d.k.a.b.b.c.a.b(new JSONObject(sharedPreferences.getString(valueOf, "")));
                    if (h.a(aVar2)) {
                        com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾳＢ觯즵ﾚＥ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴즄ﾉＮ觲즵\uffdfＢ觯즈ﾑＸ觨즠ﾓＧ觹즥ﾾ［觬짡ﾌ＿觽즳ﾋｫ觽즥ﾶＯ覦짡").intern() + valueOf + m4713("ｧ覼즱ﾞＨ觷즠ﾘＮ角즠ﾒＮ覦").intern() + aVar2.d(), null);
                        q.a(r.m(), m4713("Ｂ觲즲ﾋＪ觰즭ﾠＭ觵즯ﾖＸ觴").intern(), aVar2.g(), aVar2.a(), aVar2.f(), aVar2.b(), a(aVar2, b(valueOf, aVar2.d()), 0), 2, aVar2.l());
                        sharedPreferences.edit().remove(valueOf).apply();
                        j.c.a(aVar2, r.a());
                        com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾳＢ觯즵ﾚＥ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴즄ﾉＮ觲즵\uffdfＢ觯즈ﾑＸ觨즠ﾓＧ觹즥ﾾ［觬짡ﾚＥ觸짡").intern(), null);
                        break;
                    }
                    i2--;
                    if (i2 == 0) {
                        com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾳＢ觯즵ﾚＥ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴즄ﾉＮ觲즵\uffdf＼觴즨ﾓＮ覼즳ﾚ＿觮즸ﾼＤ觩즯ﾋｫ覡짼\uffdfｻ覼").intern(), null);
                        break;
                    }
                    SystemClock.sleep(20000L);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾳＢ觯즵ﾚＥ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴즄ﾉＮ觲즵\uffdf＿觴즳ﾐ＼觽즣ﾓＮ覦짡").intern() + th.getMessage(), null);
                        com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾳＢ觯즵ﾚＥ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴즄ﾉＮ觲즵\uffdfＮ觲즥").intern(), null);
                    } finally {
                        this.f5578b.remove(aVar2.d());
                    }
                }
            }
            com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾳＢ觯즵ﾚＥ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴즄ﾉＮ觲즵\uffdf＼觴즨ﾓＮ覼즤ﾑＯ覼").intern(), null);
        } catch (Throwable th3) {
            th = th3;
            aVar2 = aVar;
        }
        com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾳＢ觯즵ﾚＥ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴즄ﾉＮ觲즵\uffdfＮ觲즥").intern(), null);
    }

    @Override // d.k.a.b.b.b
    public void a(int i2) {
        String str = f5575c;
        com.ss.android.downloadlib.f.g.c(str, m4713("Ｈ觴즤ﾜ＠觙즷ﾚＥ觨즒ﾋＪ觨즴ﾌｫ觱즈ﾌ＇觵즲ﾋＮ觲즨ﾑＬ觕즯ﾌ＿觽즭ﾓ－觵즯ﾖＸ觴짻").intern() + this.f5577a, null);
        if (!this.f5577a) {
            e.c().a(new c(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @x0
    public void a(d.k.a.b.b.c.a aVar, SharedPreferences.Editor editor, String str, int i2) {
        String str2 = f5575c;
        com.ss.android.downloadlib.f.g.c(str2, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ觯즵ﾞＹ觨짡ﾔＮ觥짻").intern() + str, null);
        if (aVar == null || editor == null || TextUtils.isEmpty(str)) {
            String intern = aVar == null ? m4713("Ｅ觩즭ﾓｫ覡짼\uffdfＦ觳즥ﾚＧ").intern() : str;
            String str3 = f5575c;
            com.ss.android.downloadlib.f.g.c(str3, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ").intern() + intern + m4713("ｧ覼즳ﾚ＿觩즳ﾑ").intern(), null);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        String str4 = f5575c;
        com.ss.android.downloadlib.f.g.c(str4, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ觲즮ﾈｱ").intern() + currentTimeMillis + m4713("ｧ覼즥ﾐ＼觲즭ﾐＪ觸짡ﾌ＿觽즵ﾊＸ覦짡").intern() + aVar.c() + m4713("ｧ覼즬ﾐＯ觹즭\uffdf＿觵즬ﾚＸ觨즠ﾒ［覦").intern() + aVar.e() + m4713("ｧ覼즠ﾛＢ觸짻").intern() + aVar.a(), null);
        int c2 = aVar.c();
        if (c2 == 1) {
            com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ觏즕ﾾ？觉즒ﾠ８览즀ﾭ？觃즅ﾰ＜角즍ﾰ＊觘짡ﾌ＿觽즳ﾋ").intern(), null);
            if (currentTimeMillis - aVar.e() >= 259200000) {
                editor.remove(str);
                com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ觏즕ﾾ？觉즒ﾠ８览즀ﾭ？觃즅ﾰ＜角즍ﾰ＊觘짡ﾍＮ觱즮ﾉＮ").intern(), null);
            }
            com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ觏즕ﾾ？觉즒ﾠ８览즀ﾭ？觃즅ﾰ＜角즍ﾰ＊觘짡ﾚＥ觸").intern(), null);
        } else if (c2 == 2) {
            com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ觏즕ﾾ？觉즒ﾠ／觓즖ﾱ＇觓즀ﾻ４觚즈ﾱ＂觏즉\uffdfＸ觨즠ﾍ＿").intern(), null);
            if (currentTimeMillis - aVar.e() >= t.T_MS_WEEK) {
                editor.remove(str);
                com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ觏즕ﾾ？觉즒ﾠ／觓즖ﾱ＇觓즀ﾻ４觚즈ﾱ＂觏즉\uffdfＹ觹즵ﾊＹ觲짡ﾍＤ觱즷ﾚ").intern(), null);
                return;
            }
            String d2 = aVar.d();
            String str5 = f5575c;
            com.ss.android.downloadlib.f.g.c(str5, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ觏즕ﾾ？觉즒ﾠ／觓즖ﾱ＇觓즀ﾻ４觚즈ﾱ＂觏즉\uffdf［觽즢ﾔＪ觻즤ﾱＪ觱즤ￅ").intern() + d2, null);
            if (TextUtils.isEmpty(d2)) {
                editor.remove(str);
                com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ觏즕ﾾ？觉즒ﾠ／觓즖ﾱ＇觓즀ﾻ４觚즈ﾱ＂觏즉\uffdfＹ觳즬ﾉＮ").intern(), null);
            } else if (h.a(aVar)) {
                q.a(r.m(), m4713("Ｂ觲즲ﾋＪ觰즭ﾠＭ觵즯ﾖＸ觴").intern(), aVar.g(), aVar.a(), aVar.f(), aVar.b(), a(aVar, b(String.valueOf(aVar.a()), aVar.d()), i2), 2, aVar.l());
                editor.remove(str);
                j.c.a(aVar, r.a());
                com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ觏즕ﾾ？觉즒ﾠ／觓즖ﾱ＇觓즀ﾻ４觚즈ﾱ＂觏즉\uffdfＢ觯즈ﾑＸ觨즠ﾓＧ觹즥ﾾ［觬").intern(), null);
            }
            com.ss.android.downloadlib.f.g.c(f5575c, m4713("＿觮즸ﾬＮ觲즥ﾾＥ觸즓ﾚＭ觮즤ﾌＣ觝즥ﾺ］觹즯ﾋｫ觏즕ﾾ？觉즒ﾠ／觓즖ﾱ＇觓즀ﾻ４觚즈ﾱ＂觏즉\uffdfＮ觲즥").intern(), null);
        }
    }

    private JSONObject a(@g0 d.k.a.b.b.c.a aVar, int i2, int i3) {
        JSONException e2;
        JSONObject jSONObject = null;
        try {
            JSONObject h2 = aVar.h();
            String intern = m4713("Ｘ觿즤ﾑＮ").intern();
            if (h2 == null) {
                JSONObject jSONObject2 = new JSONObject();
                if (i3 > -1) {
                    try {
                        jSONObject2.putOpt(intern, Integer.valueOf(i3));
                    } catch (JSONException e3) {
                        e2 = e3;
                        jSONObject = jSONObject2;
                        e2.printStackTrace();
                        return jSONObject;
                    }
                }
                jSONObject = jSONObject2;
            } else {
                JSONObject jSONObject3 = new JSONObject(aVar.h().toString());
                if (i3 > -1) {
                    try {
                        jSONObject3.putOpt(intern, Integer.valueOf(i3));
                    } catch (JSONException e4) {
                        e2 = e4;
                        jSONObject = jSONObject3;
                        e2.printStackTrace();
                        return jSONObject;
                    }
                }
                jSONObject = jSONObject3;
            }
            jSONObject.put(m4713("Ｃ觵즫ﾞＨ觷").intern(), i2);
        } catch (JSONException e5) {
            e2 = e5;
        }
        return jSONObject;
    }

    public void a(com.ss.android.downloadlib.b$h.b bVar, String str, String str2) {
        a(new b.C0287b().g(str).n(str2).a(), new c.b().a(true).a(bVar.a()).a(bVar.c()).b(bVar.b()).a());
    }

    public void a(d.k.a.a.a.c.c cVar, d.k.a.a.a.c.d dVar) {
        JSONObject jSONObject;
        long j2;
        String str;
        long j3;
        boolean z;
        String string = r.a().getSharedPreferences(m4713("Ｘ觬즞ﾞＯ觃즥ﾐ＼觲즭ﾐＪ觸즞ﾚ］觹즯ﾋ").intern(), 0).getString(String.valueOf(dVar.b()), "");
        try {
            String h2 = cVar.h();
            String intern = m4713("Ｂ觲즲ﾋＪ觰즭ﾠ＼觵즯ﾛＤ觫즞ﾌＣ觳즶").intern();
            d.k.a.b.b.c.a b2 = !TextUtils.isEmpty(string) ? d.k.a.b.b.c.a.b(new JSONObject(string)) : null;
            String p2 = cVar.p();
            if (TextUtils.isEmpty(h2)) {
                h2 = cVar.a();
            }
            if (TextUtils.isEmpty(p2)) {
                p2 = m4713("Ｈ觰즨ﾜ＠觃즨ﾑＸ觨즠ﾓＧ").intern();
            }
            if (b2 == null) {
                jSONObject = dVar.s();
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                long b3 = dVar.b();
                boolean n2 = dVar.n();
                str = dVar.o();
                j2 = dVar.c();
                z = n2;
                j3 = b3;
            } else {
                jSONObject = b2.h();
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                j3 = b2.a();
                z = b2.g();
                str = b2.f();
                j2 = b2.b();
            }
            jSONObject.put(m4713("＠觹즸ﾠＮ觤즵ﾍＪ觃즢ﾗＮ觿즪ﾠＢ觲즲ﾋＪ觰즭ﾠ＿觽즦").intern(), h2);
            jSONObject.put(m4713("＠觹즸ﾠＮ觤즵ﾍＪ觃즢ﾗＮ觿즪ﾠＢ觲즲ﾋＪ觰즭ﾠＧ觽즣ﾚＧ").intern(), p2);
            q.a(h2, intern, z, j3, str, j2, jSONObject, 1, cVar.z());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(long j2, int i2) {
        d.k.a.b.b.c.a b2;
        try {
            String string = r.a().getSharedPreferences(m4713("Ｘ觬즞ﾞＯ觃즥ﾐ＼觲즭ﾐＪ觸즞ﾚ］觹즯ﾋ").intern(), 0).getString(String.valueOf(j2), "");
            if (!TextUtils.isEmpty(string) && (b2 = d.k.a.b.b.c.a.b(new JSONObject(string))) != null) {
                JSONObject a2 = d.k.a.b.b.c.a.a(b2);
                a2.putOpt(m4713("Ｍ觽즨ﾓ４觯즤ﾜ＾觮즨ﾋＲ").intern(), Integer.valueOf(i2));
                q.a(r.m(), m4713("Ｏ觳즶ﾑＧ觳즠ﾛ４觺즠ﾖＧ觹즥").intern(), b2.g(), j2, b2.f(), b2.b(), a2, 2, b2.l());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}

package com.bytedance.sdk.openadsdk.downloadnew.a;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.ITTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.core.ab;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.downloadnew.core.a;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.bytedance.sdk.openadsdk.utils.g;
import com.bytedance.sdk.openadsdk.utils.j;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.u;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import d.k.a.a.a.c.c;
import d.k.a.a.a.c.d;
import d.k.a.a.a.c.e;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: DMLibManager.java */
/* loaded from: classes.dex */
public class b implements com.bytedance.sdk.openadsdk.downloadnew.core.a, ai.a {

    /* renamed from: a  reason: collision with root package name */
    protected IListenerManager f2994a;

    /* renamed from: c  reason: collision with root package name */
    private WeakReference<Context> f2996c;

    /* renamed from: d  reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.core.e.b f2997d;

    /* renamed from: e  reason: collision with root package name */
    private final k f2998e;

    /* renamed from: f  reason: collision with root package name */
    private String f2999f;

    /* renamed from: g  reason: collision with root package name */
    private int f3000g;

    /* renamed from: h  reason: collision with root package name */
    private d.k.a.a.a.c.b f3001h;

    /* renamed from: i  reason: collision with root package name */
    private c f3002i;

    /* renamed from: j  reason: collision with root package name */
    private d f3003j;
    private boolean n;
    private WeakReference<View> q;
    private HashSet<Integer> s;
    private com.bytedance.sdk.openadsdk.downloadnew.core.c t;
    private String w;

    /* renamed from: k  reason: collision with root package name */
    private final AtomicInteger f3004k = new AtomicInteger(1);
    private final AtomicBoolean l = new AtomicBoolean(false);
    private boolean m = false;
    private final AtomicLong o = new AtomicLong();
    private final AtomicBoolean p = new AtomicBoolean(false);
    private boolean r = false;
    private final ai u = new ai(Looper.getMainLooper(), this);
    private boolean v = true;
    private final e x = new e() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.1
        /* renamed from: ًًًٌٍٍََََُّّْْٖٖٟٜ٘ٞٙٙٔ٘ٗٔ٘ٝ٘ٞٗٗ٘ٛٞ٘ٔٛٔ  reason: not valid java name and contains not printable characters */
        private static int m2005(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1235262974;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًًًٌٍٍٍَِّّْْْٟٖٕٕٙٝ٘ٞٔٔٔٝٗ٘ٛٚٗٗ٘ٝٛٚ  reason: not valid java name and contains not printable characters */
        private static String m2006(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 48609));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 61125));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 57876));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.k.a.a.a.c.e
        public void a() {
            b.this.f3004k.set(1);
            b.b(m2006("붎\ueeab\ue25dﾛ붍\ueea0").intern());
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b.this.a(m2006("붎\ueeab\ue25dﾛ붍\ueea0").intern(), 0L, 0L, null, null);
            } else if (b.this.t != null) {
                b.this.t.onIdle();
            }
        }

        @Override // d.k.a.a.a.c.e
        public void b(d.k.a.a.a.d.e eVar, int i2) {
            b.this.f3004k.set(4);
            b.this.l.set(false);
            b.this.a(eVar.f9666a);
            b.b(m2006("붎\ueeab\ue250ﾐ붖\ueeab\ue278ﾐ부\ueea1\ue244ﾞ붔\ueeb6\ue271ﾛ뷛\ueee5").intern() + eVar.f9668c + m2006("뷍\ueee5").intern() + eVar.f9669d);
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b bVar = b.this;
                bVar.a(m2006("붎\ueeab\ue250ﾐ붖\ueeab\ue278ﾐ부\ueea1\ue244ﾞ붔\ueeb6\ue271ﾛ").intern(), eVar.f9668c, eVar.f9669d, eVar.f9670e, bVar.f2997d.c());
            } else if (b.this.t != null) {
                b.this.t.onDownloadPaused(eVar.f9668c, eVar.f9669d, eVar.f9670e, b.this.f2997d.c());
            }
        }

        @Override // d.k.a.a.a.c.e
        public void c(d.k.a.a.a.d.e eVar) {
            b.this.f3004k.set(6);
            b.this.a(eVar.f9666a);
            b.b(m2006("붎\ueeab\ue250ﾐ붖\ueeab\ue278ﾐ부\ueea1\ue252ﾖ붏\ueeac\ue267ﾗ분\ueea1\ue22e\uffdf").intern() + eVar.f9668c + m2006("뷍\ueee5").intern() + eVar.f9669d);
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b bVar = b.this;
                bVar.a(m2006("붎\ueeab\ue250ﾐ붖\ueeab\ue278ﾐ부\ueea1\ue252ﾖ붏\ueeac\ue267ﾗ분\ueea1").intern(), eVar.f9668c, eVar.f9669d, eVar.f9670e, bVar.f2997d.c());
            } else if (b.this.t != null) {
                b.this.t.onDownloadFinished(eVar.f9668c, eVar.f9670e, b.this.f2997d.c());
            }
        }

        @Override // d.k.a.a.a.c.e
        public void a(@g0 d dVar, @h0 d.k.a.a.a.c.b bVar) {
            b.this.f3004k.set(2);
            b.b(m2006("붎\ueeab\ue250ﾐ붖\ueeab\ue278ﾐ부\ueea1\ue247ﾋ부\ueeb7\ue260ￅ뷁").intern() + dVar.b());
            b.this.a(dVar.b());
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b.this.a(m2006("붎\ueeab\ue25dﾛ붍\ueea0").intern(), 0L, 0L, null, null);
            } else if (b.this.t != null) {
                b.this.t.onIdle();
            }
        }

        @Override // d.k.a.a.a.c.e
        public void b(d.k.a.a.a.d.e eVar) {
            b.this.f3004k.set(7);
            b.this.l.set(true);
            b.this.a(eVar.f9666a);
            b.b(m2006("붎\ueeab\ue25dﾑ붒\ueeb1\ue275ﾓ붍\ueea0\ue270ￅ뷁").intern() + eVar.f9668c + m2006("뷍\ueee5").intern() + eVar.f9669d);
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b bVar = b.this;
                bVar.a(m2006("붎\ueeab\ue25dﾑ붒\ueeb1\ue275ﾓ붍\ueea0\ue270").intern(), eVar.f9668c, eVar.f9669d, eVar.f9670e, bVar.f2997d.c());
            } else if (b.this.t != null) {
                b.this.t.onInstalled(eVar.f9670e, b.this.f2997d.c());
            }
        }

        @Override // d.k.a.a.a.c.e
        public void a(d.k.a.a.a.d.e eVar, int i2) {
            b.this.f3004k.set(3);
            b.this.l.set(false);
            b.this.a(eVar.f9666a);
            b.b(m2006("붎\ueeab\ue250ﾐ붖\ueeab\ue278ﾐ부\ueea1\ue255ﾜ붕\ueeac\ue262ﾚ뷛\ueee5").intern() + eVar.f9668c + m2006("뷍\ueee5").intern() + eVar.f9669d);
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b bVar = b.this;
                bVar.a(m2006("붎\ueeab\ue250ﾐ붖\ueeab\ue278ﾐ부\ueea1\ue255ﾜ붕\ueeac\ue262ﾚ").intern(), eVar.f9668c, eVar.f9669d, eVar.f9670e, bVar.f2997d.c());
            } else if (b.this.t != null) {
                b.this.t.onDownloadActive(eVar.f9668c, eVar.f9669d, eVar.f9670e, b.this.f2997d.c());
            }
        }

        @Override // d.k.a.a.a.c.e
        public void a(d.k.a.a.a.d.e eVar) {
            b.this.f3004k.set(5);
            b.this.a(eVar.f9666a);
            b.b(m2006("붎\ueeab\ue250ﾐ붖\ueeab\ue278ﾐ부\ueea1\ue252ﾞ불\ueea9\ue271ﾛ뷛\ueee5").intern() + eVar.f9668c + m2006("뷍\ueee5").intern() + eVar.f9669d);
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                b bVar = b.this;
                bVar.a(m2006("붎\ueeab\ue250ﾐ붖\ueeab\ue278ﾐ부\ueea1\ue252ﾞ불\ueea9\ue271ﾛ").intern(), eVar.f9668c, eVar.f9669d, eVar.f9670e, bVar.f2997d.c());
            } else if (b.this.t != null) {
                b.this.t.onDownloadFailed(eVar.f9668c, eVar.f9669d, eVar.f9670e, b.this.f2997d.c());
            }
        }
    };

    /* renamed from: b  reason: collision with root package name */
    protected ExecutorService f2995b = Executors.newSingleThreadExecutor();
    private a y = new a();
    private List<ITTAppDownloadListener> z = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DMLibManager.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        String f3013a;

        /* renamed from: b  reason: collision with root package name */
        long f3014b;

        /* renamed from: c  reason: collision with root package name */
        long f3015c;

        /* renamed from: d  reason: collision with root package name */
        String f3016d;

        /* renamed from: e  reason: collision with root package name */
        String f3017e;

        public a() {
        }

        /* renamed from: ًًًٌٌٍَََُُُِِِّّْْْٖٖٜٕٜٖٕٖٕٜٟٖٙٙٓ٘٘ٔٞٝ  reason: not valid java name and contains not printable characters */
        private static String m2019(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39201));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 39936));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28029));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًٌََُِِِّّْْْٖٖٖٕٟٜٟٞ٘٘ٙٛٚٚٗٓٙٛ٘ٓٗٗ٘  reason: not valid java name and contains not printable characters */
        private static int m2020(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1014481027;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        public void a(String str) {
            this.f3013a = str;
        }

        public void b(long j2) {
            this.f3015c = j2;
        }

        public void c(String str) {
            this.f3017e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b.this.l().executeAppDownloadCallback(b.this.w, this.f3013a, this.f3014b, this.f3015c, this.f3016d, this.f3017e);
            } catch (Throwable th) {
                s.c(m2019("饥鱍洱ﾖ饃鱍洜ﾑ饀鱧洘ﾍ").intern(), m2019("饄鱸洘ﾜ饔鱴洘ﾭ饄鱷洜ﾍ饅鱖洔ﾛ饄鱯派ﾞ饍鱬洟ﾞ饂鱫浝ﾚ饙鱥洞ﾊ饕鱥浝ﾋ饉鱲洒ﾈ餁鱅洅ﾜ饄鱰洉ﾖ饎鱮浝ￅ餁").intern(), th);
            }
        }

        public a(String str, long j2, long j3, String str2, String str3) {
            this.f3013a = str;
            this.f3014b = j2;
            this.f3015c = j3;
            this.f3016d = str2;
            this.f3017e = str3;
        }

        public void a(long j2) {
            this.f3014b = j2;
        }

        public void b(String str) {
            this.f3016d = str;
        }
    }

    public b(Context context, k kVar, String str) {
        this.f3000g = -1;
        this.f2996c = new WeakReference<>(context);
        this.f2998e = kVar;
        this.f2997d = kVar.H();
        this.f2999f = str;
        this.f3000g = af.c(kVar.J());
        this.w = j.a(this.f2998e.hashCode() + this.f2998e.X().toString());
        b("====tag===" + str);
        if (this.f2997d == null) {
            s.e("DMLibManager", "download create error: not a App type Ad!");
            return;
        }
        if (n.a() == null) {
            n.a(context);
        }
        this.t = new com.bytedance.sdk.openadsdk.downloadnew.core.c();
        this.f3003j = com.bytedance.sdk.openadsdk.downloadnew.a.b.b.a(this.f2999f, this.f2998e, null).a();
        this.f3001h = com.bytedance.sdk.openadsdk.downloadnew.a.b.b.a(this.f2998e).a();
        this.f3002i = com.bytedance.sdk.openadsdk.downloadnew.a.b.b.a(this.f2998e, this.f2999f).a();
        a();
    }

    private void n() {
    }

    private void o() {
        b("tryReleaseResource==");
        WeakReference<Context> weakReference = this.f2996c;
        if (weakReference == null) {
            b("tryReleaseResource==  mContext is null");
            return;
        }
        Activity activity = weakReference.get() instanceof Activity ? (Activity) this.f2996c.get() : null;
        if (activity == null) {
            b("tryReleaseResource==  activity is null");
        } else if (h.b().a(activity)) {
            b("tryReleaseResource==  isActivityAlive is true");
        } else {
            w();
        }
    }

    private synchronized void p() {
        b("unbindDownload==" + this.p.get());
        if (this.f2997d != null) {
            if (this.p.get()) {
                this.p.set(false);
                d.c().a(this.f3003j.a(), hashCode());
            }
            o();
        }
    }

    private synchronized void q() {
        b("bindDownload==" + this.p.get());
        if (this.f2997d != null) {
            this.p.get();
            this.p.set(true);
            d.c().a(s(), hashCode(), this.x, this.f3003j);
        }
    }

    private boolean r() {
        if (this.f2997d == null || !i()) {
            return false;
        }
        boolean a2 = a(s(), this.f2997d.a());
        if (a2) {
            Message obtain = Message.obtain();
            obtain.what = 9;
            this.u.sendMessageDelayed(obtain, 3000L);
        } else {
            d(false);
        }
        return a2;
    }

    private Context s() {
        WeakReference<Context> weakReference = this.f2996c;
        return (weakReference == null || weakReference.get() == null) ? n.a() : this.f2996c.get();
    }

    private void t() {
        String str;
        Context context;
        String a2 = z.a(s(), "tt_confirm_download");
        com.bytedance.sdk.openadsdk.core.e.b bVar = this.f2997d;
        boolean z = false;
        if (bVar != null && !TextUtils.isEmpty(bVar.c())) {
            a2 = String.format(z.a(s(), "tt_confirm_download_have_app_name"), this.f2997d.c());
        }
        String a3 = z.a(s(), "tt_tip");
        if (s() != null && (s() instanceof Activity)) {
            Activity activity = (Activity) s();
            if (Build.VERSION.SDK_INT < 17) {
                z = activity.isFinishing();
            } else if (activity.isDestroyed() || activity.isFinishing()) {
                z = true;
            }
        }
        if (s() == null || !(s() instanceof Activity) || z) {
            a(a3, a2);
            return;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            context = s();
            str = "Theme.Dialog.TTDownload";
        } else {
            context = s();
            str = "Theme.Dialog.TTDownloadOld";
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(s(), z.g(context, str));
        builder.setTitle(a3).setMessage(a2).setPositiveButton(z.a(s(), "tt_label_ok"), new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.4
            /* renamed from: ًًٌٌٍٍَُُُُِِْْْٜٕٟٕٟٜٞٚٛ٘ٙٛٝٔٙٓٛٞٙٞ٘ٗ٘ٛ  reason: not valid java name and contains not printable characters */
            private static String m2011(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 15090));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 59075));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 45062));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌٌٌٌٍٍُّّّْْْْْٖٕٖٟٖٜٜٖٓٗٚٝٝٞٚ٘ٛٚٚ٘ٚٗ  reason: not valid java name and contains not printable characters */
            private static int m2012(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1339238373;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                b.this.u();
            }
        }).setNegativeButton(z.a(s(), "tt_label_cancel"), new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.3
            /* renamed from: ًًًًًٌََّْْٟٜٟٖٟٕٕٕٕٖٔٞ٘ٙٗٙ٘٘٘ٙٓٔٙٓٚٝٓٔ٘  reason: not valid java name and contains not printable characters */
            private static String m2009(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 46472));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 65367));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 39197));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٍٍُّّّْْٕٟٕٖٙ٘ٚٛٚٔٔٝٝٝٞٙٝٗٝ٘ٔٗٗٝٙٙ٘ٔ  reason: not valid java name and contains not printable characters */
            private static int m2010(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-2102513748);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.2
            /* renamed from: ًًًٌٍٍُُُُُِِّْٜٖٕٖٜٟٗٓٞ٘ٚٛٛٙٞٔ٘ٛ٘ٓٙٗٓٝٓ  reason: not valid java name and contains not printable characters */
            private static int m2007(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-639893048);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٌٌٌٌَََُُِِِّّْْْْْٖٕٜٜٟٛ٘ٓٓٞ٘ٚ٘ٗ٘ٙٛٚٗ  reason: not valid java name and contains not printable characters */
            private static String m2008(String str2) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str2.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 19025));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 46976));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 17134));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        v();
        this.l.set(true);
    }

    private void v() {
        f();
    }

    private void w() {
        s.e("DMLibManager", hashCode() + "unregisterMultiProcessListener, mMetaMd5:" + this.w);
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.7
                /* renamed from: ًًًٌٌٌٌٌٍٍَِّّٖٜٕٕٕٜٕٜٜٟٜٖٟٙٙٔٙٚٔٞٝٔٗ٘ٞٔ  reason: not valid java name and contains not printable characters */
                private static int m2017(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-1283383872);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌََََُِِّّّْٖٟٜٕٜٟٟٚٙٙٗٞٛٛٛٛٙٓٛٚٙٔٔٛ٘٘  reason: not valid java name and contains not printable characters */
                private static String m2018(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 50951));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 4006));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 21105));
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
                    IListenerManager asInterface = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a()).a(3));
                    try {
                        String intern = m2018("읃\u0feb刽ﾖ읥\u0feb刐ﾑ읦࿁刔ﾍ").intern();
                        s.e(intern, m2018("읲࿈刃ﾚ읠࿏刂ﾋ읢࿔刼ﾊ읫࿒刘ﾯ익࿉划ﾚ이࿕刽ﾖ이࿒刔ﾑ읢࿔剝\uffdf읪\u0ff2別ﾾ읷࿖刵ﾐ읰࿈初ﾐ읦࿂刽ﾖ이࿒刔ﾑ읢࿔刽ﾖ이࿒剑ﾌ읮\u0fdc刔ￅ").intern() + b.this.z.size());
                        if (asInterface != null && b.this.z.size() > 0) {
                            for (ITTAppDownloadListener iTTAppDownloadListener : b.this.z) {
                                asInterface.unregisterTTAppDownloadListener(b.this.w, iTTAppDownloadListener);
                            }
                            b.this.z.clear();
                        }
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
            }).start();
        }
    }

    private void x() {
        com.bytedance.sdk.openadsdk.core.e.b bVar = this.f2997d;
        if (bVar != null && bVar.b() != null) {
            j();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void h() {
        if (s() != null && this.f2997d != null) {
            if (m()) {
                this.l.set(true);
            } else if (!k()) {
                if (r()) {
                    this.l.set(true);
                } else if (b(this.v)) {
                    this.l.set(true);
                } else {
                    x();
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean i() {
        k kVar = this.f2998e;
        return (kVar == null || kVar.s() == null || this.f2997d == null || this.f2998e.s().b() != 3 || this.f2997d.a() == null) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean j() {
        if (this.f3004k.get() == 1) {
            int c2 = u.c(s());
            if (c2 == 0) {
                Toast.makeText(s(), z.b(s(), "tt_no_network"), 0).show();
                return true;
            } else if (a(c2)) {
                t();
                return true;
            } else {
                u();
                return true;
            }
        } else {
            f();
            if (this.f3004k.get() == 3 || this.f3004k.get() == 4) {
                this.l.set(false);
            } else if (this.f3004k.get() == 6) {
                this.l.set(true);
            }
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean k() {
        com.bytedance.sdk.openadsdk.core.e.b bVar = this.f2997d;
        boolean z = false;
        if (bVar == null) {
            return false;
        }
        String d2 = bVar.d();
        if (!TextUtils.isEmpty(d2) && c(s(), d2)) {
            z = true;
            this.l.set(true);
            if (!a(this.f2999f, "click_open", this.f2998e)) {
                com.bytedance.sdk.openadsdk.c.d.q(s(), this.f2998e, this.f2999f, af.f(this.f2998e), null);
            }
        }
        return z;
    }

    protected IListenerManager l() {
        if (this.f2994a == null) {
            this.f2994a = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a()).a(3));
        }
        return this.f2994a;
    }

    public boolean m() {
        if (this.f2998e.I() != null) {
            String a2 = this.f2998e.I().a();
            if (!TextUtils.isEmpty(a2)) {
                Uri parse = Uri.parse(a2);
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(parse);
                if (af.a(s(), intent)) {
                    if (!(s() instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    try {
                        s().startActivity(intent);
                        if (!a(this.f2999f, "open_url_app", this.f2998e)) {
                            com.bytedance.sdk.openadsdk.c.d.p(s(), this.f2998e, this.f2999f, "open_url_app", null);
                        }
                        com.bytedance.sdk.openadsdk.c.k.a().a(this.f2998e, this.f2999f);
                        return true;
                    } catch (Throwable unused) {
                        if (this.f2998e.y() != null) {
                            ab.a(s(), this.f2998e.y(), this.f2998e, af.a(this.f2999f), this.f2999f, true);
                        }
                        return false;
                    }
                }
            }
            if (!(this.f3004k.get() == 4 || this.f3004k.get() == 3 || (this.m && !this.l.get()))) {
                this.m = true;
                if (!a(this.f2999f, "open_fallback_url", this.f2998e)) {
                    com.bytedance.sdk.openadsdk.c.d.p(s(), this.f2998e, this.f2999f, "open_fallback_url", null);
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
        s.b("DMLibManager", str);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void c() {
        this.n = false;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void d() {
        com.bytedance.sdk.openadsdk.downloadnew.core.c cVar = this.t;
        if (cVar != null) {
            cVar.a();
        }
        p();
        HashSet<Integer> hashSet = this.s;
        if (hashSet != null) {
            Iterator<Integer> it = hashSet.iterator();
            while (it.hasNext()) {
                d.a(it.next().intValue());
                it.remove();
            }
        }
        WeakReference<Context> weakReference = this.f2996c;
        if (weakReference != null) {
            weakReference.clear();
            this.f2996c = null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean e() {
        return this.l.get();
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void f() {
        if (s() != null && this.f2997d != null) {
            TTCustomController c2 = h.b().c();
            if (c2 != null && !c2.isCanUseWriteExternal()) {
                try {
                    String str = d.f3028a;
                    String absolutePath = Environment.getDataDirectory().getAbsolutePath();
                    if (str != null) {
                        if (!str.startsWith(absolutePath)) {
                            return;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            if (this.f2998e.m() || !d.a(s(), this.f2997d.b())) {
                b("changeDownloadStatus, the current status is1: " + this.f3004k);
                d.c().a(this.f2997d.b(), this.f3003j.b(), 2, this.f3002i, this.f3001h);
                b("changeDownloadStatus, the current status is2: " + this.f3004k);
                return;
            }
            b("changeDownloadStatus, not support pause/continue function");
            Toast.makeText(s(), "应用正在下载...", 0).show();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void g() {
        b(0L);
    }

    private void e(boolean z) {
        if (z) {
            com.bytedance.sdk.openadsdk.c.d.b(s(), this.f2998e, this.f2999f, "open_market_suc");
        } else {
            com.bytedance.sdk.openadsdk.c.d.b(s(), this.f2998e, this.f2999f, "open_market_fail");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void b() {
        if (n.a() == null) {
            n.a(s());
        }
        this.n = true;
        q();
    }

    public void c(boolean z) {
        this.r = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, long j2, long j3, String str2, String str3) {
        a aVar = this.y;
        if (aVar == null) {
            this.y = new a(str, j2, j3, str2, str3);
        } else {
            aVar.a(str);
            this.y.a(j2);
            this.y.b(j3);
            this.y.b(str2);
            this.y.c(str3);
        }
        this.f2995b.execute(this.y);
    }

    public boolean c(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                if (af.c(context, str)) {
                    try {
                        Intent b2 = af.b(context, str);
                        if (b2 == null) {
                            return false;
                        }
                        b2.putExtra("START_ONLY_FOR_ANDROID", true);
                        context.startActivity(b2);
                        return true;
                    } catch (Exception unused) {
                        if (this.f2998e.y() != null) {
                            ab.a(s(), this.f2998e.y(), this.f2998e, af.a(this.f2999f), this.f2999f, true);
                        }
                        return true;
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        return false;
    }

    public void b(long j2) {
        if (this.f2997d != null) {
            this.p.set(false);
            d.c().a(this.f3003j.a(), true);
            q();
        }
    }

    public static boolean b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str) || !str.contains("market")) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(parse);
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a() {
        q();
        n();
    }

    private void d(boolean z) {
        if (z) {
            com.bytedance.sdk.openadsdk.c.d.a(s(), this.f2998e, this.f2999f, "quickapp_success");
        } else {
            com.bytedance.sdk.openadsdk.c.d.a(s(), this.f2998e, this.f2999f, "quickapp_fail");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(@g0 Activity activity) {
        s.e("DMLibManager", "setActivity==activity:" + activity.getLocalClassName());
        if (activity != null) {
            this.f2996c = new WeakReference<>(activity);
            q();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(View view) {
        if (view != null) {
            this.q = new WeakReference<>(view);
        }
    }

    public void a(long j2) {
        this.o.set(j2);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean b(boolean z) {
        this.v = z;
        k kVar = this.f2998e;
        if (kVar == null || TextUtils.isEmpty(kVar.S())) {
            return false;
        }
        boolean b2 = b(s(), this.f2998e.S());
        com.bytedance.sdk.openadsdk.c.d.b(s(), this.f2998e, this.f2999f, "open_market_url");
        if (b2) {
            Message obtain = Message.obtain();
            obtain.what = 10;
            this.u.sendMessageDelayed(obtain, 3000L);
        } else {
            e(false);
        }
        return b2;
    }

    public static boolean a(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(parse);
            intent.addFlags(268435456);
            intent.putExtra("open_url", str);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public boolean a(boolean z) {
        this.v = z;
        return r();
    }

    private void b(final TTAppDownloadListener tTAppDownloadListener) {
        s.e("DMLibManager", hashCode() + "registerMultiProcessListener, mMetaMd5:" + this.w);
        if (com.bytedance.sdk.openadsdk.multipro.b.b() && tTAppDownloadListener != null) {
            new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.6
                /* renamed from: ٌٌٌٍٍَََِِِّّّْْٖٟٖٕٟٜٜٞٚ٘ٙ٘ٓٓٞٞٚٚٗٙٙٚٔٛ  reason: not valid java name and contains not printable characters */
                private static int m2015(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1361439520;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ٌٌٍُُُُُِّْٜٜٖٜٜٜٟٜٕٜٟ٘ٓٝٙٝٞٞٝٞٔٗٛٙٛٞٝ٘ٚ  reason: not valid java name and contains not printable characters */
                private static String m2016(String str) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 41700));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 38786));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 26283));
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
                    com.bytedance.sdk.openadsdk.multipro.aidl.a a2 = com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a());
                    com.bytedance.sdk.openadsdk.multipro.aidl.b.e eVar = new com.bytedance.sdk.openadsdk.multipro.aidl.b.e(tTAppDownloadListener);
                    IListenerManager asInterface = IListenerManager.Stub.asInterface(a2.a(3));
                    if (asInterface != null) {
                        try {
                            asInterface.registerTTAppDownloadListener(b.this.w, eVar);
                            b.this.z.add(eVar);
                            String intern = m2016("ꊠ韏曧ﾖꊆ韏曊ﾑꊅ韥曎ﾍ").intern();
                            s.e(intern, m2016("ꊖ韧曌ﾖꊗ韶曎ﾍꊩ韷曇ﾋꊍ韒曙ﾐꊇ韧曘ﾌꊨ韫曘ﾋꊁ韬曎ﾍꋈ鞢曆ﾫꊰ韃曛ﾏꊠ韭曜ﾑꊈ韭曊ﾛꊨ韫曘ﾋꊁ韬曎ﾍꊨ韫曘ﾋꋄ韱曂ﾅꊁ鞸").intern() + b.this.z.size());
                        } catch (RemoteException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            }).start();
        }
    }

    private boolean a(int i2) {
        int b2 = n.h().b();
        if (b2 == -1) {
            return !h.b().b(i2);
        }
        if (b2 == 0) {
            return false;
        }
        if (b2 != 2) {
            if (b2 != 3) {
                if (h.b().b(i2)) {
                    return false;
                }
                int i3 = 104857600;
                com.bytedance.sdk.openadsdk.core.e.b bVar = this.f2997d;
                if (bVar != null && bVar.g() > 0) {
                    i3 = this.f2997d.g();
                }
                if (i3 <= n.h().c()) {
                    return false;
                }
            }
        } else if (i2 == 4) {
            return false;
        }
        return true;
    }

    private void a(String str, String str2) {
        com.bytedance.sdk.openadsdk.core.e.b bVar;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (bVar = this.f2997d) != null) {
            g.a(bVar.b(), str, str2, new g.a() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.b.5
                /* renamed from: ًًًٌٌٌََُِِِِّّّّْْْٕٟٖٖٜٕٞ٘ٓٙ٘ٝ٘ٓٛٓٔٗٞٔ  reason: not valid java name and contains not printable characters */
                private static String m2013(String str3) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str3.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 42332));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 20222));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 45671));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                /* renamed from: ٍَُُُُِِّّْْْٟٜٕٜٕٜٜٟٕٕٟٞٓٛٙٚٝٙٞٛٓٞٔ٘ٚٙٚ  reason: not valid java name and contains not printable characters */
                private static int m2014(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ (-2124647378);
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.g.a
                public void a() {
                    b.this.u();
                }

                @Override // com.bytedance.sdk.openadsdk.utils.g.a
                public void b() {
                }

                @Override // com.bytedance.sdk.openadsdk.utils.g.a
                public void c() {
                }
            });
        }
    }

    private boolean a(String str, String str2, k kVar) {
        return d.a(str, str2, kVar, 1);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(TTAppDownloadListener tTAppDownloadListener) {
        a(tTAppDownloadListener, true);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(TTAppDownloadListener tTAppDownloadListener, boolean z) {
        if (tTAppDownloadListener != null) {
            com.bytedance.sdk.openadsdk.downloadnew.core.c cVar = this.t;
            if (cVar != null) {
                cVar.a(tTAppDownloadListener);
            }
            if (z) {
                b(tTAppDownloadListener);
            }
            p();
            q();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.core.a
    public void a(int i2, a.AbstractC0070a aVar) {
        if (this.s == null) {
            this.s = new HashSet<>();
        }
        this.s.add(Integer.valueOf(i2));
        d.a(i2, aVar);
    }

    @Override // com.bytedance.sdk.openadsdk.utils.ai.a
    public void a(Message message) {
        int i2 = message.what;
        if (i2 != 9) {
            if (i2 == 10) {
                if (h.b() == null || h.b().a()) {
                    e(true);
                    return;
                }
                e(false);
                if (this.v) {
                    x();
                }
            }
        } else if (h.b() == null || h.b().a()) {
            d(true);
        } else {
            d(false);
            boolean z = this.v;
            if (z && !b(z)) {
                x();
            }
        }
    }
}

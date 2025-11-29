package tencent.p740x3;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import java.lang.reflect.InvocationTargetException;
import java.util.Scanner;
import java.util.concurrent.Executors;
import tencent.p676v1.C5708a;
import tencent.p740x3.C6615v;

/* renamed from: tencent.x3.w */
/* loaded from: classes.dex */
public class C6629w extends C6423g7<C6615v> {

    /* renamed from: z */
    public static final /* synthetic */ int f24766z = 0;

    /* renamed from: j */
    public boolean f24767j;

    /* renamed from: k */
    public boolean f24768k;

    /* renamed from: m */
    public C6615v.EnumC6616a f24770m;

    /* renamed from: u */
    public C6499m7 f24778u;

    /* renamed from: v */
    public BroadcastReceiver f24779v;

    /* renamed from: w */
    public ConnectivityManager.NetworkCallback f24780w;

    /* renamed from: x */
    public PhoneStateListener f24781x;

    /* renamed from: l */
    public boolean f24769l = false;

    /* renamed from: n */
    public String f24771n = null;

    /* renamed from: o */
    public String f24772o = null;

    /* renamed from: p */
    public String f24773p = null;

    /* renamed from: q */
    public String f24774q = null;

    /* renamed from: r */
    public String f24775r = null;

    /* renamed from: s */
    public String f24776s = null;

    /* renamed from: t */
    public int f24777t = -1;

    /* renamed from: y */
    public AbstractC6480k7<C6519n7> f24782y = new C6630a();

    /* renamed from: tencent.x3.w$a */
    /* loaded from: classes.dex */
    public class C6630a implements AbstractC6480k7<C6519n7> {
        public C6630a() {
        }

        @Override // tencent.p740x3.AbstractC6480k7
        /* renamed from: a */
        public final void mo1472a(C6519n7 n7Var) {
            if (n7Var.f24475b == EnumC6489l7.FOREGROUND) {
                C6629w wVar = C6629w.this;
                wVar.mo1542e(new C6358c0(wVar));
            }
        }
    }

    /* renamed from: tencent.x3.w$b */
    /* loaded from: classes.dex */
    public class C6631b extends AbstractRunnableC6484l2 {

        /* renamed from: a */
        public final /* synthetic */ SignalStrength f24784a;

        public C6631b(SignalStrength signalStrength) {
            this.f24784a = signalStrength;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(14:2|(3:81|4|(11:6|8|87|9|(1:11)(2:(1:13)|14)|15|(1:17)(4:18|(3:85|20|(2:21|(2:23|(2:89|25))))|83|26)|61|(1:75)|76|77))|7|8|87|9|(0)(0)|15|(0)(0)|61|(1:63)|75|76|77) */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x0105, code lost:
            if (r8 < r1) goto L56;
         */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0041 A[Catch: SecurityException -> 0x004d, TryCatch #3 {SecurityException -> 0x004d, blocks: (B:9:0x0037, B:11:0x0041, B:13:0x0048), top: B:87:0x0037 }] */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004d -> B:15:0x004e). Please submit an issue!!! */
        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void mo1479a() {
            /*
                Method dump skipped, instructions count: 343
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p740x3.C6629w.C6631b.mo1479a():void");
        }
    }

    /* renamed from: tencent.x3.w$c */
    /* loaded from: classes.dex */
    public class C6632c extends AbstractRunnableC6484l2 {
        public C6632c() {
        }

        @Override // tencent.p740x3.AbstractRunnableC6484l2
        /* renamed from: a */
        public final void mo1479a() {
            C6629w wVar = C6629w.this;
            wVar.f24768k = wVar.m1503m();
            C6629w wVar2 = C6629w.this;
            wVar2.f24770m = wVar2.m1501o();
            C6629w wVar3 = C6629w.this;
            wVar3.mo1542e(new C6452i7(wVar3, new C6615v(wVar3.f24770m, wVar3.f24768k, wVar3.f24771n, wVar3.f24772o, wVar3.f24773p, wVar3.f24774q, wVar3.f24775r, wVar3.f24776s, wVar3.f24777t)));
        }
    }

    public C6629w(C6499m7 m7Var) {
        super("NetworkProvider");
        if (C5708a.m2879o("android.permission.ACCESS_NETWORK_STATE")) {
            synchronized (this) {
                if (!this.f24767j) {
                    this.f24768k = m1503m();
                    this.f24770m = m1501o();
                    if (Build.VERSION.SDK_INT >= 29) {
                        mo1542e(new C6334a0(this));
                    } else {
                        Context context = C6431h0.f24264a;
                        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
                        if (this.f24779v == null) {
                            this.f24779v = new C6653y(this);
                        }
                        context.registerReceiver(this.f24779v, intentFilter);
                    }
                    Executors.newSingleThreadExecutor().execute(new C6345b0(this));
                    this.f24767j = true;
                }
            }
            this.f24778u = m7Var;
            m7Var.mo1506j(this.f24782y);
            return;
        }
        this.f24768k = true;
        this.f24770m = C6615v.EnumC6616a.NONE_OR_UNKNOWN;
    }

    /* renamed from: k */
    public static int m1505k(SignalStrength signalStrength, String str, String str2, int i) {
        int i2;
        int i3 = Integer.MAX_VALUE;
        try {
            i2 = ((Integer) signalStrength.getClass().getMethod(str, new Class[0]).invoke(signalStrength, new Object[0])).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            i2 = Integer.MAX_VALUE;
        }
        if (i2 == Integer.MAX_VALUE) {
            String signalStrength2 = signalStrength.toString();
            int indexOf = signalStrength2.indexOf(str2 + "=");
            if (indexOf != -1) {
                Scanner scanner = new Scanner(signalStrength2.substring(str2.length() + indexOf + 1));
                if (scanner.hasNextInt() && (i2 = scanner.nextInt()) == 99) {
                    i2 = Integer.MAX_VALUE;
                }
            }
        }
        if (i2 != Integer.MAX_VALUE) {
            return i2;
        }
        String[] split = signalStrength.toString().split(" ");
        if (split.length <= i) {
            return i2;
        }
        try {
            int parseInt = Integer.parseInt(split[i]);
            if (parseInt != 99) {
                i3 = parseInt;
            }
            return i3;
        } catch (NumberFormatException unused2) {
            return i2;
        }
    }

    /* renamed from: n */
    public static ConnectivityManager m1502n() {
        return (ConnectivityManager) C6431h0.f24264a.getSystemService("connectivity");
    }

    @Override // tencent.p740x3.C6423g7
    /* renamed from: j */
    public void mo1506j(AbstractC6480k7<C6615v> k7Var) {
        super.mo1506j(k7Var);
        mo1542e(new C6632c());
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: m */
    public final boolean m1503m() {
        if (!C5708a.m2879o("android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        ConnectivityManager n = m1502n();
        if (n == null) {
            return false;
        }
        try {
            return m1500p(n) != C6615v.EnumC6616a.NONE_OR_UNKNOWN;
        } catch (Throwable th) {
            th.toString();
            return false;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: o */
    public C6615v.EnumC6616a m1501o() {
        ConnectivityManager n;
        C6615v.EnumC6616a aVar = C6615v.EnumC6616a.NONE_OR_UNKNOWN;
        if (!C5708a.m2879o("android.permission.ACCESS_NETWORK_STATE") || (n = m1502n()) == null) {
            return aVar;
        }
        try {
            return m1500p(n);
        } catch (Throwable th) {
            th.toString();
            return aVar;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: p */
    public C6615v.EnumC6616a m1500p(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        C6615v.EnumC6616a aVar = C6615v.EnumC6616a.NONE_OR_UNKNOWN;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return aVar;
        }
        if (networkCapabilities.hasTransport(1)) {
            return C6615v.EnumC6616a.WIFI;
        }
        if (networkCapabilities.hasTransport(0)) {
            return C6615v.EnumC6616a.CELL;
        }
        return C6615v.EnumC6616a.NETWORK_AVAILABLE;
    }
}

package com.ss.android.socialbase.downloader.impls;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.SparseArray;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.IndependentProcessDownloadService;
import com.ss.android.socialbase.downloader.downloader.a;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.downloader.c;
import com.ss.android.socialbase.downloader.downloader.j;
import com.ss.android.socialbase.downloader.downloader.o;
import com.ss.android.socialbase.downloader.f.d;
import d.k.a.d.a.i.e;

/* compiled from: IndependentDownloadServiceHandler.java */
/* loaded from: classes.dex */
public class n extends a implements ServiceConnection {

    /* renamed from: h  reason: collision with root package name */
    private static final String f6026h = n.class.getSimpleName();

    /* renamed from: e  reason: collision with root package name */
    private j f6027e;

    /* renamed from: f  reason: collision with root package name */
    private o f6028f;

    /* renamed from: g  reason: collision with root package name */
    private int f6029g = -1;

    /* renamed from: ًًٌٌٍََُُُُُِّّْٜٜٕٟٕٛٞٗٞٚ٘ٓٚٓ٘ٝ٘ٔٗٝٔ٘ٝٞ  reason: not valid java name and contains not printable characters */
    private static int m5128(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1344551005);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍَُُُُِّّّْْٜٖٖٟٖٟٜٛٔٛٓ٘ٗٔٔٞٚٞٗٛٚٛ٘ٔٝ  reason: not valid java name and contains not printable characters */
    private static String m5129(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14916));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57893));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13409));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a
    public void a(Context context, ServiceConnection serviceConnection) {
        try {
            d.k.a.d.a.e.a.b(f6026h, m5129("㨦\ue24c㐏ﾛ㨗\ue240㐓ﾉ㨭\ue246㐄").intern());
            Intent intent = new Intent(context, IndependentProcessDownloadService.class);
            if (serviceConnection != null) {
                context.bindService(intent, serviceConnection, 1);
            }
            context.startService(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public void b(d dVar) {
        if (dVar != null) {
            c.c().a(dVar.o(), true);
            a t = b.t();
            if (t != null) {
                t.a(dVar);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public void c() {
        if (this.f6027e == null) {
            a(b.y(), this);
        }
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        this.f6027e = null;
        o oVar = this.f6028f;
        if (oVar != null) {
            oVar.g();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        d.k.a.d.a.e.a.b(f6026h, m5129("㨫\ue24b㐲ﾚ㨶\ue253㐈ﾜ㨡\ue266㐎ﾑ㨪\ue240㐂ﾋ㨡\ue241㑁ﾶ㨆\ue24c㐏ﾛ㨡\ue257").intern());
        this.f6027e = j.a.a(iBinder);
        o oVar = this.f6028f;
        if (oVar != null) {
            oVar.a(iBinder);
        }
        String str = f6026h;
        StringBuilder sb = new StringBuilder();
        sb.append(m5129("㨫\ue24b㐲ﾚ㨶\ue253㐈ﾜ㨡\ue266㐎ﾑ㨪\ue240㐂ﾋ㨡\ue241㑁ﾞ㨭\ue241㐍ﾬ㨡\ue257㐗ﾖ㨧\ue240㑀ￂ㨪\ue250㐍ﾓ").intern());
        sb.append(this.f6027e != null);
        sb.append(m5129("㩤\ue255㐄ﾑ㨠\ue24c㐏ﾘ㨐\ue244㐒ﾔ㨷\ue20b㐒ﾖ㨾\ue240㑛").intern());
        sb.append(this.f5861b.size());
        d.k.a.d.a.e.a.b(str, sb.toString());
        if (this.f6027e != null) {
            c.c().a();
            this.f5862c = true;
            int i2 = this.f6029g;
            if (i2 != -1) {
                try {
                    this.f6027e.w(i2);
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
            synchronized (this.f5861b) {
                if (this.f6027e != null) {
                    SparseArray<d> clone = this.f5861b.clone();
                    this.f5861b.clear();
                    for (int i3 = 0; i3 < clone.size(); i3++) {
                        d dVar = clone.get(clone.keyAt(i3));
                        if (dVar != null) {
                            try {
                                this.f6027e.a(e.a(dVar));
                            } catch (RemoteException e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        d.k.a.d.a.e.a.b(f6026h, m5129("㨫\ue24b㐲ﾚ㨶\ue253㐈ﾜ㨡\ue261㐈ﾌ㨧\ue24a㐏ﾑ㨡\ue246㐕ﾚ㨠").intern());
        this.f6027e = null;
        this.f5862c = false;
        o oVar = this.f6028f;
        if (oVar != null) {
            oVar.g();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public IBinder a(Intent intent) {
        d.k.a.d.a.e.a.b(f6026h, m5129("㨫\ue24b㐣ﾖ㨪\ue241㑁ﾶ㨪\ue241㐄ﾏ㨡\ue24b㐅ﾚ㨪\ue251㐥ﾐ㨳\ue24b㐍ﾐ㨥\ue241㐣ﾖ㨪\ue241㐄ﾍ").intern());
        return new m();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public void a(d dVar) {
        if (dVar != null) {
            String str = f6026h;
            StringBuilder sb = new StringBuilder();
            sb.append(m5129("㨰\ue257㐘ﾻ㨫\ue252㐏ﾓ㨫\ue244㐅\uffdf㨥\ue24c㐅ﾓ㨗\ue240㐓ﾉ㨭\ue246㐄\uffdf㩹\ue218㑁ﾑ㨱\ue249㐍ￅ").intern());
            sb.append(this.f6027e == null);
            d.k.a.d.a.e.a.b(str, sb.toString());
            if (this.f6027e == null) {
                c(dVar);
                a(b.y(), this);
                return;
            }
            if (this.f5861b.get(dVar.o()) != null) {
                synchronized (this.f5861b) {
                    if (this.f5861b.get(dVar.o()) != null) {
                        this.f5861b.remove(dVar.o());
                    }
                }
            }
            try {
                this.f6027e.a(e.a(dVar));
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
            synchronized (this.f5861b) {
                SparseArray<d> clone = this.f5861b.clone();
                this.f5861b.clear();
                if (b.t() != null) {
                    for (int i2 = 0; i2 < clone.size(); i2++) {
                        if (clone.get(clone.keyAt(i2)) != null) {
                            try {
                                this.f6027e.a(e.a(dVar));
                            } catch (RemoteException e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public void a(o oVar) {
        this.f6028f = oVar;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.a, com.ss.android.socialbase.downloader.downloader.p
    public void a(int i2) {
        j jVar = this.f6027e;
        if (jVar == null) {
            this.f6029g = i2;
            a(b.y(), this);
            return;
        }
        try {
            jVar.w(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }
}

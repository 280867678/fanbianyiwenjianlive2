package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.bytedance.sdk.openadsdk.IBinderPool;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.concurrent.CountDownLatch;

/* compiled from: BinderPool.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    private static volatile a f3365c;

    /* renamed from: a  reason: collision with root package name */
    private Context f3366a;

    /* renamed from: b  reason: collision with root package name */
    private IBinderPool f3367b;

    /* renamed from: d  reason: collision with root package name */
    private CountDownLatch f3368d;

    /* renamed from: e  reason: collision with root package name */
    private final Object f3369e = new Object();

    /* renamed from: f  reason: collision with root package name */
    private long f3370f = 0;

    /* renamed from: g  reason: collision with root package name */
    private ServiceConnection f3371g = new ServiceConnection() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.1
        /* renamed from: ًًٌٍََُُُِِِّٕٖٟٕٜٜٕٜٖٜٕ٘ٞٛٙٔٛٔٛٙٓٛٔٛ٘ٓ٘  reason: not valid java name and contains not printable characters */
        private static String m2301(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 63771));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 56425));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40916));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍَُُُُُِِّْٟٖٟٖٕٜٟٕٜٓٙٗٛٗٝ٘ٛٛٗٔٓٙٙٔٗٞ  reason: not valid java name and contains not printable characters */
        private static int m2302(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-959738750);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            String intern = m2301("稜\udc1c龸ﾋ沈\udc39龦ﾐ兩\udc0c龧ﾌ").intern();
            a.this.f3367b = IBinderPool.Stub.asInterface(iBinder);
            try {
                a.this.f3367b.asBinder().linkToDeath(a.this.f3372h, 0);
            } catch (RemoteException e2) {
                s.c(intern, m2301("若\udc07龇ﾚ數\udc1f龽ﾜ量\udc2a龻ﾑ掠\udc0c龷ﾋ量\udc0d\u9ff4ﾋ拾\udc1b龻ﾈ泌\udc49\u9fee").intern(), e2);
            }
            a.this.f3368d.countDown();
            s.b(intern, m2301("若\udc07龇ﾚ數\udc1f龽ﾜ量\udc2a龻ﾑ掠\udc0c龷ﾋ量\udc0d\u9ff4ￒ碌\udc0b龽ﾑ勵\udc0c龦ﾬ量\udc1b龢ﾖ兩\udc0c\u9ff4ﾜ若\udc07龧ﾊ略\udc0c\u9ff4ﾋ沈\udc04龱\uffdf\u0601").intern() + (System.currentTimeMillis() - a.this.f3370f));
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            s.c(m2301("稜\udc1c龸ﾋ沈\udc39龦ﾐ兩\udc0c龧ﾌ").intern(), m2301("陵\udc00龺ﾛ量\udc1b龄ﾐ若\udc05\u9ffa\uffd1蘆\udc47\u9ffa\uffd1若\udc07龇ﾚ數\udc1f龽ﾜ量\udc2d龽ﾌ兩\udc06龺ﾑ量\udc0a龠ﾚ勵").intern());
        }
    };

    /* renamed from: h  reason: collision with root package name */
    private IBinder.DeathRecipient f3372h = new IBinder.DeathRecipient() { // from class: com.bytedance.sdk.openadsdk.multipro.aidl.a.2
        /* renamed from: ًٌٍُّّْْْٖٜٕٜٖٕٜٖٜٙٞ٘ٚٔ٘ٝٓٓٝٗٔٚٔٞٝٚٓٝٛٝٞ  reason: not valid java name and contains not printable characters */
        private static int m2303(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1372791628);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌََِِّّّْْْْٟٕٕٕٟ٘ٝٗٝٓٝٓٝٚٛٞٙٞٝٙٔٝ٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m2304(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 18268));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 3691));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 60028));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            s.d(m2304("䜑พ\uea10ﾋ䜵\u0e3b\uea0eﾐ䜿ฎ\uea0fﾌ").intern(), m2304("䜾ข\uea12ﾛ䜹น\uea5cﾛ䜵ฎ\uea18\uffd1").intern());
            a.this.f3367b.asBinder().unlinkToDeath(a.this.f3372h, 0);
            a.this.f3367b = null;
            a.this.a();
        }
    };

    private a(Context context) {
        this.f3366a = StubApp.getOrigApplicationContext(context.getApplicationContext());
        a();
    }

    public static a a(Context context) {
        if (f3365c == null) {
            synchronized (a.class) {
                if (f3365c == null) {
                    f3365c = new a(context);
                }
            }
        }
        return f3365c;
    }

    public IBinder a(int i2) {
        try {
            if (this.f3367b != null) {
                return this.f3367b.queryBinder(i2);
            }
            return null;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        s.c("MultiProcess", "BinderPool......connectBinderPoolService");
        this.f3368d = new CountDownLatch(1);
        this.f3366a.bindService(new Intent(this.f3366a, BinderPoolService.class), this.f3371g, 1);
        this.f3370f = System.currentTimeMillis();
        try {
            this.f3368d.await();
        } catch (InterruptedException e2) {
            s.c("MultiProcess", "connectBinderPoolService throws: ", e2);
        }
    }
}

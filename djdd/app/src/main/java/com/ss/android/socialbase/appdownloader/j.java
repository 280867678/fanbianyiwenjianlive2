package com.ss.android.socialbase.appdownloader;

import a.b.a.g0;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.content.DialogInterface;
import android.support.v4.app.d0;
import android.view.KeyEvent;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.appdownloader.a;
import com.ss.android.socialbase.appdownloader.d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: NotificationPermissionHelper.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5821a = "j";

    /* renamed from: b  reason: collision with root package name */
    private static List<d.n> f5822b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private static com.ss.android.socialbase.appdownloader.view.a f5823c;

    /* renamed from: d  reason: collision with root package name */
    private static AlertDialog f5824d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NotificationPermissionHelper.java */
    /* loaded from: classes.dex */
    public static class a implements DialogInterface.OnKeyListener {
        a() {
        }

        /* renamed from: ًٌٌٍٍٍٍَُُُُُُُِِّّْْٕٕٕٜٖٟٜٜٙٛٙٝٔٚٞ٘ٚٚ٘  reason: not valid java name and contains not printable characters */
        private static int m4952(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 363397484;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٍٍٍُُُُِِّّّّّْْْٕٖٜٖٕٟٟٞٛٙٛٔٝٛٚٞٗٝٙٛٗ  reason: not valid java name and contains not printable characters */
        private static String m4953(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 10238));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 56512));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43905));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
            if (i2 != 4) {
                return false;
            }
            if (keyEvent.getAction() == 1) {
                j.a(false);
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NotificationPermissionHelper.java */
    /* loaded from: classes.dex */
    public static class b implements DialogInterface.OnClickListener {
        b() {
        }

        /* renamed from: ًًًًًًٌَََُُِِّّّٜٟٕٖٕٕٟٖٓٞٛٔ٘ٗٝ٘ٙ٘ٞٛ٘ٓٓ  reason: not valid java name and contains not printable characters */
        private static String m4954(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56563));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33663));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 23393));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٌٍٍُِِِّٕٕٖٜٖٕٟٖٜٖٕٕٜٝٓ٘ٚٛٓٚٗٛٗٙٛٓٙ  reason: not valid java name and contains not printable characters */
        private static int m4955(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1822045433;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            j.a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NotificationPermissionHelper.java */
    /* loaded from: classes.dex */
    public static class c implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f5825a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d.n f5826b;

        c(Activity activity, d.n nVar) {
            this.f5825a = activity;
            this.f5826b = nVar;
        }

        /* renamed from: ًًًٌٌٍٍَُُِِّْْٜٖٜٖٖٟٟٞٚٓ٘ٞٝ٘ٙٔٔ٘ٛ٘٘ٔٛٔ٘  reason: not valid java name and contains not printable characters */
        private static int m4956(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 676930204;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٍٍَََََُُُُِِّّٜٜٕٖٖٟٟٜ٘ٝٙٚٚٔٚٝٝٓٙٔٙٞٚ  reason: not valid java name and contains not printable characters */
        private static String m4957(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27823));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21278));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 28518));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            j.b(this.f5825a, this.f5826b);
            dialogInterface.cancel();
            AlertDialog unused = j.f5824d = null;
        }
    }

    public static void b(@g0 Activity activity, @g0 d.n nVar) {
        if (activity != null) {
            try {
                if (!activity.isFinishing()) {
                    FragmentManager fragmentManager = activity.getFragmentManager();
                    f5823c = (com.ss.android.socialbase.appdownloader.view.a) fragmentManager.findFragmentByTag(f5821a);
                    if (f5823c == null) {
                        f5823c = new com.ss.android.socialbase.appdownloader.view.a();
                        fragmentManager.beginTransaction().add(f5823c, f5821a).commitAllowingStateLoss();
                        fragmentManager.executePendingTransactions();
                    }
                    f5823c.a();
                    return;
                }
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    nVar.a();
                    return;
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
            }
        }
        nVar.a();
    }

    /* renamed from: ًًًٌٌٍٍَََُُُِِّّْْٕٕٖٕٕٕٜٜٚٛٛ٘ٙٙٝٙٓٔٗٔٙ  reason: not valid java name and contains not printable characters */
    private static int m4950(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1709910961;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَُُِِّْْْْٟٜٕٜٟٟٜٓٗ٘ٓٙٚٞٙٓٔٚٝٔٝٙٗٙٞٙ  reason: not valid java name and contains not printable characters */
    private static String m4951(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47757));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 59353));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 41292));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static boolean a() {
        try {
            return d0.a(com.ss.android.socialbase.downloader.downloader.b.y()).a();
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    public static synchronized void a(boolean z) {
        synchronized (j.class) {
            try {
                if (f5824d != null) {
                    f5824d.cancel();
                    f5824d = null;
                }
                for (d.n nVar : f5822b) {
                    if (nVar != null) {
                        if (z) {
                            nVar.a();
                        } else {
                            nVar.b();
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static synchronized void a(@g0 Activity activity, @g0 d.n nVar) {
        synchronized (j.class) {
            if (nVar != null) {
                if (activity != null) {
                    try {
                    } catch (Throwable th) {
                        th.printStackTrace();
                        a(false);
                    }
                    if (!activity.isFinishing()) {
                        int i2 = a.e.appdownloader_notification_request_title;
                        if (d.m().f()) {
                            i2 = k.b(com.ss.android.socialbase.downloader.downloader.b.y(), m4951("뫬\ue7a9ꄼﾛ뫢\ue7aeꄢﾓ뫢\ue7b8ꄨﾚ뫿\ue786ꄢﾐ뫹\ue7b0ꄪﾖ뫮\ue7b8ꄸﾖ뫢\ue7b7ꄓﾍ뫨\ue7a8ꄹﾚ뫾\ue7adꄓﾋ뫤\ue7adꄠﾚ").intern());
                        }
                        int i3 = a.e.appdownloader_notification_request_message;
                        if (d.m().f()) {
                            i3 = k.b(com.ss.android.socialbase.downloader.downloader.b.y(), m4951("뫬\ue7a9ꄼﾛ뫢\ue7aeꄢﾓ뫢\ue7b8ꄨﾚ뫿\ue786ꄢﾐ뫹\ue7b0ꄪﾖ뫮\ue7b8ꄸﾖ뫢\ue7b7ꄓﾍ뫨\ue7a8ꄹﾚ뫾\ue7adꄓﾒ뫨\ue7aaꄿﾞ뫪\ue7bc").intern());
                        }
                        int i4 = a.e.appdownloader_notification_request_btn_yes;
                        if (d.m().f()) {
                            i4 = k.b(com.ss.android.socialbase.downloader.downloader.b.y(), m4951("뫬\ue7a9ꄼﾛ뫢\ue7aeꄢﾓ뫢\ue7b8ꄨﾚ뫿\ue786ꄢﾐ뫹\ue7b0ꄪﾖ뫮\ue7b8ꄸﾖ뫢\ue7b7ꄓﾍ뫨\ue7a8ꄹﾚ뫾\ue7adꄓﾝ뫹\ue7b7ꄓﾆ뫨\ue7aa").intern());
                        }
                        int i5 = a.e.appdownloader_notification_request_btn_no;
                        if (d.m().f()) {
                            i5 = k.b(com.ss.android.socialbase.downloader.downloader.b.y(), m4951("뫬\ue7a9ꄼﾛ뫢\ue7aeꄢﾓ뫢\ue7b8ꄨﾚ뫿\ue786ꄢﾐ뫹\ue7b0ꄪﾖ뫮\ue7b8ꄸﾖ뫢\ue7b7ꄓﾍ뫨\ue7a8ꄹﾚ뫾\ue7adꄓﾝ뫹\ue7b7ꄓﾑ뫢").intern());
                        }
                        f5822b.add(nVar);
                        if (f5824d == null || !f5824d.isShowing()) {
                            f5824d = new AlertDialog.Builder(activity).setTitle(i2).setMessage(i3).setPositiveButton(i4, new c(activity, nVar)).setNegativeButton(i5, new b()).setOnKeyListener(new a()).setCancelable(false).show();
                        }
                        return;
                    }
                }
                nVar.b();
            }
        }
    }
}

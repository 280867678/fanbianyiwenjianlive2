package com.ss.android.socialbase.appdownloader.view;

import a.b.a.h0;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.appdownloader.k;
import com.ss.android.socialbase.downloader.downloader.f;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import d.k.a.d.a.d.g0;

/* loaded from: classes.dex */
public class DownloadTaskDeleteActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    private d.k f5833a;

    /* renamed from: b  reason: collision with root package name */
    private Intent f5834b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements DialogInterface.OnCancelListener {
        a() {
        }

        /* renamed from: ًًٌٍٍٍَََُِِّّّّٜٖٟٖٕٖٟٜٝٛ٘ٙٗٓٙٛٛ٘ٗٓٞٛٚٗ  reason: not valid java name and contains not printable characters */
        private static String m4966(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 14741));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49412));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29144));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌَُُِِِّْٟٜٕٕٖٖٜٜٕٞٙٓٓٙٗٚٞٝٔٙٓٙٚٛٔ٘ٝٝ  reason: not valid java name and contains not printable characters */
        private static int m4967(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 987868783;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            DownloadTaskDeleteActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements DialogInterface.OnClickListener {
        b() {
        }

        /* renamed from: ًٌٌٌٍٍٍٍَََُُِِّٖٖٕٜٟٕٜٔٛ٘ٛٗٞٔٝٙٛٛٚٛٓٗٚٝ  reason: not valid java name and contains not printable characters */
        private static String m4968(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60043));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 35359));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 32670));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًٌٌٍٍٍََُِِّْْٕٜٖٕٕٕٟٜٜٕٛ٘ٔٛٝٝٔٛٔٔٝٓ  reason: not valid java name and contains not printable characters */
        private static int m4969(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1839525822);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i2) {
            DownloadTaskDeleteActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.f.c f5837a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5838b;

        c(com.ss.android.socialbase.downloader.f.c cVar, int i2) {
            this.f5837a = cVar;
            this.f5838b = i2;
        }

        /* renamed from: ًًٌٌٌٌٍََََُِِّّْْْٕٕٜٕٜٖٛٞٝ٘ٝٗٙٔٔٝٙٓٛ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m4970(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-548468462);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍَََُُُِِِِِّّّْْْٖٖٟٜٕٕٖٟٕٞٗ٘ٛٗٝٚٓٔ  reason: not valid java name and contains not printable characters */
        private static String m4971(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 27852));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21370));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29450));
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
            d.g b2 = d.m().b();
            if (b2 != null) {
                b2.a(this.f5837a);
            }
            g0 h2 = f.a(com.ss.android.socialbase.downloader.downloader.b.y()).h(this.f5838b);
            if (h2 != null) {
                h2.a(10, this.f5837a, "", "");
            }
            if (com.ss.android.socialbase.downloader.downloader.b.y() != null) {
                f.a(com.ss.android.socialbase.downloader.downloader.b.y()).b(this.f5838b);
            }
            DownloadTaskDeleteActivity.this.finish();
        }
    }

    static {
        StubApp.interface11(5967);
    }

    private void a() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = CropImageView.DEFAULT_ASPECT_RATIO;
        window.setAttributes(attributes);
    }

    private void b() {
        Intent intent;
        if (this.f5833a == null && (intent = this.f5834b) != null) {
            try {
                int intExtra = intent.getIntExtra(m4964("\ueea3\u2bbeలﾍ\ueea7\u2b99థﾓ\ueeaf\u2ba5భﾠ\ueea2\u2ba9ఱﾑ\ueeaa\u2ba9ధﾛ\uee99\u2bafఢﾌ").intern(), 0);
                com.ss.android.socialbase.downloader.f.c g2 = f.a(StubApp.getOrigApplicationContext(getApplicationContext())).g(intExtra);
                if (g2 != null) {
                    String s0 = g2.s0();
                    if (TextUtils.isEmpty(s0)) {
                        Log.w(m4964("\uee82\u2ba3పﾚ\ueeb2\u2ba3ఇﾜ\ueeb2\u2bafరﾖ\ueeb2\u2bbf").intern(), m4964("\uee8b\u2bafవﾌ\ueeaf\u2ba8డ\uffdf\ueea7\u2bb6శﾱ\ueea7\u2babణￄ\ueee6\u2bb5భﾖ\ueeb6\u2bb6యﾑ\ueea1\u2be6మﾞ\ueea8\u2ba2పﾚ").intern());
                        return;
                    }
                    String format = String.format(getString(k.b(this, m4964("\ueea7\u2bb6శﾛ\ueea9\u2bb1నﾓ\ueea9\u2ba7ఢﾚ\ueeb4\u2b99నﾐ\ueeb2\u2bafఠﾖ\ueea5\u2ba7లﾖ\ueea9\u2ba8ఙﾛ\ueea9\u2bb1నﾓ\ueea9\u2ba7ఢﾠ\ueea2\u2ba3పﾚ\ueeb2\u2ba3").intern())), s0);
                    d.f a2 = d.m().a();
                    d.l lVar = null;
                    if (a2 != null) {
                        lVar = a2.a(this);
                    }
                    if (lVar == null) {
                        lVar = new com.ss.android.socialbase.appdownloader.e.a(this);
                    }
                    if (lVar != null) {
                        lVar.a(k.b(this, m4964("\ueea7\u2bb6శﾛ\ueea9\u2bb1నﾓ\ueea9\u2ba7ఢﾚ\ueeb4\u2b99లﾖ\ueeb6").intern())).a(format).b(k.b(this, m4964("\ueea7\u2bb6శﾛ\ueea9\u2bb1నﾓ\ueea9\u2ba7ఢﾚ\ueeb4\u2b99పﾞ\ueea4\u2ba3పﾠ\ueea9\u2bad").intern()), new c(g2, intExtra)).a(k.b(this, m4964("\ueea7\u2bb6శﾛ\ueea9\u2bb1నﾓ\ueea9\u2ba7ఢﾚ\ueeb4\u2b99పﾞ\ueea4\u2ba3పﾠ\ueea5\u2ba7నﾜ\ueea3\u2baa").intern()), new b()).a(new a());
                        this.f5833a = lVar.a();
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: ًٌٍٍَِِْْٖٜٜٟٟٟٜٟٟٟٚٗٓٗٗٚٚ٘ٞ٘ٓٝٗٞٛٚٞ٘ٓٚٛ  reason: not valid java name and contains not printable characters */
    private static String m4964(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61126));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11206));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3142));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌََِّْٖٕٟٜٝ٘ٓٚٝٙٗ٘ٙٛٔٙٝٓٓٓٞ٘ٓٛٔ٘ٝ٘ٝٗٚٝٙ  reason: not valid java name and contains not printable characters */
    private static int m4965(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 831715960;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Activity
    protected native void onCreate(@h0 Bundle bundle);

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.f5834b = getIntent();
        b();
        d.k kVar = this.f5833a;
        if (kVar != null && !kVar.b()) {
            this.f5833a.a();
        } else if (this.f5833a == null) {
            finish();
        }
    }
}

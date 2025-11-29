package com.ss.android.downloadlib.activity;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.b;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b;
import com.ss.android.downloadlib.f.e;
import com.ss.android.downloadlib.f.h;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import d.k.a.a.a.a.l;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class TTDelegateActivity extends Activity implements b.b {

    /* renamed from: a  reason: collision with root package name */
    private Intent f5571a = null;

    static {
        StubApp.interface11(5837);
    }

    public static void a(String str, String[] strArr) {
        Intent intent = new Intent(b.r.a(), TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(m4708("\uf7e2\uf283㡏ﾚ").intern(), 1);
        intent.putExtra(m4708("\uf7e6\uf29f㡍ﾒ\uf7ff\uf289㡌ﾖ\uf7f9\uf294㡠ﾖ\uf7f2\uf2a5㡔ﾚ\uf7ef").intern(), str);
        intent.putExtra(m4708("\uf7e6\uf29f㡍ﾒ\uf7ff\uf289㡌ﾖ\uf7f9\uf294㡠ﾜ\uf7f9\uf294㡋ﾚ\uf7f8\uf28e㡠ﾔ\uf7f3\uf283").intern(), strArr);
        if (b.r.a() != null) {
            b.r.a().startActivity(intent);
        }
    }

    private void b() {
        Intent intent = this.f5571a;
        if (intent != null) {
            int intExtra = intent.getIntExtra(m4708("\uf7e2\uf283㡏ﾚ").intern(), 0);
            if (intExtra == 1) {
                b(this.f5571a.getStringExtra(m4708("\uf7e6\uf29f㡍ﾒ\uf7ff\uf289㡌ﾖ\uf7f9\uf294㡠ﾖ\uf7f2\uf2a5㡔ﾚ\uf7ef").intern()), this.f5571a.getStringArrayExtra(m4708("\uf7e6\uf29f㡍ﾒ\uf7ff\uf289㡌ﾖ\uf7f9\uf294㡠ﾜ\uf7f9\uf294㡋ﾚ\uf7f8\uf28e㡠ﾔ\uf7f3\uf283").intern()));
            } else if (intExtra != 2) {
                h.a((Activity) this);
            } else {
                b(this.f5571a.getStringExtra(m4708("\uf7f9\uf28a㡚ﾑ\uf7c9\uf28f㡍ﾓ").intern()));
            }
            this.f5571a = null;
        }
    }

    /* renamed from: ًًٌٌٌٍََّّْْْٜٖٟٟٟٟٟٜٓٝٗٙٙٚٓٓٚٓٚٛٙٔٛٚ٘ٙٔ  reason: not valid java name and contains not printable characters */
    private static String m4708(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63382));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62202));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 14399));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍََُُِِّّّْْْْٟٟٖٖٖٟٟٕٚٗٞٝٓٚ٘ٛٛٝٚٗٚٙ  reason: not valid java name and contains not printable characters */
    private static int m4709(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1477095183);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Activity
    protected native void onCreate(@h0 Bundle bundle);

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f5571a = intent;
        if (b.r.a() == null) {
            b.r.a(this);
        }
    }

    @Override // android.app.Activity
    public native void onRequestPermissionsResult(int i2, @g0 String[] strArr, @g0 int[] iArr);

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements l {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<Activity> f5572a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5573b;

        a(String str) {
            this.f5573b = str;
            this.f5572a = new WeakReference<>(TTDelegateActivity.this);
        }

        /* renamed from: ٌٌٍَُُِِّّْْٜٕٖٟٖٕٟٟٚ٘٘ٞ٘ٝٗٗٝٞٙ٘ٗٗٙٞٗٙٙ٘  reason: not valid java name and contains not printable characters */
        private static int m4710(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 774110866;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٍَُُُّّّٖٟٕٖٝٙ٘ٙ٘ٛٝٝٔٓٝٝ٘ٔٓٞٔٙٝٙٚٛ  reason: not valid java name and contains not printable characters */
        private static String m4711(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 9876));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 21170));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 17921));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.k.a.a.a.a.l
        public void a() {
            e.a(this.f5573b);
            h.a(this.f5572a.get());
        }

        @Override // d.k.a.a.a.a.l
        public void a(String str) {
            e.a(this.f5573b, str);
            h.a(this.f5572a.get());
        }
    }

    public static void a(String str) {
        Intent intent = new Intent(b.r.a(), TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(m4708("\uf7e2\uf283㡏ﾚ").intern(), 2);
        intent.putExtra(m4708("\uf7f9\uf28a㡚ﾑ\uf7c9\uf28f㡍ﾓ").intern(), str);
        if (b.r.a() != null) {
            b.r.a().startActivity(intent);
        }
    }

    private void b(String str, String[] strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            h.a((Activity) this);
            return;
        }
        a aVar = new a(str);
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                b.r.f().a(this, strArr, aVar);
            } catch (Exception unused) {
                aVar.a();
            }
        } else {
            aVar.a();
        }
    }

    private void a() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = CropImageView.DEFAULT_ASPECT_RATIO;
        window.setAttributes(attributes);
    }

    private void b(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                try {
                    Uri parse = Uri.parse(str);
                    Intent intent = new Intent(m4708("\uf7f7\uf294㡛ﾍ\uf7f9\uf293㡛\uffd1\uf7ff\uf294㡋ﾚ\uf7f8\uf28e㠑ﾞ\uf7f5\uf28e㡖ﾐ\uf7f8\uf2d4㡩ﾶ\uf7d3\uf2ad").intern());
                    intent.setData(parse);
                    intent.putExtra(m4708("\uf7f9\uf28a㡚ﾑ\uf7c9\uf28f㡍ﾓ").intern(), str);
                    intent.addFlags(268435456);
                    startActivity(intent);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } finally {
            h.a((Activity) this);
        }
    }
}

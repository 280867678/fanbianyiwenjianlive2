package com.bytedance.sdk.openadsdk.activity;

import a.b.a.g0;
import a.b.a.h0;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.core.g.e;
import com.bytedance.sdk.openadsdk.core.h;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.widget.b;
import com.bytedance.sdk.openadsdk.downloadnew.a.d;
import com.bytedance.sdk.openadsdk.utils.b;
import com.bytedance.sdk.openadsdk.utils.g;
import com.bytedance.sdk.openadsdk.utils.s;
import com.bytedance.sdk.openadsdk.utils.z;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class TTDelegateActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    ExecutorService f1593a = Executors.newSingleThreadExecutor();

    /* renamed from: b  reason: collision with root package name */
    private Intent f1594b;

    /* renamed from: c  reason: collision with root package name */
    private AlertDialog f1595c;

    /* loaded from: classes.dex */
    public static class a implements Runnable {
        /* renamed from: ًًٌٌٍٍَُُّْٜٜٖٟٟٟٟٔٛٓٔ٘ٞٝٗٞٚٔٔٝٚٙ٘٘ٓٝٓٔٝ  reason: not valid java name and contains not printable characters */
        private static String m953(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3678));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19390));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 10372));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌَََُُِّّْْْٖٜٜٟٟٖٕٖٕٖٜٓٓ٘ٛٞٛٙٛٓٙٗٞٞ  reason: not valid java name and contains not printable characters */
        private static int m954(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 995340935;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            d.a();
            i.j(n.a());
        }
    }

    static {
        StubApp.interface11(3986);
    }

    public static void a(String str, String[] strArr) {
        Intent intent = new Intent(n.a(), TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(m935("㗓ﴑ蟕ﾚ").intern(), 4);
        intent.putExtra(m935("㗗ﴍ蟗ﾒ㗎ﴛ蟖ﾖ㗈ﴆ蟺ﾖ㗃ﴷ蟎ﾚ㗞").intern(), str);
        intent.putExtra(m935("㗗ﴍ蟗ﾒ㗎ﴛ蟖ﾖ㗈ﴆ蟺ﾜ㗈ﴆ蟑ﾚ㗉ﴜ蟺ﾔ㗂ﴑ").intern(), strArr);
        if (n.a() != null) {
            b.a(n.a(), intent, new b.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.1
                /* renamed from: ٌٍٍَََُِّّٟٟٜٟٕٖٟٜٟٚٚٓٓٔٓٛ٘ٝٚ٘٘ٛٓٓٞٙٞٛٓٛ  reason: not valid java name and contains not printable characters */
                private static int m937(int i2) {
                    int[] iArr = new int[4];
                    iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                    iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                    iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                    iArr[0] = i2 & ISdkLite.REGION_UNSET;
                    for (int i3 = 0; i3 < iArr.length; i3++) {
                        iArr[i3] = iArr[i3] ^ 1706605275;
                    }
                    return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                }

                /* renamed from: ًًٌُُِِِّّْٜٟٜٜٟٕٟٕٖ٘ٛ٘ٓ٘ٞٞٔٔٗٙٛٗٔٚٔٔٚٚٔ  reason: not valid java name and contains not printable characters */
                private static String m938(String str2) {
                    StringBuilder sb = new StringBuilder();
                    char[] charArray = str2.toCharArray();
                    for (int i2 = 0; i2 < charArray.length; i2++) {
                        switch (i2 % 4) {
                            case 0:
                                sb.append((char) (charArray[i2] ^ 33928));
                                break;
                            case 1:
                                sb.append((char) (charArray[i2] ^ 53724));
                                break;
                            case 2:
                                sb.append((char) (charArray[i2] ^ 11330));
                                break;
                            default:
                                sb.append((char) (charArray[i2] ^ 65535));
                                break;
                        }
                    }
                    return sb.toString();
                }

                @Override // com.bytedance.sdk.openadsdk.utils.b.a
                public void a() {
                }

                @Override // com.bytedance.sdk.openadsdk.utils.b.a
                public void a(Throwable th) {
                    s.b(m938("蓺톹ⰳﾊ蓭톯ⰶﾯ蓭톮\u2c2fﾖ蓻톯Ⱛﾐ蓦퇱ⱼﾌ蓼톽ⰰﾋ蓉톿ⰶﾖ蓾통ⰶﾆ蒨톹ⰰﾍ蓧톮Ɫￅ").intern() + th.toString());
                }
            });
        }
    }

    private void b() {
        try {
            int intExtra = this.f1594b.getIntExtra(m935("㗓ﴑ蟕ﾚ").intern(), 0);
            String stringExtra = this.f1594b.getStringExtra(m935("㗆ﴘ蟕ﾠ㗃ﴇ蟒ﾑ㗋ﴇ蟄ﾛ㗸ﴝ蟗ﾓ").intern());
            this.f1594b.getStringExtra(m935("㗆ﴘ蟕ﾠ㗉ﴉ蟈ﾚ").intern());
            if (intExtra != 1) {
                if (intExtra != 2) {
                    String intern = m935("㗃ﴁ蟄ﾓ㗈ﴏ蟺ﾜ㗈ﴆ蟑ﾚ㗉ﴜ蟺ﾔ㗂ﴑ").intern();
                    String intern2 = m935("㗃ﴁ蟄ﾓ㗈ﴏ蟺ﾋ㗎ﴜ蟉ﾚ㗸ﴃ蟀ﾆ").intern();
                    if (intExtra == 3) {
                        b(stringExtra, this.f1594b.getStringExtra(intern2), this.f1594b.getStringExtra(intern));
                    } else if (intExtra == 4) {
                        b(this.f1594b.getStringExtra(m935("㗗ﴍ蟗ﾒ㗎ﴛ蟖ﾖ㗈ﴆ蟺ﾖ㗃ﴷ蟎ﾚ㗞").intern()), this.f1594b.getStringArrayExtra(m935("㗗ﴍ蟗ﾒ㗎ﴛ蟖ﾖ㗈ﴆ蟺ﾜ㗈ﴆ蟑ﾚ㗉ﴜ蟺ﾔ㗂ﴑ").intern()));
                    } else if (intExtra != 5) {
                        finish();
                    } else {
                        b(stringExtra, this.f1594b.getStringExtra(intern2), this.f1594b.getStringExtra(intern), this.f1594b.getStringExtra(m935("㗃ﴁ蟄ﾓ㗈ﴏ蟺ﾝ㗓ﴆ蟺ﾆ㗂ﴛ蟺ﾔ㗂ﴑ").intern()), this.f1594b.getStringExtra(m935("㗃ﴁ蟄ﾓ㗈ﴏ蟺ﾝ㗓ﴆ蟺ﾑ㗈ﴷ蟎ﾚ㗞").intern()));
                    }
                } else {
                    c();
                }
            }
        } catch (Exception unused) {
            finish();
        }
    }

    private void c() {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                TTCustomController c2 = h.b().c();
                boolean isCanUseLocation = c2.isCanUseLocation();
                boolean isCanUsePhoneState = c2.isCanUsePhoneState();
                boolean isCanUseWriteExternal = c2.isCanUseWriteExternal();
                ArrayList arrayList = new ArrayList();
                if (isCanUseLocation) {
                    arrayList.add(m935("㗆ﴆ蟁ﾍ㗈ﴁ蟁\uffd1㗗ﴍ蟗ﾒ㗎ﴛ蟖ﾖ㗈ﴆ螋ﾾ㗤ﴫ蟠ﾬ㗴ﴷ蟦ﾰ㗦ﴺ蟶ﾺ㗸ﴤ蟪ﾼ㗦ﴼ蟬ﾰ㗩").intern());
                    arrayList.add(m935("㗆ﴆ蟁ﾍ㗈ﴁ蟁\uffd1㗗ﴍ蟗ﾒ㗎ﴛ蟖ﾖ㗈ﴆ螋ﾾ㗤ﴫ蟠ﾬ㗴ﴷ蟣ﾶ㗩ﴭ蟺ﾳ㗨ﴫ蟤ﾫ㗮ﴧ蟫").intern());
                }
                if (isCanUsePhoneState) {
                    arrayList.add(m935("㗆ﴆ蟁ﾍ㗈ﴁ蟁\uffd1㗗ﴍ蟗ﾒ㗎ﴛ蟖ﾖ㗈ﴆ螋ﾭ㗢ﴩ蟡ﾠ㗷ﴠ蟪ﾱ㗢ﴷ蟶ﾫ㗦ﴼ蟠").intern());
                }
                if (isCanUseWriteExternal) {
                    arrayList.add(m935("㗆ﴆ蟁ﾍ㗈ﴁ蟁\uffd1㗗ﴍ蟗ﾒ㗎ﴛ蟖ﾖ㗈ﴆ螋ﾨ㗵ﴡ蟱ﾺ㗸ﴭ蟽ﾫ㗢ﴺ蟫ﾾ㗫ﴷ蟶ﾫ㗨ﴺ蟤ﾸ㗢").intern());
                }
                String[] strArr = new String[arrayList.size()];
                arrayList.toArray(strArr);
                com.bytedance.sdk.openadsdk.core.g.d.a().a(this, strArr, new e() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.8
                    /* renamed from: ًٌٌٍٍٍٍَِِْْٕٕٟٟٜٜٖٟٕٟٚٗٙٚٞ٘ٔٙ٘ٚٗٚٚٞٙٛٝٓ  reason: not valid java name and contains not printable characters */
                    private static String m951(String str) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 27530));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 11776));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 13748));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًٍٍُِِِِِِّّّْْْٜٜٕٟٖٟٕٟٟٟٜٚٚٞٛ٘ٙٛٛٛٛٞٗ٘  reason: not valid java name and contains not printable characters */
                    private static int m952(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 1706604323;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.g.e
                    public void a() {
                        TTDelegateActivity.this.f1593a.execute(new a());
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.g.e
                    public void a(String str) {
                        m951("毫\u2e6e㗐ﾍ毥\u2e69㗐\uffd1毺\u2e65㗆ﾒ毣\u2e73㗇ﾖ毥\u2e6e㖚ﾭ每\u2e41㗰ﾠ毚\u2e48㗻ﾱ每\u2e5f㗧ﾫ毋\u2e54㗱").intern().equals(str);
                        TTDelegateActivity.this.f1593a.execute(new a());
                        TTDelegateActivity.this.finish();
                    }
                });
            } catch (Exception unused) {
                finish();
            }
        } else {
            s.b(m935("㗳ﴼ蟺ﾾ㗣ﴷ蟶ﾻ㗬").intern(), m935("桕莧\ue0acﾭ㗂ﴉ蟁\uffdf㗗ﴀ蟊ﾑ㗂\ufd48蟖ﾋ㗆ﴜ蟀颼ꏷ").intern());
            finish();
        }
    }

    /* renamed from: ًٌٍََُِِِْْْٕٟٖٟٖٕٓٗٚٞٔٓٛٔٝٞٚٚٓٗٞٞٔٙٞٗ٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m935(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13735));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64872));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34725));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍٍَََُُِِِِْٟٜٖٖٕٖٕٜٝٔٞٚٓٞٝٗٝٚٗٝٞٔ  reason: not valid java name and contains not printable characters */
    private static int m936(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 350395193;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.app.Activity
    protected native void onCreate(@h0 Bundle bundle);

    @Override // android.app.Activity
    protected void onDestroy() {
        try {
            if (this.f1595c != null && this.f1595c.isShowing()) {
                this.f1595c.dismiss();
            }
        } catch (Throwable unused) {
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (n.a() == null) {
            n.a(this);
        }
        try {
            setIntent(intent);
            this.f1594b = intent;
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public native void onRequestPermissionsResult(int i2, @g0 String[] strArr, @g0 int[] iArr);

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (getIntent() != null) {
            b();
        }
    }

    public static void a(String str, String str2, String str3) {
        Intent intent = new Intent(n.a(), TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(m935("㗓ﴑ蟕ﾚ").intern(), 3);
        intent.putExtra(m935("㗆ﴘ蟕ﾠ㗃ﴇ蟒ﾑ㗋ﴇ蟄ﾛ㗸ﴝ蟗ﾓ").intern(), str);
        intent.putExtra(m935("㗃ﴁ蟄ﾓ㗈ﴏ蟺ﾋ㗎ﴜ蟉ﾚ㗸ﴃ蟀ﾆ").intern(), str2);
        intent.putExtra(m935("㗃ﴁ蟄ﾓ㗈ﴏ蟺ﾜ㗈ﴆ蟑ﾚ㗉ﴜ蟺ﾔ㗂ﴑ").intern(), str3);
        if (n.a() != null) {
            b.a(n.a(), intent, null);
        }
    }

    public static void a(String str, String str2, String str3, String str4, String str5) {
        Intent intent = new Intent(n.a(), TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra(m935("㗓ﴑ蟕ﾚ").intern(), 5);
        intent.putExtra(m935("㗆ﴘ蟕ﾠ㗃ﴇ蟒ﾑ㗋ﴇ蟄ﾛ㗸ﴝ蟗ﾓ").intern(), str);
        intent.putExtra(m935("㗃ﴁ蟄ﾓ㗈ﴏ蟺ﾋ㗎ﴜ蟉ﾚ㗸ﴃ蟀ﾆ").intern(), str2);
        intent.putExtra(m935("㗃ﴁ蟄ﾓ㗈ﴏ蟺ﾜ㗈ﴆ蟑ﾚ㗉ﴜ蟺ﾔ㗂ﴑ").intern(), str3);
        intent.putExtra(m935("㗃ﴁ蟄ﾓ㗈ﴏ蟺ﾝ㗓ﴆ蟺ﾆ㗂ﴛ蟺ﾔ㗂ﴑ").intern(), str4);
        intent.putExtra(m935("㗃ﴁ蟄ﾓ㗈ﴏ蟺ﾝ㗓ﴆ蟺ﾑ㗈ﴷ蟎ﾚ㗞").intern(), str5);
        if (n.a() != null) {
            b.a(n.a(), intent, null);
        }
    }

    private void b(final String str, String str2, String str3, String str4, String str5) {
        AlertDialog alertDialog = this.f1595c;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        com.bytedance.sdk.openadsdk.core.widget.b a2 = new com.bytedance.sdk.openadsdk.core.widget.b(this).a(str2).b(str3).c(str4).d(str5).a(new b.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.3
            /* renamed from: ٌٍٍٍَََُِِِِّّْٖٜٟٕٕٜٖٜٖٙٙ٘ٗٔٞٗٔٚٓ٘ٞ٘ٚٚٔ  reason: not valid java name and contains not printable characters */
            private static int m941(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-12994730);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٍٍٍُُِِِّّْٖٕٜٟٜٖٜٜٙٔٞٔٙٞٗٔٗٝ٘ٙٚٙٓٔٔٔ  reason: not valid java name and contains not printable characters */
            private static String m942(String str6) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str6.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 29451));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 40711));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 8326));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.b.a
            public void a(Dialog dialog) {
                g.a(str);
                TTDelegateActivity.this.finish();
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.b.a
            public void b(Dialog dialog) {
                g.b(str);
                TTDelegateActivity.this.finish();
            }
        }).a(new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.2
            /* renamed from: ًٌٍٍٍََُِِّْْْٜٟٖٜٟٟٜٟٓٛٙٞٔٙٞٗٝٝٓٚٗٓٞٛٔٞ  reason: not valid java name and contains not printable characters */
            private static int m939(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 33278982;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٌٍٍَُُُِِّّّْْْْٖٖٕٕٖٜٚٙٔٚٔٔٗٔٔٛٛٚٓٞٗٙٓ  reason: not valid java name and contains not printable characters */
            private static String m940(String str6) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str6.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 44704));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 28711));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 54334));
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
                g.c(str);
                TTDelegateActivity.this.finish();
            }
        });
        a2.show();
        this.f1595c = a2;
    }

    private void a() {
        if (h.b().k()) {
            getWindow().addFlags(2621440);
        }
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = CropImageView.DEFAULT_ASPECT_RATIO;
        window.setAttributes(attributes);
    }

    private void b(final String str, String[] strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            finish();
        } else if (Build.VERSION.SDK_INT >= 23) {
            try {
                com.bytedance.sdk.openadsdk.core.g.d.a().a(this, strArr, new e() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.4
                    /* renamed from: ًًٌٌٌََُِِِِّّّّّْٜٖٜٜٖٕٟٕٕٛٝٔ٘ٙٗٞٚ٘٘ٔٞٓ  reason: not valid java name and contains not printable characters */
                    private static int m943(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 980737004;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًٌٌٌٌٍٍََُُُُِّّّْٜٕٟٜٕٖٜٖٖٝٔٞٝٙٔٔٞٛٔٞٛٚ  reason: not valid java name and contains not printable characters */
                    private static String m944(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 44783));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 8700));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 40802));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.g.e
                    public void a() {
                        com.bytedance.sdk.openadsdk.utils.h.a(str);
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.g.e
                    public void a(String str2) {
                        com.bytedance.sdk.openadsdk.utils.h.a(str, str2);
                        TTDelegateActivity.this.finish();
                    }
                });
            } catch (Exception unused) {
                finish();
            }
        } else {
            s.b(m935("㗳ﴼ蟺ﾾ㗣ﴷ蟶ﾻ㗬").intern(), m935("桕莧\ue0ac颼ꏷ").intern());
            finish();
        }
    }

    private void a(String str, String str2, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (this.f1595c == null) {
                this.f1595c = new AlertDialog.Builder(this, z.g(this, Build.VERSION.SDK_INT >= 21 ? m935("㗳ﴀ蟀ﾒ㗂\ufd46蟡ﾖ㗆ﴄ蟊ﾘ㖉ﴼ蟱ﾻ㗈ﴟ蟋ﾓ㗈ﴉ蟁").intern() : m935("㗳ﴀ蟀ﾒ㗂\ufd46蟡ﾖ㗆ﴄ蟊ﾘ㖉ﴼ蟱ﾻ㗈ﴟ蟋ﾓ㗈ﴉ蟁ﾰ㗋ﴌ").intern())).create();
            }
            this.f1595c.setTitle(String.valueOf(str));
            this.f1595c.setMessage(String.valueOf(str2));
            this.f1595c.setButton(-1, z.a(this, m935("㗓ﴜ蟺ﾓ㗆ﴊ蟀ﾓ㗸ﴇ蟎").intern()), onClickListener);
            this.f1595c.setButton(-2, z.a(this, m935("㗓ﴜ蟺ﾓ㗆ﴊ蟀ﾓ㗸ﴋ蟄ﾑ㗄ﴍ蟉").intern()), onClickListener2);
            this.f1595c.setOnCancelListener(onCancelListener);
            if (!this.f1595c.isShowing()) {
                this.f1595c.show();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void b(final String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            str2 = z.a(this, m935("㗓ﴜ蟺ﾋ㗎ﴘ").intern());
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        a(str2, str3, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.5
            /* renamed from: ٌٌٍٍٍََََُِِِِّّّْٜٟٟٜٟٟٜٓٓٝٛٔٙٔٓٙٛ٘ٛٞٚٚ  reason: not valid java name and contains not printable characters */
            private static String m945(String str4) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str4.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 28704));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 47588));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 43550));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٍٍَُِِِّّْْٕٕٕٜٕٕٟٜٖٚٓٝٞٙ٘ٗٗٓٙٛ٘ٞٙٞٚٛ  reason: not valid java name and contains not printable characters */
            private static int m946(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 886553060;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i2) {
                g.a(str);
                TTDelegateActivity.this.finish();
            }
        }, new DialogInterface.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.6
            /* renamed from: ًٌٍٍَُِِِِّّْْٜٟٟٜٖٟٟٖٜٖٙٚٙ٘ٛٛٚٝٗٗٚٓٞ٘ٝٙ  reason: not valid java name and contains not printable characters */
            private static int m947(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-68371458);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٍَََُِِّّّٟٕٜٟٕٜٖٟٟٚ٘ٗٓٙٓٚٚٚ٘ٞٓ٘ٚٝٙٝ  reason: not valid java name and contains not printable characters */
            private static String m948(String str4) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str4.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 29906));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 6735));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 62314));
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
                g.b(str);
                TTDelegateActivity.this.finish();
            }
        }, new DialogInterface.OnCancelListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.7
            /* renamed from: ًًًًٌٌٌٌٍٍَُُُِّْْٜٜٟٖٟٖٜٜٛٗٝٞٔٓٞٚٓٔٞ٘ٞٛ  reason: not valid java name and contains not printable characters */
            private static int m949(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1943939502;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًًًٌَُِّْٜٖٕٕٖٟٜٖٖٔٞٝٔٝٚٛٚٚٗٛٙ٘ٝٙٚٛٓٚ  reason: not valid java name and contains not printable characters */
            private static String m950(String str4) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str4.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 36806));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 15167));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 50517));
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
                g.c(str);
                TTDelegateActivity.this.finish();
            }
        });
    }
}

package com.jg.ids.e;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.IBinder;
import android.text.TextUtils;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.jg.ids.g;
import com.pgl.sys.ces.out.ISdkLite;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class d extends g {

    /* renamed from: b  reason: collision with root package name */
    private String f5451b = "";

    /* renamed from: c  reason: collision with root package name */
    private Context f5452c;

    /* renamed from: ًًٌٍٍٍََُُُُُّْْْْٕٕٟٕٖٟٟٕٓ٘٘٘ٗٔٚٓٚٙٓٝٗٞ  reason: not valid java name and contains not printable characters */
    private static int m4499(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 877355631;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍُُِِِِِّّٕٖٖٜٖٖٜٟٜٟٟٜٕٔٛٗٓٚٞ٘ٙٔٗٓٔٞٓٙ  reason: not valid java name and contains not printable characters */
    private static String m4500(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48072));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10942));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11457));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public d(Context context) {
        super(context);
        this.f5452c = null;
        this.f5452c = context;
    }

    @Override // com.jg.ids.g
    protected final Intent a() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(m4500("뮫⫑Ⲭ\uffd1뮠⫛Ⲹﾋ뮩⫎⳯ﾐ뮸⫛ⲯﾖ뮬").intern(), m4500("뮫⫑Ⲭ\uffd1뮠⫛Ⲹﾋ뮩⫎⳯ﾐ뮸⫛ⲯﾖ뮬⪐Ⲉﾛ뮭⫐ⲵﾖ뮮⫇Ⲓﾚ뮺⫈Ⲩﾜ뮭").intern()));
        intent.setAction(m4500("뮩⫝ⲵﾖ뮧⫐⳯ﾜ뮧⫓⳯ﾗ뮭⫇ⲵﾞ뮸⪐Ⲯﾏ뮭⫐Ⲩﾛ믦⫱ⲑﾺ뮆⫡Ⲉﾻ뮗⫭Ⲅﾭ뮞⫷Ⲃﾺ").intern());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jg.ids.g
    public final void a(IBinder iBinder) {
        try {
            a a2 = b.a(iBinder);
            String a3 = a(this.f5452c, a2, m4500("뮉⫫Ⲉﾻ").intern());
            String a4 = a(this.f5452c, a2, m4500("뮇⫫Ⲉﾻ").intern());
            String a5 = a(this.f5452c, a2, m4500("뮌⫫Ⲉﾻ").intern());
            a(a3);
            b(a5);
            c(a4);
            b();
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jg.ids.f
    public final boolean d(Context context) {
        boolean z = true;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(m4500("뮫⫑Ⲭ\uffd1뮠⫛Ⲹﾋ뮩⫎⳯ﾐ뮸⫛ⲯﾖ뮬").intern(), 0);
            if (Build.VERSION.SDK_INT >= 28) {
                if (packageInfo == null || packageInfo.getLongVersionCode() < 1) {
                    z = false;
                }
            } else if (packageInfo == null || packageInfo.versionCode <= 0) {
                z = false;
            }
            return z;
        } catch (Throwable th) {
            return false;
        }
    }

    private String a(Context context, a aVar, String str) {
        if (context == null || aVar == null || !d(context)) {
            return "";
        }
        if (TextUtils.isEmpty(this.f5451b)) {
            try {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                if (signatureArr != null && signatureArr.length > 0) {
                    try {
                        byte[] digest = MessageDigest.getInstance(m4500("뮛⫶Ⲁￎ").intern()).digest(signatureArr[0].toByteArray());
                        StringBuilder sb = new StringBuilder();
                        for (byte b2 : digest) {
                            sb.append(Integer.toHexString((b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) | ISdkLite.REGION_UNSET).substring(1, 3));
                        }
                        this.f5451b = sb.toString();
                    } catch (Throwable th) {
                        return "";
                    }
                }
            } catch (Throwable th2) {
                return "";
            }
        }
        return aVar.a(context.getPackageName(), this.f5451b, str);
    }
}

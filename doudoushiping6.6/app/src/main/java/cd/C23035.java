package cd;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.socialize.net.dplus.C16398a;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̙̙̙̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C23035 {
    private static final String TAG = "Share2";

    /* renamed from: ̖̖̖̗̙̙̙  reason: not valid java name and contains not printable characters */
    private String f69734;

    /* renamed from: ̖̙̖̗̖̖̖  reason: not valid java name and contains not printable characters */
    private Activity f69735;

    /* renamed from: ̖̙̖̗̖̗̗  reason: not valid java name and contains not printable characters */
    private String f69736;

    /* renamed from: ̖̙̖̗̙̗̗  reason: not valid java name and contains not printable characters */
    private boolean f69737;

    /* renamed from: ̖̙̙̗̖̙̗  reason: not valid java name and contains not printable characters */
    private String f69738;

    /* renamed from: ̖̙̙̗̙̙̗  reason: not valid java name and contains not printable characters */
    private Uri f69739;

    /* renamed from: ̙̖̖̙̗̗̖  reason: not valid java name and contains not printable characters */
    private String f69740;

    /* renamed from: ̙̙̖̗̖̗̗  reason: not valid java name and contains not printable characters */
    private String f69741;

    /* renamed from: ̙̙̙̗̙̙̙  reason: not valid java name and contains not printable characters */
    private int f69742;

    private C23035(@AbstractC22905 C23040 r2) {
        Activity activity;
        String str;
        String str2;
        Uri uri;
        String str3;
        String str4;
        String str5;
        int i;
        boolean z;
        activity = r2.f69753;
        this.f69735 = activity;
        str = r2.f69756;
        this.f69738 = str;
        str2 = r2.f69752;
        this.f69734 = str2;
        uri = r2.f69757;
        this.f69739 = uri;
        str3 = r2.f69759;
        this.f69740 = str3;
        str4 = r2.f69754;
        this.f69736 = str4;
        str5 = r2.f69758;
        this.f69741 = str5;
        i = r2.f69760;
        this.f69742 = i;
        z = r2.f69755;
        this.f69737 = z;
    }

    /* renamed from: ̙̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    public void m73453() {
        if (m73452()) {
            Intent intent = m73451();
            if (intent == null) {
                Log.e(CryptoBox.decrypt("E75DD5C254F92DF0"), CryptoBox.decrypt("229DD51A81E5399E4684D78E21ABC91E5570999928FAE63D"));
                return;
            }
            if (this.f69734 == null) {
                this.f69734 = "";
            }
            if (this.f69737) {
                intent = Intent.createChooser(intent, this.f69734);
            }
            if (intent.resolveActivity(this.f69735.getPackageManager()) != null) {
                try {
                    if (this.f69742 != -1) {
                        this.f69735.startActivityForResult(intent, this.f69742);
                    } else {
                        this.f69735.startActivity(intent);
                    }
                } catch (Exception e) {
                    Log.e(CryptoBox.decrypt("E75DD5C254F92DF0"), Log.getStackTraceString(e));
                }
            }
        }
    }

    /* renamed from: ̙̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    private Intent m73451() {
        Intent intent = new Intent();
        intent.setAction(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672CC883835ACD83E891AD3799AF97A67F7"));
        intent.addFlags(C16398a.f51297ad);
        intent.addCategory(CryptoBox.decrypt("F955D6CD6E76262AB0BB177417B0F4E900F4BCBADC2A72B1B7A2E3CAD4CD7331"));
        if (!TextUtils.isEmpty(this.f69736) && !TextUtils.isEmpty(this.f69741)) {
            intent.setComponent(new ComponentName(this.f69736, this.f69741));
        }
        String str = this.f69738;
        char c = 65535;
        switch (str.hashCode()) {
            case -661257167:
                if (str.equals("audio/*")) {
                    c = 2;
                    break;
                }
                break;
            case 41861:
                if (str.equals(AbstractC23039.f69749)) {
                    c = 4;
                    break;
                }
                break;
            case 452781974:
                if (str.equals("video/*")) {
                    c = 3;
                    break;
                }
                break;
            case 817335912:
                if (str.equals(CryptoBox.decrypt("A83504E0C4D94844A73DAD92F0AFB5AC"))) {
                    c = 0;
                    break;
                }
                break;
            case 1911932022:
                if (str.equals("image/*")) {
                    c = 1;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                intent.putExtra(CryptoBox.decrypt("F955D6CD6E76262AB26C4420649E06138D234D81DABAF7CA0E9BC9667A4A532D"), this.f69740);
                intent.setType(CryptoBox.decrypt("A83504E0C4D94844A73DAD92F0AFB5AC"));
                return intent;
            case 1:
            case 2:
            case 3:
            case 4:
                intent.setAction(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672CC883835ACD83E891AD3799AF97A67F7"));
                intent.addCategory(CryptoBox.decrypt("F955D6CD6E76262AB0BB177417B0F4E900F4BCBADC2A72B1B7A2E3CAD4CD7331"));
                intent.setType(this.f69738);
                intent.putExtra(CryptoBox.decrypt("F955D6CD6E76262AB26C4420649E0613BEB077357DFB74DE735C91ED866341DA"), this.f69739);
                intent.addFlags(C16398a.f51297ad);
                intent.addFlags(1);
                String decrypt = CryptoBox.decrypt("E75DD5C254F92DF0");
                Log.d(decrypt, CryptoBox.decrypt("07EE038BE9C8EC4CD3423055BA1B08E0") + this.f69739.toString());
                if (Build.VERSION.SDK_INT > 19) {
                    return intent;
                }
                for (ResolveInfo resolveInfo : this.f69735.getPackageManager().queryIntentActivities(intent, 65536)) {
                    this.f69735.grantUriPermission(resolveInfo.activityInfo.packageName, this.f69739, 1);
                }
                return intent;
            default:
                String decrypt2 = CryptoBox.decrypt("E75DD5C254F92DF0");
                Log.e(decrypt2, this.f69738 + CryptoBox.decrypt("1317766E6259E83043CC11EA7F7C86D26DA99304E36C2D76A41C7238BE3CE1A1"));
                return null;
        }
    }

    /* renamed from: ̙̙̙̙̙̗  reason: not valid java name and contains not printable characters */
    private boolean m73452() {
        if (this.f69735 == null) {
            Log.e(CryptoBox.decrypt("E75DD5C254F92DF0"), CryptoBox.decrypt("97745B701803821F4B0400CEF14AEAB87126529B8EEF34F4"));
            return false;
        } else if (TextUtils.isEmpty(this.f69738)) {
            Log.e(CryptoBox.decrypt("E75DD5C254F92DF0"), CryptoBox.decrypt("6F26F074A06EF9E94BCF9D07875834B24D4683BEE4F9844132FDA71B26DB0884"));
            return false;
        } else if (CryptoBox.decrypt("A83504E0C4D94844A73DAD92F0AFB5AC").equals(this.f69738)) {
            if (!TextUtils.isEmpty(this.f69740)) {
                return true;
            }
            Log.e(CryptoBox.decrypt("E75DD5C254F92DF0"), CryptoBox.decrypt("C17BA30A1506D2F771E950BAF7DB22435950753DEFBB95005CA33C38C890BE87"));
            return false;
        } else if (this.f69739 != null) {
            return true;
        } else {
            Log.e(CryptoBox.decrypt("E75DD5C254F92DF0"), CryptoBox.decrypt("E4F3FAB5B9F5BE722F26141E2BD655F443D6D05E514C489A114C45BA70CC1673"));
            return false;
        }
    }
}

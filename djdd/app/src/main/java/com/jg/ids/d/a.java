package com.jg.ids.d;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class a extends com.jg.ids.a {

    /* renamed from: b  reason: collision with root package name */
    private static final Uri f5441b = Uri.parse(m4485("ᕌⰵ墩ﾋᕊⰴ墳ￅᔀⱵ墤ﾑᔁⰴ墲ﾝᕆⰻ壩ﾖᕋⰿ墩ﾋᕆⰮ墾\uffd0ᕆⰾ墢ﾑᕛⰳ墳ﾆ").intern());

    /* renamed from: ًًٌٌٌٌََُُُِّّّّٜٕٛٙٙٗٗٞٗٔٗٗٞٓٓٙ٘٘ٚٛٚٔ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m4485(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5423));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11354));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22727));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍَََُُِِِّْٖٜٜٜٜٕٟٕٓٚٛٔٔٞٔٓٗٔٔٚٗٗ٘ٛٔ  reason: not valid java name and contains not printable characters */
    private static int m4486(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1790751689;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public a(Context context) {
        super(context, m4485("ᕁ\u2c2f墥ﾖᕎⰅ墳ﾗᕝⰿ墦ﾛ").intern());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jg.ids.a
    public final void a(Message message) {
        String str = null;
        if (message != null) {
            try {
                if (message.what == 0) {
                    int i2 = message.getData().getInt(m4485("ᕛⰣ墷ﾚ").intern(), -1);
                    String str2 = "";
                    switch (i2) {
                        case 0:
                            str2 = m4485("ᕈⰿ墳ﾰᕮⰓ境").intern();
                            break;
                        case 1:
                            str2 = m4485("ᕈⰿ墳ﾩᕮⰓ境").intern();
                            str = this.f5453a.getPackageName();
                            break;
                        case 2:
                            str2 = m4485("ᕈⰿ墳ﾾᕮⰓ境").intern();
                            str = this.f5453a.getPackageName();
                            break;
                    }
                    a(i2, a(this.f5453a, str2, str));
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // com.jg.ids.a
    protected final void b() {
        a(2);
        a(0);
        a(1);
    }

    private void a(int i2) {
        try {
            Message a2 = a();
            a2.what = 0;
            Bundle bundle = new Bundle();
            bundle.putInt(m4485("ᕛⰣ墷ﾚ").intern(), i2);
            a2.setData(bundle);
            b(a2);
        } catch (Throwable th) {
        }
    }

    private static String a(Context context, String str, String str2) {
        Bundle call;
        if (context == null) {
            return "";
        }
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                ContentProviderClient acquireContentProviderClient = context.getContentResolver().acquireContentProviderClient(f5441b);
                if (acquireContentProviderClient == null) {
                    return "";
                }
                call = acquireContentProviderClient.call(str, str2, null);
                if (Build.VERSION.SDK_INT >= 24) {
                    acquireContentProviderClient.close();
                } else {
                    acquireContentProviderClient.release();
                }
            } else {
                call = context.getContentResolver().call(f5441b, str, str2, (Bundle) null);
            }
            if (call != null && call.getInt(m4485("ᕌⰵ墣ﾚ").intern(), -1) == 0) {
                return call.getString(m4485("ᕆⰾ").intern());
            }
        } catch (Throwable th) {
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jg.ids.a
    public final void a(int i2, String str) {
        switch (i2) {
            case 0:
                a(new b(this, str));
                return;
            case 1:
                a(new c(this, str));
                return;
            case 2:
                a(new d(this, str));
                return;
            default:
                return;
        }
    }
}

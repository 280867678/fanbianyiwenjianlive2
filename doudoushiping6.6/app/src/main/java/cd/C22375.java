package cd;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̗̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22375 {
    /* renamed from: ̗̙̗  reason: not valid java name and contains not printable characters */
    public static boolean m72681(Context context, String str) {
        Intent intent = new Intent();
        intent.setData(Uri.parse(CryptoBox.decrypt("A0FFA2DBC8E4C73A6B989DD27B86D91AC7C46213955122326DF82D6F5013E959D996ED638D73EE3CEEB431ED574A78ED2379202E1F366B6C7ED4D57E5799C00D51767146A64E78A0950FEB52E4F1D0C19F4F4FAC3DE0D8516C77B2C143F3E65AED4BCB4EEFCDE532CE811E314EE08727") + str));
        try {
            context.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}

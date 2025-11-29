package cd;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import com.cloudinject.feature.App;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̗̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22368 {
    @SuppressLint({"NewApi"})
    /* renamed from: ̗̗̗̖  reason: not valid java name and contains not printable characters */
    public static void m72669(String str) {
        Context context = App.getContext();
        if (Build.VERSION.SDK_INT >= 11) {
            ((ClipboardManager) context.getSystemService(CryptoBox.decrypt("2DE9081F7D1FE6F61DD4DF4DBBC0D714"))).setPrimaryClip(ClipData.newPlainText(CryptoBox.decrypt("44F62FDFFBFD24BE"), str));
        } else {
            ((android.text.ClipboardManager) context.getSystemService(CryptoBox.decrypt("2DE9081F7D1FE6F61DD4DF4DBBC0D714"))).setText(str);
        }
    }
}

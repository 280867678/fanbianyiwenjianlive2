package cd;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.support.p019v4.content.FileProvider;
import android.util.Pair;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̖̙̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22361 {
    /* renamed from: ̗̙ */
    public static void m69629(Activity activity, String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            Intent intent = new Intent();
            intent.setAction(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672E335C16AE8B38CDE5D74F2B17443C45E"));
            intent.setFlags(1);
            intent.addFlags(C16398a.f51297ad);
            intent.setDataAndType(FileProvider.getUriForFile(activity, activity.getPackageName() + CryptoBox.decrypt("0AE6A788DFDCDA3D50B9C86353873E07"), new File(str)), CryptoBox.decrypt("F3FA29A454D58C28C4F60B1B8849588F1E9B06B8F047EB523746CF510B852A0C70A2FF0BA54F1049"));
            activity.startActivity(intent);
            return;
        }
        Intent intent2 = new Intent();
        intent2.setAction(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672E335C16AE8B38CDE5D74F2B17443C45E"));
        intent2.setDataAndType(Uri.parse(CryptoBox.decrypt("0BB7FC853A506591") + str), CryptoBox.decrypt("F3FA29A454D58C28C4F60B1B8849588F1E9B06B8F047EB523746CF510B852A0C70A2FF0BA54F1049"));
        activity.startActivity(intent2);
    }

    /* renamed from: ̗̗ */
    public static void m69630(@AbstractC22905 Context context, @AbstractC22905 String str) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(CryptoBox.decrypt("DD2C1288424038527C874A63AB96E4063D0FA5C4142F9205"), CryptoBox.decrypt("DD2C1288424038527C874A63AB96E4063309B4C99DD8B49990E3AE897DCF5565DAEE2E69BFB760F6")));
        arrayList.add(new Pair(CryptoBox.decrypt("65B379CBCF5AC43FD2A3BF9F8D4786A9"), CryptoBox.decrypt("65B379CBCF5AC43FFFE8533B838B6BF7D7A1D9F8C0FC6D47514ECDD3C9DA0CE3")));
        arrayList.add(new Pair(CryptoBox.decrypt("886194D4CE5867EE342728AF3077B62C"), CryptoBox.decrypt("886194D4CE5867EE456A6C74E6D6715B6B7BC4989EFF3AC239F52C28597A2210")));
        arrayList.add(new Pair(CryptoBox.decrypt("412D01ADE25E2754E82CF9AD928BC2537CB65CB45902FFC0"), CryptoBox.decrypt("412D01ADE25E2754E82CF9AD928BC25332393E2D72D087BB4BEFB03036BE5BB0")));
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z = false;
                break;
            }
            Pair pair = (Pair) it2.next();
            Intent intent = new Intent();
            intent.setAction(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672E335C16AE8B38CDE5D74F2B17443C45E"));
            intent.setData(Uri.parse(str));
            intent.addFlags(C16398a.f51297ad);
            intent.setClassName((String) pair.first, (String) pair.second);
            try {
                context.startActivity(intent);
                z = true;
                break;
            } catch (Throwable unused) {
            }
        }
        if (!z) {
            Intent intent2 = new Intent();
            intent2.setAction(CryptoBox.decrypt("F955D6CD6E76262A237F1EF828990672E335C16AE8B38CDE5D74F2B17443C45E"));
            intent2.setData(Uri.parse(str));
            intent2.addFlags(C16398a.f51297ad);
            try {
                context.startActivity(intent2);
            } catch (Throwable unused2) {
            }
        }
    }
}

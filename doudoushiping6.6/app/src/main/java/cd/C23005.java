package cd;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̙̙̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C23005 {
    public static int INPUT_CONTENT_GRANT_READ_URI_PERMISSION = 1;

    /* renamed from: ̖̖̗̗̗̖  reason: not valid java name and contains not printable characters */
    private static final String f69722 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";

    /* renamed from: ̖̖̗̗̗̗  reason: not valid java name and contains not printable characters */
    private static final String f69723 = "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";

    /* renamed from: ̖̗̙̙̖̙  reason: not valid java name and contains not printable characters */
    private static final String f69724 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";

    /* renamed from: ̖̙̗̖̗̙  reason: not valid java name and contains not printable characters */
    private static final String f69725 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";

    /* renamed from: ̖̙̗̙̙̖  reason: not valid java name and contains not printable characters */
    private static final String f69726 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";

    /* renamed from: ̙̖̗̙̗̖  reason: not valid java name and contains not printable characters */
    private static final String f69727 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";

    /* renamed from: ̙̙̗̗̖̙  reason: not valid java name and contains not printable characters */
    private static final String f69728 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public static boolean m68710(@AbstractC22926 String str, @AbstractC22905 Bundle bundle, @AbstractC22905 AbstractC23009 r9) {
        Throwable th;
        ResultReceiver resultReceiver;
        if (!TextUtils.equals(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FA35F3180E5C15E303C05CC5BF89A280058E766394CAE0D07"), str) || bundle == null) {
            return false;
        }
        try {
            resultReceiver = (ResultReceiver) bundle.getParcelable(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FC23C99DC4DFCD79C03FD2A5ECE35B94BAD9DF0DC9F7B4A5836BBC1B0A94368E4"));
            try {
                boolean z = r9.m68708(new C23008((Uri) bundle.getParcelable(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FC23C99DC4DFCD79C6670A169C2BC92EE")), (ClipDescription) bundle.getParcelable(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FC23C99DC4DFCD79C1B8210511AEAB758364AF5A5D87A3723")), (Uri) bundle.getParcelable(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FC23C99DC4DFCD79C436C7FF3E083CA8E368A5EE1BEDD3293"))), bundle.getInt(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FC23C99DC4DFCD79CA5914B8C0437A9CBB2F9B347E41AAB4B")), (Bundle) bundle.getParcelable(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FC23C99DC4DFCD79C7EFDE1259CA0C1E0")));
                if (resultReceiver != null) {
                    resultReceiver.send(z ? 1 : 0, null);
                }
                return z;
            } catch (Throwable th2) {
                th = th2;
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            resultReceiver = null;
        }
    }

    /* renamed from: ̗ */
    public static boolean m68712(@AbstractC22905 InputConnection inputConnection, @AbstractC22905 EditorInfo editorInfo, @AbstractC22905 C23008 r7, int i, @AbstractC22926 Bundle bundle) {
        boolean z;
        ClipDescription description = r7.getDescription();
        String[] strArr = C22999.m68715(editorInfo);
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                z = false;
                break;
            } else if (description.hasMimeType(strArr[i2])) {
                z = true;
                break;
            } else {
                i2++;
            }
        }
        if (!z) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 25) {
            return inputConnection.commitContent((InputContentInfo) r7.unwrap(), i, bundle);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FC23C99DC4DFCD79C6670A169C2BC92EE"), r7.getContentUri());
        bundle2.putParcelable(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FC23C99DC4DFCD79C1B8210511AEAB758364AF5A5D87A3723"), r7.getDescription());
        bundle2.putParcelable(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FC23C99DC4DFCD79C436C7FF3E083CA8E368A5EE1BEDD3293"), r7.getLinkUri());
        bundle2.putInt(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FC23C99DC4DFCD79CA5914B8C0437A9CBB2F9B347E41AAB4B"), i);
        bundle2.putParcelable(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FC23C99DC4DFCD79C7EFDE1259CA0C1E0"), bundle);
        return inputConnection.performPrivateCommand(CryptoBox.decrypt("F955D6CD6E76262A70248D5F5D7B37FF410CC0E063B71D924B4A4A8AF26D6A6D08EA89B90B14638318886CDB91C1C3FC9D131691C2B40C7FA35F3180E5C15E303C05CC5BF89A280058E766394CAE0D07"), bundle2);
    }

    @AbstractC22905
    /* renamed from: ̗ */
    public static InputConnection m68711(@AbstractC22905 InputConnection inputConnection, @AbstractC22905 EditorInfo editorInfo, @AbstractC22905 AbstractC23009 r5) {
        if (inputConnection == null) {
            throw new IllegalArgumentException(CryptoBox.decrypt("2C7740E7F67CA8675C97A3925D7D2E92A4800C2B9E207EBC05547C491089889438936D0304F125CA"));
        } else if (editorInfo == null) {
            throw new IllegalArgumentException(CryptoBox.decrypt("916CD8A21F6E963CF492C2903D7DC57C3C33F26B18EC28407276AB60661D9DF0"));
        } else if (r5 == null) {
            throw new IllegalArgumentException(CryptoBox.decrypt("3F4DAA338F64B804AC84CD6827941474446E9C9DC9AC3D6695B8FED121AD72CDDDF284C4D2CCEB32EE617A44664AF11D"));
        } else if (Build.VERSION.SDK_INT >= 25) {
            return new C23004(inputConnection, false, r5);
        } else {
            return C22999.m68715(editorInfo).length == 0 ? inputConnection : new C23003(inputConnection, false, r5);
        }
    }
}

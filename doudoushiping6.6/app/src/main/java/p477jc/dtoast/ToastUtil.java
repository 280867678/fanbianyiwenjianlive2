package p477jc.dtoast;

import android.content.Context;
import co.tinode.tinodesdk.C1908R;

/* renamed from: jc.dtoast.ToastUtil */
/* loaded from: classes3.dex */
public class ToastUtil {
    public static void show(Context context, String str) {
        if (context != null && str != null) {
            DToast.make(context).setText(C1908R.C1911id.tv_content_default, str).setGravity(17, 0, 240).show();
        }
    }

    public static void cancelAll() {
        DToast.cancel();
    }
}

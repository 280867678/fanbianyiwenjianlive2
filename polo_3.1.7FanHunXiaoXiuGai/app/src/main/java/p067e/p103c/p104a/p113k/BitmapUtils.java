package p067e.p103c.p104a.p113k;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import p067e.p103c.p104a.Config;
import p067e.p130f.p131a.p135d.ToastUtil;

/* renamed from: e.c.a.k.g */
/* loaded from: classes.dex */
public class BitmapUtils {
    /* renamed from: a */
    public static boolean m9499a(Bitmap bitmap, String str, Context context) {
        try {
            String str2 = Config.f12187h;
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            Log.i("SaveImg", "file uri==>" + str2);
            File file2 = new File(str2 + File.separator + str);
            if (file2.exists()) {
                ToastUtil.m9102c(context, "該圖片已存在");
                return false;
            } else if (bitmap == null) {
                return false;
            } else {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(file2));
                context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file2)));
                return true;
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
}

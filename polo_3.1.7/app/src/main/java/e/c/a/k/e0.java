package e.c.a.k;

import android.support.transition.Transition;
import android.text.TextUtils;
import com.blmvl.blvl.bean.AppConfig;
import com.luck.picture.lib.config.PictureConfig;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.HttpParams;
import java.io.File;

/* compiled from: UploadImgUtil.java */
/* loaded from: classes.dex */
public class e0 {
    public static HttpParams a(File file) {
        return a(CacheEntity.HEAD, "", file);
    }

    public static String b() {
        String imgUploadUrl = AppConfig.getInstance().getConfig().getImgUploadUrl();
        if (imgUploadUrl.contains("imgUpload.php")) {
            return imgUploadUrl;
        }
        return imgUploadUrl + "imgUpload.php";
    }

    public static HttpParams a(String str, String str2, File file) {
        StringBuilder sb = new StringBuilder("id=");
        if (TextUtils.isEmpty(str2)) {
            str2 = a();
        }
        sb.append(str2);
        sb.append("&position=");
        sb.append(str);
        sb.append("132f1537f85scxpcm59f7e318b9epa51");
        String c2 = q.a().c(sb.toString());
        HttpParams httpParams = new HttpParams();
        httpParams.put(Transition.MATCH_ID_STR, str2, new boolean[0]);
        httpParams.put(PictureConfig.EXTRA_POSITION, str, new boolean[0]);
        httpParams.put("cover", file);
        httpParams.put("sign", c2, new boolean[0]);
        return httpParams;
    }

    public static HttpParams b(File file) {
        return a("xiao", "", file);
    }

    public static String a() {
        return "boluo_" + System.currentTimeMillis() + "_" + ((int) (((Math.random() * 9.0d) + 1.0d) * 1000.0d));
    }
}

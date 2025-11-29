package e.c.a;

import android.os.Environment;
import com.blmvl.blvl.AppContext;
import com.luck.picture.lib.config.PictureConfig;
import java.io.File;

/* compiled from: Config.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static String f7928a = "http://api.myb6api.com:8080/api.php";

    /* renamed from: b  reason: collision with root package name */
    public static String f7929b = "http://api.myb6api.org:8080/api.php";

    /* renamed from: c  reason: collision with root package name */
    public static String f7930c = "http://api.myb6api.xyz:8080/api.php";

    /* renamed from: d  reason: collision with root package name */
    public static final String f7931d = AppContext.a().getFilesDir().getAbsolutePath();

    /* renamed from: e  reason: collision with root package name */
    public static final String f7932e = f7931d + "/apk/";

    /* renamed from: f  reason: collision with root package name */
    public static final String f7933f = File.separator + "boluovl";

    /* renamed from: g  reason: collision with root package name */
    public static final String f7934g = Environment.getExternalStorageDirectory().getAbsolutePath() + f7933f;

    /* renamed from: h  reason: collision with root package name */
    public static final String f7935h = f7934g + File.separator + "share";

    /* renamed from: i  reason: collision with root package name */
    public static final String f7936i = f7934g + File.separator + PictureConfig.IMAGE;
    public static final String j = f7934g + File.separator + "image_cache";
}

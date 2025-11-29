package cn.tillusory.sdk;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.tillusory.sdk.bean.C1545a;
import cn.tillusory.sdk.common.C1548b;
import cn.tillusory.sdk.library.JniMethod;
import cn.tillusory.sdk.net.C1554S;
import cn.tillusory.sdk.net.C1555a;
import com.google.gson.Gson;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TiSDK {

    /* renamed from: a */
    private static final TiSDK f7342a = new TiSDK();

    /* renamed from: c */
    private Context f7344c;

    /* renamed from: b */
    private final String f7343b = "TiSDK";

    /* renamed from: d */
    private final C1545a f7345d = new C1545a();

    @Keep
    /* loaded from: classes.dex */
    public interface TiInitCallback {
        void failure();

        void success();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.sdk.TiSDK$a */
    /* loaded from: classes.dex */
    public class C1541a implements TiInitCallback {
        C1541a() {
        }

        @Override // cn.tillusory.sdk.TiSDK.TiInitCallback
        public void failure() {
        }

        @Override // cn.tillusory.sdk.TiSDK.TiInitCallback
        public void success() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.tillusory.sdk.TiSDK$b */
    /* loaded from: classes.dex */
    public class C1542b implements C1555a.AbstractC1558c {

        /* renamed from: a */
        final /* synthetic */ TiInitCallback f7346a;

        C1542b(TiInitCallback tiInitCallback) {
            this.f7346a = tiInitCallback;
        }

        @Override // cn.tillusory.sdk.net.C1555a.AbstractC1558c
        /* renamed from: a */
        public void mo17449a() {
        }

        @Override // cn.tillusory.sdk.net.C1555a.AbstractC1558c
        /* renamed from: a */
        public void mo17448a(String str) {
            C1545a aVar;
            int i;
            try {
                JSONObject jSONObject = new JSONObject(str);
                int i2 = jSONObject.getInt(JThirdPlatFormInterface.KEY_CODE);
                C1554S s = (C1554S) new Gson().fromJson(jSONObject.getString("body"), (Class<Object>) C1554S.class);
                TiSDK.f7342a.f7345d.m17468a(s.getToast());
                if (i2 != 10001) {
                    switch (i2) {
                        case 22002:
                            TiSDK.f7342a.f7345d.m17470a(-102);
                            break;
                        case 22003:
                            TiSDK.f7342a.f7345d.m17470a(-108);
                            break;
                        case 22004:
                            TiSDK.f7342a.f7345d.m17470a(-109);
                            break;
                        case 22005:
                            TiSDK.f7342a.f7345d.m17470a(-107);
                            break;
                        case 22006:
                            TiSDK.f7342a.f7345d.m17470a(-104);
                            break;
                        case 22007:
                            TiSDK.f7342a.f7345d.m17470a(-103);
                            break;
                        default:
                            aVar = TiSDK.f7342a.f7345d;
                            i = JniMethod.init(null, TiSDK.f7342a.f7344c, C1544a.m17475k(TiSDK.f7342a.f7344c));
                            break;
                    }
                    if (!(TiSDK.f7342a.f7345d.m17471a() == 100 || TiSDK.f7342a.f7345d.m17471a() == 101)) {
                        this.f7346a.failure();
                        return;
                    }
                    this.f7346a.success();
                }
                if (C1544a.f7352b.isEmpty()) {
                    C1544a.f7352b = s.getUrl();
                }
                aVar = TiSDK.f7342a.f7345d;
                i = JniMethod.init(s.getEncryptKey(), TiSDK.f7342a.f7344c, C1544a.m17475k(TiSDK.f7342a.f7344c));
                aVar.m17470a(i);
                if (TiSDK.f7342a.f7345d.m17471a() == 100) {
                    this.f7346a.failure();
                    return;
                }
                this.f7346a.success();
            } catch (JSONException unused) {
                TiSDK.f7342a.f7345d.m17470a(JniMethod.init(null, TiSDK.f7342a.f7344c, C1544a.m17475k(TiSDK.f7342a.f7344c)));
                if (TiSDK.f7342a.f7345d.m17471a() == 100 || TiSDK.f7342a.f7345d.m17471a() == 101) {
                    this.f7346a.success();
                } else {
                    this.f7346a.failure();
                }
            }
        }

        @Override // cn.tillusory.sdk.net.C1555a.AbstractC1558c
        public void failure() {
            TiSDK.f7342a.f7345d.m17470a(JniMethod.init(null, TiSDK.f7342a.f7344c, C1544a.m17475k(TiSDK.f7342a.f7344c)));
            if (TiSDK.f7342a.f7345d.m17471a() == 100 || TiSDK.f7342a.f7345d.m17471a() == 101) {
                this.f7346a.success();
            } else {
                this.f7346a.failure();
            }
        }
    }

    private TiSDK() {
    }

    @Keep
    public static String getGesturePath(Context context) {
        return C1544a.m17483c(context);
    }

    @Keep
    public static String getGestureUrl() {
        return C1544a.f7352b + "gesture";
    }

    @Keep
    public static String getGiftPath(Context context) {
        return C1544a.m17482d(context);
    }

    @Keep
    public static String getGiftUrl() {
        return C1544a.f7352b + "gift";
    }

    @Keep
    public static String getGreenScreenPath(Context context) {
        return C1544a.m17481e(context);
    }

    @Keep
    public static String getGreenScreenUrl() {
        return C1544a.f7352b + "greenscreen";
    }

    @Keep
    public static TiSDK getInstance() {
        return f7342a;
    }

    @Keep
    public static String getInteractionPath(Context context) {
        return C1544a.m17480f(context);
    }

    @Keep
    public static String getInteractionUrl() {
        return C1544a.f7352b + "interaction";
    }

    @Keep
    public static String getMakeupPath(Context context) {
        return C1544a.m17479g(context);
    }

    @Keep
    public static String getMakeupUrl() {
        return C1544a.f7352b + "makeup";
    }

    @Keep
    public static String getMaskPath(Context context) {
        return C1544a.m17478h(context);
    }

    @Keep
    public static String getMaskUrl() {
        return C1544a.f7352b + "mask";
    }

    @Keep
    public static String getModelPath(Context context) {
        return C1544a.m17477i(context);
    }

    @Keep
    public static String getPortraitPath(Context context) {
        return C1544a.m17476j(context);
    }

    @Keep
    public static String getPortraitUrl() {
        return C1544a.f7352b + "portrait";
    }

    @Keep
    public static String getResUrl(String str) {
        return C1544a.f7352b;
    }

    @Keep
    public static String getStickerPath(Context context) {
        return C1544a.m17474l(context);
    }

    @Keep
    public static String getStickerUrl() {
        return C1544a.f7352b + "sticker";
    }

    @Keep
    public static String getWatermarkPath(Context context) {
        return C1544a.m17472n(context);
    }

    @Keep
    public static String getWatermarkUrl() {
        return C1544a.f7352b + "watermark";
    }

    @Keep
    public static boolean initOffline(String str, Context context) {
        TiSDK tiSDK = f7342a;
        Context applicationContext = context.getApplicationContext();
        tiSDK.f7344c = applicationContext;
        C1548b.m17464a(applicationContext);
        C1545a aVar = tiSDK.f7345d;
        Context context2 = tiSDK.f7344c;
        aVar.m17470a(JniMethod.init(str, context2, C1544a.m17475k(context2)));
        return tiSDK.f7345d.m17471a() == 100 || tiSDK.f7345d.m17471a() == 101;
    }

    @Keep
    public static void initSDK(@NonNull String str, @NonNull Context context) {
        initSDK(str, context, new C1541a());
    }

    @Keep
    public static void initSDK(@NonNull String str, @NonNull Context context, @NonNull TiInitCallback tiInitCallback) {
        TiSDK tiSDK = f7342a;
        Context applicationContext = context.getApplicationContext();
        tiSDK.f7344c = applicationContext;
        C1548b.m17464a(applicationContext);
        C1555a.m17455a().m17452a(str, new C1542b(tiInitCallback));
    }

    @Keep
    public static void setLog(boolean z) {
        C1544a.f7351a = z;
    }

    @Keep
    public static void setResUrl(String str) {
        C1544a.f7352b = str;
    }

    /* renamed from: b */
    public Context m17487b() {
        return this.f7344c;
    }
}

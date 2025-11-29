package tencent.p478ok;

import android.os.Build;
import android.util.Log;
import com.qq.ssw.v2.nidongde.regou.api.model.request.ReGouActiveUserRequest;
import java.util.Objects;
import java.util.concurrent.Callable;
import tencent.p127dc.C1526e0;
import tencent.p583s1.outline;
import tencent.p605sn.XJUtil;
import tencent.p633tk.ReGou_MD5Utils;
import tencent.p703vs.C5964j;

/* compiled from: lambda */
/* renamed from: tencent.ok.a */
/* loaded from: classes.dex */
public final /* synthetic */ class CallableC4166a implements Callable {

    /* renamed from: a */
    public static final /* synthetic */ CallableC4166a f16477a = new CallableC4166a();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        boolean z = true;
        String str2 = "";
        int i = 1;
        while (i <= 3) {
            C1526e0.f7561d = ReGou_MD5Utils.m3297a(XJUtil.m3454x(16));
            StringBuilder T = outline.m3646T("android;");
            T.append(Build.BRAND);
            T.append(";");
            T.append(Build.MODEL);
            T.append(";android");
            T.append(Build.VERSION.RELEASE);
            C1526e0.f7562e = T.toString();
            C1526e0.f7564g = C1526e0.f7565h + '/' + ((Object) C1526e0.f7559b) + " (Linux;Android " + ((Object) str) + ") " + ((Object) "ExoPlayerLib/2.16.0");
            try {
                Objects.requireNonNull(ReGouApi.f16492a);
                ReGouApi nVar = ReGouApi.C4179a.f16494b;
                C5964j.m2155c(nVar);
                Object b = nVar.m5311e(new ReGouActiveUserRequest(null, 1, null)).m3712c(C4169d.f16480a).m3713b();
                C5964j.m2154d(b, "ReGouApi.api!!.login()\n …          }.blockingGet()");
                str2 = (String) b;
            } catch (Exception unused) {
                str2 = "";
            }
            if (str2.length() > 0) {
                break;
            }
            i++;
        }
        if (str2.length() != 0) {
            z = false;
        }
        if (!z) {
            C1526e0.f7560c = str2;
            return Integer.valueOf(Log.d("ReGouAccountRepo", "regou auto login success after " + i + " times"));
        }
        Log.d("ReGouAccountRepo", "regou auto login failed after " + i + " times");
        throw new IllegalArgumentException("re gou auto reLogin failed after 3 times");
    }
}

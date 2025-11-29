package d.e.d.a1;

import a.b.a.g0;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.webkit.WebView;
import com.duoduo.data.model.r;

/* compiled from: IChinaMobileUtils.java */
/* loaded from: classes.dex */
public interface e {
    void destroy();

    r getDefaultRing();

    WebView getWebView(Fragment fragment);

    void initWebSDK(f fVar, String str, boolean z);

    boolean isInited();

    void queryDefaultRingByApp(f fVar);

    void reset();

    void toInitAndOrderRingView(FragmentActivity fragmentActivity, String str, @g0 r rVar);

    void toOpenVipView(FragmentActivity fragmentActivity);

    void toOrderRingView(FragmentActivity fragmentActivity, @g0 r rVar);

    void toRingManagerView();
}

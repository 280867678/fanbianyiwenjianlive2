package com.seven.movie.commonres.widget.webview;

import android.os.Bundle;
import android.webkit.JavascriptInterface;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.smallweb.plugin.AppToolsPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006H\u0007R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0004¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/commonres/widget/webview/GameJavascript;", "", "platformId", "", "(I)V", "EXCHANGE", "", "LIVE_OPEN_RECHARGE", "getPlatformId", "()I", "setPlatformId", "receiveMessageFromJS", "", "jsonStr", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class GameJavascript {
    private final String EXCHANGE;
    private final String LIVE_OPEN_RECHARGE;
    private int platformId;

    public GameJavascript() {
        this(0, 1, null);
    }

    public GameJavascript(int i) {
        this.platformId = i;
        this.LIVE_OPEN_RECHARGE = "live_open_recharge";
        this.EXCHANGE = AppToolsPlugin.EXCHANGE;
    }

    public /* synthetic */ GameJavascript(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i);
    }

    public final int getPlatformId() {
        return this.platformId;
    }

    public final void setPlatformId(int i) {
        this.platformId = i;
    }

    @JavascriptInterface
    public final void receiveMessageFromJS(@NotNull String jsonStr) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        try {
            String string = new JSONObject(jsonStr).getString("action");
            if (Intrinsics.areEqual(string, this.LIVE_OPEN_RECHARGE)) {
                Bundle bundle = new Bundle();
                bundle.putInt("type", 4);
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Utils.navigation(appManager.getTopActivity(), RouterHub.PAY_VIP, bundle);
            }
            if (Intrinsics.areEqual(string, this.EXCHANGE)) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt(ApiConstant.DATA, this.platformId);
                AppManager appManager2 = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager2, "AppManager.getAppManager()");
                Utils.navigation(appManager2.getTopActivity(), RouterHub.AGENT_QUOTA_CONVERSION, bundle2);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}

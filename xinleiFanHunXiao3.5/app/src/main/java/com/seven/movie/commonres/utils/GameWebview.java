package com.seven.movie.commonres.utils;

import android.content.Context;
import android.view.ViewGroup;
import com.alipay.sdk.sys.C1031a;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.widget.PMWebview;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ,\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001ej\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\u001f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J \u0010 \u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\"2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012¨\u0006$"}, m104d2 = {"Lcom/seven/movie/commonres/utils/GameWebview;", "", "context", "Landroid/content/Context;", "webview", "Lcom/seven/movie/commonres/widget/PMWebview;", "url", "", "(Landroid/content/Context;Lcom/seven/movie/commonres/widget/PMWebview;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "height", "", "getHeight", "()I", "setHeight", "(I)V", "wHeight", "getWHeight", "setWHeight", "getWebview", "()Lcom/seven/movie/commonres/widget/PMWebview;", "setWebview", "(Lcom/seven/movie/commonres/widget/PMWebview;)V", "width", "getWidth", "setWidth", "getUrlMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getWebViewHeight", "initWebView", "", "setWidthAndHeight", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class GameWebview {
    @NotNull
    private Context context;
    private int height;
    private int wHeight;
    @NotNull
    private PMWebview webview;
    private int width;

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    public final void setContext(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final int getHeight() {
        return this.height;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    @NotNull
    public final PMWebview getWebview() {
        return this.webview;
    }

    public final void setWebview(@NotNull PMWebview pMWebview) {
        Intrinsics.checkNotNullParameter(pMWebview, "<set-?>");
        this.webview = pMWebview;
    }

    public final int getWHeight() {
        return this.wHeight;
    }

    public final void setWHeight(int i) {
        this.wHeight = i;
    }

    public GameWebview(@NotNull Context context, @NotNull PMWebview webview, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webview, "webview");
        Intrinsics.checkNotNullParameter(url, "url");
        this.context = context;
        this.webview = webview;
        setWidthAndHeight(url);
        initWebView();
    }

    private final void setWidthAndHeight(String str) {
        HashMap<String, String> urlMap = getUrlMap(str);
        try {
            String str2 = urlMap.get("width");
            Intrinsics.checkNotNull(str2);
            Intrinsics.checkNotNullExpressionValue(str2, "map[\"width\"]!!");
            this.width = Integer.parseInt(str2);
            String str3 = urlMap.get("height");
            Intrinsics.checkNotNull(str3);
            Intrinsics.checkNotNullExpressionValue(str3, "map[\"height\"]!!");
            this.height = Integer.parseInt(str3);
        } catch (Exception unused) {
            this.width = 0;
            this.height = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HashMap<String, String> getUrlMap(String str) {
        List split$default;
        List<String> split$default2;
        List split$default3;
        split$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null);
        HashMap<String, String> hashMap = new HashMap<>();
        if (split$default.size() > 1) {
            split$default2 = StringsKt__StringsKt.split$default((CharSequence) split$default.get(1), new String[]{C1031a.f565b}, false, 0, 6, (Object) null);
            for (String str2 : split$default2) {
                split$default3 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null);
                if (split$default3.size() > 1) {
                    hashMap.put(split$default3.get(0), split$default3.get(1));
                }
            }
        }
        return hashMap;
    }

    private final void initWebView() {
        ViewGroup.LayoutParams layoutParams = this.webview.getLayoutParams();
        layoutParams.height = getWebViewHeight(this.context, this.width, this.height);
        layoutParams.width = (int) DeviceUtils.getScreenWidth(this.context);
        this.wHeight = layoutParams.height;
    }

    private final int getWebViewHeight(Context context, int i, int i2) {
        return (int) ((DeviceUtils.getScreenWidth(context) / i) * i2);
    }
}

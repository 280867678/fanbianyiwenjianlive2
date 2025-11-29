package com.seven.movie.commonres.utils;

import android.content.Context;
import android.view.ViewGroup.LayoutParams;
import com.alipay.sdk.sys.a;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.widget.PMWebview;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ,\u0010\u001d\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u001ej\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\u001f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J \u0010 \u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\"2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u0012¨\u0006$"}, d2 = {"Lcom/seven/movie/commonres/utils/GameWebview;", "", "context", "Landroid/content/Context;", "webview", "Lcom/seven/movie/commonres/widget/PMWebview;", "url", "", "(Landroid/content/Context;Lcom/seven/movie/commonres/widget/PMWebview;Ljava/lang/String;)V", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "height", "", "getHeight", "()I", "setHeight", "(I)V", "wHeight", "getWHeight", "setWHeight", "getWebview", "()Lcom/seven/movie/commonres/widget/PMWebview;", "setWebview", "(Lcom/seven/movie/commonres/widget/PMWebview;)V", "width", "getWidth", "setWidth", "getUrlMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getWebViewHeight", "initWebView", "", "setWidthAndHeight", "CommonRes_hlwRelease"}, k = 1, mv = {1, 4, 0})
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

    public GameWebview(@NotNull Context context, @NotNull PMWebview pMWebview, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pMWebview, "webview");
        Intrinsics.checkNotNullParameter(str, "url");
        this.context = context;
        this.webview = pMWebview;
        setWidthAndHeight(str);
        initWebView();
    }

    private final void setWidthAndHeight(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r3 = r2.getUrlMap(r3);
        r0 = "width";	 Catch:{ Exception -> 0x0031 }
        r0 = r3.get(r0);	 Catch:{ Exception -> 0x0031 }
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);	 Catch:{ Exception -> 0x0031 }
        r1 = "map[\"width\"]!!";	 Catch:{ Exception -> 0x0031 }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);	 Catch:{ Exception -> 0x0031 }
        r0 = (java.lang.String) r0;	 Catch:{ Exception -> 0x0031 }
        r0 = java.lang.Integer.parseInt(r0);	 Catch:{ Exception -> 0x0031 }
        r2.width = r0;	 Catch:{ Exception -> 0x0031 }
        r0 = "height";	 Catch:{ Exception -> 0x0031 }
        r3 = r3.get(r0);	 Catch:{ Exception -> 0x0031 }
        kotlin.jvm.internal.Intrinsics.checkNotNull(r3);	 Catch:{ Exception -> 0x0031 }
        r0 = "map[\"height\"]!!";	 Catch:{ Exception -> 0x0031 }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0);	 Catch:{ Exception -> 0x0031 }
        r3 = (java.lang.String) r3;	 Catch:{ Exception -> 0x0031 }
        r3 = java.lang.Integer.parseInt(r3);	 Catch:{ Exception -> 0x0031 }
        r2.height = r3;	 Catch:{ Exception -> 0x0031 }
        goto L_0x0036;
    L_0x0031:
        r3 = 0;
        r2.width = r3;
        r2.height = r3;
    L_0x0036:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.utils.GameWebview.setWidthAndHeight(java.lang.String):void");
    }

    private final HashMap<String, String> getUrlMap(String str) {
        str = StringsKt.split$default(str, new String[]{"?"}, false, 0, 6, null);
        Object hashMap = new HashMap();
        if (str.size() > 1) {
            for (String split$default : StringsKt.split$default((CharSequence) str.get(1), new String[]{a.b}, false, 0, 6, null)) {
                List split$default2 = StringsKt.split$default(split$default, new String[]{"="}, false, 0, 6, null);
                if (split$default2.size() > 1) {
                    hashMap.put(split$default2.get(0), split$default2.get(1));
                }
            }
        }
        return hashMap;
    }

    private final void initWebView() {
        LayoutParams layoutParams = this.webview.getLayoutParams();
        layoutParams.height = getWebViewHeight(this.context, this.width, this.height);
        layoutParams.width = (int) DeviceUtils.getScreenWidth(this.context);
        this.wHeight = layoutParams.height;
    }

    private final int getWebViewHeight(Context context, int i, int i2) {
        return (int) ((DeviceUtils.getScreenWidth(context) / ((float) i)) * ((float) i2));
    }
}

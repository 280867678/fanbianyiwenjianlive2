package com.kwad.components.core.webview;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.kwad.components.core.l.p;
import com.kwad.sdk.api.core.ApiWebView;
import com.kwad.sdk.api.loader.Wrapper;

/* loaded from: classes6.dex */
public class b extends ApiWebView {

    /* renamed from: a  reason: collision with root package name */
    private boolean f2789a = true;

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.core.webview.kwai.a f2790b;

    public b(Context context) {
        super(a(Wrapper.unwrapContextIfNeed(context)));
        b();
    }

    public b(Context context, AttributeSet attributeSet) {
        super(a(Wrapper.unwrapContextIfNeed(context)), attributeSet);
        b();
    }

    public b(Context context, AttributeSet attributeSet, int i) {
        super(a(Wrapper.unwrapContextIfNeed(context)), attributeSet, i);
        b();
    }

    public b(Context context, AttributeSet attributeSet, int i, int i2) {
        super(a(Wrapper.unwrapContextIfNeed(context)), attributeSet, i, i2);
        b();
    }

    public b(Context context, AttributeSet attributeSet, int i, boolean z) {
        super(a(Wrapper.unwrapContextIfNeed(context)), attributeSet, i, z);
        b();
    }

    private static Context a(Context context) {
        return (Build.VERSION.SDK_INT < 21 || Build.VERSION.SDK_INT >= 23) ? context : context.createConfigurationContext(new Configuration());
    }

    private void b() {
        p.a(this);
        com.kwad.components.core.webview.kwai.a aVar = new com.kwad.components.core.webview.kwai.a();
        this.f2790b = aVar;
        setWebViewClient(aVar);
    }

    public final void a() {
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this);
        }
        removeAllViews();
        destroy();
    }

    @Override // android.webkit.WebView
    public void destroy() {
        if (this.f2789a) {
            super.destroy();
        }
    }

    public void setEnableDestroy(boolean z) {
        this.f2789a = z;
    }

    public void setNeedHybridLoad(boolean z) {
        this.f2790b.a(z);
    }
}

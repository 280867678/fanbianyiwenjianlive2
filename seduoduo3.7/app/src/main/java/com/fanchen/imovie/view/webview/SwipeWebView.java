package com.fanchen.imovie.view.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.view.webview.SafeWebView;
import com.tencent.smtt.sdk.WebView;
import java.util.Map;

/* loaded from: classes.dex */
public class SwipeWebView extends RelativeLayout implements SwipeRefreshLayout.OnRefreshListener, SafeWebView.OnTouchScrollListener {

    /* renamed from: a */
    public SafeWebView f13177a;

    /* renamed from: b */
    public ProgressBar f13178b;

    /* renamed from: c */
    public SwipeRefreshLayout f13179c;

    /* renamed from: d */
    public int f13180d = 0;

    /* renamed from: com.fanchen.imovie.view.webview.SwipeWebView$2 */
    /* loaded from: classes.dex */
    public class RunnableC29492 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f13181a;
        public final /* synthetic */ SwipeWebView this$0;

        @Override // java.lang.Runnable
        public void run() {
            this.this$0.f13177a.loadUrl(this.f13181a);
            SwipeWebView.m31341c(this.this$0);
        }
    }

    /* renamed from: com.fanchen.imovie.view.webview.SwipeWebView$3 */
    /* loaded from: classes.dex */
    public class RunnableC29503 implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f13182a;

        /* renamed from: b */
        public final /* synthetic */ Map f13183b;
        public final /* synthetic */ SwipeWebView this$0;

        @Override // java.lang.Runnable
        public void run() {
            this.this$0.f13177a.loadUrl(this.f13182a, this.f13183b);
            SwipeWebView.m31341c(this.this$0);
        }
    }

    /* renamed from: com.fanchen.imovie.view.webview.SwipeWebView$4 */
    /* loaded from: classes.dex */
    public class RunnableC29514 implements Runnable {
        public final /* synthetic */ SwipeWebView this$0;

        @Override // java.lang.Runnable
        public void run() {
            SwipeWebView.m31340d(this.this$0);
            this.this$0.f13177a.goBack();
        }
    }

    public SwipeWebView(Context context) {
        super(context);
        m31344a(context);
    }

    /* renamed from: c */
    public static /* synthetic */ int m31341c(SwipeWebView swipeWebView) {
        int i = swipeWebView.f13180d;
        swipeWebView.f13180d = i + 1;
        return i;
    }

    /* renamed from: d */
    public static /* synthetic */ int m31340d(SwipeWebView swipeWebView) {
        int i = swipeWebView.f13180d;
        swipeWebView.f13180d = i - 1;
        return i;
    }

    public ProgressBar getProgressBar() {
        return this.f13178b;
    }

    public SwipeRefreshLayout getRefreshView() {
        return this.f13179c;
    }

    public WebView getWebView() {
        return this.f13177a;
    }

    public void setOnRefreshWebViewListener(SwipeRefreshLayout.OnRefreshListener onRefreshListener) {
        this.f13179c.setOnRefreshListener(onRefreshListener);
    }

    public void setRefreshEnable(boolean z) {
        this.f13177a.setCanPullDown(z);
    }

    public void setSwipeRefreshEnabled(boolean z) {
        SwipeRefreshLayout swipeRefreshLayout = this.f13179c;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setEnabled(z);
        }
    }

    /* renamed from: a */
    public final void m31344a(Context context) {
        LayoutInflater.from(context).inflate(R.layout.view_swipe_webview, this);
        this.f13179c = (SwipeRefreshLayout) findViewById(R.id.refresh_view);
        this.f13179c.setEnabled(false);
        this.f13177a = (SafeWebView) findViewById(R.id.safe_webview);
        this.f13178b = (ProgressBar) findViewById(R.id.pg_load_web);
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
        this.f13179c.setColorSchemeColors(typedValue.data);
        this.f13177a.setOnTouchScrollListener(this);
        this.f13179c.setOnRefreshListener(this);
    }

    public SwipeWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m31344a(context);
    }

    public SwipeWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m31344a(context);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    /* renamed from: a */
    public void mo10727a() {
        if (!"main".equals(Thread.currentThread().getName())) {
            post(new Runnable() { // from class: com.fanchen.imovie.view.webview.SwipeWebView.1
                @Override // java.lang.Runnable
                public void run() {
                    if (SwipeWebView.this.f13178b.getVisibility() == 8) {
                        SwipeWebView.this.f13177a.loadUrl(SwipeWebView.this.f13177a.getUrl());
                    }
                }
            });
        } else if (this.f13178b.getVisibility() == 8) {
            SafeWebView safeWebView = this.f13177a;
            safeWebView.loadUrl(safeWebView.getUrl());
        }
    }

    @Override // com.fanchen.imovie.view.webview.SafeWebView.OnTouchScrollListener
    /* renamed from: a */
    public void mo31345a(int i) {
        if (i == 0) {
            this.f13179c.setEnabled(true);
        } else {
            this.f13179c.setEnabled(false);
        }
    }
}

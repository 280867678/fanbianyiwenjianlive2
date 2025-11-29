package com.toad.jccustomer.view;

import android.content.Context;
import android.os.Handler;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.basic.recycler.FooterHolder;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.bean.ProblemBean;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class ProblemDetailAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f48863a;

    /* renamed from: b */
    public LayoutInflater f48864b;

    /* renamed from: c */
    public List<Object> f48865c = new ArrayList();

    /* renamed from: d */
    public OnWidgetsClickListener f48866d;

    /* loaded from: classes5.dex */
    public class FAQViewHolder extends RecyclerView.ViewHolder {
        public LinearLayout layout_item;
        public TextView tv_catalog;
        public TextView tv_title;
        public View view_padding;

        public FAQViewHolder(View view) {
            super(view);
            this.tv_title = (TextView) view.findViewById(C14030R.C14033id.tv_title);
            this.tv_catalog = (TextView) view.findViewById(C14030R.C14033id.tv_catalog);
            LinearLayout linearLayout = (LinearLayout) view.findViewById(C14030R.C14033id.layout_item);
            this.layout_item = linearLayout;
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jccustomer.view.ProblemDetailAdapter.FAQViewHolder.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    FAQViewHolder fAQViewHolder = FAQViewHolder.this;
                    OnWidgetsClickListener onWidgetsClickListener = ProblemDetailAdapter.this.f48866d;
                    if (onWidgetsClickListener != null) {
                        onWidgetsClickListener.onWidgetsClick(fAQViewHolder.getLayoutPosition());
                    }
                }
            });
            this.view_padding = view.findViewById(C14030R.C14033id.view_padding);
        }
    }

    /* loaded from: classes5.dex */
    public interface OnWidgetsClickListener {
        void onWidgetsClick(int i);
    }

    /* loaded from: classes5.dex */
    public class WebviewViewHolder extends RecyclerView.ViewHolder {
        public LinearLayout layout_webview;
        public TextView tv_name;
        public WebView webview;

        public WebviewViewHolder(View view) {
            super(view);
            this.layout_webview = (LinearLayout) view.findViewById(C14030R.C14033id.layout_webview);
            this.tv_name = (TextView) view.findViewById(C14030R.C14033id.tv_name);
            WebView webView = new WebView(ProblemDetailAdapter.this.f48863a);
            this.webview = webView;
            WebSettings settings = webView.getSettings();
            settings.setDomStorageEnabled(true);
            settings.setJavaScriptEnabled(true);
            settings.setBlockNetworkImage(false);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setLoadsImagesAutomatically(true);
            settings.setSupportZoom(false);
            settings.setBuiltInZoomControls(false);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(false);
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            settings.setDefaultTextEncodingName("utf-8");
            this.webview.setWebChromeClient(new WebChromeClient());
            this.webview.setWebViewClient(new WebViewClient() { // from class: com.toad.jccustomer.view.ProblemDetailAdapter.WebviewViewHolder.1
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView2, String str) {
                    super.onPageFinished(webView2, str);
                    WebviewViewHolder.this.webview.measure(0, 0);
                    new Handler().postDelayed(new Runnable() { // from class: com.toad.jccustomer.view.ProblemDetailAdapter.WebviewViewHolder.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            WebviewViewHolder.this.webview.getMeasuredHeight();
                            ViewGroup.LayoutParams layoutParams = WebviewViewHolder.this.webview.getLayoutParams();
                            layoutParams.height = -2;
                            WebviewViewHolder.this.webview.setLayoutParams(layoutParams);
                        }
                    }, 100L);
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                    return true;
                }
            });
            this.layout_webview.addView(this.webview);
        }
    }

    public ProblemDetailAdapter(Context context) {
        this.f48863a = context;
        this.f48864b = LayoutInflater.from(context);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Object> list = this.f48865c;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.f48865c.size() + 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            return 2;
        }
        return i < this.f48865c.size() ? 0 : 1;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof FAQViewHolder) {
            FAQViewHolder fAQViewHolder = (FAQViewHolder) viewHolder;
            Object obj = this.f48865c.get(i);
            if (obj instanceof ProblemBean) {
                TextView textView = fAQViewHolder.tv_title;
                textView.setText("" + ((ProblemBean) obj).getName());
            }
            int i2 = 0;
            fAQViewHolder.tv_catalog.setVisibility(i == 1 ? 0 : 8);
            View view = fAQViewHolder.view_padding;
            if (i != this.f48865c.size() - 1) {
                i2 = 8;
            }
            view.setVisibility(i2);
        } else if (viewHolder instanceof WebviewViewHolder) {
            WebviewViewHolder webviewViewHolder = (WebviewViewHolder) viewHolder;
            ProblemBean problemBean = (ProblemBean) this.f48865c.get(i);
            webviewViewHolder.webview.loadDataWithBaseURL(null, problemBean.getSolution(), "text/html", "utf-8", null);
            TextView textView2 = webviewViewHolder.tv_name;
            textView2.setText("" + problemBean.getName());
        } else if (viewHolder instanceof FooterHolder) {
            ((FooterHolder) viewHolder).bindHolder(null);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new FAQViewHolder(this.f48864b.inflate(C14030R.C14034layout.jccustomer_item_problemrelated, viewGroup, false));
        }
        if (i == 1) {
            return new FooterHolder(this.f48864b.inflate(C14030R.C14034layout.jccore_ui_layout_footer, viewGroup, false));
        }
        if (i != 2) {
            return null;
        }
        return new WebviewViewHolder(this.f48864b.inflate(C14030R.C14034layout.jccustomer_item_webview, viewGroup, false));
    }
}

package com.one.cucumber.loading;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.p019v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseLazyFragment;
import com.one.cucumber.net.NetUtils;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;

/* loaded from: classes4.dex */
public class PageStatus {
    private StatusViewAdapter adapter;
    private ViewGroup container;
    private View currentView;
    private Runnable retryRunnable;
    private int loadingHeight = Integer.MIN_VALUE;
    private int statusHeight = Integer.MIN_VALUE;
    private int loadingViewBackgroundColor = 0;
    private int statusViewBackgroundColor = 0;

    /* loaded from: classes4.dex */
    public interface StatusViewAdapter {
        View getLoadingView(@AbstractC0208af Context context, CharSequence charSequence);

        View getStatusView(@AbstractC0208af Context context, @AbstractC0242p int i, @AbstractC0208af CharSequence charSequence, @AbstractC0209ag CharSequence charSequence2, @AbstractC0209ag View.OnClickListener onClickListener);
    }

    public static PageStatus with(@AbstractC0208af ViewGroup viewGroup) {
        if (!(viewGroup instanceof LinearLayout)) {
            PageStatus pageStatus = new PageStatus(viewGroup);
            pageStatus.setAdapter(new DefaultStatusViewAdapter());
            return pageStatus;
        }
        throw new IllegalArgumentException("LinearLayout can't be status view container");
    }

    public static PageStatus with(@AbstractC0208af Activity activity) {
        try {
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(C8607R.C8610id.layout_status_container);
            if (viewGroup == null) {
                viewGroup = (ViewGroup) activity.getWindow().getDecorView();
            }
            return with(viewGroup);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    public static PageStatus with(@AbstractC0208af Fragment fragment) {
        ViewGroup viewGroup = null;
        try {
            if (fragment instanceof BaseLazyFragment) {
                viewGroup = ((BaseLazyFragment) fragment).m41495d();
            }
            View view = fragment.getView();
            if (view != null && (viewGroup = (ViewGroup) view.findViewById(C8607R.C8610id.layout_status_container)) == null) {
                viewGroup = (ViewGroup) view;
            }
            if (viewGroup != null) {
                return with(viewGroup);
            }
            throw new NullPointerException();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    private PageStatus(@AbstractC0208af ViewGroup viewGroup) {
        this.container = viewGroup;
    }

    public PageStatus setAdapter(@AbstractC0208af StatusViewAdapter statusViewAdapter) {
        this.adapter = statusViewAdapter;
        return this;
    }

    public PageStatus retry(Runnable runnable) {
        this.retryRunnable = runnable;
        return this;
    }

    public PageStatus loadingHeight(int i) {
        this.loadingHeight = i;
        return this;
    }

    public PageStatus statusHeight(int i) {
        this.statusHeight = i;
        return this;
    }

    public PageStatus loadingViewBackgroundColor(@AbstractC0237k int i) {
        this.loadingViewBackgroundColor = i;
        return this;
    }

    public PageStatus statusViewBackgroundColor(@AbstractC0237k int i) {
        this.statusViewBackgroundColor = i;
        return this;
    }

    public PageStatus backgroundColor(@AbstractC0237k int i) {
        this.loadingViewBackgroundColor = i;
        this.statusViewBackgroundColor = i;
        return this;
    }

    public void showLoading(@AbstractC0220ap int i) {
        showLoading(getString(i));
    }

    public void showLoading() {
        showLoading((CharSequence) null);
    }

    public void showLoading(CharSequence charSequence) {
        StatusViewAdapter statusViewAdapter = this.adapter;
        Context context = getContext();
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = getString(C8607R.string.loading_wait);
        }
        addView(statusViewAdapter.getLoadingView(context, charSequence), this.loadingViewBackgroundColor, this.loadingHeight);
    }

    public void hide() {
        View view = this.currentView;
        if (view != null) {
            this.container.removeView(view);
            this.currentView = null;
        }
    }

    public void showLoadFailed() {
        if (NetUtils.isNetConnected(getContext())) {
            showStatus(C8607R.C8609drawable.interaction_page_abnormal_usuallyused_img, getString(C8607R.string.load_failed_please_retry), true);
        } else {
            showStatus(C8607R.C8609drawable.interaction_page_abnormal_usuallyused_img, getString(C8607R.string.network_not_work), true);
        }
    }

    public void showEmpty() {
        showStatus(C8607R.C8609drawable.interaction_page_video_empty_img, getString(C8607R.string.txt_empty), false);
    }

    public void showEmptyComment() {
        showStatus(C8607R.C8609drawable.icon_comment_empty, getString(C8607R.string.comment_empty), false);
    }

    public void showStatus(@AbstractC0242p int i, @AbstractC0208af CharSequence charSequence, boolean z) {
        boolean z2 = z && this.retryRunnable != null;
        AbstractView$OnClickListenerC10675b bVar = null;
        String string = z2 ? getString(C8607R.string.net_retry) : null;
        if (z2) {
            bVar = new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.loading.PageStatus.1
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    if (PageStatus.this.retryRunnable != null) {
                        PageStatus.this.retryRunnable.run();
                    }
                }
            };
        }
        showStatus(i, charSequence, string, bVar);
    }

    public void showStatus(@AbstractC0242p int i, @AbstractC0208af CharSequence charSequence, @AbstractC0209ag CharSequence charSequence2, @AbstractC0209ag View.OnClickListener onClickListener) {
        addView(this.adapter.getStatusView(getContext(), i, charSequence, charSequence2, onClickListener), this.statusViewBackgroundColor, this.statusHeight);
    }

    private void addView(View view, int i, int i2) {
        hide();
        if (i != 0) {
            view.setBackgroundColor(i);
        }
        this.currentView = view;
        if (i2 == Integer.MIN_VALUE) {
            i2 = -1;
        }
        this.container.addView(view, new ViewGroup.LayoutParams(-1, i2));
    }

    private Context getContext() {
        return this.container.getContext();
    }

    private String getString(@AbstractC0220ap int i) {
        return getContext().getString(i);
    }

    /* loaded from: classes4.dex */
    public static class DefaultStatusViewAdapter implements StatusViewAdapter {
        private View loadingView;
        private View statusView;

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$getLoadingView$0(View view) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$getStatusView$1(View view) {
        }

        @Override // com.one.cucumber.loading.PageStatus.StatusViewAdapter
        public View getLoadingView(@AbstractC0208af Context context, @AbstractC0208af CharSequence charSequence) {
            if (this.loadingView == null) {
                this.loadingView = LayoutInflater.from(context).inflate(C8607R.C8611layout.view_page_loading, (ViewGroup) null);
                this.loadingView.setOnClickListener(View$OnClickListenerC9121x81c8911e.INSTANCE);
            }
            ((TextView) this.loadingView.findViewById(C8607R.C8610id.tv_status_message)).setText(charSequence);
            return this.loadingView;
        }

        @Override // com.one.cucumber.loading.PageStatus.StatusViewAdapter
        public View getStatusView(@AbstractC0208af Context context, @AbstractC0242p int i, @AbstractC0208af CharSequence charSequence, @AbstractC0209ag CharSequence charSequence2, @AbstractC0209ag View.OnClickListener onClickListener) {
            if (this.statusView == null) {
                this.statusView = LayoutInflater.from(context).inflate(C8607R.C8611layout.view_page_status, (ViewGroup) null);
                this.statusView.setOnClickListener(View$OnClickListenerC9120x2c040940.INSTANCE);
            }
            ImageView imageView = (ImageView) this.statusView.findViewById(C8607R.C8610id.iv_status_image);
            if (i == 0) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                imageView.setImageResource(i);
            }
            ((TextView) this.statusView.findViewById(C8607R.C8610id.tv_status_message)).setText(charSequence);
            TextView textView = (TextView) this.statusView.findViewById(C8607R.C8610id.btn_status_retry);
            if (TextUtils.isEmpty(charSequence2)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequence2);
                textView.setOnClickListener(onClickListener);
            }
            return this.statusView;
        }
    }
}

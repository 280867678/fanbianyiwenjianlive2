package com.seven.movie.commonres.loading;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.flyco.roundview.RoundFrameLayout;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.R;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;

/* loaded from: classes10.dex */
public class GlobalLoadingView extends LinearLayout {
    private Context mContext;
    private final Runnable mRetryTask;
    private boolean hasButton = false;
    private boolean hasTheme = false;
    private LoadingView lvLoading = (LoadingView) findViewById(R.id.lv_g_loading_data);
    private ImageView ivStatus = (ImageView) findViewById(R.id.iv_g_loading);
    private TextView tvTheme = (TextView) findViewById(R.id.tv_theme);
    private TextView tvStatus = (TextView) findViewById(R.id.tv_g_loading);
    private TextView tvBtn = (TextView) findViewById(R.id.tv_g_btn);
    private RoundFrameLayout rflBtnClick = (RoundFrameLayout) findViewById(R.id.rfl_btn_click);
    private TextView tvRefresh = (TextView) findViewById(R.id.tv_g_refresh);

    public GlobalLoadingView(Context context, Runnable runnable) {
        super(context);
        this.mContext = context;
        setOrientation(1);
        setGravity(1);
        LayoutInflater.from(context).inflate(R.layout.view_global_loading, (ViewGroup) this, true);
        this.mRetryTask = runnable;
        this.rflBtnClick.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.loading.GlobalLoadingView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (GlobalLoadingView.this.mRetryTask != null) {
                    GlobalLoadingView.this.mRetryTask.run();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setStatus(int r9) {
        /*
            r8 = this;
            r0 = 7
            r1 = 4
            r2 = 1
            r3 = 0
            if (r9 == r2) goto L_0x0036
            r4 = 2
            if (r9 == r4) goto L_0x0031
            r4 = 3
            if (r9 == r4) goto L_0x0021
            if (r9 == r1) goto L_0x001c
            r4 = 6
            if (r9 == r4) goto L_0x001a
            if (r9 == r0) goto L_0x0017
            r4 = 0
        L_0x0014:
            r5 = 0
        L_0x0015:
            r6 = 1
            goto L_0x0039
        L_0x0017:
            int r4 = com.seven.movie.commonres.R.string.loading_go_download
            goto L_0x0014
        L_0x001a:
            r4 = 0
            goto L_0x0033
        L_0x001c:
            int r4 = com.seven.movie.commonres.R.string.load_empty
            int r5 = com.seven.movie.commonres.R.mipmap.empty_data
            goto L_0x0015
        L_0x0021:
            int r4 = com.seven.movie.commonres.R.string.load_failed
            int r5 = com.seven.movie.commonres.R.mipmap.empty_net
            android.widget.TextView r6 = r8.tvBtn
            int r7 = com.seven.movie.commonres.R.string.loading_click_retry
            java.lang.String r7 = com.common.use.util.StringUtils.getString(r7)
            r6.setText(r7)
            goto L_0x0015
        L_0x0031:
            int r4 = com.seven.movie.commonres.R.string.load_success
        L_0x0033:
            r5 = 0
            r6 = 0
            goto L_0x0039
        L_0x0036:
            int r4 = com.seven.movie.commonres.R.string.loading
            goto L_0x0014
        L_0x0039:
            if (r4 == 0) goto L_0x0040
            android.widget.TextView r7 = r8.tvStatus
            r7.setText(r4)
        L_0x0040:
            android.widget.ImageView r4 = r8.ivStatus
            r4.setImageResource(r5)
            if (r9 != r2) goto L_0x004b
            r8.showLoading()
            goto L_0x005a
        L_0x004b:
            if (r9 != r1) goto L_0x0051
            r8.showEmpty()
            goto L_0x005a
        L_0x0051:
            if (r9 != r0) goto L_0x0057
            r8.showGoDownload()
            goto L_0x005a
        L_0x0057:
            r8.showError()
        L_0x005a:
            if (r6 == 0) goto L_0x005d
            goto L_0x005f
        L_0x005d:
            r3 = 8
        L_0x005f:
            r8.setVisibility(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.loading.GlobalLoadingView.setStatus(int):void");
    }

    public void setEmptyMsg(int i) {
        this.tvStatus.setText(i);
    }

    public void setEmptyMsg(String str) {
        this.tvStatus.setText(str);
    }

    public void setEmptyThemeMsg(String str) {
        this.tvTheme.setText(str);
        this.hasTheme = true;
        this.tvTheme.setVisibility(0);
    }

    public void setEmptyImg(int i) {
        this.ivStatus.setImageResource(i);
    }

    public void setBtnDesc(int i) {
        if (i != 0) {
            this.tvBtn.setText(i);
        }
    }

    public void setHasButton(boolean z) {
        this.hasButton = z;
        if (z) {
            this.rflBtnClick.setVisibility(0);
        } else {
            this.rflBtnClick.setVisibility(8);
        }
    }

    public void showGoDownload() {
        this.lvLoading.setVisibility(8);
        this.ivStatus.setVisibility(0);
        this.tvTheme.setVisibility(0);
        this.tvStatus.setVisibility(0);
        this.rflBtnClick.setVisibility(0);
        this.tvRefresh.setVisibility(0);
        this.ivStatus.setImageResource(R.mipmap.empty_goto_download);
        this.tvTheme.setText("当前无网路连接，要看看离线缓存吗？");
        this.tvStatus.setText("观看已下载的视频，或挑选想要下载到媒体库的新视频。");
        this.tvBtn.setText("转到“离线缓存”");
        this.rflBtnClick.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.loading.GlobalLoadingView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("type", true);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.CacheComponent.CACHE_MY_CACHE, bundle);
            }
        });
        this.tvRefresh.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.loading.GlobalLoadingView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (GlobalLoadingView.this.mRetryTask != null) {
                    GlobalLoadingView.this.mRetryTask.run();
                }
            }
        });
    }

    public void showLoading() {
        this.lvLoading.setVisibility(0);
        this.ivStatus.setVisibility(8);
        this.tvStatus.setVisibility(8);
        this.tvTheme.setVisibility(8);
        this.rflBtnClick.setVisibility(8);
        this.tvRefresh.setVisibility(8);
        this.lvLoading.startLoading();
    }

    public void showError() {
        int i = 8;
        this.lvLoading.setVisibility(8);
        this.ivStatus.setVisibility(0);
        this.tvStatus.setVisibility(0);
        this.rflBtnClick.setVisibility(0);
        this.tvRefresh.setVisibility(8);
        this.lvLoading.releaseLoading();
        TextView textView = this.tvTheme;
        if (this.hasTheme) {
            i = 0;
        }
        textView.setVisibility(i);
    }

    public void showEmpty() {
        int i = 8;
        this.lvLoading.setVisibility(8);
        this.ivStatus.setVisibility(0);
        this.tvStatus.setVisibility(0);
        this.tvTheme.setVisibility(0);
        this.tvRefresh.setVisibility(8);
        if (this.hasButton) {
            this.rflBtnClick.setVisibility(0);
        } else {
            this.rflBtnClick.setVisibility(8);
        }
        TextView textView = this.tvTheme;
        if (this.hasTheme) {
            i = 0;
        }
        textView.setVisibility(i);
        this.lvLoading.releaseLoading();
    }
}

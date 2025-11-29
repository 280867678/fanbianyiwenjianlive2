package com.seven.movie.commonres.loading;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.flyco.roundview.RoundFrameLayout;
import com.seven.movie.commonres.R;

/* loaded from: classes10.dex */
public class GlobalDownloadEmptyView extends LinearLayout {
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

    public GlobalDownloadEmptyView(Context context, Runnable runnable) {
        super(context);
        this.mContext = context;
        setOrientation(1);
        setGravity(1);
        LayoutInflater.from(context).inflate(R.layout.view_global_download_empty, (ViewGroup) this, true);
        this.mRetryTask = runnable;
        this.rflBtnClick.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.commonres.loading.GlobalDownloadEmptyView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (GlobalDownloadEmptyView.this.mRetryTask != null) {
                    GlobalDownloadEmptyView.this.mRetryTask.run();
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setStatus(int r8) {
        /*
            r7 = this;
            r0 = 4
            r1 = 1
            r2 = 0
            if (r8 == r1) goto L_0x0030
            r3 = 2
            if (r8 == r3) goto L_0x002b
            r3 = 3
            if (r8 == r3) goto L_0x001b
            if (r8 == r0) goto L_0x0016
            r3 = 6
            if (r8 == r3) goto L_0x0014
            r3 = 0
        L_0x0011:
            r4 = 0
        L_0x0012:
            r5 = 1
            goto L_0x0033
        L_0x0014:
            r3 = 0
            goto L_0x002d
        L_0x0016:
            int r3 = com.seven.movie.commonres.R.string.load_empty
            int r4 = com.seven.movie.commonres.R.mipmap.empty_data
            goto L_0x0012
        L_0x001b:
            int r3 = com.seven.movie.commonres.R.string.load_failed
            int r4 = com.seven.movie.commonres.R.mipmap.empty_net
            android.widget.TextView r5 = r7.tvBtn
            int r6 = com.seven.movie.commonres.R.string.loading_click_retry
            java.lang.String r6 = com.common.use.util.StringUtils.getString(r6)
            r5.setText(r6)
            goto L_0x0012
        L_0x002b:
            int r3 = com.seven.movie.commonres.R.string.load_success
        L_0x002d:
            r4 = 0
            r5 = 0
            goto L_0x0033
        L_0x0030:
            int r3 = com.seven.movie.commonres.R.string.loading
            goto L_0x0011
        L_0x0033:
            if (r3 == 0) goto L_0x003a
            android.widget.TextView r6 = r7.tvStatus
            r6.setText(r3)
        L_0x003a:
            android.widget.ImageView r3 = r7.ivStatus
            r3.setImageResource(r4)
            if (r8 != r1) goto L_0x0045
            r7.showLoading()
            goto L_0x004e
        L_0x0045:
            if (r8 != r0) goto L_0x004b
            r7.showEmpty()
            goto L_0x004e
        L_0x004b:
            r7.showError()
        L_0x004e:
            if (r5 == 0) goto L_0x0051
            goto L_0x0053
        L_0x0051:
            r2 = 8
        L_0x0053:
            r7.setVisibility(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.commonres.loading.GlobalDownloadEmptyView.setStatus(int):void");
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

    public void showLoading() {
        this.lvLoading.setVisibility(0);
        this.ivStatus.setVisibility(8);
        this.tvStatus.setVisibility(8);
        this.tvTheme.setVisibility(8);
        this.rflBtnClick.setVisibility(8);
        this.lvLoading.startLoading();
    }

    public void showError() {
        int i = 8;
        this.lvLoading.setVisibility(8);
        this.ivStatus.setVisibility(0);
        this.tvStatus.setVisibility(0);
        this.rflBtnClick.setVisibility(0);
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

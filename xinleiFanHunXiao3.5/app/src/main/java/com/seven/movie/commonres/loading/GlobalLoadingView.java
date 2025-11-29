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
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundFrameLayout;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;

/* loaded from: classes10.dex */
public class GlobalLoadingView extends LinearLayout {
    private Context mContext;
    private final Runnable mRetryTask;
    private boolean hasButton = false;
    private boolean hasTheme = false;
    private LoadingView lvLoading = (LoadingView) findViewById(C4053R.C4058id.lv_g_loading_data);
    private ImageView ivStatus = (ImageView) findViewById(C4053R.C4058id.iv_g_loading);
    private TextView tvTheme = (TextView) findViewById(C4053R.C4058id.tv_theme);
    private TextView tvStatus = (TextView) findViewById(C4053R.C4058id.tv_g_loading);
    private TextView tvBtn = (TextView) findViewById(C4053R.C4058id.tv_g_btn);
    private RoundFrameLayout rflBtnClick = (RoundFrameLayout) findViewById(C4053R.C4058id.rfl_btn_click);
    private TextView tvRefresh = (TextView) findViewById(C4053R.C4058id.tv_g_refresh);

    public GlobalLoadingView(Context context, Runnable runnable) {
        super(context);
        this.mContext = context;
        setOrientation(1);
        setGravity(1);
        LayoutInflater.from(context).inflate(C4053R.C4060layout.view_global_loading, (ViewGroup) this, true);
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
    */
    public void setStatus(int i) {
        boolean z;
        int i2;
        int i3;
        int i4 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    i3 = C4053R.string.load_failed;
                    i2 = C4053R.mipmap.empty_net;
                    this.tvBtn.setText(StringUtils.getString(C4053R.string.loading_click_retry));
                } else if (i == 4) {
                    i3 = C4053R.string.load_empty;
                    i2 = C4053R.mipmap.empty_data;
                } else if (i != 6) {
                    i3 = i != 7 ? 0 : C4053R.string.loading_go_download;
                } else {
                    i3 = 0;
                }
                z = true;
                if (i3 != 0) {
                    this.tvStatus.setText(i3);
                }
                this.ivStatus.setImageResource(i2);
                if (i == 1) {
                    showLoading();
                } else if (i == 4) {
                    showEmpty();
                } else if (i == 7) {
                    showGoDownload();
                } else {
                    showError();
                }
                if (!z) {
                    i4 = 8;
                }
                setVisibility(i4);
            }
            i3 = C4053R.string.load_success;
            i2 = 0;
            z = false;
            if (i3 != 0) {
            }
            this.ivStatus.setImageResource(i2);
            if (i == 1) {
            }
            if (!z) {
            }
            setVisibility(i4);
        }
        i3 = C4053R.string.loading;
        i2 = 0;
        z = true;
        if (i3 != 0) {
        }
        this.ivStatus.setImageResource(i2);
        if (i == 1) {
        }
        if (!z) {
        }
        setVisibility(i4);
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
        this.ivStatus.setImageResource(C4053R.mipmap.empty_goto_download);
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

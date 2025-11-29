package com.seven.movie.commonres.loading;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundFrameLayout;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.R$string;
import com.seven.movie.commonsdk.core.RouterHub.CacheComponent;
import com.seven.movie.commonsdk.utils.Utils;

public class GlobalLoadingView extends LinearLayout {
    private boolean hasButton = false;
    private boolean hasTheme = false;
    private ImageView ivStatus;
    private LoadingView lvLoading;
    private Context mContext;
    private final Runnable mRetryTask;
    private RoundFrameLayout rflBtnClick;
    private TextView tvBtn;
    private TextView tvRefresh;
    private TextView tvStatus;
    private TextView tvTheme;

    public GlobalLoadingView(Context context, Runnable runnable) {
        super(context);
        this.mContext = context;
        setOrientation(1);
        setGravity(1);
        LayoutInflater.from(context).inflate(R$layout.view_global_loading, this, true);
        this.lvLoading = (LoadingView) findViewById(R$id.lv_g_loading_data);
        this.ivStatus = (ImageView) findViewById(R$id.iv_g_loading);
        this.tvTheme = (TextView) findViewById(R$id.tv_theme);
        this.tvStatus = (TextView) findViewById(R$id.tv_g_loading);
        this.tvBtn = (TextView) findViewById(R$id.tv_g_btn);
        this.rflBtnClick = (RoundFrameLayout) findViewById(R$id.rfl_btn_click);
        this.tvRefresh = (TextView) findViewById(R$id.tv_g_refresh);
        this.mRetryTask = runnable;
        this.rflBtnClick.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (GlobalLoadingView.this.mRetryTask != null) {
                    GlobalLoadingView.this.mRetryTask.run();
                }
            }
        });
    }

    public void setStatus(int i) {
        int i2;
        Object obj;
        int i3 = 0;
        int i4;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    i4 = R$string.load_failed;
                    i2 = R$mipmap.empty_net;
                    this.tvBtn.setText(StringUtils.getString(R$string.loading_click_retry));
                } else if (i != 4) {
                    i4 = i != 6 ? i != 7 ? 0 : R$string.loading_go_download : 0;
                } else {
                    i4 = R$string.load_empty;
                    i2 = R$mipmap.empty_data;
                }
                obj = 1;
                if (i4 != 0) {
                    this.tvStatus.setText(i4);
                }
                this.ivStatus.setImageResource(i2);
                if (i != 1) {
                    showLoading();
                } else if (i != 4) {
                    showEmpty();
                } else if (i == 7) {
                    showGoDownload();
                } else {
                    showError();
                }
                if (obj != null) {
                    i3 = 8;
                }
                setVisibility(i3);
            }
            i4 = R$string.load_success;
            i2 = 0;
            obj = null;
            if (i4 != 0) {
                this.tvStatus.setText(i4);
            }
            this.ivStatus.setImageResource(i2);
            if (i != 1) {
                showLoading();
            } else if (i != 4) {
                showEmpty();
            } else if (i == 7) {
                showError();
            } else {
                showGoDownload();
            }
            if (obj != null) {
                i3 = 8;
            }
            setVisibility(i3);
        }
        i4 = R$string.loading;
        i2 = 0;
        obj = 1;
        if (i4 != 0) {
            this.tvStatus.setText(i4);
        }
        this.ivStatus.setImageResource(i2);
        if (i != 1) {
            showLoading();
        } else if (i != 4) {
            showEmpty();
        } else if (i == 7) {
            showGoDownload();
        } else {
            showError();
        }
        if (obj != null) {
            i3 = 8;
        }
        setVisibility(i3);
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
        this.ivStatus.setImageResource(R$mipmap.empty_goto_download);
        this.tvTheme.setText("当前无网路连接，要看看离线缓存吗？");
        this.tvStatus.setText("观看已下载的视频，或挑选想要下载到媒体库的新视频。");
        this.tvBtn.setText("转到“离线缓存”");
        this.rflBtnClick.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                view = new Bundle();
                view.putBoolean("type", true);
                Utils.navigation(AppManager.getAppManager().getTopActivity(), CacheComponent.CACHE_MY_CACHE, view);
            }
        });
        this.tvRefresh.setOnClickListener(new HOnClickListener() {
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

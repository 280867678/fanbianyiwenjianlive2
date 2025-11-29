package com.gen.mh.webapp_extensions.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff.Mode;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.listener.CoverOperationListener;
import com.gen.mh.webapps.listener.AppResponse.LoadingImgBean;
import com.gen.mh.webapps.utils.Utils;
import com.google.gson.Gson;
import java.io.File;
import java.io.FileOutputStream;

public class CoverView extends RelativeLayout implements ICover {
    public static int viewId = 100001;
    protected ImageView closeButton;
    protected CoverOperationListener coverOperationListener;
    protected ImageView iconView;
    protected ImageLoadingView loadingView;
    protected TextView refreshButton;
    protected TextView startLoadView;
    protected TextView tipsView;
    protected TextView titleView;
    protected ImageView wappIconView;

    public View provideView() {
        return this;
    }

    public void setCoverOperationListener(CoverOperationListener coverOperationListener) {
        this.coverOperationListener = coverOperationListener;
    }

    public CoverView(Context context, CoverOperationListener coverOperationListener) {
        super(context);
        this.coverOperationListener = coverOperationListener;
        initView();
    }

    private void initView() {
        setLayoutParams(new LayoutParams(-1, -1));
        float d2p = Utils.d2p(getContext(), 1);
        this.titleView = new TextView(getContext());
        ViewGroup.LayoutParams layoutParams = new LayoutParams((int) (240.0f * d2p), -2);
        layoutParams.addRule(14, -1);
        layoutParams.addRule(13, -1);
        layoutParams.setMargins(0, 0, 0, 0);
        TextView textView = this.titleView;
        int i = viewId;
        viewId = i + 1;
        textView.setId(i);
        String str = "#303133";
        this.titleView.setTextColor(Color.parseColor(str));
        this.titleView.setLayoutParams(layoutParams);
        this.titleView.setTextSize(17.0f);
        this.titleView.setTypeface(Typeface.defaultFromStyle(1));
        this.titleView.setGravity(17);
        this.titleView.setText("");
        addView(this.titleView);
        this.wappIconView = new ImageView(getContext());
        int i2 = (int) (52.0f * d2p);
        ViewGroup.LayoutParams layoutParams2 = new LayoutParams(i2, i2);
        int i3 = (int) (d2p * 12.0f);
        layoutParams2.setMargins(0, 0, 0, i3);
        layoutParams2.addRule(14, -1);
        layoutParams2.addRule(2, this.titleView.getId());
        this.wappIconView.setLayoutParams(layoutParams2);
        this.wappIconView.imageView.setImageResource(R.mipmap.app_logo);
        addView(this.wappIconView);
        this.iconView = new ImageView(getContext(), 30);
        RelativeLayout relativeLayout = this.iconView;
        int i4 = viewId;
        viewId = i4 + 1;
        relativeLayout.setId(i4);
        this.iconView.imageView.setImageResource(R.mipmap.app_logo);
        layoutParams2 = new LayoutParams(i2, i2);
        layoutParams2.setMargins(0, 0, 0, i3);
        layoutParams2.addRule(2, this.titleView.getId());
        layoutParams2.addRule(14, -1);
        this.iconView.setLayoutParams(layoutParams2);
        this.iconView.setVisibility(8);
        this.iconView.setOnFileDownloadListener(new ImageView$OnFileDownloadListener() {
            public void onDownloaded(byte[] bArr) {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(CoverView.this.coverOperationListener.provideIconFile());
                    fileOutputStream.write(bArr);
                    fileOutputStream.close();
                } catch (byte[] bArr2) {
                    bArr2.printStackTrace();
                }
            }
        });
        addView(this.iconView);
        this.loadingView = new ImageLoadingView(getContext());
        View view = this.loadingView;
        i3 = viewId;
        viewId = i3 + 1;
        view.setId(i3);
        i3 = (int) (35.0f * d2p);
        layoutParams2 = new LayoutParams(-2, i3);
        layoutParams2.addRule(14, -1);
        layoutParams2.addRule(3, this.titleView.getId());
        layoutParams2.setMargins(0, (int) (30.0f * d2p), 0, 0);
        this.loadingView.setLayoutParams(layoutParams2);
        addView(this.loadingView);
        this.loadingView.setVisibility(8);
        this.startLoadView = new TextView(getContext());
        TextView textView2 = this.startLoadView;
        i4 = viewId;
        viewId = i4 + 1;
        textView2.setId(i4);
        layoutParams2 = new LayoutParams((int) (280.0f * d2p), -2);
        layoutParams2.addRule(14, -1);
        layoutParams2.addRule(3, this.loadingView.getId());
        layoutParams2.setMargins(0, (int) (21.0f * d2p), 0, 0);
        this.startLoadView.setTextColor(Color.parseColor(str));
        this.startLoadView.setTextSize(13.0f);
        this.startLoadView.setGravity(17);
        this.startLoadView.setLayoutParams(layoutParams2);
        addView(this.startLoadView);
        this.closeButton = new ImageView(getContext());
        this.closeButton.setImageResource(R.mipmap.close);
        this.closeButton.setColorFilter(-13421773, Mode.SRC_IN);
        this.closeButton.setScaleType(ScaleType.CENTER);
        i = (int) (40.0f * d2p);
        layoutParams2 = new LayoutParams(i, i);
        layoutParams2.addRule(11, -1);
        layoutParams2.setMargins(0, (int) (((float) Utils.getStatusBarHeight(getContext())) + (24.0f * d2p)), (int) (16.0f * d2p), 0);
        this.closeButton.setLayoutParams(layoutParams2);
        this.closeButton.setOnClickListener(new CoverView$2(this));
        addView(this.closeButton);
        this.refreshButton = new TextView(getContext());
        layoutParams2 = new LayoutParams((int) (d2p * 120.0f), i3);
        layoutParams2.addRule(14, -1);
        layoutParams2.addRule(2, this.startLoadView.getId());
        layoutParams2.setMargins(0, 25, 0, -25);
        if (VERSION.SDK_INT >= 21) {
            this.refreshButton.setElevation(0.0f);
            this.refreshButton.setStateListAnimator(null);
        }
        this.refreshButton.setBackgroundResource(R.drawable.border);
        this.refreshButton.setLayoutParams(layoutParams2);
        this.refreshButton.setGravity(17);
        this.refreshButton.setText(getContext().getString(R.string.reload));
        this.refreshButton.setVisibility(8);
        this.refreshButton.setTextColor(ContextCompat.getColorStateList(getContext(), R.color.button));
        this.refreshButton.setOnClickListener(new CoverView$3(this));
        this.refreshButton.setTextSize(13.0f);
        addView(this.refreshButton);
        this.tipsView = new TextView(getContext());
        TextView textView3 = this.tipsView;
        int i5 = viewId;
        viewId = i5 + 1;
        textView3.setId(i5);
        ViewGroup.LayoutParams layoutParams3 = new LayoutParams(-1, -2);
        layoutParams3.addRule(14, -1);
        layoutParams3.addRule(12, -1);
        layoutParams3.setMargins(0, 0, 0, i);
        this.tipsView.setVisibility(8);
        this.tipsView.setGravity(17);
        this.tipsView.setLayoutParams(layoutParams3);
        this.tipsView.setTextColor(Color.parseColor("#959595"));
        this.tipsView.setTextSize(2, 12.0f);
        addView(this.tipsView);
    }

    public void setCloseBtnShow(boolean z) {
        ImageView imageView = this.closeButton;
        if (imageView != null) {
            imageView.setVisibility(z ? false : true);
        }
    }

    public void setWAppIconShow(boolean z) {
        this.wappIconView.setVisibility(z ? false : true);
    }

    public void setIconFile(File file) {
        this.iconView.setFile(file);
        this.iconView.setVisibility(0);
        this.wappIconView.setVisibility(8);
    }

    public void setTitle(String str) {
        if (this.refreshButton.getVisibility() != 0) {
            this.titleView.setText(str);
            this.titleView.setVisibility(0);
        }
    }

    public void setIconUrl(String str) {
        this.iconView.setUrl(str);
        this.iconView.setVisibility(0);
    }

    public void onReady() {
        TextView textView = this.startLoadView;
        if (textView != null) {
            textView.setTextColor(Color.parseColor("#303133"));
            this.startLoadView.setText(getContext().getString(R.string.launching));
        }
    }

    public void onUpdate() {
        TextView textView = this.tipsView;
        if (textView != null) {
            textView.setVisibility(0);
            this.tipsView.setText(getContext().getString(R.string.loading));
        }
    }

    public void startLoading() {
        TextView textView = this.startLoadView;
        if (textView != null && this.refreshButton != null) {
            if (this.loadingView != null) {
                textView.setTextColor(Color.parseColor("#303133"));
                this.startLoadView.setText(getContext().getString(R.string.launching));
                this.refreshButton.setVisibility(8);
                String provideConfigData = this.coverOperationListener.provideConfigData();
                if (provideConfigData == null || provideConfigData.length() <= 0) {
                    this.loadingView.setDefault(true);
                } else {
                    this.loadingView.post(new -$$Lambda$CoverView$X-7PDFoF7ypmB1j9hk3b-baM4dM(this, (LoadingImgBean) new Gson().fromJson(provideConfigData, LoadingImgBean.class)));
                }
                this.loadingView.setVisibility(0);
            }
        }
    }

    public /* synthetic */ void lambda$startLoading$0$CoverView(LoadingImgBean loadingImgBean) {
        this.loadingView.startLoading(this.coverOperationListener.provideAnimFile(), loadingImgBean);
    }

    public void loadProcess(SpannableString spannableString) {
        this.startLoadView.setText(spannableString);
        this.refreshButton.setVisibility(8);
    }

    public void loadFail(String str) {
        loadingStop();
        this.titleView.setVisibility(4);
        this.loadingView.setVisibility(8);
        this.startLoadView.setText(str);
        this.startLoadView.setTextColor(Color.rgb(247, 57, 106));
        this.refreshButton.setVisibility(0);
    }

    public void loadingRelease() {
        this.loadingView.onRelease();
    }

    public void loadingStop() {
        this.loadingView.onStop();
    }

    public void onRotateLandscape() {
        this.refreshButton.setAlpha(0.0f);
        this.loadingView.setAlpha(0.0f);
    }
}

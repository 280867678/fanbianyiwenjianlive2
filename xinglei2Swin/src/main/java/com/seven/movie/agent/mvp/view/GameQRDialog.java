package com.seven.movie.agent.mvp.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$string;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.loading.LoadingView;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.QRCode;
import com.seven.movie.commonservice.wallet.bean.PromotionGamep;

public class GameQRDialog extends Dialog {
    private ImageView ivClose;
    private ImageView ivPromotion;
    private ImageView ivQR;
    private LoadingView mLoadingView;
    private PromotionGamep mPromotionGame;
    private boolean show;
    private TextView tvName;
    private TextView tvRate;
    private String url;

    public GameQRDialog(Context context, PromotionGamep promotionGamep) {
        super(context, R$style.Dialog_base);
        this.mPromotionGame = promotionGamep;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_game_qr);
        initView();
    }

    public void initView() {
        this.tvName = (TextView) findViewById(R$id.tv_name);
        this.ivQR = (ImageView) findViewById(R$id.iv_qr);
        this.ivClose = (ImageView) findViewById(R$id.iv_close);
        this.ivPromotion = (ImageView) findViewById(R$id.iv_promotion);
        this.tvRate = (TextView) findViewById(R$id.tv_rate);
        this.mLoadingView = (LoadingView) findViewById(R$id.loading);
        this.ivClose.setOnClickListener(new -$$Lambda$GameQRDialog$EUVyLaKu68sgXp1Us3bNVjo2R1M());
        initData();
        this.ivPromotion.setOnClickListener(new GameQRDialog$1(this));
    }

    public /* synthetic */ void lambda$initView$0$GameQRDialog(View view) {
        dismiss();
    }

    private void initData() {
        PromotionGamep promotionGamep = this.mPromotionGame;
        if (promotionGamep != null) {
            this.url = HLWurlUtils.getUrl(promotionGamep.getPromotionUrl());
            if (this.ivQR != null) {
                this.ivQR.setImageBitmap(QRCode.createQRCode(this.url, (int) DeviceUtils.dpToPixel(getContext(), 155.0f)));
            }
            this.tvName.setText(this.mPromotionGame.getName());
            String rate = this.mPromotionGame.getRate();
            this.tvRate.setText(String.format(getContext().getResources().getString(R$string.game_rate), new Object[]{rate}));
        }
    }

    public void setName(String str) {
        TextView textView = this.tvName;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setRate(String str) {
        TextView textView = this.tvRate;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void showDialog() {
        if (isShowing()) {
            dismiss();
        }
        show();
    }

    public void showLoading(boolean z) {
        this.show = z;
        LoadingView loadingView = this.mLoadingView;
        if (loadingView != null) {
            loadingView.showLoading(z);
        }
    }
}

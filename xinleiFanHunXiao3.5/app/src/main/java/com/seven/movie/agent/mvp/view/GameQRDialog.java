package com.seven.movie.agent.mvp.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.loading.LoadingView;
import com.seven.movie.commonres.utils.CopyUtils;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.QRCode;
import com.seven.movie.commonservice.operation.bean.CUPromote;
import com.seven.movie.commonservice.wallet.bean.PromotionGamep;

/* loaded from: classes9.dex */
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
        super(context, C4053R.C4061style.Dialog_base);
        this.mPromotionGame = promotionGamep;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_game_qr);
        initView();
    }

    public void initView() {
        this.tvName = (TextView) findViewById(C4053R.C4058id.tv_name);
        this.ivQR = (ImageView) findViewById(C4053R.C4058id.iv_qr);
        this.ivClose = (ImageView) findViewById(C4053R.C4058id.iv_close);
        this.ivPromotion = (ImageView) findViewById(C4053R.C4058id.iv_promotion);
        this.tvRate = (TextView) findViewById(C4053R.C4058id.tv_rate);
        this.mLoadingView = (LoadingView) findViewById(C4053R.C4058id.loading);
        this.ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.agent.mvp.view.-$$Lambda$GameQRDialog$EUVyLaKu68sgXp1Us3bNVjo2R1M
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameQRDialog.this.lambda$initView$0$GameQRDialog(view);
            }
        });
        initData();
        this.ivPromotion.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.agent.mvp.view.GameQRDialog.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (!TextUtils.isEmpty(GameQRDialog.this.url)) {
                    CopyUtils.copyText(GameQRDialog.this.getContext(), GameQRDialog.this.url, "您的推广链接已复制，请分享给其他用户");
                    if (GameQRDialog.this.mPromotionGame != null) {
                        new CUPromote(5, GameQRDialog.this.mPromotionGame.getId()).record();
                    }
                }
            }
        });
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
            this.tvRate.setText(String.format(getContext().getResources().getString(C4053R.string.game_rate), this.mPromotionGame.getRate()));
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

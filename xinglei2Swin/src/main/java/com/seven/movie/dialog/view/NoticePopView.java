package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.common.use.delayclick.HOnClickListener;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.dialog.service.CloseListener;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.dialog.R;

public class NoticePopView extends CenterPopupView {
    private ImageView ivNoticePop;
    private CloseListener mCloseListener;
    private String mImgUrl;
    private NormalListener mNormalListener;

    public NoticePopView(@NonNull Context context, String str) {
        super(context);
        this.mImgUrl = str;
    }

    protected int getImplLayoutId() {
        return R.layout.m_notice_pop;
    }

    protected void init() {
        super.init();
        this.ivNoticePop = (ImageView) findViewById(R.id.iv_notice_pop);
        findViewById(R.id.iv_notice_pop_close).setOnClickListener(new NoticePopView$1(this));
        this.ivNoticePop.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (NoticePopView.this.mNormalListener != null) {
                    NoticePopView.this.mNormalListener.onClick();
                    NoticePopManager.getInstance().setHasNewGroupPop(true);
                }
                NoticePopView.this.dismiss();
            }
        });
        HImageConfig hImageConfig = new HImageConfig(getContext());
        hImageConfig.providerMyGreyColorBg();
        hImageConfig.loadAutoImgSize(this.ivNoticePop, this.mImgUrl, new View[0]);
    }

    public void setmNormalListener(NormalListener normalListener) {
        this.mNormalListener = normalListener;
    }

    public void setmCloseListener(CloseListener closeListener) {
        this.mCloseListener = closeListener;
    }
}

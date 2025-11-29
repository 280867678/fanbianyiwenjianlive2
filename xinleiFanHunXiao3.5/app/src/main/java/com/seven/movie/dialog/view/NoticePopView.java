package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.common.use.delayclick.HOnClickListener;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.dialog.service.CloseListener;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.p069ad.service.NoticePopManager;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
public class NoticePopView extends CenterPopupView {
    private ImageView ivNoticePop;
    private CloseListener mCloseListener;
    private String mImgUrl;
    private NormalListener mNormalListener;

    public NoticePopView(@NonNull Context context, String str) {
        super(context);
        this.mImgUrl = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_notice_pop;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.ivNoticePop = (ImageView) findViewById(C4417R.C4422id.iv_notice_pop);
        findViewById(C4417R.C4422id.iv_notice_pop_close).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.NoticePopView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (NoticePopView.this.mCloseListener != null) {
                    NoticePopView.this.mCloseListener.onClose();
                }
                NoticePopView.this.dismiss();
            }
        });
        this.ivNoticePop.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.NoticePopView.2
            @Override // com.common.use.delayclick.HOnClickListener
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

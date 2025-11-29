package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonsdk.core.EventBusHub.AD;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.cache.bean.NoticeButtonInfo;
import org.simple.eventbus.EventBus;

class HomeNoticePopView$2 implements OnClickListener {
    final /* synthetic */ HomeNoticePopView this$0;
    final /* synthetic */ NoticeButtonInfo val$info;

    HomeNoticePopView$2(HomeNoticePopView homeNoticePopView, NoticeButtonInfo noticeButtonInfo) {
        this.this$0 = homeNoticePopView;
        this.val$info = noticeButtonInfo;
    }

    public void onClick(View view) {
        view = this.val$info.convertAD();
        view.setParamsSwitch(HomeNoticePopView.access$000(this.this$0));
        EventBus.getDefault().post(view, AD.CLICK_BOOT_ADS);
        this.this$0.dismiss();
        if (HomeNoticePopView.access$100(this.this$0) != null) {
            NoticePopManager.getInstance().setHasNewGroupPop(true);
            HomeNoticePopView.access$100(this.this$0).onClick();
        }
    }
}

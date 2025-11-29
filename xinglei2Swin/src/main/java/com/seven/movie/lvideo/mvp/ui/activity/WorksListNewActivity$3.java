package com.seven.movie.lvideo.mvp.ui.activity;

import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.TopSetListener;

class WorksListNewActivity$3 implements TopSetListener {
    final /* synthetic */ WorksListNewActivity this$0;

    WorksListNewActivity$3(WorksListNewActivity worksListNewActivity) {
        this.this$0 = worksListNewActivity;
    }

    public void onDelete() {
        WorksListNewActivity worksListNewActivity = this.this$0;
        WorksListNewActivity.access$302(worksListNewActivity, WorksListNewActivity.access$300(worksListNewActivity) ^ 1);
        worksListNewActivity = this.this$0;
        worksListNewActivity.setStatus(WorksListNewActivity.access$300(worksListNewActivity), false);
    }

    public void onSetTop() {
        if (SessionManager.getDefault().isSVIPUP()) {
            WorksListNewActivity worksListNewActivity = this.this$0;
            WorksListNewActivity.access$302(worksListNewActivity, WorksListNewActivity.access$300(worksListNewActivity) ^ true);
            worksListNewActivity = this.this$0;
            worksListNewActivity.setStatus(WorksListNewActivity.access$300(worksListNewActivity), true);
            return;
        }
        WorksListNewActivity.access$400(this.this$0).centerPopupChoose(this.this$0, "成为【超级VIP】即可置顶视频", "去购买", -$$Lambda$WorksListNewActivity$3$RzMdj88SezXpzFBmO00B3Kb_vr4.INSTANCE, "取消", null);
    }
}

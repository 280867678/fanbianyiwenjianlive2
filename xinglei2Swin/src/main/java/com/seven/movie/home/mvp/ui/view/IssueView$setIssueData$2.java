package com.seven.movie.home.mvp.ui.view;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import com.seven.movie.commonservice.content.bean.IssueBean;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class IssueView$setIssueData$2 implements OnClickListener {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ IssueBean $data;
    final /* synthetic */ boolean $isActivity;

    IssueView$setIssueData$2(IssueBean issueBean, boolean z, Activity activity) {
        this.$data = issueBean;
        this.$isActivity = z;
        this.$activity = activity;
    }

    public final void onClick(View view) {
        view = new PActress();
        view.setId(this.$data.getObjId());
        view.setName(this.$data.getObjName());
        view.setVodNum(this.$data.getWorkNum());
        view.setHeadImg(this.$data.getHeadImgPath());
        view.setModuleType(8);
        Bundle bundle = new Bundle();
        bundle.putParcelable(EventBusHub.ARGS_ACTRESS_INFO, view);
        StartActivityUtils.startActressDetail(bundle);
        if (this.$isActivity != null) {
            this.$activity.finish();
        }
    }
}

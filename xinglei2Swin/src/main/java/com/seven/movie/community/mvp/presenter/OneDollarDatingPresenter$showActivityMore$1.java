package com.seven.movie.community.mvp.presenter;

import android.app.Activity;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.ActivityMoreListener;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.contract.OneDollarDatingContract$View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/seven/movie/community/mvp/presenter/OneDollarDatingPresenter$showActivityMore$1", "Lcom/seven/movie/commonservice/dialog/service/ActivityMoreListener;", "myInvest", "", "pastActivity", "playDes", "sessionDefinition", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class OneDollarDatingPresenter$showActivityMore$1 implements ActivityMoreListener {
    final /* synthetic */ OneDollarDatingPresenter this$0;

    OneDollarDatingPresenter$showActivityMore$1(OneDollarDatingPresenter oneDollarDatingPresenter) {
        this.this$0 = oneDollarDatingPresenter;
    }

    public void playDes() {
        OneDollarDatingPresenter oneDollarDatingPresenter = this.this$0;
        IView access$getMRootView$p = ((OneDollarDatingContract$View) oneDollarDatingPresenter.mRootView);
        Intrinsics.checkNotNullExpressionValue(access$getMRootView$p, "mRootView");
        Activity hActivity = access$getMRootView$p.getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        String string = hActivity.getResources().getString(R.string.play_des);
        Intrinsics.checkNotNullExpressionValue(string, "mRootView.hActivity.reso…String(R.string.play_des)");
        oneDollarDatingPresenter.showSessionDialog(string);
    }

    public void pastActivity() {
        this.this$0.startHisRecord();
    }

    public void myInvest() {
        StartActivityUtils.startMyInvest();
    }

    public void sessionDefinition() {
        String actField;
        OneDollarDatingPresenter oneDollarDatingPresenter = this.this$0;
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        if (sessionBrand != null) {
            actField = sessionBrand.getActField();
            if (actField != null) {
                oneDollarDatingPresenter.showSessionDialog(actField);
            }
        }
        actField = "";
        oneDollarDatingPresenter.showSessionDialog(actField);
    }
}

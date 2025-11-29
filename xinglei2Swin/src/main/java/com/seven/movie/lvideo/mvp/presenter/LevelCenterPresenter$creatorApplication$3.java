package com.seven.movie.lvideo.mvp.presenter;

import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/lvideo/mvp/presenter/LevelCenterPresenter$creatorApplication$3", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/lvideo/bean/LevelDataBean;", "onFail", "", "code", "", "onSuccess", "data", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LevelCenterPresenter$creatorApplication$3 implements NetModelCallback<LevelDataBean> {
    final /* synthetic */ LevelCenterPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    LevelCenterPresenter$creatorApplication$3(LevelCenterPresenter levelCenterPresenter) {
        this.this$0 = levelCenterPresenter;
    }

    public void onSuccess(@Nullable LevelDataBean levelDataBean) {
        LevelCenterPresenter.access$getMRootView$p(this.this$0).showMessage("申请成功，正在等待审核");
        levelDataBean = LevelCenterPresenter.access$getLevelDataBean$p(this.this$0);
        if (levelDataBean != null) {
            levelDataBean.setApplicationState(1);
        }
        LevelCenterPresenter.access$getMRootView$p(this.this$0).setData(LevelCenterPresenter.access$getLevelDataBean$p(this.this$0));
        LevelCenterPresenter.access$getMRootView$p(this.this$0).setBtnEnable(true);
    }

    public void onFail(@Nullable String str) {
        LevelCenterPresenter.access$getMRootView$p(this.this$0).setBtnEnable(true);
    }
}

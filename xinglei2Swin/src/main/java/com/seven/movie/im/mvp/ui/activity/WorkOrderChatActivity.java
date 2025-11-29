package com.seven.movie.im.mvp.ui.activity;

import android.view.View;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.im.R;
import com.seven.movie.im.di.component.DaggerWorkOrderChatComponent;
import com.seven.movie.im.di.module.WorkOrderChatModule;
import com.seven.movie.im.mvp.contract.WorkOrderChatContract$View;
import com.seven.movie.im.mvp.presenter.WorkOrderChatPresenter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/im/mvp/ui/activity/WorkOrderChatActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/im/mvp/presenter/WorkOrderChatPresenter;", "Lcom/seven/movie/im/mvp/contract/WorkOrderChatContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "killMyself", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class WorkOrderChatActivity extends HLWBaseActivity<WorkOrderChatPresenter> implements WorkOrderChatContract$View {
    private HashMap _$_findViewCache;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerWorkOrderChatComponent.builder().appComponent(appComponent).workOrderChatModule(new WorkOrderChatModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_workorderchat;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("官方客服", "发日志");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initWidget() {
        super.initWidget();
    }

    public void killMyself() {
        finish();
    }
}

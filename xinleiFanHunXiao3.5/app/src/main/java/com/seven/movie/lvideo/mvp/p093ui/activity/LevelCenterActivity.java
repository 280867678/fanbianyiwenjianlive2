package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.LevelCenterContract;
import com.seven.movie.lvideo.mvp.p093ui.widget.LevelDetailView;
import com.seven.movie.lvideo.mvp.p093ui.widget.LevelView;
import com.seven.movie.lvideo.mvp.presenter.LevelCenterPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerLevelCenterComponent;
import com.seven.movie.lvideo.p092di.module.LevelCenterModule;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = RouterHub.LVideo.LVIDEO_LEVEL_CENTER_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0014J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/LevelCenterActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/LevelCenterPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$View;", "()V", "getLayoutId", "", "hiddenLoading", "", "initTitleBarView", "initWidget", "killMyself", "providerPageId", "setBtnEnable", "enable", "", "setData", "levelDataBean", "Lcom/seven/movie/commonservice/lvideo/bean/LevelDataBean;", "setUpdateTips", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showLoadingView", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.LevelCenterActivity */
/* loaded from: classes14.dex */
public final class LevelCenterActivity extends HLWBaseActivity<LevelCenterPresenter> implements LevelCenterContract.View {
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int providerPageId() {
        return 11;
    }

    public static final /* synthetic */ LevelCenterPresenter access$getMPresenter$p(LevelCenterActivity levelCenterActivity) {
        return (LevelCenterPresenter) levelCenterActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerLevelCenterComponent.builder().appComponent(appComponent).levelCenterModule(new LevelCenterModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4717R.C4724layout.activity_level_center;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initLoading();
        ((StatusBar) _$_findCachedViewById(C4717R.C4722id.sbTitle)).setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.LevelCenterActivity$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LevelCenterActivity.this.killMyself();
            }
        });
    }

    @Override // com.seven.movie.lvideo.mvp.contract.LevelCenterContract.View
    public void setData(@Nullable LevelDataBean levelDataBean) {
        ((LevelView) _$_findCachedViewById(C4717R.C4722id.lvView)).setData(levelDataBean);
        ((LevelDetailView) _$_findCachedViewById(C4717R.C4722id.ldvDetail)).setData(levelDataBean != null ? levelDataBean.getLevelList() : null);
        setUpdateTips(levelDataBean);
        ((LevelView) _$_findCachedViewById(C4717R.C4722id.lvView)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.LevelCenterActivity$setData$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LevelCenterActivity.this.setBtnEnable(false);
                LevelCenterPresenter access$getMPresenter$p = LevelCenterActivity.access$getMPresenter$p(LevelCenterActivity.this);
                if (access$getMPresenter$p != null) {
                    access$getMPresenter$p.creatorApplication();
                }
            }
        });
    }

    @Override // com.seven.movie.lvideo.mvp.contract.LevelCenterContract.View
    public void setBtnEnable(boolean z) {
        LevelView lvView = (LevelView) _$_findCachedViewById(C4717R.C4722id.lvView);
        Intrinsics.checkNotNullExpressionValue(lvView, "lvView");
        lvView.setEnabled(z);
    }

    private final void setUpdateTips(LevelDataBean levelDataBean) {
        String str;
        Integer num;
        String str2;
        List<LevelDataBean.LevelListBean> list;
        List<LevelDataBean.LevelListBean> levelList;
        List<LevelDataBean.LevelListBean> list2 = null;
        Integer valueOf = (levelDataBean == null || (levelList = levelDataBean.getLevelList()) == null) ? null : Integer.valueOf(levelList.size());
        Intrinsics.checkNotNull(valueOf);
        if (valueOf.intValue() > 1) {
            if (levelDataBean != null) {
                list = levelDataBean.getLevelList();
            } else {
                list = null;
            }
            LevelDataBean.LevelListBean levelListBean = list.get(1);
            Intrinsics.checkNotNullExpressionValue(levelListBean, "levelDataBean?.levelList[1]");
            num = Integer.valueOf(levelListBean.getVodNum());
            if (levelDataBean != null) {
                list2 = levelDataBean.getLevelList();
            }
            LevelDataBean.LevelListBean levelListBean2 = list2.get(1);
            Intrinsics.checkNotNullExpressionValue(levelListBean2, "levelDataBean?.levelList[1]");
            str2 = String.valueOf(levelListBean2.getLikeNum());
            StringBuilder sb = new StringBuilder();
            LevelDataBean.LevelListBean levelListBean3 = levelDataBean.getLevelList().get(0);
            Intrinsics.checkNotNullExpressionValue(levelListBean3, "levelDataBean.levelList[0]");
            sb.append(String.valueOf(levelListBean3.getCommonRate()));
            sb.append("%");
            str = sb.toString();
        } else {
            num = 0;
            str2 = "0";
            str = "0%";
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getResources().getString(C4717R.string.level_rule_text);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.level_rule_text)");
        Object[] objArr = {num, str2, str};
        String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.valueOf(num.intValue()));
        Intrinsics.checkNotNull(str2);
        arrayList.add(str2);
        Intrinsics.checkNotNull(str);
        arrayList.add(str);
        TextView tvUpdateTips = (TextView) _$_findCachedViewById(C4717R.C4722id.tvUpdateTips);
        Intrinsics.checkNotNullExpressionValue(tvUpdateTips, "tvUpdateTips");
        tvUpdateTips.setText(format);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }
}

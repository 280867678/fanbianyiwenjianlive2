package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean;
import com.seven.movie.commonservice.lvideo.bean.LevelDataBean.LevelListBean;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerLevelCenterComponent;
import com.seven.movie.lvideo.di.module.LevelCenterModule;
import com.seven.movie.lvideo.mvp.contract.LevelCenterContract$View;
import com.seven.movie.lvideo.mvp.presenter.LevelCenterPresenter;
import com.seven.movie.lvideo.mvp.ui.widget.LevelDetailView;
import com.seven.movie.lvideo.mvp.ui.widget.LevelView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0014J\b\u0010\u000b\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0014J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0012\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\bH\u0016¨\u0006\u0018"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/LevelCenterActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/LevelCenterPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/LevelCenterContract$View;", "()V", "getLayoutId", "", "hiddenLoading", "", "initTitleBarView", "initWidget", "killMyself", "providerPageId", "setBtnEnable", "enable", "", "setData", "levelDataBean", "Lcom/seven/movie/commonservice/lvideo/bean/LevelDataBean;", "setUpdateTips", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showLoadingView", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/little_video/LevelCenterActivity")
public final class LevelCenterActivity extends HLWBaseActivity<LevelCenterPresenter> implements LevelCenterContract$View {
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

    protected int providerPageId() {
        return 11;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerLevelCenterComponent.builder().appComponent(appComponent).levelCenterModule(new LevelCenterModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_level_center;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public void killMyself() {
        finish();
    }

    protected void initWidget() {
        super.initWidget();
        initLoading();
        ((StatusBar) _$_findCachedViewById(R.id.sbTitle)).setLeftOnClickListener(new LevelCenterActivity$initWidget$1(this));
    }

    public void setData(@Nullable LevelDataBean levelDataBean) {
        ((LevelView) _$_findCachedViewById(R.id.lvView)).setData(levelDataBean);
        ((LevelDetailView) _$_findCachedViewById(R.id.ldvDetail)).setData(levelDataBean != null ? levelDataBean.getLevelList() : null);
        setUpdateTips(levelDataBean);
        ((LevelView) _$_findCachedViewById(R.id.lvView)).setOnClickListener(new LevelCenterActivity$setData$1(this));
    }

    public void setBtnEnable(boolean z) {
        LevelView levelView = (LevelView) _$_findCachedViewById(R.id.lvView);
        Intrinsics.checkNotNullExpressionValue(levelView, "lvView");
        levelView.setEnabled(z);
    }

    private final void setUpdateTips(LevelDataBean levelDataBean) {
        Integer valueOf;
        String str;
        Object obj;
        StringCompanionObject stringCompanionObject;
        Object[] objArr;
        CharSequence format;
        ArrayList arrayList;
        TextView textView;
        List list = null;
        if (levelDataBean != null) {
            List levelList = levelDataBean.getLevelList();
            if (levelList != null) {
                valueOf = Integer.valueOf(levelList.size());
                Intrinsics.checkNotNull(valueOf);
                if (valueOf.intValue() <= 1) {
                    Object obj2 = (levelDataBean == null ? levelDataBean.getLevelList() : null).get(1);
                    str = "levelDataBean?.levelList[1]";
                    Intrinsics.checkNotNullExpressionValue(obj2, str);
                    valueOf = Integer.valueOf(((LevelListBean) obj2).getVodNum());
                    if (levelDataBean != null) {
                        list = levelDataBean.getLevelList();
                    }
                    obj = list.get(1);
                    Intrinsics.checkNotNullExpressionValue(obj, str);
                    obj = String.valueOf(((LevelListBean) obj).getLikeNum());
                    StringBuilder stringBuilder = new StringBuilder();
                    levelDataBean = levelDataBean.getLevelList().get(0);
                    Intrinsics.checkNotNullExpressionValue(levelDataBean, "levelDataBean.levelList[0]");
                    stringBuilder.append(String.valueOf(((LevelListBean) levelDataBean).getCommonRate()));
                    stringBuilder.append("%");
                    levelDataBean = stringBuilder.toString();
                } else {
                    valueOf = Integer.valueOf(0);
                    obj = "0";
                    levelDataBean = "0%";
                }
                stringCompanionObject = StringCompanionObject.INSTANCE;
                str = getResources().getString(R.string.level_rule_text);
                Intrinsics.checkNotNullExpressionValue(str, "resources.getString(R.string.level_rule_text)");
                objArr = new Object[]{valueOf, obj, levelDataBean};
                format = String.format(str, Arrays.copyOf(objArr, objArr.length));
                Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
                arrayList = new ArrayList();
                arrayList.add(String.valueOf(valueOf.intValue()));
                Intrinsics.checkNotNull(obj);
                arrayList.add(obj);
                Intrinsics.checkNotNull(levelDataBean);
                arrayList.add(levelDataBean);
                textView = (TextView) _$_findCachedViewById(R.id.tvUpdateTips);
                Intrinsics.checkNotNullExpressionValue(textView, "tvUpdateTips");
                textView.setText(format);
            }
        }
        valueOf = null;
        Intrinsics.checkNotNull(valueOf);
        if (valueOf.intValue() <= 1) {
            valueOf = Integer.valueOf(0);
            obj = "0";
            levelDataBean = "0%";
        } else {
            if (levelDataBean == null) {
            }
            Object obj22 = (levelDataBean == null ? levelDataBean.getLevelList() : null).get(1);
            str = "levelDataBean?.levelList[1]";
            Intrinsics.checkNotNullExpressionValue(obj22, str);
            valueOf = Integer.valueOf(((LevelListBean) obj22).getVodNum());
            if (levelDataBean != null) {
                list = levelDataBean.getLevelList();
            }
            obj = list.get(1);
            Intrinsics.checkNotNullExpressionValue(obj, str);
            obj = String.valueOf(((LevelListBean) obj).getLikeNum());
            StringBuilder stringBuilder2 = new StringBuilder();
            levelDataBean = levelDataBean.getLevelList().get(0);
            Intrinsics.checkNotNullExpressionValue(levelDataBean, "levelDataBean.levelList[0]");
            stringBuilder2.append(String.valueOf(((LevelListBean) levelDataBean).getCommonRate()));
            stringBuilder2.append("%");
            levelDataBean = stringBuilder2.toString();
        }
        stringCompanionObject = StringCompanionObject.INSTANCE;
        str = getResources().getString(R.string.level_rule_text);
        Intrinsics.checkNotNullExpressionValue(str, "resources.getString(R.string.level_rule_text)");
        objArr = new Object[]{valueOf, obj, levelDataBean};
        format = String.format(str, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
        arrayList = new ArrayList();
        arrayList.add(String.valueOf(valueOf.intValue()));
        Intrinsics.checkNotNull(obj);
        arrayList.add(obj);
        Intrinsics.checkNotNull(levelDataBean);
        arrayList.add(levelDataBean);
        textView = (TextView) _$_findCachedViewById(R.id.tvUpdateTips);
        Intrinsics.checkNotNullExpressionValue(textView, "tvUpdateTips");
        textView.setText(format);
    }

    public void showLoadingView() {
        this.mLoadingDialog.showDialog();
    }

    public void hiddenLoading() {
        this.mLoadingDialog.hiddenDialog();
    }
}

package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerSelectPicComponent;
import com.seven.movie.lvideo.di.module.SelectPicModule;
import com.seven.movie.lvideo.mvp.contract.SelectPicContract$View;
import com.seven.movie.lvideo.mvp.model.data.VideoUtils;
import com.seven.movie.lvideo.mvp.model.entity.UploadVideoInfo;
import com.seven.movie.lvideo.mvp.presenter.SelectPicPresenter;
import com.seven.movie.lvideo.mvp.ui.adapter.SelectPicAdapter;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0013H\u0014J\u0006\u0010\u0015\u001a\u00020\u0013J\b\u0010\u0016\u001a\u00020\u0013H\u0014J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\u0016\u0010\u0018\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/SelectPicActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/SelectPicPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/SelectPicContract$View;", "()V", "adapter", "Lcom/seven/movie/lvideo/mvp/ui/adapter/SelectPicAdapter;", "getAdapter", "()Lcom/seven/movie/lvideo/mvp/ui/adapter/SelectPicAdapter;", "setAdapter", "(Lcom/seven/movie/lvideo/mvp/ui/adapter/SelectPicAdapter;)V", "mLinearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "position", "", "selectPicService", "Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "getLayoutId", "initRecyclerView", "", "initTitleBarView", "initView", "initWidget", "killMyself", "setData", "list", "", "Lcom/seven/movie/lvideo/mvp/model/entity/UploadVideoInfo;", "setImageViewWidthHeight", "uploadVideoInfo", "setPosition", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/little_video/SelectPicActivity")
public final class SelectPicActivity extends HLWBaseActivity<SelectPicPresenter> implements SelectPicContract$View {
    private HashMap _$_findViewCache;
    @NotNull
    public SelectPicAdapter adapter;
    private LinearLayoutManager mLinearLayoutManager;
    private int position;
    private SelectPicService selectPicService;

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

    @NotNull
    public final SelectPicAdapter getAdapter() {
        SelectPicAdapter selectPicAdapter = this.adapter;
        if (selectPicAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return selectPicAdapter;
    }

    public final void setAdapter(@NotNull SelectPicAdapter selectPicAdapter) {
        Intrinsics.checkNotNullParameter(selectPicAdapter, "<set-?>");
        this.adapter = selectPicAdapter;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSelectPicComponent.builder().appComponent(appComponent).selectPicModule(new SelectPicModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_select_pic;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initWidget() {
        this.selectPicService = (SelectPicService) ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_SELECT_PIC_SERVICE);
        initView();
        initRecyclerView();
    }

    public void killMyself() {
        finish();
    }

    public final void initView() {
        ((TextView) _$_findCachedViewById(R.id.tvCancel)).setOnClickListener(new SelectPicActivity$initView$1(this));
        ((TextView) _$_findCachedViewById(R.id.tvSave)).setOnClickListener(new SelectPicActivity$initView$2(this));
    }

    public final void initRecyclerView() {
        this.mLinearLayoutManager = new LinearLayoutManager(this, 0, false);
        this.adapter = new SelectPicAdapter();
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rlList);
        String str = "rlList";
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        LayoutManager layoutManager = this.mLinearLayoutManager;
        if (layoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
        }
        recyclerView.setLayoutManager(layoutManager);
        recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rlList);
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        Adapter adapter = this.adapter;
        String str2 = "adapter";
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        recyclerView.setAdapter(adapter);
        BaseQuickAdapter baseQuickAdapter = this.adapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str2);
        }
        baseQuickAdapter.setOnItemClickListener(new SelectPicActivity$initRecyclerView$1(this));
    }

    public void setData(@NotNull List<? extends UploadVideoInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        BaseQuickAdapter baseQuickAdapter = this.adapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        baseQuickAdapter.setNewData(list);
    }

    public void setPosition(int i) {
        this.position = i;
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.imgSelect);
        BaseQuickAdapter baseQuickAdapter = this.adapter;
        if (baseQuickAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        i = baseQuickAdapter.getData().get(i);
        Intrinsics.checkNotNullExpressionValue(i, "adapter.data[position]");
        imageView.setImageBitmap(((UploadVideoInfo) i).getBitmap());
    }

    public void setImageViewWidthHeight(@NotNull UploadVideoInfo uploadVideoInfo) {
        Intrinsics.checkNotNullParameter(uploadVideoInfo, "uploadVideoInfo");
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.imgSelect);
        Intrinsics.checkNotNullExpressionValue(imageView, "imgSelect");
        LayoutParams layoutParams = imageView.getLayoutParams();
        if (VideoUtils.isVertical(uploadVideoInfo)) {
            layoutParams.width = VideoUtils.getVideoWidth(this, uploadVideoInfo);
            layoutParams.height = VideoUtils.getScreenHeight(this);
            return;
        }
        layoutParams.width = (int) DeviceUtils.getScreenWidth(this);
        layoutParams.height = VideoUtils.getVideoHeight(this, uploadVideoInfo);
    }
}

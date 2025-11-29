package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.SelectPicContract;
import com.seven.movie.lvideo.mvp.model.data.VideoPicManager;
import com.seven.movie.lvideo.mvp.model.data.VideoUtils;
import com.seven.movie.lvideo.mvp.model.entity.UploadVideoInfo;
import com.seven.movie.lvideo.mvp.p093ui.adapter.SelectPicAdapter;
import com.seven.movie.lvideo.mvp.presenter.SelectPicPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerSelectPicComponent;
import com.seven.movie.lvideo.p092di.module.SelectPicModule;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.LVideo.LVIDEO_SELECT_PIC_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0013H\u0014J\u0006\u0010\u0015\u001a\u00020\u0013J\b\u0010\u0016\u001a\u00020\u0013H\u0014J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\u0016\u0010\u0018\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001bH\u0016J\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/SelectPicActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/SelectPicPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/SelectPicContract$View;", "()V", "adapter", "Lcom/seven/movie/lvideo/mvp/ui/adapter/SelectPicAdapter;", "getAdapter", "()Lcom/seven/movie/lvideo/mvp/ui/adapter/SelectPicAdapter;", "setAdapter", "(Lcom/seven/movie/lvideo/mvp/ui/adapter/SelectPicAdapter;)V", "mLinearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "position", "", "selectPicService", "Lcom/seven/movie/commonservice/lvideo/service/SelectPicService;", "getLayoutId", "initRecyclerView", "", "initTitleBarView", "initView", "initWidget", "killMyself", "setData", "list", "", "Lcom/seven/movie/lvideo/mvp/model/entity/UploadVideoInfo;", "setImageViewWidthHeight", "uploadVideoInfo", "setPosition", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.SelectPicActivity */
/* loaded from: classes14.dex */
public final class SelectPicActivity extends HLWBaseActivity<SelectPicPresenter> implements SelectPicContract.View {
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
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

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerSelectPicComponent.builder().appComponent(appComponent).selectPicModule(new SelectPicModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4717R.C4724layout.activity_select_pic;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        this.selectPicService = (SelectPicService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SELECT_PIC_SERVICE);
        initView();
        initRecyclerView();
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }

    public final void initView() {
        ((TextView) _$_findCachedViewById(C4717R.C4722id.tvCancel)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.SelectPicActivity$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectPicActivity.this.killMyself();
            }
        });
        ((TextView) _$_findCachedViewById(C4717R.C4722id.tvSave)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.SelectPicActivity$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectPicService selectPicService;
                String str;
                int i;
                int i2;
                selectPicService = SelectPicActivity.this.selectPicService;
                if (selectPicService != null) {
                    List<UploadVideoInfo> data = SelectPicActivity.this.getAdapter().getData();
                    i2 = SelectPicActivity.this.position;
                    UploadVideoInfo uploadVideoInfo = data.get(i2);
                    Intrinsics.checkNotNullExpressionValue(uploadVideoInfo, "adapter.data[position]");
                    str = selectPicService.changeVideoCover(uploadVideoInfo.getBitmap());
                } else {
                    str = null;
                }
                Intent intent = new Intent();
                i = SelectPicActivity.this.position;
                intent.putExtra("position", i);
                intent.putExtra(ApiConstant.IAMGE_PATH, str);
                SelectPicActivity.this.setResult(-1, intent);
                SelectPicActivity.this.killMyself();
            }
        });
    }

    public final void initRecyclerView() {
        this.mLinearLayoutManager = new LinearLayoutManager(this, 0, false);
        this.adapter = new SelectPicAdapter();
        RecyclerView rlList = (RecyclerView) _$_findCachedViewById(C4717R.C4722id.rlList);
        Intrinsics.checkNotNullExpressionValue(rlList, "rlList");
        LinearLayoutManager linearLayoutManager = this.mLinearLayoutManager;
        if (linearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
        }
        rlList.setLayoutManager(linearLayoutManager);
        RecyclerView rlList2 = (RecyclerView) _$_findCachedViewById(C4717R.C4722id.rlList);
        Intrinsics.checkNotNullExpressionValue(rlList2, "rlList");
        SelectPicAdapter selectPicAdapter = this.adapter;
        if (selectPicAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        rlList2.setAdapter(selectPicAdapter);
        SelectPicAdapter selectPicAdapter2 = this.adapter;
        if (selectPicAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        selectPicAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.SelectPicActivity$initRecyclerView$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                SelectPicActivity.this.position = i;
                VideoPicManager.getInstance().setSelectData(SelectPicActivity.this.getAdapter().getData(), i);
                SelectPicActivity.this.getAdapter().notifyDataSetChanged();
                UploadVideoInfo uploadVideoInfo = SelectPicActivity.this.getAdapter().getData().get(i);
                Intrinsics.checkNotNullExpressionValue(uploadVideoInfo, "adapter.data[i]");
                ((ImageView) SelectPicActivity.this._$_findCachedViewById(C4717R.C4722id.imgSelect)).setImageBitmap(uploadVideoInfo.getBitmap());
            }
        });
    }

    @Override // com.seven.movie.lvideo.mvp.contract.SelectPicContract.View
    public void setData(@NotNull List<? extends UploadVideoInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        SelectPicAdapter selectPicAdapter = this.adapter;
        if (selectPicAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        selectPicAdapter.setNewData(list);
    }

    @Override // com.seven.movie.lvideo.mvp.contract.SelectPicContract.View
    public void setPosition(int i) {
        this.position = i;
        ImageView imageView = (ImageView) _$_findCachedViewById(C4717R.C4722id.imgSelect);
        SelectPicAdapter selectPicAdapter = this.adapter;
        if (selectPicAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        UploadVideoInfo uploadVideoInfo = selectPicAdapter.getData().get(i);
        Intrinsics.checkNotNullExpressionValue(uploadVideoInfo, "adapter.data[position]");
        imageView.setImageBitmap(uploadVideoInfo.getBitmap());
    }

    @Override // com.seven.movie.lvideo.mvp.contract.SelectPicContract.View
    public void setImageViewWidthHeight(@NotNull UploadVideoInfo uploadVideoInfo) {
        Intrinsics.checkNotNullParameter(uploadVideoInfo, "uploadVideoInfo");
        ImageView imgSelect = (ImageView) _$_findCachedViewById(C4717R.C4722id.imgSelect);
        Intrinsics.checkNotNullExpressionValue(imgSelect, "imgSelect");
        ViewGroup.LayoutParams layoutParams = imgSelect.getLayoutParams();
        if (VideoUtils.isVertical(uploadVideoInfo)) {
            layoutParams.width = VideoUtils.getVideoWidth(this, uploadVideoInfo);
            layoutParams.height = VideoUtils.getScreenHeight(this);
            return;
        }
        layoutParams.width = (int) DeviceUtils.getScreenWidth(this);
        layoutParams.height = VideoUtils.getVideoHeight(this, uploadVideoInfo);
    }
}

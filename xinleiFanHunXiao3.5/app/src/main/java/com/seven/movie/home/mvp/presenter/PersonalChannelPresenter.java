package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.entity.PlateColumnManager;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.home.C4541R;
import com.seven.movie.home.mvp.contract.PersonalChannelContract;
import com.seven.movie.home.mvp.p080ui.adapter.ChannelAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0019J\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u001bj\b\u0012\u0004\u0012\u00020\u0015`\u001cJ\u0012\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0006\u0010 \u001a\u00020\u0017J\u0006\u0010!\u001a\u00020\u0017J\u0006\u0010\"\u001a\u00020\u0017J\u0006\u0010#\u001a\u00020\u0017J\u0006\u0010$\u001a\u00020\u0017J\u0006\u0010%\u001a\u00020\u0017J\u0006\u0010&\u001a\u00020\u0017R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, m104d2 = {"Lcom/seven/movie/home/mvp/presenter/PersonalChannelPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/home/mvp/contract/PersonalChannelContract$Model;", "Lcom/seven/movie/home/mvp/contract/PersonalChannelContract$View;", "model", "rootView", "(Lcom/seven/movie/home/mvp/contract/PersonalChannelContract$Model;Lcom/seven/movie/home/mvp/contract/PersonalChannelContract$View;)V", "channelAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/ChannelAdapter;", "getChannelAdapter", "()Lcom/seven/movie/home/mvp/ui/adapter/ChannelAdapter;", "channelAdapter$delegate", "Lkotlin/Lazy;", "channelMoreAdapter", "getChannelMoreAdapter", "channelMoreAdapter$delegate", "isEdit", "", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "plateColumn", "Lcom/seven/movie/commondata/entity/rep/PlateColumn;", "addChannel", "", "getAddData", "", "getSubData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "init", "dataBundle", "Landroid/os/Bundle;", "initRecyclerView", "refreshMorePlateData", "refreshPlateData", "refreshResetData", "refreshRevertData", "setEdit", "setResetData", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class PersonalChannelPresenter extends HLWBasePresenter<PersonalChannelContract.Model, PersonalChannelContract.View> {
    private final Lazy channelAdapter$delegate;
    private final Lazy channelMoreAdapter$delegate;
    private boolean isEdit;
    private PopupWindowService mPopupWindowService;
    private PlateColumn plateColumn;

    /* JADX INFO: Access modifiers changed from: private */
    public final ChannelAdapter getChannelAdapter() {
        return (ChannelAdapter) this.channelAdapter$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ChannelAdapter getChannelMoreAdapter() {
        return (ChannelAdapter) this.channelMoreAdapter$delegate.getValue();
    }

    public static final /* synthetic */ PersonalChannelContract.View access$getMRootView$p(PersonalChannelPresenter personalChannelPresenter) {
        return (PersonalChannelContract.View) personalChannelPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PersonalChannelPresenter(@NotNull PersonalChannelContract.Model model, @NotNull PersonalChannelContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(PersonalChannelPresenter$channelAdapter$2.INSTANCE);
        this.channelAdapter$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(PersonalChannelPresenter$channelMoreAdapter$2.INSTANCE);
        this.channelMoreAdapter$delegate = lazy2;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.mPopupWindowService = (PopupWindowService) convertServiceForUri;
        initRecyclerView();
    }

    public final void initRecyclerView() {
        getChannelAdapter().setType(1);
        getChannelMoreAdapter().setType(2);
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(((PersonalChannelContract.View) mRootView).getHActivity(), 3);
        V mRootView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
        GridLayoutManager gridLayoutManager2 = new GridLayoutManager(((PersonalChannelContract.View) mRootView2).getHActivity(), 3);
        ((PersonalChannelContract.View) this.mRootView).getChannelView().setLayoutManager(gridLayoutManager);
        ((PersonalChannelContract.View) this.mRootView).getChannelMoreView().setLayoutManager(gridLayoutManager2);
        ((PersonalChannelContract.View) this.mRootView).getChannelView().setAdapter(getChannelAdapter());
        ((PersonalChannelContract.View) this.mRootView).getChannelMoreView().setAdapter(getChannelMoreAdapter());
        getChannelAdapter().setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.home.mvp.presenter.PersonalChannelPresenter$initRecyclerView$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                ChannelAdapter channelAdapter;
                ChannelAdapter channelAdapter2;
                PlateColumn plateColumn;
                ChannelAdapter channelAdapter3;
                ChannelAdapter channelAdapter4;
                PlateColumn plateColumn2;
                ChannelAdapter channelMoreAdapter;
                ChannelAdapter channelMoreAdapter2;
                Intrinsics.checkNotNullExpressionValue(view, "view");
                if (view.getId() == C4541R.C4546id.rl_layout) {
                    PersonalChannelPresenter personalChannelPresenter = PersonalChannelPresenter.this;
                    channelAdapter = personalChannelPresenter.getChannelAdapter();
                    personalChannelPresenter.plateColumn = channelAdapter.getData().get(i);
                    channelAdapter2 = PersonalChannelPresenter.this.getChannelAdapter();
                    if (channelAdapter2.isEdit()) {
                        plateColumn = PersonalChannelPresenter.this.plateColumn;
                        if (plateColumn == null || plateColumn.isPersonalityFlag()) {
                            channelAdapter3 = PersonalChannelPresenter.this.getChannelAdapter();
                            channelAdapter3.getData().remove(i);
                            channelAdapter4 = PersonalChannelPresenter.this.getChannelAdapter();
                            channelAdapter4.notifyDataSetChanged();
                            plateColumn2 = PersonalChannelPresenter.this.plateColumn;
                            if (plateColumn2 != null) {
                                channelMoreAdapter = PersonalChannelPresenter.this.getChannelMoreAdapter();
                                channelMoreAdapter.getData().add(plateColumn2);
                                channelMoreAdapter2 = PersonalChannelPresenter.this.getChannelMoreAdapter();
                                channelMoreAdapter2.notifyDataSetChanged();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    PersonalChannelPresenter.access$getMRootView$p(PersonalChannelPresenter.this).killMyself();
                    EventBus.getDefault().post(Integer.valueOf(i), EventBusHub.REFRESH_INDEX_CHANNEL);
                }
            }
        });
        getChannelMoreAdapter().setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.seven.movie.home.mvp.presenter.PersonalChannelPresenter$initRecyclerView$2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                ChannelAdapter channelMoreAdapter;
                ChannelAdapter channelMoreAdapter2;
                PlateColumn plateColumn;
                PlateColumn plateColumn2;
                String str;
                PlateColumn plateColumn3;
                ChannelAdapter channelMoreAdapter3;
                ChannelAdapter channelMoreAdapter4;
                ChannelAdapter channelMoreAdapter5;
                PlateColumn plateColumn4;
                ChannelAdapter channelAdapter;
                ChannelAdapter channelAdapter2;
                Intrinsics.checkNotNullExpressionValue(view, "view");
                if (view.getId() == C4541R.C4546id.rl_layout) {
                    channelMoreAdapter = PersonalChannelPresenter.this.getChannelMoreAdapter();
                    if (channelMoreAdapter.isEdit()) {
                        PersonalChannelPresenter personalChannelPresenter = PersonalChannelPresenter.this;
                        channelMoreAdapter3 = personalChannelPresenter.getChannelMoreAdapter();
                        personalChannelPresenter.plateColumn = channelMoreAdapter3.getData().get(i);
                        channelMoreAdapter4 = PersonalChannelPresenter.this.getChannelMoreAdapter();
                        channelMoreAdapter4.getData().remove(i);
                        channelMoreAdapter5 = PersonalChannelPresenter.this.getChannelMoreAdapter();
                        channelMoreAdapter5.notifyDataSetChanged();
                        plateColumn4 = PersonalChannelPresenter.this.plateColumn;
                        if (plateColumn4 != null) {
                            channelAdapter = PersonalChannelPresenter.this.getChannelAdapter();
                            channelAdapter.getData().add(plateColumn4);
                            channelAdapter2 = PersonalChannelPresenter.this.getChannelAdapter();
                            channelAdapter2.notifyDataSetChanged();
                            return;
                        }
                        return;
                    }
                    PersonalChannelPresenter personalChannelPresenter2 = PersonalChannelPresenter.this;
                    channelMoreAdapter2 = personalChannelPresenter2.getChannelMoreAdapter();
                    personalChannelPresenter2.plateColumn = channelMoreAdapter2.getData().get(i);
                    Bundle bundle = new Bundle();
                    plateColumn = PersonalChannelPresenter.this.plateColumn;
                    bundle.putParcelable("args_column_item", plateColumn);
                    bundle.putBoolean(ApiConstant.IS_ACTIVITY, true);
                    plateColumn2 = PersonalChannelPresenter.this.plateColumn;
                    if (plateColumn2 == null || plateColumn2.getPlateType() != 3) {
                        plateColumn3 = PersonalChannelPresenter.this.plateColumn;
                        str = (plateColumn3 == null || plateColumn3.getPlateType() != 4) ? RouterHub.HomeComponent.HOME_GROUP_COLUMN_FLOW_FRAGMENT : RouterHub.HomeComponent.HOME_GROUP_COLUMN_UP_FRAGMENT;
                    } else {
                        str = RouterHub.HomeComponent.HOME_GROUP_COLUMN_FRAGMENT;
                    }
                    EventBus.getDefault().post(new PagerData(str, bundle), EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY);
                }
            }
        });
        getChannelAdapter().setNewData(getSubData());
        getChannelMoreAdapter().setNewData(getAddData());
    }

    @NotNull
    public final ArrayList<PlateColumn> getSubData() {
        ArrayList<PlateColumn> fetchPlateColumnInfo = PlateColumnManager.INSTANCE.fetchPlateColumnInfo();
        return fetchPlateColumnInfo != null ? fetchPlateColumnInfo : new ArrayList<>();
    }

    @NotNull
    public final List<PlateColumn> getAddData() {
        ArrayList<PlateColumn> fetchMorePlateColumnInfo = PlateColumnManager.INSTANCE.fetchMorePlateColumnInfo();
        return fetchMorePlateColumnInfo != null ? fetchMorePlateColumnInfo : new ArrayList();
    }

    public final void setResetData() {
        if (this.isEdit) {
            refreshResetData();
            return;
        }
        PopupWindowService popupWindowService = this.mPopupWindowService;
        if (popupWindowService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPopupWindowService");
        }
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        popupWindowService.centerPopupConfirm(((PersonalChannelContract.View) mRootView).getHActivity(), "系统预设", "按下确定后，频道将还原回系统预设的顺序", "取消", PersonalChannelPresenter$setResetData$1.INSTANCE, "确定", new View.OnClickListener() { // from class: com.seven.movie.home.mvp.presenter.PersonalChannelPresenter$setResetData$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PersonalChannelPresenter.this.refreshRevertData();
                EventBus.getDefault().post(true, EventBusHub.REFRESH_MAIN_RESET_CHANNEL);
            }
        });
    }

    public final void setEdit() {
        this.isEdit = !this.isEdit;
        if (this.isEdit) {
            ((PersonalChannelContract.View) this.mRootView).setEditText("完成");
            ((PersonalChannelContract.View) this.mRootView).setResetText("一键移除");
        } else {
            ((PersonalChannelContract.View) this.mRootView).setEditText("编辑");
            ((PersonalChannelContract.View) this.mRootView).setResetText("系统预设");
            refreshPlateData();
            refreshMorePlateData();
        }
        getChannelAdapter().setStatus(this.isEdit);
        getChannelMoreAdapter().setStatus(this.isEdit);
        getChannelAdapter().notifyDataSetChanged();
        getChannelMoreAdapter().notifyDataSetChanged();
    }

    public final void refreshPlateData() {
        List<PlateColumn> data = getChannelAdapter().getData();
        if (data != null) {
            ArrayList arrayList = (ArrayList) data;
            EventBus.getDefault().post(arrayList, EventBusHub.REFRESH_MAIN_CHANNEL);
            PlateColumnManager.INSTANCE.savePlateColumnInfo(arrayList);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }

    public final void refreshMorePlateData() {
        List<PlateColumn> data = getChannelMoreAdapter().getData();
        if (data != null) {
            PlateColumnManager.INSTANCE.saveMorePlateColumnInfo((ArrayList) data);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }

    public final void refreshRevertData() {
        ArrayList<PlateColumn> fetchDefaultPlateColumn = PlateColumnManager.INSTANCE.fetchDefaultPlateColumn();
        PlateColumnManager.INSTANCE.savePlateColumnInfo(fetchDefaultPlateColumn);
        getChannelAdapter().setNewData(fetchDefaultPlateColumn);
        ArrayList<PlateColumn> fetchMoreDefaultPlateColumnInfo = PlateColumnManager.INSTANCE.fetchMoreDefaultPlateColumnInfo();
        PlateColumnManager.INSTANCE.saveMorePlateColumnInfo(fetchMoreDefaultPlateColumnInfo);
        getChannelMoreAdapter().setNewData(fetchMoreDefaultPlateColumnInfo);
    }

    public final void refreshResetData() {
        List<PlateColumn> data = getChannelAdapter().getData();
        if (data != null) {
            ArrayList arrayList = (ArrayList) data;
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "list.iterator()");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                PlateColumn plateColumn = (PlateColumn) next;
                if (plateColumn.isPersonalityFlag()) {
                    arrayList2.add(plateColumn);
                    it2.remove();
                }
            }
            getChannelAdapter().setNewData(arrayList);
            getChannelMoreAdapter().addData((Collection) arrayList2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }

    @Subscriber(tag = EventBusHub.REFRESH_MAIN_ADD_CHANNEL)
    public final void addChannel(@NotNull PlateColumn plateColumn) {
        Intrinsics.checkNotNullParameter(plateColumn, "plateColumn");
        List<PlateColumn> data = getChannelAdapter().getData();
        if (data != null) {
            ArrayList arrayList = (ArrayList) data;
            arrayList.add(plateColumn);
            getChannelAdapter().setNewData(arrayList);
            PlateColumnManager.INSTANCE.addPlateColumnInfo(plateColumn);
            EventBus.getDefault().post(arrayList, EventBusHub.REFRESH_MAIN_CHANNEL);
            List<PlateColumn> data2 = getChannelMoreAdapter().getData();
            if (data2 != null) {
                ArrayList arrayList2 = (ArrayList) data2;
                arrayList2.remove(plateColumn);
                getChannelMoreAdapter().setNewData(arrayList2);
                PlateColumnManager.INSTANCE.removeMorePlateColumnInfo(plateColumn);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }
}

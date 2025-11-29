package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.entity.PlateColumnManager;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.home.mvp.contract.PersonalChannelContract$Model;
import com.seven.movie.home.mvp.contract.PersonalChannelContract$View;
import com.seven.movie.home.mvp.ui.adapter.ChannelAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0019J\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u001bj\b\u0012\u0004\u0012\u00020\u0015`\u001cJ\u0012\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0006\u0010 \u001a\u00020\u0017J\u0006\u0010!\u001a\u00020\u0017J\u0006\u0010\"\u001a\u00020\u0017J\u0006\u0010#\u001a\u00020\u0017J\u0006\u0010$\u001a\u00020\u0017J\u0006\u0010%\u001a\u00020\u0017J\u0006\u0010&\u001a\u00020\u0017R\u001b\u0010\u0007\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X.¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/seven/movie/home/mvp/presenter/PersonalChannelPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/home/mvp/contract/PersonalChannelContract$Model;", "Lcom/seven/movie/home/mvp/contract/PersonalChannelContract$View;", "model", "rootView", "(Lcom/seven/movie/home/mvp/contract/PersonalChannelContract$Model;Lcom/seven/movie/home/mvp/contract/PersonalChannelContract$View;)V", "channelAdapter", "Lcom/seven/movie/home/mvp/ui/adapter/ChannelAdapter;", "getChannelAdapter", "()Lcom/seven/movie/home/mvp/ui/adapter/ChannelAdapter;", "channelAdapter$delegate", "Lkotlin/Lazy;", "channelMoreAdapter", "getChannelMoreAdapter", "channelMoreAdapter$delegate", "isEdit", "", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "plateColumn", "Lcom/seven/movie/commondata/entity/rep/PlateColumn;", "addChannel", "", "getAddData", "", "getSubData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "init", "dataBundle", "Landroid/os/Bundle;", "initRecyclerView", "refreshMorePlateData", "refreshPlateData", "refreshResetData", "refreshRevertData", "setEdit", "setResetData", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class PersonalChannelPresenter extends HLWBasePresenter<PersonalChannelContract$Model, PersonalChannelContract$View> {
    private final Lazy channelAdapter$delegate = LazyKt.lazy(PersonalChannelPresenter$channelAdapter$2.INSTANCE);
    private final Lazy channelMoreAdapter$delegate = LazyKt.lazy(PersonalChannelPresenter$channelMoreAdapter$2.INSTANCE);
    private boolean isEdit;
    private PopupWindowService mPopupWindowService;
    private PlateColumn plateColumn;

    private final ChannelAdapter getChannelAdapter() {
        return (ChannelAdapter) this.channelAdapter$delegate.getValue();
    }

    private final ChannelAdapter getChannelMoreAdapter() {
        return (ChannelAdapter) this.channelMoreAdapter$delegate.getValue();
    }

    @Inject
    public PersonalChannelPresenter(@NotNull PersonalChannelContract$Model personalChannelContract$Model, @NotNull PersonalChannelContract$View personalChannelContract$View) {
        Intrinsics.checkNotNullParameter(personalChannelContract$Model, "model");
        Intrinsics.checkNotNullParameter(personalChannelContract$View, "rootView");
        super(personalChannelContract$Model, personalChannelContract$View);
    }

    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        bundle = ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        Intrinsics.checkNotNullExpressionValue(bundle, "ARouterUtils.convertServ…ent.POPUP_WINDOW_SERVICE)");
        this.mPopupWindowService = (PopupWindowService) bundle;
        initRecyclerView();
    }

    public final void initRecyclerView() {
        getChannelAdapter().setType(1);
        getChannelMoreAdapter().setType(2);
        IView iView = this.mRootView;
        String str = "mRootView";
        Intrinsics.checkNotNullExpressionValue(iView, str);
        LayoutManager gridLayoutManager = new GridLayoutManager(((PersonalChannelContract$View) iView).getHActivity(), 3);
        IView iView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView2, str);
        LayoutManager gridLayoutManager2 = new GridLayoutManager(((PersonalChannelContract$View) iView2).getHActivity(), 3);
        ((PersonalChannelContract$View) this.mRootView).getChannelView().setLayoutManager(gridLayoutManager);
        ((PersonalChannelContract$View) this.mRootView).getChannelMoreView().setLayoutManager(gridLayoutManager2);
        ((PersonalChannelContract$View) this.mRootView).getChannelView().setAdapter(getChannelAdapter());
        ((PersonalChannelContract$View) this.mRootView).getChannelMoreView().setAdapter(getChannelMoreAdapter());
        getChannelAdapter().setOnItemChildClickListener(new PersonalChannelPresenter$initRecyclerView$1(this));
        getChannelMoreAdapter().setOnItemChildClickListener(new PersonalChannelPresenter$initRecyclerView$2(this));
        getChannelAdapter().setNewData(getSubData());
        getChannelMoreAdapter().setNewData(getAddData());
    }

    @NotNull
    public final ArrayList<PlateColumn> getSubData() {
        ArrayList<PlateColumn> fetchPlateColumnInfo = PlateColumnManager.INSTANCE.fetchPlateColumnInfo();
        return fetchPlateColumnInfo != null ? fetchPlateColumnInfo : new ArrayList();
    }

    @NotNull
    public final List<PlateColumn> getAddData() {
        List<PlateColumn> fetchMorePlateColumnInfo = PlateColumnManager.INSTANCE.fetchMorePlateColumnInfo();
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
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        popupWindowService.centerPopupConfirm(((PersonalChannelContract$View) iView).getHActivity(), "系统预设", "按下确定后，频道将还原回系统预设的顺序", "取消", PersonalChannelPresenter$setResetData$1.INSTANCE, "确定", new PersonalChannelPresenter$setResetData$2(this));
    }

    public final void setEdit() {
        this.isEdit ^= 1;
        if (this.isEdit) {
            ((PersonalChannelContract$View) this.mRootView).setEditText("完成");
            ((PersonalChannelContract$View) this.mRootView).setResetText("一键移除");
        } else {
            ((PersonalChannelContract$View) this.mRootView).setEditText("编辑");
            ((PersonalChannelContract$View) this.mRootView).setResetText("系统预设");
            refreshPlateData();
            refreshMorePlateData();
        }
        getChannelAdapter().setStatus(this.isEdit);
        getChannelMoreAdapter().setStatus(this.isEdit);
        getChannelAdapter().notifyDataSetChanged();
        getChannelMoreAdapter().notifyDataSetChanged();
    }

    public final void refreshPlateData() {
        List data = getChannelAdapter().getData();
        if (data != null) {
            ArrayList arrayList = (ArrayList) data;
            EventBus.getDefault().post(arrayList, EventBusHub.REFRESH_MAIN_CHANNEL);
            PlateColumnManager.INSTANCE.savePlateColumnInfo(arrayList);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }

    public final void refreshMorePlateData() {
        List data = getChannelMoreAdapter().getData();
        if (data != null) {
            PlateColumnManager.INSTANCE.saveMorePlateColumnInfo((ArrayList) data);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }

    public final void refreshRevertData() {
        List fetchDefaultPlateColumn = PlateColumnManager.INSTANCE.fetchDefaultPlateColumn();
        PlateColumnManager.INSTANCE.savePlateColumnInfo(fetchDefaultPlateColumn);
        getChannelAdapter().setNewData(fetchDefaultPlateColumn);
        fetchDefaultPlateColumn = PlateColumnManager.INSTANCE.fetchMoreDefaultPlateColumnInfo();
        PlateColumnManager.INSTANCE.saveMorePlateColumnInfo(fetchDefaultPlateColumn);
        getChannelMoreAdapter().setNewData(fetchDefaultPlateColumn);
    }

    public final void refreshResetData() {
        List data = getChannelAdapter().getData();
        if (data != null) {
            ArrayList arrayList = (ArrayList) data;
            Collection arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "list.iterator()");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
                PlateColumn plateColumn = (PlateColumn) next;
                if (plateColumn.isPersonalityFlag()) {
                    arrayList2.add(plateColumn);
                    it.remove();
                }
            }
            getChannelAdapter().setNewData(arrayList);
            getChannelMoreAdapter().addData(arrayList2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */");
    }

    @Subscriber(tag = "refresh_main_add_channel")
    public final void addChannel(@NotNull PlateColumn plateColumn) {
        Intrinsics.checkNotNullParameter(plateColumn, "plateColumn");
        List data = getChannelAdapter().getData();
        String str = "null cannot be cast to non-null type kotlin.collections.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> /* = java.util.ArrayList<com.seven.movie.commondata.entity.rep.PlateColumn> */";
        if (data != null) {
            ArrayList arrayList = (ArrayList) data;
            arrayList.add(plateColumn);
            getChannelAdapter().setNewData(arrayList);
            PlateColumnManager.INSTANCE.addPlateColumnInfo(plateColumn);
            EventBus.getDefault().post(arrayList, EventBusHub.REFRESH_MAIN_CHANNEL);
            data = getChannelMoreAdapter().getData();
            if (data != null) {
                arrayList = (ArrayList) data;
                arrayList.remove(plateColumn);
                getChannelMoreAdapter().setNewData(arrayList);
                PlateColumnManager.INSTANCE.removeMorePlateColumnInfo(plateColumn);
                return;
            }
            throw new NullPointerException(str);
        }
        throw new NullPointerException(str);
    }
}

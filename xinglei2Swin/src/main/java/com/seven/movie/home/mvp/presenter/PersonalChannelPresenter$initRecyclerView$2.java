package com.seven.movie.home.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonsdk.core.EventBusHub.PLAYER_CONTAINER;
import com.seven.movie.commonsdk.core.RouterHub.HomeComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.home.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "baseQuickAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "", "onItemChildClick"}, k = 3, mv = {1, 4, 0})
final class PersonalChannelPresenter$initRecyclerView$2 implements BaseQuickAdapter$OnItemChildClickListener {
    final /* synthetic */ PersonalChannelPresenter this$0;

    PersonalChannelPresenter$initRecyclerView$2(PersonalChannelPresenter personalChannelPresenter) {
        this.this$0 = personalChannelPresenter;
    }

    public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullExpressionValue(view, "view");
        if (view.getId() == R.id.rl_layout) {
            if (PersonalChannelPresenter.access$getChannelMoreAdapter$p(this.this$0).isEdit() != null) {
                baseQuickAdapter = this.this$0;
                PersonalChannelPresenter.access$setPlateColumn$p(baseQuickAdapter, (PlateColumn) PersonalChannelPresenter.access$getChannelMoreAdapter$p(baseQuickAdapter).getData().get(i));
                PersonalChannelPresenter.access$getChannelMoreAdapter$p(this.this$0).getData().remove(i);
                PersonalChannelPresenter.access$getChannelMoreAdapter$p(this.this$0).notifyDataSetChanged();
                baseQuickAdapter = PersonalChannelPresenter.access$getPlateColumn$p(this.this$0);
                if (baseQuickAdapter != null) {
                    PersonalChannelPresenter.access$getChannelAdapter$p(this.this$0).getData().add(baseQuickAdapter);
                    PersonalChannelPresenter.access$getChannelAdapter$p(this.this$0).notifyDataSetChanged();
                }
                return;
            }
            baseQuickAdapter = this.this$0;
            PersonalChannelPresenter.access$setPlateColumn$p(baseQuickAdapter, (PlateColumn) PersonalChannelPresenter.access$getChannelMoreAdapter$p(baseQuickAdapter).getData().get(i));
            baseQuickAdapter = new Bundle();
            baseQuickAdapter.putParcelable("args_column_item", PersonalChannelPresenter.access$getPlateColumn$p(this.this$0));
            baseQuickAdapter.putBoolean(ApiConstant.IS_ACTIVITY, true);
            view = PersonalChannelPresenter.access$getPlateColumn$p(this.this$0);
            if (view == null || view.getPlateType() != 3) {
                view = PersonalChannelPresenter.access$getPlateColumn$p(this.this$0);
                view = (view == null || view.getPlateType() != 4) ? HomeComponent.HOME_GROUP_COLUMN_FLOW_FRAGMENT : HomeComponent.HOME_GROUP_COLUMN_UP_FRAGMENT;
            } else {
                view = HomeComponent.HOME_GROUP_COLUMN_FRAGMENT;
            }
            EventBus.getDefault().post(new PagerData(view, baseQuickAdapter), PLAYER_CONTAINER.INTO_ACTIVITY);
        }
    }
}

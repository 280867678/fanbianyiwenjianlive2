package com.seven.movie.commonres.widget;

import android.os.Bundle;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter$OnItemChildClickListener;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.entity.PostFile;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u000128\u0010\u0002\u001a4\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u0006 \u0005*\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0003¨\u0006\u00010\u0003¨\u0006\u00012\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\b0\b2\u0006\u0010\t\u001a\u00020\nH\n¢\u0006\u0002\b\u000b"}, d2 = {"<anonymous>", "", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "kotlin.jvm.PlatformType", "Lcom/chad/library/adapter/base/BaseViewHolder;", "view", "Landroid/view/View;", "position", "", "onItemChildClick"}, k = 3, mv = {1, 4, 0})
final class SelectPicOrVideoView$initPostFile$1 implements BaseQuickAdapter$OnItemChildClickListener {
    final /* synthetic */ SelectPicOrVideoView this$0;

    SelectPicOrVideoView$initPostFile$1(SelectPicOrVideoView selectPicOrVideoView) {
        this.this$0 = selectPicOrVideoView;
    }

    public final void onItemChildClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
        baseQuickAdapter = null;
        view = view != null ? Integer.valueOf(view.getId()) : null;
        int i2 = R$id.iv_post_file_add;
        if (view != null) {
            if (view.intValue() == i2) {
                this.this$0.selectPicture();
                return;
            }
        }
        i2 = R$id.iv_post_file_del;
        if (view != null) {
            if (view.intValue() == i2) {
                view = this.this$0.getPostFiles();
                if (view != null) {
                    PostFile postFile = (PostFile) view.remove(i);
                }
                view = this.this$0.getPostFiles();
                if (view != null) {
                    baseQuickAdapter = this.this$0.getPostFiles();
                    baseQuickAdapter = (PostFile) view.get(baseQuickAdapter != null ? CollectionsKt.getLastIndex(baseQuickAdapter) : null);
                }
                if (baseQuickAdapter == null || baseQuickAdapter.getViewType() != null) {
                    baseQuickAdapter = new PostFile();
                    baseQuickAdapter.setViewType(0);
                    view = this.this$0.getPostFiles();
                    if (view != null) {
                        view.add(baseQuickAdapter);
                    }
                }
                baseQuickAdapter = this.this$0.mAdapter;
                if (baseQuickAdapter != null) {
                    baseQuickAdapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
        }
        i = R$id.iv_post_file_video_del;
        if (view != null) {
            if (view.intValue() == i) {
                baseQuickAdapter = this.this$0.getPostFiles();
                if (baseQuickAdapter != null) {
                    baseQuickAdapter.clear();
                }
                baseQuickAdapter = new PostFile();
                baseQuickAdapter.setViewType(0);
                view = this.this$0.getPostFiles();
                if (view != null) {
                    view.add(baseQuickAdapter);
                }
                baseQuickAdapter = this.this$0.mAdapter;
                if (baseQuickAdapter != null) {
                    baseQuickAdapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
        }
        i = R$id.iv_post_file_video_img;
        if (view != null) {
            if (view.intValue() == i) {
                view = this.this$0.getPostFiles();
                view = view != null ? (PostFile) view.get(0) : null;
                if (view != null) {
                    baseQuickAdapter = view.getFilePath();
                }
                Bundle bundle = new Bundle();
                bundle.putString(ApiConstant.DATA, baseQuickAdapter);
                baseQuickAdapter = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(baseQuickAdapter, "AppManager.getAppManager()");
                Utils.navigation(baseQuickAdapter.getTopActivity(), LVideo.LVIDEO_SELECT_PIC_ACTIVITY, bundle, 100);
                return;
            }
        }
        baseQuickAdapter = R$id.iv_post_file_example;
        if (view != null) {
            if (view.intValue() == baseQuickAdapter) {
                return;
            }
        }
        baseQuickAdapter = R$id.tv_example;
        if (view != null) {
            view = view.intValue();
        }
    }
}

package com.seven.movie.community.mvp.p073ui.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.helper.HEditHelper;
import com.seven.movie.common.mvp.model.entity.HEditBean;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.model.entity.rep.PageEditRep;
import com.seven.movie.community.mvp.p073ui.widget.CommunityEditItemView;
import com.seven.movie.community.mvp.p073ui.widget.CommunityItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u000e\u0010 \u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0006J\u0014\u0010!\u001a\u00020\u00142\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u001aH\u0002R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000b\"\u0004\b\f\u0010\u0007R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006$"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/CommunityEditAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/common/mvp/model/entity/HEditBean;", "Lcom/seven/movie/community/mvp/model/entity/rep/PageEditRep;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "isCanGotoDetail", "", "(Z)V", "hEditHelper", "Lcom/seven/movie/common/helper/HEditHelper;", "", "()Z", "setCanGotoDetail", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "setPopupWindowService", "(Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;)V", "convert", "", "holder", "model", "getReasonText", "Landroid/text/SpannableString;", "auditRefuseMsg", "", "getStatusText", "context", "Landroid/content/Context;", "postsStatus", "", "setIsCanGoDetail", "sethEditHelper", "showConfuseReason", "reason", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.CommunityEditAdapter */
/* loaded from: classes11.dex */
public final class CommunityEditAdapter extends HLWBaseAdapter<HEditBean<PageEditRep>, HLWBaseViewHolder> {
    private HEditHelper<Object> hEditHelper;
    private boolean isCanGotoDetail;
    @Nullable
    private PopupWindowService popupWindowService;

    public CommunityEditAdapter() {
        this(false, 1, null);
    }

    public CommunityEditAdapter(boolean z) {
        super(C4334R.C4341layout.item_community_edit);
        this.isCanGotoDetail = z;
    }

    public /* synthetic */ CommunityEditAdapter(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    public final boolean isCanGotoDetail() {
        return this.isCanGotoDetail;
    }

    public final void setCanGotoDetail(boolean z) {
        this.isCanGotoDetail = z;
    }

    @Nullable
    public final PopupWindowService getPopupWindowService() {
        return this.popupWindowService;
    }

    public final void setPopupWindowService(@Nullable PopupWindowService popupWindowService) {
        this.popupWindowService = popupWindowService;
    }

    public final void sethEditHelper(@NotNull HEditHelper<Object> hEditHelper) {
        Intrinsics.checkNotNullParameter(hEditHelper, "hEditHelper");
        this.hEditHelper = hEditHelper;
    }

    public final void setIsCanGoDetail(boolean z) {
        this.isCanGotoDetail = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@NotNull HLWBaseViewHolder holder, @NotNull final HEditBean<PageEditRep> model) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(model, "model");
        View view = holder.getView(C4334R.C4339id.img_edit);
        Intrinsics.checkNotNullExpressionValue(view, "holder.getView(R.id.img_edit)");
        final ImageView imageView = (ImageView) view;
        HEditHelper<Object> hEditHelper = this.hEditHelper;
        if (hEditHelper != null) {
            hEditHelper.bindItemView(imageView, model);
        }
        View view2 = holder.getView(C4334R.C4339id.ll_view);
        Intrinsics.checkNotNullExpressionValue(view2, "holder.getView(R.id.ll_view)");
        View view3 = holder.getView(C4334R.C4339id.civ_community_item);
        Intrinsics.checkNotNullExpressionValue(view3, "holder.getView(R.id.civ_community_item)");
        CommunityEditItemView communityEditItemView = (CommunityEditItemView) view3;
        communityEditItemView.setMovieClick(this.isCanGotoDetail);
        CommunityItemView.bindData$default(communityEditItemView, model.getData().convertPageResponse(), false, false, false, 0, 28, null);
        if (!this.isCanGotoDetail) {
            TextView textStatus = communityEditItemView.getTextStatus();
            Context context = communityEditItemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "communityItemView.context");
            textStatus.setText(getStatusText(context, model.getData().getPostsStatus()));
            communityEditItemView.getTextReason().setText(getReasonText(model.getData().getAuditRefushMsg()));
            communityEditItemView.getTextReason().setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityEditAdapter$convert$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    HEditHelper hEditHelper2;
                    hEditHelper2 = CommunityEditAdapter.this.hEditHelper;
                    Intrinsics.checkNotNull(hEditHelper2);
                    if (!hEditHelper2.isEdit()) {
                        CommunityEditAdapter communityEditAdapter = CommunityEditAdapter.this;
                        String auditRefushMsg = ((PageEditRep) model.getData()).getAuditRefushMsg();
                        if (auditRefushMsg == null) {
                            auditRefushMsg = "";
                        }
                        communityEditAdapter.showConfuseReason(auditRefushMsg);
                    }
                }
            });
        }
        communityEditItemView.setReasonVisible(!this.isCanGotoDetail);
        view2.setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.community.mvp.ui.adapter.CommunityEditAdapter$convert$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@NotNull View v) {
                HEditHelper hEditHelper2;
                HEditHelper hEditHelper3;
                Intrinsics.checkNotNullParameter(v, "v");
                hEditHelper2 = CommunityEditAdapter.this.hEditHelper;
                Intrinsics.checkNotNull(hEditHelper2);
                if (hEditHelper2.isEdit()) {
                    hEditHelper3 = CommunityEditAdapter.this.hEditHelper;
                    Intrinsics.checkNotNull(hEditHelper3);
                    hEditHelper3.onEditOnClick(imageView, model);
                } else if (CommunityEditAdapter.this.isCanGotoDetail()) {
                    StartActivityUtils.startCommunityDetail(((PageEditRep) model.getData()).getId(), null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showConfuseReason(String str) {
        if (this.popupWindowService == null) {
            this.popupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        }
        PopupWindowService popupWindowService = this.popupWindowService;
        if (popupWindowService != null) {
            AppManager appManager = AppManager.getAppManager();
            Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
            popupWindowService.centerPopupOneConfirm(appManager.getTopActivity(), str, "确定", CommunityEditAdapter$showConfuseReason$1.INSTANCE, false, false);
        }
    }

    private final SpannableString getReasonText(String str) {
        if (TextUtils.isEmpty(str)) {
            return new SpannableString("");
        }
        SpannableString spannableString = new SpannableString("查看原因");
        spannableString.setSpan(new UnderlineSpan(), 0, 4, 17);
        return spannableString;
    }

    private final SpannableString getStatusText(Context context, int i) {
        if (i == 0) {
            SpannableString spannableString = new SpannableString("已删除");
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, C4334R.C4337color.text_66)), 0, 3, 17);
            return spannableString;
        } else if (i == 1) {
            SpannableString spannableString2 = new SpannableString("审核中");
            spannableString2.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, C4334R.C4337color.color_system1)), 0, 3, 17);
            return spannableString2;
        } else if (i == 2) {
            SpannableString spannableString3 = new SpannableString("审核不通过");
            spannableString3.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, C4334R.C4337color.text_66)), 0, 5, 17);
            return spannableString3;
        } else if (i != 4) {
            return new SpannableString("");
        } else {
            SpannableString spannableString4 = new SpannableString("已下架");
            spannableString4.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, C4334R.C4337color.text_66)), 0, 3, 17);
            return spannableString4;
        }
    }
}

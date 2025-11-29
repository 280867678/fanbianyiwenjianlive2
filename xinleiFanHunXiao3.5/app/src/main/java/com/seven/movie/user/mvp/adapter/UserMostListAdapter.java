package com.seven.movie.user.mvp.adapter;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.delayclick.HOnClickListener;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.widget.avatar.AvatarView;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.user.bean.CreatorRankInfop;
import com.seven.movie.user.C5753R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0014J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u000e\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/user/mvp/adapter/UserMostListAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/CreatorRankInfop;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "rankType", "", "convert", "", "holder", "item", "onBindViewHolder", "position", "", "setRankType", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class UserMostListAdapter extends HLWBaseAdapter<CreatorRankInfop, HLWBaseViewHolder> {
    private String rankType = ApiConstant.CREATOR_RANK_TYPE.MAKE_MONEY;

    public UserMostListAdapter() {
        super(C5753R.C5760layout.item_user_most_list);
    }

    public void onBindViewHolder(@NotNull HLWBaseViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder((UserMostListAdapter) holder, i);
        int headerLayoutCount = i - getHeaderLayoutCount();
        RecyclerView recyclerView = getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            View view = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
                if (headerLayoutCount == 0) {
                    layoutParams2.setMargins(0, (int) DeviceUtils.dpToPixel(this.mContext, 12.0f), 0, 0);
                    return;
                }
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@NotNull HLWBaseViewHolder holder, @Nullable final CreatorRankInfop creatorRankInfop) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AvatarView avatarView = (AvatarView) holder.getView(C5753R.C5758id.iv_avatar);
        if (creatorRankInfop == null || (str = creatorRankInfop.getAvatarPath()) == null) {
            str = "";
        }
        avatarView.setAvatarUrl(str);
        avatarView.setUserType(creatorRankInfop != null ? creatorRankInfop.getUserType() : 0);
        int i = C5753R.C5758id.iv_sign;
        String str2 = null;
        Boolean valueOf = creatorRankInfop != null ? Boolean.valueOf(creatorRankInfop.getCreateFlag()) : null;
        Intrinsics.checkNotNull(valueOf);
        holder.setGone(i, valueOf.booleanValue());
        holder.setText(C5753R.C5758id.tv_rank, String.valueOf((creatorRankInfop != null ? Integer.valueOf(creatorRankInfop.getRank()) : null).intValue()));
        holder.setText(C5753R.C5758id.tv_name, creatorRankInfop != null ? creatorRankInfop.getNickname() : null);
        Boolean valueOf2 = creatorRankInfop != null ? Boolean.valueOf(creatorRankInfop.isConsumer(this.rankType)) : null;
        Intrinsics.checkNotNull(valueOf2);
        if (valueOf2.booleanValue()) {
            holder.setGone(C5753R.C5758id.tv_works_num, false);
        } else {
            holder.setGone(C5753R.C5758id.tv_works_num, true);
            int i2 = C5753R.C5758id.tv_works_num;
            StringBuilder sb = new StringBuilder();
            sb.append((creatorRankInfop != null ? Integer.valueOf(creatorRankInfop.getWorkNum()) : null).intValue());
            sb.append("作品");
            holder.setText(i2, sb.toString());
        }
        int i3 = C5753R.C5758id.tv_make_money;
        if (creatorRankInfop != null) {
            str2 = creatorRankInfop.getTypeName(this.rankType);
        }
        holder.setText(i3, str2);
        holder.itemView.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.adapter.UserMostListAdapter$convert$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                Bundle bundle = new Bundle();
                CreatorRankInfop creatorRankInfop2 = CreatorRankInfop.this;
                String str3 = null;
                String avatarPath = creatorRankInfop2 != null ? creatorRankInfop2.getAvatarPath() : null;
                CreatorRankInfop creatorRankInfop3 = CreatorRankInfop.this;
                Integer valueOf3 = creatorRankInfop3 != null ? Integer.valueOf(creatorRankInfop3.getUserId()) : null;
                Intrinsics.checkNotNull(valueOf3);
                int intValue = valueOf3.intValue();
                CreatorRankInfop creatorRankInfop4 = CreatorRankInfop.this;
                if (creatorRankInfop4 != null) {
                    str3 = creatorRankInfop4.getNickname();
                }
                bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(avatarPath, intValue, str3));
                bundle.putInt("type", 1);
                StartActivityUtils.upInfo(bundle);
            }
        });
    }

    public final void setRankType(@NotNull String rankType) {
        Intrinsics.checkNotNullParameter(rankType, "rankType");
        this.rankType = rankType;
    }
}

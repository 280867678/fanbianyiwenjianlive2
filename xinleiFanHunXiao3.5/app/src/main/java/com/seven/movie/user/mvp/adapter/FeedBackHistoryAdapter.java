package com.seven.movie.user.mvp.adapter;

import android.view.View;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.user.bean.FeedBackHistoryPageInfo;
import com.seven.movie.user.C5753R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/user/mvp/adapter/FeedBackHistoryAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/FeedBackHistoryPageInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "getStatus", "", "status", "", "getStatusColor", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackHistoryAdapter extends HLWBaseAdapter<FeedBackHistoryPageInfo, HLWBaseViewHolder> {
    private final String getStatus(int i) {
        return i != 0 ? (i == 1 || i == 2) ? "处理中" : i != 4 ? "" : "已完成" : "等待客服人员";
    }

    public FeedBackHistoryAdapter() {
        super(C5753R.C5760layout.item_feekback_history);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable final FeedBackHistoryPageInfo feedBackHistoryPageInfo) {
        View view;
        String str;
        String qaCfName;
        boolean z = false;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_status, getStatus(feedBackHistoryPageInfo != null ? feedBackHistoryPageInfo.getWorkStatus() : 0));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(C5753R.C5758id.tv_status, ContextCompat.getColor(this.mContext, getStatusColor(feedBackHistoryPageInfo != null ? feedBackHistoryPageInfo.getWorkStatus() : 0)));
        }
        int isNewMes = feedBackHistoryPageInfo != null ? feedBackHistoryPageInfo.isNewMes() : 0;
        if (hLWBaseViewHolder != null) {
            int i = C5753R.C5758id.tv_red_point;
            if (isNewMes > 0) {
                z = true;
            }
            hLWBaseViewHolder.setGone(i, z);
        }
        if (isNewMes > 0) {
            String valueOf = isNewMes > 99 ? "99+" : String.valueOf(isNewMes);
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setText(C5753R.C5758id.tv_red_point, valueOf);
            }
        }
        String str2 = null;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C5753R.C5758id.tv_time, feedBackHistoryPageInfo != null ? feedBackHistoryPageInfo.getGmtCreate() : null);
        }
        if (hLWBaseViewHolder != null) {
            int i2 = C5753R.C5758id.tv_question;
            StringBuilder sb = new StringBuilder();
            String str3 = "";
            if (feedBackHistoryPageInfo == null || (str = feedBackHistoryPageInfo.getQaName()) == null) {
                str = str3;
            }
            sb.append(str);
            sb.append("_");
            if (!(feedBackHistoryPageInfo == null || (qaCfName = feedBackHistoryPageInfo.getQaCfName()) == null)) {
                str3 = qaCfName;
            }
            sb.append(str3);
            hLWBaseViewHolder.setText(i2, sb.toString());
        }
        if (hLWBaseViewHolder != null) {
            int i3 = C5753R.C5758id.tv_des;
            if (feedBackHistoryPageInfo != null) {
                str2 = feedBackHistoryPageInfo.getQuestionDescData();
            }
            hLWBaseViewHolder.setText(i3, str2);
        }
        if (hLWBaseViewHolder != null && (view = hLWBaseViewHolder.itemView) != null) {
            view.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.user.mvp.adapter.FeedBackHistoryAdapter$convert$1
                @Override // com.common.use.delayclick.HOnClickListener
                public void onMultiClick(@NotNull View view2) {
                    Intrinsics.checkNotNullParameter(view2, "view");
                    FeedBackHistoryPageInfo feedBackHistoryPageInfo2 = FeedBackHistoryPageInfo.this;
                    StartActivityUtils.startChatOrder(feedBackHistoryPageInfo2 != null ? feedBackHistoryPageInfo2.getWorkCode() : null);
                }
            });
        }
    }

    public final int getStatusColor(int i) {
        if (i == 0) {
            return C5753R.C5756color.red;
        }
        if (i == 1 || i == 2) {
            return C5753R.C5756color.color_333;
        }
        if (i != 4) {
            return C5753R.C5756color.color_333;
        }
        return C5753R.C5756color.color_pass;
    }
}

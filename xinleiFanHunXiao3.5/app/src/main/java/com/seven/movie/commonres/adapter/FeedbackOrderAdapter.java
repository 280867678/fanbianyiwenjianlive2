package com.seven.movie.commonres.adapter;

import android.content.Context;
import android.widget.TextView;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonservice.user.bean.FeedBackHistoryPageInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/commonres/adapter/FeedbackOrderAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/user/bean/FeedBackHistoryPageInfo;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class FeedbackOrderAdapter extends HLWBaseAdapter<FeedBackHistoryPageInfo, HLWBaseViewHolder> {
    public FeedbackOrderAdapter() {
        super(C4053R.C4060layout.item_feedback_order);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable FeedBackHistoryPageInfo feedBackHistoryPageInfo) {
        TextView textView;
        String str = null;
        TextView textView2 = hLWBaseViewHolder != null ? (TextView) hLWBaseViewHolder.getView(C4053R.C4058id.tv_title) : null;
        if (hLWBaseViewHolder != null) {
            textView = (TextView) hLWBaseViewHolder.getView(C4053R.C4058id.tv_des);
        } else {
            textView = null;
        }
        if (textView2 != null) {
            textView2.setText("");
        }
        if (textView2 != null) {
            textView2.append("问题：");
        }
        if (textView2 != null) {
            textView2.append(TextStyleUtils.specifyColorAndSizeStyle(this.mContext, feedBackHistoryPageInfo != null ? feedBackHistoryPageInfo.getQaName() : null, C4053R.C4056color.color_333, 15));
        }
        if (textView != null) {
            textView.setText("");
        }
        if (textView != null) {
            textView.append("描述：");
        }
        if (textView != null) {
            Context context = this.mContext;
            if (feedBackHistoryPageInfo != null) {
                str = feedBackHistoryPageInfo.getQuestionDesc();
            }
            textView.append(TextStyleUtils.specifyColorAndSizeStyle(context, str, C4053R.C4056color.color_333, 15));
        }
        int i = 0;
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setVisible(C4053R.C4058id.tv_red_point, (feedBackHistoryPageInfo != null ? feedBackHistoryPageInfo.isNewMes() : 0) > 0);
        }
        if (hLWBaseViewHolder != null) {
            int i2 = C4053R.C4058id.tv_red_point;
            if (feedBackHistoryPageInfo != null) {
                i = feedBackHistoryPageInfo.isNewMes();
            }
            hLWBaseViewHolder.setText(i2, String.valueOf(i));
        }
    }
}

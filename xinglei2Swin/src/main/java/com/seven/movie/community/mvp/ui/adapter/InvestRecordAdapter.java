package com.seven.movie.community.mvp.ui.adapter;

import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.ActivityRecordResponse;
import com.seven.movie.community.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/InvestRecordAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/community/bean/rep/ActivityRecordResponse;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class InvestRecordAdapter extends HLWBaseAdapter<ActivityRecordResponse, HLWBaseViewHolder> {
    public InvestRecordAdapter() {
        super(R.layout.item_investrecord);
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable ActivityRecordResponse activityRecordResponse) {
        int i;
        CharSequence charSequence = "";
        if (hLWBaseViewHolder != null) {
            CharSequence nickName;
            i = R.id.tv_name;
            if (activityRecordResponse != null) {
                nickName = activityRecordResponse.getNickName();
                if (nickName != null) {
                    hLWBaseViewHolder.setText(i, nickName);
                }
            }
            nickName = charSequence;
            hLWBaseViewHolder.setText(i, nickName);
        }
        if (hLWBaseViewHolder != null) {
            i = R.id.tv_invitation;
            if (activityRecordResponse != null) {
                String invitationCode = activityRecordResponse.getInvitationCode();
                if (invitationCode != null) {
                    charSequence = invitationCode;
                }
            }
            hLWBaseViewHolder.setText(i, charSequence);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(R.id.tv_money, String.valueOf((activityRecordResponse != null ? activityRecordResponse.getBettingAmount() : 0) / 100));
        }
        if (hLWBaseViewHolder != null) {
            View view = hLWBaseViewHolder.itemView;
        }
        Object obj = null;
        LinearLayout linearLayout = hLWBaseViewHolder != null ? (LinearLayout) hLWBaseViewHolder.getView(R.id.ll_layout) : null;
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        Object invitationCode2 = sessionUser != null ? sessionUser.getInvitationCode() : null;
        if (activityRecordResponse != null) {
            obj = activityRecordResponse.getInvitationCode();
        }
        if (Intrinsics.areEqual(invitationCode2, obj) != null) {
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.theme2));
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTypeface(R.id.tv_name, Typeface.DEFAULT_BOLD);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTypeface(R.id.tv_invitation, Typeface.DEFAULT_BOLD);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTypeface(R.id.tv_money, Typeface.DEFAULT_BOLD);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTextColor(R.id.tv_name, ContextCompat.getColor(this.mContext, R.color.color_btn_text));
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTextColor(R.id.tv_invitation, ContextCompat.getColor(this.mContext, R.color.color_btn_text));
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTextColor(R.id.tv_money, ContextCompat.getColor(this.mContext, R.color.color_btn_text));
                return;
            }
            return;
        }
        if (linearLayout != null) {
            linearLayout.setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.public_white));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTypeface(R.id.tv_name, Typeface.DEFAULT);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTypeface(R.id.tv_invitation, Typeface.DEFAULT);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTypeface(R.id.tv_money, Typeface.DEFAULT);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(R.id.tv_name, ContextCompat.getColor(this.mContext, R.color.text_33));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(R.id.tv_invitation, ContextCompat.getColor(this.mContext, R.color.text_33));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(R.id.tv_money, ContextCompat.getColor(this.mContext, R.color.text_33));
        }
    }
}

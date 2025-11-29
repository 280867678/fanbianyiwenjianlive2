package com.seven.movie.community.mvp.p073ui.adapter;

import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.community.bean.rep.ActivityRecordResponse;
import com.seven.movie.community.C4334R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/adapter/InvestRecordAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commonservice/community/bean/rep/ActivityRecordResponse;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "convert", "", "holder", "data", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.adapter.InvestRecordAdapter */
/* loaded from: classes11.dex */
public final class InvestRecordAdapter extends HLWBaseAdapter<ActivityRecordResponse, HLWBaseViewHolder> {
    public InvestRecordAdapter() {
        super(C4334R.C4341layout.item_investrecord);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable ActivityRecordResponse activityRecordResponse) {
        String invitationCode;
        String str;
        String str2 = "";
        if (hLWBaseViewHolder != null) {
            int i = C4334R.C4339id.tv_name;
            if (activityRecordResponse == null || (str = activityRecordResponse.getNickName()) == null) {
                str = str2;
            }
            hLWBaseViewHolder.setText(i, str);
        }
        if (hLWBaseViewHolder != null) {
            int i2 = C4334R.C4339id.tv_invitation;
            if (!(activityRecordResponse == null || (invitationCode = activityRecordResponse.getInvitationCode()) == null)) {
                str2 = invitationCode;
            }
            hLWBaseViewHolder.setText(i2, str2);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setText(C4334R.C4339id.tv_money, String.valueOf((activityRecordResponse != null ? activityRecordResponse.getBettingAmount() : 0) / 100));
        }
        if (hLWBaseViewHolder != null) {
            View view = hLWBaseViewHolder.itemView;
        }
        String str3 = null;
        LinearLayout linearLayout = hLWBaseViewHolder != null ? (LinearLayout) hLWBaseViewHolder.getView(C4334R.C4339id.ll_layout) : null;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        String invitationCode2 = sessionUser != null ? sessionUser.getInvitationCode() : null;
        if (activityRecordResponse != null) {
            str3 = activityRecordResponse.getInvitationCode();
        }
        if (Intrinsics.areEqual(invitationCode2, str3)) {
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(ContextCompat.getColor(this.mContext, C4334R.C4337color.theme2));
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTypeface(C4334R.C4339id.tv_name, Typeface.DEFAULT_BOLD);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTypeface(C4334R.C4339id.tv_invitation, Typeface.DEFAULT_BOLD);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTypeface(C4334R.C4339id.tv_money, Typeface.DEFAULT_BOLD);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTextColor(C4334R.C4339id.tv_name, ContextCompat.getColor(this.mContext, C4334R.C4337color.color_btn_text));
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTextColor(C4334R.C4339id.tv_invitation, ContextCompat.getColor(this.mContext, C4334R.C4337color.color_btn_text));
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setTextColor(C4334R.C4339id.tv_money, ContextCompat.getColor(this.mContext, C4334R.C4337color.color_btn_text));
                return;
            }
            return;
        }
        if (linearLayout != null) {
            linearLayout.setBackgroundColor(ContextCompat.getColor(this.mContext, C4334R.C4337color.public_white));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTypeface(C4334R.C4339id.tv_name, Typeface.DEFAULT);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTypeface(C4334R.C4339id.tv_invitation, Typeface.DEFAULT);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTypeface(C4334R.C4339id.tv_money, Typeface.DEFAULT);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(C4334R.C4339id.tv_name, ContextCompat.getColor(this.mContext, C4334R.C4337color.text_33));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(C4334R.C4339id.tv_invitation, ContextCompat.getColor(this.mContext, C4334R.C4337color.text_33));
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.setTextColor(C4334R.C4339id.tv_money, ContextCompat.getColor(this.mContext, C4334R.C4337color.text_33));
        }
    }
}

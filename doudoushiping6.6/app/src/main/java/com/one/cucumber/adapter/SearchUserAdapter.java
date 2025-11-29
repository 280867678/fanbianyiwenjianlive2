package com.one.cucumber.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.UploadUserBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;

/* loaded from: classes4.dex */
public class SearchUserAdapter extends BaseQuickAdapter<UploadUserBean, BaseViewHolder> {
    public SearchUserAdapter() {
        super(C8607R.C8611layout.layout_community_user_info);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void convert(final BaseViewHolder baseViewHolder, final UploadUserBean uploadUserBean) {
        final Context context = baseViewHolder.itemView.getContext();
        C8930b.m41342a((ImageView) baseViewHolder.getView(C8607R.C8610id.img_upload_avatar), uploadUserBean.getIcon());
        baseViewHolder.setText(C8607R.C8610id.tv_upload_name, uploadUserBean.getAliasName());
        ((UserBadgeView) baseViewHolder.getView(C8607R.C8610id.view_badge)).m35138a(uploadUserBean);
        int i = C8607R.C8610id.tv_video_upload_time;
        baseViewHolder.setText(i, C10724x.m35986e(uploadUserBean.getFansNum()) + "个粉丝");
        int i2 = C8607R.C8610id.tv_video_play_times;
        baseViewHolder.setText(i2, C10724x.m35986e(uploadUserBean.getFavoCnt()) + "个喜欢");
        baseViewHolder.setVisible(C8607R.C8610id.focus_button, true);
        m41789a(baseViewHolder.getView(C8607R.C8610id.focus_button), uploadUserBean.isHasAtten());
        baseViewHolder.getView(C8607R.C8610id.focus_button).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.-$$Lambda$SearchUserAdapter$rY-ijkB73S6j1zccBaU7Mua-U7k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchUserAdapter.this.m41786a(uploadUserBean, context, baseViewHolder, view);
            }
        });
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.-$$Lambda$SearchUserAdapter$UmZ5z6f5UDAMxvkvBba0272EppE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchUserAdapter.m41785a(UploadUserBean.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41786a(final UploadUserBean uploadUserBean, Context context, final BaseViewHolder baseViewHolder, View view) {
        if (uploadUserBean.isHasAtten()) {
            C11042g.m34867a((Activity) context, new AbstractC10556h() { // from class: com.one.cucumber.adapter.-$$Lambda$SearchUserAdapter$TMnj2oHQ-Hibd1ZIs2q6Puy4ztA
                @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                public final void refreshAction(Object obj) {
                    SearchUserAdapter.this.m41787a(baseViewHolder, uploadUserBean, obj);
                }
            }, null, null, context.getResources().getString(C8607R.string.cancel_attention), "", context.getResources().getString(C8607R.string.pay_txt_confirm), context.getResources().getString(C8607R.string.cancel), false);
            return;
        }
        ((UploadUserBean) this.mData.get(baseViewHolder.getAdapterPosition())).setHasAtten(true);
        notifyItemChanged(baseViewHolder.getAdapterPosition());
        m41784a(uploadUserBean.getMyInviteCode(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41787a(BaseViewHolder baseViewHolder, UploadUserBean uploadUserBean, Object obj) {
        ((UploadUserBean) this.mData.get(baseViewHolder.getAdapterPosition())).setHasAtten(false);
        notifyItemChanged(baseViewHolder.getAdapterPosition());
        m41784a(uploadUserBean.getMyInviteCode(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m41785a(UploadUserBean uploadUserBean, View view) {
        UserSpaceActivity.m38662a(view.getContext(), uploadUserBean.getMyInviteCode());
    }

    /* renamed from: a */
    private void m41789a(View view, boolean z) {
        if (view instanceof AttentionStateButton) {
            ((AttentionStateButton) view).setAttentionState(z ? AttentionStateButton.AttentionState.FOLLOWED : AttentionStateButton.AttentionState.FOLLOW);
        }
    }

    /* renamed from: a */
    private void m41784a(String str, int i) {
        C8940b.m41307a(C8915i.f29206bV).m41250a("attentionInviteCode", str).m41250a("type", Integer.valueOf(i)).m41244d();
    }
}

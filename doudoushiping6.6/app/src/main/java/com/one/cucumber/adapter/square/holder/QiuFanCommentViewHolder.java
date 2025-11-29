package com.one.cucumber.adapter.square.holder;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.one.cucumber.C8607R;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.ShinfanCommentBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.VideoPlayActivity;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10708m;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import com.one.cucumber.widget.UserBadgeView;

/* loaded from: classes4.dex */
public class QiuFanCommentViewHolder extends RecyclerViewHolder {

    /* renamed from: a */
    private RecyclerView.Adapter<?> f28674a;

    /* renamed from: b */
    private ImageView f28675b = (ImageView) m40604d(C8607R.C8610id.iv_avatar);

    /* renamed from: c */
    private TextView f28676c = (TextView) m40604d(C8607R.C8610id.tv_nickname);

    /* renamed from: d */
    private UserBadgeView f28677d = (UserBadgeView) m40604d(C8607R.C8610id.badge_view);

    /* renamed from: e */
    private TextView f28678e = (TextView) m40604d(C8607R.C8610id.tv_time);

    /* renamed from: f */
    private TextView f28679f = (TextView) m40604d(C8607R.C8610id.tv_like_count);

    /* renamed from: g */
    private ImageView f28680g = (ImageView) m40604d(C8607R.C8610id.iv_like);

    /* renamed from: h */
    private TextView f28681h = (TextView) m40604d(C8607R.C8610id.tv_comment);

    public QiuFanCommentViewHolder(@AbstractC0208af RecyclerView.Adapter<?> adapter, @AbstractC0208af ViewGroup viewGroup) {
        super(viewGroup, C8607R.C8611layout.item_comment);
        this.f28674a = adapter;
    }

    /* renamed from: a */
    public void m41586a(final int i, final ShinfanCommentBean shinfanCommentBean) {
        C8930b.m41342a(this.f28675b, shinfanCommentBean.getIcon());
        this.f28676c.setText(shinfanCommentBean.getAliasName());
        TextView textView = this.f28678e;
        textView.setText(textView.getResources().getString(C8607R.string.f_publish_time, shinfanCommentBean.getGmtCreate()));
        this.f28677d.m35141a(shinfanCommentBean);
        if (shinfanCommentBean.getUserIsUp() == 1) {
            this.f28680g.setImageResource(C8607R.C8609drawable.video_comment_real_icon_select);
            this.f28680g.setOnClickListener(null);
        } else {
            this.f28680g.setImageResource(C8607R.C8609drawable.video_comment_real_icon_normal);
            this.f28680g.setOnClickListener(new AbstractView$OnClickListenerC10675b(C6676a.f21793f) { // from class: com.one.cucumber.adapter.square.holder.QiuFanCommentViewHolder.1
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    QiuFanCommentViewHolder.this.m41583b(i, shinfanCommentBean);
                }
            });
        }
        if (shinfanCommentBean.getState() == 1) {
            this.f28679f.setText("");
            this.f28679f.setHint(m40606a(C8607R.string.f_true_av, C10724x.m35986e(shinfanCommentBean.getUpCnt())));
        } else {
            this.f28679f.setHint("");
            this.f28679f.setText(C10724x.m35986e(shinfanCommentBean.getUpCnt()));
        }
        if (shinfanCommentBean.getIsExist() == 1) {
            this.f28681h.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.adapter.square.holder.QiuFanCommentViewHolder.2
                @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
                public void onSafeClick(View view) {
                    VideoPlayActivity.m37182a(QiuFanCommentViewHolder.this.m40605b(), shinfanCommentBean.getMovId());
                }
            });
            if (!TextUtils.isEmpty(shinfanCommentBean.getSnori())) {
                this.f28681h.setText(C10708m.m36164a(m40605b(), C8607R.string.f_qiu_fan_comment1, shinfanCommentBean.getSnori(), shinfanCommentBean.getMsg()));
            } else {
                this.f28681h.setText(shinfanCommentBean.getMsg());
            }
        } else {
            this.f28681h.setOnClickListener(null);
            if (TextUtils.isEmpty(shinfanCommentBean.getSnori())) {
                this.f28681h.setText(shinfanCommentBean.getMsg());
            } else {
                this.f28681h.setText(m40606a(C8607R.string.f_qiu_fan_comment2, shinfanCommentBean.getSnori(), shinfanCommentBean.getMsg()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m41583b(final int i, final ShinfanCommentBean shinfanCommentBean) {
        C8967c.m41225a(C8987b.C9017f.C9018a.f29721g);
        if (C10537c.m36867b(m40605b())) {
            shinfanCommentBean.setUserIsUp(1);
            shinfanCommentBean.setUpCnt(shinfanCommentBean.getUpCnt() + 1);
            this.f28674a.notifyItemChanged(i);
            C8940b.m41306a(C8915i.f29251cN, Integer.class).m41250a("snId", Integer.valueOf(shinfanCommentBean.getId())).m41253a(new RequestCallback<Integer>() { // from class: com.one.cucumber.adapter.square.holder.QiuFanCommentViewHolder.3
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<Integer> baseModel2, boolean z) {
                    C10650ay.m36468a(QiuFanCommentViewHolder.this.m40605b(), QiuFanCommentViewHolder.this.m40603e(C8607R.string.like_true_av_success), 1);
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<Integer> baseModel2, Throwable th) {
                    C10650ay.m36468a(QiuFanCommentViewHolder.this.m40605b(), TextUtils.isEmpty(baseModel2.msg) ? QiuFanCommentViewHolder.this.m40603e(C8607R.string.like_true_av_failed) : baseModel2.msg, 1);
                    shinfanCommentBean.setUserIsUp(0);
                    ShinfanCommentBean shinfanCommentBean2 = shinfanCommentBean;
                    shinfanCommentBean2.setUpCnt(shinfanCommentBean2.getUpCnt() - 1);
                    QiuFanCommentViewHolder.this.f28674a.notifyItemChanged(i);
                }
            });
        }
    }
}

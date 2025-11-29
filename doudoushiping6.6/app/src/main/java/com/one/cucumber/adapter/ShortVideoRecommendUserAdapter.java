package com.one.cucumber.adapter;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.AttentionRecommendBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.component.AttentionStateButton;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class ShortVideoRecommendUserAdapter extends RecyclerView.Adapter<C8725a> implements View.OnClickListener {

    /* renamed from: a */
    private final Context f28277a;

    /* renamed from: b */
    private final List<AttentionRecommendBean> f28278b = new ArrayList();

    /* renamed from: c */
    private AbstractC8726b f28279c;

    /* renamed from: com.one.cucumber.adapter.ShortVideoRecommendUserAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8726b {
        /* renamed from: a */
        void m41767a(AttentionRecommendBean attentionRecommendBean, int i);
    }

    public ShortVideoRecommendUserAdapter(Context context) {
        this.f28277a = context;
    }

    /* renamed from: a */
    public void m41768a(List<AttentionRecommendBean> list) {
        this.f28278b.clear();
        this.f28278b.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m41776a() {
        List<AttentionRecommendBean> list = this.f28278b;
        if (list != null && list.size() > 0) {
            for (AttentionRecommendBean attentionRecommendBean : this.f28278b) {
                attentionRecommendBean.setType(0);
            }
            notifyDataSetChanged();
        }
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8725a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_short_video_recommend_user, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8725a(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41775a(int i, AttentionStateButton attentionStateButton) {
        if (i == 0 || i == 1) {
            attentionStateButton.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
        } else if (i == 2 || i == 3) {
            attentionStateButton.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
        }
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af final C8725a aVar, int i) {
        final AttentionRecommendBean attentionRecommendBean = this.f28278b.get(i);
        aVar.itemView.setTag(Integer.valueOf(i));
        C8930b.m41340a(aVar.f28291a, attentionRecommendBean.getIcon(), C8930b.m41338b(ImageView.ScaleType.CENTER_CROP, C8607R.C8609drawable.mine_default_head));
        aVar.f28292b.setText(attentionRecommendBean.getName());
        TextView textView = aVar.f28293c;
        textView.setText(attentionRecommendBean.getWorksCnt() + "个作品");
        m41775a(attentionRecommendBean.getType(), aVar.f28294d);
        aVar.f28294d.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.ShortVideoRecommendUserAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C10537c.m36867b(ShortVideoRecommendUserAdapter.this.f28277a)) {
                    int type = attentionRecommendBean.getType();
                    if (type == 0 || type == 1) {
                        C8932e.m41311a("关注", "关注列表", C9025c.C9052b.C9053a.f29861c, attentionRecommendBean.getMyInviteCode() + attentionRecommendBean.getName(), "关注列表");
                        attentionRecommendBean.setType(2);
                        ShortVideoRecommendUserAdapter.this.m41775a(2, aVar.f28294d);
                        ShortVideoRecommendUserAdapter.this.m41769a(aVar.f28294d, attentionRecommendBean, true);
                    } else if (type == 2 || type == 3) {
                        C8932e.m41311a("关注", "关注列表", C9025c.C9052b.C9053a.f29862d, attentionRecommendBean.getMyInviteCode() + attentionRecommendBean.getName(), "关注列表");
                        C11042g.m34867a((Activity) ShortVideoRecommendUserAdapter.this.f28277a, new AbstractC10556h() { // from class: com.one.cucumber.adapter.ShortVideoRecommendUserAdapter.1.1
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                                C8932e.m41311a("关注", "关注列表", C9025c.C9052b.C9053a.f29863e, attentionRecommendBean.getMyInviteCode() + attentionRecommendBean.getName(), "关注列表");
                                attentionRecommendBean.setType(0);
                                ShortVideoRecommendUserAdapter.this.m41775a(0, aVar.f28294d);
                                ShortVideoRecommendUserAdapter.this.m41769a(aVar.f28294d, attentionRecommendBean, false);
                            }
                        }, new AbstractC10556h() { // from class: com.one.cucumber.adapter.ShortVideoRecommendUserAdapter.1.2
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                            }
                        }, null, ShortVideoRecommendUserAdapter.this.f28277a.getResources().getString(C8607R.string.cancel_attention), "", ShortVideoRecommendUserAdapter.this.f28277a.getResources().getString(C8607R.string.pay_txt_confirm), ShortVideoRecommendUserAdapter.this.f28277a.getResources().getString(C8607R.string.cancel), false);
                    }
                }
            }
        });
        if (C10633an.m36595a().m36558l() == null || !C10633an.m36595a().m36558l().getMyInviteCode().equals(attentionRecommendBean.getMyInviteCode())) {
            aVar.f28294d.setVisibility(0);
        } else {
            aVar.f28294d.setVisibility(4);
        }
        aVar.f28291a.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.ShortVideoRecommendUserAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UserSpaceActivity.m38661a(ShortVideoRecommendUserAdapter.this.f28277a, attentionRecommendBean.getMyInviteCode(), "关注列表");
            }
        });
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return Math.min(this.f28278b.size(), 3);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8726b bVar = this.f28279c;
        if (bVar != null) {
            bVar.m41767a(this.f28278b.get(((Integer) view.getTag()).intValue()), ((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.ShortVideoRecommendUserAdapter$a */
    /* loaded from: classes4.dex */
    public static class C8725a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        CircleImageView f28291a;

        /* renamed from: b */
        TextView f28292b;

        /* renamed from: c */
        TextView f28293c;

        /* renamed from: d */
        AttentionStateButton f28294d;

        public C8725a(View view) {
            super(view);
            this.f28291a = (CircleImageView) view.findViewById(C8607R.C8610id.iv_avatar);
            this.f28292b = (TextView) view.findViewById(C8607R.C8610id.tv_name);
            this.f28293c = (TextView) view.findViewById(C8607R.C8610id.tv_count);
            this.f28294d = (AttentionStateButton) view.findViewById(C8607R.C8610id.attention_state_button);
        }
    }

    /* renamed from: a */
    public void m41772a(AbstractC8726b bVar) {
        this.f28279c = bVar;
    }

    /* renamed from: a */
    public void m41769a(final AttentionStateButton attentionStateButton, final AttentionRecommendBean attentionRecommendBean, final boolean z) {
        C8940b.m41302c(C8915i.f29206bV, AttentionRecommendBean.class).m41250a("attentionInviteCode", attentionRecommendBean.getMyInviteCode()).m41250a("type", Integer.valueOf(z ? 1 : 0)).m41253a(new RequestCallback<AttentionRecommendBean>() { // from class: com.one.cucumber.adapter.ShortVideoRecommendUserAdapter.3
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<AttentionRecommendBean> baseModel2, boolean z2) {
            }

            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onFail(BaseModel2<AttentionRecommendBean> baseModel2, Throwable th) {
                super.onFail(baseModel2, th);
                C10650ay.m36467a("请求异常");
                AttentionStateButton attentionStateButton2 = attentionStateButton;
                if (attentionStateButton2 != null) {
                    attentionStateButton2.setAttentionState(z ? AttentionStateButton.AttentionState.FOLLOW : AttentionStateButton.AttentionState.FOLLOWED);
                }
                AttentionRecommendBean attentionRecommendBean2 = attentionRecommendBean;
                if (attentionRecommendBean2 != null) {
                    attentionRecommendBean2.setType(z ? 0 : 2);
                }
            }
        });
    }
}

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
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.AbstractC10557i;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.UserBadgeView;
import com.one.cucumber.widget.component.AttentionStateButton;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class AttentionListAdapter extends RecyclerView.Adapter<C8629a> implements View.OnClickListener {

    /* renamed from: a */
    private ArrayList<FansBean> f27805a = new ArrayList<>();

    /* renamed from: b */
    private Context f27806b;

    /* renamed from: c */
    private AbstractC10557i f27807c;

    /* renamed from: d */
    private AbstractC8630b f27808d;

    /* renamed from: com.one.cucumber.adapter.AttentionListAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8630b {
        /* renamed from: a */
        void mo39096a(FansBean fansBean, int i);
    }

    public AttentionListAdapter(Context context, AbstractC10557i iVar) {
        this.f27806b = context;
        this.f27807c = iVar;
    }

    /* renamed from: a */
    public void m42015a(ArrayList<FansBean> arrayList) {
        this.f27805a = arrayList;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8629a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.layout_square_user_info, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8629a(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af final C8629a aVar, int i) {
        final FansBean fansBean = this.f27805a.get(i);
        aVar.f27816a.setText(fansBean.getName());
        aVar.itemView.setTag(Integer.valueOf(i));
        aVar.f27817b.m35133a(fansBean);
        aVar.f27820e.setText(fansBean.getAttentionTime());
        C8930b.m41342a(aVar.f27819d, fansBean.getIcon());
        m42021a(fansBean.getType(), aVar.f27818c);
        aVar.f27818c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.AttentionListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C10537c.m36867b(AttentionListAdapter.this.f27806b)) {
                    int type = fansBean.getType();
                    if (type == 0 || type == 1) {
                        C8932e.m41311a("关注", "关注列表", C9025c.C9052b.C9053a.f29861c, fansBean.getMyInviteCode() + fansBean.getName(), "关注列表");
                        fansBean.setType(2);
                        AttentionListAdapter.this.m42021a(2, aVar.f27818c);
                        FansBean fansBean2 = new FansBean();
                        fansBean2.setName(fansBean.getName());
                        fansBean2.setIcon(fansBean.getIcon());
                        fansBean2.setMyInviteCode(fansBean.getMyInviteCode());
                        fansBean2.setType(2);
                        EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean2, -1));
                        EventBus.getDefault().post(new RefreshAttentionEvent(fansBean.getMyInviteCode(), 1));
                    } else if (type == 2 || type == 3) {
                        C8932e.m41311a("关注", "关注列表", C9025c.C9052b.C9053a.f29862d, fansBean.getMyInviteCode() + fansBean.getName(), "关注列表");
                        C11042g.m34867a((Activity) AttentionListAdapter.this.f27806b, new AbstractC10556h() { // from class: com.one.cucumber.adapter.AttentionListAdapter.1.1
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                                C8932e.m41311a("关注", "关注列表", C9025c.C9052b.C9053a.f29863e, fansBean.getMyInviteCode() + fansBean.getName(), "关注列表");
                                fansBean.setType(0);
                                AttentionListAdapter.this.m42021a(0, aVar.f27818c);
                                FansBean fansBean3 = new FansBean();
                                fansBean3.setName(fansBean.getName());
                                fansBean3.setIcon(fansBean.getIcon());
                                fansBean3.setMyInviteCode(fansBean.getMyInviteCode());
                                fansBean3.setType(0);
                                EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean3, -1));
                                EventBus.getDefault().post(new RefreshAttentionEvent(fansBean.getMyInviteCode(), 0));
                            }
                        }, new AbstractC10556h() { // from class: com.one.cucumber.adapter.AttentionListAdapter.1.2
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                            }
                        }, null, AttentionListAdapter.this.f27806b.getResources().getString(C8607R.string.cancel_attention), "", AttentionListAdapter.this.f27806b.getResources().getString(C8607R.string.pay_txt_confirm), AttentionListAdapter.this.f27806b.getResources().getString(C8607R.string.cancel), false);
                    }
                }
            }
        });
        if (C10633an.m36595a().m36558l() != null && C10633an.m36595a().m36558l().getMyInviteCode().equals(fansBean.getMyInviteCode())) {
            aVar.f27818c.setVisibility(4);
        }
        aVar.f27819d.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.AttentionListAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UserSpaceActivity.m38661a(AttentionListAdapter.this.f27806b, fansBean.getMyInviteCode(), "关注列表");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m42021a(int i, AttentionStateButton attentionStateButton) {
        if (i == 0 || i == 1) {
            attentionStateButton.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
        } else if (i == 2 || i == 3) {
            attentionStateButton.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f27805a.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8630b bVar = this.f27808d;
        if (bVar != null) {
            bVar.mo39096a(this.f27805a.get(((Integer) view.getTag()).intValue()), ((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.AttentionListAdapter$a */
    /* loaded from: classes4.dex */
    public class C8629a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f27816a;

        /* renamed from: b */
        UserBadgeView f27817b;

        /* renamed from: c */
        AttentionStateButton f27818c;

        /* renamed from: d */
        ImageView f27819d;

        /* renamed from: e */
        TextView f27820e;

        public C8629a(View view) {
            super(view);
            this.f27816a = (TextView) view.findViewById(C8607R.C8610id.tv_nickname);
            this.f27817b = (UserBadgeView) view.findViewById(C8607R.C8610id.badge_view);
            this.f27818c = (AttentionStateButton) view.findViewById(C8607R.C8610id.btn_attention);
            this.f27819d = (ImageView) view.findViewById(C8607R.C8610id.iv_avatar);
            this.f27820e = (TextView) view.findViewById(C8607R.C8610id.tv_time);
        }
    }

    /* renamed from: a */
    public void m42018a(AbstractC8630b bVar) {
        this.f27808d = bVar;
    }
}

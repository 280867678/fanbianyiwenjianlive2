package com.one.cucumber.adapter;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.C8932e;
import com.one.cucumber.entity.AttentionRecommendBean;
import com.one.cucumber.entity.event.RefreshAttentionEvent;
import com.one.cucumber.entity.event.RefreshUploadVideosEvent;
import com.one.cucumber.entity.notification.FansBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.p292ui.mine.UserSpaceActivity;
import com.one.cucumber.p292ui.video.AbstractC10556h;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.utils.C10624ag;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.widget.C11042g;
import com.one.cucumber.widget.component.AttentionStateButton;
import de.greenrobot.event.EventBus;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class VideoAttentionRecommendAdapter extends RecyclerView.Adapter<C8761a> implements View.OnClickListener {

    /* renamed from: a */
    private ArrayList<AttentionRecommendBean> f28436a = new ArrayList<>();

    /* renamed from: b */
    private Context f28437b;

    /* renamed from: c */
    private AbstractC8762b f28438c;

    /* renamed from: com.one.cucumber.adapter.VideoAttentionRecommendAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8762b {
        /* renamed from: a */
        void mo41680a(AttentionRecommendBean attentionRecommendBean, int i);
    }

    public VideoAttentionRecommendAdapter(Context context) {
        this.f28437b = context;
    }

    /* renamed from: a */
    public void m41681a(ArrayList<AttentionRecommendBean> arrayList) {
        this.f28436a = arrayList;
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8761a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_video_attention_recommend, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8761a(inflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41687a(int i, AttentionStateButton attentionStateButton) {
        if (i == 0 || i == 1) {
            attentionStateButton.setAttentionState(AttentionStateButton.AttentionState.FOLLOW);
        } else if (i == 2 || i == 3) {
            attentionStateButton.setAttentionState(AttentionStateButton.AttentionState.FOLLOWED);
        }
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af final C8761a aVar, int i) {
        final AttentionRecommendBean attentionRecommendBean = this.f28436a.get(i);
        aVar.f28446a.setText(attentionRecommendBean.getName());
        C8930b.m41342a(aVar.f28447b, attentionRecommendBean.getIcon());
        aVar.itemView.setTag(Integer.valueOf(i));
        m41687a(attentionRecommendBean.getType(), aVar.f28448c);
        C10624ag.m36660a("TCT", "mAttentionRecommendBean.getName()=" + attentionRecommendBean.getName() + ",mAttentionRecommendBean.getType()=" + attentionRecommendBean.getType());
        aVar.f28448c.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.VideoAttentionRecommendAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C10537c.m36867b(VideoAttentionRecommendAdapter.this.f28437b)) {
                    int type = attentionRecommendBean.getType();
                    if (type == 0 || type == 1) {
                        C8932e.m41311a("关注", "关注列表", C9025c.C9052b.C9053a.f29861c, attentionRecommendBean.getMyInviteCode() + attentionRecommendBean.getName(), "关注列表");
                        attentionRecommendBean.setType(2);
                        VideoAttentionRecommendAdapter.this.m41687a(2, aVar.f28448c);
                        FansBean fansBean = new FansBean();
                        fansBean.setName(attentionRecommendBean.getName());
                        fansBean.setIcon(attentionRecommendBean.getIcon());
                        fansBean.setMyInviteCode(attentionRecommendBean.getMyInviteCode());
                        fansBean.setType(2);
                        EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean, -1));
                        EventBus.getDefault().post(new RefreshAttentionEvent(attentionRecommendBean.getMyInviteCode(), 1));
                    } else if (type == 2 || type == 3) {
                        C8932e.m41311a("关注", "关注列表", C9025c.C9052b.C9053a.f29862d, attentionRecommendBean.getMyInviteCode() + attentionRecommendBean.getName(), "关注列表");
                        C11042g.m34867a((Activity) VideoAttentionRecommendAdapter.this.f28437b, new AbstractC10556h() { // from class: com.one.cucumber.adapter.VideoAttentionRecommendAdapter.1.1
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                                C8932e.m41311a("关注", "关注列表", C9025c.C9052b.C9053a.f29863e, attentionRecommendBean.getMyInviteCode() + attentionRecommendBean.getName(), "关注列表");
                                attentionRecommendBean.setType(0);
                                VideoAttentionRecommendAdapter.this.m41687a(0, aVar.f28448c);
                                FansBean fansBean2 = new FansBean();
                                fansBean2.setName(attentionRecommendBean.getName());
                                fansBean2.setIcon(attentionRecommendBean.getIcon());
                                fansBean2.setMyInviteCode(attentionRecommendBean.getMyInviteCode());
                                fansBean2.setType(0);
                                EventBus.getDefault().post(new RefreshUploadVideosEvent(fansBean2, -1));
                                EventBus.getDefault().post(new RefreshAttentionEvent(attentionRecommendBean.getMyInviteCode(), 0));
                            }
                        }, new AbstractC10556h() { // from class: com.one.cucumber.adapter.VideoAttentionRecommendAdapter.1.2
                            @Override // com.one.cucumber.p292ui.video.AbstractC10556h
                            public void refreshAction(Object obj) {
                            }
                        }, null, VideoAttentionRecommendAdapter.this.f28437b.getResources().getString(C8607R.string.cancel_attention), "", VideoAttentionRecommendAdapter.this.f28437b.getResources().getString(C8607R.string.pay_txt_confirm), VideoAttentionRecommendAdapter.this.f28437b.getResources().getString(C8607R.string.cancel), false);
                    }
                }
            }
        });
        if (C10633an.m36595a().m36558l() == null || !C10633an.m36595a().m36558l().getMyInviteCode().equals(attentionRecommendBean.getMyInviteCode())) {
            aVar.f28448c.setVisibility(0);
        } else {
            aVar.f28448c.setVisibility(4);
        }
        aVar.f28447b.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.adapter.VideoAttentionRecommendAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                UserSpaceActivity.m38661a(VideoAttentionRecommendAdapter.this.f28437b, attentionRecommendBean.getMyInviteCode(), "关注列表");
            }
        });
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28436a.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8762b bVar = this.f28438c;
        if (bVar != null) {
            bVar.mo41680a(this.f28436a.get(((Integer) view.getTag()).intValue()), ((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.VideoAttentionRecommendAdapter$a */
    /* loaded from: classes4.dex */
    public class C8761a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28446a;

        /* renamed from: b */
        CircleImageView f28447b;

        /* renamed from: c */
        AttentionStateButton f28448c;

        public C8761a(View view) {
            super(view);
            this.f28446a = (TextView) view.findViewById(C8607R.C8610id.tv_name);
            this.f28447b = (CircleImageView) view.findViewById(C8607R.C8610id.img_avatar);
            this.f28448c = (AttentionStateButton) view.findViewById(C8607R.C8610id.tv_focus_button);
        }
    }

    /* renamed from: a */
    public void m41684a(AbstractC8762b bVar) {
        this.f28438c = bVar;
    }
}

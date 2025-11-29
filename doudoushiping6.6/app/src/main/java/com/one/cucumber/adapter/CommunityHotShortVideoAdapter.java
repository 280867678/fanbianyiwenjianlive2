package com.one.cucumber.adapter;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.AddressBean;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.video.ShortVideoSecondLevelActivity;
import com.one.cucumber.widget.round.RoundConstraintLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class CommunityHotShortVideoAdapter extends RecyclerView.Adapter<C8682b> {

    /* renamed from: a */
    private final List<ShortVideoBean> f28101a = new ArrayList();

    /* renamed from: b */
    private int f28102b;

    public CommunityHotShortVideoAdapter(int i) {
        this.f28102b = 0;
        this.f28102b = i;
    }

    /* renamed from: a */
    public void m41906a(List<ShortVideoBean> list) {
        this.f28101a.clear();
        if (list != null) {
            this.f28101a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8682b onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        return new C8682b(viewGroup, this.f28102b);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8682b bVar, int i) {
        bVar.m41905a(i, this.f28101a.get(i));
        bVar.itemView.setOnClickListener(new View$OnClickListenerC8681a(i));
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return Math.min(5, this.f28101a.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.adapter.CommunityHotShortVideoAdapter$a */
    /* loaded from: classes4.dex */
    public class View$OnClickListenerC8681a implements View.OnClickListener {

        /* renamed from: b */
        private int f28104b;

        /* renamed from: c */
        private long f28105c = 0;

        public View$OnClickListenerC8681a(int i) {
            this.f28104b = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - this.f28105c >= 1000) {
                this.f28105c = System.currentTimeMillis();
                ShortVideoBean shortVideoBean = (ShortVideoBean) CommunityHotShortVideoAdapter.this.f28101a.get(this.f28104b);
                ArrayList arrayList = new ArrayList();
                MyVideoBean myVideoBean = new MyVideoBean();
                myVideoBean.setUploadIcon(shortVideoBean.getIcon());
                myVideoBean.setUploadInviteCode("");
                myVideoBean.setUploadName(shortVideoBean.getUploaderName());
                myVideoBean.setState(0);
                AddressBean addressBean = new AddressBean();
                addressBean.set_$480P(shortVideoBean.getVideo());
                myVideoBean.setAddress(addressBean);
                myVideoBean.setMovName(shortVideoBean.getMovName());
                myVideoBean.setCover(shortVideoBean.getCover());
                myVideoBean.setFavorCnt(shortVideoBean.getFavorCnt());
                myVideoBean.setCommentCnt(shortVideoBean.getCommentCnt());
                myVideoBean.setHasFavor(false);
                myVideoBean.setMovDesc(shortVideoBean.getMovDesc());
                myVideoBean.setMovId(shortVideoBean.getId());
                for (int i = 0; i < CommunityHotShortVideoAdapter.this.f28101a.size(); i++) {
                    MyVideoBean myVideoBean2 = new MyVideoBean();
                    AddressBean addressBean2 = new AddressBean();
                    addressBean2.set_$480P(((ShortVideoBean) CommunityHotShortVideoAdapter.this.f28101a.get(i)).getVideo());
                    myVideoBean2.setAddress(addressBean2);
                    myVideoBean2.setTag(((ShortVideoBean) CommunityHotShortVideoAdapter.this.f28101a.get(i)).getTag());
                    myVideoBean2.setCover(((ShortVideoBean) CommunityHotShortVideoAdapter.this.f28101a.get(i)).getCover());
                    myVideoBean2.setMovDesc(((ShortVideoBean) CommunityHotShortVideoAdapter.this.f28101a.get(i)).getMovDesc());
                    myVideoBean2.setMovName(((ShortVideoBean) CommunityHotShortVideoAdapter.this.f28101a.get(i)).getMovName());
                    myVideoBean2.setMovId(((ShortVideoBean) CommunityHotShortVideoAdapter.this.f28101a.get(i)).getId());
                    myVideoBean2.setFavorCnt(((ShortVideoBean) CommunityHotShortVideoAdapter.this.f28101a.get(i)).getFavorCnt());
                    myVideoBean2.setCommentCnt(((ShortVideoBean) CommunityHotShortVideoAdapter.this.f28101a.get(i)).getCommentCnt());
                    arrayList.add(myVideoBean2);
                }
                ShortVideoSecondLevelActivity.m37395a(view.getContext(), "", arrayList, this.f28104b, true, 1, myVideoBean, 1, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.CommunityHotShortVideoAdapter$b */
    /* loaded from: classes4.dex */
    public static class C8682b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        private RoundConstraintLayout f28106a = (RoundConstraintLayout) this.itemView.findViewById(C8607R.C8610id.cl_main);

        /* renamed from: b */
        private ImageView f28107b = (ImageView) this.itemView.findViewById(C8607R.C8610id.iv_cover);

        /* renamed from: c */
        private TextView f28108c = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_like_count);

        /* renamed from: d */
        private TextView f28109d = (TextView) this.itemView.findViewById(C8607R.C8610id.tv_desc);

        public C8682b(ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_hot_short_video, viewGroup, false));
            ViewGroup.LayoutParams layoutParams = this.f28106a.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(i, -2);
            } else {
                layoutParams.width = i;
            }
            this.f28106a.setLayoutParams(layoutParams);
            RoundConstraintLayout roundConstraintLayout = this.f28106a;
            roundConstraintLayout.setRadius(roundConstraintLayout.getResources().getDimension(C8607R.dimen.dp_4));
        }

        /* renamed from: a */
        public void m41905a(int i, ShortVideoBean shortVideoBean) {
            C8930b.m41335b(this.f28107b, shortVideoBean.getCover(), C8930b.m41352a(10));
            this.f28108c.setText(String.valueOf(shortVideoBean.getFavorCnt()));
            this.f28109d.setText(shortVideoBean.getMovName());
        }
    }
}

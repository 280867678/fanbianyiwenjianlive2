package com.wasai.apk.p426a;

import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.BigRoomUserBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.aw */
/* loaded from: classes2.dex */
public class TopUserRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19592a;

    /* renamed from: b */
    private List<BigRoomUserBean> f19593b = new ArrayList();

    /* renamed from: c */
    private AbstractC4673b f19594c;

    /* compiled from: TopUserRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.aw$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4673b {
        /* renamed from: a */
        void mo4763a(BigRoomUserBean bigRoomUserBean);
    }

    public TopUserRecyclerAdapter(BaseActivity baseActivity) {
        this.f19592a = baseActivity;
    }

    /* renamed from: a */
    public void m4950a(List<BigRoomUserBean> list) {
        this.f19593b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4672a(LayoutInflater.from(this.f19592a).inflate(R.layout.item_top_user_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        String str;
        final BigRoomUserBean bigRoomUserBean = this.f19593b.get(i);
        C4672a aVar = (C4672a) xVar;
        if (bigRoomUserBean != null) {
            String str2 = bigRoomUserBean.t_handImg;
            if (!TextUtils.isEmpty(str2)) {
                ImageLoadHelper.m4390c(this.f19592a, str2, aVar.f19597a);
            }
            int i2 = bigRoomUserBean.total;
            if (i2 > 0) {
                if (i2 < 10000) {
                    str = String.valueOf(i2);
                } else {
                    str = new BigDecimal(i2).divide(new BigDecimal(10000), 1, RoundingMode.UP) + this.f19592a.getString(R.string.number_ten_thousand);
                }
                aVar.f19598b.setText(str);
            }
            if (i == 0) {
                aVar.f19598b.setBackgroundResource(R.drawable.shape_top_one);
            } else if (i == 1) {
                aVar.f19598b.setBackgroundResource(R.drawable.shape_top_two);
            } else if (i == 2) {
                aVar.f19598b.setBackgroundResource(R.drawable.shape_top_three);
            } else {
                aVar.f19598b.setBackgroundResource(R.drawable.shape_top_four);
            }
            aVar.f19599c.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.aw.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TopUserRecyclerAdapter.this.f19594c != null) {
                        TopUserRecyclerAdapter.this.f19594c.mo4763a(bigRoomUserBean);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<BigRoomUserBean> list = this.f19593b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: TopUserRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.aw$a */
    /* loaded from: classes2.dex */
    class C4672a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19597a;

        /* renamed from: b */
        TextView f19598b;

        /* renamed from: c */
        FrameLayout f19599c;

        C4672a(View view) {
            super(view);
            this.f19597a = (ImageView) view.findViewById(R.id.head_iv);
            this.f19598b = (TextView) view.findViewById(R.id.total_tv);
            this.f19599c = (FrameLayout) view.findViewById(R.id.content_fl);
        }
    }

    /* renamed from: a */
    public void m4952a(AbstractC4673b bVar) {
        this.f19594c = bVar;
    }
}

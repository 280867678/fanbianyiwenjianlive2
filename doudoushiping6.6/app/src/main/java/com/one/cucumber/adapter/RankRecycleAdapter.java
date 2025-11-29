package com.one.cucumber.adapter;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.Type;
import com.one.cucumber.entity.rank.RankActressBean;
import com.one.cucumber.entity.rank.RankBean;
import com.one.cucumber.entity.rank.RankBigBean;
import com.one.cucumber.entity.rank.RankSmallBean;
import com.one.cucumber.entity.rank.RankTrendingBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.widget.RankView;
import de.hdodenhof.circleimageview.CircleImageView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class RankRecycleAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements View.OnClickListener {

    /* renamed from: a */
    private static final long f28197a = 300;

    /* renamed from: b */
    private static long f28198b;

    /* renamed from: c */
    private ArrayList<Type> f28199c;

    /* renamed from: d */
    private Context f28200d;

    /* renamed from: e */
    private int f28201e;

    /* renamed from: f */
    private AbstractC8706d f28202f;

    /* renamed from: g */
    private AbstractC8705c f28203g;

    /* renamed from: com.one.cucumber.adapter.RankRecycleAdapter$c */
    /* loaded from: classes4.dex */
    public interface AbstractC8705c {
        /* renamed from: a */
        void mo39648a(int i, int i2);
    }

    /* renamed from: com.one.cucumber.adapter.RankRecycleAdapter$d */
    /* loaded from: classes4.dex */
    public interface AbstractC8706d {
        /* renamed from: a */
        void mo39643a(RankView rankView, int i);
    }

    public RankRecycleAdapter(Context context, ArrayList<Type> arrayList) {
        this.f28201e = -1;
        this.f28200d = context;
        this.f28199c = arrayList;
    }

    public RankRecycleAdapter(Context context) {
        this.f28201e = -1;
        this.f28200d = context;
        this.f28199c = new ArrayList<>();
    }

    /* renamed from: a */
    public void m41819a(ArrayList<Type> arrayList) {
        this.f28199c = arrayList;
    }

    /* renamed from: a */
    public void m41820a(Type type) {
        this.f28199c.add(type);
    }

    /* renamed from: a */
    public ArrayList<Type> m41830a() {
        return this.f28199c;
    }

    /* renamed from: b */
    public void m41818b() {
        int i = 0;
        while (i < this.f28199c.size()) {
            if (this.f28199c.get(i).getType() != 1) {
                this.f28199c.remove(i);
                i--;
            }
            i++;
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    @AbstractC0208af
    public RecyclerView.ViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
        if (i == 1) {
            final View inflate = from.inflate(C8607R.C8611layout.rank_rank, viewGroup, false);
            inflate.post(new Runnable() { // from class: com.one.cucumber.adapter.-$$Lambda$RankRecycleAdapter$bEMAe1ABfhGHiWKcodxXQOyo52M
                @Override // java.lang.Runnable
                public final void run() {
                    RankRecycleAdapter.this.m41828a(inflate);
                }
            });
            return new C8707e(inflate);
        } else if (i == 2) {
            View inflate2 = from.inflate(C8607R.C8611layout.rank_big_show_item, viewGroup, false);
            inflate2.setOnClickListener(this);
            return new C8704b(inflate2);
        } else if (i == 3) {
            View inflate3 = from.inflate(C8607R.C8611layout.rank_small_show_item, viewGroup, false);
            inflate3.setOnClickListener(this);
            return new C8708f(inflate3);
        } else if (i == 4) {
            View inflate4 = from.inflate(C8607R.C8611layout.rank_trending_item, viewGroup, false);
            inflate4.setOnClickListener(this);
            return new C8709g(inflate4);
        } else if (i == 5) {
            View inflate5 = from.inflate(C8607R.C8611layout.rank_actress_item, viewGroup, false);
            inflate5.setOnClickListener(this);
            return new C8703a(inflate5);
        } else if (i == C8771b.f28519a) {
            return new C8771b(viewGroup);
        } else {
            throw new RuntimeException("执行错误，传入的数据不正确");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41828a(View view) {
        this.f28201e = view.getMeasuredHeight();
    }

    /* renamed from: c */
    public int m41817c() {
        return this.f28201e;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(@AbstractC0208af RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C8707e) {
            m41825a((C8707e) viewHolder, i);
        } else if (viewHolder instanceof C8704b) {
            m41826a((C8704b) viewHolder, i);
        } else if (viewHolder instanceof C8708f) {
            m41824a((C8708f) viewHolder, i);
        } else if (viewHolder instanceof C8709g) {
            m41823a((C8709g) viewHolder, i);
        } else if (viewHolder instanceof C8703a) {
            m41827a((C8703a) viewHolder, i);
        } else if (viewHolder instanceof C8771b) {
            m41821a((C8771b) viewHolder, i);
        }
    }

    /* renamed from: a */
    private void m41821a(C8771b bVar, int i) {
        bVar.itemView.setBackgroundColor(this.f28200d.getResources().getColor(C8607R.color.background));
    }

    /* renamed from: a */
    private void m41827a(C8703a aVar, int i) {
        aVar.itemView.setTag(C8607R.C8610id.rank_item_position, Integer.valueOf(i));
        aVar.itemView.setTag(C8607R.C8610id.rank_item_type, 5);
        RankActressBean rankActressBean = (RankActressBean) this.f28199c.get(i);
        aVar.f28204a.setText(String.valueOf(rankActressBean.getRankNumber()));
        aVar.f28204a.setBackgroundResource(m41829a(rankActressBean.getRankNumber()));
        aVar.f28206c.setRating(rankActressBean.getStartLevel());
        aVar.f28207d.setText(rankActressBean.getFilms());
        aVar.f28205b.setText(rankActressBean.getName());
        C8930b.m41342a(aVar.f28208e, rankActressBean.getHeadImg());
    }

    /* renamed from: a */
    private void m41823a(C8709g gVar, int i) {
        gVar.itemView.setTag(C8607R.C8610id.rank_item_position, Integer.valueOf(i));
        gVar.itemView.setTag(C8607R.C8610id.rank_item_type, 4);
        RankTrendingBean rankTrendingBean = (RankTrendingBean) this.f28199c.get(i);
        gVar.f28227a.setText(String.valueOf(rankTrendingBean.getRankNumber()));
        gVar.f28227a.setBackgroundResource(m41829a(rankTrendingBean.getRankNumber()));
        gVar.f28228b.setText(rankTrendingBean.getTitle());
        gVar.f28229c.setText(rankTrendingBean.getPopularity());
        gVar.f28230d.setImageResource(rankTrendingBean.getArrow());
    }

    /* renamed from: a */
    private void m41824a(C8708f fVar, int i) {
        fVar.itemView.setTag(C8607R.C8610id.rank_item_position, Integer.valueOf(i));
        fVar.itemView.setTag(C8607R.C8610id.rank_item_type, 3);
        RankSmallBean rankSmallBean = (RankSmallBean) this.f28199c.get(i);
        fVar.f28219a.setText(String.valueOf(rankSmallBean.getRankNumber()));
        fVar.f28226h.setVisibility(rankSmallBean.getVipFlag() == 1 ? 0 : 4);
        fVar.f28219a.setBackgroundResource(m41829a(rankSmallBean.getRankNumber()));
        fVar.f28220b.setText(rankSmallBean.getTitle());
        fVar.f28221c.setText(rankSmallBean.getLeftTopText());
        fVar.f28222d.setText(rankSmallBean.getLeftBottomText());
        fVar.f28223e.setText(rankSmallBean.getRightBottomText());
        fVar.f28225g.setImageResource(rankSmallBean.getArrow());
        C8930b.m41333c(fVar.f28224f, rankSmallBean.getImg());
    }

    /* renamed from: a */
    private void m41826a(C8704b bVar, int i) {
        bVar.itemView.setTag(C8607R.C8610id.rank_item_position, Integer.valueOf(i));
        bVar.itemView.setTag(C8607R.C8610id.rank_item_type, 2);
        RankBigBean rankBigBean = (RankBigBean) this.f28199c.get(i);
        bVar.f28216h.setVisibility(rankBigBean.getVipFlag() == 1 ? 0 : 4);
        bVar.f28209a.setText(String.valueOf(rankBigBean.getRankNumber()));
        bVar.f28209a.setBackgroundResource(m41829a(rankBigBean.getRankNumber()));
        bVar.f28210b.setText(rankBigBean.getTitle());
        bVar.f28211c.setText(rankBigBean.getLeftBottomText());
        bVar.f28213e.setText(rankBigBean.getRightBottomText());
        bVar.f28215g.setImageResource(rankBigBean.getArrow());
        C8930b.m41333c(bVar.f28214f, rankBigBean.getImg());
    }

    /* renamed from: a */
    private void m41825a(C8707e eVar, int i) {
        eVar.f28217a.m35203a(((RankBean) this.f28199c.get(i)).getTitle());
    }

    /* renamed from: a */
    private int m41829a(int i) {
        if (i == 1) {
            return C8607R.C8609drawable.ranked_no1_label;
        }
        if (i == 2) {
            return C8607R.C8609drawable.ranked_no2_label;
        }
        if (i == 3) {
            return C8607R.C8609drawable.ranked_no3_label;
        }
        return C8607R.C8609drawable.ranked_default_label;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        ArrayList<Type> arrayList = this.f28199c;
        if (arrayList == null) {
            return -1;
        }
        int type = arrayList.get(i).getType();
        if (type == 1) {
            return 1;
        }
        if (type == 2) {
            return 2;
        }
        if (type == 3) {
            return 3;
        }
        if (type == 4) {
            return 4;
        }
        if (type == 5) {
            return 5;
        }
        if (type == 6) {
            return C8771b.f28519a;
        }
        return -1;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28199c.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int intValue = ((Integer) view.getTag(C8607R.C8610id.rank_item_position)).intValue();
        int intValue2 = ((Integer) view.getTag(C8607R.C8610id.rank_item_type)).intValue();
        if (this.f28203g != null) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - f28198b > 300) {
                f28198b = currentTimeMillis;
                this.f28203g.mo39648a(intValue2, intValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.RankRecycleAdapter$e */
    /* loaded from: classes4.dex */
    public class C8707e extends RecyclerView.ViewHolder implements RankView.AbstractC10972a {

        /* renamed from: a */
        RankView f28217a;

        C8707e(View view) {
            super(view);
            this.f28217a = (RankView) view.findViewById(C8607R.C8610id.rankView);
            this.f28217a.m35203a(new String[]{"日榜", "周榜", "月榜", "季榜"}).m35198d(0).m35199c(view.getResources().getColor(C8607R.color.dd_form_bg)).m35206a(this).m35212a();
        }

        @Override // com.one.cucumber.widget.RankView.AbstractC10972a
        /* renamed from: a */
        public void mo35197a(RankView rankView, int i) {
            if (RankRecycleAdapter.this.f28202f != null) {
                RankRecycleAdapter.this.f28202f.mo39643a(rankView, i);
            }
        }
    }

    public void setOnTabClickListener(AbstractC8706d dVar) {
        this.f28202f = dVar;
    }

    public void setOnItemClickListener(AbstractC8705c cVar) {
        this.f28203g = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.RankRecycleAdapter$b */
    /* loaded from: classes4.dex */
    public static class C8704b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28209a;

        /* renamed from: b */
        TextView f28210b;

        /* renamed from: c */
        TextView f28211c;

        /* renamed from: d */
        TextView f28212d;

        /* renamed from: e */
        TextView f28213e;

        /* renamed from: f */
        ImageView f28214f;

        /* renamed from: g */
        ImageView f28215g;

        /* renamed from: h */
        ImageView f28216h;

        C8704b(View view) {
            super(view);
            this.f28209a = (TextView) view.findViewById(C8607R.C8610id.tv_num);
            this.f28210b = (TextView) view.findViewById(C8607R.C8610id.tv_title);
            this.f28211c = (TextView) view.findViewById(C8607R.C8610id.tv_playcount);
            this.f28212d = (TextView) view.findViewById(C8607R.C8610id.tv_downloadNum);
            this.f28213e = (TextView) view.findViewById(C8607R.C8610id.tv_collections);
            this.f28214f = (ImageView) view.findViewById(C8607R.C8610id.iv_image);
            this.f28215g = (ImageView) view.findViewById(C8607R.C8610id.iv_arrow);
            this.f28216h = (ImageView) view.findViewById(C8607R.C8610id.ivVip);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.RankRecycleAdapter$f */
    /* loaded from: classes4.dex */
    public static class C8708f extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28219a;

        /* renamed from: b */
        TextView f28220b;

        /* renamed from: c */
        TextView f28221c;

        /* renamed from: d */
        TextView f28222d;

        /* renamed from: e */
        TextView f28223e;

        /* renamed from: f */
        ImageView f28224f;

        /* renamed from: g */
        ImageView f28225g;

        /* renamed from: h */
        ImageView f28226h;

        C8708f(View view) {
            super(view);
            this.f28219a = (TextView) view.findViewById(C8607R.C8610id.tv_num);
            this.f28220b = (TextView) view.findViewById(C8607R.C8610id.tv_title);
            this.f28221c = (TextView) view.findViewById(C8607R.C8610id.tv_playcount);
            this.f28222d = (TextView) view.findViewById(C8607R.C8610id.tv_downloadNum);
            this.f28223e = (TextView) view.findViewById(C8607R.C8610id.tv_collections);
            this.f28224f = (ImageView) view.findViewById(C8607R.C8610id.iv_image);
            this.f28225g = (ImageView) view.findViewById(C8607R.C8610id.iv_arrow);
            this.f28226h = (ImageView) view.findViewById(C8607R.C8610id.ivVip);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.RankRecycleAdapter$g */
    /* loaded from: classes4.dex */
    public static class C8709g extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28227a;

        /* renamed from: b */
        TextView f28228b;

        /* renamed from: c */
        TextView f28229c;

        /* renamed from: d */
        ImageView f28230d;

        C8709g(View view) {
            super(view);
            this.f28227a = (TextView) view.findViewById(C8607R.C8610id.tv_num);
            this.f28228b = (TextView) view.findViewById(C8607R.C8610id.tv_title);
            this.f28229c = (TextView) view.findViewById(C8607R.C8610id.tv_popularity);
            this.f28230d = (ImageView) view.findViewById(C8607R.C8610id.iv_arrow);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.RankRecycleAdapter$a */
    /* loaded from: classes4.dex */
    public static class C8703a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28204a;

        /* renamed from: b */
        TextView f28205b;

        /* renamed from: c */
        RatingBar f28206c;

        /* renamed from: d */
        TextView f28207d;

        /* renamed from: e */
        CircleImageView f28208e;

        C8703a(View view) {
            super(view);
            this.f28204a = (TextView) view.findViewById(C8607R.C8610id.tv_num);
            this.f28205b = (TextView) view.findViewById(C8607R.C8610id.tv_name);
            this.f28206c = (RatingBar) view.findViewById(C8607R.C8610id.rating_bar);
            this.f28207d = (TextView) view.findViewById(C8607R.C8610id.tv_movie_num);
            this.f28208e = (CircleImageView) view.findViewById(C8607R.C8610id.iv_head);
        }
    }
}

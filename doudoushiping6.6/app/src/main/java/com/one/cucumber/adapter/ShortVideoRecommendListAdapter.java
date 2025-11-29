package com.one.cucumber.adapter;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.ShortVideoBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.utils.C10724x;
import com.one.cucumber.widget.component.VideoTagView;
import java.util.List;

/* loaded from: classes4.dex */
public class ShortVideoRecommendListAdapter extends RecyclerView.Adapter<C8718a> implements View.OnClickListener {

    /* renamed from: a */
    private final List<ShortVideoBean> f28269a;

    /* renamed from: b */
    private final Context f28270b;

    /* renamed from: c */
    private AbstractC8719b f28271c;

    /* renamed from: com.one.cucumber.adapter.ShortVideoRecommendListAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8719b {
        /* renamed from: a */
        void mo39252a(ShortVideoBean shortVideoBean, int i);
    }

    public ShortVideoRecommendListAdapter(Context context, List<ShortVideoBean> list) {
        this.f28270b = context;
        this.f28269a = list;
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8718a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_short_video_recommend, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8718a(inflate);
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8718a aVar, int i) {
        m41777b(aVar, i);
    }

    /* renamed from: b */
    private void m41777b(C8718a aVar, int i) {
        ShortVideoBean shortVideoBean = this.f28269a.get(i);
        if (shortVideoBean != null) {
            aVar.f28275d.setText(shortVideoBean.getMovName());
            aVar.f28274c.setText(C10724x.m35986e(shortVideoBean.getFavorCnt()));
            if (aVar.f28276e != null) {
                aVar.f28276e.m34958a(shortVideoBean);
            }
            C8930b.m41335b(aVar.f28272a, shortVideoBean.getCover(), C8930b.m41351a(ImageView.ScaleType.CENTER_CROP, C8607R.C8609drawable.black_bg));
            aVar.itemView.setTag(Integer.valueOf(i));
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28269a.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8719b bVar = this.f28271c;
        if (bVar != null) {
            bVar.mo39252a(this.f28269a.get(((Integer) view.getTag()).intValue()), ((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.ShortVideoRecommendListAdapter$a */
    /* loaded from: classes4.dex */
    public static class C8718a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public ImageView f28272a;

        /* renamed from: b */
        public ImageView f28273b;

        /* renamed from: c */
        public TextView f28274c;

        /* renamed from: d */
        public TextView f28275d;

        /* renamed from: e */
        public VideoTagView f28276e;

        public C8718a(View view) {
            super(view);
            this.f28276e = (VideoTagView) view.findViewById(C8607R.C8610id.video_tag_view);
            this.f28272a = (ImageView) view.findViewById(C8607R.C8610id.img_cover);
            this.f28273b = (ImageView) view.findViewById(C8607R.C8610id.img_favorite);
            this.f28274c = (TextView) view.findViewById(C8607R.C8610id.tv_favorite_num);
            this.f28275d = (TextView) view.findViewById(C8607R.C8610id.tv_mov_name);
        }
    }

    /* renamed from: a */
    public void m41778a(AbstractC8719b bVar) {
        this.f28271c = bVar;
    }
}

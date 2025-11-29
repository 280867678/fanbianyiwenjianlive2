package com.wasai.apk.p426a;

import android.app.Activity;
import android.support.p036v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.bean.SearchPoiBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.ao */
/* loaded from: classes2.dex */
public class SearchPositionRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19521a;

    /* renamed from: b */
    private List<SearchPoiBean> f19522b = new ArrayList();

    /* renamed from: c */
    private AbstractC4656b f19523c;

    /* compiled from: SearchPositionRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ao$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4656b {
        /* renamed from: a */
        void mo4654a(String str);
    }

    public SearchPositionRecyclerAdapter(Activity activity) {
        this.f19521a = activity;
    }

    /* renamed from: a */
    public void m4974a(List<SearchPoiBean> list) {
        this.f19522b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4655a(LayoutInflater.from(this.f19521a).inflate(R.layout.item_search_position_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final SearchPoiBean searchPoiBean = this.f19522b.get(i);
        C4655a aVar = (C4655a) xVar;
        if (searchPoiBean != null) {
            aVar.f19527b.setText(m4975a(searchPoiBean.name, searchPoiBean.searchText));
            aVar.f19528c.setText(m4975a(searchPoiBean.address, searchPoiBean.searchText));
            aVar.f19526a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.ao.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (SearchPositionRecyclerAdapter.this.f19523c != null) {
                        String str = "";
                        if (!TextUtils.isEmpty(searchPoiBean.name)) {
                            if (!TextUtils.isEmpty(searchPoiBean.addCity)) {
                                str = searchPoiBean.addCity + SearchPositionRecyclerAdapter.this.f19521a.getResources().getString(R.string.middle_point) + searchPoiBean.name;
                            } else {
                                str = searchPoiBean.name;
                            }
                        }
                        SearchPositionRecyclerAdapter.this.f19523c.mo4654a(str);
                    }
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<SearchPoiBean> list = this.f19522b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: SearchPositionRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.ao$a */
    /* loaded from: classes2.dex */
    class C4655a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        RelativeLayout f19526a;

        /* renamed from: b */
        TextView f19527b;

        /* renamed from: c */
        TextView f19528c;

        C4655a(View view) {
            super(view);
            this.f19526a = (RelativeLayout) view.findViewById(R.id.content_rl);
            this.f19527b = (TextView) view.findViewById(R.id.black_tv);
            this.f19528c = (TextView) view.findViewById(R.id.gray_tv);
        }
    }

    /* renamed from: a */
    private SpannableStringBuilder m4975a(String str, String str2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        for (int i = 0; i < str.length(); i++) {
            if (m4978a(str.charAt(i), str2)) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f19521a.getResources().getColor(R.color.red_fe2947)), i, i + 1, 33);
            }
        }
        return spannableStringBuilder;
    }

    /* renamed from: a */
    private boolean m4978a(char c, String str) {
        for (int i = 0; i < str.length(); i++) {
            if (c == str.charAt(i)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m4977a(AbstractC4656b bVar) {
        this.f19523c = bVar;
    }
}

package com.one.cucumber.adapter;

import android.content.Context;
import android.graphics.Point;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.SelectLableAdapter;
import com.one.cucumber.entity.LabelSearch;
import com.one.cucumber.entity.event.WatchPreEvent;
import com.one.cucumber.utils.C10641at;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public class SearchLabelAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    private Context f28248a;

    /* renamed from: b */
    private Set<String> f28249b = new HashSet();

    /* renamed from: c */
    private ArrayList<LabelSearch> f28250c;

    /* renamed from: d */
    private SelectLableAdapter f28251d;

    /* renamed from: e */
    private int f28252e;

    /* renamed from: f */
    private C10641at f28253f;

    /* renamed from: com.one.cucumber.adapter.SearchLabelAdapter$a */
    /* loaded from: classes4.dex */
    public static class C8714a {

        /* renamed from: a */
        public static final int f28254a = 1001;

        /* renamed from: b */
        public static final int f28255b = 1002;

        /* renamed from: c */
        public static final int f28256c = 1003;
    }

    public SearchLabelAdapter(Context context, int i, C10641at atVar) {
        this.f28248a = context;
        this.f28252e = i;
        this.f28253f = atVar;
        if (this.f28250c == null) {
            this.f28250c = new ArrayList<>();
        }
    }

    /* renamed from: a */
    public void m41792a(ArrayList<LabelSearch> arrayList) {
        this.f28250c = arrayList;
        arrayList.add(null);
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public void m41791a(ArrayList<LabelSearch> arrayList, Set<String> set) {
        this.f28249b = set;
        m41792a(arrayList);
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    @AbstractC0208af
    public RecyclerView.ViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        if (i == C8771b.f28519a) {
            return new C8771b(viewGroup);
        }
        return new C8715b(LayoutInflater.from(this.f28248a).inflate(C8607R.C8611layout.item_search_lable, viewGroup, false));
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        ArrayList<LabelSearch> arrayList = this.f28250c;
        if (arrayList == null || arrayList.get(i) != null) {
            return super.getItemViewType(i);
        }
        return C8771b.f28519a;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(@AbstractC0208af RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C8715b) {
            m41795a((C8715b) viewHolder, i);
        }
    }

    /* renamed from: a */
    private void m41795a(C8715b bVar, int i) {
        if (this.f28250c.size() != 0) {
            bVar.f28257a.setText(this.f28250c.get(i).getPname());
            this.f28251d = new SelectLableAdapter(this.f28250c, i);
            bVar.f28258b.setAdapter(this.f28251d);
            this.f28251d.setonItemClickListener(new SelectLableAdapter.AbstractC8716a() { // from class: com.one.cucumber.adapter.-$$Lambda$SearchLabelAdapter$9K2GfV9FkEKOlVxE0vFWhn6PY6U
                @Override // com.one.cucumber.adapter.SelectLableAdapter.AbstractC8716a
                public final void itemClick(String str, Point point) {
                    SearchLabelAdapter.this.m41793a(str, point);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m41793a(String str, Point point) {
        LabelSearch.SubclassBean subclassBean = this.f28250c.get(point.x).getSubclass().get(point.y);
        int i = this.f28252e;
        if (i == 1001) {
            if (subclassBean.isSelected() || !this.f28253f.m36499j()) {
                this.f28253f.m36521a(point);
                this.f28251d.notifyDataSetChanged();
                notifyDataSetChanged();
                C10641at atVar = this.f28253f;
                atVar.m36522a(1, atVar.m36507d());
                return;
            }
            C10641at atVar2 = this.f28253f;
            atVar2.m36522a(2, atVar2.m36507d());
        } else if (i != 1002 && i != 1003) {
        } else {
            if (subclassBean.isSelected() || !this.f28253f.m36499j()) {
                this.f28253f.m36521a(point);
                EventBus.getDefault().post(new WatchPreEvent(this.f28253f.m36516b().size() == 0 ? 20 : 30));
                this.f28251d.notifyDataSetChanged();
                notifyDataSetChanged();
                return;
            }
            C10641at atVar3 = this.f28253f;
            atVar3.m36522a(2, atVar3.m36507d());
        }
    }

    /* renamed from: a */
    public ArrayList<LabelSearch> m41796a() {
        return this.f28250c;
    }

    /* renamed from: b */
    public int m41790b() {
        return this.f28249b.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f28250c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.SearchLabelAdapter$b */
    /* loaded from: classes4.dex */
    public class C8715b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f28257a;

        /* renamed from: b */
        RecyclerView f28258b;

        C8715b(View view) {
            super(view);
            this.f28257a = (TextView) view.findViewById(C8607R.C8610id.tv_lable);
            this.f28258b = (RecyclerView) view.findViewById(C8607R.C8610id.recyclerView);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(SearchLabelAdapter.this.f28248a, 4);
            gridLayoutManager.setAutoMeasureEnabled(true);
            this.f28258b.setLayoutManager(gridLayoutManager);
            this.f28258b.setHasFixedSize(true);
            this.f28258b.setNestedScrollingEnabled(false);
        }
    }
}

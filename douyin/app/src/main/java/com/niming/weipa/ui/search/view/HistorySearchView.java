package com.niming.weipa.ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.blankj.utilcode.util.k0;
import com.niming.weipa.model.SearchHistory;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class HistorySearchView extends RelativeLayout {
    private Context o0;
    private ChipsLayoutManager p0;
    private List<SearchHistory> q0;
    private d r0;
    private RecyclerView s0;
    private ImageView t0;
    com.niming.weipa.ui.search.view.a u0;
    private c v0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.niming.weipa.ui.search.view.a aVar = HistorySearchView.this.u0;
            if (aVar != null) {
                aVar.a();
            }
        }
    }

    /* loaded from: classes2.dex */
    class b implements c {
        b() {
        }

        @Override // com.niming.weipa.ui.search.view.HistorySearchView.c
        public void a(int i) {
            HistorySearchView historySearchView = HistorySearchView.this;
            com.niming.weipa.ui.search.view.a aVar = historySearchView.u0;
            if (aVar != null) {
                aVar.a(((SearchHistory) historySearchView.q0.get(i)).getKey());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface c {
        void a(int i);
    }

    /* loaded from: classes2.dex */
    public static class d extends RecyclerView.Adapter<e> {

        /* renamed from: a  reason: collision with root package name */
        protected List<SearchHistory> f9141a;

        /* renamed from: b  reason: collision with root package name */
        protected c f9142b;

        /* renamed from: c  reason: collision with root package name */
        protected int f9143c;

        public d(List<SearchHistory> list, c cVar, int i) {
            this.f9141a = list;
            this.f9143c = i;
            this.f9142b = cVar;
        }

        /* renamed from: a */
        public void onBindViewHolder(e eVar, int i) {
            eVar.a(this.f9141a.get(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<SearchHistory> list = this.f9141a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public void setData(List<SearchHistory> list) {
            this.f9141a = list;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public e onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(this.f9143c, viewGroup, false), this.f9142b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class e extends RecyclerView.a0 {

        /* renamed from: a  reason: collision with root package name */
        TextView f9144a;

        /* loaded from: classes2.dex */
        class a implements View.OnClickListener {
            final /* synthetic */ c o0;

            a(c cVar) {
                this.o0 = cVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                c cVar = this.o0;
                if (cVar != null) {
                    cVar.a(e.this.getAdapterPosition());
                }
            }
        }

        public e(View view, c cVar) {
            super(view);
            this.f9144a = (TextView) view.findViewById(R.id.tv_tag);
            this.f9144a.setOnClickListener(new a(cVar));
        }

        void a(SearchHistory searchHistory) {
            this.f9144a.setText(searchHistory.getKey());
        }
    }

    public HistorySearchView(Context context) {
        this(context, null);
    }

    private void b() {
        if (k0.a((Collection) this.q0)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.r0.setData(this.q0);
    }

    public void setHistories(List<SearchHistory> list) {
        this.q0 = list;
        b();
    }

    public void setHistorySearchViewListener(com.niming.weipa.ui.search.view.a aVar) {
        this.u0 = aVar;
    }

    public HistorySearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_search_history, this);
        this.t0 = (ImageView) findViewById(R.id.ivRubbish);
        this.t0.setOnClickListener(new a());
        this.s0 = (RecyclerView) findViewById(R.id.recycler_view);
        this.p0 = ChipsLayoutManager.a(getContext()).a();
        this.s0.setLayoutManager(this.p0);
        this.r0 = new d(new ArrayList(), this.v0, R.layout.view_item_search_history);
        this.s0.setAdapter(this.r0);
    }

    public HistorySearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.v0 = new b();
        this.o0 = context;
        a();
    }
}

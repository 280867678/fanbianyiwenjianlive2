package com.niming.weipa.p298ui.search.view;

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
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.weipa.model.SearchHistory;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.search.view.HistorySearchView */
/* loaded from: classes2.dex */
public class HistorySearchView extends RelativeLayout {

    /* renamed from: a */
    HistorySearchViewListener f32068a;

    /* renamed from: b */
    private Context f32069b;

    /* renamed from: c */
    private ChipsLayoutManager f32070c;

    /* renamed from: d */
    private List<SearchHistory> f32071d;

    /* renamed from: e */
    private C6353b f32072e;

    /* renamed from: f */
    private RecyclerView f32073f;

    /* renamed from: g */
    private ImageView f32074g;

    /* renamed from: h */
    private AbstractC6352a f32075h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.niming.weipa.ui.search.view.HistorySearchView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6352a {
        /* renamed from: a */
        void mo7188a(int i);
    }

    public void setHistories(List<SearchHistory> list) {
        this.f32071d = list;
        m7191a();
    }

    /* renamed from: a */
    private void m7191a() {
        if (ObjectUtils.m30709a((Collection) this.f32071d)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f32072e.m7185a(this.f32071d);
    }

    public HistorySearchView(Context context) {
        this(context, null);
    }

    public HistorySearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HistorySearchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32075h = new AbstractC6352a() { // from class: com.niming.weipa.ui.search.view.HistorySearchView.2
            @Override // com.niming.weipa.p298ui.search.view.HistorySearchView.AbstractC6352a
            /* renamed from: a */
            public void mo7188a(int i2) {
                if (HistorySearchView.this.f32068a != null) {
                    HistorySearchView.this.f32068a.mo7155a(((SearchHistory) HistorySearchView.this.f32071d.get(i2)).getKey());
                }
            }
        };
        this.f32069b = context;
        m7189b();
    }

    /* renamed from: b */
    private void m7189b() {
        LayoutInflater.from(this.f32069b).inflate(R.layout.view_search_history, this);
        this.f32074g = (ImageView) findViewById(R.id.ivRubbish);
        this.f32074g.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.search.view.HistorySearchView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (HistorySearchView.this.f32068a != null) {
                    HistorySearchView.this.f32068a.mo7156a();
                }
            }
        });
        this.f32073f = (RecyclerView) findViewById(R.id.recycler_view);
        this.f32070c = ChipsLayoutManager.m32304a(getContext()).m32267a();
        this.f32073f.setLayoutManager(this.f32070c);
        this.f32072e = new C6353b(new ArrayList(), this.f32075h, R.layout.view_item_search_history);
        this.f32073f.setAdapter(this.f32072e);
    }

    public void setHistorySearchViewListener(HistorySearchViewListener aVar) {
        this.f32068a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.niming.weipa.ui.search.view.HistorySearchView$c */
    /* loaded from: classes2.dex */
    public static class C6354c extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        TextView f32081a;

        public C6354c(View view, final AbstractC6352a aVar) {
            super(view);
            this.f32081a = (TextView) view.findViewById(R.id.tv_tag);
            this.f32081a.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.search.view.HistorySearchView.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    AbstractC6352a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo7188a(C6354c.this.getAdapterPosition());
                    }
                }
            });
        }

        /* renamed from: a */
        void m7184a(SearchHistory searchHistory) {
            this.f32081a.setText(searchHistory.getKey());
        }
    }

    /* renamed from: com.niming.weipa.ui.search.view.HistorySearchView$b */
    /* loaded from: classes2.dex */
    public static class C6353b extends RecyclerView.Adapter<C6354c> {

        /* renamed from: a */
        protected List<SearchHistory> f32078a;

        /* renamed from: b */
        protected AbstractC6352a f32079b;

        /* renamed from: c */
        protected int f32080c;

        /* renamed from: a */
        public void m7185a(List<SearchHistory> list) {
            this.f32078a = list;
            notifyDataSetChanged();
        }

        public C6353b(List<SearchHistory> list, AbstractC6352a aVar, int i) {
            this.f32078a = list;
            this.f32080c = i;
            this.f32079b = aVar;
        }

        /* renamed from: a */
        public C6354c onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C6354c(LayoutInflater.from(viewGroup.getContext()).inflate(this.f32080c, viewGroup, false), this.f32079b);
        }

        /* renamed from: a */
        public void onBindViewHolder(C6354c cVar, int i) {
            cVar.m7184a(this.f32078a.get(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<SearchHistory> list = this.f32078a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }
    }
}

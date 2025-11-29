package com.niming.weipa.p274ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.SpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;
import com.lili.dwalulu.R;
import com.niming.framework.p267a.ClickUtils;
import com.niming.weipa.model.HotSearchModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.search.view.HistorySearchView2 */
/* loaded from: classes2.dex */
public class HistorySearchView2 extends RelativeLayout {

    /* renamed from: a */
    HistorySearchViewListener f28628a;

    /* renamed from: b */
    private Context f28629b;

    /* renamed from: c */
    private ChipsLayoutManager f28630c;

    /* renamed from: d */
    private List<HotSearchModel> f28631d;

    /* renamed from: e */
    private C5344b f28632e;

    /* renamed from: f */
    private RecyclerView f28633f;

    /* renamed from: g */
    private TextView f28634g;

    /* renamed from: h */
    private AbstractC5343a f28635h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.niming.weipa.ui.search.view.HistorySearchView2$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5343a {
        /* renamed from: a */
        void mo6910a(int i);
    }

    public void setHistories(List<HotSearchModel> list) {
        this.f28631d = list;
        m6914a();
    }

    /* renamed from: a */
    public void m6912a(boolean z) {
        this.f28634g.setVisibility(z ? 8 : 0);
    }

    /* renamed from: a */
    private void m6914a() {
        if (ObjectUtils.m27083a((Collection) this.f28631d)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f28632e.m6907a(this.f28631d);
    }

    public HistorySearchView2(Context context) {
        this(context, null);
    }

    public HistorySearchView2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HistorySearchView2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28635h = new AbstractC5343a() { // from class: com.niming.weipa.ui.search.view.HistorySearchView2.1
            @Override // com.niming.weipa.p274ui.search.view.HistorySearchView2.AbstractC5343a
            /* renamed from: a */
            public void mo6910a(int i2) {
                if (HistorySearchView2.this.f28628a != null && !ClickUtils.m9801b().m9800c()) {
                    HistorySearchView2.this.f28628a.mo6882a(((HotSearchModel) HistorySearchView2.this.f28631d.get(i2)).getKeyword());
                }
            }
        };
        this.f28629b = context;
        m6911b();
    }

    /* renamed from: b */
    private void m6911b() {
        LayoutInflater.from(this.f28629b).inflate(R.layout.view_search_history2, this);
        this.f28633f = (RecyclerView) findViewById(R.id.recycler_view);
        this.f28634g = (TextView) findViewById(R.id.tvHotRecommend);
        this.f28630c = ChipsLayoutManager.m28460a(getContext()).m28419a();
        this.f28633f.setLayoutManager(this.f28630c);
        this.f28633f.m32970a(new SpacingItemDecoration(10, 10));
        this.f28632e = new C5344b(new ArrayList(), this.f28635h, R.layout.view_item_search_history);
        this.f28633f.setAdapter(this.f28632e);
    }

    public void setHistorySearchViewListener(HistorySearchViewListener aVar) {
        this.f28628a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.niming.weipa.ui.search.view.HistorySearchView2$c */
    /* loaded from: classes2.dex */
    public static class C5345c extends RecyclerView.AbstractC0832u {

        /* renamed from: F */
        TextView f28640F;

        public C5345c(View view, final AbstractC5343a aVar) {
            super(view);
            this.f28640F = (TextView) view.findViewById(R.id.tv_tag);
            this.f28640F.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.search.view.HistorySearchView2.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    AbstractC5343a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo6910a(C5345c.this.m32579f());
                    }
                }
            });
        }

        /* renamed from: a */
        void m6906a(HotSearchModel hotSearchModel) {
            this.f28640F.setText(hotSearchModel.getKeyword());
        }
    }

    /* renamed from: com.niming.weipa.ui.search.view.HistorySearchView2$b */
    /* loaded from: classes2.dex */
    public static class C5344b extends RecyclerView.AbstractC0805a<C5345c> {

        /* renamed from: a */
        protected List<HotSearchModel> f28637a;

        /* renamed from: b */
        protected AbstractC5343a f28638b;

        /* renamed from: c */
        protected int f28639c;

        /* renamed from: a */
        public void m6907a(List<HotSearchModel> list) {
            this.f28637a = list;
            notifyDataSetChanged();
        }

        public C5344b(List<HotSearchModel> list, AbstractC5343a aVar, int i) {
            this.f28637a = list;
            this.f28639c = i;
            this.f28638b = aVar;
        }

        /* renamed from: a */
        public C5345c onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C5345c(LayoutInflater.from(viewGroup.getContext()).inflate(this.f28639c, viewGroup, false), this.f28638b);
        }

        /* renamed from: a */
        public void onBindViewHolder(C5345c cVar, int i) {
            cVar.m6906a(this.f28637a.get(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
        public int getItemCount() {
            List<HotSearchModel> list = this.f28637a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }
    }
}

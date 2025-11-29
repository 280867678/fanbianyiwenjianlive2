package com.niming.weipa.ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.blankj.utilcode.util.k0;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes2.dex */
public class HistorySearchView2 extends RelativeLayout {
    private Context o0;
    private ChipsLayoutManager p0;
    private List<String> q0;
    private c r0;
    private RecyclerView s0;
    private TextView t0;
    com.niming.weipa.ui.search.view.a u0;
    private b v0;

    /* loaded from: classes2.dex */
    class a implements b {
        a() {
        }

        @Override // com.niming.weipa.ui.search.view.HistorySearchView2.b
        public void a(int i) {
            if (HistorySearchView2.this.u0 != null && !com.niming.framework.b.b.b().a()) {
                HistorySearchView2 historySearchView2 = HistorySearchView2.this;
                historySearchView2.u0.a((String) historySearchView2.q0.get(i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public interface b {
        void a(int i);
    }

    /* loaded from: classes2.dex */
    public static class c extends RecyclerView.Adapter<d> {

        /* renamed from: a  reason: collision with root package name */
        protected List<String> f9146a;

        /* renamed from: b  reason: collision with root package name */
        protected b f9147b;

        /* renamed from: c  reason: collision with root package name */
        protected int f9148c;

        public c(List<String> list, b bVar, int i) {
            this.f9146a = list;
            this.f9148c = i;
            this.f9147b = bVar;
        }

        /* renamed from: a */
        public void onBindViewHolder(d dVar, int i) {
            dVar.a(this.f9146a.get(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<String> list = this.f9146a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public void setData(List<String> list) {
            this.f9146a = list;
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public d onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(this.f9148c, viewGroup, false), this.f9147b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class d extends RecyclerView.a0 {

        /* renamed from: a  reason: collision with root package name */
        TextView f9149a;

        /* loaded from: classes2.dex */
        class a implements View.OnClickListener {
            final /* synthetic */ b o0;

            a(b bVar) {
                this.o0 = bVar;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b bVar = this.o0;
                if (bVar != null) {
                    bVar.a(d.this.getAdapterPosition());
                }
            }
        }

        public d(View view, b bVar) {
            super(view);
            this.f9149a = (TextView) view.findViewById(R.id.tv_tag);
            this.f9149a.setOnClickListener(new a(bVar));
        }

        void a(String str) {
            this.f9149a.setText(str);
        }
    }

    public HistorySearchView2(Context context) {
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

    public void setHistories(List<String> list) {
        this.q0 = list;
        b();
    }

    public void setHistorySearchViewListener(com.niming.weipa.ui.search.view.a aVar) {
        this.u0 = aVar;
    }

    public void setTitle(String str) {
        this.t0.setText(str);
    }

    public HistorySearchView2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(boolean z) {
        this.t0.setVisibility(z ? 8 : 0);
    }

    public HistorySearchView2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.v0 = new a();
        this.o0 = context;
        a();
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_search_history2, this);
        this.s0 = (RecyclerView) findViewById(R.id.recycler_view);
        this.t0 = (TextView) findViewById(R.id.tvHotRecommend);
        this.p0 = ChipsLayoutManager.a(getContext()).a();
        this.s0.setLayoutManager(this.p0);
        this.r0 = new c(new ArrayList(), this.v0, R.layout.view_item_search_history);
        this.s0.setAdapter(this.r0);
    }
}

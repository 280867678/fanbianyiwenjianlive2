package com.niming.weipa.p298ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.blankj.utilcode.util.ObjectUtils;
import com.niming.framework.p291a.C5132b;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.search.view.HistorySearchView2 */
/* loaded from: classes2.dex */
public class HistorySearchView2 extends RelativeLayout {

    /* renamed from: a */
    HistorySearchViewListener f32084a;

    /* renamed from: b */
    private Context f32085b;

    /* renamed from: c */
    private ChipsLayoutManager f32086c;

    /* renamed from: d */
    private List<String> f32087d;

    /* renamed from: e */
    private C6358b f32088e;

    /* renamed from: f */
    private RecyclerView f32089f;

    /* renamed from: g */
    private TextView f32090g;

    /* renamed from: h */
    private AbstractC6357a f32091h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.niming.weipa.ui.search.view.HistorySearchView2$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6357a {
        /* renamed from: a */
        void mo7179a(int i);
    }

    public void setHistories(List<String> list) {
        this.f32087d = list;
        m7183a();
    }

    /* renamed from: a */
    public void m7181a(boolean z) {
        this.f32090g.setVisibility(z ? 8 : 0);
    }

    public void setTitle(String str) {
        this.f32090g.setText(str);
    }

    /* renamed from: a */
    private void m7183a() {
        if (ObjectUtils.m30709a((Collection) this.f32087d)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f32088e.m7176a(this.f32087d);
    }

    public HistorySearchView2(Context context) {
        this(context, null);
    }

    public HistorySearchView2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HistorySearchView2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32091h = new AbstractC6357a() { // from class: com.niming.weipa.ui.search.view.HistorySearchView2.1
            @Override // com.niming.weipa.p298ui.search.view.HistorySearchView2.AbstractC6357a
            /* renamed from: a */
            public void mo7179a(int i2) {
                if (HistorySearchView2.this.f32084a != null && !C5132b.m12191b().m12190c()) {
                    HistorySearchView2.this.f32084a.mo7155a((String) HistorySearchView2.this.f32087d.get(i2));
                }
            }
        };
        this.f32085b = context;
        m7180b();
    }

    /* renamed from: b */
    private void m7180b() {
        LayoutInflater.from(this.f32085b).inflate(R.layout.view_search_history2, this);
        this.f32089f = (RecyclerView) findViewById(R.id.recycler_view);
        this.f32090g = (TextView) findViewById(R.id.tvHotRecommend);
        this.f32086c = ChipsLayoutManager.m32304a(getContext()).m32267a();
        this.f32089f.setLayoutManager(this.f32086c);
        this.f32088e = new C6358b(new ArrayList(), this.f32091h, R.layout.view_item_search_history);
        this.f32089f.setAdapter(this.f32088e);
    }

    public void setHistorySearchViewListener(HistorySearchViewListener aVar) {
        this.f32084a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.niming.weipa.ui.search.view.HistorySearchView2$c */
    /* loaded from: classes2.dex */
    public static class C6359c extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        TextView f32096a;

        public C6359c(View view, final AbstractC6357a aVar) {
            super(view);
            this.f32096a = (TextView) view.findViewById(R.id.tv_tag);
            this.f32096a.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.search.view.HistorySearchView2.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    AbstractC6357a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo7179a(C6359c.this.getAdapterPosition());
                    }
                }
            });
        }

        /* renamed from: a */
        void m7175a(String str) {
            this.f32096a.setText(str);
        }
    }

    /* renamed from: com.niming.weipa.ui.search.view.HistorySearchView2$b */
    /* loaded from: classes2.dex */
    public static class C6358b extends RecyclerView.Adapter<C6359c> {

        /* renamed from: a */
        protected List<String> f32093a;

        /* renamed from: b */
        protected AbstractC6357a f32094b;

        /* renamed from: c */
        protected int f32095c;

        /* renamed from: a */
        public void m7176a(List<String> list) {
            this.f32093a = list;
            notifyDataSetChanged();
        }

        public C6358b(List<String> list, AbstractC6357a aVar, int i) {
            this.f32093a = list;
            this.f32095c = i;
            this.f32094b = aVar;
        }

        /* renamed from: a */
        public C6359c onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C6359c(LayoutInflater.from(viewGroup.getContext()).inflate(this.f32095c, viewGroup, false), this.f32094b);
        }

        /* renamed from: a */
        public void onBindViewHolder(C6359c cVar, int i) {
            cVar.m7175a(this.f32093a.get(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<String> list = this.f32093a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }
    }
}

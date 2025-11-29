package com.niming.weipa.p274ui.discovered.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.SpacingItemDecoration;
import com.blankj.utilcode.util.ObjectUtils;
import com.lili.dwalulu.R;
import com.niming.weipa.model.SeriesType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredTagView */
/* loaded from: classes2.dex */
public class DiscoveredTagView extends RelativeLayout {

    /* renamed from: a */
    DiscoveredTagViewListener f27220a;

    /* renamed from: b */
    private Context f27221b;

    /* renamed from: c */
    private RecyclerView f27222c;

    /* renamed from: d */
    private TextView f27223d;

    /* renamed from: e */
    private List<SeriesType> f27224e;

    /* renamed from: f */
    private ImageView f27225f;

    /* renamed from: g */
    private LinearLayout f27226g;

    /* renamed from: h */
    private ChipsLayoutManager f27227h;

    /* renamed from: i */
    private boolean f27228i;

    /* renamed from: j */
    private C4902b f27229j;

    /* renamed from: k */
    private AbstractC4901a f27230k;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredTagView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4901a {
        /* renamed from: a */
        void mo8637a(int i);
    }

    public List<SeriesType> getDatas() {
        return this.f27224e;
    }

    public void setDatas(List<SeriesType> list) {
        this.f27224e = list;
        m8644a();
    }

    /* renamed from: a */
    private void m8644a() {
        if (ObjectUtils.m27083a((Collection) this.f27224e)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (this.f27224e.size() < 8) {
            this.f27226g.setVisibility(8);
        } else {
            this.f27226g.setVisibility(0);
        }
        this.f27229j.m8634a(this.f27224e, this.f27228i);
    }

    public void setDiscoveredTagViewListener(DiscoveredTagViewListener aVar) {
        this.f27220a = aVar;
    }

    public DiscoveredTagView(Context context) {
        this(context, null);
    }

    public DiscoveredTagView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DiscoveredTagView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27228i = false;
        this.f27230k = new AbstractC4901a() { // from class: com.niming.weipa.ui.discovered.widget.DiscoveredTagView.2
            @Override // com.niming.weipa.p274ui.discovered.widget.DiscoveredTagView.AbstractC4901a
            /* renamed from: a */
            public void mo8637a(int i2) {
                if (DiscoveredTagView.this.f27220a != null) {
                    DiscoveredTagView.this.f27220a.m8632a(((SeriesType) DiscoveredTagView.this.f27224e.get(i2)).getKeysTitle(), i2);
                }
            }
        };
        this.f27221b = context;
        m8641b();
    }

    /* renamed from: b */
    private void m8641b() {
        LayoutInflater.from(this.f27221b).inflate(R.layout.view_discovered_tag, this);
        this.f27222c = (RecyclerView) findViewById(R.id.recycler_view);
        this.f27226g = (LinearLayout) findViewById(R.id.ll_expend);
        this.f27223d = (TextView) findViewById(R.id.tv_expend);
        this.f27225f = (ImageView) findViewById(R.id.iv_expend);
        this.f27223d.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.discovered.widget.DiscoveredTagView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DiscoveredTagView discoveredTagView = DiscoveredTagView.this;
                discoveredTagView.f27228i = !discoveredTagView.f27228i;
                DiscoveredTagView.this.m8639c();
                if (DiscoveredTagView.this.f27220a != null) {
                    DiscoveredTagView.this.f27220a.m8631a(DiscoveredTagView.this.f27228i);
                }
            }
        });
        this.f27227h = ChipsLayoutManager.m28460a(getContext()).m28419a();
        this.f27222c.setLayoutManager(this.f27227h);
        this.f27222c.m32970a(new SpacingItemDecoration(0, 20));
        this.f27229j = new C4902b(new ArrayList(), this.f27230k, R.layout.view_item_discovered_tag);
        this.f27222c.setAdapter(this.f27229j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m8639c() {
        m8644a();
        if (this.f27228i) {
            this.f27223d.setText("收起全部");
            this.f27225f.setRotation(180.0f);
            return;
        }
        this.f27223d.setText("加载更多");
        this.f27225f.setRotation(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredTagView$c */
    /* loaded from: classes2.dex */
    public static class C4903c extends RecyclerView.AbstractC0832u {

        /* renamed from: F */
        TextView f27237F;

        public C4903c(View view, final AbstractC4901a aVar) {
            super(view);
            this.f27237F = (TextView) view.findViewById(R.id.tv_tag);
            this.f27237F.setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.discovered.widget.DiscoveredTagView.c.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    AbstractC4901a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo8637a(C4903c.this.m32579f());
                    }
                }
            });
        }

        /* renamed from: a */
        void m8633a(String str) {
            this.f27237F.setText(str);
        }
    }

    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoveredTagView$b */
    /* loaded from: classes2.dex */
    public static class C4902b extends RecyclerView.AbstractC0805a<C4903c> {

        /* renamed from: a */
        protected List<SeriesType> f27233a;

        /* renamed from: b */
        protected AbstractC4901a f27234b;

        /* renamed from: c */
        protected int f27235c;

        /* renamed from: d */
        protected boolean f27236d;

        /* renamed from: a */
        public void m8634a(List<SeriesType> list, boolean z) {
            this.f27233a = list;
            this.f27236d = z;
            notifyDataSetChanged();
        }

        public C4902b(List<SeriesType> list, AbstractC4901a aVar, int i) {
            this.f27233a = list;
            this.f27235c = i;
            this.f27234b = aVar;
        }

        /* renamed from: a */
        public C4903c onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new C4903c(LayoutInflater.from(viewGroup.getContext()).inflate(this.f27235c, viewGroup, false), this.f27234b);
        }

        /* renamed from: a */
        public void onBindViewHolder(C4903c cVar, int i) {
            cVar.m8633a(this.f27233a.get(i).getKeysTitle());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
        public int getItemCount() {
            if (this.f27236d) {
                List<SeriesType> list = this.f27233a;
                if (list == null) {
                    return 0;
                }
                return list.size();
            }
            List<SeriesType> list2 = this.f27233a;
            if (list2 == null) {
                return 0;
            }
            if (list2.size() >= 8) {
                return 8;
            }
            return this.f27233a.size();
        }
    }
}

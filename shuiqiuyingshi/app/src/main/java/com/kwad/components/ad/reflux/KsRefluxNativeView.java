package com.kwad.components.ad.reflux;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kwad.components.ad.reflux.a;
import com.kwad.components.ad.reward.b.c;
import com.kwad.components.core.widget.b;
import com.kwad.components.model.FeedType;
import com.kwad.sdk.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class KsRefluxNativeView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView f1815a;

    /* renamed from: b  reason: collision with root package name */
    private b f1816b;

    /* loaded from: classes6.dex */
    static class a extends RecyclerView.ViewHolder {
        public a(View view) {
            super(view);
        }

        public final com.kwad.components.ad.reflux.kwai.a a() {
            if (this.itemView instanceof com.kwad.components.ad.reflux.kwai.a) {
                return (com.kwad.components.ad.reflux.kwai.a) this.itemView;
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class b extends RecyclerView.Adapter {

        /* renamed from: a  reason: collision with root package name */
        private Context f1817a;

        /* renamed from: b  reason: collision with root package name */
        private List<com.kwad.components.ad.reflux.a> f1818b = new ArrayList();
        private c c;

        public b(Context context) {
            this.f1817a = context;
        }

        private static void a(List<com.kwad.components.ad.reflux.a> list, List<com.kwad.components.ad.reflux.a> list2) {
            com.kwad.components.ad.reflux.a aVar;
            int i;
            int size = list2.size();
            for (int i2 = 0; i2 < size; i2++) {
                list.add(list2.get(i2));
                if (i2 == size - 1) {
                    aVar = new com.kwad.components.ad.reflux.a(null);
                    i = -2;
                } else {
                    aVar = new com.kwad.components.ad.reflux.a(null);
                    i = -1;
                }
                aVar.b(i);
                list.add(aVar);
            }
        }

        public final void a(c cVar) {
            this.c = cVar;
        }

        public final void a(List<com.kwad.components.ad.reflux.a> list) {
            if (list == null) {
                return;
            }
            this.f1818b.clear();
            a(this.f1818b, list);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f1818b.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final long getItemId(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemViewType(int i) {
            return this.f1818b.get(i).k();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            com.kwad.components.ad.reflux.a aVar = this.f1818b.get(i);
            a aVar2 = (a) viewHolder;
            int itemViewType = aVar2.getItemViewType();
            if (itemViewType == FeedType.FEED_TYPE_UNKNOWN.getType() || itemViewType == FeedType.FEED_TYPE_TEXT_ABOVE.getType() || itemViewType == FeedType.FEED_TYPE_TEXT_LEFT.getType()) {
                if (aVar.i()) {
                    aVar.b();
                    aVar.a(new a.AbstractC0245a() { // from class: com.kwad.components.ad.reflux.KsRefluxNativeView.b.1
                        @Override // com.kwad.components.ad.reflux.a.AbstractC0245a
                        public final void a() {
                            try {
                                b.this.notifyDataSetChanged();
                            } catch (IllegalStateException unused) {
                            }
                        }
                    });
                }
                com.kwad.components.ad.reflux.kwai.a a2 = aVar2.a();
                if (a2 != null) {
                    a2.a(aVar);
                }
            }
            if (viewHolder.itemView instanceof com.kwad.components.ad.reflux.kwai.a) {
                final com.kwad.components.ad.reward.b.b a3 = aVar.a();
                ((com.kwad.components.ad.reflux.kwai.a) viewHolder.itemView).setAdClickListener(new b.a() { // from class: com.kwad.components.ad.reflux.KsRefluxNativeView.b.2
                    @Override // com.kwad.components.core.widget.b.a, com.kwad.components.core.widget.b.AbstractC0299b
                    public final void a() {
                        super.a();
                        if (b.this.c != null) {
                            b.this.c.a(a3);
                        }
                    }

                    @Override // com.kwad.components.core.widget.b.a, com.kwad.components.core.widget.b.AbstractC0299b
                    public final void b() {
                        super.b();
                        if (b.this.c != null) {
                            b.this.c.b(a3);
                        }
                    }
                });
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: onCreateViewHolder */
        public final RecyclerView.ViewHolder mo2368onCreateViewHolder(ViewGroup viewGroup, int i) {
            View cVar;
            int i2;
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
            if (i == FeedType.FEED_TYPE_TEXT_ABOVE.getType()) {
                cVar = new com.kwad.components.ad.reflux.kwai.c(this.f1817a);
            } else if (i == FeedType.FEED_TYPE_TEXT_LEFT.getType()) {
                cVar = new com.kwad.components.ad.reflux.kwai.b(this.f1817a);
            } else {
                if (i == -1) {
                    i2 = R.layout.ksad_reflux_card_divider;
                } else if (i == -2) {
                    i2 = R.layout.ksad_reflux_native_list_footer;
                } else {
                    cVar = new com.kwad.components.ad.reflux.kwai.c(this.f1817a);
                }
                cVar = from.inflate(i2, viewGroup, false);
            }
            cVar.setLayoutParams(layoutParams);
            return new a(cVar);
        }
    }

    public KsRefluxNativeView(Context context) {
        super(context);
        a(context);
    }

    public KsRefluxNativeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public KsRefluxNativeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public KsRefluxNativeView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        a(context);
    }

    private void a(Context context) {
        inflate(context, R.layout.ksad_reflux_native, this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.ksad_reflux_native_list);
        this.f1815a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        b bVar = new b(getContext());
        this.f1816b = bVar;
        bVar.setHasStableIds(true);
        this.f1815a.setAdapter(this.f1816b);
    }

    public final void a(List<com.kwad.components.ad.reflux.a> list) {
        this.f1816b.a(list);
    }

    public void setInnerAdInteractionListener(c cVar) {
        b bVar = this.f1816b;
        if (bVar != null) {
            bVar.a(cVar);
        }
    }
}

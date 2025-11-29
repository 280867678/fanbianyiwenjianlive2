package com.zhihu.matisse.internal.p456ui.adapter;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.entity.C17400b;
import com.zhihu.matisse.internal.entity.C17402c;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.model.C17407a;
import com.zhihu.matisse.internal.p456ui.widget.CheckView;
import com.zhihu.matisse.internal.p456ui.widget.MediaGrid;

/* renamed from: com.zhihu.matisse.internal.ui.adapter.AlbumMediaAdapter */
/* loaded from: classes5.dex */
public class AlbumMediaAdapter extends RecyclerViewCursorAdapter<RecyclerView.ViewHolder> implements MediaGrid.AbstractC17423a {

    /* renamed from: a */
    private static final int f55346a = 1;

    /* renamed from: b */
    private static final int f55347b = 2;

    /* renamed from: c */
    private final C17407a f55348c;

    /* renamed from: d */
    private final Drawable f55349d;

    /* renamed from: e */
    private C17402c f55350e = C17402c.m18420a();

    /* renamed from: f */
    private AbstractC17413b f55351f;

    /* renamed from: g */
    private AbstractC17415d f55352g;

    /* renamed from: h */
    private RecyclerView f55353h;

    /* renamed from: i */
    private int f55354i;

    /* renamed from: com.zhihu.matisse.internal.ui.adapter.AlbumMediaAdapter$b */
    /* loaded from: classes5.dex */
    public interface AbstractC17413b {
        /* renamed from: d */
        void mo18286d();
    }

    /* renamed from: com.zhihu.matisse.internal.ui.adapter.AlbumMediaAdapter$d */
    /* loaded from: classes5.dex */
    public interface AbstractC17415d {
        /* renamed from: a */
        void mo18293a(Album album, Item item, int i);
    }

    /* renamed from: com.zhihu.matisse.internal.ui.adapter.AlbumMediaAdapter$e */
    /* loaded from: classes5.dex */
    public interface AbstractC17416e {
        void capture();
    }

    public AlbumMediaAdapter(Context context, C17407a aVar, RecyclerView recyclerView) {
        super(null);
        this.f55348c = aVar;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{C17369R.attr.c_item_placeholder});
        this.f55349d = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        this.f55353h = recyclerView;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            C17412a aVar = new C17412a(LayoutInflater.from(viewGroup.getContext()).inflate(C17369R.C17373layout.photo_capture_item, viewGroup, false));
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.zhihu.matisse.internal.ui.adapter.AlbumMediaAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (view.getContext() instanceof AbstractC17416e) {
                        ((AbstractC17416e) view.getContext()).capture();
                    }
                }
            });
            return aVar;
        } else if (i == 2) {
            return new C17414c(LayoutInflater.from(viewGroup.getContext()).inflate(C17369R.C17373layout.media_grid_item, viewGroup, false));
        } else {
            return null;
        }
    }

    @Override // com.zhihu.matisse.internal.p456ui.adapter.RecyclerViewCursorAdapter
    /* renamed from: a */
    protected void mo18344a(RecyclerView.ViewHolder viewHolder, Cursor cursor) {
        Drawable.ConstantState constantState;
        if (viewHolder instanceof C17412a) {
            C17412a aVar = (C17412a) viewHolder;
            Drawable[] compoundDrawables = aVar.f55356a.getCompoundDrawables();
            TypedArray obtainStyledAttributes = viewHolder.itemView.getContext().getTheme().obtainStyledAttributes(new int[]{C17369R.attr.c_capture_textColor});
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            for (int i = 0; i < compoundDrawables.length; i++) {
                Drawable drawable = compoundDrawables[i];
                if (!(drawable == null || (constantState = drawable.getConstantState()) == null)) {
                    Drawable mutate = constantState.newDrawable().mutate();
                    mutate.setColorFilter(color, PorterDuff.Mode.SRC_IN);
                    mutate.setBounds(drawable.getBounds());
                    compoundDrawables[i] = mutate;
                }
            }
            aVar.f55356a.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        } else if (viewHolder instanceof C17414c) {
            C17414c cVar = (C17414c) viewHolder;
            Item a = Item.m18428a(cursor);
            cVar.f55357a.m18317a(new MediaGrid.C17424b(m18358a(cVar.f55357a.getContext()), this.f55349d, this.f55350e.f55258f, viewHolder));
            cVar.f55357a.m18318a(a);
            cVar.f55357a.setOnMediaGridClickListener(this);
            m18356a(a, cVar.f55357a);
        }
    }

    /* renamed from: a */
    private void m18356a(Item item, MediaGrid mediaGrid) {
        if (this.f55350e.f55258f) {
            int f = this.f55348c.m18378f(item);
            if (f > 0) {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(f);
            } else if (this.f55348c.m18377g()) {
                mediaGrid.setCheckEnabled(false);
                mediaGrid.setCheckedNum(Integer.MIN_VALUE);
            } else {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(f);
            }
        } else if (this.f55348c.m18384c(item)) {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(true);
        } else if (this.f55348c.m18377g()) {
            mediaGrid.setCheckEnabled(false);
            mediaGrid.setChecked(false);
        } else {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(false);
        }
    }

    @Override // com.zhihu.matisse.internal.p456ui.widget.MediaGrid.AbstractC17423a
    /* renamed from: a */
    public void mo18312a(ImageView imageView, Item item, RecyclerView.ViewHolder viewHolder) {
        AbstractC17415d dVar = this.f55352g;
        if (dVar != null) {
            dVar.mo18293a(null, item, viewHolder.getAdapterPosition());
        }
    }

    @Override // com.zhihu.matisse.internal.p456ui.widget.MediaGrid.AbstractC17423a
    /* renamed from: a */
    public void mo18311a(CheckView checkView, Item item, RecyclerView.ViewHolder viewHolder) {
        if (this.f55350e.f55258f) {
            if (this.f55348c.m18378f(item) != Integer.MIN_VALUE) {
                this.f55348c.m18386b(item);
                m18352e();
            } else if (m18357a(viewHolder.itemView.getContext(), item)) {
                this.f55348c.m18391a(item);
                m18352e();
            }
        } else if (this.f55348c.m18384c(item)) {
            this.f55348c.m18386b(item);
            m18352e();
        } else if (this.f55350e.f55259g <= 1) {
            this.f55348c.m18388b();
            this.f55348c.m18391a(item);
            m18352e();
        } else if (m18357a(viewHolder.itemView.getContext(), item)) {
            this.f55348c.m18391a(item);
            m18352e();
        }
    }

    /* renamed from: e */
    private void m18352e() {
        notifyDataSetChanged();
        AbstractC17413b bVar = this.f55351f;
        if (bVar != null) {
            bVar.mo18286d();
        }
    }

    @Override // com.zhihu.matisse.internal.p456ui.adapter.RecyclerViewCursorAdapter
    /* renamed from: a */
    public int mo18346a(int i, Cursor cursor) {
        return Item.m18428a(cursor).m18427b() ? 1 : 2;
    }

    /* renamed from: a */
    private boolean m18357a(Context context, Item item) {
        C17400b d = this.f55348c.m18382d(item);
        C17400b.m18421a(context, d);
        return d == null;
    }

    /* renamed from: a */
    public void m18355a(AbstractC17413b bVar) {
        this.f55351f = bVar;
    }

    /* renamed from: a */
    public void m18359a() {
        this.f55351f = null;
    }

    public void registerOnMediaClickListener(AbstractC17415d dVar) {
        this.f55352g = dVar;
    }

    /* renamed from: b */
    public void m18354b() {
        this.f55352g = null;
    }

    /* renamed from: c */
    public void m18353c() {
        GridLayoutManager gridLayoutManager = (GridLayoutManager) this.f55353h.getLayoutManager();
        int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
        if (!(findFirstVisibleItemPosition == -1 || findLastVisibleItemPosition == -1)) {
            Cursor d = m18342d();
            for (int i = findFirstVisibleItemPosition; i <= findLastVisibleItemPosition; i++) {
                RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.f55353h.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
                if ((findViewHolderForAdapterPosition instanceof C17414c) && d.moveToPosition(i)) {
                    m18356a(Item.m18428a(d), ((C17414c) findViewHolderForAdapterPosition).f55357a);
                }
            }
        }
    }

    /* renamed from: a */
    private int m18358a(Context context) {
        if (this.f55354i == 0) {
            int spanCount = ((GridLayoutManager) this.f55353h.getLayoutManager()).getSpanCount();
            this.f55354i = (context.getResources().getDisplayMetrics().widthPixels - (context.getResources().getDimensionPixelSize(C17369R.dimen.media_grid_spacing) * (spanCount - 1))) / spanCount;
            this.f55354i = (int) (this.f55354i * this.f55350e.f55267o);
        }
        return this.f55354i;
    }

    /* renamed from: com.zhihu.matisse.internal.ui.adapter.AlbumMediaAdapter$c */
    /* loaded from: classes5.dex */
    private static class C17414c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        private MediaGrid f55357a;

        C17414c(View view) {
            super(view);
            this.f55357a = (MediaGrid) view;
        }
    }

    /* renamed from: com.zhihu.matisse.internal.ui.adapter.AlbumMediaAdapter$a */
    /* loaded from: classes5.dex */
    private static class C17412a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        private TextView f55356a;

        C17412a(View view) {
            super(view);
            this.f55356a = (TextView) view.findViewById(C17369R.C17372id.hint);
        }
    }
}

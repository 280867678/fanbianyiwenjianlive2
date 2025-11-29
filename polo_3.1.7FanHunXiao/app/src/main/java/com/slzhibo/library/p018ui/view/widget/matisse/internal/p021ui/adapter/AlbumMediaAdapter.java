package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.slzhibo.library.R$attr;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.widget.matisse.MimeType;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget.CheckView;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget.MediaGrid;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p407a.IncapableCause;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p407a.SelectionSpec;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p408b.SelectedItemCollection;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter */
/* loaded from: classes2.dex */
public class AlbumMediaAdapter extends RecyclerViewCursorAdapter<RecyclerView.ViewHolder> implements MediaGrid.AbstractC2935a {

    /* renamed from: c */
    public final SelectedItemCollection f8930c;

    /* renamed from: d */
    public final Drawable f8931d;

    /* renamed from: e */
    public SelectionSpec f8932e = SelectionSpec.m2024g();

    /* renamed from: f */
    public AbstractC2929c f8933f;

    /* renamed from: g */
    public AbstractC2931e f8934g;

    /* renamed from: h */
    public RecyclerView f8935h;

    /* renamed from: i */
    public int f8936i;

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter$a */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC2927a implements View.OnClickListener {
        public View$OnClickListenerC2927a(AlbumMediaAdapter albumMediaAdapter) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getContext() instanceof AbstractC2932f) {
                ((AbstractC2932f) view.getContext()).mo13710y();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter$b */
    /* loaded from: classes2.dex */
    public static class C2928b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f8937a;

        public C2928b(View view) {
            super(view);
            this.f8937a = (TextView) view.findViewById(R$id.hint);
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter$c */
    /* loaded from: classes2.dex */
    public interface AbstractC2929c {
        /* renamed from: K */
        void mo13719K();
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter$d */
    /* loaded from: classes2.dex */
    public static class C2930d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public MediaGrid f8938a;

        public C2930d(View view) {
            super(view);
            this.f8938a = (MediaGrid) view;
        }
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter$e */
    /* loaded from: classes2.dex */
    public interface AbstractC2931e {
        /* renamed from: a */
        void mo13717a(Album album, Item item, int i);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.AlbumMediaAdapter$f */
    /* loaded from: classes2.dex */
    public interface AbstractC2932f {
        /* renamed from: y */
        void mo13710y();
    }

    public AlbumMediaAdapter(Context context, SelectedItemCollection aVar, RecyclerView recyclerView) {
        super(null);
        this.f8930c = aVar;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R$attr.fq_item_placeholder});
        this.f8931d = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        this.f8935h = recyclerView;
    }

    /* renamed from: b */
    public static boolean m13747b(Context context, Item item) {
        if (context == null) {
            return false;
        }
        ContentResolver contentResolver = context.getContentResolver();
        for (MimeType mimeType : SelectionSpec.m2024g().f19706a) {
            if (mimeType.checkType(contentResolver, item.m13796n())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter.RecyclerViewCursorAdapter
    /* renamed from: a */
    public void mo13739a(RecyclerView.ViewHolder viewHolder, Cursor cursor) {
        Drawable.ConstantState constantState;
        if (viewHolder instanceof C2928b) {
            C2928b bVar = (C2928b) viewHolder;
            Drawable[] compoundDrawables = bVar.f8937a.getCompoundDrawables();
            TypedArray obtainStyledAttributes = viewHolder.itemView.getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.fq_capture_textColor});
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
            bVar.f8937a.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        } else if (viewHolder instanceof C2930d) {
            C2930d dVar = (C2930d) viewHolder;
            Item a = Item.m13797a(cursor);
            dVar.f8938a.m13728a(new MediaGrid.C2936b(m13751a(dVar.f8938a.getContext()), this.f8931d, this.f8932e.f19711f, viewHolder));
            dVar.f8938a.m13729a(a);
            dVar.f8938a.setOnMediaGridClickListener(this);
            m13749a(a, dVar.f8938a);
        }
    }

    @Override // android.support.p004v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            C2928b bVar = new C2928b(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.fq_matisse_photo_capture_item, viewGroup, false));
            bVar.itemView.setOnClickListener(new View$OnClickListenerC2927a(this));
            return bVar;
        } else if (i == 2) {
            return new C2930d(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.fq_matisse_media_grid_item, viewGroup, false));
        } else {
            return null;
        }
    }

    public void registerOnMediaClickListener(AbstractC2931e eVar) {
        this.f8934g = eVar;
    }

    /* renamed from: a */
    public final void m13749a(Item item, MediaGrid mediaGrid) {
        if (this.f8932e.f19711f) {
            int b = this.f8930c.m2016b(item);
            if (b > 0) {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(b);
            } else if (this.f8930c.m2007g()) {
                mediaGrid.setCheckEnabled(false);
                mediaGrid.setCheckedNum(Integer.MIN_VALUE);
            } else {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(b);
            }
        } else if (this.f8930c.m2012d(item)) {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(true);
        } else if (this.f8930c.m2007g()) {
            mediaGrid.setCheckEnabled(false);
            mediaGrid.setChecked(false);
        } else {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(false);
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget.MediaGrid.AbstractC2935a
    /* renamed from: a */
    public void mo13724a(ImageView imageView, Item item, RecyclerView.ViewHolder viewHolder) {
        if (m13747b(viewHolder.itemView.getContext(), item)) {
            AbstractC2931e eVar = this.f8934g;
            if (eVar != null) {
                eVar.mo13717a(null, item, viewHolder.getAdapterPosition());
                return;
            }
            return;
        }
        Toast.makeText(viewHolder.itemView.getContext(), "不支持该文件格式", 0).show();
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget.MediaGrid.AbstractC2935a
    /* renamed from: a */
    public void mo13723a(CheckView checkView, Item item, RecyclerView.ViewHolder viewHolder) {
        if (this.f8932e.f19711f) {
            if (this.f8930c.m2016b(item) != Integer.MIN_VALUE) {
                this.f8930c.m2010e(item);
                m13752a();
            } else if (m13750a(viewHolder.itemView.getContext(), item)) {
                this.f8930c.m2020a(item);
                m13752a();
            }
        } else if (this.f8930c.m2012d(item)) {
            this.f8930c.m2010e(item);
            m13752a();
        } else if (m13750a(viewHolder.itemView.getContext(), item)) {
            this.f8930c.m2020a(item);
            m13752a();
        }
    }

    /* renamed from: a */
    public final void m13752a() {
        notifyDataSetChanged();
        AbstractC2929c cVar = this.f8933f;
        if (cVar != null) {
            cVar.mo13719K();
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter.RecyclerViewCursorAdapter
    /* renamed from: a */
    public int mo13741a(int i, Cursor cursor) {
        return Item.m13797a(cursor).m13795o() ? 1 : 2;
    }

    /* renamed from: a */
    public final boolean m13750a(Context context, Item item) {
        IncapableCause c = this.f8930c.m2014c(item);
        IncapableCause.m2031a(context, c);
        return c == null;
    }

    /* renamed from: a */
    public void m13748a(AbstractC2929c cVar) {
        this.f8933f = cVar;
    }

    /* renamed from: a */
    public final int m13751a(Context context) {
        if (this.f8936i == 0) {
            int spanCount = ((GridLayoutManager) this.f8935h.getLayoutManager()).getSpanCount();
            this.f8936i = (context.getResources().getDisplayMetrics().widthPixels - (context.getResources().getDimensionPixelSize(R$dimen.fq_matisse_media_grid_spacing) * (spanCount - 1))) / spanCount;
            this.f8936i = (int) (this.f8936i * this.f8932e.f19720o);
        }
        return this.f8936i;
    }
}

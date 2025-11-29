package com.zhihu.matisse.internal.p456ui;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.entity.C17402c;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.model.AlbumMediaCollection;
import com.zhihu.matisse.internal.model.C17407a;
import com.zhihu.matisse.internal.p455a.C17396h;
import com.zhihu.matisse.internal.p456ui.adapter.AlbumMediaAdapter;
import com.zhihu.matisse.internal.p456ui.widget.MediaGridInset;

/* renamed from: com.zhihu.matisse.internal.ui.MediaSelectionFragment */
/* loaded from: classes5.dex */
public class MediaSelectionFragment extends Fragment implements AlbumMediaCollection.AbstractC17406a, AlbumMediaAdapter.AbstractC17413b, AlbumMediaAdapter.AbstractC17415d {

    /* renamed from: a */
    public static final String f55336a = "extra_album";

    /* renamed from: b */
    private final AlbumMediaCollection f55337b = new AlbumMediaCollection();

    /* renamed from: c */
    private RecyclerView f55338c;

    /* renamed from: d */
    private AlbumMediaAdapter f55339d;

    /* renamed from: e */
    private AbstractC17409a f55340e;

    /* renamed from: f */
    private AlbumMediaAdapter.AbstractC17413b f55341f;

    /* renamed from: g */
    private AlbumMediaAdapter.AbstractC17415d f55342g;

    /* renamed from: com.zhihu.matisse.internal.ui.MediaSelectionFragment$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17409a {
        /* renamed from: b */
        C17407a mo18289b();
    }

    /* renamed from: a */
    public static MediaSelectionFragment m18364a(Album album) {
        MediaSelectionFragment mediaSelectionFragment = new MediaSelectionFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("extra_album", album);
        mediaSelectionFragment.setArguments(bundle);
        return mediaSelectionFragment;
    }

    @Override // android.support.p019v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof AbstractC17409a) {
            this.f55340e = (AbstractC17409a) context;
            if (context instanceof AlbumMediaAdapter.AbstractC17413b) {
                this.f55341f = (AlbumMediaAdapter.AbstractC17413b) context;
            }
            if (context instanceof AlbumMediaAdapter.AbstractC17415d) {
                this.f55342g = (AlbumMediaAdapter.AbstractC17415d) context;
                return;
            }
            return;
        }
        throw new IllegalStateException("Context must implement SelectionProvider.");
    }

    @Override // android.support.p019v4.app.Fragment
    @AbstractC0209ag
    public View onCreateView(LayoutInflater layoutInflater, @AbstractC0209ag ViewGroup viewGroup, @AbstractC0209ag Bundle bundle) {
        return layoutInflater.inflate(C17369R.C17373layout.fragment_media_selection, viewGroup, false);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onViewCreated(View view, @AbstractC0209ag Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f55338c = (RecyclerView) view.findViewById(C17369R.C17372id.recyclerview);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityCreated(@AbstractC0209ag Bundle bundle) {
        int i;
        super.onActivityCreated(bundle);
        Album album = (Album) getArguments().getParcelable("extra_album");
        this.f55339d = new AlbumMediaAdapter(getContext(), this.f55340e.mo18289b(), this.f55338c);
        this.f55339d.m18355a(this);
        this.f55339d.registerOnMediaClickListener(this);
        this.f55338c.setHasFixedSize(true);
        C17402c a = C17402c.m18420a();
        if (a.f55266n > 0) {
            i = C17396h.m18441a(getContext(), a.f55266n);
        } else {
            i = a.f55265m;
        }
        this.f55338c.setLayoutManager(new GridLayoutManager(getContext(), i));
        this.f55338c.addItemDecoration(new MediaGridInset(i, getResources().getDimensionPixelSize(C17369R.dimen.media_grid_spacing), false));
        this.f55338c.setAdapter(this.f55339d);
        this.f55337b.m18397a(getActivity(), this);
        this.f55337b.m18394a(album, a.f55263k);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f55337b.m18398a();
    }

    /* renamed from: b */
    public void m18363b() {
        this.f55339d.notifyDataSetChanged();
    }

    /* renamed from: c */
    public void m18362c() {
        this.f55339d.m18353c();
    }

    @Override // com.zhihu.matisse.internal.model.AlbumMediaCollection.AbstractC17406a
    /* renamed from: a */
    public void mo18365a(Cursor cursor) {
        this.f55339d.m18345a(cursor);
    }

    @Override // com.zhihu.matisse.internal.model.AlbumMediaCollection.AbstractC17406a
    /* renamed from: a */
    public void mo18366a() {
        this.f55339d.m18345a((Cursor) null);
    }

    @Override // com.zhihu.matisse.internal.p456ui.adapter.AlbumMediaAdapter.AbstractC17413b
    /* renamed from: d */
    public void mo18286d() {
        AlbumMediaAdapter.AbstractC17413b bVar = this.f55341f;
        if (bVar != null) {
            bVar.mo18286d();
        }
    }

    @Override // com.zhihu.matisse.internal.p456ui.adapter.AlbumMediaAdapter.AbstractC17415d
    /* renamed from: a */
    public void mo18293a(Album album, Item item, int i) {
        AlbumMediaAdapter.AbstractC17415d dVar = this.f55342g;
        if (dVar != null) {
            dVar.mo18293a((Album) getArguments().getParcelable("extra_album"), item, i);
        }
    }
}

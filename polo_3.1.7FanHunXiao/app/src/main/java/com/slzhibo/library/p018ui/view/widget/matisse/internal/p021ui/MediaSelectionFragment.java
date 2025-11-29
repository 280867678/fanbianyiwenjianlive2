package com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.support.p001v4.app.Fragment;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.entity.Album;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.model.AlbumMediaCollection;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter.AlbumMediaAdapter;
import com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.widget.MediaGridInset;
import java.util.ArrayList;
import java.util.HashSet;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p407a.SelectionSpec;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p408b.SelectedItemCollection;
import p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p412d.UIUtils;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.MediaSelectionFragment */
/* loaded from: classes2.dex */
public class MediaSelectionFragment extends Fragment implements AlbumMediaCollection.AbstractC2921a, AlbumMediaAdapter.AbstractC2929c, AlbumMediaAdapter.AbstractC2931e {

    /* renamed from: b */
    public final AlbumMediaCollection f8920b = new AlbumMediaCollection();

    /* renamed from: c */
    public RecyclerView f8921c;

    /* renamed from: d */
    public AlbumMediaAdapter f8922d;

    /* renamed from: e */
    public AbstractC2924a f8923e;

    /* renamed from: f */
    public AlbumMediaAdapter.AbstractC2929c f8924f;

    /* renamed from: g */
    public AlbumMediaAdapter.AbstractC2931e f8925g;

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.MediaSelectionFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2924a {
        /* renamed from: s */
        SelectedItemCollection mo13711s();
    }

    public MediaSelectionFragment() {
        new Handler();
        new ArrayList();
        new HashSet();
    }

    /* renamed from: a */
    public static MediaSelectionFragment m13758a(Album album) {
        MediaSelectionFragment mediaSelectionFragment = new MediaSelectionFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("extra_album", album);
        mediaSelectionFragment.setArguments(bundle);
        return mediaSelectionFragment;
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter.AlbumMediaAdapter.AbstractC2929c
    /* renamed from: K */
    public void mo13719K() {
        AlbumMediaAdapter.AbstractC2929c cVar = this.f8924f;
        if (cVar != null) {
            cVar.mo13719K();
        }
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.model.AlbumMediaCollection.AbstractC2921a
    /* renamed from: S */
    public void mo13760S() {
        this.f8922d.m13738b(null);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        int i;
        super.onActivityCreated(bundle);
        Album album = (Album) getArguments().getParcelable("extra_album");
        this.f8922d = new AlbumMediaAdapter(getContext(), this.f8923e.mo13711s(), this.f8921c);
        this.f8922d.m13748a(this);
        this.f8922d.registerOnMediaClickListener(this);
        this.f8921c.setHasFixedSize(true);
        SelectionSpec g = SelectionSpec.m2024g();
        if (g.f19719n > 0) {
            i = UIUtils.m1975a(getContext(), g.f19719n);
        } else {
            i = g.f19718m;
        }
        this.f8921c.setLayoutManager(new GridLayoutManager(getContext(), i));
        this.f8921c.addItemDecoration(new MediaGridInset(i, getResources().getDimensionPixelSize(R$dimen.fq_matisse_media_grid_spacing), false));
        this.f8921c.setAdapter(this.f8922d);
        this.f8920b.m13774a(getActivity(), this);
        this.f8920b.m13771a(album, g.f19716k);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof AbstractC2924a) {
            this.f8923e = (AbstractC2924a) context;
            if (context instanceof AlbumMediaAdapter.AbstractC2929c) {
                this.f8924f = (AlbumMediaAdapter.AbstractC2929c) context;
            }
            if (context instanceof AlbumMediaAdapter.AbstractC2931e) {
                this.f8925g = (AlbumMediaAdapter.AbstractC2931e) context;
                return;
            }
            return;
        }
        throw new IllegalStateException("Context must implement SelectionProvider.");
    }

    @Override // android.support.p001v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R$layout.fq_matisse_fragment_media_selection, viewGroup, false);
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f8920b.m13775a();
    }

    @Override // android.support.p001v4.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f8921c = (RecyclerView) view.findViewById(R$id.recyclerview);
    }

    /* renamed from: q */
    public void m13757q() {
        this.f8922d.notifyDataSetChanged();
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.model.AlbumMediaCollection.AbstractC2921a
    /* renamed from: a */
    public void mo13759a(Cursor cursor) {
        this.f8922d.m13738b(cursor);
    }

    @Override // com.slzhibo.library.p018ui.view.widget.matisse.internal.p021ui.adapter.AlbumMediaAdapter.AbstractC2931e
    /* renamed from: a */
    public void mo13717a(Album album, Item item, int i) {
        AlbumMediaAdapter.AbstractC2931e eVar = this.f8925g;
        if (eVar != null) {
            eVar.mo13717a((Album) getArguments().getParcelable("extra_album"), item, i);
        }
    }
}

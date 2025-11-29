package com.bilibili.boxing_impl.p129a;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bilibili.boxing.BoxingMediaLoader;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing_impl.C1612R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.a.a */
/* loaded from: classes.dex */
public class BoxingAlbumAdapter extends RecyclerView.AbstractC0805a implements View.OnClickListener {

    /* renamed from: a */
    private static final String f10574a = "?";

    /* renamed from: b */
    private int f10575b;

    /* renamed from: d */
    private LayoutInflater f10577d;

    /* renamed from: e */
    private AbstractC1618b f10578e;

    /* renamed from: c */
    private List<AlbumEntity> f10576c = new ArrayList();

    /* renamed from: f */
    private int f10579f = BoxingManager.m28020a().m28016b().m27973l();

    /* compiled from: BoxingAlbumAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC1618b {
        /* renamed from: a */
        void mo27713a(View view, int i);
    }

    public BoxingAlbumAdapter(Context context) {
        this.f10576c.add(AlbumEntity.m27951a());
        this.f10577d = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public void m27816a(AbstractC1618b bVar) {
        this.f10578e = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public RecyclerView.AbstractC0832u onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1617a(this.f10577d.inflate(C1612R.C1615layout.layout_boxing_album_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public void onBindViewHolder(RecyclerView.AbstractC0832u uVar, int i) {
        C1617a aVar = (C1617a) uVar;
        aVar.f10580F.setImageResource(this.f10579f);
        int f = uVar.m32579f();
        AlbumEntity albumEntity = this.f10576c.get(f);
        int i2 = 8;
        if (albumEntity == null || !albumEntity.m27950b()) {
            aVar.f10581G.setText(f10574a);
            aVar.f10582H.setVisibility(8);
            return;
        }
        aVar.f10581G.setText(TextUtils.isEmpty(albumEntity.f10508e) ? aVar.f10581G.getContext().getString(C1612R.string.boxing_default_album_name) : albumEntity.f10508e);
        ImageMedia imageMedia = (ImageMedia) albumEntity.f10509f.get(0);
        if (imageMedia != null) {
            BoxingMediaLoader.m28029a().m28028a(aVar.f10580F, imageMedia.m27944d(), 50, 50);
            aVar.f10580F.setTag(C1612R.string.boxing_app_name, imageMedia.m27944d());
        }
        aVar.f10583I.setTag(Integer.valueOf(f));
        aVar.f10583I.setOnClickListener(this);
        ImageView imageView = aVar.f10584J;
        if (albumEntity.f10506c) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        aVar.f10582H.setText(aVar.f10582H.getResources().getString(C1612R.string.boxing_album_images_fmt, Integer.valueOf(albumEntity.f10505b)));
    }

    /* renamed from: a */
    public void m27815a(List<AlbumEntity> list) {
        this.f10576c.clear();
        this.f10576c.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public List<AlbumEntity> m27818a() {
        return this.f10576c;
    }

    /* renamed from: b */
    public int m27814b() {
        return this.f10575b;
    }

    /* renamed from: a */
    public void m27817a(int i) {
        this.f10575b = i;
    }

    /* renamed from: c */
    public AlbumEntity m27813c() {
        List<AlbumEntity> list = this.f10576c;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f10576c.get(this.f10575b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemCount() {
        List<AlbumEntity> list = this.f10576c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC1618b bVar;
        if (view.getId() == C1612R.C1614id.album_layout && (bVar = this.f10578e) != null) {
            bVar.mo27713a(view, ((Integer) view.getTag()).intValue());
        }
    }

    /* compiled from: BoxingAlbumAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.a$a */
    /* loaded from: classes.dex */
    private static class C1617a extends RecyclerView.AbstractC0832u {

        /* renamed from: F */
        ImageView f10580F;

        /* renamed from: G */
        TextView f10581G;

        /* renamed from: H */
        TextView f10582H;

        /* renamed from: I */
        View f10583I;

        /* renamed from: J */
        ImageView f10584J;

        C1617a(View view) {
            super(view);
            this.f10580F = (ImageView) view.findViewById(C1612R.C1614id.album_thumbnail);
            this.f10581G = (TextView) view.findViewById(C1612R.C1614id.album_name);
            this.f10582H = (TextView) view.findViewById(C1612R.C1614id.album_size);
            this.f10583I = view.findViewById(C1612R.C1614id.album_layout);
            this.f10584J = (ImageView) view.findViewById(C1612R.C1614id.album_checked);
        }
    }
}

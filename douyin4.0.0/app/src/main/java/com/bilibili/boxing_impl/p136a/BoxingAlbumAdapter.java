package com.bilibili.boxing_impl.p136a;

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
import com.bilibili.boxing_impl.C1824R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.a.a */
/* loaded from: classes.dex */
public class BoxingAlbumAdapter extends RecyclerView.Adapter implements View.OnClickListener {

    /* renamed from: a */
    private static final String f12092a = "?";

    /* renamed from: b */
    private int f12093b;

    /* renamed from: d */
    private LayoutInflater f12095d;

    /* renamed from: e */
    private AbstractC1830b f12096e;

    /* renamed from: c */
    private List<AlbumEntity> f12094c = new ArrayList();

    /* renamed from: f */
    private int f12097f = BoxingManager.m31870a().m31866b().m31819n();

    /* compiled from: BoxingAlbumAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC1830b {
        /* renamed from: a */
        void mo31592a(View view, int i);
    }

    public BoxingAlbumAdapter(Context context) {
        this.f12094c.add(AlbumEntity.m31797a());
        this.f12095d = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public void m31695a(AbstractC1830b bVar) {
        this.f12096e = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.AbstractC0959t onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1829a(this.f12095d.inflate(C1824R.C1827layout.layout_boxing_album_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.AbstractC0959t tVar, int i) {
        C1829a aVar = (C1829a) tVar;
        aVar.f12098a.setImageResource(this.f12097f);
        int adapterPosition = tVar.getAdapterPosition();
        AlbumEntity albumEntity = this.f12094c.get(adapterPosition);
        int i2 = 8;
        if (albumEntity == null || !albumEntity.m31796b()) {
            aVar.f12099b.setText(f12092a);
            aVar.f12100c.setVisibility(8);
            return;
        }
        aVar.f12099b.setText(TextUtils.isEmpty(albumEntity.f12040e) ? aVar.f12099b.getContext().getString(C1824R.string.boxing_default_album_name) : albumEntity.f12040e);
        ImageMedia imageMedia = (ImageMedia) albumEntity.f12041f.get(0);
        if (imageMedia != null) {
            BoxingMediaLoader.m31879a().m31878a(aVar.f12098a, imageMedia.getPath(), 50, 50);
            aVar.f12098a.setTag(C1824R.string.boxing_app_name, imageMedia.getPath());
        }
        aVar.f12101d.setTag(Integer.valueOf(adapterPosition));
        aVar.f12101d.setOnClickListener(this);
        ImageView imageView = aVar.f12102e;
        if (albumEntity.f12038c) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        aVar.f12100c.setText(aVar.f12100c.getResources().getString(C1824R.string.boxing_album_images_fmt, Integer.valueOf(albumEntity.f12037b)));
    }

    /* renamed from: a */
    public void m31694a(List<AlbumEntity> list) {
        this.f12094c.clear();
        this.f12094c.addAll(list);
        notifyDataSetChanged();
    }

    /* renamed from: a */
    public List<AlbumEntity> m31697a() {
        return this.f12094c;
    }

    /* renamed from: b */
    public int m31693b() {
        return this.f12093b;
    }

    /* renamed from: a */
    public void m31696a(int i) {
        this.f12093b = i;
    }

    /* renamed from: c */
    public AlbumEntity m31692c() {
        List<AlbumEntity> list = this.f12094c;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f12094c.get(this.f12093b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<AlbumEntity> list = this.f12094c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC1830b bVar;
        if (view.getId() == C1824R.C1826id.album_layout && (bVar = this.f12096e) != null) {
            bVar.mo31592a(view, ((Integer) view.getTag()).intValue());
        }
    }

    /* compiled from: BoxingAlbumAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.a$a */
    /* loaded from: classes.dex */
    private static class C1829a extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        ImageView f12098a;

        /* renamed from: b */
        TextView f12099b;

        /* renamed from: c */
        TextView f12100c;

        /* renamed from: d */
        View f12101d;

        /* renamed from: e */
        ImageView f12102e;

        C1829a(View view) {
            super(view);
            this.f12098a = (ImageView) view.findViewById(C1824R.C1826id.album_thumbnail);
            this.f12099b = (TextView) view.findViewById(C1824R.C1826id.album_name);
            this.f12100c = (TextView) view.findViewById(C1824R.C1826id.album_size);
            this.f12101d = view.findViewById(C1824R.C1826id.album_layout);
            this.f12102e = (ImageView) view.findViewById(C1824R.C1826id.album_checked);
        }
    }
}

package com.bilibili.boxing_impl.d;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bilibili.boxing.d;
import com.bilibili.boxing.model.entity.AlbumEntity;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing_impl.R;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BoxingAlbumAdapter.java */
/* loaded from: classes.dex */
public class a extends RecyclerView.Adapter implements View.OnClickListener {
    private static final String t0 = "?";
    private int o0;
    private LayoutInflater q0;
    private b r0;
    private List<AlbumEntity> p0 = new ArrayList();
    private int s0 = com.bilibili.boxing.g.b.b().a().a();

    /* compiled from: BoxingAlbumAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0129a extends RecyclerView.a0 {

        /* renamed from: a  reason: collision with root package name */
        ImageView f3408a;

        /* renamed from: b  reason: collision with root package name */
        TextView f3409b;

        /* renamed from: c  reason: collision with root package name */
        TextView f3410c;

        /* renamed from: d  reason: collision with root package name */
        View f3411d;
        ImageView e;

        C0129a(View view) {
            super(view);
            this.f3408a = (ImageView) view.findViewById(R.id.album_thumbnail);
            this.f3409b = (TextView) view.findViewById(R.id.album_name);
            this.f3410c = (TextView) view.findViewById(R.id.album_size);
            this.f3411d = view.findViewById(R.id.album_layout);
            this.e = (ImageView) view.findViewById(R.id.album_checked);
        }
    }

    /* compiled from: BoxingAlbumAdapter.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(View view, int i);
    }

    public a(Context context) {
        this.p0.add(AlbumEntity.b());
        this.q0 = LayoutInflater.from(context);
    }

    public void a(b bVar) {
        this.r0 = bVar;
    }

    public List<AlbumEntity> d() {
        return this.p0;
    }

    public AlbumEntity e() {
        List<AlbumEntity> list = this.p0;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.p0.get(this.o0);
    }

    public int f() {
        return this.o0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<AlbumEntity> list = this.p0;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        C0129a aVar = (C0129a) a0Var;
        aVar.f3408a.setImageResource(this.s0);
        int adapterPosition = a0Var.getAdapterPosition();
        AlbumEntity albumEntity = this.p0.get(adapterPosition);
        int i2 = 8;
        if (albumEntity == null || !albumEntity.a()) {
            aVar.f3409b.setText(t0);
            aVar.f3410c.setVisibility(8);
            return;
        }
        aVar.f3409b.setText(TextUtils.isEmpty(albumEntity.r0) ? aVar.f3409b.getContext().getString(R.string.boxing_default_album_name) : albumEntity.r0);
        ImageMedia imageMedia = (ImageMedia) albumEntity.s0.get(0);
        if (imageMedia != null) {
            d.c().a(aVar.f3408a, imageMedia.getPath(), 50, 50);
            aVar.f3408a.setTag(R.string.boxing_app_name, imageMedia.getPath());
        }
        aVar.f3411d.setTag(Integer.valueOf(adapterPosition));
        aVar.f3411d.setOnClickListener(this);
        ImageView imageView = aVar.e;
        if (albumEntity.p0) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        TextView textView = aVar.f3410c;
        textView.setText(textView.getResources().getString(R.string.boxing_album_images_fmt, Integer.valueOf(albumEntity.o0)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        if (view.getId() == R.id.album_layout && (bVar = this.r0) != null) {
            bVar.a(view, ((Integer) view.getTag()).intValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C0129a(this.q0.inflate(R.layout.layout_boxing_album_item, viewGroup, false));
    }

    public void a(List<AlbumEntity> list) {
        this.p0.clear();
        this.p0.addAll(list);
        notifyDataSetChanged();
    }

    public void a(int i) {
        this.o0 = i;
    }
}

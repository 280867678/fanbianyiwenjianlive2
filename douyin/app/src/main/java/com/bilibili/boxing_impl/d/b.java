package com.bilibili.boxing_impl.d;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing_impl.R;
import com.bilibili.boxing_impl.view.MediaItemLayout;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BoxingMediaAdapter.java */
/* loaded from: classes.dex */
public class b extends RecyclerView.Adapter {
    private static final int l = 0;
    private static final int m = 1;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3413b;
    private LayoutInflater e;
    private View.OnClickListener g;
    private View.OnClickListener h;
    private d i;
    private e j;
    private int k;

    /* renamed from: c  reason: collision with root package name */
    private List<BaseMedia> f3414c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private List<BaseMedia> f3415d = new ArrayList(9);
    private BoxingConfig f = com.bilibili.boxing.g.b.b().a();

    /* renamed from: a  reason: collision with root package name */
    private int f3412a = this.f.o() ? 1 : 0;

    /* compiled from: BoxingMediaAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.d.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0130b extends RecyclerView.a0 {

        /* renamed from: a  reason: collision with root package name */
        View f3416a;

        /* renamed from: b  reason: collision with root package name */
        ImageView f3417b;

        C0130b(View view) {
            super(view);
            this.f3416a = view.findViewById(R.id.camera_layout);
            this.f3417b = (ImageView) view.findViewById(R.id.camera_img);
        }
    }

    /* compiled from: BoxingMediaAdapter.java */
    /* loaded from: classes.dex */
    private static class c extends RecyclerView.a0 {

        /* renamed from: a  reason: collision with root package name */
        MediaItemLayout f3418a;

        /* renamed from: b  reason: collision with root package name */
        View f3419b;

        c(View view) {
            super(view);
            this.f3418a = (MediaItemLayout) view.findViewById(R.id.media_layout);
            this.f3419b = view.findViewById(R.id.media_item_check);
        }
    }

    /* compiled from: BoxingMediaAdapter.java */
    /* loaded from: classes.dex */
    private class d implements View.OnClickListener {
        private d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MediaItemLayout mediaItemLayout = (MediaItemLayout) view.getTag(R.id.media_layout);
            BaseMedia baseMedia = (BaseMedia) view.getTag();
            if (b.this.f.h() == BoxingConfig.Mode.MULTI_IMG && b.this.j != null) {
                b.this.j.a(mediaItemLayout, baseMedia);
            }
        }
    }

    /* compiled from: BoxingMediaAdapter.java */
    /* loaded from: classes.dex */
    public interface e {
        void a(View view, BaseMedia baseMedia);
    }

    public b(Context context) {
        this.e = LayoutInflater.from(context);
        this.f3413b = this.f.h() == BoxingConfig.Mode.MULTI_IMG;
        this.i = new d();
        this.k = this.f.f();
    }

    public void d() {
        int size = this.f3414c.size();
        this.f3414c.clear();
        notifyItemRangeRemoved(0, size);
    }

    public List<BaseMedia> e() {
        return this.f3414c;
    }

    public List<BaseMedia> f() {
        return this.f3415d;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f3414c.size() + this.f3412a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return (i != 0 || !this.f.o()) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        if (a0Var instanceof C0130b) {
            C0130b bVar = (C0130b) a0Var;
            bVar.f3416a.setOnClickListener(this.g);
            bVar.f3417b.setImageResource(com.bilibili.boxing_impl.a.a());
            return;
        }
        int i2 = i - this.f3412a;
        BaseMedia baseMedia = this.f3414c.get(i2);
        c cVar = (c) a0Var;
        cVar.f3418a.setImageRes(this.k);
        cVar.f3418a.setTag(baseMedia);
        cVar.f3418a.setOnClickListener(this.h);
        cVar.f3418a.setTag(R.id.media_item_check, Integer.valueOf(i2));
        cVar.f3418a.setMedia(baseMedia);
        cVar.f3419b.setVisibility(this.f3413b ? 0 : 8);
        if (this.f3413b && (baseMedia instanceof ImageMedia)) {
            cVar.f3418a.setChecked(((ImageMedia) baseMedia).isSelected());
            cVar.f3419b.setTag(R.id.media_layout, cVar.f3418a);
            cVar.f3419b.setTag(baseMedia);
            cVar.f3419b.setOnClickListener(this.i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C0130b(this.e.inflate(R.layout.layout_boxing_recycleview_header, viewGroup, false));
        }
        return new c(this.e.inflate(R.layout.layout_boxing_recycleview_item, viewGroup, false));
    }

    public void a(View.OnClickListener onClickListener) {
        this.g = onClickListener;
    }

    public void b(View.OnClickListener onClickListener) {
        this.h = onClickListener;
    }

    public void a(e eVar) {
        this.j = eVar;
    }

    public void b(List<BaseMedia> list) {
        if (list != null) {
            this.f3415d.clear();
            this.f3415d.addAll(list);
            notifyDataSetChanged();
        }
    }

    public void a(@NonNull List<BaseMedia> list) {
        int size = this.f3414c.size();
        this.f3414c.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }
}

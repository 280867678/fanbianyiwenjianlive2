package com.bilibili.boxing_impl.p129a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bilibili.boxing.model.BoxingManager;
import com.bilibili.boxing.model.config.BoxingConfig;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.bilibili.boxing.model.entity.impl.ImageMedia;
import com.bilibili.boxing_impl.BoxingResHelper;
import com.bilibili.boxing_impl.C1612R;
import com.bilibili.boxing_impl.view.MediaItemLayout;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.a.b */
/* loaded from: classes.dex */
public class BoxingMediaAdapter extends RecyclerView.AbstractC0805a {

    /* renamed from: a */
    private static final int f10585a = 0;

    /* renamed from: b */
    private static final int f10586b = 1;

    /* renamed from: d */
    private boolean f10588d;

    /* renamed from: g */
    private LayoutInflater f10591g;

    /* renamed from: i */
    private View.OnClickListener f10593i;

    /* renamed from: j */
    private View.OnClickListener f10594j;

    /* renamed from: k */
    private View$OnClickListenerC1622c f10595k;

    /* renamed from: l */
    private AbstractC1623d f10596l;

    /* renamed from: m */
    private int f10597m;

    /* renamed from: e */
    private List<BaseMedia> f10589e = new ArrayList();

    /* renamed from: f */
    private List<BaseMedia> f10590f = new ArrayList(9);

    /* renamed from: h */
    private BoxingConfig f10592h = BoxingManager.m28020a().m28016b();

    /* renamed from: c */
    private int f10587c = this.f10592h.m27996a() ? 1 : 0;

    /* compiled from: BoxingMediaAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.b$d */
    /* loaded from: classes.dex */
    public interface AbstractC1623d {
        /* renamed from: a */
        void mo27712a(View view, BaseMedia baseMedia);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public long getItemId(int i) {
        return i;
    }

    public BoxingMediaAdapter(Context context) {
        this.f10591g = LayoutInflater.from(context);
        this.f10588d = this.f10592h.m27987d() == BoxingConfig.Mode.MULTI_IMG;
        this.f10595k = new View$OnClickListenerC1622c();
        this.f10597m = this.f10592h.m27979h();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemViewType(int i) {
        return (i != 0 || !this.f10592h.m27996a()) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public RecyclerView.AbstractC0832u onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C1620a(this.f10591g.inflate(C1612R.C1615layout.layout_boxing_recycleview_header, viewGroup, false));
        }
        return new C1621b(this.f10591g.inflate(C1612R.C1615layout.layout_boxing_recycleview_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public void onBindViewHolder(RecyclerView.AbstractC0832u uVar, int i) {
        if (uVar instanceof C1620a) {
            C1620a aVar = (C1620a) uVar;
            aVar.f10598F.setOnClickListener(this.f10593i);
            aVar.f10599G.setImageResource(BoxingResHelper.m27819c());
            return;
        }
        int i2 = i - this.f10587c;
        BaseMedia baseMedia = this.f10589e.get(i2);
        C1621b bVar = (C1621b) uVar;
        bVar.f10600F.setImageRes(this.f10597m);
        bVar.f10600F.setTag(baseMedia);
        bVar.f10600F.setOnClickListener(this.f10594j);
        bVar.f10600F.setTag(C1612R.C1614id.media_item_check, Integer.valueOf(i2));
        bVar.f10600F.setMedia(baseMedia);
        bVar.f10601G.setVisibility(this.f10588d ? 0 : 8);
        if (this.f10588d && (baseMedia instanceof ImageMedia)) {
            bVar.f10600F.setChecked(((ImageMedia) baseMedia).m27933e());
            bVar.f10601G.setTag(C1612R.C1614id.media_layout, bVar.f10600F);
            bVar.f10601G.setTag(baseMedia);
            bVar.f10601G.setOnClickListener(this.f10595k);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemCount() {
        return this.f10589e.size() + this.f10587c;
    }

    /* renamed from: a */
    public void m27811a(View.OnClickListener onClickListener) {
        this.f10593i = onClickListener;
    }

    /* renamed from: a */
    public void m27810a(AbstractC1623d dVar) {
        this.f10596l = dVar;
    }

    /* renamed from: b */
    public void m27806b(View.OnClickListener onClickListener) {
        this.f10594j = onClickListener;
    }

    /* renamed from: a */
    public List<BaseMedia> m27812a() {
        return this.f10590f;
    }

    /* renamed from: a */
    public void m27808a(List<BaseMedia> list) {
        if (list != null) {
            this.f10590f.clear();
            this.f10590f.addAll(list);
            notifyDataSetChanged();
        }
    }

    /* renamed from: b */
    public void m27804b(@NonNull List<BaseMedia> list) {
        int size = this.f10589e.size();
        this.f10589e.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    /* renamed from: b */
    public void m27807b() {
        int size = this.f10589e.size();
        this.f10589e.clear();
        notifyItemRangeRemoved(0, size);
    }

    /* renamed from: c */
    public List<BaseMedia> m27803c() {
        return this.f10589e;
    }

    /* compiled from: BoxingMediaAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.b$b */
    /* loaded from: classes.dex */
    private static class C1621b extends RecyclerView.AbstractC0832u {

        /* renamed from: F */
        MediaItemLayout f10600F;

        /* renamed from: G */
        View f10601G;

        C1621b(View view) {
            super(view);
            this.f10600F = (MediaItemLayout) view.findViewById(C1612R.C1614id.media_layout);
            this.f10601G = view.findViewById(C1612R.C1614id.media_item_check);
        }
    }

    /* compiled from: BoxingMediaAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.b$a */
    /* loaded from: classes.dex */
    private static class C1620a extends RecyclerView.AbstractC0832u {

        /* renamed from: F */
        View f10598F;

        /* renamed from: G */
        ImageView f10599G;

        C1620a(View view) {
            super(view);
            this.f10598F = view.findViewById(C1612R.C1614id.camera_layout);
            this.f10599G = (ImageView) view.findViewById(C1612R.C1614id.camera_img);
        }
    }

    /* compiled from: BoxingMediaAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.b$c */
    /* loaded from: classes.dex */
    private class View$OnClickListenerC1622c implements View.OnClickListener {
        private View$OnClickListenerC1622c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MediaItemLayout mediaItemLayout = (MediaItemLayout) view.getTag(C1612R.C1614id.media_layout);
            BaseMedia baseMedia = (BaseMedia) view.getTag();
            if (BoxingMediaAdapter.this.f10592h.m27987d() == BoxingConfig.Mode.MULTI_IMG && BoxingMediaAdapter.this.f10596l != null) {
                BoxingMediaAdapter.this.f10596l.mo27712a(mediaItemLayout, baseMedia);
            }
        }
    }
}

package com.bilibili.boxing_impl.p136a;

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
import com.bilibili.boxing_impl.C1824R;
import com.bilibili.boxing_impl.view.MediaItemLayout;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.bilibili.boxing_impl.a.b */
/* loaded from: classes.dex */
public class BoxingMediaAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    private static final int f12103a = 0;

    /* renamed from: b */
    private static final int f12104b = 1;

    /* renamed from: d */
    private boolean f12106d;

    /* renamed from: g */
    private LayoutInflater f12109g;

    /* renamed from: i */
    private View.OnClickListener f12111i;

    /* renamed from: j */
    private View.OnClickListener f12112j;

    /* renamed from: k */
    private View$OnClickListenerC1834c f12113k;

    /* renamed from: l */
    private AbstractC1835d f12114l;

    /* renamed from: m */
    private int f12115m;

    /* renamed from: e */
    private List<BaseMedia> f12107e = new ArrayList();

    /* renamed from: f */
    private List<BaseMedia> f12108f = new ArrayList(9);

    /* renamed from: h */
    private BoxingConfig f12110h = BoxingManager.m31870a().m31866b();

    /* renamed from: c */
    private int f12105c = this.f12110h.m31846a() ? 1 : 0;

    /* compiled from: BoxingMediaAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.b$d */
    /* loaded from: classes.dex */
    public interface AbstractC1835d {
        /* renamed from: a */
        void mo31591a(View view, BaseMedia baseMedia);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    public BoxingMediaAdapter(Context context) {
        this.f12109g = LayoutInflater.from(context);
        this.f12106d = this.f12110h.m31832f() == BoxingConfig.Mode.MULTI_IMG;
        this.f12113k = new View$OnClickListenerC1834c();
        this.f12115m = this.f12110h.m31824j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return (i != 0 || !this.f12110h.m31846a()) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.AbstractC0959t onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new C1832a(this.f12109g.inflate(C1824R.C1827layout.layout_boxing_recycleview_header, viewGroup, false));
        }
        return new C1833b(this.f12109g.inflate(C1824R.C1827layout.layout_boxing_recycleview_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.AbstractC0959t tVar, int i) {
        if (tVar instanceof C1832a) {
            C1832a aVar = (C1832a) tVar;
            aVar.f12116a.setOnClickListener(this.f12111i);
            aVar.f12117b.setImageResource(BoxingResHelper.m31698c());
            return;
        }
        int i2 = i - this.f12105c;
        BaseMedia baseMedia = this.f12107e.get(i2);
        C1833b bVar = (C1833b) tVar;
        bVar.f12118a.setImageRes(this.f12115m);
        bVar.f12118a.setTag(baseMedia);
        bVar.f12118a.setOnClickListener(this.f12112j);
        bVar.f12118a.setTag(C1824R.C1826id.media_item_check, Integer.valueOf(i2));
        bVar.f12118a.setMedia(baseMedia);
        bVar.f12119b.setVisibility(this.f12106d ? 0 : 8);
        if (this.f12106d && (baseMedia instanceof ImageMedia)) {
            bVar.f12118a.setChecked(((ImageMedia) baseMedia).isSelected());
            bVar.f12119b.setTag(C1824R.C1826id.media_layout, bVar.f12118a);
            bVar.f12119b.setTag(baseMedia);
            bVar.f12119b.setOnClickListener(this.f12113k);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f12107e.size() + this.f12105c;
    }

    /* renamed from: a */
    public void m31690a(View.OnClickListener onClickListener) {
        this.f12111i = onClickListener;
    }

    /* renamed from: a */
    public void m31689a(AbstractC1835d dVar) {
        this.f12114l = dVar;
    }

    /* renamed from: b */
    public void m31685b(View.OnClickListener onClickListener) {
        this.f12112j = onClickListener;
    }

    /* renamed from: a */
    public List<BaseMedia> m31691a() {
        return this.f12108f;
    }

    /* renamed from: a */
    public void m31687a(List<BaseMedia> list) {
        if (list != null) {
            this.f12108f.clear();
            this.f12108f.addAll(list);
            notifyDataSetChanged();
        }
    }

    /* renamed from: b */
    public void m31683b(@NonNull List<BaseMedia> list) {
        int size = this.f12107e.size();
        this.f12107e.addAll(list);
        notifyItemRangeInserted(size, list.size());
    }

    /* renamed from: b */
    public void m31686b() {
        int size = this.f12107e.size();
        this.f12107e.clear();
        notifyItemRangeRemoved(0, size);
    }

    /* renamed from: c */
    public List<BaseMedia> m31682c() {
        return this.f12107e;
    }

    /* compiled from: BoxingMediaAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.b$b */
    /* loaded from: classes.dex */
    private static class C1833b extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        MediaItemLayout f12118a;

        /* renamed from: b */
        View f12119b;

        C1833b(View view) {
            super(view);
            this.f12118a = (MediaItemLayout) view.findViewById(C1824R.C1826id.media_layout);
            this.f12119b = view.findViewById(C1824R.C1826id.media_item_check);
        }
    }

    /* compiled from: BoxingMediaAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.b$a */
    /* loaded from: classes.dex */
    private static class C1832a extends RecyclerView.AbstractC0959t {

        /* renamed from: a */
        View f12116a;

        /* renamed from: b */
        ImageView f12117b;

        C1832a(View view) {
            super(view);
            this.f12116a = view.findViewById(C1824R.C1826id.camera_layout);
            this.f12117b = (ImageView) view.findViewById(C1824R.C1826id.camera_img);
        }
    }

    /* compiled from: BoxingMediaAdapter.java */
    /* renamed from: com.bilibili.boxing_impl.a.b$c */
    /* loaded from: classes.dex */
    private class View$OnClickListenerC1834c implements View.OnClickListener {
        private View$OnClickListenerC1834c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MediaItemLayout mediaItemLayout = (MediaItemLayout) view.getTag(C1824R.C1826id.media_layout);
            BaseMedia baseMedia = (BaseMedia) view.getTag();
            if (BoxingMediaAdapter.this.f12110h.m31832f() == BoxingConfig.Mode.MULTI_IMG && BoxingMediaAdapter.this.f12114l != null) {
                BoxingMediaAdapter.this.f12114l.mo31591a(mediaItemLayout, baseMedia);
            }
        }
    }
}

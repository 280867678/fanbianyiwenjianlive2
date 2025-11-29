package com.slzhibo.library.ui.view.widget.matisse.internal.p021ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p004v7.widget.RecyclerView;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import p067e.slzhibo.library.ui.view.widget.matisse.engine.ImageEngine;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;

/* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGrid */
/* loaded from: classes2.dex */
public class MediaGrid extends SquareFrameLayout implements View.OnClickListener {

    /* renamed from: b */
    public ImageView f8957b;

    /* renamed from: c */
    public CheckView f8958c;

    /* renamed from: d */
    public ImageView f8959d;

    /* renamed from: e */
    public TextView f8960e;

    /* renamed from: f */
    public Item f8961f;

    /* renamed from: g */
    public C2936b f8962g;

    /* renamed from: h */
    public AbstractC2935a f8963h;

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGrid$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2935a {
        /* renamed from: a */
        void mo13724a(ImageView imageView, Item item, RecyclerView.ViewHolder viewHolder);

        /* renamed from: a */
        void mo13723a(CheckView checkView, Item item, RecyclerView.ViewHolder viewHolder);
    }

    /* renamed from: com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.MediaGrid$b */
    /* loaded from: classes2.dex */
    public static class C2936b {

        /* renamed from: a */
        public int f8964a;

        /* renamed from: b */
        public Drawable f8965b;

        /* renamed from: c */
        public boolean f8966c;

        /* renamed from: d */
        public RecyclerView.ViewHolder f8967d;

        public C2936b(int i, Drawable drawable, boolean z, RecyclerView.ViewHolder viewHolder) {
            this.f8964a = i;
            this.f8965b = drawable;
            this.f8966c = z;
            this.f8967d = viewHolder;
        }
    }

    public MediaGrid(Context context) {
        super(context);
        m13730a(context);
    }

    /* renamed from: a */
    public final void m13730a(Context context) {
        LayoutInflater.from(context).inflate(R$layout.fq_matisse_media_grid_content, (ViewGroup) this, true);
        this.f8957b = (ImageView) findViewById(R$id.media_thumbnail);
        this.f8958c = (CheckView) findViewById(R$id.check_view);
        this.f8959d = (ImageView) findViewById(R$id.gif);
        this.f8960e = (TextView) findViewById(R$id.video_duration);
        this.f8957b.setOnClickListener(this);
        this.f8958c.setOnClickListener(this);
    }

    /* renamed from: b */
    public final void m13727b() {
        this.f8959d.setVisibility(this.f8961f.m13794p() ? 0 : 8);
    }

    /* renamed from: c */
    public final void m13726c() {
        if (this.f8961f.m13794p()) {
            ImageEngine aVar = SelectionSpec.m2024g().f19721p;
            Context context = getContext();
            C2936b bVar = this.f8962g;
            aVar.mo2033b(context, bVar.f8964a, bVar.f8965b, this.f8957b, this.f8961f.m13796n());
            return;
        }
        ImageEngine aVar2 = SelectionSpec.m2024g().f19721p;
        Context context2 = getContext();
        C2936b bVar2 = this.f8962g;
        aVar2.mo2035a(context2, bVar2.f8964a, bVar2.f8965b, this.f8957b, this.f8961f.m13796n());
    }

    /* renamed from: d */
    public final void m13725d() {
        if (this.f8961f.m13792r()) {
            this.f8960e.setVisibility(0);
            this.f8960e.setText(DateUtils.formatElapsedTime(this.f8961f.f8883f / 1000));
            return;
        }
        this.f8960e.setVisibility(8);
    }

    public Item getMedia() {
        return this.f8961f;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC2935a aVar = this.f8963h;
        if (aVar != null) {
            ImageView imageView = this.f8957b;
            if (view == imageView) {
                aVar.mo13724a(imageView, this.f8961f, this.f8962g.f8967d);
                return;
            }
            CheckView checkView = this.f8958c;
            if (view == checkView) {
                aVar.mo13723a(checkView, this.f8961f, this.f8962g.f8967d);
            }
        }
    }

    public void setCheckEnabled(boolean z) {
        this.f8958c.setEnabled(z);
    }

    public void setChecked(boolean z) {
        this.f8958c.setChecked(z);
    }

    public void setCheckedNum(int i) {
        this.f8958c.setCheckedNum(i);
    }

    public void setOnMediaGridClickListener(AbstractC2935a aVar) {
        this.f8963h = aVar;
    }

    public MediaGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m13730a(context);
    }

    /* renamed from: a */
    public void m13728a(C2936b bVar) {
        this.f8962g = bVar;
    }

    /* renamed from: a */
    public void m13729a(Item item) {
        this.f8961f = item;
        m13727b();
        m13731a();
        m13726c();
        m13725d();
    }

    /* renamed from: a */
    public final void m13731a() {
        this.f8958c.setCountable(this.f8962g.f8966c);
    }
}

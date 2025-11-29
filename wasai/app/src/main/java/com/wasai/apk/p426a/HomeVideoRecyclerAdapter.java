package com.wasai.apk.p426a;

import android.support.p025v4.app.FragmentActivity;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.AlbumBean;
import com.wasai.apk.p428c.GlideRoundTransform;
import java.util.ArrayList;
import java.util.List;
import p000a.p001a.p002a.p003a.BlurTransformation;

/* renamed from: com.wasai.apk.a.x */
/* loaded from: classes2.dex */
public class HomeVideoRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f20027a;

    /* renamed from: b */
    private List<AlbumBean> f20028b = new ArrayList();

    /* renamed from: a */
    public void mo4079a(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public HomeVideoRecyclerAdapter(BaseActivity baseActivity) {
        this.f20027a = baseActivity;
    }

    /* renamed from: a */
    public void m4815a(List<AlbumBean> list) {
        this.f20028b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4770a(LayoutInflater.from(this.f20027a).inflate(R.layout.item_home_video_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, final int i) {
        AlbumBean albumBean = this.f20028b.get(i);
        C4770a aVar = (C4770a) xVar;
        if (albumBean != null) {
            aVar.f20033c.setText(albumBean.t_title);
            aVar.f20033c.setVisibility(!TextUtils.isEmpty(albumBean.t_title) ? 0 : 8);
            aVar.f20034d.setText(albumBean.t_nickName);
            aVar.f20036f.setVisibility(8);
            aVar.f20035e.setVisibility(8);
            if (!albumBean.canSee()) {
                aVar.f20036f.setVisibility(0);
                if (albumBean.t_money > 0) {
                    aVar.f20035e.setText(albumBean.t_money + this.f20027a.getResources().getString(R.string.gold));
                    aVar.f20035e.setVisibility(0);
                }
                Glide.m11477a((FragmentActivity) this.f20027a).m11132a(albumBean.t_video_img).m11406a((int) R.drawable.default_back).m11391a(new CenterCrop(), new BlurTransformation(100, 2), new GlideRoundTransform(2)).m11167a(aVar.f20032b);
            } else {
                Glide.m11477a((FragmentActivity) this.f20027a).m11132a(albumBean.t_video_img).m11406a((int) R.drawable.default_back).m11391a(new CenterCrop(), new GlideRoundTransform(6)).m11167a(aVar.f20032b);
            }
            aVar.f20031a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.x.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    HomeVideoRecyclerAdapter.this.mo4079a(i);
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<AlbumBean> list = this.f20028b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: HomeVideoRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.x$a */
    /* loaded from: classes2.dex */
    static class C4770a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f20031a;

        /* renamed from: b */
        ImageView f20032b;

        /* renamed from: c */
        TextView f20033c;

        /* renamed from: d */
        TextView f20034d;

        /* renamed from: e */
        TextView f20035e;

        /* renamed from: f */
        FrameLayout f20036f;

        C4770a(View view) {
            super(view);
            this.f20031a = view.findViewById(R.id.content_fl);
            this.f20032b = (ImageView) view.findViewById(R.id.content_iv);
            this.f20033c = (TextView) view.findViewById(R.id.title_tv);
            this.f20034d = (TextView) view.findViewById(R.id.nick_tv);
            this.f20035e = (TextView) view.findViewById(R.id.gold_tv);
            this.f20036f = (FrameLayout) view.findViewById(R.id.lock_fl);
        }
    }
}

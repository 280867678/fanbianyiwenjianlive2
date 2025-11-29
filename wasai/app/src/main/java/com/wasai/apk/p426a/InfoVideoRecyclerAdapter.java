package com.wasai.apk.p426a;

import android.app.Activity;
import android.content.Intent;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorVideoPlayActivity;
import com.wasai.apk.activity.PhotoActivity;
import com.wasai.apk.bean.AlbumBean;
import com.wasai.apk.dialog.LookResourceDialog;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p431f.OnCommonListener;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.aa */
/* loaded from: classes2.dex */
public class InfoVideoRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private Activity f19338a;

    /* renamed from: b */
    private int f19339b;

    /* renamed from: c */
    private List<AlbumBean> f19340c = new ArrayList();

    public InfoVideoRecyclerAdapter(Activity activity) {
        this.f19338a = activity;
    }

    /* renamed from: a */
    public void m5030a(List<AlbumBean> list, int i) {
        this.f19340c = list;
        this.f19339b = i;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4610a(LayoutInflater.from(this.f19338a).inflate(R.layout.item_info_video_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        String str;
        final AlbumBean albumBean = this.f19340c.get(i);
        C4610a aVar = (C4610a) xVar;
        if (albumBean != null) {
            if (!TextUtils.isEmpty(albumBean.t_title)) {
                aVar.f19347c.setText(albumBean.t_title);
                aVar.f19347c.setVisibility(0);
            } else {
                aVar.f19347c.setVisibility(8);
            }
            if (!TextUtils.isEmpty(albumBean.t_nickName)) {
                aVar.f19348d.setText(albumBean.t_nickName);
                aVar.f19348d.setVisibility(0);
            } else {
                aVar.f19348d.setVisibility(8);
            }
            final int i2 = albumBean.t_file_type;
            int i3 = albumBean.t_is_private;
            int i4 = albumBean.is_see;
            if (i3 == 1 && i4 == 0) {
                aVar.f19351g.setVisibility(0);
                aVar.f19350f.setVisibility(8);
                if (i2 == 0) {
                    ImageLoadHelper.m4387e(this.f19338a, albumBean.t_addres_url, aVar.f19346b);
                } else {
                    ImageLoadHelper.m4387e(this.f19338a, albumBean.t_video_img, aVar.f19346b);
                }
                int i5 = albumBean.t_money;
                if (i5 > 0) {
                    aVar.f19349e.setText(String.valueOf(i5) + this.f19338a.getResources().getString(R.string.gold_des_one));
                    aVar.f19349e.setVisibility(0);
                }
            } else {
                aVar.f19351g.setVisibility(8);
                aVar.f19349e.setVisibility(8);
                if (i2 == 0) {
                    str = albumBean.t_addres_url;
                    aVar.f19350f.setVisibility(8);
                } else {
                    String str2 = albumBean.t_video_img;
                    aVar.f19350f.setVisibility(0);
                    str = str2;
                }
                ImageLoadHelper.m4392b(this.f19338a, str, aVar.f19346b);
            }
            aVar.f19345a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.aa.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LookResourceDialog.m4220a(InfoVideoRecyclerAdapter.this.f19338a, albumBean, InfoVideoRecyclerAdapter.this.f19339b, new OnCommonListener<Boolean>() { // from class: com.wasai.apk.a.aa.1.1
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void mo3663a(Boolean bool) {
                            if (bool.booleanValue()) {
                                albumBean.is_see = 1;
                                InfoVideoRecyclerAdapter.this.notifyDataSetChanged();
                                if (i2 == 0) {
                                    Intent intent = new Intent(InfoVideoRecyclerAdapter.this.f19338a, PhotoActivity.class);
                                    intent.putExtra("image_url", albumBean.t_addres_url);
                                    InfoVideoRecyclerAdapter.this.f19338a.startActivity(intent);
                                } else if (i2 == 1) {
                                    ActorVideoPlayActivity.start(InfoVideoRecyclerAdapter.this.f19338a, InfoVideoRecyclerAdapter.this.f19339b, albumBean.t_addres_url);
                                }
                            }
                        }
                    });
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<AlbumBean> list = this.f19340c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: InfoVideoRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.aa$a */
    /* loaded from: classes2.dex */
    static class C4610a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19345a;

        /* renamed from: b */
        ImageView f19346b;

        /* renamed from: c */
        TextView f19347c;

        /* renamed from: d */
        TextView f19348d;

        /* renamed from: e */
        TextView f19349e;

        /* renamed from: f */
        ImageView f19350f;

        /* renamed from: g */
        FrameLayout f19351g;

        C4610a(View view) {
            super(view);
            this.f19345a = view.findViewById(R.id.content_fl);
            this.f19346b = (ImageView) view.findViewById(R.id.content_iv);
            this.f19347c = (TextView) view.findViewById(R.id.title_tv);
            this.f19348d = (TextView) view.findViewById(R.id.nick_tv);
            this.f19349e = (TextView) view.findViewById(R.id.gold_tv);
            this.f19350f = (ImageView) view.findViewById(R.id.play_iv);
            this.f19351g = (FrameLayout) view.findViewById(R.id.lock_fl);
        }
    }
}

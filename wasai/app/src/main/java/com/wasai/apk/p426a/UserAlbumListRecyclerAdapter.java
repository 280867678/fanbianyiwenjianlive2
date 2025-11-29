package com.wasai.apk.p426a;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorVideoPlayActivity;
import com.wasai.apk.activity.PhotoActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.AlbumBean;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p436j.DevicesUtil;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.wasai.apk.a.az */
/* loaded from: classes2.dex */
public class UserAlbumListRecyclerAdapter extends RecyclerView.AbstractC0647a<RecyclerView.AbstractC0681x> {

    /* renamed from: a */
    private BaseActivity f19676a;

    /* renamed from: b */
    private List<AlbumBean> f19677b = new ArrayList();

    /* renamed from: a */
    protected void mo4610a(AlbumBean albumBean) {
    }

    /* renamed from: b */
    protected void mo4609b(AlbumBean albumBean) {
    }

    public UserAlbumListRecyclerAdapter(BaseActivity baseActivity) {
        this.f19676a = baseActivity;
    }

    /* renamed from: a */
    public void m4936a(List<AlbumBean> list) {
        this.f19677b = list;
        notifyDataSetChanged();
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public RecyclerView.AbstractC0681x onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4694a(LayoutInflater.from(this.f19676a).inflate(R.layout.item_user_album_list_recycler_layout, viewGroup, false));
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public void onBindViewHolder(RecyclerView.AbstractC0681x xVar, int i) {
        final AlbumBean albumBean = this.f19677b.get(i);
        C4694a aVar = (C4694a) xVar;
        if (albumBean != null) {
            aVar.f19691e.setVisibility(8);
            if (albumBean.t_auditing_type == 0) {
                aVar.f19691e.setVisibility(0);
                aVar.f19691e.setText("审核中");
            }
            aVar.f19692f.setVisibility(8);
            if (albumBean.t_money > 0) {
                aVar.f19692f.setVisibility(0);
                aVar.f19692f.setOnClickListener(null);
                aVar.f19692f.setText(String.format("%s 金币", Integer.valueOf(albumBean.t_money)));
            } else if (albumBean.t_is_first == 1 && albumBean.t_file_type == 1) {
                aVar.f19692f.setVisibility(0);
                aVar.f19692f.setText("视频封面");
            } else if (AppManager.m4489h().m4491f().isWomenActor() && albumBean.t_file_type == 1 && albumBean.t_auditing_type == 1) {
                aVar.f19692f.setVisibility(0);
                aVar.f19692f.setText("设为视频封面");
                aVar.f19692f.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.az.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        new AlertDialog.Builder(UserAlbumListRecyclerAdapter.this.f19676a).setMessage("确认设为视频封面吗？").setPositiveButton(R.string.confirm, new DialogInterface.OnClickListener() { // from class: com.wasai.apk.a.az.1.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i2) {
                                UserAlbumListRecyclerAdapter.this.mo4609b(albumBean);
                            }
                        }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).create().show();
                    }
                });
            }
            final int i2 = albumBean.t_file_type;
            final String str = albumBean.t_addres_url;
            String str2 = albumBean.t_video_img;
            if (i2 == 0) {
                aVar.f19690d.setVisibility(8);
                int a = (DevicesUtil.m3874a(this.f19676a) - DevicesUtil.m3873a(this.f19676a, 4.0f)) / 3;
                int a2 = DevicesUtil.m3873a(this.f19676a, 165.0f);
                if (!TextUtils.isEmpty(str)) {
                    ImageLoadHelper.m4395a(this.f19676a, str, aVar.f19688b, a, a2);
                }
            } else {
                aVar.f19690d.setVisibility(0);
                int a3 = (DevicesUtil.m3874a(this.f19676a) - DevicesUtil.m3873a(this.f19676a, 4.0f)) / 3;
                int a4 = DevicesUtil.m3873a(this.f19676a, 165.0f);
                if (!TextUtils.isEmpty(str2)) {
                    ImageLoadHelper.m4395a(this.f19676a, str2, aVar.f19688b, a3, a4);
                }
            }
            aVar.f19687a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.az.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (i2 == 1) {
                        ActorVideoPlayActivity.start(UserAlbumListRecyclerAdapter.this.f19676a, AppManager.m4489h().m4491f().t_id, str);
                    } else if (!TextUtils.isEmpty(str)) {
                        Intent intent = new Intent(UserAlbumListRecyclerAdapter.this.f19676a, PhotoActivity.class);
                        intent.putExtra("image_url", str);
                        UserAlbumListRecyclerAdapter.this.f19676a.startActivity(intent);
                    }
                }
            });
            aVar.f19693g.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.az.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    new AlertDialog.Builder(UserAlbumListRecyclerAdapter.this.f19676a).setMessage("确认删除吗？").setPositiveButton(R.string.confirm, new DialogInterface.OnClickListener() { // from class: com.wasai.apk.a.az.3.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialogInterface, int i3) {
                            UserAlbumListRecyclerAdapter.this.mo4610a(albumBean);
                        }
                    }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).create().show();
                }
            });
        }
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<AlbumBean> list = this.f19677b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* compiled from: UserAlbumListRecyclerAdapter.java */
    /* renamed from: com.wasai.apk.a.az$a */
    /* loaded from: classes2.dex */
    class C4694a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        View f19687a;

        /* renamed from: b */
        ImageView f19688b;

        /* renamed from: c */
        ImageView f19689c;

        /* renamed from: d */
        ImageView f19690d;

        /* renamed from: e */
        TextView f19691e;

        /* renamed from: f */
        TextView f19692f;

        /* renamed from: g */
        View f19693g;

        C4694a(View view) {
            super(view);
            this.f19687a = view.findViewById(R.id.content_fl);
            this.f19688b = (ImageView) view.findViewById(R.id.image_iv);
            this.f19689c = (ImageView) view.findViewById(R.id.lock_iv);
            this.f19690d = (ImageView) view.findViewById(R.id.play_iv);
            this.f19691e = (TextView) view.findViewById(R.id.status_tv);
            this.f19692f = (TextView) view.findViewById(R.id.more_btn);
            this.f19693g = view.findViewById(R.id.delete_btn);
        }
    }
}

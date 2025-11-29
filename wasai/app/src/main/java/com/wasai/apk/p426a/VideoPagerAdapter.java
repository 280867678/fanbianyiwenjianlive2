package com.wasai.apk.p426a;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.pili.pldroid.player.widget.PLVideoTextureView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorUserInfoActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActorPlayBean;
import com.wasai.apk.bean.AlbumBean;
import com.wasai.apk.bean.InfoRoomBean;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.dialog.GiftDialog;
import com.wasai.apk.dialog.LookResourceDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p432g.AudioVideoRequester;
import com.wasai.apk.p432g.FocusRequester;
import com.wasai.apk.p436j.C6042e;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p000a.p001a.p002a.p003a.BlurTransformation;

/* renamed from: com.wasai.apk.a.bc */
/* loaded from: classes2.dex */
public class VideoPagerAdapter extends RecyclerView.AbstractC0647a<C4700a> {

    /* renamed from: a */
    private List<AlbumBean> f19720a = new ArrayList();

    /* renamed from: b */
    private Activity f19721b;

    /* renamed from: a */
    public void mo4572a() {
    }

    public VideoPagerAdapter(Activity activity) {
        this.f19721b = activity;
    }

    /* renamed from: a */
    public void m4923a(List<AlbumBean> list, boolean z) {
        if (z) {
            this.f19720a.clear();
        }
        if (list != null) {
            this.f19720a.addAll(list);
        }
    }

    /* renamed from: a */
    public C4700a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C4700a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_video_pager, viewGroup, false));
    }

    /* renamed from: a */
    public void onBindViewHolder(C4700a aVar, int i) {
        aVar.f19735n = i;
        Context context = aVar.itemView.getContext();
        AlbumBean albumBean = this.f19720a.get(i);
        if (albumBean.canSee()) {
            Glide.m11470b(context).m11132a(albumBean.t_video_img).m11387b(true).m11375k().m11385c(720, 1280).m11167a(aVar.f19731j);
            aVar.f19723b.setVisibility(8);
        } else {
            Glide.m11470b(context).m11132a(albumBean.t_video_img).m11387b(true).m11375k().m11385c(720, 1280).m11396a((Transformation<Bitmap>) new BlurTransformation()).m11167a(aVar.f19731j);
            aVar.f19723b.setVisibility(0);
        }
        Glide.m11470b(context).m11132a(albumBean.t_handImg).m11375k().m11396a((Transformation<Bitmap>) new GlideCircleTransform(context)).m11406a(R.drawable.default_head_img).m11167a(aVar.f19722a);
        aVar.m4915a(albumBean);
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        return this.f19720a.size();
    }

    /* renamed from: a */
    public void onViewDetachedFromWindow(C4700a aVar) {
        m4919d(aVar);
    }

    /* renamed from: b */
    public void onViewAttachedToWindow(C4700a aVar) {
        m4919d(aVar);
    }

    /* renamed from: c */
    public void onViewRecycled(C4700a aVar) {
        m4919d(aVar);
    }

    /* renamed from: d */
    public final void m4919d(C4700a aVar) {
        if (aVar.f19730i.isPlaying()) {
            aVar.f19730i.stopPlayback();
        }
        aVar.f19730i.setTag(null);
        aVar.f19733l.setOnClickListener(null);
        aVar.f19734m.setVisibility(8);
        aVar.f19731j.setVisibility(0);
    }

    /* renamed from: a */
    public AlbumBean m4928a(int i) {
        return this.f19720a.get(i);
    }

    /* compiled from: VideoPagerAdapter.java */
    /* renamed from: com.wasai.apk.a.bc$a */
    /* loaded from: classes2.dex */
    public class C4700a extends RecyclerView.AbstractC0681x {

        /* renamed from: a */
        ImageView f19722a;

        /* renamed from: b */
        View f19723b;

        /* renamed from: c */
        View f19724c;

        /* renamed from: d */
        TextView f19725d;

        /* renamed from: e */
        TextView f19726e;

        /* renamed from: f */
        TextView f19727f;

        /* renamed from: g */
        View f19728g;

        /* renamed from: h */
        TextView f19729h;

        /* renamed from: i */
        public PLVideoTextureView f19730i;

        /* renamed from: j */
        public ImageView f19731j;

        /* renamed from: k */
        public TextView f19732k;

        /* renamed from: l */
        public View f19733l;

        /* renamed from: m */
        public ImageView f19734m;

        /* renamed from: n */
        public int f19735n;

        /* renamed from: o */
        int[] f19736o = {R.drawable.shape_free_indicator, R.drawable.shape_busy_indicator, R.drawable.shape_offline_indicator};

        /* renamed from: p */
        int[] f19737p = {R.string.free, R.string.busy, R.string.offline};

        /* renamed from: r */
        private boolean f19739r;

        C4700a(View view) {
            super(view);
            this.f19729h = (TextView) view.findViewById(R.id.age_tv);
            this.f19728g = view.findViewById(R.id.bottom_ll);
            this.f19727f = (TextView) view.findViewById(R.id.online_tv);
            this.f19733l = view.findViewById(R.id.click_view);
            this.f19730i = (PLVideoTextureView) view.findViewById(R.id.video_view);
            this.f19731j = (ImageView) view.findViewById(R.id.cover_iv);
            this.f19722a = (ImageView) view.findViewById(R.id.head_iv);
            this.f19723b = view.findViewById(R.id.lock_fl);
            this.f19724c = view.findViewById(R.id.send_gift_btn);
            this.f19732k = (TextView) view.findViewById(R.id.nick_tv);
            this.f19725d = (TextView) view.findViewById(R.id.follow_tv);
            this.f19726e = (TextView) view.findViewById(R.id.video_chat_tv);
            this.f19734m = (ImageView) view.findViewById(R.id.pause_iv);
            this.f19725d.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.bc.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C4700a.this.m4914a(view2.isSelected());
                }
            });
            this.f19723b.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.bc.a.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    final AlbumBean albumBean = (AlbumBean) VideoPagerAdapter.this.f19720a.get(C4700a.this.f19735n);
                    albumBean.t_file_type = 1;
                    LookResourceDialog.m4220a(VideoPagerAdapter.this.f19721b, albumBean, C4700a.this.m4918a(), new OnCommonListener<Boolean>() { // from class: com.wasai.apk.a.bc.a.2.1
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void mo3663a(Boolean bool) {
                            if (bool.booleanValue()) {
                                albumBean.is_see = 1;
                                VideoPagerAdapter.this.notifyDataSetChanged();
                                VideoPagerAdapter.this.mo4572a();
                            }
                        }
                    });
                }
            });
            this.f19724c.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.bc.a.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    new GiftDialog(VideoPagerAdapter.this.f19721b, C4700a.this.m4918a()).show();
                }
            });
            this.f19722a.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.bc.a.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    ActorUserInfoActivity.start(VideoPagerAdapter.this.f19721b, C4700a.this.m4918a());
                }
            });
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.wasai.apk.a.bc.a.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (!C4700a.this.f19739r) {
                        ToastUtil.m3822a(VideoPagerAdapter.this.f19721b, (int) R.string.data_getting);
                        C4700a aVar = C4700a.this;
                        aVar.m4915a(VideoPagerAdapter.this.m4928a(C4700a.this.f19735n));
                    } else if (AppManager.m4489h().m4491f().t_sex == 0) {
                        ToastUtil.m3822a(VideoPagerAdapter.this.f19721b, (int) R.string.sex_can_not_communicate);
                    } else {
                        AudioVideoRequester bVar = new AudioVideoRequester(VideoPagerAdapter.this.f19721b, true, C4700a.this.m4918a(), ((AlbumBean) VideoPagerAdapter.this.f19720a.get(C4700a.this.f19735n)).t_nickName, ((AlbumBean) VideoPagerAdapter.this.f19720a.get(C4700a.this.f19735n)).t_handImg);
                        if (view2.getTag() != null) {
                            bVar.m4052b();
                        } else {
                            bVar.m4050c();
                        }
                    }
                }
            };
            view.findViewById(R.id.video_chat_btn).setTag("");
            view.findViewById(R.id.video_chat_btn).setOnClickListener(onClickListener);
            view.findViewById(R.id.audio_chat_btn).setOnClickListener(onClickListener);
            view.findViewById(R.id.text_chat_btn).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.a.bc.a.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (!C4700a.this.f19739r) {
                        ToastUtil.m3822a(VideoPagerAdapter.this.f19721b, (int) R.string.data_getting);
                        C4700a aVar = C4700a.this;
                        aVar.m4915a(VideoPagerAdapter.this.m4928a(C4700a.this.f19735n));
                    } else if (AppManager.m4489h().m4491f().t_sex == 0) {
                        ToastUtil.m3822a(VideoPagerAdapter.this.f19721b, (int) R.string.sex_can_not_communicate);
                    } else {
                        AlbumBean albumBean = (AlbumBean) VideoPagerAdapter.this.f19720a.get(C4700a.this.f19735n);
                        IMHelper.m4422a(VideoPagerAdapter.this.f19721b, albumBean.t_nickName, albumBean.t_user_id);
                    }
                }
            });
        }

        /* renamed from: a */
        public int m4918a() {
            return ((AlbumBean) VideoPagerAdapter.this.f19720a.get(this.f19735n)).t_user_id;
        }

        /* renamed from: a */
        public void m4915a(final AlbumBean albumBean) {
            m4913b();
            HashMap hashMap = new HashMap();
            hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
            hashMap.put("coverConsumeUserId", String.valueOf(m4918a()));
            hashMap.put("albumId", String.valueOf(albumBean.t_id));
            hashMap.put("queryType", String.valueOf(0));
            OkHttpUtils.m387e().m380a(ChatApi.f21763L).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ActorPlayBean<LabelBean, InfoRoomBean>>>() { // from class: com.wasai.apk.a.bc.a.7
                /* renamed from: a */
                public void onResponse(BaseResponse<ActorPlayBean<LabelBean, InfoRoomBean>> baseResponse, int i) {
                    ActorPlayBean<LabelBean, InfoRoomBean> actorPlayBean;
                    if (!VideoPagerAdapter.this.f19721b.isFinishing()) {
                        if (albumBean != VideoPagerAdapter.this.m4928a(C4700a.this.f19735n)) {
                            C4700a aVar = C4700a.this;
                            aVar.m4915a(VideoPagerAdapter.this.m4928a(C4700a.this.f19735n));
                        } else if (baseResponse != null && baseResponse.m_istatus == 1 && (actorPlayBean = baseResponse.m_object) != null) {
                            if (AppManager.m4489h().m4491f().t_id != C4700a.this.m4918a()) {
                                C4700a.this.f19728g.setVisibility(0);
                            }
                            Glide.m11480a(VideoPagerAdapter.this.f19721b).m11132a(albumBean.t_handImg).m11406a((int) R.drawable.default_head_img).m11389b(C6042e.m3875a(VideoPagerAdapter.this.f19721b, 50.0f)).m11396a((Transformation<Bitmap>) new GlideCircleTransform(VideoPagerAdapter.this.f19721b)).m11167a(C4700a.this.f19722a);
                            C4700a.this.f19732k.setText(actorPlayBean.t_nickName);
                            C4700a.this.f19729h.setText(String.format("%s岁", Integer.valueOf(actorPlayBean.t_age)));
                            C4700a.this.m4911b(actorPlayBean.isFollow == 1);
                            C4700a.this.f19727f.setCompoundDrawablesRelativeWithIntrinsicBounds(C4700a.this.f19736o[actorPlayBean.t_onLine], 0, 0, 0);
                            C4700a.this.f19727f.setText(C4700a.this.f19737p[actorPlayBean.t_onLine]);
                            C4700a.this.f19739r = true;
                        }
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m4914a(boolean z) {
            final boolean z2 = !z;
            new FocusRequester() { // from class: com.wasai.apk.a.bc.a.8
                @Override // com.wasai.apk.p432g.FocusRequester
                /* renamed from: a */
                public void mo3953a(BaseResponse baseResponse, boolean z3) {
                    if (VideoPagerAdapter.this.f19721b != null && !VideoPagerAdapter.this.f19721b.isFinishing()) {
                        C4700a.this.m4911b(z2);
                    }
                }
            }.m4032a(m4918a(), z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m4911b(boolean z) {
            this.f19725d.setSelected(z);
            this.f19725d.setText(z ? "已关注" : "关注");
            this.f19725d.setCompoundDrawablesRelativeWithIntrinsicBounds(0, z ? R.drawable.video_follow_actor_selected : R.drawable.video_follow_actor_unselected, 0, 0);
        }

        /* renamed from: b */
        private void m4913b() {
            m4911b(false);
            this.f19728g.setVisibility(8);
            this.f19739r = false;
            this.f19732k.setText((CharSequence) null);
            this.f19731j.setVisibility(0);
        }
    }
}

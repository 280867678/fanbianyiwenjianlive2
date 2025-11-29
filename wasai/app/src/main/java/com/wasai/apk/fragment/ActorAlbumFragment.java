package com.wasai.apk.fragment;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.p025v4.app.Fragment;
import android.support.p036v7.widget.DividerItemDecoration;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorVideoAlbumActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.AlbumBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideRoundTransform;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6042e;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.view.recycle.AbsRecycleAdapter;
import com.wasai.apk.view.recycle.ViewHolder;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p000a.p001a.p002a.p003a.BlurTransformation;

/* loaded from: classes2.dex */
public class ActorAlbumFragment extends Fragment {

    /* renamed from: a */
    private int f22327a;

    /* renamed from: b */
    private boolean f22328b;

    /* renamed from: c */
    private int f22329c;

    @Override // android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_actor_album, viewGroup, false);
    }

    @Override // android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null && getView() != null) {
            boolean z = false;
            ((RecyclerView) getView().findViewById(R.id.recycle_view)).setNestedScrollingEnabled(false);
            getView().setVisibility(8);
            this.f22327a = getActivity().getIntent().getIntExtra("actor_id", 0);
            if (getTag() != null) {
                try {
                    this.f22329c = Integer.parseInt(getTag());
                    if (this.f22329c == 1) {
                        z = true;
                    }
                    this.f22328b = z;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            m4180a();
        }
    }

    /* renamed from: a */
    private void m4180a() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("coverUserId", Integer.valueOf(this.f22327a));
        hashMap.put("page", 1);
        hashMap.put("fileType", Integer.valueOf(this.f22329c));
        OkHttpUtils.m387e().m380a(ChatApi.f21955t).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<AlbumBean>>>() { // from class: com.wasai.apk.fragment.ActorAlbumFragment.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<AlbumBean>> baseResponse, int i) {
                if (ActorAlbumFragment.this.getActivity() != null && !ActorAlbumFragment.this.getActivity().isFinishing() && ActorAlbumFragment.this.getView() != null && baseResponse != null && baseResponse.m_istatus == 1 && baseResponse.m_object != null && baseResponse.m_object.data != null && baseResponse.m_object.data.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    if (ActorAlbumFragment.this.f22328b && baseResponse.m_object.data.size() > 2) {
                        arrayList.addAll(baseResponse.m_object.data.subList(0, 2));
                    } else if (ActorAlbumFragment.this.f22328b || baseResponse.m_object.data.size() <= 3) {
                        arrayList.addAll(baseResponse.m_object.data);
                    } else {
                        arrayList.addAll(baseResponse.m_object.data.subList(0, 3));
                    }
                    ActorAlbumFragment.this.getView().setVisibility(0);
                    ActorAlbumFragment.this.getView().setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.ActorAlbumFragment.1.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            ActorVideoAlbumActivity.start(ActorAlbumFragment.this.getActivity(), ActorAlbumFragment.this.f22327a, ActorAlbumFragment.this.f22329c);
                        }
                    });
                    RecyclerView recyclerView = (RecyclerView) ActorAlbumFragment.this.getView().findViewById(R.id.recycle_view);
                    recyclerView.setNestedScrollingEnabled(false);
                    recyclerView.setLayoutManager(new LinearLayoutManager(ActorAlbumFragment.this.getActivity(), 0, false));
                    DividerItemDecoration akVar = new DividerItemDecoration(ActorAlbumFragment.this.getActivity(), 0);
                    akVar.m22306a(ActorAlbumFragment.this.getActivity().getResources().getDrawable(R.drawable.divider_vertical_trans20));
                    recyclerView.addItemDecoration(akVar);
                    final int a = C6042e.m3875a(ActorAlbumFragment.this.getActivity(), ActorAlbumFragment.this.f22328b ? 130.0f : 80.0f);
                    AbsRecycleAdapter.C6129a[] aVarArr = new AbsRecycleAdapter.C6129a[1];
                    aVarArr[0] = new AbsRecycleAdapter.C6129a(ActorAlbumFragment.this.f22328b ? R.layout.item_actor_video : R.layout.item_actor_album, AlbumBean.class);
                    AbsRecycleAdapter aVar = new AbsRecycleAdapter(aVarArr) { // from class: com.wasai.apk.fragment.ActorAlbumFragment.1.2
                        @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
                        /* renamed from: a */
                        public void mo3501a(ViewHolder hVar, Object obj) {
                            AlbumBean albumBean = (AlbumBean) obj;
                            hVar.m3470a(R.id.lock_iv).setVisibility(albumBean.isLock() ? 0 : 8);
                            if (albumBean.t_file_type == 0) {
                                if (albumBean.isLock()) {
                                    RequestBuilder<Drawable> a2 = Glide.m11477a(ActorAlbumFragment.this.getActivity()).m11132a(albumBean.t_addres_url);
                                    int i2 = a;
                                    a2.m11385c(i2, i2).m11391a(new CenterCrop(), new BlurTransformation(25, 2), new GlideRoundTransform(8)).m11167a((ImageView) hVar.m3470a(R.id.content_iv));
                                    return;
                                }
                                RequestBuilder<Drawable> a3 = Glide.m11477a(ActorAlbumFragment.this.getActivity()).m11132a(albumBean.t_addres_url);
                                int i3 = a;
                                a3.m11385c(i3, i3).m11391a(new CenterCrop(), new GlideRoundTransform(8)).m11167a((ImageView) hVar.m3470a(R.id.content_iv));
                            } else if (albumBean.isLock()) {
                                RequestBuilder<Drawable> a4 = Glide.m11477a(ActorAlbumFragment.this.getActivity()).m11132a(albumBean.t_video_img);
                                int i4 = a;
                                a4.m11385c(i4, i4).m11391a(new CenterCrop(), new BlurTransformation(25, 2), new GlideRoundTransform(8)).m11167a((ImageView) hVar.m3470a(R.id.content_iv));
                            } else {
                                RequestBuilder<Drawable> a5 = Glide.m11477a(ActorAlbumFragment.this.getActivity()).m11132a(albumBean.t_video_img);
                                int i5 = a;
                                a5.m11385c(i5, i5).m11391a(new CenterCrop(), new GlideRoundTransform(8)).m11167a((ImageView) hVar.m3470a(R.id.content_iv));
                            }
                        }
                    };
                    recyclerView.setAdapter(aVar);
                    aVar.m3499a((List) arrayList, true);
                }
            }
        });
    }
}

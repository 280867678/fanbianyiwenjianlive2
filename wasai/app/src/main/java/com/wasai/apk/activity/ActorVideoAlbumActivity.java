package com.wasai.apk.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.support.p025v4.app.FragmentActivity;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import butterknife.BindView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p252d.p253a.CenterCrop;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.AlbumBean;
import com.wasai.apk.dialog.LookResourceDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.PageRequester;
import com.wasai.apk.p432g.RefreshHandler;
import com.wasai.apk.p432g.RefreshPageListener;
import com.wasai.apk.view.recycle.AbsRecycleAdapter;
import com.wasai.apk.view.recycle.OnItemClickListener;
import com.wasai.apk.view.recycle.ViewHolder;
import java.util.List;
import p000a.p001a.p002a.p003a.BlurTransformation;

/* loaded from: classes2.dex */
public class ActorVideoAlbumActivity extends BaseActivity {
    AbsRecycleAdapter adapter;
    @BindView
    RecyclerView contentRv;
    int fileType;
    int mActorId;
    @BindView
    SmartRefreshLayout refreshLayout;
    PageRequester<AlbumBean> requester;

    public static void start(Context context, int i, int i2) {
        Intent intent = new Intent(context, ActorVideoAlbumActivity.class);
        intent.putExtra("fileType", i2);
        intent.putExtra("otherId", i);
        context.startActivity(intent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_actor_video_picture);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        this.fileType = getIntent().getIntExtra("fileType", this.fileType);
        this.mActorId = getIntent().getIntExtra("otherId", this.mActorId);
        setTitle(this.fileType == 0 ? "相册" : "视频");
        this.requester = new PageRequester<AlbumBean>() { // from class: com.wasai.apk.activity.ActorVideoAlbumActivity.1
            @Override // com.wasai.apk.p432g.PageRequester
            /* renamed from: a */
            public void mo4020a(List<AlbumBean> list, boolean z) {
                ActorVideoAlbumActivity.this.adapter.m3499a(list, z);
            }
        };
        this.requester.m4024a(new RefreshPageListener(this.refreshLayout));
        this.requester.m4016b(ChatApi.f21955t);
        this.requester.m4021a("fileType", Integer.valueOf(this.fileType));
        this.requester.m4021a("coverUserId", Integer.valueOf(this.mActorId));
        this.refreshLayout.m6564a((OnRefreshListener) new RefreshHandler(this.requester));
        this.refreshLayout.m6565a((OnLoadMoreListener) new RefreshHandler(this.requester));
        this.contentRv.setLayoutManager(new GridLayoutManager(getActivity(), 3));
        this.adapter = new AbsRecycleAdapter(new AbsRecycleAdapter.C6129a(R.layout.item_actor_video_album, AlbumBean.class)) { // from class: com.wasai.apk.activity.ActorVideoAlbumActivity.2
            @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
            /* renamed from: a */
            public void mo3501a(ViewHolder hVar, Object obj) {
                AlbumBean albumBean = (AlbumBean) obj;
                int i = 8;
                hVar.m3470a(R.id.lock_iv).setVisibility(albumBean.isLock() ? 0 : 8);
                View a = hVar.m3470a(R.id.play_iv);
                if (albumBean.t_file_type != 0) {
                    i = 0;
                }
                a.setVisibility(i);
                String str = albumBean.t_file_type == 0 ? albumBean.t_addres_url : albumBean.t_video_img;
                if (albumBean.isLock()) {
                    Glide.m11477a((FragmentActivity) ActorVideoAlbumActivity.this.getActivity()).m11132a(str).m11391a(new CenterCrop(), new BlurTransformation(100, 2)).m11167a((ImageView) hVar.m3470a(R.id.content_iv));
                } else {
                    Glide.m11477a((FragmentActivity) ActorVideoAlbumActivity.this.getActivity()).m11132a(str).m11396a((Transformation<Bitmap>) new CenterCrop()).m11167a((ImageView) hVar.m3470a(R.id.content_iv));
                }
            }
        };
        this.adapter.m3504a(new OnItemClickListener() { // from class: com.wasai.apk.activity.ActorVideoAlbumActivity.3
            @Override // com.wasai.apk.view.recycle.OnItemClickListener
            /* renamed from: a */
            public void mo3475a(View view, Object obj, int i) {
                final AlbumBean albumBean = (AlbumBean) ActorVideoAlbumActivity.this.adapter.m3507a().get(i);
                if (albumBean.canSee()) {
                    ActorVideoAlbumActivity.this.toIntent(albumBean);
                } else {
                    LookResourceDialog.m4220a(ActorVideoAlbumActivity.this.getActivity(), albumBean, ActorVideoAlbumActivity.this.mActorId, new OnCommonListener<Boolean>() { // from class: com.wasai.apk.activity.ActorVideoAlbumActivity.3.1
                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public void mo3663a(Boolean bool) {
                            if (bool.booleanValue()) {
                                ActorVideoAlbumActivity.this.toIntent(albumBean);
                            }
                        }
                    });
                }
            }
        });
        this.contentRv.setAdapter(this.adapter);
        this.requester.m4030a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toIntent(AlbumBean albumBean) {
        if (albumBean.t_file_type == 1) {
            ActorVideoPlayActivity.start(getActivity(), this.mActorId, albumBean.t_addres_url);
        } else if (!TextUtils.isEmpty(albumBean.t_addres_url)) {
            Intent intent = new Intent(getActivity(), PhotoActivity.class);
            intent.putExtra("image_url", albumBean.t_addres_url);
            getActivity().startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseActivity getActivity() {
        return this.mContext;
    }
}

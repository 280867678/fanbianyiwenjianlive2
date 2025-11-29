package com.wasai.apk.fragment;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.VideoView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.layoutmanager.ViewPagerLayoutManager;
import com.wasai.apk.p426a.UserRecyclerAdapter;
import com.wasai.apk.p431f.OnViewPagerListener;
import com.wasai.apk.p436j.C6047k;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class QuickFragment extends BaseFragment {
    private UserRecyclerAdapter mAdapter;
    private ViewPagerLayoutManager mLayoutManager;
    private RecyclerView mUserRv;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_quick_layout;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        this.mUserRv = (RecyclerView) view.findViewById(R.id.user_rv);
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void onFirstVisible() {
        C6047k.m3849b("==--", "速配页面第一次可以见");
    }

    @Override // com.wasai.apk.base.LazyFragment
    protected void onFragmentNotVisible() {
        C6047k.m3849b("==--", "速配页面不可见");
    }

    private void initUserRecycler() {
        this.mLayoutManager = new ViewPagerLayoutManager(getActivity(), 0);
        this.mAdapter = new UserRecyclerAdapter(getActivity());
        this.mUserRv.setLayoutManager(this.mLayoutManager);
        this.mUserRv.setAdapter(this.mAdapter);
        ArrayList arrayList = new ArrayList();
        arrayList.add("111");
        arrayList.add("1444");
        arrayList.add("222");
        arrayList.add("333");
        arrayList.add("223");
        this.mAdapter.m4932a(arrayList);
        this.mLayoutManager.m3686a(new OnViewPagerListener() { // from class: com.wasai.apk.fragment.QuickFragment.1
            @Override // com.wasai.apk.p431f.OnViewPagerListener
            /* renamed from: a */
            public void mo4111a() {
                C6047k.m3849b("==--", "onInitComplete");
                QuickFragment.this.playVideo(0);
            }

            @Override // com.wasai.apk.p431f.OnViewPagerListener
            /* renamed from: a */
            public void mo4109a(boolean z, int i) {
                C6047k.m3849b("==--", "释放位置:" + i + " 下一页:" + z);
                QuickFragment.this.releaseVideo(!z ? 1 : 0);
            }

            @Override // com.wasai.apk.p431f.OnViewPagerListener
            /* renamed from: a */
            public void mo4110a(int i, boolean z) {
                C6047k.m3849b("==--", "选中位置:" + i + "  是否是滑动到底部:" + z);
                QuickFragment.this.playVideo(0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playVideo(int i) {
        View childAt = this.mUserRv.getChildAt(0);
        VideoView videoView = (VideoView) childAt.findViewById(R.id.video_view);
        final ImageView imageView = (ImageView) childAt.findViewById(R.id.thumb_iv);
        videoView.start();
        videoView.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.wasai.apk.fragment.QuickFragment.2
            @Override // android.media.MediaPlayer.OnInfoListener
            public boolean onInfo(MediaPlayer mediaPlayer, int i2, int i3) {
                mediaPlayer.setLooping(true);
                imageView.animate().alpha(0.0f).setDuration(200L).start();
                return false;
            }
        });
        videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.wasai.apk.fragment.QuickFragment.3
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseVideo(int i) {
        View childAt = this.mUserRv.getChildAt(i);
        ((VideoView) childAt.findViewById(R.id.video_view)).stopPlayback();
        ((ImageView) childAt.findViewById(R.id.thumb_iv)).animate().alpha(1.0f).start();
    }
}

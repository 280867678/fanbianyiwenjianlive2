package com.wasai.apk.fragment;

import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.activity.VideoPagerActivity;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.AlbumBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.HomeVideoRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.recycle.RecycleGridDivider;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class VideoFragment extends BaseFragment {
    private HomeVideoRecyclerAdapter mAdapter;
    private SmartRefreshLayout mRefreshLayout;
    private List<AlbumBean> mFocusBeans = new ArrayList();
    private int mCurrentPage = 1;
    private int mQueryType = -1;
    private int[] ids = {R.id.video_all_btn, R.id.video_free_btn, R.id.video_pay_btn};

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_video;
    }

    static /* synthetic */ int access$108(VideoFragment videoFragment) {
        int i = videoFragment.mCurrentPage;
        videoFragment.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.video_rv);
        recyclerView.addItemDecoration(new RecycleGridDivider((int) getActivity().getResources().getDimension(R.dimen.item_space)));
        this.mRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.fragment.VideoFragment.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                VideoFragment.this.getVideoList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.fragment.VideoFragment.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                VideoFragment videoFragment = VideoFragment.this;
                videoFragment.getVideoList(iVar, false, videoFragment.mCurrentPage + 1);
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.wasai.apk.fragment.VideoFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!view2.isSelected()) {
                    int[] iArr = VideoFragment.this.ids;
                    int length = iArr.length;
                    for (int i = 0; i < length; i++) {
                        int i2 = iArr[i];
                        VideoFragment.this.findViewById(i2).setSelected(view2.getId() == i2);
                    }
                    VideoFragment.this.mQueryType = ((Integer) view2.getTag()).intValue();
                    VideoFragment.this.mRefreshLayout.m6542j();
                }
            }
        };
        int i = 0;
        while (true) {
            int[] iArr = this.ids;
            if (i < iArr.length) {
                View findViewById = view.findViewById(iArr[i]);
                findViewById.setTag(Integer.valueOf(i - 1));
                findViewById.setOnClickListener(onClickListener);
                i++;
            } else {
                recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
                this.mAdapter = new HomeVideoRecyclerAdapter(this.mContext) { // from class: com.wasai.apk.fragment.VideoFragment.4
                    @Override // com.wasai.apk.p426a.HomeVideoRecyclerAdapter
                    /* renamed from: a */
                    public void mo4079a(int i2) {
                        VideoPagerActivity.start(VideoFragment.this.getActivity(), VideoFragment.this.mFocusBeans, i2, VideoFragment.this.mCurrentPage, VideoFragment.this.mQueryType);
                    }
                };
                recyclerView.setAdapter(this.mAdapter);
                return;
            }
        }
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        findViewById(this.ids[0]).performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getVideoList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.mContext.getUserId());
        hashMap.put("page", String.valueOf(i));
        hashMap.put("queryType", String.valueOf(this.mQueryType));
        OkHttpUtils.m387e().m380a(ChatApi.f21805aa).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<AlbumBean>>>() { // from class: com.wasai.apk.fragment.VideoFragment.5
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<AlbumBean>> baseResponse, int i2) {
                List<AlbumBean> list;
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(VideoFragment.this.getContext(), (int) R.string.system_error);
                    if (z) {
                        iVar.mo6523o();
                    } else {
                        iVar.mo6524n();
                    }
                } else {
                    PageBean<AlbumBean> pageBean = baseResponse.m_object;
                    if (pageBean != null && (list = pageBean.data) != null) {
                        int size = list.size();
                        if (z) {
                            VideoFragment.this.mCurrentPage = 1;
                            VideoFragment.this.mFocusBeans.clear();
                            VideoFragment.this.mFocusBeans.addAll(list);
                            VideoFragment.this.mAdapter.m4815a(VideoFragment.this.mFocusBeans);
                            if (VideoFragment.this.mFocusBeans.size() > 0) {
                                VideoFragment.this.mRefreshLayout.m6557b(true);
                            }
                            iVar.mo6523o();
                            if (size >= 10) {
                                iVar.mo6527i(true);
                            }
                        } else {
                            VideoFragment.access$108(VideoFragment.this);
                            VideoFragment.this.mFocusBeans.addAll(list);
                            VideoFragment.this.mAdapter.m4815a(VideoFragment.this.mFocusBeans);
                            if (size >= 10) {
                                iVar.mo6524n();
                            }
                        }
                        if (size < 10) {
                            iVar.mo6525m();
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(VideoFragment.this.getContext(), (int) R.string.system_error);
                if (z) {
                    iVar.mo6523o();
                } else {
                    iVar.mo6524n();
                }
            }
        });
    }
}

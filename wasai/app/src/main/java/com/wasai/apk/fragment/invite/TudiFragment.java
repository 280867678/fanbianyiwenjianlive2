package com.wasai.apk.fragment.invite;

import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.view.View;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseCompactFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.bean.TudiBean;
import com.wasai.apk.p426a.TudiRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class TudiFragment extends BaseCompactFragment {
    private TudiRecyclerAdapter mAdapter;
    private SmartRefreshLayout mRefreshLayout;
    private List<TudiBean> mFocusBeans = new ArrayList();
    private int mCurrentPage = 1;

    @Override // com.wasai.apk.base.BaseCompactFragment
    protected int initLayout() {
        return R.layout.fragment_tudi_layout;
    }

    static /* synthetic */ int access$108(TudiFragment tudiFragment) {
        int i = tudiFragment.mCurrentPage;
        tudiFragment.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseCompactFragment
    protected void initView(View view, Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        this.mRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.fragment.invite.TudiFragment.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                TudiFragment.this.getMyTudi(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.fragment.invite.TudiFragment.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                TudiFragment tudiFragment = TudiFragment.this;
                tudiFragment.getMyTudi(iVar, false, tudiFragment.mCurrentPage + 1);
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mAdapter = new TudiRecyclerAdapter(this.mContext);
        recyclerView.setAdapter(this.mAdapter);
    }

    @Override // com.wasai.apk.base.BaseCompactFragment
    protected void onFirstVisible() {
        getMyTudi(this.mRefreshLayout, true, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getMyTudi(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("page", String.valueOf(i));
        hashMap.put("type", "1");
        OkHttpUtils.m387e().m380a(ChatApi.f21753B).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<TudiBean>>>() { // from class: com.wasai.apk.fragment.invite.TudiFragment.3
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<TudiBean>> baseResponse, int i2) {
                if (!TudiFragment.this.mContext.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(TudiFragment.this.mContext, (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        PageBean<TudiBean> pageBean = baseResponse.m_object;
                        if (pageBean != null) {
                            List<TudiBean> list = pageBean.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    TudiFragment.this.mCurrentPage = 1;
                                    TudiFragment.this.mFocusBeans.clear();
                                    TudiFragment.this.mFocusBeans.addAll(list);
                                    TudiFragment.this.mAdapter.m4948a(TudiFragment.this.mFocusBeans);
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    TudiFragment.access$108(TudiFragment.this);
                                    TudiFragment.this.mFocusBeans.addAll(list);
                                    TudiFragment.this.mAdapter.m4948a(TudiFragment.this.mFocusBeans);
                                    if (size >= 10) {
                                        iVar.mo6524n();
                                    }
                                }
                                if (size < 10) {
                                    iVar.mo6525m();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        ToastUtil.m3822a(TudiFragment.this.mContext, (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(TudiFragment.this.mContext, (int) R.string.system_error);
            }
        });
    }
}

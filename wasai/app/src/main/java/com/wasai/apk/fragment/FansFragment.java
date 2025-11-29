package com.wasai.apk.fragment;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.activity.SendAllActivity;
import com.wasai.apk.base.BaseFragment;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.FansBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p426a.FansRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class FansFragment extends BaseFragment {
    private FansRecyclerAdapter mAdapter;
    private SmartRefreshLayout mRefreshLayout;
    private TextView tvSendBtn;
    private TextView tvSortBtn;
    private List<FansBean> mFocusBeans = new ArrayList();
    private int mCurrentPage = 1;
    private int type = 0;

    @Override // com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_fans_layout;
    }

    static /* synthetic */ int access$308(FansFragment fansFragment) {
        int i = fansFragment.mCurrentPage;
        fansFragment.mCurrentPage = i + 1;
        return i;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void initView(View view, Bundle bundle) {
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        this.mRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.fragment.FansFragment.1
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                if (FansFragment.this.type == 1 || FansFragment.this.type == 0) {
                    FansFragment.this.getFansList(iVar, true, 1);
                } else if (FansFragment.this.type == 2) {
                    FansFragment.this.getFansRechangeList(iVar, true, 1);
                }
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.fragment.FansFragment.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                if (FansFragment.this.type == 1 || FansFragment.this.type == 0) {
                    FansFragment fansFragment = FansFragment.this;
                    fansFragment.getFansList(iVar, false, fansFragment.mCurrentPage + 1);
                } else if (FansFragment.this.type == 2) {
                    FansFragment fansFragment2 = FansFragment.this;
                    fansFragment2.getFansRechangeList(iVar, false, fansFragment2.mCurrentPage + 1);
                }
            }
        });
        this.tvSendBtn = (TextView) view.findViewById(R.id.tv_fans_send_btn);
        this.tvSortBtn = (TextView) view.findViewById(R.id.tv_fans_sort_btn);
        this.tvSortBtn.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.FansFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                FansFragment.this.showSortPopup(view2);
            }
        });
        this.tvSendBtn.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.FansFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                FansFragment.this.mContext.startActivity(new Intent(FansFragment.this.mContext, SendAllActivity.class));
            }
        });
        this.tvSendBtn.setVisibility(0);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        this.mAdapter = new FansRecyclerAdapter(this.mContext);
        recyclerView.setAdapter(this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSortPopup(View view) {
        View inflate = LayoutInflater.from(this.mContext).inflate(R.layout.popup_fans_sort_layout, (ViewGroup) null, false);
        final PopupWindow popupWindow = new PopupWindow(inflate, DevicesUtil.m3873a(this.mContext.getApplicationContext(), 176.0f), DevicesUtil.m3873a(this.mContext.getApplicationContext(), 110.0f), true);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.ll_popup_fans_online_btn);
        final TextView textView = (TextView) inflate.findViewById(R.id.tv_popup_fans_online);
        textView.setTextColor(Color.parseColor("#333333"));
        final ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_popup_fans_online);
        imageView.setVisibility(8);
        LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.ll_popup_fans_pay_btn);
        final TextView textView2 = (TextView) inflate.findViewById(R.id.tv_popup_fans_pay);
        textView2.setTextColor(Color.parseColor("#333333"));
        final ImageView imageView2 = (ImageView) inflate.findViewById(R.id.iv_popup_fans_pay);
        imageView2.setVisibility(8);
        int i = this.type;
        if (i == 1) {
            textView.setTextColor(Color.parseColor("#F20758"));
            imageView.setVisibility(0);
        } else if (i == 2) {
            textView2.setTextColor(Color.parseColor("#F20758"));
            imageView2.setVisibility(0);
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.FansFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                textView.setTextColor(Color.parseColor("#F20758"));
                imageView.setVisibility(0);
                textView2.setTextColor(Color.parseColor("#333333"));
                imageView2.setVisibility(8);
                FansFragment.this.type = 1;
                FansFragment fansFragment = FansFragment.this;
                fansFragment.getFansList(fansFragment.mRefreshLayout, true, 1);
                popupWindow.dismiss();
                FansFragment.this.tvSortBtn.setText("在线男神");
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.fragment.FansFragment.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                textView2.setTextColor(Color.parseColor("#F20758"));
                imageView2.setVisibility(0);
                textView.setTextColor(Color.parseColor("#333333"));
                imageView.setVisibility(8);
                FansFragment.this.type = 2;
                FansFragment fansFragment = FansFragment.this;
                fansFragment.getFansRechangeList(fansFragment.mRefreshLayout, true, 1);
                popupWindow.dismiss();
                FansFragment.this.tvSortBtn.setText("付费男神");
            }
        });
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchable(true);
        popupWindow.showAsDropDown(view, -123, 3);
    }

    @Override // com.wasai.apk.base.BaseFragment, com.wasai.apk.base.LazyFragment, android.support.p025v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        getFansList(this.mRefreshLayout, true, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getFansList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.mContext.getUserId());
        hashMap.put("page", String.valueOf(i));
        hashMap.put("searchType", String.valueOf(1));
        OkHttpUtils.m387e().m380a(ChatApi.f21823as).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<FansBean>>>() { // from class: com.wasai.apk.fragment.FansFragment.7
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<FansBean>> baseResponse, int i2) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(FansFragment.this.getContext(), (int) R.string.system_error);
                    if (z) {
                        iVar.mo6523o();
                    } else {
                        iVar.mo6524n();
                    }
                } else {
                    PageBean<FansBean> pageBean = baseResponse.m_object;
                    if (pageBean != null) {
                        int i3 = pageBean.pageCount;
                        List<FansBean> list = pageBean.data;
                        if (list != null) {
                            int size = list.size();
                            if (z) {
                                FansFragment.this.mCurrentPage = 1;
                                FansFragment.this.mFocusBeans.clear();
                                FansFragment.this.mFocusBeans.addAll(list);
                                FansFragment.this.mAdapter.m4842a(FansFragment.this.mFocusBeans);
                                iVar.mo6523o();
                                if (size >= 10) {
                                    iVar.mo6527i(true);
                                } else {
                                    iVar.mo6525m();
                                }
                            } else {
                                FansFragment.access$308(FansFragment.this);
                                FansFragment.this.mFocusBeans.addAll(list);
                                FansFragment.this.mAdapter.m4842a(FansFragment.this.mFocusBeans);
                                if (size < 10 || FansFragment.this.mCurrentPage == i3) {
                                    iVar.mo6525m();
                                } else {
                                    iVar.mo6524n();
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(FansFragment.this.getContext(), (int) R.string.system_error);
                if (z) {
                    iVar.mo6523o();
                } else {
                    iVar.mo6524n();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getFansRechangeList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", this.mContext.getUserId());
        hashMap.put("page", String.valueOf(i));
        hashMap.put("searchType", String.valueOf(1));
        OkHttpUtils.m387e().m380a(ChatApi.f21824at).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<FansBean>>>() { // from class: com.wasai.apk.fragment.FansFragment.8
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<FansBean>> baseResponse, int i2) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(FansFragment.this.getContext(), (int) R.string.system_error);
                    if (z) {
                        iVar.mo6523o();
                    } else {
                        iVar.mo6524n();
                    }
                } else {
                    PageBean<FansBean> pageBean = baseResponse.m_object;
                    if (pageBean != null) {
                        int i3 = pageBean.pageCount;
                        List<FansBean> list = pageBean.data;
                        if (list != null) {
                            int size = list.size();
                            if (z) {
                                FansFragment.this.mCurrentPage = 1;
                                FansFragment.this.mFocusBeans.clear();
                                FansFragment.this.mFocusBeans.addAll(list);
                                FansFragment.this.mAdapter.m4842a(FansFragment.this.mFocusBeans);
                                iVar.mo6523o();
                                if (size >= 10) {
                                    iVar.mo6527i(true);
                                } else {
                                    iVar.mo6525m();
                                }
                            } else {
                                FansFragment.access$308(FansFragment.this);
                                FansFragment.this.mFocusBeans.addAll(list);
                                FansFragment.this.mAdapter.m4842a(FansFragment.this.mFocusBeans);
                                if (size < 10 || FansFragment.this.mCurrentPage == i3) {
                                    iVar.mo6525m();
                                } else {
                                    iVar.mo6524n();
                                }
                            }
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                Log.d("==--http", "数据解析失败2- ");
                ToastUtil.m3822a(FansFragment.this.getContext(), (int) R.string.system_error);
                if (z) {
                    iVar.mo6523o();
                } else {
                    iVar.mo6524n();
                }
            }
        });
    }
}

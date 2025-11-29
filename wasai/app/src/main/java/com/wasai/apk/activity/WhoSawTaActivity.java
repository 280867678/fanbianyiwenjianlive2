package com.wasai.apk.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.support.p025v4.app.FragmentActivity;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.tencent.connect.common.Constants;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.BrowedBean;
import com.wasai.apk.bean.PageBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p428c.GlideCircleTransform;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p432g.FocusRequester;
import com.wasai.apk.p436j.BeanParamUtil;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.TimeUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.recycle.AbsRecycleAdapter;
import com.wasai.apk.view.recycle.OnItemClickListener;
import com.wasai.apk.view.recycle.ViewHolder;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class WhoSawTaActivity extends BaseActivity {
    private int actorId;
    @BindView
    TextView emptyTv;
    private AbsRecycleAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    @BindView
    SmartRefreshLayout mRefreshLayout;
    private List<BrowedBean> mBrowedBeans = new ArrayList();
    private int mCurrentPage = 1;

    static /* synthetic */ int access$008(WhoSawTaActivity whoSawTaActivity) {
        int i = whoSawTaActivity.mCurrentPage;
        whoSawTaActivity.mCurrentPage = i + 1;
        return i;
    }

    public static void start(Context context) {
        Intent intent = new Intent(context, WhoSawTaActivity.class);
        intent.putExtra("actorId", AppManager.m4489h().m4491f().t_id);
        context.startActivity(intent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_who_saw_me);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        this.actorId = getIntent().getIntExtra("actorId", 0);
        if (this.actorId != 0) {
            String userId = getUserId();
            if (!userId.equals(this.actorId + "")) {
                setTitle(R.string.who_saw_ta);
                initRecycler();
            }
        }
        setTitle(R.string.who_saw_me);
        initRecycler();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getFocusList(this.mRefreshLayout, true, 1);
    }

    public String getActorId() {
        if (this.actorId == 0) {
            return getUserId();
        }
        return this.actorId + "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getFocusList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getActorId());
        hashMap.put("page", String.valueOf(i));
        hashMap.put("size", Constants.VIA_REPORT_TYPE_SHARE_TO_QQ);
        OkHttpUtils.m387e().m380a(ChatApi.f21927cq).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PageBean<BrowedBean>>>() { // from class: com.wasai.apk.activity.WhoSawTaActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<PageBean<BrowedBean>> baseResponse, int i2) {
                List<BrowedBean> list;
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(WhoSawTaActivity.this.getApplicationContext(), (int) R.string.system_error);
                    if (z) {
                        iVar.mo6523o();
                    } else {
                        iVar.mo6524n();
                    }
                } else {
                    PageBean<BrowedBean> pageBean = baseResponse.m_object;
                    if (pageBean != null && (list = pageBean.data) != null) {
                        int size = list.size();
                        if (z) {
                            WhoSawTaActivity.this.mCurrentPage = 1;
                            WhoSawTaActivity.this.mBrowedBeans.clear();
                            WhoSawTaActivity.this.mBrowedBeans.addAll(list);
                            WhoSawTaActivity.this.mAdapter.m3497c(WhoSawTaActivity.this.mBrowedBeans);
                            try {
                                if (WhoSawTaActivity.this.mBrowedBeans.size() > 0) {
                                    WhoSawTaActivity.this.emptyTv.setVisibility(8);
                                } else {
                                    WhoSawTaActivity.this.emptyTv.setVisibility(0);
                                }
                            } catch (Exception unused) {
                            }
                            iVar.mo6523o();
                            if (size >= 10) {
                                iVar.mo6527i(true);
                            }
                        } else {
                            WhoSawTaActivity.access$008(WhoSawTaActivity.this);
                            WhoSawTaActivity.this.mBrowedBeans.addAll(list);
                            WhoSawTaActivity.this.mAdapter.m3497c(WhoSawTaActivity.this.mBrowedBeans);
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
                ToastUtil.m3822a(WhoSawTaActivity.this.getApplicationContext(), (int) R.string.system_error);
                if (z) {
                    iVar.mo6523o();
                } else {
                    iVar.mo6524n();
                }
            }
        });
    }

    private void initRecycler() {
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.WhoSawTaActivity.2
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                WhoSawTaActivity.this.getFocusList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.WhoSawTaActivity.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                WhoSawTaActivity whoSawTaActivity = WhoSawTaActivity.this;
                whoSawTaActivity.getFocusList(iVar, false, whoSawTaActivity.mCurrentPage + 1);
            }
        });
        int a = DevicesUtil.m3873a(this.mContext, 50.0f);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.mContentRv.getItemAnimator().m22758a(0L);
        this.mContentRv.setLayoutManager(linearLayoutManager);
        this.mAdapter = new C55434(this.mBrowedBeans, new AbsRecycleAdapter.C6129a[]{new AbsRecycleAdapter.C6129a(R.layout.item_who_saw_me, BrowedBean.class)}, a);
        this.mAdapter.m3504a(new OnItemClickListener() { // from class: com.wasai.apk.activity.WhoSawTaActivity.5
            @Override // com.wasai.apk.view.recycle.OnItemClickListener
            /* renamed from: a */
            public void mo3475a(View view, Object obj, int i) {
                ActorUserInfoActivity.start(WhoSawTaActivity.this.mContext, ((BrowedBean) WhoSawTaActivity.this.mAdapter.m3507a().get(i)).t_id);
            }
        });
        this.mContentRv.setAdapter(this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.activity.WhoSawTaActivity$4 */
    /* loaded from: classes2.dex */
    public class C55434 extends AbsRecycleAdapter {

        /* renamed from: a */
        final /* synthetic */ int f21696a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C55434(List list, AbsRecycleAdapter.C6129a[] aVarArr, int i) {
            super(list, aVarArr);
            this.f21696a = i;
        }

        @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
        /* renamed from: a */
        public void mo3501a(ViewHolder hVar, Object obj) {
            BrowedBean browedBean = (BrowedBean) obj;
            ((TextView) hVar.m3470a(R.id.nick_tv)).setText(browedBean.t_nickName);
            ImageView imageView = (ImageView) hVar.m3470a(R.id.head_iv);
            if (!TextUtils.isEmpty(browedBean.t_handImg)) {
                BaseActivity baseActivity = WhoSawTaActivity.this.mContext;
                String str = browedBean.t_handImg;
                int i = this.f21696a;
                ImageLoadHelper.m4391b(baseActivity, str, imageView, i, i);
            } else {
                Glide.m11477a((FragmentActivity) WhoSawTaActivity.this.mContext).m11134a(Integer.valueOf((int) R.drawable.default_head)).m11406a((int) R.drawable.default_head).m11385c(imageView.getWidth(), imageView.getHeight()).m11396a((Transformation<Bitmap>) new GlideCircleTransform(WhoSawTaActivity.this.mContext)).m11167a(imageView);
            }
            ((TextView) hVar.m3470a(R.id.time_tv)).setText(TimeUtil.m3826a(browedBean.t_create_time));
            TextView textView = (TextView) hVar.m3470a(R.id.age_tv);
            textView.setText(BeanParamUtil.m3923a(browedBean.t_age));
            boolean z = false;
            textView.setSelected(browedBean.t_sex == 0);
            TextView textView2 = (TextView) hVar.m3470a(R.id.attention_tv);
            if (browedBean.isFollow == 1) {
                z = true;
            }
            textView2.setSelected(z);
            textView2.setText(BeanParamUtil.m3922a(browedBean.isFollow, browedBean.isCoverFollow));
        }

        @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
        /* renamed from: a */
        public void mo3503a(final ViewHolder hVar) {
            hVar.m3470a(R.id.attention_tv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.WhoSawTaActivity.4.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    final BrowedBean browedBean = (BrowedBean) C55434.this.m3507a().get(hVar.m3471a());
                    new FocusRequester() { // from class: com.wasai.apk.activity.WhoSawTaActivity.4.1.1
                        @Override // com.wasai.apk.p432g.FocusRequester
                        /* renamed from: a */
                        public void mo3953a(BaseResponse baseResponse, boolean z) {
                            ToastUtil.m3821a(WhoSawTaActivity.this.getApplicationContext(), baseResponse.m_strMessage);
                            browedBean.isFollow = z ? 1 : 0;
                            C55434.this.notifyItemChanged(hVar.m3471a());
                        }
                    }.m4032a(browedBean.t_id, !(browedBean.isFollow != 0));
                }
            });
        }
    }
}

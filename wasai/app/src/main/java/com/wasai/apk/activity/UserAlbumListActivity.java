package com.wasai.apk.activity;

import android.content.Context;
import android.content.Intent;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import butterknife.BindView;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p392a.RefreshLayout;
import com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener;
import com.scwang.smartrefresh.layout.p396e.OnRefreshListener;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.AlbumBean;
import com.wasai.apk.bean.AlbumResponseBean;
import com.wasai.apk.p426a.UserAlbumListRecyclerAdapter;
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
import p054c.Request;

/* loaded from: classes2.dex */
public class UserAlbumListActivity extends BaseActivity {
    private UserAlbumListRecyclerAdapter mAdapter;
    @BindView
    RecyclerView mContentRv;
    @BindView
    SmartRefreshLayout mRefreshLayout;
    private int mCurrentPage = 1;
    private List<AlbumBean> mFocusBeans = new ArrayList();
    private int type = -1;

    static /* synthetic */ int access$108(UserAlbumListActivity userAlbumListActivity) {
        int i = userAlbumListActivity.mCurrentPage;
        userAlbumListActivity.mCurrentPage = i + 1;
        return i;
    }

    public static void start(Context context, String str, int i) {
        Intent intent = new Intent(context, UserAlbumListActivity.class);
        intent.putExtra("title", str);
        intent.putExtra("type", i);
        context.startActivity(intent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_user_album_list_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        initStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getAlbumList(this.mRefreshLayout, true, 1);
    }

    private void initStart() {
        this.type = getIntent().getIntExtra("type", this.type);
        if (!TextUtils.isEmpty(getIntent().getStringExtra("title"))) {
            setTitle(getIntent().getStringExtra("title"));
        } else {
            setTitle(getString(R.string.album));
        }
        this.mRightTv.setBackgroundResource(R.drawable.active_camera);
        this.mRightTv.setVisibility(0);
        ((RelativeLayout.LayoutParams) this.mRightTv.getLayoutParams()).rightMargin = DevicesUtil.m3873a(getApplicationContext(), 15.0f);
        this.mRightTv.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.UserAlbumListActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Intent intent = new Intent(UserAlbumListActivity.this.getApplicationContext(), UploadActivity.class);
                intent.putExtra("type", UserAlbumListActivity.this.type);
                UserAlbumListActivity.this.startActivity(intent);
            }
        });
        initRecycler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAlbumList(final RefreshLayout iVar, final boolean z, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("page", Integer.valueOf(i));
        int i2 = this.type;
        if (i2 >= 0) {
            hashMap.put("type", Integer.valueOf(i2));
        }
        OkHttpUtils.m387e().m380a(ChatApi.f21868bk).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<AlbumResponseBean<AlbumBean>>>() { // from class: com.wasai.apk.activity.UserAlbumListActivity.2
            /* renamed from: a */
            public void onResponse(BaseResponse<AlbumResponseBean<AlbumBean>> baseResponse, int i3) {
                if (!UserAlbumListActivity.this.isFinishing()) {
                    if (baseResponse == null || baseResponse.m_istatus != 1) {
                        ToastUtil.m3822a(UserAlbumListActivity.this.getApplicationContext(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    } else {
                        AlbumResponseBean<AlbumBean> albumResponseBean = baseResponse.m_object;
                        if (albumResponseBean != null) {
                            List<AlbumBean> list = albumResponseBean.data;
                            if (list != null) {
                                int size = list.size();
                                if (z) {
                                    UserAlbumListActivity.this.mCurrentPage = 1;
                                    UserAlbumListActivity.this.mFocusBeans.clear();
                                    UserAlbumListActivity.this.mFocusBeans.addAll(list);
                                    UserAlbumListActivity.this.mAdapter.m4936a(UserAlbumListActivity.this.mFocusBeans);
                                    if (UserAlbumListActivity.this.mFocusBeans.size() > 0) {
                                        UserAlbumListActivity.this.mRefreshLayout.m6557b(true);
                                    }
                                    iVar.mo6523o();
                                    if (size >= 10) {
                                        iVar.mo6527i(true);
                                    }
                                } else {
                                    UserAlbumListActivity.access$108(UserAlbumListActivity.this);
                                    UserAlbumListActivity.this.mFocusBeans.addAll(list);
                                    UserAlbumListActivity.this.mAdapter.m4936a(UserAlbumListActivity.this.mFocusBeans);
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
                        ToastUtil.m3822a(UserAlbumListActivity.this.getApplicationContext(), (int) R.string.system_error);
                        if (z) {
                            iVar.mo6523o();
                        } else {
                            iVar.mo6524n();
                        }
                    }
                }
            }
        });
    }

    private void initRecycler() {
        this.mRefreshLayout.m6564a(new OnRefreshListener() { // from class: com.wasai.apk.activity.UserAlbumListActivity.3
            @Override // com.scwang.smartrefresh.layout.p396e.OnRefreshListener
            /* renamed from: b */
            public void mo4010b(RefreshLayout iVar) {
                UserAlbumListActivity.this.getAlbumList(iVar, true, 1);
            }
        });
        this.mRefreshLayout.m6565a(new OnLoadMoreListener() { // from class: com.wasai.apk.activity.UserAlbumListActivity.4
            @Override // com.scwang.smartrefresh.layout.p396e.OnLoadMoreListener
            /* renamed from: a */
            public void mo4011a(RefreshLayout iVar) {
                UserAlbumListActivity userAlbumListActivity = UserAlbumListActivity.this;
                userAlbumListActivity.getAlbumList(iVar, false, userAlbumListActivity.mCurrentPage + 1);
            }
        });
        this.mContentRv.setLayoutManager(new GridLayoutManager(this, 3));
        this.mAdapter = new UserAlbumListRecyclerAdapter(this) { // from class: com.wasai.apk.activity.UserAlbumListActivity.5
            @Override // com.wasai.apk.p426a.UserAlbumListRecyclerAdapter
            /* renamed from: a */
            protected void mo4610a(AlbumBean albumBean) {
                UserAlbumListActivity.this.deletePhoto(albumBean);
            }

            @Override // com.wasai.apk.p426a.UserAlbumListRecyclerAdapter
            /* renamed from: b */
            protected void mo4609b(AlbumBean albumBean) {
                UserAlbumListActivity.this.setVideoCover(albumBean);
            }
        };
        this.mContentRv.setAdapter(this.mAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deletePhoto(AlbumBean albumBean) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("photoId", String.valueOf(albumBean.t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21960y).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.UserAlbumListActivity.6
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(UserAlbumListActivity.this.getApplicationContext(), (int) R.string.delete_fail);
                    return;
                }
                String str = baseResponse.m_strMessage;
                if (!TextUtils.isEmpty(str) && str.contains(UserAlbumListActivity.this.getResources().getString(R.string.success_str))) {
                    ToastUtil.m3821a(UserAlbumListActivity.this.getApplicationContext(), str);
                    UserAlbumListActivity userAlbumListActivity = UserAlbumListActivity.this;
                    userAlbumListActivity.getAlbumList(userAlbumListActivity.mRefreshLayout, true, 1);
                }
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onBefore(Request aaVar, int i) {
                super.onBefore(aaVar, i);
                UserAlbumListActivity.this.showLoadingDialog();
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onAfter(int i) {
                super.onAfter(i);
                UserAlbumListActivity.this.dismissLoadingDialog();
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(UserAlbumListActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVideoCover(AlbumBean albumBean) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("albumId", Integer.valueOf(albumBean.t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21900cP).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.UserAlbumListActivity.7
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3820a("设置失败");
                    return;
                }
                String str = baseResponse.m_strMessage;
                if (!TextUtils.isEmpty(str) && str.contains(UserAlbumListActivity.this.getResources().getString(R.string.success_str))) {
                    ToastUtil.m3821a(UserAlbumListActivity.this.getApplicationContext(), str);
                    UserAlbumListActivity userAlbumListActivity = UserAlbumListActivity.this;
                    userAlbumListActivity.getAlbumList(userAlbumListActivity.mRefreshLayout, true, 1);
                }
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onBefore(Request aaVar, int i) {
                super.onBefore(aaVar, i);
                UserAlbumListActivity.this.showLoadingDialog();
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onAfter(int i) {
                super.onAfter(i);
                UserAlbumListActivity.this.dismissLoadingDialog();
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(UserAlbumListActivity.this.getApplicationContext(), (int) R.string.system_error);
            }
        });
    }
}

package com.blmvl.blvl.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.CreateCourseAdapter;
import com.blmvl.blvl.bean.CreateCourseBean;
import com.blmvl.blvl.bean.CreateCourseItemBean;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;

/* loaded from: classes.dex */
public class CreateCourseActivity extends AbsActivity implements OnRefreshListener {

    /* renamed from: b */
    public RecyclerView f418b;

    /* renamed from: c */
    public CreateCourseAdapter f419c;

    /* renamed from: d */
    public SmartRefreshLayout f420d;

    /* renamed from: e */
    public MultipleStatusLayout f421e;

    /* renamed from: com.blmvl.blvl.activity.CreateCourseActivity$a */
    /* loaded from: classes.dex */
    public class C0602a extends RecyclerView.ItemDecoration {

        /* renamed from: a */
        public int f422a = 0;

        public C0602a() {
        }

        @Override // android.support.p004v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            try {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                CreateCourseAdapter createCourseAdapter = (CreateCourseAdapter) recyclerView.getAdapter();
                if (createCourseAdapter != null) {
                    int itemViewType = createCourseAdapter.getItemViewType(childAdapterPosition);
                    int i = 0;
                    int i2 = childAdapterPosition - 1;
                    if (i2 >= 0) {
                        i = createCourseAdapter.getItemViewType(i2);
                    }
                    if (itemViewType == 2) {
                        if (i != 2) {
                            this.f422a = childAdapterPosition;
                        }
                        if ((childAdapterPosition - this.f422a) % 2 == 0) {
                            rect.left = DpUtil.m9101a(CreateCourseActivity.this, 15);
                            rect.right = DpUtil.m9101a(CreateCourseActivity.this, 15) / 2;
                            return;
                        }
                        rect.left = DpUtil.m9101a(CreateCourseActivity.this, 15) / 2;
                        rect.right = DpUtil.m9101a(CreateCourseActivity.this, 15);
                    } else if (itemViewType == 3) {
                        rect.left = DpUtil.m9101a(CreateCourseActivity.this, 15);
                        rect.right = DpUtil.m9101a(CreateCourseActivity.this, 15);
                        rect.bottom = DpUtil.m9101a(CreateCourseActivity.this, 15);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.CreateCourseActivity$b */
    /* loaded from: classes.dex */
    public class C0603b extends GridLayoutManager.SpanSizeLookup {
        public C0603b() {
        }

        @Override // android.support.p004v7.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i) {
            return CreateCourseActivity.this.f419c.getItemViewType(i) == 2 ? 1 : 2;
        }
    }

    /* renamed from: com.blmvl.blvl.activity.CreateCourseActivity$c */
    /* loaded from: classes.dex */
    public class C0604c extends HttpCallback {
        public C0604c() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            try {
                if (CreateCourseActivity.this.f419c.getItemCount() == 0) {
                    CreateCourseActivity.this.f421e.m20128d();
                }
                CreateCourseActivity.this.f420d.m18524d();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            try {
                CreateCourseActivity.this.f420d.m18524d();
                if (CreateCourseActivity.this.f419c.getItemCount() == 0) {
                    CreateCourseActivity.this.f421e.m20128d();
                }
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.m9102c(CreateCourseActivity.this, str);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            try {
                if (CreateCourseActivity.this.f419c.getItemCount() == 0) {
                    CreateCourseActivity.this.f421e.m20124f();
                }
                CreateCourseActivity.this.f420d.m18524d();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                CreateCourseActivity.this.f420d.m18524d();
                CreateCourseActivity.this.f419c.clear();
                for (CreateCourseBean createCourseBean : JSON.parseArray(str, CreateCourseBean.class)) {
                    createCourseBean.setViewRenderType(1);
                    CreateCourseActivity.this.f419c.addItem(createCourseBean);
                    for (CreateCourseItemBean createCourseItemBean : createCourseBean.getItem()) {
                        if (createCourseBean.getType().equals("raiders")) {
                            createCourseItemBean.setViewRenderType(2);
                        } else {
                            createCourseItemBean.setViewRenderType(3);
                        }
                        CreateCourseActivity.this.f419c.addItem(createCourseItemBean);
                    }
                }
                if (CreateCourseActivity.this.f419c.getItemCount() == 0) {
                    CreateCourseActivity.this.f421e.m20131c();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: G */
    public final void m21221G() {
        this.f421e.m20141a();
        HttpUtil.m9677h(new C0604c());
    }

    /* renamed from: N */
    public final void m21220N() {
        this.f418b = (RecyclerView) findViewById(R.id.recyclerView);
        this.f418b.setItemAnimator(new DefaultItemAnimator());
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        this.f418b.setLayoutManager(gridLayoutManager);
        this.f418b.addItemDecoration(new C0602a());
        this.f419c = new CreateCourseAdapter();
        this.f418b.setAdapter(this.f419c);
        gridLayoutManager.setSpanSizeLookup(new C0603b());
        this.f421e = (MultipleStatusLayout) findViewById(R.id.multipleStatusLayout);
        this.f420d = (SmartRefreshLayout) findViewById(R.id.smartRefreshLayout);
        this.f420d.m18540a(SmartRefreshLayoutUtil.m9579b(this));
        this.f420d.m18537a(this);
        this.f420d.m18551a();
        LogUtil.m9410a("BL_CREATE_COURSE_PAGE");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_create_course;
    }

    /* renamed from: a */
    public static void m21219a(Context context) {
        context.startActivity(new Intent(context, CreateCourseActivity.class));
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m21221G();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m21291d(getString(R.string.str_create_course));
        m21220N();
    }
}

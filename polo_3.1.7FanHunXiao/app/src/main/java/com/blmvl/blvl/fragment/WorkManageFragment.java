package com.blmvl.blvl.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.WorkManageAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.blmvl.blvl.bean.VideoShelfEvent;
import com.blmvl.blvl.bean.VideoTopEvent;
import com.blmvl.blvl.event.ChangeVideoEvent;
import com.blmvl.blvl.event.PositionChangeEvent;
import com.blmvl.blvl.fragment.WorkManageFragment;
import com.blmvl.blvl.view.CenterAlignImageSpan;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.MultipleStatusLayout;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import me.pzyhe.gdlrup.R;
import org.greenrobot.eventbus.ThreadMode;
import p067e.p103c.p104a.p108f.WorkManageActionDialog;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.Constants;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.JumpUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.SmartRefreshLayoutUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.InputMethodUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p282r.p283a.p284a.p285a.RefreshLayout;
import p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshListener;
import p067e.p282r.p283a.p284a.p289e.OnRefreshLoadMoreListener;
import p522h.p523a.p524a.EventBus;
import p522h.p523a.p524a.Subscribe;

/* loaded from: classes.dex */
public class WorkManageFragment extends AbsLazyFragment implements OnRefreshListener, OnRefreshLoadMoreListener, WorkManageAdapter.AbstractC0717a {

    /* renamed from: e */
    public RecyclerView f1449e;

    /* renamed from: f */
    public SmartRefreshLayout f1450f;

    /* renamed from: g */
    public WorkManageAdapter f1451g;

    /* renamed from: h */
    public MultipleStatusLayout f1452h;

    /* renamed from: i */
    public boolean f1453i = false;

    /* renamed from: j */
    public int f1454j = 1;

    /* renamed from: k */
    public boolean f1455k = true;

    /* renamed from: l */
    public String f1456l;

    /* renamed from: m */
    public int f1457m;

    /* renamed from: n */
    public int f1458n;

    /* renamed from: o */
    public EditText f1459o;

    /* renamed from: p */
    public String f1460p;

    /* renamed from: com.blmvl.blvl.fragment.WorkManageFragment$a */
    /* loaded from: classes.dex */
    public class C0797a extends RecyclerView.OnScrollListener {

        /* renamed from: a */
        public final /* synthetic */ LinearLayoutManager f1461a;

        public C0797a(LinearLayoutManager linearLayoutManager) {
            this.f1461a = linearLayoutManager;
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            try {
                if (WorkManageFragment.this.f1451g.getItemCount() - this.f1461a.findLastVisibleItemPosition() < 4) {
                    WorkManageFragment.this.m20201A();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.WorkManageFragment$b */
    /* loaded from: classes.dex */
    public class C0798b implements TextView.OnEditorActionListener {
        public C0798b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
            if (i != 3) {
                return false;
            }
            HttpUtil.m9735b(WorkManageFragment.this.f1456l);
            WorkManageFragment.this.m20180w();
            return true;
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.WorkManageFragment$c */
    /* loaded from: classes.dex */
    public class C0799c implements TextWatcher {
        public C0799c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (TextUtils.isEmpty(charSequence.toString())) {
                HttpUtil.m9735b(WorkManageFragment.this.f1456l);
                WorkManageFragment.this.m20193a("");
            }
        }
    }

    /* renamed from: com.blmvl.blvl.fragment.WorkManageFragment$d */
    /* loaded from: classes.dex */
    public class C0800d extends HttpCallback {
        public C0800d() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            WorkManageFragment.this.m20181v();
            if (WorkManageFragment.this.f1451g.getItemCount() == 0) {
                WorkManageFragment.this.f1452h.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            WorkManageFragment.this.m20181v();
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(WorkManageFragment.this.getContext(), str);
            }
            if (WorkManageFragment.this.f1451g.getItemCount() == 0) {
                WorkManageFragment.this.f1452h.m20128d();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            WorkManageFragment.this.m20181v();
            if (WorkManageFragment.this.f1451g.getItemCount() == 0) {
                WorkManageFragment.this.f1452h.m20124f();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                WorkManageFragment.this.m20181v();
                if (!TextUtils.isEmpty(str)) {
                    List parseArray = JSON.parseArray(str, VideoBean.class);
                    if (parseArray == null || parseArray.isEmpty()) {
                        if (WorkManageFragment.this.f1454j == 1) {
                            WorkManageFragment.this.f1451g.clear();
                        }
                        WorkManageFragment.this.f1450f.m18522d(false);
                        WorkManageFragment.this.f1450f.m18515g();
                        WorkManageFragment.this.f1455k = false;
                    } else {
                        if (WorkManageFragment.this.f1454j == 1) {
                            WorkManageFragment.this.f1451g.refreshAddItems(parseArray);
                        } else {
                            WorkManageFragment.this.f1451g.addItems(parseArray);
                        }
                        WorkManageFragment.m20184g(WorkManageFragment.this);
                    }
                }
                if (WorkManageFragment.this.f1451g.getItemCount() == 0) {
                    WorkManageFragment.this.f1452h.m20131c();
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (WorkManageFragment.this.f1451g.getItemCount() == 0) {
                    WorkManageFragment.this.f1452h.m20128d();
                }
            }
        }
    }

    /* renamed from: g */
    public static /* synthetic */ int m20184g(WorkManageFragment workManageFragment) {
        int i = workManageFragment.f1454j;
        workManageFragment.f1454j = i + 1;
        return i;
    }

    /* renamed from: A */
    public final void m20201A() {
        if (!this.f1453i && this.f1455k) {
            this.f1453i = true;
            m20179x();
        }
    }

    /* renamed from: D */
    public final void m20200D() {
        if (!this.f1453i) {
            this.f1453i = true;
            this.f1454j = 1;
            this.f1450f.m18522d(true);
            this.f1450f.m18515g();
            this.f1455k = true;
            m20179x();
        }
    }

    /* renamed from: E */
    public final void m20199E() {
        if (this.f1457m == 1) {
            this.f1459o.setVisibility(0);
            String format = String.format("  %s", getResources().getString(R.string.str_personal_video_search_hint));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(format);
            Drawable drawable = ContextCompat.getDrawable((Context) Objects.requireNonNull(getContext()), R.mipmap.ic_search);
            if (drawable != null) {
                drawable.setBounds(0, 0, DpUtil.m9101a(getContext(), 12), DpUtil.m9101a(getContext(), 12));
                spannableStringBuilder.setSpan(new CenterAlignImageSpan(drawable, 1), 0, 1, 17);
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-5000269), 2, format.length(), 33);
            this.f1459o.setHint(spannableStringBuilder);
        } else {
            this.f1459o.setVisibility(8);
        }
        this.f1459o.setOnEditorActionListener(new C0798b());
        this.f1459o.addTextChangedListener(new C0799c());
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        try {
            if (getArguments() != null) {
                this.f1457m = getArguments().getInt("type");
                if (this.f1457m == 1) {
                    this.f1456l = "/api/works/release";
                    this.f1458n = 18;
                    LogUtil.m9410a("BL_WORK_MANAGE_RELEASE_PAGE");
                } else if (this.f1457m == 2) {
                    this.f1456l = "/api/works/wait";
                    LogUtil.m9410a("BL_WORK_MANAGE_WAIT_PAGE");
                } else if (this.f1457m == 3) {
                    this.f1456l = "/api/works/reject";
                    LogUtil.m9410a("BL_WORK_MANAGE_REJECT_PAGE");
                } else if (this.f1457m == 4) {
                    this.f1456l = "/api/works/hide";
                    this.f1458n = 19;
                    LogUtil.m9410a("BL_WORK_MANAGE_HIDE_PAGE");
                }
                m20192b(view);
                EventBus.m309d().m310c(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChangeVideoEvent(ChangeVideoEvent changeVideoEvent) {
        ArrayList arrayList;
        try {
            if (!(this.f1451g == null || this.f1451g.getItems() == null || (arrayList = (ArrayList) this.f1451g.getItems()) == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (arrayList.get(i) != null && ((VideoBean) arrayList.get(i)).getId() == changeVideoEvent.getVid()) {
                        this.f1451g.setItem(i, changeVideoEvent.getItem());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        HttpUtil.m9735b(this.f1456l);
        Constants.f13019a = "";
        EventBus.m309d().m308d(this);
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        SmartRefreshLayout smartRefreshLayout = this.f1450f;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.m18551a();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPositionChangeEvent(PositionChangeEvent positionChangeEvent) {
        try {
            if (positionChangeEvent.getFrom() == this.f1458n) {
                this.f1449e.smoothScrollToPosition(positionChangeEvent.getPosition());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onVideoShelfEvent(VideoShelfEvent videoShelfEvent) {
        try {
            if (videoShelfEvent.getType() == this.f1457m) {
                this.f1451g.clearItems();
                m20200D();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onVideoTopEvent(VideoTopEvent videoTopEvent) {
        ArrayList arrayList;
        try {
            if (!(videoTopEvent.getType() != this.f1457m || (arrayList = (ArrayList) this.f1451g.getItems()) == null || arrayList.isEmpty())) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (((VideoBean) arrayList.get(i)).getId() == videoTopEvent.getId()) {
                        ((VideoBean) arrayList.get(i)).setIs_top(videoTopEvent.getTop());
                        this.f1451g.notifyItemChanged(i);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.fragment_work_manage;
    }

    /* renamed from: v */
    public final void m20181v() {
        this.f1453i = false;
        this.f1450f.m18524d();
        this.f1450f.m18534b();
    }

    /* renamed from: w */
    public final void m20180w() {
        String trim = this.f1459o.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m9102c(getContext(), ((Context) Objects.requireNonNull(getContext())).getResources().getString(R.string.key_word_empty_hint));
        } else {
            m20193a(trim);
        }
    }

    /* renamed from: x */
    public final void m20179x() {
        this.f1452h.m20141a();
        HttpUtil.m9757a(this.f1456l, this.f1460p, this.f1454j, new C0800d());
    }

    /* renamed from: b */
    public final void m20192b(View view) {
        this.f1449e = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f1450f = (SmartRefreshLayout) view.findViewById(R.id.smartRefreshLayout);
        this.f1450f.m18540a(SmartRefreshLayoutUtil.m9579b(getContext()));
        this.f1450f.m18542a(SmartRefreshLayoutUtil.m9581a(getContext()));
        this.f1450f.m18537a((OnRefreshListener) this);
        this.f1450f.m18538a((OnLoadMoreListener) this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f1449e.setLayoutManager(linearLayoutManager);
        this.f1451g = new WorkManageAdapter();
        this.f1451g.m20584a(this.f1457m);
        this.f1451g.setOnMoreClickListener(this);
        this.f1449e.setAdapter(this.f1451g);
        this.f1449e.addOnScrollListener(new C0797a(linearLayoutManager));
        this.f1451g.setOnItemClickListener(new BaseListViewAdapter.AbstractC0888a() { // from class: e.c.a.g.q0
            @Override // com.comod.baselib.list.BaseListViewAdapter.AbstractC0888a
            /* renamed from: a */
            public final void mo9802a(View view2, Object obj, int i) {
                WorkManageFragment.this.m20191b(view2, (VideoBean) obj, i);
            }
        });
        this.f1452h = (MultipleStatusLayout) view.findViewById(R.id.multipleStatusLayout);
        this.f1452h.setOnRetryClickListener(new View.OnClickListener() { // from class: e.c.a.g.r0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WorkManageFragment.this.m20189c(view2);
            }
        });
        this.f1459o = (EditText) view.findViewById(R.id.et_search);
        m20199E();
    }

    /* renamed from: c */
    public /* synthetic */ void m20189c(View view) {
        this.f1450f.m18551a();
    }

    /* renamed from: a */
    public static WorkManageFragment m20198a(int i) {
        WorkManageFragment workManageFragment = new WorkManageFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        workManageFragment.setArguments(bundle);
        return workManageFragment;
    }

    /* renamed from: a */
    public final void m20193a(String str) {
        this.f1460p = str;
        Constants.f13019a = str;
        InputMethodUtil.m9082a((Context) Objects.requireNonNull(getContext()), this.f1459o);
        this.f1449e.smoothScrollToPosition(0);
        this.f1450f.m18551a();
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnLoadMoreListener
    /* renamed from: a */
    public void mo4730a(@NonNull RefreshLayout jVar) {
        m20201A();
    }

    @Override // com.blmvl.blvl.adapter.WorkManageAdapter.AbstractC0717a
    /* renamed from: a */
    public void mo20197a(View view, VideoBean videoBean, int i) {
        try {
            DialogUtil.m9457a(getContext(), new WorkManageActionDialog((Context) Objects.requireNonNull(getActivity()), videoBean, this.f1457m));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m20191b(View view, VideoBean videoBean, int i) {
        try {
            if (videoBean.getStatus() != 1) {
                ToastUtil.m9102c(getContext(), getContext().getString(R.string.str_can_not_view_video));
            } else if (ObjUtil.m9224a(videoBean)) {
                JumpUtil.m9417a().m9414a(getContext(), videoBean.getId());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p282r.p283a.p284a.p289e.OnRefreshListener
    /* renamed from: b */
    public void mo4721b(@NonNull RefreshLayout jVar) {
        m20200D();
    }
}

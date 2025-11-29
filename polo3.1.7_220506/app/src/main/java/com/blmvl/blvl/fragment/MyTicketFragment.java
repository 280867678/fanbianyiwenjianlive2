package com.blmvl.blvl.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.bean.MyTicketBean;
import com.comod.baselib.fragment.AbsLazyFragment;
import com.comod.baselib.util.SpacesItemDecoration;
import com.lzy.okgo.model.HttpParams;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p067e.p103c.p104a.p107e.MyTicketVHDelegate;
import p067e.p103c.p104a.p113k.RecyclerViewHelper;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ApiUrlUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.ObjUtil;
import us.ceubf.qeqeff.R;

/* loaded from: classes.dex */
public class MyTicketFragment extends AbsLazyFragment {

    /* renamed from: e */
    public RecyclerViewHelper f1276e;

    /* renamed from: f */
    public String f1277f;

    /* renamed from: g */
    public String f1278g;

    /* renamed from: com.blmvl.blvl.fragment.MyTicketFragment$a */
    /* loaded from: classes.dex */
    public class C0764a extends RecyclerViewHelper<MyTicketBean> {
        public C0764a(Context context, View view) {
            super(context, view);
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public List<MyTicketBean> mo9379a(String str) {
            ArrayList arrayList = new ArrayList();
            try {
                return !TextUtils.isEmpty(str) ? JSON.parseArray(str, MyTicketBean.class) : arrayList;
            } catch (Exception e) {
                e.printStackTrace();
                return arrayList;
            }
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public VHDelegateImpl<MyTicketBean> mo9376b(int i) {
            return new MyTicketVHDelegate();
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: c */
        public int mo9374c() {
            return R.layout.item_my_ticket_default;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: e */
        public RecyclerView.ItemDecoration mo9369e() {
            return new SpacesItemDecoration(DpUtil.m9101a((Context) Objects.requireNonNull(MyTicketFragment.this.getContext()), 12));
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: p */
        public String mo9357p() {
            return MyTicketFragment.this.f1278g;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: s */
        public boolean mo9354s() {
            return true;
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: b */
        public String mo9377b() {
            return ApiUrlUtil.m9219a("/api/users/myMvTicket");
        }

        @Override // p067e.p103c.p104a.p113k.RecyclerViewHelper
        /* renamed from: a */
        public void mo9381a(HttpParams httpParams) {
            httpParams.put("type", MyTicketFragment.this.f1277f, new boolean[0]);
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void initView(View view) {
        if (getArguments() != null) {
            int i = getArguments().getInt("key_type");
            if (i == 1) {
                this.f1277f = "all";
                this.f1278g = "getALLMyTicket";
            } else if (i == 2) {
                this.f1277f = "used";
                this.f1278g = "getUsedMyTicket";
            } else if (i == 3) {
                this.f1277f = "timeout";
                this.f1278g = "getExpiredMyTicket";
            }
            this.f1276e = new C0764a(getContext(), view);
        }
    }

    @Override // android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (ObjUtil.m9224a(this.f1276e)) {
            this.f1276e.m9392C();
        }
    }

    @Override // com.comod.baselib.fragment.AbsLazyFragment
    public void onLazyLoad() {
        if (ObjUtil.m9224a(this.f1276e)) {
            this.f1276e.m9390E();
        }
    }

    @Override // com.comod.baselib.fragment.AbsFragment
    /* renamed from: r */
    public int mo20158r() {
        return R.layout.layout_abs_recyclerview;
    }

    /* renamed from: a */
    public static MyTicketFragment m20392a(int i) {
        MyTicketFragment myTicketFragment = new MyTicketFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_type", i);
        myTicketFragment.setArguments(bundle);
        return myTicketFragment;
    }
}

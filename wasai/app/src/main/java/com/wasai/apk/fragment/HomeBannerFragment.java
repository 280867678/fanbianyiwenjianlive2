package com.wasai.apk.fragment;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.wasai.apk.R;
import com.wasai.apk.view.banner.BannerIndicator;
import com.wasai.apk.view.banner.BannerPager;
import com.wasai.apk.view.recycle.BannerHolder;
import com.wasai.apk.view.recycle.ListTypeAdapter;
import com.wasai.apk.view.recycle.ViewHolder;

/* loaded from: classes2.dex */
public class HomeBannerFragment extends HomeContentFragment {
    private C5764a headerBanner;
    Unbinder unbinder;

    @Override // com.wasai.apk.fragment.HomeContentFragment, com.wasai.apk.base.BaseFragment
    protected int initLayout() {
        return R.layout.fragment_home_banner;
    }

    @Override // com.wasai.apk.base.BaseFragment
    protected void showChanged(boolean z) {
        if (z) {
            this.headerBanner.m4154a(getActivity());
        } else {
            this.headerBanner.m4151c();
        }
    }

    @Override // android.support.p025v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.unbinder.mo4074a();
    }

    @Override // com.wasai.apk.base.BaseFragment, android.support.p025v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.unbinder = ButterKnife.m21582a(this, onCreateView);
        return onCreateView;
    }

    @Override // com.wasai.apk.fragment.HomeContentFragment
    protected void beforeGetData() {
        this.requester.m4021a("queryType", (Object) 1);
    }

    @Override // com.wasai.apk.fragment.HomeContentFragment
    protected ListTypeAdapter.C6134a createHeader() {
        C5764a aVar = new C5764a(getActivity());
        this.headerBanner = aVar;
        return aVar;
    }

    @Override // com.wasai.apk.fragment.HomeContentFragment
    public void refresh() {
        super.refresh();
        C5764a aVar = this.headerBanner;
        if (aVar != null) {
            aVar.m4155a();
        }
    }

    /* renamed from: com.wasai.apk.fragment.HomeBannerFragment$a */
    /* loaded from: classes2.dex */
    private static class C5764a extends ListTypeAdapter.C6134a {

        /* renamed from: a */
        private BannerHolder f22468a;

        /* renamed from: e */
        private Activity f22469e;

        C5764a(Activity activity) {
            super(R.layout.header_banner);
            this.f22469e = activity;
        }

        @Override // com.wasai.apk.view.recycle.ListTypeAdapter.C6134a
        /* renamed from: a */
        public ViewHolder mo3480a(ViewGroup viewGroup, int i) {
            ViewHolder a = super.mo3480a(viewGroup, i);
            this.f22468a = new BannerHolder((BannerPager) a.itemView.findViewById(R.id.banner), (BannerIndicator) a.itemView.findViewById(R.id.indicator));
            this.f22468a.m3495a(this.f22469e);
            return a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m4154a(Activity activity) {
            BannerHolder bVar = this.f22468a;
            if (bVar != null) {
                bVar.m3495a(activity);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public void m4151c() {
            BannerHolder bVar = this.f22468a;
            if (bVar != null) {
                bVar.m3496a();
            }
        }

        /* renamed from: a */
        public void m4155a() {
            BannerHolder bVar = this.f22468a;
            if (bVar != null) {
                bVar.m3491b(this.f22469e);
            }
        }
    }
}

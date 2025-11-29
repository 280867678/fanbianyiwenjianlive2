package com.limit.cache.p348ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.C3563k;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.bumptech.glide.load.p285q.p286d.C3852i;
import com.bumptech.glide.p296r.C3985f;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.p341d.C5470e0;
import com.p490wr.p491xf0493707.R;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1457d;
import p421e.p422a.p423a.p424a.C7420b;
import p426f.C7487r;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.fragment.StarTopPicFragment */
/* loaded from: classes.dex */
public final class StarTopPicFragment extends BaseFragment {

    /* renamed from: c */
    public static final C5761a f23780c = new C5761a(null);

    /* renamed from: com.limit.cache.ui.fragment.StarTopPicFragment$a */
    /* loaded from: classes.dex */
    public static final class C5761a {
        private C5761a() {
        }

        public /* synthetic */ C5761a(C7598g c7598g) {
            this();
        }

        /* renamed from: a */
        public final StarTopPicFragment m7255a(String str) {
            C7603l.m1980e(str, "picUrl");
            StarTopPicFragment starTopPicFragment = new StarTopPicFragment();
            Bundle bundle = new Bundle();
            bundle.putString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str);
            C7487r c7487r = C7487r.f29901a;
            starTopPicFragment.setArguments(bundle);
            return starTopPicFragment;
        }
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        C7603l.m1980e(obj, "event");
        if (obj instanceof C5470e0) {
            View view = getView();
            ((ImageView) (view == null ? null : view.findViewById(R$id.imageClear))).setImageAlpha((int) (((C5470e0) obj).m8346a() * 255));
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C8162c.m177c().m164p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7603l.m1980e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_star_top_pic, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        C7603l.m1980e(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL)) != null) {
            str = string;
        }
        C3563k mo8413a = ComponentCallbacks2C3509c.m15083u(ApplicationC5437b.f23061h).mo8358w(new ImageModel(str)).mo8397h().mo8413a(C3985f.m13994q0(new C7420b(25, 1)));
        View view2 = getView();
        View view3 = null;
        mo8413a.m14929B0((ImageView) (view2 == null ? null : view2.findViewById(R$id.imageBlur)));
        C1457d.C1458a c1458a = C1457d.f6844a;
        View view4 = getView();
        if (view4 != null) {
            view3 = view4.findViewById(R$id.imageClear);
        }
        c1458a.m21747d((ImageView) view3, str, new C3852i());
    }
}

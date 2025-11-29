package com.limit.cache.p342ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.C3490k;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.bumptech.glide.load.p280q.p281d.C3779i;
import com.bumptech.glide.p291r.C3912f;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.p336d.C5406z;
import com.p481cw.p482x173d658.R;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1445c;
import p416e.p417a.p418a.p419a.C7078b;
import p421f.C7145r;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.fragment.StarTopPicFragment */
/* loaded from: classes.dex */
public final class StarTopPicFragment extends BaseFragment {

    /* renamed from: c */
    public static final C5599a f23369c = new C5599a(null);

    /* renamed from: com.limit.cache.ui.fragment.StarTopPicFragment$a */
    /* loaded from: classes.dex */
    public static final class C5599a {
        private C5599a() {
        }

        public /* synthetic */ C5599a(C7256g c7256g) {
            this();
        }

        /* renamed from: a */
        public final StarTopPicFragment m6701a(String str) {
            C7261l.m1863e(str, "picUrl");
            StarTopPicFragment starTopPicFragment = new StarTopPicFragment();
            Bundle bundle = new Bundle();
            bundle.putString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str);
            C7145r c7145r = C7145r.f29143a;
            starTopPicFragment.setArguments(bundle);
            return starTopPicFragment;
        }
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        C7261l.m1863e(obj, "event");
        if (obj instanceof C5406z) {
            View view = getView();
            ((ImageView) (view == null ? null : view.findViewById(R$id.imageClear))).setImageAlpha((int) (((C5406z) obj).m7375a() * 255));
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7786c.m177c().m164p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7261l.m1863e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_star_top_pic, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        C7261l.m1863e(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL)) != null) {
            str = string;
        }
        C3490k mo7597a = ComponentCallbacks2C3436c.m14172u(ApplicationC5344b.f22811h).mo7549w(new ImageModel(str)).mo7583g().mo7597a(C3912f.m13083o0(new C7078b(25, 1)));
        View view2 = getView();
        View view3 = null;
        mo7597a.m14006z0((ImageView) (view2 == null ? null : view2.findViewById(R$id.imageBlur)));
        C1445c.C1446a c1446a = C1445c.f6845a;
        View view4 = getView();
        if (view4 != null) {
            view3 = view4.findViewById(R$id.imageClear);
        }
        c1446a.m20704d((ImageView) view3, str, new C3779i());
    }
}

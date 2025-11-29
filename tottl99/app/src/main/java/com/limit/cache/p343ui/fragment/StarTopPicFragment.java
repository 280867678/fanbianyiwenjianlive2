package com.limit.cache.p343ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.basics.frame.base.BaseFragment;
import com.basics.frame.bean.ImageModel;
import com.bumptech.glide.C3472k;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.bumptech.glide.load.p281q.p282d.C3761i;
import com.bumptech.glide.p292r.C3894f;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.p337d.C5381z;
import com.p486fq.p000x2d5a7ca1.R;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1427c;
import p418e.p419a.p420a.p421a.C7051b;
import p423f.C7118r;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: com.limit.cache.ui.fragment.StarTopPicFragment */
/* loaded from: classes.dex */
public final class StarTopPicFragment extends BaseFragment {

    /* renamed from: c */
    public static final C5573a f21217c = new C5573a(null);

    /* renamed from: com.limit.cache.ui.fragment.StarTopPicFragment$a */
    /* loaded from: classes.dex */
    public static final class C5573a {
        private C5573a() {
        }

        public /* synthetic */ C5573a(C7229g c7229g) {
            this();
        }

        /* renamed from: a */
        public final StarTopPicFragment mo21261a(String str) {
            C7234l.m30617e(str, "picUrl");
            StarTopPicFragment starTopPicFragment = new StarTopPicFragment();
            Bundle bundle = new Bundle();
            bundle.putString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL, str);
            C7118r c7118r = C7118r.f26294a;
            starTopPicFragment.setArguments(bundle);
            return starTopPicFragment;
        }
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void eventReceiver(Object obj) {
        C7234l.m30617e(obj, "event");
        if (obj instanceof C5381z) {
            View view = getView();
            ((ImageView) (view == null ? null : view.findViewById(R$id.imageClear))).setImageAlpha((int) (((C5381z) obj).mo20874a() * 255));
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C7759c.m32683c().mo26426p(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C7234l.m30617e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_star_top_pic, viewGroup, false);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        C7234l.m30617e(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString(IjkMediaPlayer.OnNativeInvokeListener.ARG_URL)) != null) {
            str = string;
        }
        C3472k mo12899a = ComponentCallbacks2C3418c.m15647u(ApplicationC5319b.f20658h).mo12932w(new ImageModel(str)).mo13626g().mo12899a(C3894f.m17276o0(new C7051b(25, 1)));
        View view2 = getView();
        View view3 = null;
        mo12899a.mo12907z0((ImageView) (view2 == null ? null : view2.findViewById(R$id.imageBlur)));
        C1427c.C1428a c1428a = C1427c.f6839a;
        View view4 = getView();
        if (view4 != null) {
            view3 = view4.findViewById(R$id.imageClear);
        }
        c1428a.mo6740d((ImageView) view3, str, new C3761i());
    }
}

package com.limit.cache.p345g;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.CheckBox;
import android.widget.ImageView;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.PromoLink;
import com.blankj.utilcode.util.C3476p;
import com.limit.cache.bean.CacheUrl;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p345g.C5630j;
import com.limit.cache.p347i.AbstractC5696f;
import com.p490wr.p491xf0493707.R;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.List;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1493w;

/* renamed from: com.limit.cache.g.j */
/* loaded from: classes.dex */
public class C5630j {

    /* renamed from: a */
    private AbstractC5696f f23461a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.j$a */
    /* loaded from: classes.dex */
    public class C5631a extends AbstractC5583c<PromoLink> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5631a(Activity activity, boolean z) {
            super(activity, z);
            C5630j.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(PromoLink promoLink) {
            C5630j.this.f23461a.mo7172D(promoLink);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.j$b */
    /* loaded from: classes.dex */
    public class C5632b extends AbstractC5583c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5632b(Activity activity, boolean z) {
            super(activity, z);
            C5630j.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ListEntity<Movies> listEntity) {
            List<Movies> list = listEntity.getList();
            if (list != null) {
                C5630j.this.f23461a.mo7171J(list);
            }
        }
    }

    /* renamed from: com.limit.cache.g.j$c */
    /* loaded from: classes.dex */
    public class C5633c implements C3476p.AbstractC3478b {

        /* renamed from: a */
        final /* synthetic */ Activity f23464a;

        /* renamed from: b */
        final /* synthetic */ String f23465b;

        /* renamed from: c */
        final /* synthetic */ ImageView f23466c;

        C5633c(Activity activity, String str, ImageView imageView) {
            C5630j.this = r1;
            this.f23464a = activity;
            this.f23465b = str;
            this.f23466c = imageView;
        }

        /* renamed from: c */
        public /* synthetic */ void m7739d(CheckBox checkBox, Activity activity, String str, ImageView imageView, DialogInterface dialogInterface, int i) {
            C5479l.m8262P(checkBox.isChecked());
            C5630j.this.m7748c(activity, str, imageView);
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            if (NetworkUtils.isWifiConnected(this.f23464a) || C5479l.m8243s()) {
                C5630j.this.m7748c(this.f23464a, this.f23465b, this.f23466c);
                return;
            }
            final CheckBox checkBox = new CheckBox(this.f23464a);
            checkBox.setText(R.string.remember_choice);
            AlertDialog.Builder view = new AlertDialog.Builder(this.f23464a).setMessage(this.f23464a.getResources().getString(R.string.download_tips)).setView(checkBox);
            String string = this.f23464a.getResources().getString(R.string.download_confirm);
            final Activity activity = this.f23464a;
            final String str = this.f23465b;
            final ImageView imageView = this.f23466c;
            view.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: com.limit.cache.g.a
                {
                    C5630j.C5633c.this = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C5630j.C5633c.this.m7739d(checkBox, activity, str, imageView, dialogInterface, i);
                }
            }).setNegativeButton(this.f23464a.getResources().getString(R.string.download_cancel), DialogInterface$OnClickListenerC5605b.f23441a).create().show();
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            C1467b0.m21713e(this.f23464a, "没有存储权限，无法缓存影片");
            this.f23466c.setEnabled(true);
        }
    }

    /* renamed from: com.limit.cache.g.j$d */
    /* loaded from: classes.dex */
    public class C5634d extends AbstractC5583c<CacheUrl> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5634d(Activity activity, boolean z) {
            super(activity, z);
            C5630j.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(CacheUrl cacheUrl) {
            C5630j.this.f23461a.mo7151v(cacheUrl);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.j$e */
    /* loaded from: classes.dex */
    public class C5635e extends AbstractC5583c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5635e(Activity activity, boolean z) {
            super(activity, z);
            C5630j.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C5630j.this.f23461a.mo7152r();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.j$f */
    /* loaded from: classes.dex */
    public class C5636f extends AbstractC5583c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5636f(Activity activity, boolean z) {
            super(activity, z);
            C5630j.this = r1;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C5630j.this.f23461a.mo7150z();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.j$g */
    /* loaded from: classes.dex */
    public class C5637g extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ int f23471d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5637g(Activity activity, boolean z, int i) {
            super(activity, z);
            C5630j.this = r1;
            this.f23471d = i;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C5630j.this.f23461a.mo7173C(this.f23471d);
        }
    }

    public C5630j(AbstractC5696f abstractC5696f) {
        this.f23461a = abstractC5696f;
    }

    /* renamed from: b */
    public void m7749b(String str, Activity activity, ImageView imageView) {
        imageView.setEnabled(false);
        C3476p.m15173x("STORAGE").m15183n(new C5633c(activity, str, imageView)).m15171z();
    }

    /* renamed from: c */
    public void m7748c(Activity activity, String str, ImageView imageView) {
        C5594i.m7839b().m7918b0(str).m2583k(C1493w.m21634f((RxAppCompatActivity) activity)).mo2505d(new C5634d(activity, true));
    }

    /* renamed from: d */
    public void m7747d(int i, int i2) {
        AbstractC5582b m7839b = C5594i.m7839b();
        m7839b.m7958I(i + "").m2583k(C1493w.m21633g((RxFragment) this.f23461a)).mo2505d(new C5637g(((RxFragment) this.f23461a).getActivity(), true, i2));
    }

    /* renamed from: e */
    public void m7746e(String str) {
        C5594i.m7839b().m7873q0(str).m2583k(C1493w.m21633g((RxFragment) this.f23461a)).mo2505d(new C5636f(((RxFragment) this.f23461a).getActivity(), true));
    }

    /* renamed from: f */
    public void m7745f(int i, String str, boolean z) {
        C5594i.m7839b().m7953K0(i, str).m2583k(C1493w.m21633g((RxFragment) this.f23461a)).mo2505d(new C5632b(((RxFragment) this.f23461a).getActivity(), z));
    }

    /* renamed from: g */
    public void m7744g() {
        C5594i.m7839b().m7884m1().m2583k(C1493w.m21633g((RxFragment) this.f23461a)).mo2505d(new C5631a(((RxFragment) this.f23461a).getActivity(), true));
    }

    /* renamed from: h */
    public void m7743h(String str) {
        C5594i.m7839b().m7973A0(str, 1).m2583k(C1493w.m21633g((RxFragment) this.f23461a)).mo2505d(new C5635e(((RxFragment) this.f23461a).getActivity(), false));
    }
}

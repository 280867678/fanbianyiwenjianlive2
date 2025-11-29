package com.limit.cache.p339g;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.CheckBox;
import android.widget.ImageView;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.PromoLink;
import com.blankj.utilcode.util.C3403p;
import com.limit.cache.bean.CacheUrl;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p339g.C5503h;
import com.limit.cache.p341i.AbstractC5558d;
import com.p481cw.p482x173d658.R;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.List;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;

/* renamed from: com.limit.cache.g.h */
/* loaded from: classes.dex */
public class C5503h {

    /* renamed from: a */
    private AbstractC5558d f23138a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.h$a */
    /* loaded from: classes.dex */
    public class C5504a extends AbstractC5471c<PromoLink> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5504a(Activity activity, boolean z) {
            super(activity, z);
            C5503h.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(PromoLink promoLink) {
            C5503h.this.f23138a.mo6618B(promoLink);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.h$b */
    /* loaded from: classes.dex */
    public class C5505b extends AbstractC5471c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5505b(Activity activity, boolean z) {
            super(activity, z);
            C5503h.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<Movies> listEntity) {
            List<Movies> list = listEntity.getList();
            if (list != null) {
                C5503h.this.f23138a.mo6617G(list);
            }
        }
    }

    /* renamed from: com.limit.cache.g.h$c */
    /* loaded from: classes.dex */
    public class C5506c implements C3403p.AbstractC3405b {

        /* renamed from: a */
        final /* synthetic */ Activity f23141a;

        /* renamed from: b */
        final /* synthetic */ String f23142b;

        /* renamed from: c */
        final /* synthetic */ ImageView f23143c;

        C5506c(Activity activity, String str, ImageView imageView) {
            C5503h.this = r1;
            this.f23141a = activity;
            this.f23142b = str;
            this.f23143c = imageView;
        }

        /* renamed from: c */
        public /* synthetic */ void m7047d(CheckBox checkBox, Activity activity, String str, ImageView imageView, DialogInterface dialogInterface, int i) {
            C5379k.m7470I(checkBox.isChecked());
            C5503h.this.m7056c(activity, str, imageView);
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: a */
        public void mo5806a(List<String> list) {
            if (NetworkUtils.isWifiConnected(this.f23141a) || C5379k.m7455o()) {
                C5503h.this.m7056c(this.f23141a, this.f23142b, this.f23143c);
                return;
            }
            final CheckBox checkBox = new CheckBox(this.f23141a);
            checkBox.setText(R.string.remember_choice);
            AlertDialog.Builder view = new AlertDialog.Builder(this.f23141a).setMessage(this.f23141a.getResources().getString(R.string.download_tips)).setView(checkBox);
            String string = this.f23141a.getResources().getString(R.string.download_confirm);
            final Activity activity = this.f23141a;
            final String str = this.f23142b;
            final ImageView imageView = this.f23143c;
            view.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: com.limit.cache.g.a
                {
                    C5503h.C5506c.this = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C5503h.C5506c.this.m7047d(checkBox, activity, str, imageView, dialogInterface, i);
                }
            }).setNegativeButton(this.f23141a.getResources().getString(R.string.download_cancel), DialogInterface$OnClickListenerC5484b.f23123a).create().show();
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: b */
        public void mo5805b(List<String> list, List<String> list2) {
            C1483z.m20581e(this.f23141a, "没有存储权限，无法缓存影片");
            this.f23143c.setEnabled(true);
        }
    }

    /* renamed from: com.limit.cache.g.h$d */
    /* loaded from: classes.dex */
    public class C5507d extends AbstractC5471c<CacheUrl> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5507d(Activity activity, boolean z) {
            super(activity, z);
            C5503h.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(CacheUrl cacheUrl) {
            C5503h.this.f23138a.mo6597u(cacheUrl);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.h$e */
    /* loaded from: classes.dex */
    public class C5508e extends AbstractC5471c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5508e(Activity activity, boolean z) {
            super(activity, z);
            C5503h.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            C5503h.this.f23138a.mo6598s();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.h$f */
    /* loaded from: classes.dex */
    public class C5509f extends AbstractC5471c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5509f(Activity activity, boolean z) {
            super(activity, z);
            C5503h.this = r1;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            C5503h.this.f23138a.mo6596z();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.h$g */
    /* loaded from: classes.dex */
    public class C5510g extends AbstractC5471c<Object> {

        /* renamed from: d */
        final /* synthetic */ int f23148d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5510g(Activity activity, boolean z, int i) {
            super(activity, z);
            C5503h.this = r1;
            this.f23148d = i;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            C5503h.this.f23138a.mo6619A(this.f23148d);
        }
    }

    public C5503h(AbstractC5558d abstractC5558d) {
        this.f23138a = abstractC5558d;
    }

    /* renamed from: b */
    public void m7057b(String str, Activity activity, ImageView imageView) {
        imageView.setEnabled(false);
        C3403p.m14262x("STORAGE").m14272n(new C5506c(activity, str, imageView)).m14260z();
    }

    /* renamed from: c */
    public void m7056c(Activity activity, String str, ImageView imageView) {
        C5482i.m7101b().m7181Q(str).m2454k(C1477v.m20621f((RxAppCompatActivity) activity)).mo2376d(new C5507d(activity, true));
    }

    /* renamed from: d */
    public void m7055d(int i, int i2) {
        AbstractC5470b m7101b = C5482i.m7101b();
        m7101b.m7209C(i + "").m2454k(C1477v.m20620g((RxFragment) this.f23138a)).mo2376d(new C5510g(((RxFragment) this.f23138a).getActivity(), true, i2));
    }

    /* renamed from: e */
    public void m7054e(String str) {
        C5482i.m7101b().m7164b0(str).m2454k(C1477v.m20620g((RxFragment) this.f23138a)).mo2376d(new C5509f(((RxFragment) this.f23138a).getActivity(), true));
    }

    /* renamed from: f */
    public void m7053f(int i, String str, boolean z) {
        C5482i.m7101b().m7134q0(i, str).m2454k(C1477v.m20620g((RxFragment) this.f23138a)).mo2376d(new C5505b(((RxFragment) this.f23138a).getActivity(), z));
    }

    /* renamed from: g */
    public void m7052g() {
        C5482i.m7101b().m7182P0().m2454k(C1477v.m20620g((RxFragment) this.f23138a)).mo2376d(new C5504a(((RxFragment) this.f23138a).getActivity(), true));
    }

    /* renamed from: h */
    public void m7051h(String str) {
        C5482i.m7101b().m7146k0(str, 1).m2454k(C1477v.m20620g((RxFragment) this.f23138a)).mo2376d(new C5508e(((RxFragment) this.f23138a).getActivity(), false));
    }
}

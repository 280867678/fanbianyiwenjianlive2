package com.limit.cache.p340g;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.widget.CheckBox;
import android.widget.ImageView;
import com.basics.frame.bean.Movies;
import com.basics.frame.bean.PromoLink;
import com.blankj.utilcode.util.C3385p;
import com.limit.cache.bean.CacheUrl;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p340g.C5477h;
import com.limit.cache.p342i.AbstractC5532d;
import com.p486fq.p000x2d5a7ca1.R;
import com.shuyu.gsyvideoplayer.utils.NetworkUtils;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.List;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;

/* renamed from: com.limit.cache.g.h */
/* loaded from: classes.dex */
public class C5477h {

    /* renamed from: a */
    private AbstractC5532d f20986a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.h$a */
    /* loaded from: classes.dex */
    public class C5478a extends AbstractC5445c<PromoLink> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5478a(Activity activity, boolean z) {
            super(activity, z);
            C5477h.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(PromoLink promoLink) {
            C5477h.this.f20986a.mo21193B(promoLink);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.h$b */
    /* loaded from: classes.dex */
    public class C5479b extends AbstractC5445c<ListEntity<Movies>> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5479b(Activity activity, boolean z) {
            super(activity, z);
            C5477h.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<Movies> listEntity) {
            List<Movies> list = listEntity.getList();
            if (list != null) {
                C5477h.this.f20986a.mo21194G(list);
            }
        }
    }

    /* renamed from: com.limit.cache.g.h$c */
    /* loaded from: classes.dex */
    public class C5480c implements C3385p.AbstractC3387b {

        /* renamed from: a */
        final /* synthetic */ Activity f20989a;

        /* renamed from: b */
        final /* synthetic */ String f20990b;

        /* renamed from: c */
        final /* synthetic */ ImageView f20991c;

        C5480c(Activity activity, String str, ImageView imageView) {
            C5477h.this = r1;
            this.f20989a = activity;
            this.f20990b = str;
            this.f20991c = imageView;
        }

        /* renamed from: c */
        public /* synthetic */ void mo21129d(CheckBox checkBox, Activity activity, String str, ImageView imageView, DialogInterface dialogInterface, int i) {
            C5354k.m23862I(checkBox.isChecked());
            C5477h.this.mo21121c(activity, str, imageView);
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: a */
        public void mo12682a(List<String> list) {
            if (NetworkUtils.isWifiConnected(this.f20989a) || C5354k.m23875o()) {
                C5477h.this.mo21121c(this.f20989a, this.f20990b, this.f20991c);
                return;
            }
            final CheckBox checkBox = new CheckBox(this.f20989a);
            checkBox.setText(R.string.remember_choice);
            AlertDialog.Builder view = new AlertDialog.Builder(this.f20989a).setMessage(this.f20989a.getResources().getString(R.string.download_tips)).setView(checkBox);
            String string = this.f20989a.getResources().getString(R.string.download_confirm);
            final Activity activity = this.f20989a;
            final String str = this.f20990b;
            final ImageView imageView = this.f20991c;
            view.setPositiveButton(string, new DialogInterface.OnClickListener() { // from class: com.limit.cache.g.a
                {
                    C5477h.C5480c.this = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    C5477h.C5480c.this.mo21129d(checkBox, activity, str, imageView, dialogInterface, i);
                }
            }).setNegativeButton(this.f20989a.getResources().getString(R.string.download_cancel), DialogInterface$OnClickListenerC5458b.f20971a).create().show();
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: b */
        public void mo12683b(List<String> list, List<String> list2) {
            C1465z.m7463e(this.f20989a, "没有存储权限，无法缓存影片");
            this.f20991c.setEnabled(true);
        }
    }

    /* renamed from: com.limit.cache.g.h$d */
    /* loaded from: classes.dex */
    public class C5481d extends AbstractC5445c<CacheUrl> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5481d(Activity activity, boolean z) {
            super(activity, z);
            C5477h.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(CacheUrl cacheUrl) {
            C5477h.this.f20986a.mo21196u(cacheUrl);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.h$e */
    /* loaded from: classes.dex */
    public class C5482e extends AbstractC5445c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5482e(Activity activity, boolean z) {
            super(activity, z);
            C5477h.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            C5477h.this.f20986a.mo21195s();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.h$f */
    /* loaded from: classes.dex */
    public class C5483f extends AbstractC5445c<Object> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5483f(Activity activity, boolean z) {
            super(activity, z);
            C5477h.this = r1;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            C5477h.this.f20986a.mo21197z();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.g.h$g */
    /* loaded from: classes.dex */
    public class C5484g extends AbstractC5445c<Object> {

        /* renamed from: d */
        final /* synthetic */ int f20996d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5484g(Activity activity, boolean z, int i) {
            super(activity, z);
            C5477h.this = r1;
            this.f20996d = i;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            C5477h.this.f20986a.mo21192A(this.f20996d);
        }
    }

    public C5477h(AbstractC5532d abstractC5532d) {
        this.f20986a = abstractC5532d;
    }

    /* renamed from: b */
    public void mo21120b(String str, Activity activity, ImageView imageView) {
        imageView.setEnabled(false);
        C3385p.m15561x("STORAGE").mo12680n(new C5480c(activity, str, imageView)).mo12681z();
    }

    /* renamed from: c */
    public void mo21121c(Activity activity, String str, ImageView imageView) {
        C5456i.m24297b().mo21010Q(str).mo24599k(C1459v.m7424f((RxAppCompatActivity) activity)).mo24598d(new C5481d(activity, true));
    }

    /* renamed from: d */
    public void mo21122d(int i, int i2) {
        AbstractC5444b m24297b = C5456i.m24297b();
        m24297b.mo20982C(i + "").mo24599k(C1459v.m7425g((RxFragment) this.f20986a)).mo24598d(new C5484g(((RxFragment) this.f20986a).getActivity(), true, i2));
    }

    /* renamed from: e */
    public void mo21123e(String str) {
        C5456i.m24297b().mo21027b0(str).mo24599k(C1459v.m7425g((RxFragment) this.f20986a)).mo24598d(new C5483f(((RxFragment) this.f20986a).getActivity(), true));
    }

    /* renamed from: f */
    public void mo21124f(int i, String str, boolean z) {
        C5456i.m24297b().mo21057q0(i, str).mo24599k(C1459v.m7425g((RxFragment) this.f20986a)).mo24598d(new C5479b(((RxFragment) this.f20986a).getActivity(), z));
    }

    /* renamed from: g */
    public void mo21125g() {
        C5456i.m24297b().mo21009P0().mo24599k(C1459v.m7425g((RxFragment) this.f20986a)).mo24598d(new C5478a(((RxFragment) this.f20986a).getActivity(), true));
    }

    /* renamed from: h */
    public void mo21126h(String str) {
        C5456i.m24297b().mo21045k0(str, 1).mo24599k(C1459v.m7425g((RxFragment) this.f20986a)).mo24598d(new C5482e(((RxFragment) this.f20986a).getActivity(), false));
    }
}

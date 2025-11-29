package com.kwad.components.ad.reward.presenter.platdetail.actionbar;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.kwad.components.ad.reward.l;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public final class RewardActionBarControl {

    /* renamed from: a  reason: collision with root package name */
    private l f2215a;

    /* renamed from: b  reason: collision with root package name */
    private c f2216b;
    private g c;
    private a d;
    private d e;
    private e f;
    private f g;
    private AdTemplate i;
    private AdInfo j;
    private final long l;
    private Context n;
    private b h = new b((byte) 0);
    private Handler k = new Handler(Looper.getMainLooper());
    private boolean m = false;

    /* loaded from: classes6.dex */
    public enum ShowActionBarResult {
        SHOW_NEW_STYLE,
        SHOW_NATIVE_DEFAULT,
        SHOW_H5_SUCCESS,
        SHOW_H5_FAILURE,
        SHOW_FOLLOW,
        SHOW_ORDER,
        TK,
        TK_NEW_STYLE,
        SHOW_NATIVE_ORDER,
        SHOW_NATIVE_FOLLOW,
        SHOW_NATIVE_JINNIU,
        SHOW_NATIVE_PLAYABLE_PORTRAIT,
        SHOW_NATIVE_LIVE_SUBSCRIBE
    }

    /* loaded from: classes6.dex */
    public interface a {
        void a(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class b implements com.kwad.components.ad.reward.presenter.platdetail.actionbar.a {

        /* renamed from: a  reason: collision with root package name */
        private List<com.kwad.components.ad.reward.presenter.platdetail.actionbar.a> f2220a;

        /* renamed from: b  reason: collision with root package name */
        private ShowActionBarResult f2221b;

        private b() {
            this.f2220a = new CopyOnWriteArrayList();
        }

        /* synthetic */ b(byte b2) {
            this();
        }

        @Override // com.kwad.components.ad.reward.presenter.platdetail.actionbar.a
        public final void a(ShowActionBarResult showActionBarResult, View view) {
            com.kwad.sdk.core.d.b.a("ActionBarControl", "onActionBarShown result: " + showActionBarResult);
            this.f2221b = showActionBarResult;
            for (com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar : this.f2220a) {
                aVar.a(showActionBarResult, view);
            }
        }

        public final void a(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar) {
            this.f2220a.add(aVar);
        }

        public final void b(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar) {
            this.f2220a.remove(aVar);
        }
    }

    /* loaded from: classes6.dex */
    public interface c {
        void a(boolean z, com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar);
    }

    /* loaded from: classes6.dex */
    public interface d {
        void a(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar);
    }

    /* loaded from: classes6.dex */
    public interface e {
        void a(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar);
    }

    /* loaded from: classes6.dex */
    public interface f {
    }

    /* loaded from: classes6.dex */
    public interface g {
        boolean a(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar);
    }

    public RewardActionBarControl(l lVar, Context context, AdTemplate adTemplate) {
        this.f2215a = lVar;
        this.n = context;
        this.i = adTemplate;
        this.j = com.kwad.sdk.core.response.a.d.i(adTemplate);
        long j = 1000;
        long b2 = !com.kwad.sdk.core.response.a.a.aV(this.j) ? com.kwad.sdk.core.response.a.b.b(adTemplate) : 1000L;
        this.l = b2 > 0 ? b2 : j;
    }

    public static void a(final com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar, final View view, final ShowActionBarResult showActionBarResult) {
        if (aVar != null) {
            view.post(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.2
                @Override // java.lang.Runnable
                public final void run() {
                    com.kwad.components.ad.reward.presenter.platdetail.actionbar.a.this.a(showActionBarResult, view);
                }
            });
        }
    }

    private ShowActionBarResult b(boolean z) {
        d dVar;
        a aVar;
        if (l.c(this.f2215a)) {
            if (com.kwad.sdk.core.response.a.b.a(this.n, this.i) && this.g != null) {
                return ShowActionBarResult.TK_NEW_STYLE;
            }
            e eVar = this.f;
            if (eVar != null) {
                eVar.a(this.h);
                return ShowActionBarResult.TK;
            }
        }
        if (com.kwad.components.ad.reward.kwai.b.a(this.j) && (aVar = this.d) != null) {
            aVar.a(this.h);
            return ShowActionBarResult.SHOW_FOLLOW;
        } else if (com.kwad.components.ad.reward.kwai.b.b(this.j) && (dVar = this.e) != null) {
            dVar.a(this.h);
            return ShowActionBarResult.SHOW_ORDER;
        } else if (com.kwad.sdk.core.response.a.a.a(this.i, this.j)) {
            return ShowActionBarResult.SHOW_NEW_STYLE;
        } else {
            if (!com.kwad.sdk.core.response.a.b.c(this.i) || this.c == null) {
                c(z);
                return ShowActionBarResult.SHOW_NATIVE_DEFAULT;
            }
            com.kwad.sdk.core.d.b.a("ActionBarControl", "showWebActionBar success in " + this.l);
            return this.c.a(this.h) ? ShowActionBarResult.SHOW_H5_SUCCESS : ShowActionBarResult.SHOW_H5_FAILURE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(boolean z) {
        if (this.f2216b != null) {
            com.kwad.sdk.core.d.b.a("ActionBarControl", "showNativeActionBar");
            this.f2216b.a(z, this.h);
        }
    }

    public final void a() {
        if (this.m) {
            com.kwad.sdk.core.d.b.c("ActionBarControl", "showWebActionBar time out on pageStatus");
            return;
        }
        this.k.removeCallbacksAndMessages(null);
        b(true);
    }

    public final void a(a aVar) {
        this.d = aVar;
    }

    public final void a(c cVar) {
        this.f2216b = cVar;
    }

    public final void a(d dVar) {
        this.e = dVar;
    }

    public final void a(e eVar) {
        this.f = eVar;
    }

    public final void a(g gVar) {
        this.c = gVar;
    }

    public final void a(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar) {
        this.h.a(aVar);
    }

    public final void a(boolean z) {
        ShowActionBarResult b2 = b(z);
        com.kwad.sdk.core.d.b.a("ActionBarControl", "showActionBarOnVideoStart result: " + b2);
        if (b2 != ShowActionBarResult.SHOW_H5_FAILURE) {
            return;
        }
        this.k.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.platdetail.actionbar.RewardActionBarControl.1
            @Override // java.lang.Runnable
            public final void run() {
                RewardActionBarControl.this.m = true;
                com.kwad.sdk.core.d.b.a("ActionBarControl", "mHasOutTime");
                if (RewardActionBarControl.this.c != null && RewardActionBarControl.this.c.a(RewardActionBarControl.this.h)) {
                    com.kwad.sdk.core.d.b.a("ActionBarControl", "showWebActionBar success on " + RewardActionBarControl.this.l);
                    return;
                }
                com.kwad.sdk.core.d.b.a("ActionBarControl", "showWebActionBar out " + RewardActionBarControl.this.l);
                com.kwad.components.core.i.a.a().c(RewardActionBarControl.this.i, RewardActionBarControl.this.l);
                RewardActionBarControl.this.c(true);
            }
        }, this.l);
    }

    public final ShowActionBarResult b() {
        return this.h.f2221b;
    }

    public final void b(com.kwad.components.ad.reward.presenter.platdetail.actionbar.a aVar) {
        this.h.b(aVar);
    }
}

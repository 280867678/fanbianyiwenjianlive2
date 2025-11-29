package com.kwad.components.ad.reward.i;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.widget.KsAppTagsView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.KSRatingBar;
import java.util.List;

/* loaded from: classes6.dex */
public final class c extends com.kwad.sdk.core.download.kwai.a implements com.kwad.sdk.widget.c {

    /* renamed from: a */
    private View f1960a;

    /* renamed from: b */
    private View f1961b;
    private Button c;
    private Button e;
    private TextView f;
    private ImageView g;
    private TextView h;
    private TextView i;
    private KSRatingBar j;
    private KsAppTagsView k;
    private com.kwad.components.core.c.a.b l;
    private a m;
    private volatile boolean n = false;
    private com.kwad.components.ad.g.a o;
    private AdTemplate p;

    /* loaded from: classes6.dex */
    public interface a {
        void a(boolean z, int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a */
        private String f1963a;

        /* renamed from: b */
        private String f1964b;
        private float c;
        private List<String> d;
        private String e;
        private int f = 15;
        private String g;

        b() {
        }

        public static b a(AdTemplate adTemplate) {
            String str;
            if (adTemplate == null) {
                return null;
            }
            AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
            b bVar = new b();
            bVar.f1964b = com.kwad.sdk.core.response.a.d.q(adTemplate) ? com.kwad.sdk.core.response.a.a.B(i) : com.kwad.sdk.core.response.a.a.A(i);
            bVar.c = com.kwad.sdk.core.response.a.a.F(i);
            bVar.e = com.kwad.sdk.core.response.a.a.z(i);
            bVar.f1963a = com.kwad.sdk.core.response.a.d.q(adTemplate) ? com.kwad.sdk.core.response.a.a.aZ(i) : com.kwad.sdk.core.response.a.a.aE(i);
            if (com.kwad.sdk.core.response.a.d.a(adTemplate, com.kwad.components.ad.reward.kwai.b.d(com.kwad.sdk.core.response.a.d.i(adTemplate)))) {
                bVar.f = com.kwad.components.ad.reward.kwai.b.d();
                str = "安装并体验%s秒  可领取奖励";
            } else {
                bVar.f = com.kwad.sdk.core.config.d.R();
                str = "浏览详情页%s秒，领取奖励";
            }
            bVar.g = str;
            bVar.d = com.kwad.sdk.core.response.a.c.f(adTemplate);
            return bVar;
        }

        public final String a() {
            return String.format(this.g, Integer.valueOf(this.f));
        }
    }

    public c(View view) {
        this.f1960a = view;
        c();
        this.o = new com.kwad.components.ad.g.a(view);
    }

    private void a(View view, boolean z) {
        int id = view.getId();
        if (id == R.id.ksad_reward_apk_info_install_container || id == R.id.ksad_reward_apk_info_install_action || id == R.id.ksad_reward_apk_info_install_start) {
            com.kwad.sdk.core.d.b.a("ApkInfoCardViewHelper", "onClick install");
            this.n = true;
            a aVar = this.m;
            if (aVar == null) {
                return;
            }
            aVar.a(z, 1);
        }
    }

    private void c() {
        this.c = (Button) this.f1960a.findViewById(R.id.ksad_reward_apk_info_install_action);
        this.e = (Button) this.f1960a.findViewById(R.id.ksad_reward_apk_info_install_start);
        this.f1961b = this.f1960a.findViewById(R.id.ksad_reward_apk_info_install_container);
        this.g = (ImageView) this.f1960a.findViewById(R.id.ksad_reward_apk_info_icon);
        this.f = (TextView) this.f1960a.findViewById(R.id.ksad_reward_apk_info_name);
        this.h = (TextView) this.f1960a.findViewById(R.id.ksad_reward_apk_info_desc);
        this.j = (KSRatingBar) this.f1960a.findViewById(R.id.ksad_reward_apk_info_score);
        this.k = (KsAppTagsView) this.f1960a.findViewById(R.id.ksad_reward_apk_info_tags);
    }

    public final void a() {
        com.kwad.components.core.c.a.b bVar = this.l;
        if (bVar != null) {
            bVar.b(this);
        }
        com.kwad.components.ad.g.a aVar = this.o;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // com.kwad.sdk.core.download.kwai.a
    public final void a(int i) {
        super.a(i);
        if (i != 0) {
            this.o.c();
            this.e.setText(com.kwad.sdk.core.response.a.a.b(i));
        }
    }

    public final void a(a aVar) {
        this.m = aVar;
    }

    public final void a(com.kwad.components.core.c.a.b bVar) {
        this.l = bVar;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    public final void a(AdTemplate adTemplate, boolean z) {
        this.p = adTemplate;
        b a2 = b.a(adTemplate);
        if (a2 == null) {
            return;
        }
        KSImageLoader.loadAppIcon(this.g, a2.f1963a, adTemplate, 12);
        this.f.setText(a2.f1964b);
        this.h.setText(a2.e);
        this.j.setStar(a2.c);
        if (com.kwad.sdk.core.response.a.d.a(adTemplate, com.kwad.components.ad.reward.kwai.b.d(com.kwad.sdk.core.response.a.d.i(adTemplate)))) {
            this.e.setText(com.kwad.sdk.core.response.a.a.H(com.kwad.sdk.core.response.a.d.i(adTemplate)));
            this.j.setVisibility(0);
        } else {
            this.e.setText("查看详情");
            this.j.setVisibility(8);
        }
        this.c.setText(a2.a());
        this.c.setClickable(true);
        this.e.setClickable(true);
        this.f1961b.setClickable(true);
        new com.kwad.sdk.widget.f(this.c, this);
        new com.kwad.sdk.widget.f(this.e, this);
        new com.kwad.sdk.widget.f(this.f1961b, this);
        List<String> list = a2.d;
        if (z && list.size() == 0) {
            this.h.setVisibility(8);
            TextView textView = (TextView) this.f1960a.findViewById(R.id.ksad_reward_apk_info_desc_2);
            this.i = textView;
            textView.setVisibility(0);
            this.i.setText(a2.e);
        }
        if (list.size() == 0) {
            this.k.setVisibility(8);
        }
        this.k.setAppTags(list);
        this.f1961b.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.i.c.1
            {
                c.this = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int height = c.this.f1961b.getHeight();
                com.kwad.sdk.core.d.b.a("ApkInfoCardViewHelper", hashCode() + " parentHeight: " + height);
                if (!c.this.n) {
                    c.this.o.a();
                }
            }
        }, 1600L);
    }

    public final void a(String str, int i) {
        Button button = this.e;
        if (button == null || str == null || i == 0) {
            return;
        }
        button.setText(str);
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        a(view, true);
    }

    public final void b() {
        this.o.c();
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        if (com.kwad.sdk.core.response.a.c.d(this.p)) {
            a(view, false);
        }
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onDownloadFailed() {
        AdTemplate adTemplate = this.p;
        this.e.setText(adTemplate != null ? com.kwad.sdk.core.response.a.a.H(com.kwad.sdk.core.response.a.d.i(adTemplate)) : "立即下载");
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onDownloadFinished() {
        AdTemplate adTemplate = this.p;
        this.e.setText(adTemplate == null ? "" : com.kwad.sdk.core.response.a.a.a(adTemplate));
    }

    @Override // com.kwad.sdk.core.download.kwai.a, com.kwad.sdk.api.KsAppDownloadListener
    public final void onDownloadStarted() {
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onIdle() {
        AdTemplate adTemplate = this.p;
        this.e.setText(adTemplate != null ? com.kwad.sdk.core.response.a.a.H(com.kwad.sdk.core.response.a.d.i(adTemplate)) : "立即下载");
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onInstalled() {
        AdTemplate adTemplate = this.p;
        this.e.setText(adTemplate != null ? com.kwad.sdk.core.response.a.a.n(com.kwad.sdk.core.response.a.d.i(adTemplate)) : "立即打开");
    }

    @Override // com.kwad.sdk.api.KsAppDownloadListener
    public final void onProgressUpdate(int i) {
        if (i != 0) {
            this.o.c();
            this.e.setText(com.kwad.sdk.core.response.a.a.a(i));
        }
    }
}

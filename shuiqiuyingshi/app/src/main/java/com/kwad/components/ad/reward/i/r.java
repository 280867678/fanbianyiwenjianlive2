package com.kwad.components.ad.reward.i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.widget.KsAppTagsView;
import com.kwad.components.core.widget.KSCornerButton;
import com.kwad.components.core.widget.KsConvertButton;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;

/* loaded from: classes6.dex */
public class r extends x implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    protected KsLogoView f2016a;

    /* renamed from: b  reason: collision with root package name */
    protected KSCornerButton f2017b;
    protected KsConvertButton c;
    protected View d;
    protected TextView e;
    protected ImageView f;
    protected TextView g;
    protected TextView h;
    protected KsAppTagsView i;
    protected a j;
    protected int k = R.layout.ksad_reward_apk_info_card_tag_item;
    protected boolean l = true;

    /* loaded from: classes6.dex */
    public interface a {
        void b();

        void c();

        void d();

        void l_();
    }

    private void a(int i) {
        KSCornerButton kSCornerButton = this.f2017b;
        if (kSCornerButton == null || this.c == null) {
            return;
        }
        if (i == 1) {
            kSCornerButton.getCornerConf().e(true);
            this.c.getCornerConf().e(true);
            this.d.setVisibility(0);
        } else if (i == 2) {
            kSCornerButton.getCornerConf().a(true).d(true).c(false).b(false);
            this.c.getCornerConf().a(false).d(false).c(true).b(true);
            this.d.setVisibility(8);
        }
        this.f2017b.postInvalidate();
        this.c.postInvalidate();
    }

    public final void a(ViewGroup viewGroup) {
        super.a(viewGroup, c(), d());
        b(this.m);
        if (this.m != null) {
            this.m.setOnClickListener(this);
            this.f2017b.setOnClickListener(this);
            this.c.setOnClickListener(this);
        }
    }

    public final void a(a aVar) {
        this.j = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kwad.components.ad.reward.i.d
    public final void a(w wVar) {
        super.a(wVar);
        a(com.kwad.components.ad.reward.model.a.a(wVar, this.l));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(com.kwad.components.ad.reward.model.a aVar) {
        TextView textView;
        int i;
        int i2;
        if (aVar == null || this.f2017b == null) {
            return;
        }
        a(aVar.n());
        this.f2016a.a(aVar.j());
        this.e.setText(aVar.b());
        this.g.setText(aVar.c());
        TextView textView2 = this.h;
        int i3 = 0;
        if (textView2 != null) {
            textView2.setText(aVar.c());
            if (TextUtils.isEmpty(aVar.c())) {
                i2 = 8;
            } else if (aVar.m()) {
                i2 = 8;
                i = 0;
                this.g.setVisibility(i2);
                textView = this.h;
            } else {
                i2 = 0;
            }
            i = 8;
            this.g.setVisibility(i2);
            textView = this.h;
        } else {
            textView = this.g;
            i = TextUtils.isEmpty(aVar.c()) ? 8 : 0;
        }
        textView.setVisibility(i);
        KsAppTagsView ksAppTagsView = this.i;
        if (ksAppTagsView != null) {
            ksAppTagsView.a(aVar.l(), this.k);
            KsAppTagsView ksAppTagsView2 = this.i;
            if (aVar.m()) {
                i3 = 8;
            }
            ksAppTagsView2.setVisibility(i3);
        }
        this.c.a(aVar.k(), aVar.j());
        KSImageLoader.loadAppIcon(this.f, aVar.a(), aVar.j(), 12);
    }

    protected void b(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        this.f2016a = (KsLogoView) viewGroup.findViewById(R.id.ksad_reward_playable_logo);
        this.f = (ImageView) viewGroup.findViewById(R.id.ksad_reward_playable_icon);
        this.e = (TextView) viewGroup.findViewById(R.id.ksad_reward_playable_name);
        this.i = (KsAppTagsView) viewGroup.findViewById(R.id.ksad_reward_playable_tags);
        this.g = (TextView) viewGroup.findViewById(R.id.ksad_reward_playable_desc);
        this.h = (TextView) viewGroup.findViewById(R.id.ksad_reward_playable_desc2);
        this.f2017b = (KSCornerButton) viewGroup.findViewById(R.id.ksad_reward_playable_install_try);
        this.c = (KsConvertButton) viewGroup.findViewById(R.id.ksad_reward_playable_action);
        this.d = viewGroup.findViewById(R.id.ksad_reward_playable_middle_divider);
    }

    protected int c() {
        return R.id.ksad_reward_playable_card_stub;
    }

    protected int d() {
        return R.id.ksad_reward_playable_card_root;
    }

    public final void e() {
        if (this.m != null) {
            this.m.setVisibility(0);
            a aVar = this.j;
            if (aVar == null) {
                return;
            }
            aVar.l_();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        if (view.equals(this.f2017b)) {
            a aVar2 = this.j;
            if (aVar2 == null) {
                return;
            }
            aVar2.b();
        } else if (view.equals(this.c)) {
            a aVar3 = this.j;
            if (aVar3 == null) {
                return;
            }
            aVar3.c();
        } else if (!view.equals(this.m) || (aVar = this.j) == null) {
        } else {
            aVar.d();
        }
    }
}

package com.kwad.components.ad.reward.i;

import android.app.DialogFragment;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.m;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;

/* loaded from: classes6.dex */
public final class n extends d implements View.OnClickListener {

    /* renamed from: a */
    private ViewGroup f2002a;

    /* renamed from: b */
    private View f2003b;
    private TextView c;
    private ImageView d;
    private TextView e;
    private View f;
    private View g;
    private View h;
    private DialogFragment i;
    private m.a j;

    public n(DialogFragment dialogFragment, LayoutInflater layoutInflater, ViewGroup viewGroup, m.a aVar) {
        this.i = dialogFragment;
        this.j = aVar;
        this.f2002a = (ViewGroup) layoutInflater.inflate(R.layout.ksad_live_subscribe_dialog, viewGroup, false);
        c();
    }

    private void c() {
        this.f2003b = this.f2002a.findViewById(R.id.ksad_live_subscribe_dialog_btn_close);
        this.c = (TextView) this.f2002a.findViewById(R.id.ksad_live_subscribe_dialog_title);
        this.d = (ImageView) this.f2002a.findViewById(R.id.ksad_live_subscribe_dialog_icon);
        this.e = (TextView) this.f2002a.findViewById(R.id.ksad_live_subscribe_dialog_content);
        this.f = this.f2002a.findViewById(R.id.ksad_live_subscribe_dialog_btn_continue);
        this.h = this.f2002a.findViewById(R.id.ksad_live_subscribe_dialog_btn_deny);
        this.g = this.f2002a.findViewById(R.id.ksad_live_subscribe_dialog_vide_detail);
        this.f2003b.setOnClickListener(this);
        this.f.setOnClickListener(this);
        this.h.setOnClickListener(this);
        this.g.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final ViewGroup a() {
        return this.f2002a;
    }

    public final void a(m.c cVar) {
        KSImageLoader.loadCircleIcon(this.d, cVar.g(), this.f2002a.getContext().getResources().getDrawable(R.drawable.ksad_ic_default_user_avatar));
        String b2 = cVar.b();
        if (this.c != null && b2 != null) {
            SpannableString spannableString = new SpannableString(b2);
            int color = a().getResources().getColor(R.color.ksad_reward_main_color);
            spannableString.setSpan(new ForegroundColorSpan(color), 2, 4, 18);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(color);
            int length = b2.length();
            spannableString.setSpan(foregroundColorSpan, length - 2, length, 18);
            this.c.setText(spannableString);
        }
        this.e.setText(cVar.h());
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        m.a aVar;
        if (view.equals(this.f2003b)) {
            this.i.dismiss();
            m.a aVar2 = this.j;
            if (aVar2 == null) {
                return;
            }
            aVar2.b();
        } else if (view.equals(this.f)) {
            this.i.dismiss();
            m.a aVar3 = this.j;
            if (aVar3 == null) {
                return;
            }
            aVar3.b();
        } else if (!view.equals(this.h)) {
            if (!view.equals(this.g) || (aVar = this.j) == null) {
                return;
            }
            aVar.a(131, 2);
        } else {
            this.i.dismiss();
            m.a aVar4 = this.j;
            if (aVar4 == null) {
                return;
            }
            aVar4.a(false);
        }
    }
}

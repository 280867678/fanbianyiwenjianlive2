package com.kwad.components.core.kwai;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.sdk.R;

/* loaded from: classes6.dex */
public final class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private ViewGroup f2598a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f2599b;
    private ImageView c;
    private ImageView d;
    private AbstractC0284a e;

    /* renamed from: com.kwad.components.core.kwai.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface AbstractC0284a {
        void a(View view);

        void b(View view);
    }

    public a(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.findViewById(R.id.ksad_kwad_web_title_bar);
        this.f2598a = viewGroup2;
        if (viewGroup2 == null) {
            return;
        }
        a();
    }

    private void a() {
        this.f2599b = (TextView) this.f2598a.findViewById(R.id.ksad_kwad_titlebar_title);
        this.c = (ImageView) this.f2598a.findViewById(R.id.ksad_kwad_web_navi_back);
        ImageView imageView = (ImageView) this.f2598a.findViewById(R.id.ksad_kwad_web_navi_close);
        this.d = imageView;
        imageView.setOnClickListener(this);
        this.c.setOnClickListener(this);
    }

    public final void a(AbstractC0284a abstractC0284a) {
        this.e = abstractC0284a;
    }

    public final void a(b bVar) {
        TextView textView;
        if (this.f2598a == null || (textView = this.f2599b) == null) {
            return;
        }
        textView.setText(bVar.a());
    }

    public final void a(boolean z) {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    public final void b(boolean z) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.e == null) {
            return;
        }
        if (view.equals(this.d)) {
            this.e.b(view);
        } else if (!view.equals(this.c)) {
        } else {
            this.e.a(view);
        }
    }
}

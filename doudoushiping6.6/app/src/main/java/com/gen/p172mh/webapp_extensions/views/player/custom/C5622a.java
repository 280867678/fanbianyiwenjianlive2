package com.gen.p172mh.webapp_extensions.views.player.custom;

import android.content.Context;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.views.player.AbstractC5667d;
import com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a;
import com.gen.p172mh.webapp_extensions.views.player.custom.CustomResolutionAdapter;
import com.gen.p172mh.webapps.utils.Logger;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.a */
/* loaded from: classes4.dex */
public class C5622a extends AbstractView$OnClickListenerC5614a<List> {

    /* renamed from: f */
    private RecyclerView f16311f;

    /* renamed from: g */
    private CustomResolutionAdapter f16312g;

    /* renamed from: h */
    private int f16313h;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.custom.a$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5624a extends AbstractC5667d {
        /* renamed from: a */
        void mo51715a(int i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public C5622a() {
    }

    public C5622a(Context context, int i) {
        super(context);
        this.f16313h = i;
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: b */
    protected int mo51671b() {
        return C5201R.C5205layout.custom_view_video_clarity_layout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: c */
    public void mo51668c() {
        super.mo51668c();
        this.f16311f = (RecyclerView) this.f16283c.findViewById(C5201R.C5204id.recycler_view);
        m51810f();
    }

    /* renamed from: f */
    private void m51810f() {
        this.f16311f.setLayoutManager(new LinearLayoutManager(this.f16282b));
        this.f16312g = new CustomResolutionAdapter(C5201R.C5205layout.custom_item_player_resolution);
        this.f16311f.setAdapter(this.f16312g);
        this.f16312g.m51816a(new CustomResolutionAdapter.AbstractC5621a() { // from class: com.gen.mh.webapp_extensions.views.player.custom.a.1
            @Override // com.gen.p172mh.webapp_extensions.views.player.custom.CustomResolutionAdapter.AbstractC5621a
            /* renamed from: a */
            public void mo51809a(boolean z, int i, C5665k kVar) {
                if (!z && C5622a.this.f16284d != null && (C5622a.this.f16284d instanceof AbstractC5624a)) {
                    ((AbstractC5624a) C5622a.this.f16284d).mo51715a(i);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: d */
    public void mo51667d() {
        super.mo51667d();
        if (this.f16312g != null) {
            Logger.m51441i(((List) this.f16281a).toString());
            this.f16312g.m51814a((List) this.f16281a, this.f16313h);
        }
    }
}

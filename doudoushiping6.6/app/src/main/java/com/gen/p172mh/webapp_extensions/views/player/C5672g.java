package com.gen.p172mh.webapp_extensions.views.player;

import android.content.Context;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.adapter.SettingViewAdapter;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.g */
/* loaded from: classes4.dex */
public class C5672g extends AbstractView$OnClickListenerC5614a {

    /* renamed from: f */
    private RecyclerView f16458f;

    /* renamed from: g */
    private SettingViewAdapter f16459g;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.g$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5673a {
        /* renamed from: a */
        void mo51676a(int i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    /* renamed from: a */
    public void m51678a(AbstractC5673a aVar) {
        this.f16459g.m52298a(aVar);
    }

    public C5672g(Context context) {
        super(context);
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: b */
    protected int mo51671b() {
        return C5201R.C5205layout.web_sdk_video_setting;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: c */
    public void mo51668c() {
        super.mo51668c();
        this.f16458f = (RecyclerView) this.f16283c.findViewById(C5201R.C5204id.rv_video_setting);
        this.f16458f.setLayoutManager(new LinearLayoutManager(this.f16282b));
        this.f16459g = new SettingViewAdapter();
        this.f16458f.setAdapter(this.f16459g);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: d */
    public void mo51667d() {
        super.mo51667d();
    }

    /* renamed from: a */
    public void m51677a(List<SettingViewAdapter.C5235a> list) {
        this.f16459g.m52297a(list);
    }
}

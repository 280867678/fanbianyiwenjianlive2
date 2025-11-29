package com.gen.p172mh.webapp_extensions.views.player;

import android.content.Context;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.adapter.ResolutionAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: com.gen.mh.webapp_extensions.views.player.e */
/* loaded from: classes4.dex */
public class C5668e extends AbstractView$OnClickListenerC5614a {

    /* renamed from: h */
    public static int f16441h;

    /* renamed from: i */
    static List<Map> f16442i = new ArrayList();

    /* renamed from: f */
    RecyclerView f16443f;

    /* renamed from: g */
    ResolutionAdapter f16444g;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    public C5668e(Context context) {
        super(context);
    }

    /* renamed from: f */
    public static String m51687f() {
        return (String) f16442i.get(f16441h).get("title");
    }

    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: b */
    protected int mo51671b() {
        return C5201R.C5205layout.dialog_web_sdk_resolution;
    }

    /* renamed from: a */
    public void m51690a(ResolutionAdapter.AbstractC5233a aVar) {
        this.f16444g.m52302a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.gen.p172mh.webapp_extensions.views.player.AbstractView$OnClickListenerC5614a
    /* renamed from: c */
    public void mo51668c() {
        super.mo51668c();
        this.f16443f = (RecyclerView) this.f16283c.findViewById(C5201R.C5204id.rv_recycler_resolution);
        this.f16443f.setLayoutManager(new LinearLayoutManager(this.f16282b));
        this.f16444g = new ResolutionAdapter();
        this.f16443f.setAdapter(this.f16444g);
    }

    /* renamed from: a */
    public static void m51689a(List<Map> list) {
        f16442i = list;
    }

    /* renamed from: b */
    public void m51688b(List<Map> list) {
        this.f16444g.m52301a(list);
    }
}

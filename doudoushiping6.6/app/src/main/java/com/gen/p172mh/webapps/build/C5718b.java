package com.gen.p172mh.webapps.build;

import android.content.Context;
import android.support.p019v4.internal.view.SupportMenu;
import android.support.p019v4.widget.SwipeRefreshLayout;
import com.gen.p172mh.webapps.build.p180a.C5716b;
import com.gen.p172mh.webapps.utils.Logger;
import com.gen.p172mh.webapps.utils.Utils;
import java.util.Map;

/* renamed from: com.gen.mh.webapps.build.b */
/* loaded from: classes4.dex */
public class C5718b implements AbstractC5714a {

    /* renamed from: a */
    int f16684a;

    /* renamed from: b */
    private AbstractC5719c f16685b;

    /* renamed from: c */
    private Context f16686c;

    public C5718b(Context context) {
        this.f16686c = context;
        this.f16685b = new PagePanel(context);
    }

    /* renamed from: a */
    public AbstractC5714a m51601a(boolean z) {
        SwipeRefreshLayout swipeRefreshLayout = new SwipeRefreshLayout(this.f16686c);
        swipeRefreshLayout.setEnabled(z);
        swipeRefreshLayout.setBackgroundColor(SupportMenu.CATEGORY_MASK);
        this.f16685b.mo51596a(swipeRefreshLayout);
        return this;
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5714a
    /* renamed from: a */
    public AbstractC5714a mo51600a(boolean z, Map map) {
        if (z) {
            C5716b bVar = new C5716b(this.f16686c);
            bVar.mo51609a(map.get("navigationBarTitleText").toString());
            bVar.mo51610a(Utils.colorFromCSS(map.get("navigationBarBackgroundColor").toString()));
            bVar.mo51606b(Utils.colorFromCSS(map.get("navigationBarTextStyle").toString()));
            bVar.mo51608a(((Boolean) map.get("isHome")).booleanValue());
            this.f16685b.mo51595a(bVar);
        }
        return this;
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5714a
    /* renamed from: a */
    public AbstractC5714a mo51602a(Map map) {
        if (map != null) {
            Logger.m51443e(map.toString());
        }
        return this;
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5714a
    /* renamed from: a */
    public AbstractC5719c mo51604a() {
        this.f16685b.mo51597a(this.f16684a);
        return this.f16685b;
    }

    /* renamed from: b */
    public void m51599b() {
        if (this.f16685b != null) {
            this.f16685b = null;
        }
        if (this.f16686c != null) {
            this.f16686c = null;
        }
    }

    @Override // com.gen.p172mh.webapps.build.AbstractC5714a
    /* renamed from: a */
    public AbstractC5714a mo51603a(int i) {
        this.f16684a = i;
        return this;
    }
}

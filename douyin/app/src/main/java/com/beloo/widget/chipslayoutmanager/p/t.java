package com.beloo.widget.chipslayoutmanager.p;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.cache.a;
import com.beloo.widget.chipslayoutmanager.o.f0;
import com.beloo.widget.chipslayoutmanager.o.p;
import com.beloo.widget.chipslayoutmanager.o.q;
import com.beloo.widget.chipslayoutmanager.p.a;
import com.beloo.widget.chipslayoutmanager.p.e0.g;
import com.beloo.widget.chipslayoutmanager.p.f0.o;
import com.beloo.widget.chipslayoutmanager.p.g0.f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: LayouterFactory.java */
/* loaded from: classes.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    private ChipsLayoutManager f3322a;

    /* renamed from: b  reason: collision with root package name */
    private a f3323b;

    /* renamed from: c  reason: collision with root package name */
    private List<j> f3324c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private g f3325d;
    private o e;
    private f f;
    private p g;
    private q h;
    private i i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public t(ChipsLayoutManager chipsLayoutManager, i iVar, g gVar, o oVar, f fVar, p pVar, q qVar) {
        this.i = iVar;
        this.f3323b = chipsLayoutManager.j();
        this.f3322a = chipsLayoutManager;
        this.f3325d = gVar;
        this.e = oVar;
        this.f = fVar;
        this.g = pVar;
        this.h = qVar;
    }

    private g b() {
        return this.f3322a.g();
    }

    private a.AbstractC0122a c() {
        return this.i.a();
    }

    private Rect d(AnchorViewState anchorViewState) {
        return this.i.b(anchorViewState);
    }

    public void a(@Nullable j jVar) {
        if (jVar != null) {
            this.f3324c.add(jVar);
        }
    }

    private a.AbstractC0122a a() {
        return this.i.b();
    }

    private Rect c(@NonNull AnchorViewState anchorViewState) {
        return this.i.a(anchorViewState);
    }

    @NonNull
    public final h b(@NonNull AnchorViewState anchorViewState) {
        return a(c()).a(d(anchorViewState)).a(this.f3325d.a()).a(this.e.b()).a(new f0(this.h, !this.f3322a.l())).a(this.f.b()).a(new n(this.f3322a.getItemCount())).a();
    }

    @NonNull
    private a.AbstractC0122a a(a.AbstractC0122a aVar) {
        return aVar.a(this.f3322a).a(b()).a(this.f3322a.h()).a(this.f3323b).a(this.g).a(this.f3324c);
    }

    @Nullable
    public final h a(@NonNull AnchorViewState anchorViewState) {
        return a(a()).a(c(anchorViewState)).a(this.f3325d.b()).a(this.e.a()).a(this.h).a(this.f.a()).a(new f(this.f3322a.getItemCount())).a();
    }

    @NonNull
    public final h b(@NonNull h hVar) {
        a aVar = (a) hVar;
        aVar.a(this.e.b());
        aVar.a(this.f.b());
        return aVar;
    }

    @NonNull
    public final h a(@NonNull h hVar) {
        a aVar = (a) hVar;
        aVar.a(this.e.a());
        aVar.a(this.f.a());
        return aVar;
    }
}

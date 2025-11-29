package com.beloo.widget.chipslayoutmanager.p117b;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage;
import com.beloo.widget.chipslayoutmanager.p116a.IGravityModifiersFactory;
import com.beloo.widget.chipslayoutmanager.p116a.IRowStrategy;
import com.beloo.widget.chipslayoutmanager.p116a.SkipLastRowStrategy;
import com.beloo.widget.chipslayoutmanager.p117b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p117b.p118a.IBreakerFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p119b.ICriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p117b.p120c.IPlacerFactory;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.t */
/* loaded from: classes.dex */
public class LayouterFactory {

    /* renamed from: a */
    private ChipsLayoutManager f10321a;

    /* renamed from: b */
    private IViewCacheStorage f10322b;

    /* renamed from: c */
    private List<ILayouterListener> f10323c = new ArrayList();

    /* renamed from: d */
    private IBreakerFactory f10324d;

    /* renamed from: e */
    private ICriteriaFactory f10325e;

    /* renamed from: f */
    private IPlacerFactory f10326f;

    /* renamed from: g */
    private IGravityModifiersFactory f10327g;

    /* renamed from: h */
    private IRowStrategy f10328h;

    /* renamed from: i */
    private ILayouterCreator f10329i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LayouterFactory(ChipsLayoutManager chipsLayoutManager, ILayouterCreator iVar, IBreakerFactory gVar, ICriteriaFactory oVar, IPlacerFactory fVar, IGravityModifiersFactory pVar, IRowStrategy qVar) {
        this.f10329i = iVar;
        this.f10322b = chipsLayoutManager.m28423m();
        this.f10321a = chipsLayoutManager;
        this.f10324d = gVar;
        this.f10325e = oVar;
        this.f10326f = fVar;
        this.f10327g = pVar;
        this.f10328h = qVar;
    }

    /* renamed from: a */
    public void m28256a(@Nullable ILayouterListener jVar) {
        if (jVar != null) {
            this.f10323c.add(jVar);
        }
    }

    /* renamed from: a */
    private AbstractLayouter.AbstractC1561a m28260a() {
        return this.f10329i.mo28229a();
    }

    /* renamed from: b */
    private AbstractLayouter.AbstractC1561a m28255b() {
        return this.f10329i.mo28227b();
    }

    /* renamed from: c */
    private Rect m28251c(@NonNull AnchorViewState anchorViewState) {
        return this.f10329i.mo28228a(anchorViewState);
    }

    /* renamed from: d */
    private Rect m28250d(AnchorViewState anchorViewState) {
        return this.f10329i.mo28226b(anchorViewState);
    }

    /* renamed from: c */
    private ICanvas m28252c() {
        return this.f10321a.m28422n();
    }

    @NonNull
    /* renamed from: a */
    private AbstractLayouter.AbstractC1561a m28258a(AbstractLayouter.AbstractC1561a aVar) {
        return aVar.m28359a(this.f10321a).m28348a(m28252c()).m28358a(this.f10321a.m28436b()).m28349a(this.f10322b).m28357a(this.f10327g).m28347a(this.f10323c);
    }

    @Nullable
    /* renamed from: a */
    public final ILayouter m28259a(@NonNull AnchorViewState anchorViewState) {
        return m28258a(m28260a()).m28360a(m28251c(anchorViewState)).m28354a(this.f10324d.mo28333a()).m28353a(this.f10325e.mo28323a()).m28356a(this.f10328h).m28351a(this.f10326f.mo28317a()).m28352a(new DecrementalPositionIterator(this.f10321a.mo28462U())).m28346b();
    }

    @NonNull
    /* renamed from: b */
    public final ILayouter m28254b(@NonNull AnchorViewState anchorViewState) {
        return m28258a(m28255b()).m28360a(m28250d(anchorViewState)).m28354a(this.f10324d.mo28332b()).m28353a(this.f10325e.mo28322b()).m28356a(new SkipLastRowStrategy(this.f10328h, !this.f10321a.m28424l())).m28351a(this.f10326f.mo28316b()).m28352a(new IncrementalPositionIterator(this.f10321a.mo28462U())).m28346b();
    }

    @NonNull
    /* renamed from: a */
    public final ILayouter m28257a(@NonNull ILayouter hVar) {
        AbstractLayouter aVar = (AbstractLayouter) hVar;
        aVar.m28372a(this.f10325e.mo28322b());
        aVar.m28371a(this.f10326f.mo28316b());
        return aVar;
    }

    @NonNull
    /* renamed from: b */
    public final ILayouter m28253b(@NonNull ILayouter hVar) {
        AbstractLayouter aVar = (AbstractLayouter) hVar;
        aVar.m28372a(this.f10325e.mo28323a());
        aVar.m28371a(this.f10326f.mo28317a());
        return aVar;
    }
}

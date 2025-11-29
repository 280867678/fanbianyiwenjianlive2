package com.beloo.widget.chipslayoutmanager.p124b;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState;
import com.beloo.widget.chipslayoutmanager.cache.IViewCacheStorage;
import com.beloo.widget.chipslayoutmanager.p123a.IGravityModifiersFactory;
import com.beloo.widget.chipslayoutmanager.p123a.IRowStrategy;
import com.beloo.widget.chipslayoutmanager.p123a.SkipLastRowStrategy;
import com.beloo.widget.chipslayoutmanager.p124b.AbstractLayouter;
import com.beloo.widget.chipslayoutmanager.p124b.p125a.IBreakerFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p126b.ICriteriaFactory;
import com.beloo.widget.chipslayoutmanager.p124b.p127c.IPlacerFactory;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.beloo.widget.chipslayoutmanager.b.t */
/* loaded from: classes.dex */
public class LayouterFactory {

    /* renamed from: a */
    private ChipsLayoutManager f11851a;

    /* renamed from: b */
    private IViewCacheStorage f11852b;

    /* renamed from: c */
    private List<ILayouterListener> f11853c = new ArrayList();

    /* renamed from: d */
    private IBreakerFactory f11854d;

    /* renamed from: e */
    private ICriteriaFactory f11855e;

    /* renamed from: f */
    private IPlacerFactory f11856f;

    /* renamed from: g */
    private IGravityModifiersFactory f11857g;

    /* renamed from: h */
    private IRowStrategy f11858h;

    /* renamed from: i */
    private ILayouterCreator f11859i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LayouterFactory(ChipsLayoutManager chipsLayoutManager, ILayouterCreator iVar, IBreakerFactory gVar, ICriteriaFactory oVar, IPlacerFactory fVar, IGravityModifiersFactory pVar, IRowStrategy qVar) {
        this.f11859i = iVar;
        this.f11852b = chipsLayoutManager.m32278g();
        this.f11851a = chipsLayoutManager;
        this.f11854d = gVar;
        this.f11855e = oVar;
        this.f11856f = fVar;
        this.f11857g = pVar;
        this.f11858h = qVar;
    }

    /* renamed from: a */
    public void m32104a(@Nullable ILayouterListener jVar) {
        if (jVar != null) {
            this.f11853c.add(jVar);
        }
    }

    /* renamed from: a */
    private AbstractLayouter.AbstractC1773a m32108a() {
        return this.f11859i.mo32078a();
    }

    /* renamed from: b */
    private AbstractLayouter.AbstractC1773a m32103b() {
        return this.f11859i.mo32076b();
    }

    /* renamed from: c */
    private Rect m32099c(@NonNull AnchorViewState anchorViewState) {
        return this.f11859i.mo32077a(anchorViewState);
    }

    /* renamed from: d */
    private Rect m32098d(AnchorViewState anchorViewState) {
        return this.f11859i.mo32075b(anchorViewState);
    }

    /* renamed from: c */
    private ICanvas m32100c() {
        return this.f11851a.m32277h();
    }

    @NonNull
    /* renamed from: a */
    private AbstractLayouter.AbstractC1773a m32106a(AbstractLayouter.AbstractC1773a aVar) {
        return aVar.m32207a(this.f11851a).m32196a(m32100c()).m32206a(this.f11851a.m32306a()).m32197a(this.f11852b).m32205a(this.f11857g).m32195a(this.f11853c);
    }

    @Nullable
    /* renamed from: a */
    public final ILayouter m32107a(@NonNull AnchorViewState anchorViewState) {
        return m32106a(m32108a()).m32208a(m32099c(anchorViewState)).m32202a(this.f11854d.mo32181a()).m32201a(this.f11855e.mo32171a()).m32204a(this.f11858h).m32199a(this.f11856f.mo32165a()).m32200a(new DecrementalPositionIterator(this.f11851a.getItemCount())).m32194b();
    }

    @NonNull
    /* renamed from: b */
    public final ILayouter m32102b(@NonNull AnchorViewState anchorViewState) {
        return m32106a(m32103b()).m32208a(m32098d(anchorViewState)).m32202a(this.f11854d.mo32180b()).m32201a(this.f11855e.mo32170b()).m32204a(new SkipLastRowStrategy(this.f11858h, !this.f11851a.m32280f())).m32199a(this.f11856f.mo32164b()).m32200a(new IncrementalPositionIterator(this.f11851a.getItemCount())).m32194b();
    }

    @NonNull
    /* renamed from: a */
    public final ILayouter m32105a(@NonNull ILayouter hVar) {
        AbstractLayouter aVar = (AbstractLayouter) hVar;
        aVar.m32220a(this.f11855e.mo32170b());
        aVar.m32219a(this.f11856f.mo32164b());
        return aVar;
    }

    @NonNull
    /* renamed from: b */
    public final ILayouter m32101b(@NonNull ILayouter hVar) {
        AbstractLayouter aVar = (AbstractLayouter) hVar;
        aVar.m32220a(this.f11855e.mo32171a());
        aVar.m32219a(this.f11856f.mo32165a());
        return aVar;
    }
}

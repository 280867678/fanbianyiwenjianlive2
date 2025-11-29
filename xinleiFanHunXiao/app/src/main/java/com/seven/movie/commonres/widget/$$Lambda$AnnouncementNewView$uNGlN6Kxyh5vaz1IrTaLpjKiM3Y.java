package com.seven.movie.commonres.widget;

import android.view.View;
import com.seven.movie.commonres.widget.marquee.MarqueeProvider;

/* compiled from: lambda */
/* renamed from: com.seven.movie.commonres.widget.-$$Lambda$AnnouncementNewView$uNGlN6Kxyh5vaz1IrTaLpjKiM3Y  reason: invalid class name */
/* loaded from: classes10.dex */
public final /* synthetic */ class $$Lambda$AnnouncementNewView$uNGlN6Kxyh5vaz1IrTaLpjKiM3Y implements MarqueeProvider {
    public static final /* synthetic */ $$Lambda$AnnouncementNewView$uNGlN6Kxyh5vaz1IrTaLpjKiM3Y INSTANCE = new $$Lambda$AnnouncementNewView$uNGlN6Kxyh5vaz1IrTaLpjKiM3Y();

    private /* synthetic */ $$Lambda$AnnouncementNewView$uNGlN6Kxyh5vaz1IrTaLpjKiM3Y() {
    }

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeProvider
    public /* synthetic */ View providerItemView() {
        return MarqueeProvider.CC.$default$providerItemView(this);
    }

    @Override // com.seven.movie.commonres.widget.marquee.MarqueeProvider
    public final void setUpItem(Object obj, View view, int i) {
        AnnouncementNewView.lambda$initView$0((String) obj, view, i);
    }
}

package com.seven.movie.search.mvp.p101ui.fragment;

import android.widget.TextView;
import com.seven.movie.commonres.widget.tag.TagView;
import com.seven.movie.commonsdk.core.EventBusHub;
import org.simple.eventbus.EventBus;

/* compiled from: lambda */
/* renamed from: com.seven.movie.search.mvp.ui.fragment.-$$Lambda$SearchHistoryFragment$OoefuwubYZoaRfLlSF4Ki68v4v0  reason: invalid class name */
/* loaded from: classes3.dex */
public final /* synthetic */ class $$Lambda$SearchHistoryFragment$OoefuwubYZoaRfLlSF4Ki68v4v0 implements TagView.OnLabelClickListener {
    public static final /* synthetic */ $$Lambda$SearchHistoryFragment$OoefuwubYZoaRfLlSF4Ki68v4v0 INSTANCE = new $$Lambda$SearchHistoryFragment$OoefuwubYZoaRfLlSF4Ki68v4v0();

    private /* synthetic */ $$Lambda$SearchHistoryFragment$OoefuwubYZoaRfLlSF4Ki68v4v0() {
    }

    @Override // com.seven.movie.commonres.widget.tag.TagView.OnLabelClickListener
    public final void onLabelClick(TextView textView, Object obj, int i) {
        EventBus.getDefault().post((String) obj, EventBusHub.SEARCH_RESULT);
    }
}

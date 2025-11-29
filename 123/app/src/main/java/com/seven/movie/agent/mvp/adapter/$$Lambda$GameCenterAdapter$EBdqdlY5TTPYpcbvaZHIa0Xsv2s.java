package com.seven.movie.agent.mvp.adapter;

import android.view.View;
import com.seven.movie.common.utils.StartActivityUtils;

/* compiled from: lambda */
/* renamed from: com.seven.movie.agent.mvp.adapter.-$$Lambda$GameCenterAdapter$EBdqdlY5TTPYpcbvaZHIa0Xsv2s  reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class $$Lambda$GameCenterAdapter$EBdqdlY5TTPYpcbvaZHIa0Xsv2s implements View.OnClickListener {
    public static final /* synthetic */ $$Lambda$GameCenterAdapter$EBdqdlY5TTPYpcbvaZHIa0Xsv2s INSTANCE = new $$Lambda$GameCenterAdapter$EBdqdlY5TTPYpcbvaZHIa0Xsv2s();

    private /* synthetic */ $$Lambda$GameCenterAdapter$EBdqdlY5TTPYpcbvaZHIa0Xsv2s() {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        StartActivityUtils.startGamePromotion();
    }
}

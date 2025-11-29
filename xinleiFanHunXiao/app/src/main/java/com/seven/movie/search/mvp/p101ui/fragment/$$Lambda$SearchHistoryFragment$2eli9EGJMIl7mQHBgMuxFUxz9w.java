package com.seven.movie.search.mvp.p101ui.fragment;

import android.widget.TextView;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.commonres.widget.tag.TagView;

/* compiled from: lambda */
/* renamed from: com.seven.movie.search.mvp.ui.fragment.-$$Lambda$SearchHistoryFragment$2e-li9EGJMIl7mQHBgMuxFUxz9w  reason: invalid class name */
/* loaded from: classes3.dex */
public final /* synthetic */ class $$Lambda$SearchHistoryFragment$2eli9EGJMIl7mQHBgMuxFUxz9w implements TagView.LabelTextProvider {
    public static final /* synthetic */ $$Lambda$SearchHistoryFragment$2eli9EGJMIl7mQHBgMuxFUxz9w INSTANCE = new $$Lambda$SearchHistoryFragment$2eli9EGJMIl7mQHBgMuxFUxz9w();

    private /* synthetic */ $$Lambda$SearchHistoryFragment$2eli9EGJMIl7mQHBgMuxFUxz9w() {
    }

    @Override // com.seven.movie.commonres.widget.tag.TagView.LabelTextProvider
    public final CharSequence getLabelText(TextView textView, int i, Object obj) {
        CharSequence nineNum;
        nineNum = NumberUtils.getNineNum((String) obj);
        return nineNum;
    }
}

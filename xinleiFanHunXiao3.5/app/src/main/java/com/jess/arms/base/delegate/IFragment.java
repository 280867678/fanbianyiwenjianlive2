package com.jess.arms.base.delegate;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.jess.arms.integration.cache.Cache;
import com.jess.arms.p047di.component.AppComponent;

/* loaded from: classes.dex */
public interface IFragment {

    /* renamed from: com.jess.arms.base.delegate.IFragment$-CC  reason: invalid class name */
    /* loaded from: classes7.dex */
    public final /* synthetic */ class CC {
        public static void $default$initWidget(IFragment iFragment) {
        }
    }

    View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle);

    void initWidget();

    @NonNull
    Cache<String, Object> provideCache();

    void setData(@Nullable Object obj);

    void setupFragmentComponent(@NonNull AppComponent appComponent);

    boolean useEventBus();
}

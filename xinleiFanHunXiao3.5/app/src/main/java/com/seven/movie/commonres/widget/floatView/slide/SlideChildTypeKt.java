package com.seven.movie.commonres.widget.floatView.slide;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0002\u001a\n\u0010\b\u001a\u00020\t*\u00020\u0006\u001a\n\u0010\n\u001a\u00020\t*\u00020\u0006\u001a\n\u0010\u000b\u001a\u00020\t*\u00020\u0006\u001a\n\u0010\f\u001a\u00020\u0006*\u00020\u0006\u001a\n\u0010\r\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u000e\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u000f\u001a\u00020\u0005*\u00020\u0006\u001a\u0014\u0010\u0010\u001a\u00020\t*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m104d2 = {SlideChildTypeKt.BAR, "", SlideChildTypeKt.HEADER, SlideChildTypeKt.SLIDER, "checkType", "", "Landroid/view/View;", "type", "configSlideChildTypeBar", "", "configSlideChildTypeHeader", "configSlideChildTypeSlider", "findChildTypeHeader", "isSlideChildTypeBar", "isSlideChildTypeHeader", "isSlideChildTypeSlider", "setTypeTag", "CommonRes_hlw2Release"}, m103k = 2, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SlideChildTypeKt {
    @NotNull
    public static final String BAR = "BAR";
    @NotNull
    public static final String HEADER = "HEADER";
    @NotNull
    public static final String SLIDER = "SLIDER";

    private static final void setTypeTag(View view, String str) {
        if (view.getTag() == null) {
            view.setTag(str);
        }
    }

    public static final void configSlideChildTypeHeader(@NotNull View configSlideChildTypeHeader) {
        Intrinsics.checkNotNullParameter(configSlideChildTypeHeader, "$this$configSlideChildTypeHeader");
        setTypeTag(configSlideChildTypeHeader, HEADER);
    }

    public static final void configSlideChildTypeBar(@NotNull View configSlideChildTypeBar) {
        Intrinsics.checkNotNullParameter(configSlideChildTypeBar, "$this$configSlideChildTypeBar");
        setTypeTag(configSlideChildTypeBar, BAR);
    }

    public static final void configSlideChildTypeSlider(@NotNull View configSlideChildTypeSlider) {
        Intrinsics.checkNotNullParameter(configSlideChildTypeSlider, "$this$configSlideChildTypeSlider");
        setTypeTag(configSlideChildTypeSlider, SLIDER);
    }

    private static final boolean checkType(View view, String str) {
        return Intrinsics.areEqual(view.getTag(), str);
    }

    public static final boolean isSlideChildTypeHeader(@NotNull View isSlideChildTypeHeader) {
        Intrinsics.checkNotNullParameter(isSlideChildTypeHeader, "$this$isSlideChildTypeHeader");
        return checkType(isSlideChildTypeHeader, HEADER);
    }

    public static final boolean isSlideChildTypeBar(@NotNull View isSlideChildTypeBar) {
        Intrinsics.checkNotNullParameter(isSlideChildTypeBar, "$this$isSlideChildTypeBar");
        return checkType(isSlideChildTypeBar, BAR);
    }

    public static final boolean isSlideChildTypeSlider(@NotNull View isSlideChildTypeSlider) {
        Intrinsics.checkNotNullParameter(isSlideChildTypeSlider, "$this$isSlideChildTypeSlider");
        return checkType(isSlideChildTypeSlider, SLIDER);
    }

    @NotNull
    public static final View findChildTypeHeader(@NotNull View findChildTypeHeader) {
        Intrinsics.checkNotNullParameter(findChildTypeHeader, "$this$findChildTypeHeader");
        View findViewWithTag = findChildTypeHeader.findViewWithTag(HEADER);
        Intrinsics.checkNotNullExpressionValue(findViewWithTag, "findViewWithTag<View>(HEADER)");
        return findViewWithTag;
    }
}

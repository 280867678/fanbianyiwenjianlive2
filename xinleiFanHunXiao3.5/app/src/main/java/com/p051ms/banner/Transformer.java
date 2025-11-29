package com.p051ms.banner;

import androidx.viewpager.widget.ViewPager;
import com.p051ms.banner.transformer.AccordionTransformer;
import com.p051ms.banner.transformer.BackgroundToForegroundTransformer;
import com.p051ms.banner.transformer.CubeInTransformer;
import com.p051ms.banner.transformer.CubeOutTransformer;
import com.p051ms.banner.transformer.DefaultTransformer;
import com.p051ms.banner.transformer.DepthPageTransformer;
import com.p051ms.banner.transformer.FlipHorizontalTransformer;
import com.p051ms.banner.transformer.FlipVerticalTransformer;
import com.p051ms.banner.transformer.ForegroundToBackgroundTransformer;
import com.p051ms.banner.transformer.RotateDownTransformer;
import com.p051ms.banner.transformer.RotateUpTransformer;
import com.p051ms.banner.transformer.ScaleInOutTransformer;
import com.p051ms.banner.transformer.ScaleRightTransformer;
import com.p051ms.banner.transformer.ScaleTransformer;
import com.p051ms.banner.transformer.StackTransformer;
import com.p051ms.banner.transformer.TabletTransformer;
import com.p051ms.banner.transformer.ZoomInTransformer;
import com.p051ms.banner.transformer.ZoomOutSlideTransformer;
import com.p051ms.banner.transformer.ZoomOutTranformer;

/* renamed from: com.ms.banner.Transformer */
/* loaded from: classes8.dex */
public class Transformer {
    public static Class<? extends ViewPager.PageTransformer> Default = DefaultTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> Accordion = AccordionTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> BackgroundToForeground = BackgroundToForegroundTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> ForegroundToBackground = ForegroundToBackgroundTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> CubeIn = CubeInTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> CubeOut = CubeOutTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> DepthPage = DepthPageTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> FlipHorizontal = FlipHorizontalTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> FlipVertical = FlipVerticalTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> RotateDown = RotateDownTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> RotateUp = RotateUpTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> ScaleInOut = ScaleInOutTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> Scale = ScaleTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> ScaleRight = ScaleRightTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> Stack = StackTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> Tablet = TabletTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> ZoomIn = ZoomInTransformer.class;
    public static Class<? extends ViewPager.PageTransformer> ZoomOut = ZoomOutTranformer.class;
    public static Class<? extends ViewPager.PageTransformer> ZoomOutSlide = ZoomOutSlideTransformer.class;
}

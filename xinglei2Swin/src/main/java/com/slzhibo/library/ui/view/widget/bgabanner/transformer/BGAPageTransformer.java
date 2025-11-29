package com.slzhibo.library.ui.view.widget.bgabanner.transformer;

import android.view.View;
import androidx.viewpager.widget.ViewPager.PageTransformer;

public abstract class BGAPageTransformer implements PageTransformer {

    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect = new int[TransitionEffect.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect = r0;
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.Default;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.Alpha;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.Rotate;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.Cube;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.Flip;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.Accordion;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.ZoomFade;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.Fade;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0062 }
            r2 = 8;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0062 }
        L_0x0062:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.ZoomCenter;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x006e }
            r2 = 9;	 Catch:{ NoSuchFieldError -> 0x006e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x006e }
        L_0x006e:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.ZoomStack;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x007a }
            r2 = 10;	 Catch:{ NoSuchFieldError -> 0x007a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x007a }
        L_0x007a:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.Stack;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0086 }
            r2 = 11;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0086 }
        L_0x0086:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.Depth;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0092 }
            r2 = 12;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0092 }
        L_0x0092:
            r0 = $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect;	 Catch:{ NoSuchFieldError -> 0x009e }
            r1 = com.slzhibo.library.ui.view.widget.bgabanner.transformer.TransitionEffect.Zoom;	 Catch:{ NoSuchFieldError -> 0x009e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x009e }
            r2 = 13;	 Catch:{ NoSuchFieldError -> 0x009e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x009e }
        L_0x009e:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer.1.<clinit>():void");
        }
    }

    public abstract void handleInvisiblePage(View view, float f);

    public abstract void handleLeftPage(View view, float f);

    public abstract void handleRightPage(View view, float f);

    public void transformPage(View view, float f) {
        if (f < -1.0f) {
            handleInvisiblePage(view, f);
        } else if (f <= 0.0f) {
            handleLeftPage(view, f);
        } else if (f <= 1.0f) {
            handleRightPage(view, f);
        } else {
            handleInvisiblePage(view, f);
        }
    }

    public static BGAPageTransformer getPageTransformer(TransitionEffect transitionEffect) {
        switch (AnonymousClass1.$SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect[transitionEffect.ordinal()]) {
            case 1:
                return new DefaultPageTransformer();
            case 2:
                return new AlphaPageTransformer();
            case 3:
                return new RotatePageTransformer();
            case 4:
                return new CubePageTransformer();
            case 5:
                return new FlipPageTransformer();
            case 6:
                return new AccordionPageTransformer();
            case 7:
                return new ZoomFadePageTransformer();
            case 8:
                return new FadePageTransformer();
            case 9:
                return new ZoomCenterPageTransformer();
            case 10:
                return new ZoomStackPageTransformer();
            case 11:
                return new StackPageTransformer();
            case 12:
                return new DepthPageTransformer();
            case 13:
                return new ZoomPageTransformer();
            default:
                return new DefaultPageTransformer();
        }
    }
}

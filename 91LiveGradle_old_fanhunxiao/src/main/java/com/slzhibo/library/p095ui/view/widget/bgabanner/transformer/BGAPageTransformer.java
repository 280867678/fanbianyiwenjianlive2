package com.slzhibo.library.p095ui.view.widget.bgabanner.transformer;

import android.support.p002v4.view.ViewPager;
import android.view.View;

/* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer */
public abstract class BGAPageTransformer implements ViewPager.PageTransformer {
    public abstract void handleInvisiblePage(View view, float f);

    public abstract void handleLeftPage(View view, float f);

    public abstract void handleRightPage(View view, float f);

    @Override // android.support.p002v4.view.ViewPager.PageTransformer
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

    /* access modifiers changed from: package-private */
    /* renamed from: com.slzhibo.library.ui.view.widget.bgabanner.transformer.BGAPageTransformer$1 */
    public static /* synthetic */ class C40761 {

        /* renamed from: $SwitchMap$com$slzhibo$library$ui$view$widget$bgabanner$transformer$TransitionEffect */
        static final /* synthetic */ int[] f1913x71deff7d = new int[TransitionEffect.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|(3:25|26|28)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(28:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|28) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0040 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x004b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0056 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x007a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0086 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0092 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0035 */
        static {
            f1913x71deff7d[TransitionEffect.Default.ordinal()] = 1;
            f1913x71deff7d[TransitionEffect.Alpha.ordinal()] = 2;
            f1913x71deff7d[TransitionEffect.Rotate.ordinal()] = 3;
            f1913x71deff7d[TransitionEffect.Cube.ordinal()] = 4;
            f1913x71deff7d[TransitionEffect.Flip.ordinal()] = 5;
            f1913x71deff7d[TransitionEffect.Accordion.ordinal()] = 6;
            f1913x71deff7d[TransitionEffect.ZoomFade.ordinal()] = 7;
            f1913x71deff7d[TransitionEffect.Fade.ordinal()] = 8;
            f1913x71deff7d[TransitionEffect.ZoomCenter.ordinal()] = 9;
            f1913x71deff7d[TransitionEffect.ZoomStack.ordinal()] = 10;
            f1913x71deff7d[TransitionEffect.Stack.ordinal()] = 11;
            f1913x71deff7d[TransitionEffect.Depth.ordinal()] = 12;
            try {
                f1913x71deff7d[TransitionEffect.Zoom.ordinal()] = 13;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static BGAPageTransformer getPageTransformer(TransitionEffect transitionEffect) {
        switch (C40761.f1913x71deff7d[transitionEffect.ordinal()]) {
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

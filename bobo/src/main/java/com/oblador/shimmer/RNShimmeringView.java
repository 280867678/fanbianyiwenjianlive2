package com.oblador.shimmer;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.shimmer.ShimmerFrameLayout;

public class RNShimmeringView extends ShimmerFrameLayout {
    private float mSpeed = 0.0f;

    public RNShimmeringView(Context context) {
        super(context);
    }

    public RNShimmeringView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RNShimmeringView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public float getSpeed() {
        return this.mSpeed;
    }

    public void setSpeed(float f) {
        this.mSpeed = f;
        setDuration(getDuration());
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.mSpeed > 0.0f) {
            int i5 = AnonymousClass1.$SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle[getAngle().ordinal()];
            int i6 = (int) (((float) (((i5 == 1 || i5 == 2) ? i4 - i2 : i3 - i) * 1000)) / this.mSpeed);
            if (i6 != getDuration()) {
                setDuration(i6);
            }
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    /* renamed from: com.oblador.shimmer.RNShimmeringView$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle = new int[ShimmerFrameLayout.MaskAngle.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(10:0|1|2|3|4|5|6|7|8|10) */
        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        static {
            $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle[ShimmerFrameLayout.MaskAngle.CW_90.ordinal()] = 1;
            $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle[ShimmerFrameLayout.MaskAngle.CW_270.ordinal()] = 2;
            $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle[ShimmerFrameLayout.MaskAngle.CW_0.ordinal()] = 3;
            try {
                $SwitchMap$com$facebook$shimmer$ShimmerFrameLayout$MaskAngle[ShimmerFrameLayout.MaskAngle.CW_180.ordinal()] = 4;
            } catch (NoSuchFieldError unused) {
            }
        }
    }
}

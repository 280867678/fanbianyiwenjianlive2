package com.oblador.shimmer;

import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.tencent.smtt.sdk.TbsListener;

public class RNShimmerManager extends ViewGroupManager<RNShimmeringView> {
    public static final String REACT_CLASS = "RNShimmeringView";

    @Override // com.facebook.react.bridge.NativeModule, com.facebook.react.uimanager.ViewManager
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public RNShimmeringView createViewInstance(ThemedReactContext themedReactContext) {
        return new RNShimmeringView(themedReactContext);
    }

    @ReactProp(defaultBoolean = true, name = "animating")
    public void setAnimating(RNShimmeringView rNShimmeringView, boolean z) {
        if (z != rNShimmeringView.isAutoStart()) {
            rNShimmeringView.setAutoStart(z);
            rNShimmeringView.invalidate();
        }
    }

    @ReactProp(defaultFloat = 0.5f, name = "shimmeringOpacity")
    public void setShimmeringOpacity(RNShimmeringView rNShimmeringView, float f) {
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f != rNShimmeringView.getBaseAlpha()) {
            rNShimmeringView.setBaseAlpha(f);
            rNShimmeringView.invalidate();
        }
    }

    @ReactProp(defaultFloat = 0.0f, name = "intensity")
    public void setAnimationOpacity(RNShimmeringView rNShimmeringView, float f) {
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f != rNShimmeringView.getIntensity()) {
            rNShimmeringView.setIntensity(f);
            rNShimmeringView.invalidate();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @ReactProp(name = "shimmeringDirection")
    public void setAnimating(RNShimmeringView rNShimmeringView, String str) {
        char c;
        ShimmerFrameLayout.MaskAngle maskAngle = ShimmerFrameLayout.MaskAngle.CW_0;
        int hashCode = str.hashCode();
        if (hashCode != 3739) {
            if (hashCode != 3089570) {
                if (hashCode != 3317767) {
                    if (hashCode == 108511772 && str.equals("right")) {
                        c = 3;
                        if (c == 0) {
                            maskAngle = ShimmerFrameLayout.MaskAngle.CW_270;
                        } else if (c == 1) {
                            maskAngle = ShimmerFrameLayout.MaskAngle.CW_180;
                        } else if (c == 2) {
                            maskAngle = ShimmerFrameLayout.MaskAngle.CW_90;
                        }
                        if (maskAngle != rNShimmeringView.getAngle()) {
                            rNShimmeringView.setAngle(maskAngle);
                            rNShimmeringView.invalidate();
                            return;
                        }
                        return;
                    }
                } else if (str.equals("left")) {
                    c = 1;
                    if (c == 0) {
                    }
                    if (maskAngle != rNShimmeringView.getAngle()) {
                    }
                }
            } else if (str.equals("down")) {
                c = 2;
                if (c == 0) {
                }
                if (maskAngle != rNShimmeringView.getAngle()) {
                }
            }
        } else if (str.equals("up")) {
            c = 0;
            if (c == 0) {
            }
            if (maskAngle != rNShimmeringView.getAngle()) {
            }
        }
        c = 65535;
        if (c == 0) {
        }
        if (maskAngle != rNShimmeringView.getAngle()) {
        }
    }

    @ReactProp(defaultInt = 1000, name = "duration")
    public void setDuration(RNShimmeringView rNShimmeringView, int i) {
        if (i < 0) {
            i = 0;
        }
        if (i != rNShimmeringView.getDuration()) {
            rNShimmeringView.setDuration(i);
            rNShimmeringView.invalidate();
        }
    }

    @ReactProp(defaultInt = 400, name = "pauseDuration")
    public void setPauseDuration(RNShimmeringView rNShimmeringView, int i) {
        if (i < 0) {
            i = 0;
        }
        if (i != rNShimmeringView.getRepeatDelay()) {
            rNShimmeringView.setRepeatDelay(i);
            rNShimmeringView.invalidate();
        }
    }

    @ReactProp(defaultFloat = 0.0f, name = "tilt")
    public void setTilt(RNShimmeringView rNShimmeringView, int i) {
        float f = (float) i;
        if (f != rNShimmeringView.getTilt()) {
            rNShimmeringView.setTilt(f);
            rNShimmeringView.invalidate();
        }
    }

    @ReactProp(defaultInt = TbsListener.ErrorCode.RENAME_SUCCESS, name = TransferTable.COLUMN_SPEED)
    public void setSpeed(RNShimmeringView rNShimmeringView, int i) {
        if (i < 0) {
            i = 0;
        }
        float f = (float) i;
        if (f != rNShimmeringView.getSpeed()) {
            rNShimmeringView.setSpeed(f);
            rNShimmeringView.invalidate();
        }
    }
}

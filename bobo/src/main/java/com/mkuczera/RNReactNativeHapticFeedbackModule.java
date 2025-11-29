package com.mkuczera;

import android.os.Vibrator;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

public class RNReactNativeHapticFeedbackModule extends ReactContextBaseJavaModule {
    ReactApplicationContext reactContext;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNReactNativeHapticFeedback";
    }

    public RNReactNativeHapticFeedbackModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    /* JADX INFO: Can't fix incorrect switch cases order, some code will duplicate */
    @ReactMethod
    public void trigger(String str) {
        char c;
        Vibrator vibrator = (Vibrator) this.reactContext.getSystemService("vibrator");
        if (vibrator != null) {
            long[] jArr = {0, 20};
            switch (str.hashCode()) {
                case -2129727439:
                    if (str.equals("notificationWarning")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -1904861407:
                    if (str.equals("impactHeavy")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1901042832:
                    if (str.equals("impactLight")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1595984931:
                    if (str.equals("notificationError")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -826376040:
                    if (str.equals("notificationSuccess")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1222061147:
                    if (str.equals("impactMedium")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c == 0) {
                jArr = new long[]{0, 20};
            } else if (c == 1) {
                jArr = new long[]{0, 40};
            } else if (c == 2) {
                jArr = new long[]{0, 60};
            } else if (c == 3) {
                jArr = new long[]{0, 40, 60, 20};
            } else if (c == 4) {
                jArr = new long[]{0, 20, 60, 40};
            } else if (c == 5) {
                jArr = new long[]{0, 20, 40, 30, 40, 40};
            }
            vibrator.vibrate(jArr, -1);
        }
    }
}

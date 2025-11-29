package androidx.core.graphics;

import android.graphics.BlendMode;
import android.graphics.PorterDuff.Mode;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

class BlendModeUtils {

    /* renamed from: androidx.core.graphics.BlendModeUtils$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$core$graphics$BlendModeCompat = new int[BlendModeCompat.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = androidx.core.graphics.BlendModeCompat.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$core$graphics$BlendModeCompat = r0;
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.core.graphics.BlendModeCompat.CLEAR;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.core.graphics.BlendModeCompat.SRC;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = androidx.core.graphics.BlendModeCompat.DST;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = androidx.core.graphics.BlendModeCompat.SRC_OVER;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = androidx.core.graphics.BlendModeCompat.DST_OVER;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = androidx.core.graphics.BlendModeCompat.SRC_IN;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = androidx.core.graphics.BlendModeCompat.DST_IN;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = androidx.core.graphics.BlendModeCompat.SRC_OUT;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0062 }
            r2 = 8;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0062 }
        L_0x0062:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = androidx.core.graphics.BlendModeCompat.DST_OUT;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x006e }
            r2 = 9;	 Catch:{ NoSuchFieldError -> 0x006e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x006e }
        L_0x006e:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = androidx.core.graphics.BlendModeCompat.SRC_ATOP;	 Catch:{ NoSuchFieldError -> 0x007a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x007a }
            r2 = 10;	 Catch:{ NoSuchFieldError -> 0x007a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x007a }
        L_0x007a:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r1 = androidx.core.graphics.BlendModeCompat.DST_ATOP;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0086 }
            r2 = 11;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0086 }
        L_0x0086:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r1 = androidx.core.graphics.BlendModeCompat.XOR;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0092 }
            r2 = 12;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0092 }
        L_0x0092:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x009e }
            r1 = androidx.core.graphics.BlendModeCompat.PLUS;	 Catch:{ NoSuchFieldError -> 0x009e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x009e }
            r2 = 13;	 Catch:{ NoSuchFieldError -> 0x009e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x009e }
        L_0x009e:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r1 = androidx.core.graphics.BlendModeCompat.MODULATE;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00aa }
            r2 = 14;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00aa }
        L_0x00aa:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r1 = androidx.core.graphics.BlendModeCompat.SCREEN;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r2 = 15;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00b6 }
        L_0x00b6:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r1 = androidx.core.graphics.BlendModeCompat.OVERLAY;	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r2 = 16;	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00c2 }
        L_0x00c2:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x00ce }
            r1 = androidx.core.graphics.BlendModeCompat.DARKEN;	 Catch:{ NoSuchFieldError -> 0x00ce }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00ce }
            r2 = 17;	 Catch:{ NoSuchFieldError -> 0x00ce }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00ce }
        L_0x00ce:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x00da }
            r1 = androidx.core.graphics.BlendModeCompat.LIGHTEN;	 Catch:{ NoSuchFieldError -> 0x00da }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00da }
            r2 = 18;	 Catch:{ NoSuchFieldError -> 0x00da }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00da }
        L_0x00da:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x00e6 }
            r1 = androidx.core.graphics.BlendModeCompat.COLOR_DODGE;	 Catch:{ NoSuchFieldError -> 0x00e6 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00e6 }
            r2 = 19;	 Catch:{ NoSuchFieldError -> 0x00e6 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00e6 }
        L_0x00e6:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x00f2 }
            r1 = androidx.core.graphics.BlendModeCompat.COLOR_BURN;	 Catch:{ NoSuchFieldError -> 0x00f2 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00f2 }
            r2 = 20;	 Catch:{ NoSuchFieldError -> 0x00f2 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00f2 }
        L_0x00f2:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x00fe }
            r1 = androidx.core.graphics.BlendModeCompat.HARD_LIGHT;	 Catch:{ NoSuchFieldError -> 0x00fe }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00fe }
            r2 = 21;	 Catch:{ NoSuchFieldError -> 0x00fe }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00fe }
        L_0x00fe:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x010a }
            r1 = androidx.core.graphics.BlendModeCompat.SOFT_LIGHT;	 Catch:{ NoSuchFieldError -> 0x010a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x010a }
            r2 = 22;	 Catch:{ NoSuchFieldError -> 0x010a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x010a }
        L_0x010a:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x0116 }
            r1 = androidx.core.graphics.BlendModeCompat.DIFFERENCE;	 Catch:{ NoSuchFieldError -> 0x0116 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0116 }
            r2 = 23;	 Catch:{ NoSuchFieldError -> 0x0116 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0116 }
        L_0x0116:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x0122 }
            r1 = androidx.core.graphics.BlendModeCompat.EXCLUSION;	 Catch:{ NoSuchFieldError -> 0x0122 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0122 }
            r2 = 24;	 Catch:{ NoSuchFieldError -> 0x0122 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0122 }
        L_0x0122:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x012e }
            r1 = androidx.core.graphics.BlendModeCompat.MULTIPLY;	 Catch:{ NoSuchFieldError -> 0x012e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x012e }
            r2 = 25;	 Catch:{ NoSuchFieldError -> 0x012e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x012e }
        L_0x012e:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x013a }
            r1 = androidx.core.graphics.BlendModeCompat.HUE;	 Catch:{ NoSuchFieldError -> 0x013a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x013a }
            r2 = 26;	 Catch:{ NoSuchFieldError -> 0x013a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x013a }
        L_0x013a:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x0146 }
            r1 = androidx.core.graphics.BlendModeCompat.SATURATION;	 Catch:{ NoSuchFieldError -> 0x0146 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0146 }
            r2 = 27;	 Catch:{ NoSuchFieldError -> 0x0146 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0146 }
        L_0x0146:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x0152 }
            r1 = androidx.core.graphics.BlendModeCompat.COLOR;	 Catch:{ NoSuchFieldError -> 0x0152 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0152 }
            r2 = 28;	 Catch:{ NoSuchFieldError -> 0x0152 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0152 }
        L_0x0152:
            r0 = $SwitchMap$androidx$core$graphics$BlendModeCompat;	 Catch:{ NoSuchFieldError -> 0x015e }
            r1 = androidx.core.graphics.BlendModeCompat.LUMINOSITY;	 Catch:{ NoSuchFieldError -> 0x015e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x015e }
            r2 = 29;	 Catch:{ NoSuchFieldError -> 0x015e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x015e }
        L_0x015e:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.BlendModeUtils.1.<clinit>():void");
        }
    }

    @RequiresApi(29)
    @Nullable
    static BlendMode obtainBlendModeFromCompat(@NonNull BlendModeCompat blendModeCompat) {
        switch (AnonymousClass1.$SwitchMap$androidx$core$graphics$BlendModeCompat[blendModeCompat.ordinal()]) {
            case 1:
                return BlendMode.CLEAR;
            case 2:
                return BlendMode.SRC;
            case 3:
                return BlendMode.DST;
            case 4:
                return BlendMode.SRC_OVER;
            case 5:
                return BlendMode.DST_OVER;
            case 6:
                return BlendMode.SRC_IN;
            case 7:
                return BlendMode.DST_IN;
            case 8:
                return BlendMode.SRC_OUT;
            case 9:
                return BlendMode.DST_OUT;
            case 10:
                return BlendMode.SRC_ATOP;
            case 11:
                return BlendMode.DST_ATOP;
            case 12:
                return BlendMode.XOR;
            case 13:
                return BlendMode.PLUS;
            case 14:
                return BlendMode.MODULATE;
            case 15:
                return BlendMode.SCREEN;
            case 16:
                return BlendMode.OVERLAY;
            case 17:
                return BlendMode.DARKEN;
            case 18:
                return BlendMode.LIGHTEN;
            case 19:
                return BlendMode.COLOR_DODGE;
            case 20:
                return BlendMode.COLOR_BURN;
            case 21:
                return BlendMode.HARD_LIGHT;
            case 22:
                return BlendMode.SOFT_LIGHT;
            case 23:
                return BlendMode.DIFFERENCE;
            case 24:
                return BlendMode.EXCLUSION;
            case 25:
                return BlendMode.MULTIPLY;
            case 26:
                return BlendMode.HUE;
            case 27:
                return BlendMode.SATURATION;
            case 28:
                return BlendMode.COLOR;
            case 29:
                return BlendMode.LUMINOSITY;
            default:
                return null;
        }
    }

    @Nullable
    static Mode obtainPorterDuffFromCompat(@Nullable BlendModeCompat blendModeCompat) {
        if (blendModeCompat == null) {
            return null;
        }
        switch (AnonymousClass1.$SwitchMap$androidx$core$graphics$BlendModeCompat[blendModeCompat.ordinal()]) {
            case 1:
                return Mode.CLEAR;
            case 2:
                return Mode.SRC;
            case 3:
                return Mode.DST;
            case 4:
                return Mode.SRC_OVER;
            case 5:
                return Mode.DST_OVER;
            case 6:
                return Mode.SRC_IN;
            case 7:
                return Mode.DST_IN;
            case 8:
                return Mode.SRC_OUT;
            case 9:
                return Mode.DST_OUT;
            case 10:
                return Mode.SRC_ATOP;
            case 11:
                return Mode.DST_ATOP;
            case 12:
                return Mode.XOR;
            case 13:
                return Mode.ADD;
            case 14:
                return Mode.MULTIPLY;
            case 15:
                return Mode.SCREEN;
            case 16:
                return Mode.OVERLAY;
            case 17:
                return Mode.DARKEN;
            case 18:
                return Mode.LIGHTEN;
            default:
                return null;
        }
    }

    private BlendModeUtils() {
    }
}

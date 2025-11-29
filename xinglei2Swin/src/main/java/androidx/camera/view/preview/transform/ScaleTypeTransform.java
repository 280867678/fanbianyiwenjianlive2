package androidx.camera.view.preview.transform;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.camera.view.PreviewView.ScaleType;
import androidx.camera.view.preview.transform.transformation.ScaleTransformation;
import androidx.camera.view.preview.transform.transformation.Transformation;
import androidx.camera.view.preview.transform.transformation.TranslationTransformation;

final class ScaleTypeTransform {

    /* renamed from: androidx.camera.view.preview.transform.ScaleTypeTransform$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$view$PreviewView$ScaleType = new int[ScaleType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = androidx.camera.view.PreviewView.ScaleType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$camera$view$PreviewView$ScaleType = r0;
            r0 = $SwitchMap$androidx$camera$view$PreviewView$ScaleType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.camera.view.PreviewView.ScaleType.FILL_START;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$camera$view$PreviewView$ScaleType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.camera.view.PreviewView.ScaleType.FILL_CENTER;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$androidx$camera$view$PreviewView$ScaleType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = androidx.camera.view.PreviewView.ScaleType.FILL_END;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$androidx$camera$view$PreviewView$ScaleType;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = androidx.camera.view.PreviewView.ScaleType.FIT_START;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$androidx$camera$view$PreviewView$ScaleType;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = androidx.camera.view.PreviewView.ScaleType.FIT_CENTER;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$androidx$camera$view$PreviewView$ScaleType;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = androidx.camera.view.PreviewView.ScaleType.FIT_END;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.preview.transform.ScaleTypeTransform.1.<clinit>():void");
        }
    }

    private ScaleTypeTransform() {
    }

    static Transformation getTransformation(@NonNull View view, @NonNull View view2, @NonNull ScaleType scaleType) {
        Transformation scale = getScale(view, view2, scaleType);
        return scale.add(getScaledTranslation(view, view2, scaleType, new Pair(Float.valueOf(view2.getScaleX() * scale.getScaleX()), Float.valueOf(view2.getScaleY() * scale.getScaleY()))));
    }

    private static ScaleTransformation getScale(@NonNull View view, @NonNull View view2, ScaleType scaleType) {
        switch (AnonymousClass1.$SwitchMap$androidx$camera$view$PreviewView$ScaleType[scaleType.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return ScaleTransform.fill(view, view2);
            case 4:
            case 5:
            case 6:
                return ScaleTransform.fit(view, view2);
            default:
                view2 = new StringBuilder();
                view2.append("Unknown scale type ");
                view2.append(scaleType);
                throw new IllegalArgumentException(view2.toString());
        }
    }

    private static TranslationTransformation getScaledTranslation(@NonNull View view, @NonNull View view2, @NonNull ScaleType scaleType, @NonNull Pair<Float, Float> pair) {
        switch (AnonymousClass1.$SwitchMap$androidx$camera$view$PreviewView$ScaleType[scaleType.ordinal()]) {
            case 1:
            case 4:
                return TranslationTransform.start(view2, pair);
            case 2:
            case 5:
                return TranslationTransform.center(view, view2);
            case 3:
            case 6:
                return TranslationTransform.end(view, view2, pair);
            default:
                view2 = new StringBuilder();
                view2.append("Unknown scale type ");
                view2.append(scaleType);
                throw new IllegalArgumentException(view2.toString());
        }
    }
}

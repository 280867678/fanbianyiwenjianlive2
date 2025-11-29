package androidx.core.graphics;

import android.graphics.Matrix;
import android.graphics.Shader;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class ShaderKt {
    public static final void transform(Shader shader, AbstractC2015wv<? super Matrix, C2122zs> wvVar) {
        C1907tw.OooO0o0(shader, "<this>");
        C1907tw.OooO0o0(wvVar, "block");
        Matrix matrix = new Matrix();
        shader.getLocalMatrix(matrix);
        wvVar.invoke(matrix);
        shader.setLocalMatrix(matrix);
    }
}

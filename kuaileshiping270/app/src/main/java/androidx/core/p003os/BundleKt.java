package androidx.core.p003os;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import java.io.Serializable;

/* renamed from: androidx.core.os.BundleKt */
/* loaded from: classes3.dex */
public final class BundleKt {
    public static final Bundle bundleOf(C1795qs<String, ? extends Object>... qsVarArr) {
        C1907tw.OooO0o0(qsVarArr, "pairs");
        Bundle bundle = new Bundle(qsVarArr.length);
        int length = qsVarArr.length;
        int i = 0;
        while (i < length) {
            C1795qs<String, ? extends Object> qsVar = qsVarArr[i];
            i++;
            String OooO00o = qsVar.OooO00o();
            Object OooO0O0 = qsVar.OooO0O0();
            if (OooO0O0 == null) {
                bundle.putString(OooO00o, null);
            } else if (OooO0O0 instanceof Boolean) {
                bundle.putBoolean(OooO00o, ((Boolean) OooO0O0).booleanValue());
            } else if (OooO0O0 instanceof Byte) {
                bundle.putByte(OooO00o, ((Number) OooO0O0).byteValue());
            } else if (OooO0O0 instanceof Character) {
                bundle.putChar(OooO00o, ((Character) OooO0O0).charValue());
            } else if (OooO0O0 instanceof Double) {
                bundle.putDouble(OooO00o, ((Number) OooO0O0).doubleValue());
            } else if (OooO0O0 instanceof Float) {
                bundle.putFloat(OooO00o, ((Number) OooO0O0).floatValue());
            } else if (OooO0O0 instanceof Integer) {
                bundle.putInt(OooO00o, ((Number) OooO0O0).intValue());
            } else if (OooO0O0 instanceof Long) {
                bundle.putLong(OooO00o, ((Number) OooO0O0).longValue());
            } else if (OooO0O0 instanceof Short) {
                bundle.putShort(OooO00o, ((Number) OooO0O0).shortValue());
            } else if (OooO0O0 instanceof Bundle) {
                bundle.putBundle(OooO00o, (Bundle) OooO0O0);
            } else if (OooO0O0 instanceof CharSequence) {
                bundle.putCharSequence(OooO00o, (CharSequence) OooO0O0);
            } else if (OooO0O0 instanceof Parcelable) {
                bundle.putParcelable(OooO00o, (Parcelable) OooO0O0);
            } else if (OooO0O0 instanceof boolean[]) {
                bundle.putBooleanArray(OooO00o, (boolean[]) OooO0O0);
            } else if (OooO0O0 instanceof byte[]) {
                bundle.putByteArray(OooO00o, (byte[]) OooO0O0);
            } else if (OooO0O0 instanceof char[]) {
                bundle.putCharArray(OooO00o, (char[]) OooO0O0);
            } else if (OooO0O0 instanceof double[]) {
                bundle.putDoubleArray(OooO00o, (double[]) OooO0O0);
            } else if (OooO0O0 instanceof float[]) {
                bundle.putFloatArray(OooO00o, (float[]) OooO0O0);
            } else if (OooO0O0 instanceof int[]) {
                bundle.putIntArray(OooO00o, (int[]) OooO0O0);
            } else if (OooO0O0 instanceof long[]) {
                bundle.putLongArray(OooO00o, (long[]) OooO0O0);
            } else if (OooO0O0 instanceof short[]) {
                bundle.putShortArray(OooO00o, (short[]) OooO0O0);
            } else if (OooO0O0 instanceof Object[]) {
                Class<?> componentType = OooO0O0.getClass().getComponentType();
                C1907tw.OooO0OO(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    if (OooO0O0 != null) {
                        bundle.putParcelableArray(OooO00o, (Parcelable[]) OooO0O0);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    }
                } else if (String.class.isAssignableFrom(componentType)) {
                    if (OooO0O0 != null) {
                        bundle.putStringArray(OooO00o, (String[]) OooO0O0);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    }
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    if (OooO0O0 != null) {
                        bundle.putCharSequenceArray(OooO00o, (CharSequence[]) OooO0O0);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    }
                } else if (Serializable.class.isAssignableFrom(componentType)) {
                    bundle.putSerializable(OooO00o, (Serializable) OooO0O0);
                } else {
                    String canonicalName = componentType.getCanonicalName();
                    throw new IllegalArgumentException("Illegal value array type " + ((Object) canonicalName) + " for key \"" + OooO00o + '\"');
                }
            } else if (OooO0O0 instanceof Serializable) {
                bundle.putSerializable(OooO00o, (Serializable) OooO0O0);
            } else if (Build.VERSION.SDK_INT >= 18 && (OooO0O0 instanceof IBinder)) {
                bundle.putBinder(OooO00o, (IBinder) OooO0O0);
            } else if (Build.VERSION.SDK_INT >= 21 && (OooO0O0 instanceof Size)) {
                bundle.putSize(OooO00o, (Size) OooO0O0);
            } else if (Build.VERSION.SDK_INT < 21 || !(OooO0O0 instanceof SizeF)) {
                String canonicalName2 = OooO0O0.getClass().getCanonicalName();
                throw new IllegalArgumentException("Illegal value type " + ((Object) canonicalName2) + " for key \"" + OooO00o + '\"');
            } else {
                bundle.putSizeF(OooO00o, (SizeF) OooO0O0);
            }
        }
        return bundle;
    }
}

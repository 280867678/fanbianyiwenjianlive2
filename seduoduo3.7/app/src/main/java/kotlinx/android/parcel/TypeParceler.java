package kotlinx.android.parcel;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.Repeatable;
import kotlinx.android.parcel.Parceler;

/* compiled from: TypeParceler.kt */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.SOURCE)
@Repeatable
/* loaded from: classes.dex */
public @interface TypeParceler<T, P extends Parceler<? super T>> {
}

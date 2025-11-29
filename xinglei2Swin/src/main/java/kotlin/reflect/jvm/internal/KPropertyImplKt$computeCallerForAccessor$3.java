package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.KPropertyImpl.Accessor;
import kotlin.reflect.jvm.internal.calls.CallerImpl;
import kotlin.reflect.jvm.internal.calls.CallerImpl.FieldGetter.BoundInstance;
import kotlin.reflect.jvm.internal.calls.CallerImpl.FieldGetter.BoundJvmStaticInObject;
import kotlin.reflect.jvm.internal.calls.CallerImpl.FieldGetter.Instance;
import kotlin.reflect.jvm.internal.calls.CallerImpl.FieldGetter.JvmStaticInObject;
import kotlin.reflect.jvm.internal.calls.CallerImpl.FieldGetter.Static;
import kotlin.reflect.jvm.internal.calls.CallerImpl.FieldSetter;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"computeFieldCaller", "Lkotlin/reflect/jvm/internal/calls/CallerImpl;", "Ljava/lang/reflect/Field;", "field", "invoke"}, k = 3, mv = {1, 4, 0})
final class KPropertyImplKt$computeCallerForAccessor$3 extends Lambda implements Function1<Field, CallerImpl<? extends Field>> {
    final /* synthetic */ boolean $isGetter;
    final /* synthetic */ KPropertyImplKt$computeCallerForAccessor$1 $isJvmStaticProperty$1;
    final /* synthetic */ KPropertyImplKt$computeCallerForAccessor$2 $isNotNullProperty$2;
    final /* synthetic */ Accessor $this_computeCallerForAccessor;

    KPropertyImplKt$computeCallerForAccessor$3(Accessor accessor, boolean z, KPropertyImplKt$computeCallerForAccessor$2 kPropertyImplKt$computeCallerForAccessor$2, KPropertyImplKt$computeCallerForAccessor$1 kPropertyImplKt$computeCallerForAccessor$1) {
        this.$this_computeCallerForAccessor = accessor;
        this.$isGetter = z;
        this.$isNotNullProperty$2 = kPropertyImplKt$computeCallerForAccessor$2;
        this.$isJvmStaticProperty$1 = kPropertyImplKt$computeCallerForAccessor$1;
        super(1);
    }

    @NotNull
    public final CallerImpl<Field> invoke(@NotNull Field field) {
        Intrinsics.checkNotNullParameter(field, "field");
        if (!KPropertyImplKt.isJvmFieldPropertyInCompanionObject(this.$this_computeCallerForAccessor.getProperty().getDescriptor())) {
            if (Modifier.isStatic(field.getModifiers())) {
                if (this.$isJvmStaticProperty$1.invoke()) {
                    if (this.$isGetter) {
                        if (this.$this_computeCallerForAccessor.isBound()) {
                            return new BoundJvmStaticInObject(field);
                        }
                        return new JvmStaticInObject(field);
                    } else if (this.$this_computeCallerForAccessor.isBound()) {
                        return new FieldSetter.BoundJvmStaticInObject(field, this.$isNotNullProperty$2.invoke());
                    } else {
                        return new FieldSetter.JvmStaticInObject(field, this.$isNotNullProperty$2.invoke());
                    }
                } else if (this.$isGetter) {
                    return new Static(field);
                } else {
                    return new FieldSetter.Static(field, this.$isNotNullProperty$2.invoke());
                }
            }
        }
        if (this.$isGetter) {
            if (this.$this_computeCallerForAccessor.isBound()) {
                return new BoundInstance(field, KPropertyImplKt.getBoundReceiver(this.$this_computeCallerForAccessor));
            }
            return new Instance(field);
        } else if (this.$this_computeCallerForAccessor.isBound()) {
            return new FieldSetter.BoundInstance(field, this.$isNotNullProperty$2.invoke(), KPropertyImplKt.getBoundReceiver(this.$this_computeCallerForAccessor));
        } else {
            return new FieldSetter.Instance(field, this.$isNotNullProperty$2.invoke());
        }
    }
}

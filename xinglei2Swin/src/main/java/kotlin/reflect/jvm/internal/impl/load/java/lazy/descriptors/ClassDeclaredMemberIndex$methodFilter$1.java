package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import org.fourthline.cling.support.messagebox.parser.MessageElement;
import org.jetbrains.annotations.NotNull;

final class ClassDeclaredMemberIndex$methodFilter$1 extends Lambda implements Function1<JavaMethod, Boolean> {
    final /* synthetic */ ClassDeclaredMemberIndex this$0;

    ClassDeclaredMemberIndex$methodFilter$1(ClassDeclaredMemberIndex classDeclaredMemberIndex) {
        this.this$0 = classDeclaredMemberIndex;
        super(1);
    }

    public final boolean invoke(@NotNull JavaMethod javaMethod) {
        Intrinsics.checkNotNullParameter(javaMethod, MessageElement.XPATH_PREFIX);
        return (((Boolean) this.this$0.memberFilter.invoke(javaMethod)).booleanValue() && DescriptorResolverUtils.isObjectMethodInInterface(javaMethod) == null) ? true : null;
    }
}

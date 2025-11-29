package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses$MockClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker.EMPTY;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

final class DeserializedClassDescriptor$DeserializedClassTypeConstructor extends AbstractClassTypeConstructor {
    private final NotNullLazyValue<List<TypeParameterDescriptor>> parameters;
    final /* synthetic */ DeserializedClassDescriptor this$0;

    public boolean isDenotable() {
        return true;
    }

    public DeserializedClassDescriptor$DeserializedClassTypeConstructor(DeserializedClassDescriptor deserializedClassDescriptor) {
        this.this$0 = deserializedClassDescriptor;
        super(deserializedClassDescriptor.getC().getStorageManager());
        this.parameters = deserializedClassDescriptor.getC().getStorageManager().createLazyValue(new DeserializedClassDescriptor$DeserializedClassTypeConstructor$parameters$1(this));
    }

    @NotNull
    protected Collection<KotlinType> computeSupertypes() {
        Iterable<ProtoBuf$Type> supertypes = ProtoTypeTableUtilKt.supertypes(this.this$0.getClassProto(), this.this$0.getC().getTypeTable());
        Collection arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(supertypes, 10));
        for (ProtoBuf$Type type : supertypes) {
            arrayList.add(this.this$0.getC().getTypeDeserializer().type(type));
        }
        Iterable<KotlinType> plus = CollectionsKt___CollectionsKt.plus(arrayList, this.this$0.getC().getComponents().getAdditionalClassPartsProvider().getSupertypes(this.this$0));
        Iterable<NotFoundClasses$MockClassDescriptor> arrayList2 = new ArrayList();
        for (KotlinType constructor : plus) {
            ClassifierDescriptor declarationDescriptor = constructor.getConstructor().getDeclarationDescriptor();
            if (!(declarationDescriptor instanceof NotFoundClasses$MockClassDescriptor)) {
                declarationDescriptor = null;
            }
            NotFoundClasses$MockClassDescriptor notFoundClasses$MockClassDescriptor = (NotFoundClasses$MockClassDescriptor) declarationDescriptor;
            if (notFoundClasses$MockClassDescriptor != null) {
                arrayList2.add(notFoundClasses$MockClassDescriptor);
            }
        }
        if ((arrayList2.isEmpty() ^ 1) != 0) {
            ErrorReporter errorReporter = this.this$0.getC().getComponents().getErrorReporter();
            ClassDescriptor classDescriptor = this.this$0;
            Object arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            for (NotFoundClasses$MockClassDescriptor notFoundClasses$MockClassDescriptor2 : arrayList2) {
                Object asString;
                ClassId classId = DescriptorUtilsKt.getClassId(notFoundClasses$MockClassDescriptor2);
                if (classId != null) {
                    FqName asSingleFqName = classId.asSingleFqName();
                    if (asSingleFqName != null) {
                        asString = asSingleFqName.asString();
                        if (asString != null) {
                            arrayList3.add(asString);
                        }
                    }
                }
                asString = notFoundClasses$MockClassDescriptor2.getName().asString();
                arrayList3.add(asString);
            }
            errorReporter.reportIncompleteHierarchy(classDescriptor, arrayList3);
        }
        return CollectionsKt___CollectionsKt.toList(plus);
    }

    @NotNull
    public List<TypeParameterDescriptor> getParameters() {
        return (List) this.parameters.invoke();
    }

    @NotNull
    public DeserializedClassDescriptor getDeclarationDescriptor() {
        return this.this$0;
    }

    @NotNull
    public String toString() {
        String name = this.this$0.getName().toString();
        Intrinsics.checkNotNullExpressionValue(name, "name.toString()");
        return name;
    }

    @NotNull
    protected SupertypeLoopChecker getSupertypeLoopChecker() {
        return EMPTY.INSTANCE;
    }
}

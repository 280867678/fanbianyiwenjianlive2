package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionInterfacePackageFragment;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BuiltInFictitiousFunctionClassFactory implements ClassDescriptorFactory {
    public static final Companion Companion = new Companion();
    private final ModuleDescriptor module;
    private final StorageManager storageManager;

    public static final class Companion {
        private Companion() {
        }

        private final KindWithArity parseClassName(String str, FqName fqName) {
            fqName = FunctionClassDescriptor$Kind.Companion.byClassNamePrefix(fqName, str);
            KindWithArity kindWithArity = null;
            if (fqName == null) {
                return null;
            }
            int length = fqName.getClassNamePrefix().length();
            if (str != null) {
                str = str.substring(length);
                Intrinsics.checkNotNullExpressionValue(str, "(this as java.lang.String).substring(startIndex)");
                str = toInt(str);
                if (str != null) {
                    kindWithArity = new KindWithArity(fqName, str.intValue());
                }
                return kindWithArity;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }

        @JvmStatic
        @Nullable
        public final FunctionClassDescriptor$Kind getFunctionalClassKind(@NotNull String str, @NotNull FqName fqName) {
            Intrinsics.checkNotNullParameter(str, "className");
            Intrinsics.checkNotNullParameter(fqName, "packageFqName");
            str = parseClassName(str, fqName);
            return str != null ? str.getKind() : null;
        }

        private final Integer toInt(String str) {
            int i = 0;
            if ((str.length() == 0 ? 1 : null) != null) {
                return null;
            }
            int length = str.length();
            int i2 = 0;
            while (i < length) {
                int charAt = str.charAt(i) - 48;
                if (charAt >= 0) {
                    if (9 >= charAt) {
                        i2 = (i2 * 10) + charAt;
                        i++;
                    }
                }
                return null;
            }
            return Integer.valueOf(i2);
        }
    }

    private static final class KindWithArity {
        private final int arity;
        @NotNull
        private final FunctionClassDescriptor$Kind kind;

        @NotNull
        public final FunctionClassDescriptor$Kind component1() {
            return this.kind;
        }

        public final int component2() {
            return this.arity;
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                if (obj instanceof KindWithArity) {
                    KindWithArity kindWithArity = (KindWithArity) obj;
                    if (Intrinsics.areEqual(this.kind, kindWithArity.kind) && this.arity == kindWithArity.arity) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            FunctionClassDescriptor$Kind functionClassDescriptor$Kind = this.kind;
            return ((functionClassDescriptor$Kind != null ? functionClassDescriptor$Kind.hashCode() : 0) * 31) + this.arity;
        }

        @NotNull
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("KindWithArity(kind=");
            stringBuilder.append(this.kind);
            stringBuilder.append(", arity=");
            stringBuilder.append(this.arity);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }

        public KindWithArity(@NotNull FunctionClassDescriptor$Kind functionClassDescriptor$Kind, int i) {
            Intrinsics.checkNotNullParameter(functionClassDescriptor$Kind, "kind");
            this.kind = functionClassDescriptor$Kind;
            this.arity = i;
        }

        @NotNull
        public final FunctionClassDescriptor$Kind getKind() {
            return this.kind;
        }
    }

    public BuiltInFictitiousFunctionClassFactory(@NotNull StorageManager storageManager, @NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "module");
        this.storageManager = storageManager;
        this.module = moduleDescriptor;
    }

    public boolean shouldCreateClass(@NotNull FqName fqName, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(fqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        String asString = name.asString();
        Intrinsics.checkNotNullExpressionValue(asString, "name.asString()");
        if ((StringsKt__StringsJVMKt.startsWith$default(asString, "Function", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(asString, "KFunction", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(asString, "SuspendFunction", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(asString, "KSuspendFunction", false, 2, null)) && Companion.parseClassName(asString, fqName) != null) {
            return true;
        }
        return false;
    }

    @Nullable
    public ClassDescriptor createClass(@NotNull ClassId classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (!classId.isLocal()) {
            if (!classId.isNestedClass()) {
                CharSequence asString = classId.getRelativeClassName().asString();
                Intrinsics.checkNotNullExpressionValue(asString, "classId.relativeClassName.asString()");
                if (!StringsKt__StringsKt.contains$default(asString, (CharSequence) "Function", false, 2, null)) {
                    return null;
                }
                classId = classId.getPackageFqName();
                Intrinsics.checkNotNullExpressionValue(classId, "classId.packageFqName");
                KindWithArity access$parseClassName = Companion.parseClassName(asString, classId);
                if (access$parseClassName != null) {
                    FunctionClassDescriptor$Kind component1 = access$parseClassName.component1();
                    int component2 = access$parseClassName.component2();
                    classId = this.module.getPackage(classId).getFragments();
                    List arrayList = new ArrayList();
                    for (Object next : classId) {
                        if (next instanceof BuiltInsPackageFragment) {
                            arrayList.add(next);
                        }
                    }
                    List arrayList2 = new ArrayList();
                    for (Object next2 : arrayList) {
                        if (next2 instanceof FunctionInterfacePackageFragment) {
                            arrayList2.add(next2);
                        }
                    }
                    classId = (FunctionInterfacePackageFragment) CollectionsKt___CollectionsKt.firstOrNull(arrayList2);
                    if (classId == null) {
                        classId = (BuiltInsPackageFragment) CollectionsKt___CollectionsKt.first(arrayList);
                    }
                    return new FunctionClassDescriptor(this.storageManager, classId, component1, component2);
                }
            }
        }
        return null;
    }

    @NotNull
    public Collection<ClassDescriptor> getAllContributedClassesIfPossible(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "packageFqName");
        return SetsKt__SetsKt.emptySet();
    }
}

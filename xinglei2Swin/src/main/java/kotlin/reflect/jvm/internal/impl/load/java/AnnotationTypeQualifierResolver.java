package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.NullabilityQualifierWithApplicability;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.utils.Jsr305State;
import kotlin.reflect.jvm.internal.impl.utils.ReportLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AnnotationTypeQualifierResolver {
    private final boolean disabled = this.jsr305State.getDisabled();
    private final Jsr305State jsr305State;
    private final MemoizedFunctionToNullable<ClassDescriptor, AnnotationDescriptor> resolvedNicknames;

    public enum QualifierApplicabilityType {
    }

    public static final class TypeQualifierWithApplicability {
        private final int applicability;
        private final AnnotationDescriptor typeQualifier;

        public TypeQualifierWithApplicability(@NotNull AnnotationDescriptor annotationDescriptor, int i) {
            Intrinsics.checkNotNullParameter(annotationDescriptor, "typeQualifier");
            this.typeQualifier = annotationDescriptor;
            this.applicability = i;
        }

        @NotNull
        public final AnnotationDescriptor component1() {
            return this.typeQualifier;
        }

        @NotNull
        public final List<QualifierApplicabilityType> component2() {
            QualifierApplicabilityType[] values = QualifierApplicabilityType.values();
            Object arrayList = new ArrayList();
            for (QualifierApplicabilityType qualifierApplicabilityType : values) {
                if (isApplicableTo(qualifierApplicabilityType)) {
                    arrayList.add(qualifierApplicabilityType);
                }
            }
            return arrayList;
        }

        private final boolean isApplicableTo(QualifierApplicabilityType qualifierApplicabilityType) {
            if (!isApplicableConsideringMask(QualifierApplicabilityType.TYPE_USE)) {
                if (isApplicableConsideringMask(qualifierApplicabilityType) == null) {
                    return null;
                }
            }
            return true;
        }

        private final boolean isApplicableConsideringMask(QualifierApplicabilityType qualifierApplicabilityType) {
            return ((1 << qualifierApplicabilityType.ordinal()) & this.applicability) != null;
        }
    }

    public AnnotationTypeQualifierResolver(@NotNull StorageManager storageManager, @NotNull Jsr305State jsr305State) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(jsr305State, "jsr305State");
        this.jsr305State = jsr305State;
        this.resolvedNicknames = storageManager.createMemoizedFunctionWithNullableValues(new AnnotationTypeQualifierResolver$resolvedNicknames$1(this));
    }

    private final AnnotationDescriptor computeTypeQualifierNickname(ClassDescriptor classDescriptor) {
        if (!classDescriptor.getAnnotations().hasAnnotation(AnnotationTypeQualifierResolverKt.getTYPE_QUALIFIER_NICKNAME_FQNAME())) {
            return null;
        }
        AnnotationDescriptor resolveTypeQualifierAnnotation;
        for (AnnotationDescriptor resolveTypeQualifierAnnotation2 : classDescriptor.getAnnotations()) {
            resolveTypeQualifierAnnotation2 = resolveTypeQualifierAnnotation(resolveTypeQualifierAnnotation2);
            if (resolveTypeQualifierAnnotation2 != null) {
                break;
            }
        }
        resolveTypeQualifierAnnotation2 = null;
        return resolveTypeQualifierAnnotation2;
    }

    private final AnnotationDescriptor resolveTypeQualifierNickname(ClassDescriptor classDescriptor) {
        if (classDescriptor.getKind() != ClassKind.ANNOTATION_CLASS) {
            return null;
        }
        return (AnnotationDescriptor) this.resolvedNicknames.invoke(classDescriptor);
    }

    @Nullable
    public final AnnotationDescriptor resolveTypeQualifierAnnotation(@NotNull AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        if (this.jsr305State.getDisabled()) {
            return null;
        }
        ClassDescriptor annotationClass = DescriptorUtilsKt.getAnnotationClass(annotationDescriptor);
        if (annotationClass == null) {
            return null;
        }
        if (AnnotationTypeQualifierResolverKt.isAnnotatedWithTypeQualifier(annotationClass)) {
            return annotationDescriptor;
        }
        return resolveTypeQualifierNickname(annotationClass);
    }

    @Nullable
    public final NullabilityQualifierWithApplicability resolveQualifierBuiltInDefaultAnnotation(@NotNull AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        if (this.jsr305State.getDisabled()) {
            return null;
        }
        NullabilityQualifierWithApplicability nullabilityQualifierWithApplicability = (NullabilityQualifierWithApplicability) AnnotationTypeQualifierResolverKt.getBUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS().get(annotationDescriptor.getFqName());
        if (nullabilityQualifierWithApplicability != null) {
            NullabilityQualifierWithMigrationStatus component1 = nullabilityQualifierWithApplicability.component1();
            Collection component2 = nullabilityQualifierWithApplicability.component2();
            annotationDescriptor = resolveJsr305AnnotationState(annotationDescriptor);
            if ((annotationDescriptor != ReportLevel.IGNORE ? 1 : null) == null) {
                annotationDescriptor = null;
            }
            if (annotationDescriptor != null) {
                return new NullabilityQualifierWithApplicability(NullabilityQualifierWithMigrationStatus.copy$default(component1, null, annotationDescriptor.isWarning(), 1, null), component2);
            }
        }
        return null;
    }

    @Nullable
    public final TypeQualifierWithApplicability resolveTypeQualifierDefaultAnnotation(@NotNull AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        if (this.jsr305State.getDisabled()) {
            return null;
        }
        Annotated annotationClass = DescriptorUtilsKt.getAnnotationClass(annotationDescriptor);
        if (annotationClass != null) {
            if (!annotationClass.getAnnotations().hasAnnotation(AnnotationTypeQualifierResolverKt.getTYPE_QUALIFIER_DEFAULT_FQNAME())) {
                annotationClass = null;
            }
            if (annotationClass != null) {
                Object obj;
                annotationDescriptor = DescriptorUtilsKt.getAnnotationClass(annotationDescriptor);
                Intrinsics.checkNotNull(annotationDescriptor);
                annotationDescriptor = annotationDescriptor.getAnnotations().findAnnotation(AnnotationTypeQualifierResolverKt.getTYPE_QUALIFIER_DEFAULT_FQNAME());
                Intrinsics.checkNotNull(annotationDescriptor);
                annotationDescriptor = annotationDescriptor.getAllValueArguments();
                Collection<QualifierApplicabilityType> arrayList = new ArrayList();
                for (Entry entry : annotationDescriptor.entrySet()) {
                    Iterable mapConstantToQualifierApplicabilityTypes;
                    obj = (Name) entry.getKey();
                    ConstantValue constantValue = (ConstantValue) entry.getValue();
                    if (Intrinsics.areEqual(obj, JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME)) {
                        mapConstantToQualifierApplicabilityTypes = mapConstantToQualifierApplicabilityTypes(constantValue);
                    } else {
                        mapConstantToQualifierApplicabilityTypes = CollectionsKt__CollectionsKt.emptyList();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, mapConstantToQualifierApplicabilityTypes);
                }
                int i = 0;
                for (QualifierApplicabilityType ordinal : arrayList) {
                    i |= 1 << ordinal.ordinal();
                }
                for (Object next : annotationClass.getAnnotations()) {
                    if (resolveTypeQualifierAnnotation((AnnotationDescriptor) next) != null) {
                        obj = 1;
                        continue;
                    } else {
                        obj = null;
                        continue;
                    }
                    if (obj != null) {
                        break;
                    }
                }
                Object next2 = null;
                AnnotationDescriptor annotationDescriptor2 = (AnnotationDescriptor) next2;
                if (annotationDescriptor2 != null) {
                    return new TypeQualifierWithApplicability(annotationDescriptor2, i);
                }
            }
        }
        return null;
    }

    @NotNull
    public final ReportLevel resolveJsr305AnnotationState(@NotNull AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        annotationDescriptor = resolveJsr305CustomState(annotationDescriptor);
        if (annotationDescriptor != null) {
            return annotationDescriptor;
        }
        return this.jsr305State.getGlobal();
    }

    @Nullable
    public final ReportLevel resolveJsr305CustomState(@NotNull AnnotationDescriptor annotationDescriptor) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotationDescriptor");
        Map user = this.jsr305State.getUser();
        FqName fqName = annotationDescriptor.getFqName();
        ReportLevel reportLevel = null;
        ReportLevel reportLevel2 = (ReportLevel) user.get(fqName != null ? fqName.asString() : null);
        if (reportLevel2 != null) {
            return reportLevel2;
        }
        annotationDescriptor = DescriptorUtilsKt.getAnnotationClass(annotationDescriptor);
        if (annotationDescriptor != null) {
            reportLevel = migrationAnnotationStatus(annotationDescriptor);
        }
        return reportLevel;
    }

    private final ReportLevel migrationAnnotationStatus(ClassDescriptor classDescriptor) {
        classDescriptor = classDescriptor.getAnnotations().findAnnotation(AnnotationTypeQualifierResolverKt.getMIGRATION_ANNOTATION_FQNAME());
        ReportLevel reportLevel = null;
        classDescriptor = classDescriptor != null ? DescriptorUtilsKt.firstArgument(classDescriptor) : null;
        if (!(classDescriptor instanceof EnumValue)) {
            classDescriptor = null;
        }
        EnumValue enumValue = (EnumValue) classDescriptor;
        if (enumValue != null) {
            ReportLevel migration = this.jsr305State.getMigration();
            if (migration != null) {
                return migration;
            }
            classDescriptor = enumValue.getEnumEntryName().asString();
            int hashCode = classDescriptor.hashCode();
            if (hashCode != -2137067054) {
                if (hashCode != -1838656823) {
                    if (hashCode == 2656902) {
                        if (classDescriptor.equals("WARN") != null) {
                            reportLevel = ReportLevel.WARN;
                        }
                    }
                } else if (classDescriptor.equals("STRICT") != null) {
                    reportLevel = ReportLevel.STRICT;
                }
            } else if (classDescriptor.equals("IGNORE") != null) {
                reportLevel = ReportLevel.IGNORE;
            }
        }
        return reportLevel;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.util.List<kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver.QualifierApplicabilityType> mapConstantToQualifierApplicabilityTypes(kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue<?> r3) {
        /*
        r2 = this;
        r0 = r3 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
        if (r0 == 0) goto L_0x0029;
    L_0x0004:
        r3 = (kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue) r3;
        r3 = r3.getValue();
        r3 = (java.lang.Iterable) r3;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r3 = r3.iterator();
    L_0x0015:
        r1 = r3.hasNext();
        if (r1 == 0) goto L_0x0075;
    L_0x001b:
        r1 = r3.next();
        r1 = (kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue) r1;
        r1 = r2.mapConstantToQualifierApplicabilityTypes(r1);
        kotlin.collections.CollectionsKt__MutableCollectionsKt.addAll(r0, r1);
        goto L_0x0015;
    L_0x0029:
        r0 = r3 instanceof kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
        if (r0 == 0) goto L_0x0071;
    L_0x002d:
        r3 = (kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue) r3;
        r3 = r3.getEnumEntryName();
        r3 = r3.getIdentifier();
        r0 = r3.hashCode();
        switch(r0) {
            case -2024225567: goto L_0x0060;
            case 66889946: goto L_0x0055;
            case 107598562: goto L_0x004a;
            case 446088073: goto L_0x003f;
            default: goto L_0x003e;
        };
    L_0x003e:
        goto L_0x006b;
    L_0x003f:
        r0 = "PARAMETER";
        r3 = r3.equals(r0);
        if (r3 == 0) goto L_0x006b;
    L_0x0047:
        r3 = kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver.QualifierApplicabilityType.VALUE_PARAMETER;
        goto L_0x006c;
    L_0x004a:
        r0 = "TYPE_USE";
        r3 = r3.equals(r0);
        if (r3 == 0) goto L_0x006b;
    L_0x0052:
        r3 = kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver.QualifierApplicabilityType.TYPE_USE;
        goto L_0x006c;
    L_0x0055:
        r0 = "FIELD";
        r3 = r3.equals(r0);
        if (r3 == 0) goto L_0x006b;
    L_0x005d:
        r3 = kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver.QualifierApplicabilityType.FIELD;
        goto L_0x006c;
    L_0x0060:
        r0 = "METHOD";
        r3 = r3.equals(r0);
        if (r3 == 0) goto L_0x006b;
    L_0x0068:
        r3 = kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver.QualifierApplicabilityType.METHOD_RETURN_TYPE;
        goto L_0x006c;
    L_0x006b:
        r3 = 0;
    L_0x006c:
        r0 = kotlin.collections.CollectionsKt__CollectionsKt.listOfNotNull(r3);
        goto L_0x0075;
    L_0x0071:
        r0 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList();
    L_0x0075:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver.mapConstantToQualifierApplicabilityTypes(kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue):java.util.List<kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver$QualifierApplicabilityType>");
    }

    public final boolean getDisabled() {
        return this.disabled;
    }
}

package kotlin.reflect.jvm.internal.impl.renderer;

import com.alipay.sdk.util.i;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Named;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses$MockClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PossiblyInnerType;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.ValueParametersHandler;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue.Value;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue.Value.LocalClass;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue.Value.NormalClass;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbbreviatedType;
import kotlin.reflect.jvm.internal.impl.types.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils.UninferredParameterTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnresolvedType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.WrappedType;
import kotlin.text.StringsKt__StringBuilderJVMKt;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DescriptorRendererImpl extends DescriptorRenderer implements DescriptorRendererOptions {
    private final Lazy functionTypeAnnotationsRenderer$delegate;
    @NotNull
    private final DescriptorRendererOptionsImpl options;

    private final class RenderDeclarationDescriptorVisitor implements DeclarationDescriptorVisitor<Unit, StringBuilder> {

        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[PropertyAccessorRenderingPolicy.values().length];

            static {
                $EnumSwitchMapping$0[PropertyAccessorRenderingPolicy.PRETTY.ordinal()] = 1;
                $EnumSwitchMapping$0[PropertyAccessorRenderingPolicy.DEBUG.ordinal()] = 2;
                $EnumSwitchMapping$0[PropertyAccessorRenderingPolicy.NONE.ordinal()] = 3;
            }
        }

        public void visitValueParameterDescriptor(@NotNull ValueParameterDescriptor valueParameterDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(valueParameterDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            DescriptorRendererImpl.this.renderValueParameter(valueParameterDescriptor, true, stringBuilder, true);
        }

        public void visitPropertyDescriptor(@NotNull PropertyDescriptor propertyDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(propertyDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            DescriptorRendererImpl.this.renderProperty(propertyDescriptor, stringBuilder);
        }

        public void visitPropertyGetterDescriptor(@NotNull PropertyGetterDescriptor propertyGetterDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(propertyGetterDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            visitPropertyAccessorDescriptor(propertyGetterDescriptor, stringBuilder, "getter");
        }

        public void visitPropertySetterDescriptor(@NotNull PropertySetterDescriptor propertySetterDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(propertySetterDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            visitPropertyAccessorDescriptor(propertySetterDescriptor, stringBuilder, "setter");
        }

        private final void visitPropertyAccessorDescriptor(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder stringBuilder, String str) {
            int i = WhenMappings.$EnumSwitchMapping$0[DescriptorRendererImpl.this.getPropertyAccessorRenderingPolicy().ordinal()];
            if (i == 1) {
                DescriptorRendererImpl.this.renderAccessorModifiers(propertyAccessorDescriptor, stringBuilder);
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(" for ");
                stringBuilder.append(stringBuilder2.toString());
                str = DescriptorRendererImpl.this;
                propertyAccessorDescriptor = propertyAccessorDescriptor.getCorrespondingProperty();
                Intrinsics.checkNotNullExpressionValue(propertyAccessorDescriptor, "descriptor.correspondingProperty");
                str.renderProperty(propertyAccessorDescriptor, stringBuilder);
            } else if (i == 2) {
                visitFunctionDescriptor((FunctionDescriptor) propertyAccessorDescriptor, stringBuilder);
            }
        }

        public void visitFunctionDescriptor(@NotNull FunctionDescriptor functionDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            DescriptorRendererImpl.this.renderFunction(functionDescriptor, stringBuilder);
        }

        public void visitReceiverParameterDescriptor(@NotNull ReceiverParameterDescriptor receiverParameterDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(receiverParameterDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            stringBuilder.append(receiverParameterDescriptor.getName());
        }

        public void visitConstructorDescriptor(@NotNull ConstructorDescriptor constructorDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(constructorDescriptor, "constructorDescriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            DescriptorRendererImpl.this.renderConstructor(constructorDescriptor, stringBuilder);
        }

        public void visitTypeParameterDescriptor(@NotNull TypeParameterDescriptor typeParameterDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(typeParameterDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            DescriptorRendererImpl.this.renderTypeParameter(typeParameterDescriptor, stringBuilder, true);
        }

        public void visitPackageFragmentDescriptor(@NotNull PackageFragmentDescriptor packageFragmentDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(packageFragmentDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            DescriptorRendererImpl.this.renderPackageFragment(packageFragmentDescriptor, stringBuilder);
        }

        public void visitPackageViewDescriptor(@NotNull PackageViewDescriptor packageViewDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(packageViewDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            DescriptorRendererImpl.this.renderPackageView(packageViewDescriptor, stringBuilder);
        }

        public void visitModuleDeclaration(@NotNull ModuleDescriptor moduleDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(moduleDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            DescriptorRendererImpl.this.renderName(moduleDescriptor, stringBuilder, true);
        }

        public void visitClassDescriptor(@NotNull ClassDescriptor classDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(classDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            DescriptorRendererImpl.this.renderClass(classDescriptor, stringBuilder);
        }

        public void visitTypeAliasDescriptor(@NotNull TypeAliasDescriptor typeAliasDescriptor, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkNotNullParameter(typeAliasDescriptor, "descriptor");
            Intrinsics.checkNotNullParameter(stringBuilder, "builder");
            DescriptorRendererImpl.this.renderTypeAlias(typeAliasDescriptor, stringBuilder);
        }
    }

    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[RenderingFormat.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = new int[RenderingFormat.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$2 = new int[RenderingFormat.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$3 = new int[RenderingFormat.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$4 = new int[ParameterNameRenderingPolicy.values().length];

        static {
            $EnumSwitchMapping$0[RenderingFormat.PLAIN.ordinal()] = 1;
            $EnumSwitchMapping$0[RenderingFormat.HTML.ordinal()] = 2;
            $EnumSwitchMapping$1[RenderingFormat.PLAIN.ordinal()] = 1;
            $EnumSwitchMapping$1[RenderingFormat.HTML.ordinal()] = 2;
            $EnumSwitchMapping$2[RenderingFormat.PLAIN.ordinal()] = 1;
            $EnumSwitchMapping$2[RenderingFormat.HTML.ordinal()] = 2;
            $EnumSwitchMapping$3[RenderingFormat.PLAIN.ordinal()] = 1;
            $EnumSwitchMapping$3[RenderingFormat.HTML.ordinal()] = 2;
            $EnumSwitchMapping$4[ParameterNameRenderingPolicy.ALL.ordinal()] = 1;
            $EnumSwitchMapping$4[ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            $EnumSwitchMapping$4[ParameterNameRenderingPolicy.NONE.ordinal()] = 3;
        }
    }

    private final DescriptorRendererImpl getFunctionTypeAnnotationsRenderer() {
        return (DescriptorRendererImpl) this.functionTypeAnnotationsRenderer$delegate.getValue();
    }

    public boolean getActualPropertiesInPrimaryConstructor() {
        return this.options.getActualPropertiesInPrimaryConstructor();
    }

    public boolean getAlwaysRenderModifiers() {
        return this.options.getAlwaysRenderModifiers();
    }

    @NotNull
    public AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy() {
        return this.options.getAnnotationArgumentsRenderingPolicy();
    }

    @Nullable
    public Function1<AnnotationDescriptor, Boolean> getAnnotationFilter() {
        return this.options.getAnnotationFilter();
    }

    public boolean getBoldOnlyForNamesInHtml() {
        return this.options.getBoldOnlyForNamesInHtml();
    }

    public boolean getClassWithPrimaryConstructor() {
        return this.options.getClassWithPrimaryConstructor();
    }

    @NotNull
    public ClassifierNamePolicy getClassifierNamePolicy() {
        return this.options.getClassifierNamePolicy();
    }

    public boolean getDebugMode() {
        return this.options.getDebugMode();
    }

    @Nullable
    public Function1<ValueParameterDescriptor, String> getDefaultParameterValueRenderer() {
        return this.options.getDefaultParameterValueRenderer();
    }

    public boolean getEachAnnotationOnNewLine() {
        return this.options.getEachAnnotationOnNewLine();
    }

    public boolean getEnhancedTypes() {
        return this.options.getEnhancedTypes();
    }

    @NotNull
    public Set<FqName> getExcludedAnnotationClasses() {
        return this.options.getExcludedAnnotationClasses();
    }

    @NotNull
    public Set<FqName> getExcludedTypeAnnotationClasses() {
        return this.options.getExcludedTypeAnnotationClasses();
    }

    public boolean getIncludeAdditionalModifiers() {
        return this.options.getIncludeAdditionalModifiers();
    }

    public boolean getIncludeAnnotationArguments() {
        return this.options.getIncludeAnnotationArguments();
    }

    public boolean getIncludeEmptyAnnotationArguments() {
        return this.options.getIncludeEmptyAnnotationArguments();
    }

    public boolean getIncludePropertyConstant() {
        return this.options.getIncludePropertyConstant();
    }

    public boolean getInformativeErrorType() {
        return this.options.getInformativeErrorType();
    }

    @NotNull
    public Set<DescriptorRendererModifier> getModifiers() {
        return this.options.getModifiers();
    }

    public boolean getNormalizedVisibilities() {
        return this.options.getNormalizedVisibilities();
    }

    @NotNull
    public OverrideRenderingPolicy getOverrideRenderingPolicy() {
        return this.options.getOverrideRenderingPolicy();
    }

    @NotNull
    public ParameterNameRenderingPolicy getParameterNameRenderingPolicy() {
        return this.options.getParameterNameRenderingPolicy();
    }

    public boolean getParameterNamesInFunctionalTypes() {
        return this.options.getParameterNamesInFunctionalTypes();
    }

    public boolean getPresentableUnresolvedTypes() {
        return this.options.getPresentableUnresolvedTypes();
    }

    @NotNull
    public PropertyAccessorRenderingPolicy getPropertyAccessorRenderingPolicy() {
        return this.options.getPropertyAccessorRenderingPolicy();
    }

    public boolean getReceiverAfterName() {
        return this.options.getReceiverAfterName();
    }

    public boolean getRenderCompanionObjectName() {
        return this.options.getRenderCompanionObjectName();
    }

    public boolean getRenderConstructorDelegation() {
        return this.options.getRenderConstructorDelegation();
    }

    public boolean getRenderConstructorKeyword() {
        return this.options.getRenderConstructorKeyword();
    }

    public boolean getRenderDefaultAnnotationArguments() {
        return this.options.getRenderDefaultAnnotationArguments();
    }

    public boolean getRenderDefaultModality() {
        return this.options.getRenderDefaultModality();
    }

    public boolean getRenderDefaultVisibility() {
        return this.options.getRenderDefaultVisibility();
    }

    public boolean getRenderPrimaryConstructorParametersAsProperties() {
        return this.options.getRenderPrimaryConstructorParametersAsProperties();
    }

    public boolean getRenderTypeExpansions() {
        return this.options.getRenderTypeExpansions();
    }

    public boolean getRenderUnabbreviatedType() {
        return this.options.getRenderUnabbreviatedType();
    }

    public boolean getSecondaryConstructorsAsPrimary() {
        return this.options.getSecondaryConstructorsAsPrimary();
    }

    public boolean getStartFromDeclarationKeyword() {
        return this.options.getStartFromDeclarationKeyword();
    }

    public boolean getStartFromName() {
        return this.options.getStartFromName();
    }

    @NotNull
    public RenderingFormat getTextFormat() {
        return this.options.getTextFormat();
    }

    @NotNull
    public Function1<KotlinType, KotlinType> getTypeNormalizer() {
        return this.options.getTypeNormalizer();
    }

    public boolean getUninferredTypeParameterAsName() {
        return this.options.getUninferredTypeParameterAsName();
    }

    public boolean getUnitReturnType() {
        return this.options.getUnitReturnType();
    }

    @NotNull
    public ValueParametersHandler getValueParametersHandler() {
        return this.options.getValueParametersHandler();
    }

    public boolean getVerbose() {
        return this.options.getVerbose();
    }

    public boolean getWithDefinedIn() {
        return this.options.getWithDefinedIn();
    }

    public boolean getWithSourceFileForTopLevel() {
        return this.options.getWithSourceFileForTopLevel();
    }

    public boolean getWithoutReturnType() {
        return this.options.getWithoutReturnType();
    }

    public boolean getWithoutSuperTypes() {
        return this.options.getWithoutSuperTypes();
    }

    public boolean getWithoutTypeParameters() {
        return this.options.getWithoutTypeParameters();
    }

    public void setAnnotationArgumentsRenderingPolicy(@NotNull AnnotationArgumentsRenderingPolicy annotationArgumentsRenderingPolicy) {
        Intrinsics.checkNotNullParameter(annotationArgumentsRenderingPolicy, "<set-?>");
        this.options.setAnnotationArgumentsRenderingPolicy(annotationArgumentsRenderingPolicy);
    }

    public void setClassifierNamePolicy(@NotNull ClassifierNamePolicy classifierNamePolicy) {
        Intrinsics.checkNotNullParameter(classifierNamePolicy, "<set-?>");
        this.options.setClassifierNamePolicy(classifierNamePolicy);
    }

    public void setDebugMode(boolean z) {
        this.options.setDebugMode(z);
    }

    public void setExcludedTypeAnnotationClasses(@NotNull Set<FqName> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.options.setExcludedTypeAnnotationClasses(set);
    }

    public void setModifiers(@NotNull Set<? extends DescriptorRendererModifier> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.options.setModifiers(set);
    }

    public void setParameterNameRenderingPolicy(@NotNull ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        Intrinsics.checkNotNullParameter(parameterNameRenderingPolicy, "<set-?>");
        this.options.setParameterNameRenderingPolicy(parameterNameRenderingPolicy);
    }

    public void setReceiverAfterName(boolean z) {
        this.options.setReceiverAfterName(z);
    }

    public void setRenderCompanionObjectName(boolean z) {
        this.options.setRenderCompanionObjectName(z);
    }

    public void setStartFromName(boolean z) {
        this.options.setStartFromName(z);
    }

    public void setTextFormat(@NotNull RenderingFormat renderingFormat) {
        Intrinsics.checkNotNullParameter(renderingFormat, "<set-?>");
        this.options.setTextFormat(renderingFormat);
    }

    public void setVerbose(boolean z) {
        this.options.setVerbose(z);
    }

    public void setWithDefinedIn(boolean z) {
        this.options.setWithDefinedIn(z);
    }

    public void setWithoutSuperTypes(boolean z) {
        this.options.setWithoutSuperTypes(z);
    }

    public void setWithoutTypeParameters(boolean z) {
        this.options.setWithoutTypeParameters(z);
    }

    @NotNull
    public final DescriptorRendererOptionsImpl getOptions() {
        return this.options;
    }

    public DescriptorRendererImpl(@NotNull DescriptorRendererOptionsImpl descriptorRendererOptionsImpl) {
        Intrinsics.checkNotNullParameter(descriptorRendererOptionsImpl, "options");
        this.options = descriptorRendererOptionsImpl;
        descriptorRendererOptionsImpl = this.options.isLocked();
        if (_Assertions.ENABLED) {
            if (descriptorRendererOptionsImpl == null) {
                throw new AssertionError("Assertion failed");
            }
        }
        this.functionTypeAnnotationsRenderer$delegate = LazyKt__LazyJVMKt.lazy(new DescriptorRendererImpl$functionTypeAnnotationsRenderer$2(this));
    }

    private final String renderKeyword(String str) {
        int i = WhenMappings.$EnumSwitchMapping$0[getTextFormat().ordinal()];
        if (i == 1) {
            return str;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        } else if (getBoldOnlyForNamesInHtml()) {
            return str;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("<b>");
            stringBuilder.append(str);
            stringBuilder.append("</b>");
            return stringBuilder.toString();
        }
    }

    private final String renderError(String str) {
        int i = WhenMappings.$EnumSwitchMapping$1[getTextFormat().ordinal()];
        if (i == 1) {
            return str;
        }
        if (i == 2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("<font color=red><b>");
            stringBuilder.append(str);
            stringBuilder.append("</b></font>");
            return stringBuilder.toString();
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String escape(String str) {
        return getTextFormat().escape(str);
    }

    private final String lt() {
        return escape("<");
    }

    private final String gt() {
        return escape(">");
    }

    private final String arrow() {
        int i = WhenMappings.$EnumSwitchMapping$2[getTextFormat().ordinal()];
        if (i == 1) {
            return escape("->");
        }
        if (i == 2) {
            return "&rarr;";
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public String renderMessage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, RED.MESSAGE);
        int i = WhenMappings.$EnumSwitchMapping$3[getTextFormat().ordinal()];
        if (i == 1) {
            return str;
        }
        if (i == 2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("<i>");
            stringBuilder.append(str);
            stringBuilder.append("</i>");
            return stringBuilder.toString();
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public String renderName(@NotNull Name name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        name = escape(RenderingUtilsKt.render(name));
        if (!getBoldOnlyForNamesInHtml() || getTextFormat() != RenderingFormat.HTML || !z) {
            return name;
        }
        z = new StringBuilder();
        z.append("<b>");
        z.append(name);
        z.append("</b>");
        return z.toString();
    }

    private final void renderName(DeclarationDescriptor declarationDescriptor, StringBuilder stringBuilder, boolean z) {
        declarationDescriptor = declarationDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(declarationDescriptor, "descriptor.name");
        stringBuilder.append(renderName(declarationDescriptor, z));
    }

    private final void renderCompanionObjectName(DeclarationDescriptor declarationDescriptor, StringBuilder stringBuilder) {
        if (getRenderCompanionObjectName()) {
            if (getStartFromName()) {
                stringBuilder.append("companion object");
            }
            renderSpaceIfNeeded(stringBuilder);
            Named containingDeclaration = declarationDescriptor.getContainingDeclaration();
            if (containingDeclaration != null) {
                stringBuilder.append("of ");
                Name name = containingDeclaration.getName();
                Intrinsics.checkNotNullExpressionValue(name, "containingDeclaration.name");
                stringBuilder.append(renderName(name, false));
            }
        }
        if (getVerbose() || (Intrinsics.areEqual(declarationDescriptor.getName(), SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT) ^ 1) != 0) {
            if (!getStartFromName()) {
                renderSpaceIfNeeded(stringBuilder);
            }
            declarationDescriptor = declarationDescriptor.getName();
            Intrinsics.checkNotNullExpressionValue(declarationDescriptor, "descriptor.name");
            stringBuilder.append(renderName(declarationDescriptor, true));
        }
    }

    @NotNull
    public String renderFqName(@NotNull FqNameUnsafe fqNameUnsafe) {
        Intrinsics.checkNotNullParameter(fqNameUnsafe, "fqName");
        List pathSegments = fqNameUnsafe.pathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "fqName.pathSegments()");
        return renderFqName(pathSegments);
    }

    private final String renderFqName(List<Name> list) {
        return escape(RenderingUtilsKt.renderFqName(list));
    }

    @NotNull
    public String renderClassifierName(@NotNull ClassifierDescriptor classifierDescriptor) {
        Intrinsics.checkNotNullParameter(classifierDescriptor, "klass");
        if (ErrorUtils.isError(classifierDescriptor)) {
            return classifierDescriptor.getTypeConstructor().toString();
        }
        return getClassifierNamePolicy().renderClassifier(classifierDescriptor, this);
    }

    @NotNull
    public String renderType(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "type");
        StringBuilder stringBuilder = new StringBuilder();
        renderNormalizedType(stringBuilder, (KotlinType) getTypeNormalizer().invoke(kotlinType));
        kotlinType = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(kotlinType, "StringBuilder().apply(builderAction).toString()");
        return kotlinType;
    }

    private final void renderNormalizedType(StringBuilder stringBuilder, KotlinType kotlinType) {
        UnwrappedType unwrap = kotlinType.unwrap();
        if (!(unwrap instanceof AbbreviatedType)) {
            unwrap = null;
        }
        AbbreviatedType abbreviatedType = (AbbreviatedType) unwrap;
        if (abbreviatedType != null) {
            if (getRenderTypeExpansions() != null) {
                renderNormalizedTypeAsIs(stringBuilder, abbreviatedType.getExpandedType());
            } else {
                renderNormalizedTypeAsIs(stringBuilder, abbreviatedType.getAbbreviation());
                if (getRenderUnabbreviatedType() != null) {
                    renderAbbreviatedTypeExpansion(stringBuilder, abbreviatedType);
                }
            }
            return;
        }
        renderNormalizedTypeAsIs(stringBuilder, kotlinType);
    }

    private final void renderAbbreviatedTypeExpansion(StringBuilder stringBuilder, AbbreviatedType abbreviatedType) {
        if (getTextFormat() == RenderingFormat.HTML) {
            stringBuilder.append("<font color=\"808080\"><i>");
        }
        stringBuilder.append(" /* = ");
        renderNormalizedTypeAsIs(stringBuilder, abbreviatedType.getExpandedType());
        stringBuilder.append(" */");
        if (getTextFormat() == RenderingFormat.HTML) {
            stringBuilder.append("</i></font>");
        }
    }

    private final void renderNormalizedTypeAsIs(StringBuilder stringBuilder, KotlinType kotlinType) {
        if ((kotlinType instanceof WrappedType) && getDebugMode() && !((WrappedType) kotlinType).isComputed()) {
            stringBuilder.append("<Not computed yet>");
            return;
        }
        kotlinType = kotlinType.unwrap();
        if (kotlinType instanceof FlexibleType) {
            stringBuilder.append(((FlexibleType) kotlinType).render(this, this));
        } else if (kotlinType instanceof SimpleType) {
            renderSimpleType(stringBuilder, (SimpleType) kotlinType);
        }
    }

    private final void renderSimpleType(StringBuilder stringBuilder, SimpleType simpleType) {
        String str = "???";
        if (!Intrinsics.areEqual((Object) simpleType, TypeUtils.CANT_INFER_FUNCTION_PARAM_TYPE)) {
            if (!TypeUtils.isDontCarePlaceholder(simpleType)) {
                if (ErrorUtils.isUninferredParameter(simpleType)) {
                    if (getUninferredTypeParameterAsName()) {
                        simpleType = simpleType.getConstructor();
                        if (simpleType != null) {
                            simpleType = ((UninferredParameterTypeConstructor) simpleType).getTypeParameterDescriptor();
                            Intrinsics.checkNotNullExpressionValue(simpleType, "(type.constructor as Uni…).typeParameterDescriptor");
                            simpleType = simpleType.getName().toString();
                            Intrinsics.checkNotNullExpressionValue(simpleType, "(type.constructor as Uni…escriptor.name.toString()");
                            stringBuilder.append(renderError(simpleType));
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type org.jetbrains.kotlin.types.ErrorUtils.UninferredParameterTypeConstructor");
                        }
                    }
                    stringBuilder.append(str);
                    return;
                } else if (KotlinTypeKt.isError(simpleType)) {
                    renderDefaultType(stringBuilder, simpleType);
                    return;
                } else {
                    if (shouldRenderAsPrettyFunctionType(simpleType)) {
                        renderFunctionType(stringBuilder, simpleType);
                    } else {
                        renderDefaultType(stringBuilder, simpleType);
                    }
                    return;
                }
            }
        }
        stringBuilder.append(str);
    }

    private final boolean shouldRenderAsPrettyFunctionType(KotlinType kotlinType) {
        if (!FunctionTypesKt.isBuiltinFunctionalType(kotlinType)) {
            return false;
        }
        KotlinType<TypeProjection> arguments = kotlinType.getArguments();
        if (!((arguments instanceof Collection) && arguments.isEmpty())) {
            for (TypeProjection isStarProjection : arguments) {
                if (isStarProjection.isStarProjection()) {
                    kotlinType = null;
                    break;
                }
            }
        }
        kotlinType = true;
        if (kotlinType != null) {
            return true;
        }
        return false;
    }

    @NotNull
    public String renderFlexibleType(@NotNull String str, @NotNull String str2, @NotNull KotlinBuiltIns kotlinBuiltIns) {
        DescriptorRendererImpl descriptorRendererImpl = this;
        String str3 = str;
        String str4 = str2;
        Intrinsics.checkNotNullParameter(str3, "lowerRendered");
        Intrinsics.checkNotNullParameter(str4, "upperRendered");
        Intrinsics.checkNotNullParameter(kotlinBuiltIns, "builtIns");
        StringBuilder stringBuilder;
        if (!differsOnlyInNullability(str, str2)) {
            ClassifierNamePolicy classifierNamePolicy = getClassifierNamePolicy();
            ClassifierDescriptor collection = kotlinBuiltIns.getCollection();
            Intrinsics.checkNotNullExpressionValue(collection, "builtIns.collection");
            String substringBefore$default = StringsKt__StringsKt.substringBefore$default(classifierNamePolicy.renderClassifier(collection, this), "Collection", null, 2, null);
            String str5 = "Mutable";
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(substringBefore$default);
            stringBuilder2.append(str5);
            String stringBuilder3 = stringBuilder2.toString();
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(substringBefore$default);
            stringBuilder2.append('(');
            stringBuilder2.append(str5);
            stringBuilder2.append(')');
            str5 = replacePrefixes(str, stringBuilder3, str2, substringBefore$default, stringBuilder2.toString());
            if (str5 != null) {
                return str5;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(substringBefore$default);
            stringBuilder.append("MutableMap.MutableEntry");
            stringBuilder3 = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(substringBefore$default);
            stringBuilder.append("Map.Entry");
            String stringBuilder4 = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(substringBefore$default);
            stringBuilder.append("(Mutable)Map.(Mutable)Entry");
            str5 = replacePrefixes(str, stringBuilder3, str2, stringBuilder4, stringBuilder.toString());
            if (str5 != null) {
                return str5;
            }
            classifierNamePolicy = getClassifierNamePolicy();
            collection = kotlinBuiltIns.getArray();
            Intrinsics.checkNotNullExpressionValue(collection, "builtIns.array");
            str5 = StringsKt__StringsKt.substringBefore$default(classifierNamePolicy.renderClassifier(collection, this), "Array", null, 2, null);
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str5);
            stringBuilder2.append(escape("Array<"));
            stringBuilder3 = stringBuilder2.toString();
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str5);
            stringBuilder2.append(escape("Array<out "));
            stringBuilder4 = stringBuilder2.toString();
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str5);
            stringBuilder2.append(escape("Array<(out) "));
            str5 = replacePrefixes(str, stringBuilder3, str2, stringBuilder4, stringBuilder2.toString());
            if (str5 != null) {
                return str5;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append('(');
            stringBuilder.append(str3);
            stringBuilder.append("..");
            stringBuilder.append(str4);
            stringBuilder.append(')');
            return stringBuilder.toString();
        } else if (StringsKt__StringsJVMKt.startsWith$default(str4, "(", false, 2, null)) {
            stringBuilder = new StringBuilder();
            stringBuilder.append('(');
            stringBuilder.append(str3);
            stringBuilder.append(")!");
            return stringBuilder.toString();
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str3);
            stringBuilder.append('!');
            return stringBuilder.toString();
        }
    }

    @NotNull
    public String renderTypeArguments(@NotNull List<? extends TypeProjection> list) {
        Intrinsics.checkNotNullParameter(list, "typeArguments");
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(lt());
        appendTypeProjections(stringBuilder, list);
        stringBuilder.append(gt());
        list = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(list, "StringBuilder().apply(builderAction).toString()");
        return list;
    }

    private final void renderDefaultType(StringBuilder stringBuilder, KotlinType kotlinType) {
        renderAnnotations$default(this, stringBuilder, kotlinType, null, 2, null);
        if (KotlinTypeKt.isError(kotlinType)) {
            if ((kotlinType instanceof UnresolvedType) && getPresentableUnresolvedTypes()) {
                stringBuilder.append(((UnresolvedType) kotlinType).getPresentableName());
            } else if (!(kotlinType instanceof ErrorType) || getInformativeErrorType()) {
                stringBuilder.append(kotlinType.getConstructor().toString());
            } else {
                stringBuilder.append(((ErrorType) kotlinType).getPresentableName());
            }
            stringBuilder.append(renderTypeArguments(kotlinType.getArguments()));
        } else {
            renderTypeConstructorAndArguments$default(this, stringBuilder, kotlinType, null, 2, null);
        }
        if (kotlinType.isMarkedNullable()) {
            stringBuilder.append("?");
        }
        if (SpecialTypesKt.isDefinitelyNotNullType(kotlinType) != null) {
            stringBuilder.append("!!");
        }
    }

    static /* synthetic */ void renderTypeConstructorAndArguments$default(DescriptorRendererImpl descriptorRendererImpl, StringBuilder stringBuilder, KotlinType kotlinType, TypeConstructor typeConstructor, int i, Object obj) {
        if ((i & 2) != 0) {
            typeConstructor = kotlinType.getConstructor();
        }
        descriptorRendererImpl.renderTypeConstructorAndArguments(stringBuilder, kotlinType, typeConstructor);
    }

    private final void renderTypeConstructorAndArguments(StringBuilder stringBuilder, KotlinType kotlinType, TypeConstructor typeConstructor) {
        PossiblyInnerType buildPossiblyInnerType = TypeParameterUtilsKt.buildPossiblyInnerType(kotlinType);
        if (buildPossiblyInnerType == null) {
            stringBuilder.append(renderTypeConstructor(typeConstructor));
            stringBuilder.append(renderTypeArguments(kotlinType.getArguments()));
            return;
        }
        renderPossiblyInnerType(stringBuilder, buildPossiblyInnerType);
    }

    private final void renderPossiblyInnerType(StringBuilder stringBuilder, PossiblyInnerType possiblyInnerType) {
        PossiblyInnerType outerType = possiblyInnerType.getOuterType();
        if (outerType != null) {
            renderPossiblyInnerType(stringBuilder, outerType);
            stringBuilder.append('.');
            Name name = possiblyInnerType.getClassifierDescriptor().getName();
            Intrinsics.checkNotNullExpressionValue(name, "possiblyInnerType.classifierDescriptor.name");
            stringBuilder.append(renderName(name, false));
            if (stringBuilder != null) {
                stringBuilder.append(renderTypeArguments(possiblyInnerType.getArguments()));
            }
        }
        TypeConstructor typeConstructor = possiblyInnerType.getClassifierDescriptor().getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(typeConstructor, "possiblyInnerType.classi…escriptor.typeConstructor");
        stringBuilder.append(renderTypeConstructor(typeConstructor));
        stringBuilder.append(renderTypeArguments(possiblyInnerType.getArguments()));
    }

    @NotNull
    public String renderTypeConstructor(@NotNull TypeConstructor typeConstructor) {
        Intrinsics.checkNotNullParameter(typeConstructor, "typeConstructor");
        ClassifierDescriptor declarationDescriptor = typeConstructor.getDeclarationDescriptor();
        if (!(declarationDescriptor instanceof TypeParameterDescriptor)) {
            if (!(declarationDescriptor instanceof ClassDescriptor)) {
                if (!(declarationDescriptor instanceof TypeAliasDescriptor)) {
                    if (declarationDescriptor == null) {
                        return typeConstructor.toString();
                    }
                    typeConstructor = new StringBuilder();
                    typeConstructor.append("Unexpected classifier: ");
                    typeConstructor.append(declarationDescriptor.getClass());
                    throw new IllegalStateException(typeConstructor.toString().toString());
                }
            }
        }
        return renderClassifierName(declarationDescriptor);
    }

    @NotNull
    public String renderTypeProjection(@NotNull TypeProjection typeProjection) {
        Intrinsics.checkNotNullParameter(typeProjection, "typeProjection");
        StringBuilder stringBuilder = new StringBuilder();
        appendTypeProjections(stringBuilder, CollectionsKt__CollectionsJVMKt.listOf(typeProjection));
        typeProjection = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(typeProjection, "StringBuilder().apply(builderAction).toString()");
        return typeProjection;
    }

    private final void appendTypeProjections(StringBuilder stringBuilder, List<? extends TypeProjection> list) {
        List<? extends TypeProjection> list2 = list;
        Appendable appendable = stringBuilder;
        CollectionsKt___CollectionsKt.joinTo$default(list2, appendable, ", ", null, null, 0, null, new DescriptorRendererImpl$appendTypeProjections$1(this), 60, null);
    }

    private final void renderFunctionType(StringBuilder stringBuilder, KotlinType kotlinType) {
        Object obj;
        String str;
        Object obj2;
        String str2;
        Name name;
        int length = stringBuilder.length();
        renderAnnotations$default(getFunctionTypeAnnotationsRenderer(), stringBuilder, kotlinType, null, 2, null);
        int i = 1;
        Object obj3 = stringBuilder.length() != length ? 1 : null;
        boolean isSuspendFunctionType = FunctionTypesKt.isSuspendFunctionType(kotlinType);
        boolean isMarkedNullable = kotlinType.isMarkedNullable();
        KotlinType receiverTypeFromFunctionType = FunctionTypesKt.getReceiverTypeFromFunctionType(kotlinType);
        if (!isMarkedNullable) {
            if (obj3 == null || receiverTypeFromFunctionType == null) {
                obj = null;
                str = "(";
                if (obj != null) {
                    if (isSuspendFunctionType) {
                        if (obj3 != null) {
                            obj2 = StringsKt___StringsKt.last(stringBuilder) != ' ' ? 1 : null;
                            if (_Assertions.ENABLED) {
                                if (obj2 != null) {
                                    throw new AssertionError("Assertion failed");
                                }
                            }
                            if (stringBuilder.charAt(StringsKt__StringsKt.getLastIndex(stringBuilder) - 1) != ')') {
                                stringBuilder.insert(StringsKt__StringsKt.getLastIndex(stringBuilder), "()");
                            }
                        }
                        stringBuilder.append(str);
                    } else {
                        stringBuilder.insert(length, '(');
                    }
                }
                renderModifier(stringBuilder, isSuspendFunctionType, "suspend");
                str2 = ")";
                if (receiverTypeFromFunctionType != null) {
                    if (!shouldRenderAsPrettyFunctionType(receiverTypeFromFunctionType) || receiverTypeFromFunctionType.isMarkedNullable()) {
                        if (hasModifiersOrAnnotations(receiverTypeFromFunctionType)) {
                            i = 0;
                        }
                    }
                    if (i != 0) {
                        stringBuilder.append(str);
                    }
                    renderNormalizedType(stringBuilder, receiverTypeFromFunctionType);
                    if (i != 0) {
                        stringBuilder.append(str2);
                    }
                    stringBuilder.append(".");
                }
                stringBuilder.append(str);
                i = 0;
                for (TypeProjection typeProjection : FunctionTypesKt.getValueParameterTypesFromFunctionType(kotlinType)) {
                    if (i > 0) {
                        stringBuilder.append(", ");
                    }
                    if (getParameterNamesInFunctionalTypes()) {
                        name = null;
                    } else {
                        receiverTypeFromFunctionType = typeProjection.getType();
                        Intrinsics.checkNotNullExpressionValue(receiverTypeFromFunctionType, "typeProjection.type");
                        name = FunctionTypesKt.extractParameterNameFromFunctionTypeArgument(receiverTypeFromFunctionType);
                    }
                    if (name != null) {
                        stringBuilder.append(renderName(name, false));
                        stringBuilder.append(": ");
                    }
                    stringBuilder.append(renderTypeProjection(typeProjection));
                    i++;
                }
                stringBuilder.append(") ");
                stringBuilder.append(arrow());
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                renderNormalizedType(stringBuilder, FunctionTypesKt.getReturnTypeFromFunctionType(kotlinType));
                if (obj != null) {
                    stringBuilder.append(str2);
                }
                if (isMarkedNullable) {
                    stringBuilder.append("?");
                }
            }
        }
        obj = 1;
        str = "(";
        if (obj != null) {
            if (isSuspendFunctionType) {
                if (obj3 != null) {
                    if (StringsKt___StringsKt.last(stringBuilder) != ' ') {
                    }
                    if (_Assertions.ENABLED) {
                        if (obj2 != null) {
                            throw new AssertionError("Assertion failed");
                        }
                    }
                    if (stringBuilder.charAt(StringsKt__StringsKt.getLastIndex(stringBuilder) - 1) != ')') {
                        stringBuilder.insert(StringsKt__StringsKt.getLastIndex(stringBuilder), "()");
                    }
                }
                stringBuilder.append(str);
            } else {
                stringBuilder.insert(length, '(');
            }
        }
        renderModifier(stringBuilder, isSuspendFunctionType, "suspend");
        str2 = ")";
        if (receiverTypeFromFunctionType != null) {
            if (hasModifiersOrAnnotations(receiverTypeFromFunctionType)) {
                i = 0;
            }
            if (i != 0) {
                stringBuilder.append(str);
            }
            renderNormalizedType(stringBuilder, receiverTypeFromFunctionType);
            if (i != 0) {
                stringBuilder.append(str2);
            }
            stringBuilder.append(".");
        }
        stringBuilder.append(str);
        i = 0;
        for (TypeProjection typeProjection2 : FunctionTypesKt.getValueParameterTypesFromFunctionType(kotlinType)) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            if (getParameterNamesInFunctionalTypes()) {
                name = null;
            } else {
                receiverTypeFromFunctionType = typeProjection2.getType();
                Intrinsics.checkNotNullExpressionValue(receiverTypeFromFunctionType, "typeProjection.type");
                name = FunctionTypesKt.extractParameterNameFromFunctionTypeArgument(receiverTypeFromFunctionType);
            }
            if (name != null) {
                stringBuilder.append(renderName(name, false));
                stringBuilder.append(": ");
            }
            stringBuilder.append(renderTypeProjection(typeProjection2));
            i++;
        }
        stringBuilder.append(") ");
        stringBuilder.append(arrow());
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        renderNormalizedType(stringBuilder, FunctionTypesKt.getReturnTypeFromFunctionType(kotlinType));
        if (obj != null) {
            stringBuilder.append(str2);
        }
        if (isMarkedNullable) {
            stringBuilder.append("?");
        }
    }

    private final boolean hasModifiersOrAnnotations(KotlinType kotlinType) {
        if (!FunctionTypesKt.isSuspendFunctionType(kotlinType)) {
            if (kotlinType.getAnnotations().isEmpty() != null) {
                return null;
            }
        }
        return true;
    }

    private final void appendDefinedIn(StringBuilder stringBuilder, DeclarationDescriptor declarationDescriptor) {
        if (!(declarationDescriptor instanceof PackageFragmentDescriptor)) {
            if (!(declarationDescriptor instanceof PackageViewDescriptor)) {
                if (declarationDescriptor instanceof ModuleDescriptor) {
                    stringBuilder.append(" is a module");
                    return;
                }
                DeclarationDescriptor containingDeclaration = declarationDescriptor.getContainingDeclaration();
                if (!(containingDeclaration == null || (containingDeclaration instanceof ModuleDescriptor))) {
                    String str = ConstantUtils.PLACEHOLDER_STR_ONE;
                    stringBuilder.append(str);
                    stringBuilder.append(renderMessage("defined in"));
                    stringBuilder.append(str);
                    FqNameUnsafe fqName = DescriptorUtils.getFqName(containingDeclaration);
                    Intrinsics.checkNotNullExpressionValue(fqName, "DescriptorUtils.getFqName(containingDeclaration)");
                    stringBuilder.append(fqName.isRoot() ? "root package" : renderFqName(fqName));
                    if (getWithSourceFileForTopLevel() && (containingDeclaration instanceof PackageFragmentDescriptor) && (declarationDescriptor instanceof DeclarationDescriptorWithSource)) {
                        declarationDescriptor = ((DeclarationDescriptorWithSource) declarationDescriptor).getSource();
                        Intrinsics.checkNotNullExpressionValue(declarationDescriptor, "descriptor.source");
                        declarationDescriptor = declarationDescriptor.getContainingFile();
                        Intrinsics.checkNotNullExpressionValue(declarationDescriptor, "descriptor.source.containingFile");
                        declarationDescriptor = declarationDescriptor.getName();
                        if (declarationDescriptor != null) {
                            stringBuilder.append(str);
                            stringBuilder.append(renderMessage("in file"));
                            stringBuilder.append(str);
                            stringBuilder.append(declarationDescriptor);
                        }
                    }
                }
            }
        }
    }

    static /* synthetic */ void renderAnnotations$default(DescriptorRendererImpl descriptorRendererImpl, StringBuilder stringBuilder, Annotated annotated, AnnotationUseSiteTarget annotationUseSiteTarget, int i, Object obj) {
        if ((i & 2) != 0) {
            annotationUseSiteTarget = null;
        }
        descriptorRendererImpl.renderAnnotations(stringBuilder, annotated, annotationUseSiteTarget);
    }

    private final void renderAnnotations(StringBuilder stringBuilder, Annotated annotated, AnnotationUseSiteTarget annotationUseSiteTarget) {
        if (getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            Iterable excludedTypeAnnotationClasses = annotated instanceof KotlinType ? getExcludedTypeAnnotationClasses() : getExcludedAnnotationClasses();
            Function1 annotationFilter = getAnnotationFilter();
            for (AnnotationDescriptor annotationDescriptor : annotated.getAnnotations()) {
                if (!(CollectionsKt___CollectionsKt.contains(excludedTypeAnnotationClasses, annotationDescriptor.getFqName()) || isParameterName(annotationDescriptor))) {
                    if (annotationFilter == null || ((Boolean) annotationFilter.invoke(annotationDescriptor)).booleanValue()) {
                        stringBuilder.append(renderAnnotation(annotationDescriptor, annotationUseSiteTarget));
                        if (getEachAnnotationOnNewLine()) {
                            StringsKt__StringBuilderJVMKt.appendln(stringBuilder);
                        } else {
                            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                        }
                    }
                }
            }
        }
    }

    private final boolean isParameterName(AnnotationDescriptor annotationDescriptor) {
        return Intrinsics.areEqual(annotationDescriptor.getFqName(), KotlinBuiltIns.FQ_NAMES.parameterName);
    }

    @NotNull
    public String renderAnnotation(@NotNull AnnotationDescriptor annotationDescriptor, @Nullable AnnotationUseSiteTarget annotationUseSiteTarget) {
        Intrinsics.checkNotNullParameter(annotationDescriptor, "annotation");
        Appendable stringBuilder = new StringBuilder();
        stringBuilder.append('@');
        if (annotationUseSiteTarget != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(annotationUseSiteTarget.getRenderName());
            stringBuilder2.append(":");
            stringBuilder.append(stringBuilder2.toString());
        }
        annotationUseSiteTarget = annotationDescriptor.getType();
        stringBuilder.append(renderType(annotationUseSiteTarget));
        if (getIncludeAnnotationArguments()) {
            Iterable renderAndSortAnnotationArguments = renderAndSortAnnotationArguments(annotationDescriptor);
            if (!(getIncludeEmptyAnnotationArguments() == null && (renderAndSortAnnotationArguments.isEmpty() ^ 1) == null)) {
                CollectionsKt___CollectionsKt.joinTo$default(renderAndSortAnnotationArguments, stringBuilder, ", ", "(", ")", 0, null, null, 112, null);
            }
        }
        if (!(getVerbose() == null || (KotlinTypeKt.isError(annotationUseSiteTarget) == null && (annotationUseSiteTarget.getConstructor().getDeclarationDescriptor() instanceof NotFoundClasses$MockClassDescriptor) == null))) {
            stringBuilder.append(" /* annotation class not found */");
        }
        annotationDescriptor = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(annotationDescriptor, "StringBuilder().apply(builderAction).toString()");
        return annotationDescriptor;
    }

    private final List<String> renderAndSortAnnotationArguments(AnnotationDescriptor annotationDescriptor) {
        Iterable<Name> arrayList;
        Collection arrayList2;
        StringBuilder stringBuilder;
        Name name;
        Iterable<Entry> entrySet;
        Iterable arrayList3;
        Map allValueArguments = annotationDescriptor.getAllValueArguments();
        annotationDescriptor = getRenderDefaultAnnotationArguments() ? DescriptorUtilsKt.getAnnotationClass(annotationDescriptor) : null;
        String str = "it";
        if (annotationDescriptor != null) {
            annotationDescriptor = annotationDescriptor.getUnsubstitutedPrimaryConstructor();
            if (annotationDescriptor != null) {
                annotationDescriptor = annotationDescriptor.getValueParameters();
                if (annotationDescriptor != null) {
                    Iterable<ValueParameterDescriptor> arrayList4 = new ArrayList();
                    for (Object next : annotationDescriptor) {
                        if (((ValueParameterDescriptor) next).declaresDefaultValue()) {
                            arrayList4.add(next);
                        }
                    }
                    annotationDescriptor = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                    for (ValueParameterDescriptor valueParameterDescriptor : arrayList4) {
                        Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, str);
                        annotationDescriptor.add(valueParameterDescriptor.getName());
                    }
                    if (annotationDescriptor != null) {
                        annotationDescriptor = CollectionsKt__CollectionsKt.emptyList();
                    }
                    arrayList = new ArrayList();
                    for (Object next2 : annotationDescriptor) {
                        Name name2;
                        name2 = (Name) next2;
                        Intrinsics.checkNotNullExpressionValue(name2, str);
                        if ((allValueArguments.containsKey(name2) ^ 1) != 0) {
                            arrayList.add(next2);
                        }
                    }
                    arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    for (Name name3 : arrayList) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(name3.asString());
                        stringBuilder.append(" = ...");
                        arrayList2.add(stringBuilder.toString());
                    }
                    entrySet = allValueArguments.entrySet();
                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(entrySet, 10));
                    for (Entry entry : entrySet) {
                        name3 = (Name) entry.getKey();
                        ConstantValue constantValue = (ConstantValue) entry.getValue();
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(name3.asString());
                        stringBuilder.append(" = ");
                        stringBuilder.append(annotationDescriptor.contains(name3) ? renderConstant(constantValue) : "...");
                        arrayList3.add(stringBuilder.toString());
                    }
                    return CollectionsKt___CollectionsKt.sorted(CollectionsKt___CollectionsKt.plus(arrayList2, arrayList3));
                }
            }
        }
        annotationDescriptor = null;
        if (annotationDescriptor != null) {
            annotationDescriptor = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList = new ArrayList();
        for (Object next22 : annotationDescriptor) {
            name2 = (Name) next22;
            Intrinsics.checkNotNullExpressionValue(name2, str);
            if ((allValueArguments.containsKey(name2) ^ 1) != 0) {
                arrayList.add(next22);
            }
        }
        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        for (Name name32 : arrayList) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(name32.asString());
            stringBuilder.append(" = ...");
            arrayList2.add(stringBuilder.toString());
        }
        entrySet = allValueArguments.entrySet();
        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(entrySet, 10));
        for (Entry entry2 : entrySet) {
            name32 = (Name) entry2.getKey();
            ConstantValue constantValue2 = (ConstantValue) entry2.getValue();
            stringBuilder = new StringBuilder();
            stringBuilder.append(name32.asString());
            stringBuilder.append(" = ");
            if (annotationDescriptor.contains(name32)) {
            }
            stringBuilder.append(annotationDescriptor.contains(name32) ? renderConstant(constantValue2) : "...");
            arrayList3.add(stringBuilder.toString());
        }
        return CollectionsKt___CollectionsKt.sorted(CollectionsKt___CollectionsKt.plus(arrayList2, arrayList3));
    }

    private final String renderConstant(ConstantValue<?> constantValue) {
        if (constantValue instanceof ArrayValue) {
            return CollectionsKt___CollectionsKt.joinToString$default((Iterable) ((ArrayValue) constantValue).getValue(), ", ", "{", i.d, 0, null, new DescriptorRendererImpl$renderConstant$1(this), 24, null);
        } else if (constantValue instanceof AnnotationValue) {
            return StringsKt__StringsKt.removePrefix((String) DescriptorRenderer.renderAnnotation$default(this, (AnnotationDescriptor) ((AnnotationValue) constantValue).getValue(), null, 2, null), (CharSequence) "@");
        } else {
            if (!(constantValue instanceof KClassValue)) {
                return constantValue.toString();
            }
            Value value = (Value) ((KClassValue) constantValue).getValue();
            String str = "::class";
            if (value instanceof LocalClass) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(((LocalClass) value).getType());
                stringBuilder.append(str);
                return stringBuilder.toString();
            } else if (value instanceof NormalClass) {
                NormalClass normalClass = (NormalClass) value;
                String asString = normalClass.getClassId().asSingleFqName().asString();
                Intrinsics.checkNotNullExpressionValue(asString, "classValue.classId.asSingleFqName().asString()");
                constantValue = normalClass.getArrayDimensions();
                for (int i = 0; i < constantValue; i++) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("kotlin.Array<");
                    stringBuilder2.append(asString);
                    stringBuilder2.append(Typography.greater);
                    asString = stringBuilder2.toString();
                }
                constantValue = new StringBuilder();
                constantValue.append(asString);
                constantValue.append(str);
                return constantValue.toString();
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final boolean renderVisibility(Visibility visibility, StringBuilder stringBuilder) {
        if (!getModifiers().contains(DescriptorRendererModifier.VISIBILITY)) {
            return false;
        }
        if (getNormalizedVisibilities()) {
            Object normalize = visibility.normalize();
        }
        if (!getRenderDefaultVisibility() && Intrinsics.areEqual(normalize, Visibilities.DEFAULT_VISIBILITY)) {
            return false;
        }
        stringBuilder.append(renderKeyword(normalize.getInternalDisplayName()));
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        return true;
    }

    private final void renderModality(Modality modality, StringBuilder stringBuilder, Modality modality2) {
        if (getRenderDefaultModality() || modality != modality2) {
            modality2 = getModifiers().contains(DescriptorRendererModifier.MODALITY);
            modality = modality.name();
            if (modality != null) {
                modality = modality.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(modality, "(this as java.lang.String).toLowerCase()");
                renderModifier(stringBuilder, modality2, modality);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
    }

    private final Modality implicitModalityWithoutExtensions(MemberDescriptor memberDescriptor) {
        if (memberDescriptor instanceof ClassDescriptor) {
            return ((ClassDescriptor) memberDescriptor).getKind() == ClassKind.INTERFACE ? Modality.ABSTRACT : Modality.FINAL;
        }
        DeclarationDescriptor containingDeclaration = memberDescriptor.getContainingDeclaration();
        if (!(containingDeclaration instanceof ClassDescriptor)) {
            containingDeclaration = null;
        }
        ClassDescriptor classDescriptor = (ClassDescriptor) containingDeclaration;
        if (classDescriptor == null) {
            return Modality.FINAL;
        }
        if (!(memberDescriptor instanceof CallableMemberDescriptor)) {
            return Modality.FINAL;
        }
        CallableMemberDescriptor callableMemberDescriptor = (CallableMemberDescriptor) memberDescriptor;
        Collection overriddenDescriptors = callableMemberDescriptor.getOverriddenDescriptors();
        Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, "this.overriddenDescriptors");
        if ((overriddenDescriptors.isEmpty() ^ 1) != 0 && classDescriptor.getModality() != Modality.FINAL) {
            return Modality.OPEN;
        }
        Modality modality;
        if (classDescriptor.getKind() != ClassKind.INTERFACE || (Intrinsics.areEqual(callableMemberDescriptor.getVisibility(), Visibilities.PRIVATE) ^ 1) == 0) {
            modality = Modality.FINAL;
        } else {
            memberDescriptor = callableMemberDescriptor.getModality();
            modality = Modality.ABSTRACT;
            if (memberDescriptor != modality) {
                modality = Modality.OPEN;
            }
        }
        return modality;
    }

    private final void renderModalityForCallable(CallableMemberDescriptor callableMemberDescriptor, StringBuilder stringBuilder) {
        if ((!DescriptorUtils.isTopLevelDeclaration(callableMemberDescriptor) || callableMemberDescriptor.getModality() != Modality.FINAL) && (getOverrideRenderingPolicy() != OverrideRenderingPolicy.RENDER_OVERRIDE || callableMemberDescriptor.getModality() != Modality.OPEN || !overridesSomething(callableMemberDescriptor))) {
            Modality modality = callableMemberDescriptor.getModality();
            Intrinsics.checkNotNullExpressionValue(modality, "callable.modality");
            renderModality(modality, stringBuilder, implicitModalityWithoutExtensions(callableMemberDescriptor));
        }
    }

    private final void renderOverride(CallableMemberDescriptor callableMemberDescriptor, StringBuilder stringBuilder) {
        if (getModifiers().contains(DescriptorRendererModifier.OVERRIDE) && overridesSomething(callableMemberDescriptor) && getOverrideRenderingPolicy() != OverrideRenderingPolicy.RENDER_OPEN) {
            renderModifier(stringBuilder, true, "override");
            if (getVerbose()) {
                stringBuilder.append("/*");
                stringBuilder.append(callableMemberDescriptor.getOverriddenDescriptors().size());
                stringBuilder.append("*/ ");
            }
        }
    }

    private final void renderMemberKind(CallableMemberDescriptor callableMemberDescriptor, StringBuilder stringBuilder) {
        if (getModifiers().contains(DescriptorRendererModifier.MEMBER_KIND) && getVerbose() && callableMemberDescriptor.getKind() != CallableMemberDescriptor$Kind.DECLARATION) {
            stringBuilder.append("/*");
            callableMemberDescriptor = callableMemberDescriptor.getKind().name();
            if (callableMemberDescriptor != null) {
                callableMemberDescriptor = callableMemberDescriptor.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(callableMemberDescriptor, "(this as java.lang.String).toLowerCase()");
                stringBuilder.append(callableMemberDescriptor);
                stringBuilder.append("*/ ");
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
    }

    private final void renderModifier(StringBuilder stringBuilder, boolean z, String str) {
        if (z) {
            stringBuilder.append(renderKeyword(str));
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
    }

    private final void renderMemberModifiers(MemberDescriptor memberDescriptor, StringBuilder stringBuilder) {
        renderModifier(stringBuilder, memberDescriptor.isExternal(), "external");
        boolean z = true;
        boolean z2 = getModifiers().contains(DescriptorRendererModifier.EXPECT) && memberDescriptor.isExpect();
        renderModifier(stringBuilder, z2, "expect");
        if (!getModifiers().contains(DescriptorRendererModifier.ACTUAL) || memberDescriptor.isActual() == null) {
            z = false;
        }
        renderModifier(stringBuilder, z, "actual");
    }

    private final void renderAdditionalModifiers(FunctionDescriptor functionDescriptor, StringBuilder stringBuilder) {
        boolean z;
        Object obj;
        String str = "it";
        String str2 = "functionDescriptor.overriddenDescriptors";
        boolean z2 = false;
        if (functionDescriptor.isOperator()) {
            Object obj2;
            Iterable<FunctionDescriptor> overriddenDescriptors = functionDescriptor.getOverriddenDescriptors();
            Intrinsics.checkNotNullExpressionValue(overriddenDescriptors, str2);
            if (!((overriddenDescriptors instanceof Collection) && overriddenDescriptors.isEmpty())) {
                for (FunctionDescriptor functionDescriptor2 : overriddenDescriptors) {
                    Intrinsics.checkNotNullExpressionValue(functionDescriptor2, str);
                    if (functionDescriptor2.isOperator()) {
                        obj2 = null;
                        break;
                    }
                }
            }
            obj2 = 1;
            if (obj2 != null || getAlwaysRenderModifiers()) {
                z = true;
                if (functionDescriptor.isInfix()) {
                    Iterable<FunctionDescriptor> overriddenDescriptors2;
                    overriddenDescriptors2 = functionDescriptor.getOverriddenDescriptors();
                    Intrinsics.checkNotNullExpressionValue(overriddenDescriptors2, str2);
                    if (!((overriddenDescriptors2 instanceof Collection) && overriddenDescriptors2.isEmpty())) {
                        for (FunctionDescriptor functionDescriptor22 : overriddenDescriptors2) {
                            Intrinsics.checkNotNullExpressionValue(functionDescriptor22, str);
                            if (functionDescriptor22.isInfix()) {
                                obj = null;
                                break;
                            }
                        }
                    }
                    obj = 1;
                    if (obj != null || getAlwaysRenderModifiers()) {
                        z2 = true;
                    }
                }
                renderModifier(stringBuilder, functionDescriptor.isTailrec(), "tailrec");
                renderSuspendModifier(functionDescriptor, stringBuilder);
                renderModifier(stringBuilder, functionDescriptor.isInline(), "inline");
                renderModifier(stringBuilder, z2, "infix");
                renderModifier(stringBuilder, z, "operator");
            }
        }
        z = false;
        if (functionDescriptor.isInfix()) {
            overriddenDescriptors2 = functionDescriptor.getOverriddenDescriptors();
            Intrinsics.checkNotNullExpressionValue(overriddenDescriptors2, str2);
            for (FunctionDescriptor functionDescriptor222 : overriddenDescriptors2) {
                Intrinsics.checkNotNullExpressionValue(functionDescriptor222, str);
                if (functionDescriptor222.isInfix()) {
                    obj = null;
                    break;
                }
            }
            obj = 1;
            z2 = true;
        }
        renderModifier(stringBuilder, functionDescriptor.isTailrec(), "tailrec");
        renderSuspendModifier(functionDescriptor, stringBuilder);
        renderModifier(stringBuilder, functionDescriptor.isInline(), "inline");
        renderModifier(stringBuilder, z2, "infix");
        renderModifier(stringBuilder, z, "operator");
    }

    private final void renderSuspendModifier(FunctionDescriptor functionDescriptor, StringBuilder stringBuilder) {
        renderModifier(stringBuilder, functionDescriptor.isSuspend(), "suspend");
    }

    @NotNull
    public String render(@NotNull DeclarationDescriptor declarationDescriptor) {
        Intrinsics.checkNotNullParameter(declarationDescriptor, "declarationDescriptor");
        StringBuilder stringBuilder = new StringBuilder();
        declarationDescriptor.accept(new RenderDeclarationDescriptorVisitor(), stringBuilder);
        if (getWithDefinedIn()) {
            appendDefinedIn(stringBuilder, declarationDescriptor);
        }
        declarationDescriptor = stringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(declarationDescriptor, "StringBuilder().apply(builderAction).toString()");
        return declarationDescriptor;
    }

    private final void renderTypeParameter(TypeParameterDescriptor typeParameterDescriptor, StringBuilder stringBuilder, boolean z) {
        if (z) {
            stringBuilder.append(lt());
        }
        if (getVerbose()) {
            stringBuilder.append("/*");
            stringBuilder.append(typeParameterDescriptor.getIndex());
            stringBuilder.append("*/ ");
        }
        renderModifier(stringBuilder, typeParameterDescriptor.isReified(), "reified");
        Object label = typeParameterDescriptor.getVariance().getLabel();
        Object obj = 1;
        renderModifier(stringBuilder, label.length() > 0, label);
        renderAnnotations$default(this, stringBuilder, typeParameterDescriptor, null, 2, null);
        renderName(typeParameterDescriptor, stringBuilder, z);
        int size = typeParameterDescriptor.getUpperBounds().size();
        String str = "upperBound";
        String str2 = " : ";
        if ((size > 1 && !z) || size == 1) {
            KotlinType kotlinType = (KotlinType) typeParameterDescriptor.getUpperBounds().iterator().next();
            if (!KotlinBuiltIns.isDefaultBound(kotlinType)) {
                stringBuilder.append(str2);
                Intrinsics.checkNotNullExpressionValue(kotlinType, str);
                stringBuilder.append(renderType(kotlinType));
            }
        } else if (z) {
            for (KotlinType kotlinType2 : typeParameterDescriptor.getUpperBounds()) {
                if (!KotlinBuiltIns.isDefaultBound(kotlinType2)) {
                    if (obj != null) {
                        stringBuilder.append(str2);
                    } else {
                        stringBuilder.append(" & ");
                    }
                    Intrinsics.checkNotNullExpressionValue(kotlinType2, str);
                    stringBuilder.append(renderType(kotlinType2));
                    obj = null;
                }
            }
        }
        if (z) {
            stringBuilder.append(gt());
        }
    }

    private final void renderTypeParameters(List<? extends TypeParameterDescriptor> list, StringBuilder stringBuilder, boolean z) {
        if (!(getWithoutTypeParameters() || (list.isEmpty() ^ 1) == 0)) {
            stringBuilder.append(lt());
            renderTypeParameterList(stringBuilder, list);
            stringBuilder.append(gt());
            if (z) {
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            }
        }
    }

    private final void renderTypeParameterList(StringBuilder stringBuilder, List<? extends TypeParameterDescriptor> list) {
        list = list.iterator();
        while (list.hasNext()) {
            renderTypeParameter((TypeParameterDescriptor) list.next(), stringBuilder, false);
            if (list.hasNext()) {
                stringBuilder.append(", ");
            }
        }
    }

    private final void renderFunction(FunctionDescriptor functionDescriptor, StringBuilder stringBuilder) {
        String str = "function.typeParameters";
        if (!getStartFromName()) {
            if (!getStartFromDeclarationKeyword()) {
                renderAnnotations$default(this, stringBuilder, functionDescriptor, null, 2, null);
                Visibility visibility = functionDescriptor.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "function.visibility");
                renderVisibility(visibility, stringBuilder);
                renderModalityForCallable(functionDescriptor, stringBuilder);
                if (getIncludeAdditionalModifiers()) {
                    renderMemberModifiers(functionDescriptor, stringBuilder);
                }
                renderOverride(functionDescriptor, stringBuilder);
                if (getIncludeAdditionalModifiers()) {
                    renderAdditionalModifiers(functionDescriptor, stringBuilder);
                } else {
                    renderSuspendModifier(functionDescriptor, stringBuilder);
                }
                renderMemberKind(functionDescriptor, stringBuilder);
                if (getVerbose()) {
                    if (functionDescriptor.isHiddenToOvercomeSignatureClash()) {
                        stringBuilder.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (functionDescriptor.isHiddenForResolutionEverywhereBesideSupercalls()) {
                        stringBuilder.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            stringBuilder.append(renderKeyword("fun"));
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            List typeParameters = functionDescriptor.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, str);
            renderTypeParameters(typeParameters, stringBuilder, true);
            renderReceiver(functionDescriptor, stringBuilder);
        }
        renderName(functionDescriptor, stringBuilder, true);
        Collection valueParameters = functionDescriptor.getValueParameters();
        Intrinsics.checkNotNullExpressionValue(valueParameters, "function.valueParameters");
        renderValueParameters(valueParameters, functionDescriptor.hasSynthesizedParameterNames(), stringBuilder);
        renderReceiverAfterName(functionDescriptor, stringBuilder);
        KotlinType returnType = functionDescriptor.getReturnType();
        if (!getWithoutReturnType() && (getUnitReturnType() || returnType == null || !KotlinBuiltIns.isUnit(returnType))) {
            stringBuilder.append(": ");
            stringBuilder.append(returnType == null ? "[NULL]" : renderType(returnType));
        }
        functionDescriptor = functionDescriptor.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(functionDescriptor, str);
        renderWhereSuffix(functionDescriptor, stringBuilder);
    }

    private final void renderReceiverAfterName(CallableDescriptor callableDescriptor, StringBuilder stringBuilder) {
        if (getReceiverAfterName()) {
            callableDescriptor = callableDescriptor.getExtensionReceiverParameter();
            if (callableDescriptor != null) {
                stringBuilder.append(" on ");
                callableDescriptor = callableDescriptor.getType();
                Intrinsics.checkNotNullExpressionValue(callableDescriptor, "receiver.type");
                stringBuilder.append(renderType(callableDescriptor));
            }
        }
    }

    private final void renderReceiver(CallableDescriptor callableDescriptor, StringBuilder stringBuilder) {
        callableDescriptor = callableDescriptor.getExtensionReceiverParameter();
        if (callableDescriptor != null) {
            renderAnnotations(stringBuilder, callableDescriptor, AnnotationUseSiteTarget.RECEIVER);
            callableDescriptor = callableDescriptor.getType();
            Intrinsics.checkNotNullExpressionValue(callableDescriptor, "receiver.type");
            String renderType = renderType(callableDescriptor);
            if (shouldRenderAsPrettyFunctionType(callableDescriptor) && TypeUtils.isNullableType(callableDescriptor) == null) {
                callableDescriptor = new StringBuilder();
                callableDescriptor.append('(');
                callableDescriptor.append(renderType);
                callableDescriptor.append(')');
                renderType = callableDescriptor.toString();
            }
            stringBuilder.append(renderType);
            stringBuilder.append(".");
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void renderConstructor(kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor r18, java.lang.StringBuilder r19) {
        /*
        r17 = this;
        r6 = r17;
        r7 = r19;
        r3 = 0;
        r4 = 2;
        r5 = 0;
        r0 = r17;
        r1 = r19;
        r2 = r18;
        renderAnnotations$default(r0, r1, r2, r3, r4, r5);
        r0 = r6.options;
        r0 = r0.getRenderDefaultVisibility();
        r1 = 0;
        r2 = 1;
        if (r0 != 0) goto L_0x002b;
    L_0x001a:
        r0 = r18.getConstructedClass();
        r3 = "constructor.constructedClass";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3);
        r0 = r0.getModality();
        r3 = kotlin.reflect.jvm.internal.impl.descriptors.Modality.SEALED;
        if (r0 == r3) goto L_0x003c;
    L_0x002b:
        r0 = r18.getVisibility();
        r3 = "constructor.visibility";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3);
        r0 = r6.renderVisibility(r0, r7);
        if (r0 == 0) goto L_0x003c;
    L_0x003a:
        r0 = 1;
        goto L_0x003d;
    L_0x003c:
        r0 = 0;
    L_0x003d:
        r17.renderMemberKind(r18, r19);
        r3 = r17.getRenderConstructorKeyword();
        if (r3 != 0) goto L_0x0051;
    L_0x0046:
        r3 = r18.isPrimary();
        if (r3 == 0) goto L_0x0051;
    L_0x004c:
        if (r0 == 0) goto L_0x004f;
    L_0x004e:
        goto L_0x0051;
    L_0x004f:
        r0 = 0;
        goto L_0x0052;
    L_0x0051:
        r0 = 1;
    L_0x0052:
        if (r0 == 0) goto L_0x005d;
    L_0x0054:
        r3 = "constructor";
        r3 = r6.renderKeyword(r3);
        r7.append(r3);
    L_0x005d:
        r3 = r18.getContainingDeclaration();
        r4 = "constructor.containingDeclaration";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4);
        r4 = r17.getSecondaryConstructorsAsPrimary();
        r5 = "constructor.typeParameters";
        if (r4 == 0) goto L_0x0082;
    L_0x006e:
        if (r0 == 0) goto L_0x0075;
    L_0x0070:
        r0 = " ";
        r7.append(r0);
    L_0x0075:
        r6.renderName(r3, r7, r2);
        r0 = r18.getTypeParameters();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5);
        r6.renderTypeParameters(r0, r7, r1);
    L_0x0082:
        r0 = r18.getValueParameters();
        r4 = "constructor.valueParameters";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4);
        r4 = r18.hasSynthesizedParameterNames();
        r6.renderValueParameters(r0, r4, r7);
        r0 = r17.getRenderConstructorDelegation();
        if (r0 == 0) goto L_0x0108;
    L_0x0098:
        r0 = r18.isPrimary();
        if (r0 != 0) goto L_0x0108;
    L_0x009e:
        r0 = r3 instanceof kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
        if (r0 == 0) goto L_0x0108;
    L_0x00a2:
        r3 = (kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor) r3;
        r0 = r3.getUnsubstitutedPrimaryConstructor();
        if (r0 == 0) goto L_0x0108;
    L_0x00aa:
        r0 = r0.getValueParameters();
        r3 = "primaryConstructor.valueParameters";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3);
        r8 = new java.util.ArrayList;
        r8.<init>();
        r0 = r0.iterator();
    L_0x00bc:
        r3 = r0.hasNext();
        if (r3 == 0) goto L_0x00de;
    L_0x00c2:
        r3 = r0.next();
        r4 = r3;
        r4 = (kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor) r4;
        r9 = r4.declaresDefaultValue();
        if (r9 != 0) goto L_0x00d7;
    L_0x00cf:
        r4 = r4.getVarargElementType();
        if (r4 != 0) goto L_0x00d7;
    L_0x00d5:
        r4 = 1;
        goto L_0x00d8;
    L_0x00d7:
        r4 = 0;
    L_0x00d8:
        if (r4 == 0) goto L_0x00bc;
    L_0x00da:
        r8.add(r3);
        goto L_0x00bc;
    L_0x00de:
        r0 = r8.isEmpty();
        r0 = r0 ^ r2;
        if (r0 == 0) goto L_0x0108;
    L_0x00e5:
        r0 = " : ";
        r7.append(r0);
        r0 = "this";
        r0 = r6.renderKeyword(r0);
        r7.append(r0);
        r12 = 0;
        r13 = 0;
        r14 = kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl$renderConstructor$1.INSTANCE;
        r15 = 24;
        r16 = 0;
        r10 = "(";
        r11 = ")";
        r9 = ", ";
        r0 = kotlin.collections.CollectionsKt___CollectionsKt.joinToString$default(r8, r9, r10, r11, r12, r13, r14, r15, r16);
        r7.append(r0);
    L_0x0108:
        r0 = r17.getSecondaryConstructorsAsPrimary();
        if (r0 == 0) goto L_0x0118;
    L_0x010e:
        r0 = r18.getTypeParameters();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5);
        r6.renderWhereSuffix(r0, r7);
    L_0x0118:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.renderConstructor(kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor, java.lang.StringBuilder):void");
    }

    private final void renderWhereSuffix(List<? extends TypeParameterDescriptor> list, StringBuilder stringBuilder) {
        if (!getWithoutTypeParameters()) {
            Iterable arrayList = new ArrayList(0);
            for (TypeParameterDescriptor typeParameterDescriptor : list) {
                Iterable upperBounds = typeParameterDescriptor.getUpperBounds();
                Intrinsics.checkNotNullExpressionValue(upperBounds, "typeParameter.upperBounds");
                for (KotlinType kotlinType : CollectionsKt___CollectionsKt.drop(upperBounds, 1)) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    Name name = typeParameterDescriptor.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "typeParameter.name");
                    stringBuilder2.append(renderName(name, false));
                    stringBuilder2.append(" : ");
                    Intrinsics.checkNotNullExpressionValue(kotlinType, "it");
                    stringBuilder2.append(renderType(kotlinType));
                    arrayList.add(stringBuilder2.toString());
                }
            }
            if ((arrayList.isEmpty() ^ 1) != null) {
                list = ConstantUtils.PLACEHOLDER_STR_ONE;
                stringBuilder.append(list);
                stringBuilder.append(renderKeyword("where"));
                stringBuilder.append(list);
                CollectionsKt___CollectionsKt.joinTo$default(arrayList, stringBuilder, ", ", null, null, 0, null, null, 124, null);
            }
        }
    }

    private final void renderValueParameters(Collection<? extends ValueParameterDescriptor> collection, boolean z, StringBuilder stringBuilder) {
        z = shouldRenderParameterNames(z);
        int size = collection.size();
        getValueParametersHandler().appendBeforeValueParameters(size, stringBuilder);
        int i = 0;
        for (ValueParameterDescriptor valueParameterDescriptor : collection) {
            getValueParametersHandler().appendBeforeValueParameter(valueParameterDescriptor, i, size, stringBuilder);
            renderValueParameter(valueParameterDescriptor, z, stringBuilder, false);
            getValueParametersHandler().appendAfterValueParameter(valueParameterDescriptor, i, size, stringBuilder);
            i++;
        }
        getValueParametersHandler().appendAfterValueParameters(size, stringBuilder);
    }

    private final boolean shouldRenderParameterNames(boolean z) {
        boolean z2 = WhenMappings.$EnumSwitchMapping$4[getParameterNameRenderingPolicy().ordinal()];
        if (!z2) {
            if (!z2) {
                if (z2) {
                    return false;
                }
                throw new NoWhenBranchMatchedException();
            } else if (z) {
                return false;
            }
        }
        return true;
    }

    private final void renderValueParameter(ValueParameterDescriptor valueParameterDescriptor, boolean z, StringBuilder stringBuilder, boolean z2) {
        boolean z3;
        if (z2) {
            stringBuilder.append(renderKeyword("value-parameter"));
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        if (getVerbose()) {
            stringBuilder.append("/*");
            stringBuilder.append(valueParameterDescriptor.getIndex());
            stringBuilder.append("*/ ");
        }
        renderAnnotations$default(this, stringBuilder, valueParameterDescriptor, null, 2, null);
        renderModifier(stringBuilder, valueParameterDescriptor.isCrossinline(), "crossinline");
        renderModifier(stringBuilder, valueParameterDescriptor.isNoinline(), "noinline");
        Object obj = null;
        if (getRenderPrimaryConstructorParametersAsProperties()) {
            CallableDescriptor containingDeclaration = valueParameterDescriptor.getContainingDeclaration();
            if (!(containingDeclaration instanceof ClassConstructorDescriptor)) {
                containingDeclaration = null;
            }
            ClassConstructorDescriptor classConstructorDescriptor = (ClassConstructorDescriptor) containingDeclaration;
            if (classConstructorDescriptor != null && classConstructorDescriptor.isPrimary()) {
                z3 = true;
                if (z3) {
                    renderModifier(stringBuilder, getActualPropertiesInPrimaryConstructor(), "actual");
                }
                renderVariable(valueParameterDescriptor, z, stringBuilder, z2, z3);
                if (getDefaultParameterValueRenderer()) {
                    if (getDebugMode() ? valueParameterDescriptor.declaresDefaultValue() : DescriptorUtilsKt.declaresOrInheritsDefaultValue(valueParameterDescriptor)) {
                        obj = 1;
                    }
                }
                if (obj != null) {
                    z = new StringBuilder();
                    z.append(" = ");
                    z2 = getDefaultParameterValueRenderer();
                    Intrinsics.checkNotNull(z2);
                    z.append((String) z2.invoke(valueParameterDescriptor));
                    stringBuilder.append(z.toString());
                }
            }
        }
        z3 = false;
        if (z3) {
            renderModifier(stringBuilder, getActualPropertiesInPrimaryConstructor(), "actual");
        }
        renderVariable(valueParameterDescriptor, z, stringBuilder, z2, z3);
        if (getDefaultParameterValueRenderer()) {
            if (getDebugMode()) {
            }
            if (getDebugMode() ? valueParameterDescriptor.declaresDefaultValue() : DescriptorUtilsKt.declaresOrInheritsDefaultValue(valueParameterDescriptor)) {
                obj = 1;
            }
        }
        if (obj != null) {
            z = new StringBuilder();
            z.append(" = ");
            z2 = getDefaultParameterValueRenderer();
            Intrinsics.checkNotNull(z2);
            z.append((String) z2.invoke(valueParameterDescriptor));
            stringBuilder.append(z.toString());
        }
    }

    static /* synthetic */ void renderValVarPrefix$default(DescriptorRendererImpl descriptorRendererImpl, VariableDescriptor variableDescriptor, StringBuilder stringBuilder, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        descriptorRendererImpl.renderValVarPrefix(variableDescriptor, stringBuilder, z);
    }

    private final void renderValVarPrefix(VariableDescriptor variableDescriptor, StringBuilder stringBuilder, boolean z) {
        if (z || !(variableDescriptor instanceof ValueParameterDescriptor)) {
            stringBuilder.append(renderKeyword(variableDescriptor.isVar() != null ? "var" : "val"));
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        }
    }

    private final void renderVariable(VariableDescriptor variableDescriptor, boolean z, StringBuilder stringBuilder, boolean z2, boolean z3) {
        KotlinType type = variableDescriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "variable.type");
        ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) (!(variableDescriptor instanceof ValueParameterDescriptor) ? null : variableDescriptor);
        KotlinType varargElementType = valueParameterDescriptor != null ? valueParameterDescriptor.getVarargElementType() : null;
        KotlinType kotlinType = varargElementType != null ? varargElementType : type;
        renderModifier(stringBuilder, varargElementType != null, "vararg");
        if (z3 || (z2 && !getStartFromName())) {
            renderValVarPrefix(variableDescriptor, stringBuilder, z3);
        }
        if (z) {
            renderName(variableDescriptor, stringBuilder, z2);
            stringBuilder.append(": ");
        }
        stringBuilder.append(renderType(kotlinType));
        renderInitializer(variableDescriptor, stringBuilder);
        if (getVerbose() != null && varargElementType != null) {
            stringBuilder.append(" /*");
            stringBuilder.append(renderType(type));
            stringBuilder.append("*/");
        }
    }

    private final void renderProperty(PropertyDescriptor propertyDescriptor, StringBuilder stringBuilder) {
        String str = "property.typeParameters";
        if (!getStartFromName()) {
            if (!getStartFromDeclarationKeyword()) {
                renderPropertyAnnotations(propertyDescriptor, stringBuilder);
                Visibility visibility = propertyDescriptor.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "property.visibility");
                renderVisibility(visibility, stringBuilder);
                boolean z = false;
                boolean z2 = getModifiers().contains(DescriptorRendererModifier.CONST) && propertyDescriptor.isConst();
                renderModifier(stringBuilder, z2, "const");
                renderMemberModifiers(propertyDescriptor, stringBuilder);
                renderModalityForCallable(propertyDescriptor, stringBuilder);
                renderOverride(propertyDescriptor, stringBuilder);
                if (getModifiers().contains(DescriptorRendererModifier.LATEINIT) && propertyDescriptor.isLateInit()) {
                    z = true;
                }
                renderModifier(stringBuilder, z, "lateinit");
                renderMemberKind(propertyDescriptor, stringBuilder);
            }
            renderValVarPrefix$default(this, propertyDescriptor, stringBuilder, false, 4, null);
            List typeParameters = propertyDescriptor.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, str);
            renderTypeParameters(typeParameters, stringBuilder, true);
            renderReceiver(propertyDescriptor, stringBuilder);
        }
        renderName(propertyDescriptor, stringBuilder, true);
        stringBuilder.append(": ");
        KotlinType type = propertyDescriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "property.type");
        stringBuilder.append(renderType(type));
        renderReceiverAfterName(propertyDescriptor, stringBuilder);
        renderInitializer(propertyDescriptor, stringBuilder);
        propertyDescriptor = propertyDescriptor.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(propertyDescriptor, str);
        renderWhereSuffix(propertyDescriptor, stringBuilder);
    }

    private final void renderPropertyAnnotations(PropertyDescriptor propertyDescriptor, StringBuilder stringBuilder) {
        if (getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
            renderAnnotations$default(this, stringBuilder, propertyDescriptor, null, 2, null);
            Annotated backingField = propertyDescriptor.getBackingField();
            String str = "it";
            if (backingField != null) {
                Intrinsics.checkNotNullExpressionValue(backingField, str);
                renderAnnotations(stringBuilder, backingField, AnnotationUseSiteTarget.FIELD);
            }
            backingField = propertyDescriptor.getDelegateField();
            if (backingField != null) {
                Intrinsics.checkNotNullExpressionValue(backingField, str);
                renderAnnotations(stringBuilder, backingField, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
            }
            if (getPropertyAccessorRenderingPolicy() == PropertyAccessorRenderingPolicy.NONE) {
                backingField = propertyDescriptor.getGetter();
                if (backingField != null) {
                    Intrinsics.checkNotNullExpressionValue(backingField, str);
                    renderAnnotations(stringBuilder, backingField, AnnotationUseSiteTarget.PROPERTY_GETTER);
                }
                propertyDescriptor = propertyDescriptor.getSetter();
                if (propertyDescriptor != null) {
                    Intrinsics.checkNotNullExpressionValue(propertyDescriptor, str);
                    renderAnnotations(stringBuilder, propertyDescriptor, AnnotationUseSiteTarget.PROPERTY_SETTER);
                    Intrinsics.checkNotNullExpressionValue(propertyDescriptor, "setter");
                    List valueParameters = propertyDescriptor.getValueParameters();
                    Intrinsics.checkNotNullExpressionValue(valueParameters, "setter.valueParameters");
                    ValueParameterDescriptor valueParameterDescriptor = (ValueParameterDescriptor) CollectionsKt___CollectionsKt.single(valueParameters);
                    Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, str);
                    renderAnnotations(stringBuilder, valueParameterDescriptor, AnnotationUseSiteTarget.SETTER_PARAMETER);
                }
            }
        }
    }

    private final void renderInitializer(VariableDescriptor variableDescriptor, StringBuilder stringBuilder) {
        if (getIncludePropertyConstant()) {
            variableDescriptor = variableDescriptor.getCompileTimeInitializer();
            if (variableDescriptor != null) {
                stringBuilder.append(" = ");
                Intrinsics.checkNotNullExpressionValue(variableDescriptor, "constant");
                stringBuilder.append(escape(renderConstant(variableDescriptor)));
            }
        }
    }

    private final void renderTypeAlias(TypeAliasDescriptor typeAliasDescriptor, StringBuilder stringBuilder) {
        renderAnnotations$default(this, stringBuilder, typeAliasDescriptor, null, 2, null);
        Visibility visibility = typeAliasDescriptor.getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "typeAlias.visibility");
        renderVisibility(visibility, stringBuilder);
        renderMemberModifiers(typeAliasDescriptor, stringBuilder);
        stringBuilder.append(renderKeyword("typealias"));
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        renderName(typeAliasDescriptor, stringBuilder, true);
        List declaredTypeParameters = typeAliasDescriptor.getDeclaredTypeParameters();
        Intrinsics.checkNotNullExpressionValue(declaredTypeParameters, "typeAlias.declaredTypeParameters");
        renderTypeParameters(declaredTypeParameters, stringBuilder, false);
        renderCapturedTypeParametersIfRequired(typeAliasDescriptor, stringBuilder);
        stringBuilder.append(" = ");
        stringBuilder.append(renderType(typeAliasDescriptor.getUnderlyingType()));
    }

    private final void renderCapturedTypeParametersIfRequired(ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParameters, StringBuilder stringBuilder) {
        List declaredTypeParameters = classifierDescriptorWithTypeParameters.getDeclaredTypeParameters();
        Intrinsics.checkNotNullExpressionValue(declaredTypeParameters, "classifier.declaredTypeParameters");
        TypeConstructor typeConstructor = classifierDescriptorWithTypeParameters.getTypeConstructor();
        Intrinsics.checkNotNullExpressionValue(typeConstructor, "classifier.typeConstructor");
        List parameters = typeConstructor.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "classifier.typeConstructor.parameters");
        if (getVerbose() && classifierDescriptorWithTypeParameters.isInner() != null && parameters.size() > declaredTypeParameters.size()) {
            stringBuilder.append(" /*captured type parameters: ");
            renderTypeParameterList(stringBuilder, parameters.subList(declaredTypeParameters.size(), parameters.size()));
            stringBuilder.append("*/");
        }
    }

    private final void renderClass(ClassDescriptor classDescriptor, StringBuilder stringBuilder) {
        Object obj = classDescriptor.getKind() == ClassKind.ENUM_ENTRY ? 1 : null;
        String str = "klass.kind";
        if (!getStartFromName()) {
            renderAnnotations$default(this, stringBuilder, classDescriptor, null, 2, null);
            if (obj == null) {
                Visibility visibility = classDescriptor.getVisibility();
                Intrinsics.checkNotNullExpressionValue(visibility, "klass.visibility");
                renderVisibility(visibility, stringBuilder);
            }
            if (!(classDescriptor.getKind() == ClassKind.INTERFACE && classDescriptor.getModality() == Modality.ABSTRACT)) {
                ClassKind kind;
                kind = classDescriptor.getKind();
                Intrinsics.checkNotNullExpressionValue(kind, str);
                if (!(kind.isSingleton() && classDescriptor.getModality() == Modality.FINAL)) {
                    Modality modality = classDescriptor.getModality();
                    Intrinsics.checkNotNullExpressionValue(modality, "klass.modality");
                    renderModality(modality, stringBuilder, implicitModalityWithoutExtensions(classDescriptor));
                }
            }
            renderMemberModifiers(classDescriptor, stringBuilder);
            boolean z = getModifiers().contains(DescriptorRendererModifier.INNER) && classDescriptor.isInner();
            renderModifier(stringBuilder, z, "inner");
            z = getModifiers().contains(DescriptorRendererModifier.DATA) && classDescriptor.isData();
            renderModifier(stringBuilder, z, "data");
            z = getModifiers().contains(DescriptorRendererModifier.INLINE) && classDescriptor.isInline();
            renderModifier(stringBuilder, z, "inline");
            z = getModifiers().contains(DescriptorRendererModifier.FUN) && classDescriptor.isFun();
            renderModifier(stringBuilder, z, "fun");
            renderClassKindPrefix(classDescriptor, stringBuilder);
        }
        if (DescriptorUtils.isCompanionObject(classDescriptor)) {
            renderCompanionObjectName(classDescriptor, stringBuilder);
        } else {
            if (!getStartFromName()) {
                renderSpaceIfNeeded(stringBuilder);
            }
            renderName(classDescriptor, stringBuilder, true);
        }
        if (obj == null) {
            List declaredTypeParameters = classDescriptor.getDeclaredTypeParameters();
            Intrinsics.checkNotNullExpressionValue(declaredTypeParameters, "klass.declaredTypeParameters");
            renderTypeParameters(declaredTypeParameters, stringBuilder, false);
            renderCapturedTypeParametersIfRequired(classDescriptor, stringBuilder);
            kind = classDescriptor.getKind();
            Intrinsics.checkNotNullExpressionValue(kind, str);
            if (!kind.isSingleton() && getClassWithPrimaryConstructor()) {
                CallableDescriptor unsubstitutedPrimaryConstructor = classDescriptor.getUnsubstitutedPrimaryConstructor();
                if (unsubstitutedPrimaryConstructor != null) {
                    stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    renderAnnotations$default(this, stringBuilder, unsubstitutedPrimaryConstructor, null, 2, null);
                    Visibility visibility2 = unsubstitutedPrimaryConstructor.getVisibility();
                    Intrinsics.checkNotNullExpressionValue(visibility2, "primaryConstructor.visibility");
                    renderVisibility(visibility2, stringBuilder);
                    stringBuilder.append(renderKeyword("constructor"));
                    Collection valueParameters = unsubstitutedPrimaryConstructor.getValueParameters();
                    Intrinsics.checkNotNullExpressionValue(valueParameters, "primaryConstructor.valueParameters");
                    renderValueParameters(valueParameters, unsubstitutedPrimaryConstructor.hasSynthesizedParameterNames(), stringBuilder);
                }
            }
            renderSuperTypes(classDescriptor, stringBuilder);
            renderWhereSuffix(declaredTypeParameters, stringBuilder);
        }
    }

    private final void renderSuperTypes(ClassDescriptor classDescriptor, StringBuilder stringBuilder) {
        if (!getWithoutSuperTypes() && !KotlinBuiltIns.isNothing(classDescriptor.getDefaultType())) {
            classDescriptor = classDescriptor.getTypeConstructor();
            Intrinsics.checkNotNullExpressionValue(classDescriptor, "klass.typeConstructor");
            Iterable supertypes = classDescriptor.getSupertypes();
            Intrinsics.checkNotNullExpressionValue(supertypes, "klass.typeConstructor.supertypes");
            if (supertypes.isEmpty() == null) {
                if (supertypes.size() != 1 || KotlinBuiltIns.isAnyOrNullableAny((KotlinType) supertypes.iterator().next()) == null) {
                    renderSpaceIfNeeded(stringBuilder);
                    stringBuilder.append(": ");
                    Appendable appendable = stringBuilder;
                    CollectionsKt___CollectionsKt.joinTo$default(supertypes, appendable, ", ", null, null, 0, null, new DescriptorRendererImpl$renderSuperTypes$1(this), 60, null);
                }
            }
        }
    }

    private final void renderClassKindPrefix(ClassDescriptor classDescriptor, StringBuilder stringBuilder) {
        stringBuilder.append(renderKeyword(DescriptorRenderer.Companion.getClassifierKindPrefix(classDescriptor)));
    }

    private final void renderPackageView(PackageViewDescriptor packageViewDescriptor, StringBuilder stringBuilder) {
        renderPackageHeader(packageViewDescriptor.getFqName(), "package", stringBuilder);
        if (getDebugMode()) {
            stringBuilder.append(" in context of ");
            renderName(packageViewDescriptor.getModule(), stringBuilder, false);
        }
    }

    private final void renderPackageFragment(PackageFragmentDescriptor packageFragmentDescriptor, StringBuilder stringBuilder) {
        renderPackageHeader(packageFragmentDescriptor.getFqName(), "package-fragment", stringBuilder);
        if (getDebugMode()) {
            stringBuilder.append(" in ");
            renderName(packageFragmentDescriptor.getContainingDeclaration(), stringBuilder, false);
        }
    }

    private final void renderPackageHeader(FqName fqName, String str, StringBuilder stringBuilder) {
        stringBuilder.append(renderKeyword(str));
        FqNameUnsafe toUnsafe = fqName.toUnsafe();
        Intrinsics.checkNotNullExpressionValue(toUnsafe, "fqName.toUnsafe()");
        fqName = renderFqName(toUnsafe);
        if ((fqName.length() > null ? true : null) != null) {
            stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            stringBuilder.append(fqName);
        }
    }

    private final void renderAccessorModifiers(PropertyAccessorDescriptor propertyAccessorDescriptor, StringBuilder stringBuilder) {
        renderMemberModifiers(propertyAccessorDescriptor, stringBuilder);
    }

    private final void renderSpaceIfNeeded(StringBuilder stringBuilder) {
        int length = stringBuilder.length();
        if (length == 0 || stringBuilder.charAt(length - 1) != ' ') {
            stringBuilder.append(' ');
        }
    }

    private final String replacePrefixes(String str, String str2, String str3, String str4, String str5) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null) && StringsKt__StringsJVMKt.startsWith$default(str3, str4, false, 2, null)) {
            str2 = str2.length();
            String str6 = "null cannot be cast to non-null type java.lang.String";
            if (str != null) {
                Object substring = str.substring(str2);
                str2 = "(this as java.lang.String).substring(startIndex)";
                Intrinsics.checkNotNullExpressionValue(substring, str2);
                str4 = str4.length();
                if (str3 != null) {
                    Object substring2 = str3.substring(str4);
                    Intrinsics.checkNotNullExpressionValue(substring2, str2);
                    str2 = new StringBuilder();
                    str2.append(str5);
                    str2.append(substring);
                    str2 = str2.toString();
                    if (Intrinsics.areEqual(substring, substring2) != null) {
                        return str2;
                    }
                    if (differsOnlyInNullability(substring, substring2) != null) {
                        str = new StringBuilder();
                        str.append(str2);
                        str.append('!');
                        return str.toString();
                    }
                }
                throw new NullPointerException(str6);
            }
            throw new NullPointerException(str6);
        }
        return null;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean differsOnlyInNullability(java.lang.String r7, java.lang.String r8) {
        /*
        r6 = this;
        r1 = "?";
        r2 = "";
        r3 = 0;
        r4 = 4;
        r5 = 0;
        r0 = r8;
        r0 = kotlin.text.StringsKt__StringsJVMKt.replace$default(r0, r1, r2, r3, r4, r5);
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0);
        r1 = 0;
        if (r0 != 0) goto L_0x0050;
    L_0x0013:
        r0 = 2;
        r2 = 0;
        r3 = "?";
        r0 = kotlin.text.StringsKt__StringsJVMKt.endsWith$default(r8, r3, r1, r0, r2);
        if (r0 == 0) goto L_0x0034;
    L_0x001d:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r0.append(r7);
        r2 = 63;
        r0.append(r2);
        r0 = r0.toString();
        r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8);
        if (r0 != 0) goto L_0x0050;
    L_0x0034:
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r2 = 40;
        r0.append(r2);
        r0.append(r7);
        r7 = ")?";
        r0.append(r7);
        r7 = r0.toString();
        r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8);
        if (r7 == 0) goto L_0x0051;
    L_0x0050:
        r1 = 1;
    L_0x0051:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererImpl.differsOnlyInNullability(java.lang.String, java.lang.String):boolean");
    }

    private final boolean overridesSomething(CallableMemberDescriptor callableMemberDescriptor) {
        return callableMemberDescriptor.getOverriddenDescriptors().isEmpty() ^ 1;
    }
}

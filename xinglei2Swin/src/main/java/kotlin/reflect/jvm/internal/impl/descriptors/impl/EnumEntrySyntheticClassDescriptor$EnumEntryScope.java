package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

class EnumEntrySyntheticClassDescriptor$EnumEntryScope extends MemberScopeImpl {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final NotNullLazyValue<Collection<DeclarationDescriptor>> allDescriptors;
    private final MemoizedFunctionToNotNull<Name, Collection<? extends SimpleFunctionDescriptor>> functions;
    private final MemoizedFunctionToNotNull<Name, Collection<? extends PropertyDescriptor>> properties;
    final /* synthetic */ EnumEntrySyntheticClassDescriptor this$0;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str;
        int i2;
        IllegalArgumentException illegalArgumentException;
        if (!(i == 3 || i == 7 || i == 9 || i == 12)) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        }
        str = "@NotNull method %s.%s must not return null";
        if (!(i == 3 || i == 7 || i == 9 || i == 12)) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    i2 = 3;
                    break;
            }
        }
        i2 = 2;
        Object[] objArr = new Object[i2];
        String str2 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
        switch (i) {
            case 1:
            case 4:
            case 5:
            case 8:
            case 10:
                objArr[0] = "name";
                break;
            case 2:
            case 6:
                objArr[0] = "location";
                break;
            case 3:
            case 7:
            case 9:
            case 12:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[0] = str2;
                break;
            case 11:
                objArr[0] = "fromSupertypes";
                break;
            case 13:
                objArr[0] = "kindFilter";
                break;
            case 14:
                objArr[0] = "nameFilter";
                break;
            case 20:
                objArr[0] = "p";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        String str3 = "getContributedDescriptors";
        String str4 = "resolveFakeOverrides";
        String str5 = "getContributedFunctions";
        String str6 = "getContributedVariables";
        if (i == 3) {
            objArr[1] = str6;
        } else if (i == 7) {
            objArr[1] = str5;
        } else if (i == 9) {
            objArr[1] = "getSupertypeScope";
        } else if (i != 12) {
            switch (i) {
                case 15:
                    objArr[1] = str3;
                    break;
                case 16:
                    objArr[1] = "computeAllDeclarations";
                    break;
                case 17:
                    objArr[1] = "getFunctionNames";
                    break;
                case 18:
                    objArr[1] = "getClassifierNames";
                    break;
                case 19:
                    objArr[1] = "getVariableNames";
                    break;
                default:
                    objArr[1] = str2;
                    break;
            }
        } else {
            objArr[1] = str4;
        }
        switch (i) {
            case 1:
            case 2:
                objArr[2] = str6;
                break;
            case 3:
            case 7:
            case 9:
            case 12:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                break;
            case 4:
                objArr[2] = "computeProperties";
                break;
            case 5:
            case 6:
                objArr[2] = str5;
                break;
            case 8:
                objArr[2] = "computeFunctions";
                break;
            case 10:
            case 11:
                objArr[2] = str4;
                break;
            case 13:
            case 14:
                objArr[2] = str3;
                break;
            case 20:
                objArr[2] = "printScopeStructure";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        str = String.format(str, objArr);
        if (!(i == 3 || i == 7 || i == 9 || i == 12)) {
            switch (i) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    illegalArgumentException = new IllegalArgumentException(str);
                    break;
            }
        }
        illegalArgumentException = new IllegalStateException(str);
        throw illegalArgumentException;
    }

    public EnumEntrySyntheticClassDescriptor$EnumEntryScope(@NotNull final EnumEntrySyntheticClassDescriptor enumEntrySyntheticClassDescriptor, StorageManager storageManager) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        this.this$0 = enumEntrySyntheticClassDescriptor;
        this.functions = storageManager.createMemoizedFunction(new Function1<Name, Collection<? extends SimpleFunctionDescriptor>>() {
            public Collection<? extends SimpleFunctionDescriptor> invoke(Name name) {
                return EnumEntrySyntheticClassDescriptor$EnumEntryScope.this.computeFunctions(name);
            }
        });
        this.properties = storageManager.createMemoizedFunction(new Function1<Name, Collection<? extends PropertyDescriptor>>() {
            public Collection<? extends PropertyDescriptor> invoke(Name name) {
                return EnumEntrySyntheticClassDescriptor$EnumEntryScope.this.computeProperties(name);
            }
        });
        this.allDescriptors = storageManager.createLazyValue(new Function0<Collection<DeclarationDescriptor>>() {
            public Collection<DeclarationDescriptor> invoke() {
                return EnumEntrySyntheticClassDescriptor$EnumEntryScope.this.computeAllDeclarations();
            }
        });
    }

    @NotNull
    public Collection<? extends PropertyDescriptor> getContributedVariables(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        if (lookupLocation == null) {
            $$$reportNull$$$0(2);
        }
        Collection collection = (Collection) this.properties.invoke(name);
        if (collection == null) {
            $$$reportNull$$$0(3);
        }
        return collection;
    }

    @NotNull
    private Collection<? extends PropertyDescriptor> computeProperties(@NotNull Name name) {
        if (name == null) {
            $$$reportNull$$$0(4);
        }
        return resolveFakeOverrides(name, getSupertypeScope().getContributedVariables(name, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
    }

    @NotNull
    public Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(@NotNull Name name, @NotNull LookupLocation lookupLocation) {
        if (name == null) {
            $$$reportNull$$$0(5);
        }
        if (lookupLocation == null) {
            $$$reportNull$$$0(6);
        }
        Collection collection = (Collection) this.functions.invoke(name);
        if (collection == null) {
            $$$reportNull$$$0(7);
        }
        return collection;
    }

    @NotNull
    private Collection<? extends SimpleFunctionDescriptor> computeFunctions(@NotNull Name name) {
        if (name == null) {
            $$$reportNull$$$0(8);
        }
        return resolveFakeOverrides(name, getSupertypeScope().getContributedFunctions(name, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
    }

    @NotNull
    private MemberScope getSupertypeScope() {
        MemberScope memberScope = ((KotlinType) this.this$0.getTypeConstructor().getSupertypes().iterator().next()).getMemberScope();
        if (memberScope == null) {
            $$$reportNull$$$0(9);
        }
        return memberScope;
    }

    @NotNull
    private <D extends CallableMemberDescriptor> Collection<? extends D> resolveFakeOverrides(@NotNull Name name, @NotNull Collection<? extends D> collection) {
        if (name == null) {
            $$$reportNull$$$0(10);
        }
        if (collection == null) {
            $$$reportNull$$$0(11);
        }
        final Collection linkedHashSet = new LinkedHashSet();
        OverridingUtil.DEFAULT.generateOverridesInFunctionGroup(name, collection, Collections.emptySet(), this.this$0, new NonReportingOverrideStrategy() {
            private static /* synthetic */ void $$$reportNull$$$0(int i) {
                Object[] objArr = new Object[3];
                if (i == 1) {
                    objArr[0] = "fromSuper";
                } else if (i != 2) {
                    objArr[0] = "fakeOverride";
                } else {
                    objArr[0] = "fromCurrent";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
                if (i == 1 || i == 2) {
                    objArr[2] = "conflict";
                } else {
                    objArr[2] = "addFakeOverride";
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            protected void conflict(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull CallableMemberDescriptor callableMemberDescriptor2) {
                if (callableMemberDescriptor == null) {
                    AnonymousClass4.$$$reportNull$$$0(1);
                }
                if (callableMemberDescriptor2 == null) {
                    AnonymousClass4.$$$reportNull$$$0(2);
                }
            }

            public void addFakeOverride(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
                if (callableMemberDescriptor == null) {
                    AnonymousClass4.$$$reportNull$$$0(0);
                }
                OverridingUtil.resolveUnknownVisibilityForMember(callableMemberDescriptor, null);
                linkedHashSet.add(callableMemberDescriptor);
            }
        });
        return linkedHashSet;
    }

    @NotNull
    public Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull DescriptorKindFilter descriptorKindFilter, @NotNull Function1<? super Name, Boolean> function1) {
        if (descriptorKindFilter == null) {
            $$$reportNull$$$0(13);
        }
        if (function1 == null) {
            $$$reportNull$$$0(14);
        }
        Collection collection = (Collection) this.allDescriptors.invoke();
        if (collection == null) {
            $$$reportNull$$$0(15);
        }
        return collection;
    }

    @NotNull
    private Collection<DeclarationDescriptor> computeAllDeclarations() {
        Collection<DeclarationDescriptor> hashSet = new HashSet();
        for (Name name : (Set) EnumEntrySyntheticClassDescriptor.access$300(this.this$0).invoke()) {
            hashSet.addAll(getContributedFunctions(name, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
            hashSet.addAll(getContributedVariables(name, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
        }
        return hashSet;
    }

    @NotNull
    public Set<Name> getFunctionNames() {
        Set<Name> set = (Set) EnumEntrySyntheticClassDescriptor.access$300(this.this$0).invoke();
        if (set == null) {
            $$$reportNull$$$0(17);
        }
        return set;
    }

    @NotNull
    public Set<Name> getClassifierNames() {
        Set<Name> emptySet = Collections.emptySet();
        if (emptySet == null) {
            $$$reportNull$$$0(18);
        }
        return emptySet;
    }

    @NotNull
    public Set<Name> getVariableNames() {
        Set<Name> set = (Set) EnumEntrySyntheticClassDescriptor.access$300(this.this$0).invoke();
        if (set == null) {
            $$$reportNull$$$0(19);
        }
        return set;
    }
}

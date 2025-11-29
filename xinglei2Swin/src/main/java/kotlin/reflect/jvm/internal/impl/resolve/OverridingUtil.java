package kotlin.reflect.jvm.internal.impl.resolve;

import com.alipay.sdk.util.l;
import com.alipay.security.mobile.module.http.model.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor$Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyAccessorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker.TypeConstructorEquality;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeCheckerImpl;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner.Default;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class OverridingUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final OverridingUtil DEFAULT = new OverridingUtil(DEFAULT_TYPE_CONSTRUCTOR_EQUALITY, Default.INSTANCE);
    private static final TypeConstructorEquality DEFAULT_TYPE_CONSTRUCTOR_EQUALITY = new TypeConstructorEquality() {
        private static /* synthetic */ void $$$reportNull$$$0(int i) {
            Object[] objArr = new Object[3];
            if (i != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        public boolean equals(@NotNull TypeConstructor typeConstructor, @NotNull TypeConstructor typeConstructor2) {
            if (typeConstructor == null) {
                AnonymousClass1.$$$reportNull$$$0(0);
            }
            if (typeConstructor2 == null) {
                AnonymousClass1.$$$reportNull$$$0(1);
            }
            return typeConstructor.equals(typeConstructor2);
        }
    };
    private static final List<ExternalOverridabilityCondition> EXTERNAL_CONDITIONS;
    private final TypeConstructorEquality equalityAxioms;
    private final KotlinTypeRefiner kotlinTypeRefiner;

    /* renamed from: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$9 */
    static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] $SwitchMap$org$jetbrains$kotlin$descriptors$Modality = new int[Modality.values().length];
        static final /* synthetic */ int[] $SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result = new int[Result.values().length];
        static final /* synthetic */ int[] $SwitchMap$org$jetbrains$kotlin$resolve$OverridingUtil$OverrideCompatibilityInfo$Result = new int[Result.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = kotlin.reflect.jvm.internal.impl.descriptors.Modality.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$jetbrains$kotlin$descriptors$Modality = r0;
            r0 = 1;
            r1 = $SwitchMap$org$jetbrains$kotlin$descriptors$Modality;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = kotlin.reflect.jvm.internal.impl.descriptors.Modality.FINAL;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = r2.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1[r2] = r0;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r1 = 2;
            r2 = $SwitchMap$org$jetbrains$kotlin$descriptors$Modality;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = kotlin.reflect.jvm.internal.impl.descriptors.Modality.SEALED;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = r3.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2[r3] = r1;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r2 = 3;
            r3 = $SwitchMap$org$jetbrains$kotlin$descriptors$Modality;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = kotlin.reflect.jvm.internal.impl.descriptors.Modality.OPEN;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r3[r4] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r3 = 4;
            r4 = $SwitchMap$org$jetbrains$kotlin$descriptors$Modality;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = kotlin.reflect.jvm.internal.impl.descriptors.Modality.ABSTRACT;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r4[r5] = r3;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r4 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.Result.values();
            r4 = r4.length;
            r4 = new int[r4];
            $SwitchMap$org$jetbrains$kotlin$resolve$OverridingUtil$OverrideCompatibilityInfo$Result = r4;
            r4 = $SwitchMap$org$jetbrains$kotlin$resolve$OverridingUtil$OverrideCompatibilityInfo$Result;	 Catch:{ NoSuchFieldError -> 0x0048 }
            r5 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;	 Catch:{ NoSuchFieldError -> 0x0048 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0048 }
            r4[r5] = r0;	 Catch:{ NoSuchFieldError -> 0x0048 }
        L_0x0048:
            r4 = $SwitchMap$org$jetbrains$kotlin$resolve$OverridingUtil$OverrideCompatibilityInfo$Result;	 Catch:{ NoSuchFieldError -> 0x0052 }
            r5 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT;	 Catch:{ NoSuchFieldError -> 0x0052 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0052 }
            r4[r5] = r1;	 Catch:{ NoSuchFieldError -> 0x0052 }
        L_0x0052:
            r4 = $SwitchMap$org$jetbrains$kotlin$resolve$OverridingUtil$OverrideCompatibilityInfo$Result;	 Catch:{ NoSuchFieldError -> 0x005c }
            r5 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.Result.INCOMPATIBLE;	 Catch:{ NoSuchFieldError -> 0x005c }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x005c }
            r4[r5] = r2;	 Catch:{ NoSuchFieldError -> 0x005c }
        L_0x005c:
            r4 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result.values();
            r4 = r4.length;
            r4 = new int[r4];
            $SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result = r4;
            r4 = $SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result;	 Catch:{ NoSuchFieldError -> 0x006f }
            r5 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result.OVERRIDABLE;	 Catch:{ NoSuchFieldError -> 0x006f }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x006f }
            r4[r5] = r0;	 Catch:{ NoSuchFieldError -> 0x006f }
        L_0x006f:
            r0 = $SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result;	 Catch:{ NoSuchFieldError -> 0x0079 }
            r4 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result.CONFLICT;	 Catch:{ NoSuchFieldError -> 0x0079 }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x0079 }
            r0[r4] = r1;	 Catch:{ NoSuchFieldError -> 0x0079 }
        L_0x0079:
            r0 = $SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result;	 Catch:{ NoSuchFieldError -> 0x0083 }
            r1 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result.INCOMPATIBLE;	 Catch:{ NoSuchFieldError -> 0x0083 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0083 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0083 }
        L_0x0083:
            r0 = $SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result;	 Catch:{ NoSuchFieldError -> 0x008d }
            r1 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result.UNKNOWN;	 Catch:{ NoSuchFieldError -> 0x008d }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x008d }
            r0[r1] = r3;	 Catch:{ NoSuchFieldError -> 0x008d }
        L_0x008d:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.9.<clinit>():void");
        }
    }

    public static class OverrideCompatibilityInfo {
        private static final OverrideCompatibilityInfo SUCCESS = new OverrideCompatibilityInfo(Result.OVERRIDABLE, c.g);
        private final String debugMessage;
        private final Result overridable;

        public enum Result {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        private static /* synthetic */ void $$$reportNull$$$0(int i) {
            IllegalStateException illegalArgumentException;
            String str = (i == 1 || i == 2 || i == 3 || i == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            int i2 = (i == 1 || i == 2 || i == 3 || i == 4) ? 3 : 2;
            Object[] objArr = new Object[i2];
            String str2 = "success";
            String str3 = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            if (!(i == 1 || i == 2)) {
                if (i == 3) {
                    objArr[0] = str2;
                } else if (i != 4) {
                    objArr[0] = str3;
                }
                switch (i) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        objArr[1] = str3;
                        break;
                    case 5:
                        objArr[1] = "getResult";
                        break;
                    case 6:
                        objArr[1] = "getDebugMessage";
                        break;
                    default:
                        objArr[1] = str2;
                        break;
                }
                if (i != 1) {
                    objArr[2] = "incompatible";
                } else if (i != 2) {
                    objArr[2] = "conflict";
                } else if (i != 3 || i == 4) {
                    objArr[2] = "<init>";
                }
                str = String.format(str, objArr);
                illegalArgumentException = (i != 1 || i == 2 || i == 3 || i == 4) ? new IllegalArgumentException(str) : new IllegalStateException(str);
                throw illegalArgumentException;
            }
            objArr[0] = "debugMessage";
            switch (i) {
                case 1:
                case 2:
                case 3:
                case 4:
                    objArr[1] = str3;
                    break;
                case 5:
                    objArr[1] = "getResult";
                    break;
                case 6:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = str2;
                    break;
            }
            if (i != 1) {
                objArr[2] = "incompatible";
            } else if (i != 2) {
                objArr[2] = "conflict";
            } else {
                if (i != 3) {
                }
                objArr[2] = "<init>";
            }
            str = String.format(str, objArr);
            if (i != 1) {
            }
            throw illegalArgumentException;
        }

        @NotNull
        public static OverrideCompatibilityInfo success() {
            OverrideCompatibilityInfo overrideCompatibilityInfo = SUCCESS;
            if (overrideCompatibilityInfo == null) {
                $$$reportNull$$$0(0);
            }
            return overrideCompatibilityInfo;
        }

        @NotNull
        public static OverrideCompatibilityInfo incompatible(@NotNull String str) {
            if (str == null) {
                $$$reportNull$$$0(1);
            }
            return new OverrideCompatibilityInfo(Result.INCOMPATIBLE, str);
        }

        @NotNull
        public static OverrideCompatibilityInfo conflict(@NotNull String str) {
            if (str == null) {
                $$$reportNull$$$0(2);
            }
            return new OverrideCompatibilityInfo(Result.CONFLICT, str);
        }

        public OverrideCompatibilityInfo(@NotNull Result result, @NotNull String str) {
            if (result == null) {
                $$$reportNull$$$0(3);
            }
            if (str == null) {
                $$$reportNull$$$0(4);
            }
            this.overridable = result;
            this.debugMessage = str;
        }

        @NotNull
        public Result getResult() {
            Result result = this.overridable;
            if (result == null) {
                $$$reportNull$$$0(5);
            }
            return result;
        }
    }

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str;
        int i2;
        IllegalArgumentException illegalArgumentException;
        int i3 = i;
        if (!(i3 == 9 || i3 == 10 || i3 == 14 || i3 == 19 || i3 == 92 || i3 == 95 || i3 == 100 || i3 == 42 || i3 == 43)) {
            switch (i3) {
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i3) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            break;
                        default:
                            switch (i3) {
                                case 77:
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                    break;
                                default:
                                    switch (i3) {
                                        case 87:
                                        case 88:
                                        case 89:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                            }
                    }
            }
        }
        str = "@NotNull method %s.%s must not return null";
        if (!(i3 == 9 || i3 == 10 || i3 == 14 || i3 == 19 || i3 == 92 || i3 == 95 || i3 == 100 || i3 == 42 || i3 == 43)) {
            switch (i3) {
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i3) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            break;
                        default:
                            switch (i3) {
                                case 77:
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                    break;
                                default:
                                    switch (i3) {
                                        case 87:
                                        case 88:
                                        case 89:
                                            break;
                                        default:
                                            i2 = 3;
                                            break;
                                    }
                            }
                    }
            }
        }
        i2 = 2;
        Object[] objArr = new Object[i2];
        String str2 = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
        switch (i3) {
            case 1:
            case 2:
            case 5:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "axioms";
                break;
            case 6:
            case 7:
                objArr[0] = "candidateSet";
                break;
            case 8:
                objArr[0] = "transformFirst";
                break;
            case 9:
            case 10:
            case 14:
            case 19:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 87:
            case 88:
            case 89:
            case 92:
            case 95:
            case 100:
                objArr[0] = str2;
                break;
            case 11:
                objArr[0] = "f";
                break;
            case 12:
                objArr[0] = "g";
                break;
            case 13:
            case 15:
                objArr[0] = "descriptor";
                break;
            case 16:
                objArr[0] = l.c;
                break;
            case 17:
            case 20:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 18:
            case 21:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case 40:
                objArr[0] = "firstParameters";
                break;
            case 41:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
                objArr[0] = "typeChecker";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case 50:
                objArr[0] = "name";
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case 59:
            case 62:
            case 83:
            case 86:
            case 93:
                objArr[0] = "current";
                break;
            case 54:
            case 60:
            case 64:
            case 84:
            case 103:
                objArr[0] = "strategy";
                break;
            case 55:
                objArr[0] = "overriding";
                break;
            case 56:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 61:
            case 63:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case 67:
            case 71:
                objArr[0] = "a";
                break;
            case 66:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case 70:
            case 85:
            case 90:
            case 106:
                objArr[0] = "descriptors";
                break;
            case 72:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 75:
            case 82:
                objArr[0] = "overridables";
                break;
            case 76:
            case 98:
                objArr[0] = "descriptorByHandle";
                break;
            case 91:
                objArr[0] = "classModality";
                break;
            case 94:
                objArr[0] = "toFilter";
                break;
            case 96:
            case 101:
                objArr[0] = "overrider";
                break;
            case 97:
            case 102:
                objArr[0] = "extractFrom";
                break;
            case 99:
                objArr[0] = "onConflict";
                break;
            case 104:
            case 105:
                objArr[0] = "memberDescriptor";
                break;
            default:
                objArr[0] = "equalityAxioms";
                break;
        }
        String str3 = "getOverriddenDeclarations";
        String str4 = "filterOverrides";
        if (i3 == 9 || i3 == 10) {
            objArr[1] = str4;
        } else if (i3 != 14) {
            if (i3 != 19) {
                if (i3 == 92) {
                    objArr[1] = "getMinimalModality";
                } else if (i3 == 95) {
                    objArr[1] = "filterVisibleFakeOverrides";
                } else if (i3 != 100) {
                    if (i3 != 42 && i3 != 43) {
                        switch (i3) {
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                                break;
                            default:
                                switch (i3) {
                                    case 30:
                                    case 31:
                                    case 32:
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                        objArr[1] = "isOverridableByWithoutExternalConditions";
                                        break;
                                    default:
                                        switch (i3) {
                                            case 77:
                                            case 78:
                                            case 79:
                                            case 80:
                                            case 81:
                                                objArr[1] = "selectMostSpecificMember";
                                                break;
                                            default:
                                                switch (i3) {
                                                    case 87:
                                                    case 88:
                                                    case 89:
                                                        objArr[1] = "determineModalityForFakeOverride";
                                                        break;
                                                    default:
                                                        objArr[1] = str2;
                                                        break;
                                                }
                                        }
                                }
                        }
                    }
                    objArr[1] = "createTypeChecker";
                } else {
                    objArr[1] = "extractMembersOverridableInBothWays";
                }
            }
            objArr[1] = "isOverridableBy";
        } else {
            objArr[1] = str3;
        }
        switch (i3) {
            case 1:
                objArr[2] = "createWithTypeRefiner";
                break;
            case 2:
            case 3:
                objArr[2] = "create";
                break;
            case 4:
            case 5:
                objArr[2] = "<init>";
                break;
            case 6:
                objArr[2] = "filterOutOverridden";
                break;
            case 7:
            case 8:
                objArr[2] = str4;
                break;
            case 9:
            case 10:
            case 14:
            case 19:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 87:
            case 88:
            case 89:
            case 92:
            case 95:
            case 100:
                break;
            case 11:
            case 12:
                objArr[2] = "overrides";
                break;
            case 13:
                objArr[2] = str3;
                break;
            case 15:
            case 16:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 17:
            case 18:
            case 20:
            case 21:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 40:
            case 41:
                objArr[2] = "createTypeChecker";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 55:
            case 56:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case 60:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 61:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case 63:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case 72:
            case 73:
            case 74:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 75:
            case 76:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 82:
            case 83:
            case 84:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 85:
            case 86:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 90:
            case 91:
                objArr[2] = "getMinimalModality";
                break;
            case 93:
            case 94:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 96:
            case 97:
            case 98:
            case 99:
            case 101:
            case 102:
            case 103:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 104:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 105:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 106:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithEqualityAxioms";
                break;
        }
        str = String.format(str, objArr);
        if (!(i3 == 9 || i3 == 10 || i3 == 14 || i3 == 19 || i3 == 92 || i3 == 95 || i3 == 100 || i3 == 42 || i3 == 43)) {
            switch (i3) {
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i3) {
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            break;
                        default:
                            switch (i3) {
                                case 77:
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                    break;
                                default:
                                    switch (i3) {
                                        case 87:
                                        case 88:
                                        case 89:
                                            break;
                                        default:
                                            illegalArgumentException = new IllegalArgumentException(str);
                                            break;
                                    }
                            }
                    }
            }
        }
        illegalArgumentException = new IllegalStateException(str);
        throw illegalArgumentException;
    }

    static {
        Class cls = ExternalOverridabilityCondition.class;
        EXTERNAL_CONDITIONS = CollectionsKt___CollectionsKt.toList(ServiceLoader.load(cls, cls.getClassLoader()));
    }

    @NotNull
    public static OverridingUtil createWithTypeRefiner(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(1);
        }
        return new OverridingUtil(DEFAULT_TYPE_CONSTRUCTOR_EQUALITY, kotlinTypeRefiner);
    }

    @NotNull
    public static OverridingUtil create(@NotNull KotlinTypeRefiner kotlinTypeRefiner, @NotNull TypeConstructorEquality typeConstructorEquality) {
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(2);
        }
        if (typeConstructorEquality == null) {
            $$$reportNull$$$0(3);
        }
        return new OverridingUtil(typeConstructorEquality, kotlinTypeRefiner);
    }

    private OverridingUtil(@NotNull TypeConstructorEquality typeConstructorEquality, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeConstructorEquality == null) {
            $$$reportNull$$$0(4);
        }
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(5);
        }
        this.equalityAxioms = typeConstructorEquality;
        this.kotlinTypeRefiner = kotlinTypeRefiner;
    }

    @NotNull
    public static <D extends CallableDescriptor> Set<D> filterOutOverridden(@NotNull Set<D> set) {
        if (set == null) {
            $$$reportNull$$$0(6);
        }
        boolean z = !set.isEmpty() && DescriptorUtilsKt.isTypeRefinementEnabled(DescriptorUtilsKt.getModule((DeclarationDescriptor) set.iterator().next()));
        return filterOverrides(set, z, null, new Function2<D, D, Pair<CallableDescriptor, CallableDescriptor>>() {
            public Pair<CallableDescriptor, CallableDescriptor> invoke(D d, D d2) {
                return new Pair(d, d2);
            }
        });
    }

    @NotNull
    public static <D> Set<D> filterOverrides(@NotNull Set<D> set, boolean z, @Nullable Function0<?> function0, @NotNull Function2<? super D, ? super D, Pair<CallableDescriptor, CallableDescriptor>> function2) {
        if (set == null) {
            $$$reportNull$$$0(7);
        }
        if (function2 == null) {
            $$$reportNull$$$0(8);
        }
        if (set.size() <= 1) {
            if (set == null) {
                $$$reportNull$$$0(true);
            }
            return set;
        }
        Set<D> linkedHashSet = new LinkedHashSet();
        for (Object next : set) {
            if (function0 != null) {
                function0.invoke();
            }
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) function2.invoke(next, it.next());
                CallableDescriptor callableDescriptor = (CallableDescriptor) pair.component1();
                CallableDescriptor callableDescriptor2 = (CallableDescriptor) pair.component2();
                if (overrides(callableDescriptor, callableDescriptor2, z, true)) {
                    it.remove();
                } else if (overrides(callableDescriptor2, callableDescriptor, z, true)) {
                    break;
                }
            }
            linkedHashSet.add(next);
        }
        return linkedHashSet;
    }

    public static <D extends CallableDescriptor> boolean overrides(@NotNull D d, @NotNull D d2, boolean z, boolean z2) {
        if (d == null) {
            $$$reportNull$$$0(11);
        }
        if (d2 == null) {
            $$$reportNull$$$0(12);
        }
        if (!d.equals(d2) && DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(d.getOriginal(), d2.getOriginal(), z, z2)) {
            return true;
        }
        d2 = d2.getOriginal();
        for (CallableDescriptor areEquivalent : DescriptorUtils.getAllOverriddenDescriptors(d)) {
            if (DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(d2, areEquivalent, z, z2)) {
                return true;
            }
        }
        return null;
    }

    @NotNull
    public static Set<CallableMemberDescriptor> getOverriddenDeclarations(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            $$$reportNull$$$0(13);
        }
        Set<CallableMemberDescriptor> linkedHashSet = new LinkedHashSet();
        collectOverriddenDeclarations(callableMemberDescriptor, linkedHashSet);
        return linkedHashSet;
    }

    private static void collectOverriddenDeclarations(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Set<CallableMemberDescriptor> set) {
        if (callableMemberDescriptor == null) {
            $$$reportNull$$$0(15);
        }
        if (set == null) {
            $$$reportNull$$$0(16);
        }
        if (callableMemberDescriptor.getKind().isReal()) {
            set.add(callableMemberDescriptor);
        } else if (callableMemberDescriptor.getOverriddenDescriptors().isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("No overridden descriptors found for (fake override) ");
            stringBuilder.append(callableMemberDescriptor);
            throw new IllegalStateException(stringBuilder.toString());
        } else {
            for (CallableMemberDescriptor collectOverriddenDeclarations : callableMemberDescriptor.getOverriddenDescriptors()) {
                collectOverriddenDeclarations(collectOverriddenDeclarations, set);
            }
        }
    }

    @NotNull
    public OverrideCompatibilityInfo isOverridableBy(@NotNull CallableDescriptor callableDescriptor, @NotNull CallableDescriptor callableDescriptor2, @Nullable ClassDescriptor classDescriptor) {
        if (callableDescriptor == null) {
            $$$reportNull$$$0(17);
        }
        if (callableDescriptor2 == null) {
            $$$reportNull$$$0(18);
        }
        callableDescriptor = isOverridableBy(callableDescriptor, callableDescriptor2, classDescriptor, false);
        if (callableDescriptor == null) {
            $$$reportNull$$$0(19);
        }
        return callableDescriptor;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo isOverridableBy(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor r11, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor r12, @org.jetbrains.annotations.Nullable kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor r13, boolean r14) {
        /*
        r10 = this;
        if (r11 != 0) goto L_0x0007;
    L_0x0002:
        r0 = 20;
        $$$reportNull$$$0(r0);
    L_0x0007:
        if (r12 != 0) goto L_0x000e;
    L_0x0009:
        r0 = 21;
        $$$reportNull$$$0(r0);
    L_0x000e:
        r14 = r10.isOverridableByWithoutExternalConditions(r11, r12, r14);
        r0 = r14.getResult();
        r1 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
        r2 = 1;
        if (r0 != r1) goto L_0x001d;
    L_0x001b:
        r0 = 1;
        goto L_0x001e;
    L_0x001d:
        r0 = 0;
    L_0x001e:
        r1 = EXTERNAL_CONDITIONS;
        r1 = r1.iterator();
    L_0x0024:
        r3 = r1.hasNext();
        r4 = "External condition";
        r5 = "External condition failed";
        r6 = 3;
        r7 = 2;
        if (r3 == 0) goto L_0x0077;
    L_0x0030:
        r3 = r1.next();
        r3 = (kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition) r3;
        r8 = r3.getContract();
        r9 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY;
        if (r8 != r9) goto L_0x003f;
    L_0x003e:
        goto L_0x0024;
    L_0x003f:
        if (r0 == 0) goto L_0x004a;
    L_0x0041:
        r8 = r3.getContract();
        r9 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Contract.SUCCESS_ONLY;
        if (r8 != r9) goto L_0x004a;
    L_0x0049:
        goto L_0x0024;
    L_0x004a:
        r3 = r3.isOverridable(r11, r12, r13);
        r8 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.AnonymousClass9.$SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result;
        r3 = r3.ordinal();
        r3 = r8[r3];
        if (r3 == r2) goto L_0x0075;
    L_0x0058:
        if (r3 == r7) goto L_0x0069;
    L_0x005a:
        if (r3 == r6) goto L_0x005d;
    L_0x005c:
        goto L_0x0024;
    L_0x005d:
        r11 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.incompatible(r4);
        if (r11 != 0) goto L_0x0068;
    L_0x0063:
        r12 = 23;
        $$$reportNull$$$0(r12);
    L_0x0068:
        return r11;
    L_0x0069:
        r11 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.conflict(r5);
        if (r11 != 0) goto L_0x0074;
    L_0x006f:
        r12 = 22;
        $$$reportNull$$$0(r12);
    L_0x0074:
        return r11;
    L_0x0075:
        r0 = 1;
        goto L_0x0024;
    L_0x0077:
        if (r0 != 0) goto L_0x0081;
    L_0x0079:
        if (r14 != 0) goto L_0x0080;
    L_0x007b:
        r11 = 24;
        $$$reportNull$$$0(r11);
    L_0x0080:
        return r14;
    L_0x0081:
        r14 = EXTERNAL_CONDITIONS;
        r14 = r14.iterator();
    L_0x0087:
        r0 = r14.hasNext();
        if (r0 == 0) goto L_0x00eb;
    L_0x008d:
        r0 = r14.next();
        r0 = (kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition) r0;
        r1 = r0.getContract();
        r3 = kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY;
        if (r1 == r3) goto L_0x009c;
    L_0x009b:
        goto L_0x0087;
    L_0x009c:
        r1 = r0.isOverridable(r11, r12, r13);
        r3 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.AnonymousClass9.$SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result;
        r1 = r1.ordinal();
        r1 = r3[r1];
        if (r1 == r2) goto L_0x00c7;
    L_0x00aa:
        if (r1 == r7) goto L_0x00bb;
    L_0x00ac:
        if (r1 == r6) goto L_0x00af;
    L_0x00ae:
        goto L_0x0087;
    L_0x00af:
        r11 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.incompatible(r4);
        if (r11 != 0) goto L_0x00ba;
    L_0x00b5:
        r12 = 26;
        $$$reportNull$$$0(r12);
    L_0x00ba:
        return r11;
    L_0x00bb:
        r11 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.conflict(r5);
        if (r11 != 0) goto L_0x00c6;
    L_0x00c1:
        r12 = 25;
        $$$reportNull$$$0(r12);
    L_0x00c6:
        return r11;
    L_0x00c7:
        r11 = new java.lang.IllegalStateException;
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r13 = "Contract violation in ";
        r12.append(r13);
        r13 = r0.getClass();
        r13 = r13.getName();
        r12.append(r13);
        r13 = " condition. It's not supposed to end with success";
        r12.append(r13);
        r12 = r12.toString();
        r11.<init>(r12);
        throw r11;
    L_0x00eb:
        r11 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.success();
        if (r11 != 0) goto L_0x00f6;
    L_0x00f1:
        r12 = 27;
        $$$reportNull$$$0(r12);
    L_0x00f6:
        return r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.isOverridableBy(kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, boolean):kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$OverrideCompatibilityInfo");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo isOverridableByWithoutExternalConditions(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor r10, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor r11, boolean r12) {
        /*
        r9 = this;
        if (r10 != 0) goto L_0x0007;
    L_0x0002:
        r0 = 28;
        $$$reportNull$$$0(r0);
    L_0x0007:
        if (r11 != 0) goto L_0x000e;
    L_0x0009:
        r0 = 29;
        $$$reportNull$$$0(r0);
    L_0x000e:
        r0 = getBasicOverridabilityProblem(r10, r11);
        if (r0 == 0) goto L_0x001c;
    L_0x0014:
        if (r0 != 0) goto L_0x001b;
    L_0x0016:
        r10 = 30;
        $$$reportNull$$$0(r10);
    L_0x001b:
        return r0;
    L_0x001c:
        r0 = compiledValueParameters(r10);
        r1 = compiledValueParameters(r11);
        r2 = r10.getTypeParameters();
        r3 = r11.getTypeParameters();
        r4 = r2.size();
        r5 = r3.size();
        r6 = 0;
        if (r4 == r5) goto L_0x006e;
    L_0x0037:
        r10 = r0.size();
        r11 = "Type parameter number mismatch";
        if (r6 >= r10) goto L_0x0062;
    L_0x003f:
        r10 = kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker.DEFAULT;
        r12 = r0.get(r6);
        r12 = (kotlin.reflect.jvm.internal.impl.types.KotlinType) r12;
        r2 = r1.get(r6);
        r2 = (kotlin.reflect.jvm.internal.impl.types.KotlinType) r2;
        r10 = r10.equalTypes(r12, r2);
        if (r10 != 0) goto L_0x005f;
    L_0x0053:
        r10 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.incompatible(r11);
        if (r10 != 0) goto L_0x005e;
    L_0x0059:
        r11 = 31;
        $$$reportNull$$$0(r11);
    L_0x005e:
        return r10;
    L_0x005f:
        r6 = r6 + 1;
        goto L_0x0037;
    L_0x0062:
        r10 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.conflict(r11);
        if (r10 != 0) goto L_0x006d;
    L_0x0068:
        r11 = 32;
        $$$reportNull$$$0(r11);
    L_0x006d:
        return r10;
    L_0x006e:
        r4 = r9.createTypeChecker(r2, r3);
        r5 = 0;
    L_0x0073:
        r7 = r2.size();
        if (r5 >= r7) goto L_0x009c;
    L_0x0079:
        r7 = r2.get(r5);
        r7 = (kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor) r7;
        r8 = r3.get(r5);
        r8 = (kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor) r8;
        r7 = r9.areTypeParametersEquivalent(r7, r8, r4);
        if (r7 != 0) goto L_0x0099;
    L_0x008b:
        r10 = "Type parameter bounds mismatch";
        r10 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.incompatible(r10);
        if (r10 != 0) goto L_0x0098;
    L_0x0093:
        r11 = 33;
        $$$reportNull$$$0(r11);
    L_0x0098:
        return r10;
    L_0x0099:
        r5 = r5 + 1;
        goto L_0x0073;
    L_0x009c:
        r2 = 0;
    L_0x009d:
        r3 = r0.size();
        if (r2 >= r3) goto L_0x00c6;
    L_0x00a3:
        r3 = r0.get(r2);
        r3 = (kotlin.reflect.jvm.internal.impl.types.KotlinType) r3;
        r5 = r1.get(r2);
        r5 = (kotlin.reflect.jvm.internal.impl.types.KotlinType) r5;
        r3 = r9.areTypesEquivalent(r3, r5, r4);
        if (r3 != 0) goto L_0x00c3;
    L_0x00b5:
        r10 = "Value parameter type mismatch";
        r10 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.incompatible(r10);
        if (r10 != 0) goto L_0x00c2;
    L_0x00bd:
        r11 = 34;
        $$$reportNull$$$0(r11);
    L_0x00c2:
        return r10;
    L_0x00c3:
        r2 = r2 + 1;
        goto L_0x009d;
    L_0x00c6:
        r0 = r10 instanceof kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
        if (r0 == 0) goto L_0x00ec;
    L_0x00ca:
        r0 = r11 instanceof kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
        if (r0 == 0) goto L_0x00ec;
    L_0x00ce:
        r0 = r10;
        r0 = (kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor) r0;
        r0 = r0.isSuspend();
        r1 = r11;
        r1 = (kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor) r1;
        r1 = r1.isSuspend();
        if (r0 == r1) goto L_0x00ec;
    L_0x00de:
        r10 = "Incompatible suspendability";
        r10 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.conflict(r10);
        if (r10 != 0) goto L_0x00eb;
    L_0x00e6:
        r11 = 35;
        $$$reportNull$$$0(r11);
    L_0x00eb:
        return r10;
    L_0x00ec:
        if (r12 == 0) goto L_0x0129;
    L_0x00ee:
        r10 = r10.getReturnType();
        r11 = r11.getReturnType();
        if (r10 == 0) goto L_0x0129;
    L_0x00f8:
        if (r11 == 0) goto L_0x0129;
    L_0x00fa:
        r12 = kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt.isError(r11);
        if (r12 == 0) goto L_0x0107;
    L_0x0100:
        r12 = kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt.isError(r10);
        if (r12 == 0) goto L_0x0107;
    L_0x0106:
        r6 = 1;
    L_0x0107:
        if (r6 != 0) goto L_0x0129;
    L_0x0109:
        r12 = r9.kotlinTypeRefiner;
        r11 = r12.refineType(r11);
        r12 = r9.kotlinTypeRefiner;
        r10 = r12.refineType(r10);
        r10 = r4.isSubtypeOf(r11, r10);
        if (r10 != 0) goto L_0x0129;
    L_0x011b:
        r10 = "Return type mismatch";
        r10 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.conflict(r10);
        if (r10 != 0) goto L_0x0128;
    L_0x0123:
        r11 = 36;
        $$$reportNull$$$0(r11);
    L_0x0128:
        return r10;
    L_0x0129:
        r10 = kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.success();
        if (r10 != 0) goto L_0x0134;
    L_0x012f:
        r11 = 37;
        $$$reportNull$$$0(r11);
    L_0x0134:
        return r10;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.isOverridableByWithoutExternalConditions(kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor, boolean):kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil$OverrideCompatibilityInfo");
    }

    @Nullable
    public static OverrideCompatibilityInfo getBasicOverridabilityProblem(@NotNull CallableDescriptor callableDescriptor, @NotNull CallableDescriptor callableDescriptor2) {
        if (callableDescriptor == null) {
            $$$reportNull$$$0(38);
        }
        if (callableDescriptor2 == null) {
            $$$reportNull$$$0(39);
        }
        boolean z = callableDescriptor instanceof FunctionDescriptor;
        if (!z || (callableDescriptor2 instanceof FunctionDescriptor)) {
            boolean z2 = callableDescriptor instanceof PropertyDescriptor;
            if (!z2 || (callableDescriptor2 instanceof PropertyDescriptor)) {
                if (!z) {
                    if (!z2) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("This type of CallableDescriptor cannot be checked for overridability: ");
                        stringBuilder.append(callableDescriptor);
                        throw new IllegalArgumentException(stringBuilder.toString());
                    }
                }
                if (!callableDescriptor.getName().equals(callableDescriptor2.getName())) {
                    return OverrideCompatibilityInfo.incompatible("Name mismatch");
                }
                callableDescriptor = checkReceiverAndParameterCount(callableDescriptor, callableDescriptor2);
                return callableDescriptor != null ? callableDescriptor : null;
            }
        }
        return OverrideCompatibilityInfo.incompatible("Member kind mismatch");
    }

    @NotNull
    private KotlinTypeChecker createTypeChecker(@NotNull List<TypeParameterDescriptor> list, @NotNull List<TypeParameterDescriptor> list2) {
        if (list == null) {
            $$$reportNull$$$0(40);
        }
        if (list2 == null) {
            $$$reportNull$$$0(41);
        }
        if (list.isEmpty()) {
            list = KotlinTypeCheckerImpl.withAxioms(this.equalityAxioms);
            if (list == null) {
                $$$reportNull$$$0(42);
            }
            return list;
        }
        final Map hashMap = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            hashMap.put(((TypeParameterDescriptor) list.get(i)).getTypeConstructor(), ((TypeParameterDescriptor) list2.get(i)).getTypeConstructor());
        }
        list = KotlinTypeCheckerImpl.withAxioms(new TypeConstructorEquality() {
            private static /* synthetic */ void $$$reportNull$$$0(int i) {
                Object[] objArr = new Object[3];
                if (i != 1) {
                    objArr[0] = "a";
                } else {
                    objArr[0] = "b";
                }
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$3";
                objArr[2] = "equals";
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            }

            public boolean equals(@NotNull TypeConstructor typeConstructor, @NotNull TypeConstructor typeConstructor2) {
                boolean z = false;
                if (typeConstructor == null) {
                    AnonymousClass3.$$$reportNull$$$0(0);
                }
                if (typeConstructor2 == null) {
                    AnonymousClass3.$$$reportNull$$$0(1);
                }
                if (OverridingUtil.this.equalityAxioms.equals(typeConstructor, typeConstructor2)) {
                    return true;
                }
                TypeConstructor typeConstructor3 = (TypeConstructor) hashMap.get(typeConstructor);
                TypeConstructor typeConstructor4 = (TypeConstructor) hashMap.get(typeConstructor2);
                if (!((typeConstructor3 == null || typeConstructor3.equals(typeConstructor2) == null) && (typeConstructor4 == null || typeConstructor4.equals(typeConstructor) == null))) {
                    z = true;
                }
                return z;
            }
        });
        if (list == null) {
            $$$reportNull$$$0(43);
        }
        return list;
    }

    @Nullable
    private static OverrideCompatibilityInfo checkReceiverAndParameterCount(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        Object obj = 1;
        Object obj2 = callableDescriptor.getExtensionReceiverParameter() == null ? 1 : null;
        if (callableDescriptor2.getExtensionReceiverParameter() != null) {
            obj = null;
        }
        if (obj2 != obj) {
            return OverrideCompatibilityInfo.incompatible("Receiver presence mismatch");
        }
        return callableDescriptor.getValueParameters().size() != callableDescriptor2.getValueParameters().size() ? OverrideCompatibilityInfo.incompatible("Value parameter number mismatch") : null;
    }

    private boolean areTypesEquivalent(@NotNull KotlinType kotlinType, @NotNull KotlinType kotlinType2, @NotNull KotlinTypeChecker kotlinTypeChecker) {
        if (kotlinType == null) {
            $$$reportNull$$$0(44);
        }
        if (kotlinType2 == null) {
            $$$reportNull$$$0(45);
        }
        if (kotlinTypeChecker == null) {
            $$$reportNull$$$0(46);
        }
        Object obj = (KotlinTypeKt.isError(kotlinType) && KotlinTypeKt.isError(kotlinType2)) ? 1 : null;
        if (obj != null) {
            return true;
        }
        return kotlinTypeChecker.equalTypes(this.kotlinTypeRefiner.refineType(kotlinType), this.kotlinTypeRefiner.refineType(kotlinType2));
    }

    private boolean areTypeParametersEquivalent(@NotNull TypeParameterDescriptor typeParameterDescriptor, @NotNull TypeParameterDescriptor typeParameterDescriptor2, @NotNull KotlinTypeChecker kotlinTypeChecker) {
        if (typeParameterDescriptor == null) {
            $$$reportNull$$$0(47);
        }
        if (typeParameterDescriptor2 == null) {
            $$$reportNull$$$0(48);
        }
        if (kotlinTypeChecker == null) {
            $$$reportNull$$$0(49);
        }
        TypeParameterDescriptor<KotlinType> upperBounds = typeParameterDescriptor.getUpperBounds();
        List arrayList = new ArrayList(typeParameterDescriptor2.getUpperBounds());
        if (upperBounds.size() != arrayList.size()) {
            return false;
        }
        for (KotlinType kotlinType : upperBounds) {
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (areTypesEquivalent(kotlinType, (KotlinType) listIterator.next(), kotlinTypeChecker)) {
                    listIterator.remove();
                }
            }
            return false;
        }
        return true;
    }

    private static List<KotlinType> compiledValueParameters(CallableDescriptor callableDescriptor) {
        ValueDescriptor extensionReceiverParameter = callableDescriptor.getExtensionReceiverParameter();
        List<KotlinType> arrayList = new ArrayList();
        if (extensionReceiverParameter != null) {
            arrayList.add(extensionReceiverParameter.getType());
        }
        for (ValueParameterDescriptor type : callableDescriptor.getValueParameters()) {
            arrayList.add(type.getType());
        }
        return arrayList;
    }

    public void generateOverridesInFunctionGroup(@NotNull Name name, @NotNull Collection<? extends CallableMemberDescriptor> collection, @NotNull Collection<? extends CallableMemberDescriptor> collection2, @NotNull ClassDescriptor classDescriptor, @NotNull OverridingStrategy overridingStrategy) {
        if (name == null) {
            $$$reportNull$$$0(50);
        }
        if (collection == null) {
            $$$reportNull$$$0(51);
        }
        if (collection2 == null) {
            $$$reportNull$$$0(52);
        }
        if (classDescriptor == null) {
            $$$reportNull$$$0(53);
        }
        if (overridingStrategy == null) {
            $$$reportNull$$$0(54);
        }
        name = new LinkedHashSet(collection);
        for (CallableMemberDescriptor extractAndBindOverridesForMember : collection2) {
            name.removeAll(extractAndBindOverridesForMember(extractAndBindOverridesForMember, collection, classDescriptor, overridingStrategy));
        }
        createAndBindFakeOverrides(classDescriptor, name, overridingStrategy);
    }

    public static boolean isVisibleForOverride(@NotNull MemberDescriptor memberDescriptor, @NotNull MemberDescriptor memberDescriptor2) {
        if (memberDescriptor == null) {
            $$$reportNull$$$0(55);
        }
        if (memberDescriptor2 == null) {
            $$$reportNull$$$0(56);
        }
        return (Visibilities.isPrivate(memberDescriptor2.getVisibility()) || Visibilities.isVisibleIgnoringReceiver(memberDescriptor2, memberDescriptor) == null) ? null : true;
    }

    private Collection<CallableMemberDescriptor> extractAndBindOverridesForMember(@NotNull CallableMemberDescriptor callableMemberDescriptor, @NotNull Collection<? extends CallableMemberDescriptor> collection, @NotNull ClassDescriptor classDescriptor, @NotNull OverridingStrategy overridingStrategy) {
        if (callableMemberDescriptor == null) {
            $$$reportNull$$$0(57);
        }
        if (collection == null) {
            $$$reportNull$$$0(58);
        }
        if (classDescriptor == null) {
            $$$reportNull$$$0(59);
        }
        if (overridingStrategy == null) {
            $$$reportNull$$$0(60);
        }
        Collection<CallableMemberDescriptor> arrayList = new ArrayList(collection.size());
        Collection create = SmartSet.create();
        for (CallableMemberDescriptor callableMemberDescriptor2 : collection) {
            Enum result = isOverridableBy(callableMemberDescriptor2, callableMemberDescriptor, classDescriptor).getResult();
            boolean isVisibleForOverride = isVisibleForOverride(callableMemberDescriptor, callableMemberDescriptor2);
            int i = AnonymousClass9.$SwitchMap$org$jetbrains$kotlin$resolve$OverridingUtil$OverrideCompatibilityInfo$Result[result.ordinal()];
            if (i == 1) {
                if (isVisibleForOverride) {
                    create.add(callableMemberDescriptor2);
                }
                arrayList.add(callableMemberDescriptor2);
            } else if (i == 2) {
                if (isVisibleForOverride) {
                    overridingStrategy.overrideConflict(callableMemberDescriptor2, callableMemberDescriptor);
                }
                arrayList.add(callableMemberDescriptor2);
            }
        }
        overridingStrategy.setOverriddenDescriptors(callableMemberDescriptor, create);
        return arrayList;
    }

    private static boolean allHasSameContainingDeclaration(@NotNull Collection<CallableMemberDescriptor> collection) {
        if (collection == null) {
            $$$reportNull$$$0(61);
        }
        if (collection.size() < 2) {
            return true;
        }
        final DeclarationDescriptor containingDeclaration = ((CallableMemberDescriptor) collection.iterator().next()).getContainingDeclaration();
        return CollectionsKt___CollectionsKt.all(collection, new Function1<CallableMemberDescriptor, Boolean>() {
            public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
                return Boolean.valueOf(callableMemberDescriptor.getContainingDeclaration() == containingDeclaration ? true : null);
            }
        });
    }

    private static void createAndBindFakeOverrides(@NotNull ClassDescriptor classDescriptor, @NotNull Collection<CallableMemberDescriptor> collection, @NotNull OverridingStrategy overridingStrategy) {
        if (classDescriptor == null) {
            $$$reportNull$$$0(62);
        }
        if (collection == null) {
            $$$reportNull$$$0(63);
        }
        if (overridingStrategy == null) {
            $$$reportNull$$$0(64);
        }
        if (allHasSameContainingDeclaration(collection)) {
            for (CallableMemberDescriptor singleton : collection) {
                createAndBindFakeOverride(Collections.singleton(singleton), classDescriptor, overridingStrategy);
            }
            return;
        }
        Object linkedList = new LinkedList(collection);
        while (linkedList.isEmpty() == null) {
            createAndBindFakeOverride(extractMembersOverridableInBothWays(VisibilityUtilKt.findMemberWithMaxVisibility(linkedList), linkedList, overridingStrategy), classDescriptor, overridingStrategy);
        }
    }

    public static boolean isMoreSpecific(@NotNull CallableDescriptor callableDescriptor, @NotNull CallableDescriptor callableDescriptor2) {
        if (callableDescriptor == null) {
            $$$reportNull$$$0(65);
        }
        if (callableDescriptor2 == null) {
            $$$reportNull$$$0(66);
        }
        KotlinType returnType = callableDescriptor.getReturnType();
        KotlinType returnType2 = callableDescriptor2.getReturnType();
        boolean z = false;
        if (!isVisibilityMoreSpecific(callableDescriptor, callableDescriptor2)) {
            return false;
        }
        if (callableDescriptor instanceof FunctionDescriptor) {
            return isReturnTypeMoreSpecific(callableDescriptor, returnType, callableDescriptor2, returnType2);
        }
        if (callableDescriptor instanceof PropertyDescriptor) {
            PropertyDescriptor propertyDescriptor = (PropertyDescriptor) callableDescriptor;
            PropertyDescriptor propertyDescriptor2 = (PropertyDescriptor) callableDescriptor2;
            if (!isAccessorMoreSpecific(propertyDescriptor.getSetter(), propertyDescriptor2.getSetter())) {
                return false;
            }
            if (propertyDescriptor.isVar() && propertyDescriptor2.isVar()) {
                return DEFAULT.createTypeChecker(callableDescriptor.getTypeParameters(), callableDescriptor2.getTypeParameters()).equalTypes(returnType, returnType2);
            }
            if ((propertyDescriptor.isVar() || !propertyDescriptor2.isVar()) && isReturnTypeMoreSpecific(callableDescriptor, returnType, callableDescriptor2, returnType2) != null) {
                z = true;
            }
            return z;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected callable: ");
        stringBuilder.append(callableDescriptor.getClass());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private static boolean isVisibilityMoreSpecific(@NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, @NotNull DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility2) {
        if (declarationDescriptorWithVisibility == null) {
            $$$reportNull$$$0(67);
        }
        if (declarationDescriptorWithVisibility2 == null) {
            $$$reportNull$$$0(68);
        }
        declarationDescriptorWithVisibility = Visibilities.compare(declarationDescriptorWithVisibility.getVisibility(), declarationDescriptorWithVisibility2.getVisibility());
        if (declarationDescriptorWithVisibility != null) {
            if (declarationDescriptorWithVisibility.intValue() < null) {
                return null;
            }
        }
        return true;
    }

    private static boolean isAccessorMoreSpecific(@Nullable PropertyAccessorDescriptor propertyAccessorDescriptor, @Nullable PropertyAccessorDescriptor propertyAccessorDescriptor2) {
        if (propertyAccessorDescriptor != null) {
            if (propertyAccessorDescriptor2 != null) {
                return isVisibilityMoreSpecific(propertyAccessorDescriptor, propertyAccessorDescriptor2);
            }
        }
        return true;
    }

    private static boolean isMoreSpecificThenAllOf(@NotNull CallableDescriptor callableDescriptor, @NotNull Collection<CallableDescriptor> collection) {
        if (callableDescriptor == null) {
            $$$reportNull$$$0(69);
        }
        if (collection == null) {
            $$$reportNull$$$0(70);
        }
        for (CallableDescriptor isMoreSpecific : collection) {
            if (!isMoreSpecific(callableDescriptor, isMoreSpecific)) {
                return null;
            }
        }
        return true;
    }

    private static boolean isReturnTypeMoreSpecific(@NotNull CallableDescriptor callableDescriptor, @NotNull KotlinType kotlinType, @NotNull CallableDescriptor callableDescriptor2, @NotNull KotlinType kotlinType2) {
        if (callableDescriptor == null) {
            $$$reportNull$$$0(71);
        }
        if (kotlinType == null) {
            $$$reportNull$$$0(72);
        }
        if (callableDescriptor2 == null) {
            $$$reportNull$$$0(73);
        }
        if (kotlinType2 == null) {
            $$$reportNull$$$0(74);
        }
        return DEFAULT.createTypeChecker(callableDescriptor.getTypeParameters(), callableDescriptor2.getTypeParameters()).isSubtypeOf(kotlinType, kotlinType2);
    }

    @NotNull
    public static <H> H selectMostSpecificMember(@NotNull Collection<H> collection, @NotNull Function1<H, CallableDescriptor> function1) {
        if (collection == null) {
            $$$reportNull$$$0(75);
        }
        if (function1 == null) {
            $$$reportNull$$$0(76);
        }
        if (collection.size() == 1) {
            collection = CollectionsKt___CollectionsKt.first((Iterable) collection);
            if (collection == null) {
                $$$reportNull$$$0(77);
            }
            return collection;
        }
        Iterable arrayList = new ArrayList(2);
        Collection map = CollectionsKt___CollectionsKt.map(collection, function1);
        H first = CollectionsKt___CollectionsKt.first((Iterable) collection);
        CallableDescriptor callableDescriptor = (CallableDescriptor) function1.invoke(first);
        for (H next : collection) {
            CallableDescriptor callableDescriptor2 = (CallableDescriptor) function1.invoke(next);
            if (isMoreSpecificThenAllOf(callableDescriptor2, map)) {
                arrayList.add(next);
            }
            if (isMoreSpecific(callableDescriptor2, callableDescriptor) && !isMoreSpecific(callableDescriptor, callableDescriptor2)) {
                first = next;
            }
        }
        if (arrayList.isEmpty() != null) {
            if (first == null) {
                $$$reportNull$$$0(78);
            }
            return first;
        } else if (arrayList.size() == 1) {
            collection = CollectionsKt___CollectionsKt.first(arrayList);
            if (collection == null) {
                $$$reportNull$$$0(79);
            }
            return collection;
        } else {
            collection = null;
            for (Collection<H> next2 : arrayList) {
                if (!FlexibleTypesKt.isFlexible(((CallableDescriptor) function1.invoke(next2)).getReturnType())) {
                    collection = next2;
                    break;
                }
            }
            if (collection != null) {
                if (collection == null) {
                    $$$reportNull$$$0(80);
                }
                return collection;
            }
            collection = CollectionsKt___CollectionsKt.first(arrayList);
            if (collection == null) {
                $$$reportNull$$$0(81);
            }
            return collection;
        }
    }

    private static void createAndBindFakeOverride(@NotNull Collection<CallableMemberDescriptor> collection, @NotNull ClassDescriptor classDescriptor, @NotNull OverridingStrategy overridingStrategy) {
        if (collection == null) {
            $$$reportNull$$$0(82);
        }
        if (classDescriptor == null) {
            $$$reportNull$$$0(83);
        }
        if (overridingStrategy == null) {
            $$$reportNull$$$0(84);
        }
        Collection<CallableMemberDescriptor> filterVisibleFakeOverrides = filterVisibleFakeOverrides(classDescriptor, collection);
        boolean isEmpty = filterVisibleFakeOverrides.isEmpty();
        if (!isEmpty) {
            collection = filterVisibleFakeOverrides;
        }
        classDescriptor = ((CallableMemberDescriptor) selectMostSpecificMember(collection, new Function1<CallableMemberDescriptor, CallableDescriptor>() {
            public CallableMemberDescriptor invoke(CallableMemberDescriptor callableMemberDescriptor) {
                return callableMemberDescriptor;
            }
        })).copy(classDescriptor, determineModalityForFakeOverride(collection, classDescriptor), isEmpty ? Visibilities.INVISIBLE_FAKE : Visibilities.INHERITED, CallableMemberDescriptor$Kind.FAKE_OVERRIDE, false);
        overridingStrategy.setOverriddenDescriptors(classDescriptor, collection);
        overridingStrategy.addFakeOverride(classDescriptor);
    }

    @NotNull
    private static Modality determineModalityForFakeOverride(@NotNull Collection<CallableMemberDescriptor> collection, @NotNull ClassDescriptor classDescriptor) {
        if (collection == null) {
            $$$reportNull$$$0(85);
        }
        if (classDescriptor == null) {
            $$$reportNull$$$0(86);
        }
        boolean z = false;
        Object obj = null;
        Object obj2 = null;
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            int i = AnonymousClass9.$SwitchMap$org$jetbrains$kotlin$descriptors$Modality[callableMemberDescriptor.getModality().ordinal()];
            if (i == 1) {
                collection = Modality.FINAL;
                if (collection == null) {
                    $$$reportNull$$$0(87);
                }
                return collection;
            } else if (i == 2) {
                classDescriptor = new StringBuilder();
                classDescriptor.append("Member cannot have SEALED modality: ");
                classDescriptor.append(callableMemberDescriptor);
                throw new IllegalStateException(classDescriptor.toString());
            } else if (i == 3) {
                obj = 1;
            } else if (i == 4) {
                obj2 = 1;
            }
        }
        if (!(!classDescriptor.isExpect() || classDescriptor.getModality() == Modality.ABSTRACT || classDescriptor.getModality() == Modality.SEALED)) {
            z = true;
        }
        if (obj != null && r3 == null) {
            collection = Modality.OPEN;
            if (collection == null) {
                $$$reportNull$$$0(88);
            }
            return collection;
        } else if (obj != null || r3 == null) {
            Set hashSet = new HashSet();
            for (CallableMemberDescriptor overriddenDeclarations : collection) {
                hashSet.addAll(getOverriddenDeclarations(overriddenDeclarations));
            }
            return getMinimalModality(filterOutOverridden(hashSet), z, classDescriptor.getModality());
        } else {
            collection = z ? classDescriptor.getModality() : Modality.ABSTRACT;
            if (collection == null) {
                $$$reportNull$$$0(89);
            }
            return collection;
        }
    }

    @NotNull
    private static Modality getMinimalModality(@NotNull Collection<CallableMemberDescriptor> collection, boolean z, @NotNull Modality modality) {
        if (collection == null) {
            $$$reportNull$$$0(90);
        }
        if (modality == null) {
            $$$reportNull$$$0(91);
        }
        Enum enumR = Modality.ABSTRACT;
        for (CallableMemberDescriptor callableMemberDescriptor : collection) {
            Enum modality2 = (z && callableMemberDescriptor.getModality() == Modality.ABSTRACT) ? modality : callableMemberDescriptor.getModality();
            if (modality2.compareTo(enumR) < 0) {
                enumR = modality2;
            }
        }
        if (enumR == null) {
            $$$reportNull$$$0(92);
        }
        return enumR;
    }

    @NotNull
    private static Collection<CallableMemberDescriptor> filterVisibleFakeOverrides(@NotNull final ClassDescriptor classDescriptor, @NotNull Collection<CallableMemberDescriptor> collection) {
        if (classDescriptor == null) {
            $$$reportNull$$$0(93);
        }
        if (collection == null) {
            $$$reportNull$$$0(94);
        }
        classDescriptor = CollectionsKt___CollectionsKt.filter(collection, new Function1<CallableMemberDescriptor, Boolean>() {
            public Boolean invoke(CallableMemberDescriptor callableMemberDescriptor) {
                callableMemberDescriptor = (Visibilities.isPrivate(callableMemberDescriptor.getVisibility()) || Visibilities.isVisibleIgnoringReceiver(callableMemberDescriptor, classDescriptor) == null) ? null : true;
                return Boolean.valueOf(callableMemberDescriptor);
            }
        });
        if (classDescriptor == null) {
            $$$reportNull$$$0(95);
        }
        return classDescriptor;
    }

    @NotNull
    public static <H> Collection<H> extractMembersOverridableInBothWays(@NotNull H h, @NotNull Collection<H> collection, @NotNull Function1<H, CallableDescriptor> function1, @NotNull Function1<H, Unit> function12) {
        if (h == null) {
            $$$reportNull$$$0(96);
        }
        if (collection == null) {
            $$$reportNull$$$0(97);
        }
        if (function1 == null) {
            $$$reportNull$$$0(98);
        }
        if (function12 == null) {
            $$$reportNull$$$0(99);
        }
        Collection<H> arrayList = new ArrayList();
        arrayList.add(h);
        CallableDescriptor callableDescriptor = (CallableDescriptor) function1.invoke(h);
        collection = collection.iterator();
        while (collection.hasNext()) {
            H next = collection.next();
            CallableDescriptor callableDescriptor2 = (CallableDescriptor) function1.invoke(next);
            if (h == next) {
                collection.remove();
            } else {
                Result bothWaysOverridability = getBothWaysOverridability(callableDescriptor, callableDescriptor2);
                if (bothWaysOverridability == Result.OVERRIDABLE) {
                    arrayList.add(next);
                    collection.remove();
                } else if (bothWaysOverridability == Result.CONFLICT) {
                    function12.invoke(next);
                    collection.remove();
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public static Result getBothWaysOverridability(CallableDescriptor callableDescriptor, CallableDescriptor callableDescriptor2) {
        Result result = DEFAULT.isOverridableBy(callableDescriptor2, callableDescriptor, null).getResult();
        callableDescriptor = DEFAULT.isOverridableBy(callableDescriptor, callableDescriptor2, null).getResult();
        callableDescriptor2 = Result.OVERRIDABLE;
        if (result == callableDescriptor2 && callableDescriptor == callableDescriptor2) {
            return callableDescriptor2;
        }
        callableDescriptor2 = Result.CONFLICT;
        if (result != callableDescriptor2) {
            if (callableDescriptor != callableDescriptor2) {
                return Result.INCOMPATIBLE;
            }
        }
        return Result.CONFLICT;
    }

    @NotNull
    private static Collection<CallableMemberDescriptor> extractMembersOverridableInBothWays(@NotNull final CallableMemberDescriptor callableMemberDescriptor, @NotNull Queue<CallableMemberDescriptor> queue, @NotNull final OverridingStrategy overridingStrategy) {
        if (callableMemberDescriptor == null) {
            $$$reportNull$$$0(101);
        }
        if (queue == null) {
            $$$reportNull$$$0(102);
        }
        if (overridingStrategy == null) {
            $$$reportNull$$$0(103);
        }
        return extractMembersOverridableInBothWays(callableMemberDescriptor, queue, new Function1<CallableMemberDescriptor, CallableDescriptor>() {
            public CallableDescriptor invoke(CallableMemberDescriptor callableMemberDescriptor) {
                return callableMemberDescriptor;
            }
        }, new Function1<CallableMemberDescriptor, Unit>() {
            public Unit invoke(CallableMemberDescriptor callableMemberDescriptor) {
                overridingStrategy.inheritanceConflict(callableMemberDescriptor, callableMemberDescriptor);
                return Unit.INSTANCE;
            }
        });
    }

    public static void resolveUnknownVisibilityForMember(@NotNull CallableMemberDescriptor callableMemberDescriptor, @Nullable Function1<CallableMemberDescriptor, Unit> function1) {
        if (callableMemberDescriptor == null) {
            $$$reportNull$$$0(104);
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : callableMemberDescriptor.getOverriddenDescriptors()) {
            if (callableMemberDescriptor2.getVisibility() == Visibilities.INHERITED) {
                resolveUnknownVisibilityForMember(callableMemberDescriptor2, function1);
            }
        }
        if (callableMemberDescriptor.getVisibility() == Visibilities.INHERITED) {
            Visibility visibility;
            Visibility computeVisibilityToInherit = computeVisibilityToInherit(callableMemberDescriptor);
            if (computeVisibilityToInherit == null) {
                if (function1 != null) {
                    function1.invoke(callableMemberDescriptor);
                }
                visibility = Visibilities.PUBLIC;
            } else {
                visibility = computeVisibilityToInherit;
            }
            if (callableMemberDescriptor instanceof PropertyDescriptorImpl) {
                ((PropertyDescriptorImpl) callableMemberDescriptor).setVisibility(visibility);
                for (PropertyAccessorDescriptor resolveUnknownVisibilityForMember : ((PropertyDescriptor) callableMemberDescriptor).getAccessors()) {
                    resolveUnknownVisibilityForMember(resolveUnknownVisibilityForMember, computeVisibilityToInherit == null ? null : function1);
                }
            } else if ((callableMemberDescriptor instanceof FunctionDescriptorImpl) != null) {
                ((FunctionDescriptorImpl) callableMemberDescriptor).setVisibility(visibility);
            } else {
                PropertyAccessorDescriptorImpl propertyAccessorDescriptorImpl = (PropertyAccessorDescriptorImpl) callableMemberDescriptor;
                propertyAccessorDescriptorImpl.setVisibility(visibility);
                if (visibility != propertyAccessorDescriptorImpl.getCorrespondingProperty().getVisibility()) {
                    propertyAccessorDescriptorImpl.setDefault(null);
                }
            }
        }
    }

    @Nullable
    private static Visibility computeVisibilityToInherit(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        if (callableMemberDescriptor == null) {
            $$$reportNull$$$0(105);
        }
        Collection<CallableMemberDescriptor> overriddenDescriptors = callableMemberDescriptor.getOverriddenDescriptors();
        Visibility findMaxVisibility = findMaxVisibility(overriddenDescriptors);
        if (findMaxVisibility == null) {
            return null;
        }
        if (callableMemberDescriptor.getKind() != CallableMemberDescriptor$Kind.FAKE_OVERRIDE) {
            return findMaxVisibility.normalize();
        }
        for (CallableMemberDescriptor callableMemberDescriptor2 : overriddenDescriptors) {
            if (callableMemberDescriptor2.getModality() != Modality.ABSTRACT && !callableMemberDescriptor2.getVisibility().equals(findMaxVisibility)) {
                return null;
            }
        }
        return findMaxVisibility;
    }

    @Nullable
    public static Visibility findMaxVisibility(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == null) {
            $$$reportNull$$$0(106);
        }
        if (collection.isEmpty()) {
            return Visibilities.DEFAULT_VISIBILITY;
        }
        loop0:
        while (true) {
            Visibility visibility = null;
            for (CallableMemberDescriptor visibility2 : collection) {
                Visibility visibility3 = visibility2.getVisibility();
                if (visibility != null) {
                    Integer compare = Visibilities.compare(visibility3, visibility);
                    if (compare != null) {
                        if (compare.intValue() > 0) {
                        }
                    }
                }
                visibility = visibility3;
            }
            break loop0;
        }
        if (visibility == null) {
            return null;
        }
        for (CallableMemberDescriptor visibility4 : collection) {
            Integer compare2 = Visibilities.compare(visibility, visibility4.getVisibility());
            if (compare2 != null) {
                if (compare2.intValue() < 0) {
                }
            }
            return null;
        }
        return visibility;
    }
}

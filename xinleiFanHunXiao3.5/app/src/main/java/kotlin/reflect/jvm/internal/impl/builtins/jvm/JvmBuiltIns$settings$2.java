package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes12.dex */
public final class JvmBuiltIns$settings$2 extends Lambda implements Function0<JvmBuiltInsSettings> {
    final /* synthetic */ StorageManager $storageManager;
    final /* synthetic */ JvmBuiltIns this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmBuiltIns$settings$2(JvmBuiltIns jvmBuiltIns, StorageManager storageManager) {
        super(0);
        this.this$0 = jvmBuiltIns;
        this.$storageManager = storageManager;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final JvmBuiltInsSettings invoke() {
        ModuleDescriptorImpl builtInsModule = this.this$0.getBuiltInsModule();
        Intrinsics.checkNotNullExpressionValue(builtInsModule, "builtInsModule");
        return new JvmBuiltInsSettings(builtInsModule, this.$storageManager, new C91741(), new C91752());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$settings$2$1 */
    /* loaded from: classes12.dex */
    public static final class C91741 extends Lambda implements Function0<ModuleDescriptor> {
        C91741() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ModuleDescriptor invoke() {
            ModuleDescriptor moduleDescriptor;
            moduleDescriptor = JvmBuiltIns$settings$2.this.this$0.ownerModuleDescriptor;
            if (moduleDescriptor != null) {
                return moduleDescriptor;
            }
            throw new AssertionError("JvmBuiltins has not been initialized properly");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns$settings$2$2 */
    /* loaded from: classes12.dex */
    public static final class C91752 extends Lambda implements Function0<Boolean> {
        C91752() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [boolean, java.lang.Boolean] */
        /* JADX WARN: Unknown variable types count: 1 */
        @Override // kotlin.jvm.functions.Function0
        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Boolean invoke2() {
            ModuleDescriptor moduleDescriptor;
            ?? r0;
            moduleDescriptor = JvmBuiltIns$settings$2.this.this$0.ownerModuleDescriptor;
            if (moduleDescriptor != null) {
                r0 = JvmBuiltIns$settings$2.this.this$0.isAdditionalBuiltInsFeatureSupported;
                return r0;
            }
            throw new AssertionError("JvmBuiltins has not been initialized properly");
        }
    }
}

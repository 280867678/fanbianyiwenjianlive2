package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

public final class BuiltInsPackageFragmentImpl$Companion {
    private BuiltInsPackageFragmentImpl$Companion() {
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsPackageFragmentImpl create(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.name.FqName r10, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.storage.StorageManager r11, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor r12, @org.jetbrains.annotations.NotNull java.io.InputStream r13, boolean r14) {
        /*
        r9 = this;
        r0 = "fqName";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0);
        r0 = "storageManager";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0);
        r0 = "module";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0);
        r0 = "inputStream";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0);
        r0 = kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsBinaryVersion.Companion;	 Catch:{ all -> 0x0076 }
        r6 = r0.readFrom(r13);	 Catch:{ all -> 0x0076 }
        if (r6 != 0) goto L_0x0021;
    L_0x001c:
        r0 = "version";
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0);	 Catch:{ all -> 0x0076 }
    L_0x0021:
        r0 = r6.isCompatible();	 Catch:{ all -> 0x0076 }
        if (r0 == 0) goto L_0x0046;
    L_0x0027:
        r0 = kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInSerializerProtocol.INSTANCE;	 Catch:{ all -> 0x0076 }
        r0 = r0.getExtensionRegistry();	 Catch:{ all -> 0x0076 }
        r5 = kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$PackageFragment.parseFrom(r13, r0);	 Catch:{ all -> 0x0076 }
        r0 = 0;
        kotlin.io.CloseableKt.closeFinally(r13, r0);
        r13 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsPackageFragmentImpl;
        r0 = "proto";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0);
        r8 = 0;
        r1 = r13;
        r2 = r10;
        r3 = r11;
        r4 = r12;
        r7 = r14;
        r1.<init>(r2, r3, r4, r5, r6, r7, r8);
        return r13;
    L_0x0046:
        r10 = new java.lang.UnsupportedOperationException;	 Catch:{ all -> 0x0076 }
        r11 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0076 }
        r11.<init>();	 Catch:{ all -> 0x0076 }
        r12 = "Kotlin built-in definition format version is not supported: ";
        r11.append(r12);	 Catch:{ all -> 0x0076 }
        r12 = "expected ";
        r11.append(r12);	 Catch:{ all -> 0x0076 }
        r12 = kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsBinaryVersion.INSTANCE;	 Catch:{ all -> 0x0076 }
        r11.append(r12);	 Catch:{ all -> 0x0076 }
        r12 = ", actual ";
        r11.append(r12);	 Catch:{ all -> 0x0076 }
        r11.append(r6);	 Catch:{ all -> 0x0076 }
        r12 = ". ";
        r11.append(r12);	 Catch:{ all -> 0x0076 }
        r12 = "Please update Kotlin";
        r11.append(r12);	 Catch:{ all -> 0x0076 }
        r11 = r11.toString();	 Catch:{ all -> 0x0076 }
        r10.<init>(r11);	 Catch:{ all -> 0x0076 }
        throw r10;	 Catch:{ all -> 0x0076 }
    L_0x0076:
        r10 = move-exception;
        throw r10;	 Catch:{ all -> 0x0078 }
    L_0x0078:
        r11 = move-exception;
        kotlin.io.CloseableKt.closeFinally(r13, r10);
        throw r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsPackageFragmentImpl$Companion.create(kotlin.reflect.jvm.internal.impl.name.FqName, kotlin.reflect.jvm.internal.impl.storage.StorageManager, kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor, java.io.InputStream, boolean):kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsPackageFragmentImpl");
    }
}

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public abstract class DeclarationDescriptorImpl extends AnnotatedImpl implements DeclarationDescriptor {
    @NotNull
    private final Name name;

    private static /* synthetic */ void $$$reportNull$$$0(int i) {
        String str = (i == 2 || i == 3 || i == 5 || i == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        int i2 = (i == 2 || i == 3 || i == 5 || i == 6) ? 2 : 3;
        Object[] objArr = new Object[i2];
        String str2 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        switch (i) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = str2;
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        String str3 = "toString";
        if (i == 2) {
            objArr[1] = "getName";
        } else if (i == 3) {
            objArr[1] = "getOriginal";
        } else if (i == 5 || i == 6) {
            objArr[1] = str3;
        } else {
            objArr[1] = str2;
        }
        if (!(i == 2 || i == 3)) {
            if (i == 4) {
                objArr[2] = str3;
            } else if (!(i == 5 || i == 6)) {
                objArr[2] = "<init>";
            }
        }
        str = String.format(str, objArr);
        IllegalArgumentException illegalStateException = (i == 2 || i == 3 || i == 5 || i == 6) ? new IllegalStateException(str) : new IllegalArgumentException(str);
        throw illegalStateException;
    }

    @org.jetbrains.annotations.NotNull
    public static java.lang.String toString(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl.toString(kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.initTryCatches(MethodNode.java:305)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:105)
	... 5 more
*/
        /*
        if (r2 != 0) goto L_0x0006;
        r0 = 4;
        $$$reportNull$$$0(r0);
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer.DEBUG_TEXT;
        r1 = r1.render(r2);
        r0.append(r1);
        r1 = "[";
        r0.append(r1);
        r1 = r2.getClass();
        r1 = r1.getSimpleName();
        r0.append(r1);
        r1 = "@";
        r0.append(r1);
        r1 = java.lang.System.identityHashCode(r2);
        r1 = java.lang.Integer.toHexString(r1);
        r0.append(r1);
        r1 = "]";
        r0.append(r1);
        r2 = r0.toString();
        if (r2 != 0) goto L_0x0043;
        r0 = 5;
        $$$reportNull$$$0(r0);
        return r2;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r2.getClass();
        r1 = r1.getSimpleName();
        r0.append(r1);
        r1 = " ";
        r0.append(r1);
        r2 = r2.getName();
        r0.append(r2);
        r2 = r0.toString();
        if (r2 != 0) goto L_0x006b;
        r0 = 6;
        $$$reportNull$$$0(r0);
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl.toString(kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor):java.lang.String");
    }

    @NotNull
    public DeclarationDescriptor getOriginal() {
        return this;
    }

    public DeclarationDescriptorImpl(@NotNull Annotations annotations, @NotNull Name name) {
        if (annotations == null) {
            $$$reportNull$$$0(0);
        }
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        super(annotations);
        this.name = name;
    }

    @NotNull
    public Name getName() {
        Name name = this.name;
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        return name;
    }

    public String toString() {
        return toString(this);
    }
}

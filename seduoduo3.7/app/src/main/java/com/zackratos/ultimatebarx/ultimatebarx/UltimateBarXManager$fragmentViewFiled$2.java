package com.zackratos.ultimatebarx.ultimatebarx;

import androidx.fragment.app.Fragment;
import java.lang.reflect.Field;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UltimateBarXManager.kt */
/* loaded from: classes2.dex */
public final class UltimateBarXManager$fragmentViewFiled$2 extends Lambda implements Functions<Field> {

    /* renamed from: b */
    public static final UltimateBarXManager$fragmentViewFiled$2 f35054b = new UltimateBarXManager$fragmentViewFiled$2();

    public UltimateBarXManager$fragmentViewFiled$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Functions
    @NotNull
    /* renamed from: c  reason: avoid collision after fix types in other method */
    public final Field mo3658c() {
        Field declaredField = Fragment.class.getDeclaredField("I");
        declaredField.setAccessible(true);
        return declaredField;
    }
}

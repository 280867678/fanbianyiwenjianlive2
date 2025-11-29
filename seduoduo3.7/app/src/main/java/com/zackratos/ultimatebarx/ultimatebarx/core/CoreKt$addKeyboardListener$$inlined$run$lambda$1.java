package com.zackratos.ultimatebarx.ultimatebarx.core;

import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.zackratos.ultimatebarx.ultimatebarx.extension.Int;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: Core.kt */
/* loaded from: classes2.dex */
final class CoreKt$addKeyboardListener$$inlined$run$lambda$1 extends Lambda implements Function1<Integer, Unit> {
    public final /* synthetic */ FragmentActivity $this_addKeyboardListener$inlined;
    public final /* synthetic */ View $this_run;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreKt$addKeyboardListener$$inlined$run$lambda$1(View view, FragmentActivity fragmentActivity) {
        super(1);
        this.$this_run = view;
        this.$this_addKeyboardListener$inlined = fragmentActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Unit mo238a(Integer num) {
        m6178a(num.intValue());
        return Unit.f40224a;
    }

    /* renamed from: a */
    public final void m6178a(int i) {
        WindowManager.LayoutParams attributes;
        ViewGroup.LayoutParams layoutParams;
        Window window = this.$this_addKeyboardListener$inlined.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null && Int.m6153b(attributes.softInputMode, 16) && (layoutParams = this.$this_run.getLayoutParams()) != null) {
            layoutParams.height = this.$this_run.getHeight() - i;
            this.$this_run.setLayoutParams(layoutParams);
        }
    }
}

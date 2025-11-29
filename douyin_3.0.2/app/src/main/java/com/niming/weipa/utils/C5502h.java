package com.niming.weipa.utils;

import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickUtils.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000(\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a-\u0010\f\u001a\u00020\r\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u0002H\u00032\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\u0002\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u0012\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u0002H\u0003H\u0002¢\u0006\u0002\u0010\u0013\u001a7\u0010\u0014\u001a\u00020\r\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u0002H\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\u0002\u0010\u0016\u001a#\u0010\u0017\u001a\u0002H\u0003\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u0002H\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0001¢\u0006\u0002\u0010\u0019\"2\u0010\u0002\u001a\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u0002H\u00032\u0006\u0010\u0000\u001a\u00020\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\"2\u0010\t\u001a\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\u0002H\u00032\u0006\u0010\u0000\u001a\u00020\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\u001a"}, m3936d2 = {"value", "", "triggerDelay", ExifInterface.f4753er, "Landroid/view/View;", "getTriggerDelay", "(Landroid/view/View;)J", "setTriggerDelay", "(Landroid/view/View;J)V", "triggerLastTime", "getTriggerLastTime", "setTriggerLastTime", "click", "", "block", "Lkotlin/Function1;", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "clickEnable", "", "(Landroid/view/View;)Z", "clickWithTrigger", "time", "(Landroid/view/View;JLkotlin/jvm/functions/Function1;)V", "withTrigger", "delay", "(Landroid/view/View;J)Landroid/view/View;", "app_wuqudaoRelease"}, m3935k = 2, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.utils.h */
/* loaded from: classes2.dex */
public final class C5502h {
    @NotNull
    /* renamed from: a */
    public static /* synthetic */ View m6474a(View view, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 600;
        }
        return m6475a(view, j);
    }

    @NotNull
    /* renamed from: a */
    public static final <T extends View> T m6475a(@NotNull T receiver$0, long j) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        m6467c(receiver$0, j);
        return receiver$0;
    }

    /* compiled from: ClickUtils.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", ExifInterface.f4753er, "Landroid/view/View;", "it", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.h$a */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5503a implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ Function1 f29124a;

        View$OnClickListenerC5503a(Function1 function1) {
            this.f29124a = function1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Function1 function1 = this.f29124a;
            if (view != null) {
                function1.invoke(view);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type T");
        }
    }

    /* renamed from: a */
    public static final <T extends View> void m6471a(@NotNull T receiver$0, @NotNull Function1<? super T, Unit> block) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Intrinsics.checkParameterIsNotNull(block, "block");
        receiver$0.setOnClickListener(new View$OnClickListenerC5503a(block));
    }

    /* renamed from: a */
    public static /* synthetic */ void m6472a(View view, long j, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            j = 600;
        }
        m6473a(view, j, function1);
    }

    /* renamed from: a */
    public static final <T extends View> void m6473a(@NotNull T receiver$0, long j, @NotNull Function1<? super T, Unit> block) {
        Intrinsics.checkParameterIsNotNull(receiver$0, "receiver$0");
        Intrinsics.checkParameterIsNotNull(block, "block");
        m6467c(receiver$0, j);
        receiver$0.setOnClickListener(new View$OnClickListenerC5504b(receiver$0, block));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ClickUtils.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, m3936d2 = {"<anonymous>", "", ExifInterface.f4753er, "Landroid/view/View;", "it", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.h$b */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5504b implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ View f29125a;

        /* renamed from: b */
        final /* synthetic */ Function1 f29126b;

        View$OnClickListenerC5504b(View view, Function1 function1) {
            this.f29125a = view;
            this.f29126b = function1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (C5502h.m6466d(this.f29125a)) {
                Function1 function1 = this.f29126b;
                if (view != null) {
                    function1.invoke(view);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type T");
            }
        }
    }

    /* renamed from: b */
    private static final <T extends View> long m6470b(@NotNull T t) {
        if (t.getTag(1123460103) == null) {
            return -601L;
        }
        Object tag = t.getTag(1123460103);
        if (tag != null) {
            return ((Long) tag).longValue();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
    }

    /* renamed from: b */
    private static final <T extends View> void m6469b(@NotNull T t, long j) {
        t.setTag(1123460103, Long.valueOf(j));
    }

    /* renamed from: c */
    private static final <T extends View> long m6468c(@NotNull T t) {
        if (t.getTag(1123461123) == null) {
            return 600L;
        }
        Object tag = t.getTag(1123461123);
        if (tag != null) {
            return ((Long) tag).longValue();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
    }

    /* renamed from: c */
    private static final <T extends View> void m6467c(@NotNull T t, long j) {
        t.setTag(1123461123, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final <T extends View> boolean m6466d(@NotNull T t) {
        long currentTimeMillis = System.currentTimeMillis();
        boolean z = currentTimeMillis - m6470b(t) >= m6468c(t);
        m6469b(t, currentTimeMillis);
        return z;
    }
}

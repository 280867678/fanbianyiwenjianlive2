package com.niming.weipa.utils.downtime;

import android.os.CountDownTimer;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: CountDownTimerUtils.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0005H\u0016R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0013"}, m3940d2 = {"Lcom/niming/weipa/utils/downtime/CountDownTimerUtils;", "Landroid/os/CountDownTimer;", "textView", "Landroid/widget/TextView;", "millisInFuture", "", "countDownInterval", "(Landroid/widget/TextView;JJ)V", "mTextView", "Ljava/lang/ref/WeakReference;", "getMTextView", "()Ljava/lang/ref/WeakReference;", "setMTextView", "(Ljava/lang/ref/WeakReference;)V", "cancle", "", "onFinish", "onTick", "millisUntilFinished", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.utils.a.b  reason: from Kotlin metadata and invalid package */
/* loaded from: classes2.dex */
public final class CountDownTimerUtils extends CountDownTimer {
    @NotNull

    /* renamed from: a */
    public WeakReference<TextView> f32611a;

    public CountDownTimerUtils(@Nullable TextView textView, long j, long j2) {
        super(j, j2);
    }

    @NotNull
    /* renamed from: a */
    public final WeakReference<TextView> m6645a() {
        WeakReference<TextView> weakReference = this.f32611a;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
        }
        return weakReference;
    }

    /* renamed from: a */
    public final void m6644a(@NotNull WeakReference<TextView> weakReference) {
        Intrinsics.checkParameterIsNotNull(weakReference, "<set-?>");
        this.f32611a = weakReference;
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j) {
        WeakReference<TextView> weakReference = this.f32611a;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
        }
        if (weakReference.get() == null) {
            m6643b();
        }
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        WeakReference<TextView> weakReference = this.f32611a;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
        }
        if (weakReference.get() == null) {
            m6643b();
        }
    }

    /* renamed from: b */
    public final void m6643b() {
        cancel();
    }
}
